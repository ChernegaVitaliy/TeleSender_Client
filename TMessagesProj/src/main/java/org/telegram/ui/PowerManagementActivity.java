package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.WakeLockManager;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.HeaderCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;

public class PowerManagementActivity extends BaseFragment {

    private TextCheckCell wakeLockCell;

    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public View createView(Context context) {
        setHasOwnBackground(true);

        simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        simpleActionBar.setTitle(LocaleController.getString(R.string.PowerUsage));

        simpleActionBar.setActionBarMenuOnItemClick(
                new ActionBar.ActionBarMenuOnItemClick() {
                    @Override
                    public void onItemClick(int id) {
                        if (id == -1) {
                            finishFragment();
                        }
                    }
                }
        );

        FrameLayout contentView = new FrameLayout(context);

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);

        contentView.addView(
                layout,
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                )
        );

        HeaderCell header = new HeaderCell(context);
        header.setText("CPU");
        layout.addView(
                header,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                )
        );

        wakeLockCell = new TextCheckCell(context);
        wakeLockCell.setTextAndCheck(
                "Keep CPU awake",
                WakeLockManager.isEnabled(),
                false
        );

        wakeLockCell.setOnClickListener(v -> {
            boolean enabled = !WakeLockManager.isEnabled();

            WakeLockManager.setEnabled(enabled);

            wakeLockCell.setChecked(enabled);
        });

        layout.addView(
                wakeLockCell,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                )
        );

        TextInfoPrivacyCell infoCell = new TextInfoPrivacyCell(context);
        infoCell.setText(
                "Keeps the device CPU running while the screen is off. "
                + "This can increase battery consumption."
        );

        layout.addView(
                infoCell,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                )
        );

        fragmentView = contentView;
        return fragmentView;
    }
}

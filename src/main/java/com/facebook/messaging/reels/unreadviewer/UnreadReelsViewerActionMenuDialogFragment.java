package com.facebook.messaging.reels.unreadviewer;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.facebook.mig.bottomsheet.MigActionMenuDialogFragment;
import p000X.C24750yX;
import p000X.C26994Cmw;

/* loaded from: classes6.dex */
public final class UnreadReelsViewerActionMenuDialogFragment extends MigActionMenuDialogFragment {
    public C26994Cmw A00;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Window window = A0o().getWindow();
        if (window != null) {
            window.setDimAmount(0.4f);
        }
    }
}

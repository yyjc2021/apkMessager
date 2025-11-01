package p000X;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes9.dex */
public final class LLA extends C09Z {
    public static final String __redex_internal_original_name = "DumpDebugInfoDialogFragment";

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            throw new IllegalStateException();
        }
        ProgressDialog progressDialog = new ProgressDialog(activity);
        progressDialog.setTitle("Rage Shake");
        progressDialog.setMessage("Preparing debug information...");
        progressDialog.setIndeterminate(true);
        return progressDialog;
    }
}

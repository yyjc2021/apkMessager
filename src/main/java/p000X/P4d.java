package p000X;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public abstract class P4d extends P4h {
    public static final String __redex_internal_original_name = "CaptureOverlayFragment";
    public WeakReference A00;

    @Override // p000X.P4h, p000X.AbstractC39022Ieu, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (context instanceof InterfaceC44339Kv0) {
            this.A00 = AbstractC93734aB.A1C(context);
        }
    }
}

package p000X;

import android.app.Dialog;
import java.lang.ref.WeakReference;

/* renamed from: X.8Af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C173948Af implements InterfaceC22032AeU {
    public WeakReference A00 = new WeakReference(null);

    @Override // p000X.InterfaceC22032AeU
    public void onDismiss() {
        Dialog dialog = (Dialog) this.A00.get();
        if (dialog != null) {
            dialog.dismiss();
            this.A00.clear();
        }
    }
}

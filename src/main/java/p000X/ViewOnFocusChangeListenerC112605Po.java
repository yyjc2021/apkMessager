package p000X;

import android.view.View;

/* renamed from: X.5Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ViewOnFocusChangeListenerC112605Po implements View.OnFocusChangeListener {
    public C89744Gn A00;

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        C24750yX.A0G(view, 0);
        C89744Gn c89744Gn = this.A00;
        if (c89744Gn != null) {
            AbstractC42311tU.A00();
            C123565ri c123565ri = new C123565ri();
            c123565ri.A00 = view;
            c123565ri.A01 = z;
            c89744Gn.A00(c123565ri);
        }
    }
}

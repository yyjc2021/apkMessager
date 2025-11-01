package p000X;

import android.content.DialogInterface;
import android.view.View;

/* loaded from: classes7.dex */
public final class GUT implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f1768$t;
    public final Object A00;
    public final Object A01;

    public GUT(Object obj, Object obj2, int i) {
        this.f1768$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f1768$t != 0) {
            InterfaceC164747mh interfaceC164747mh = ((C146426sY) this.A01).A00;
            if (interfaceC164747mh != null) {
                interfaceC164747mh.ARn();
            }
            ((View) this.A00).getRootView().getOverlay().clear();
            return;
        }
        C32828Fcv c32828Fcv = (C32828Fcv) this.A01;
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
        c32828Fcv.A01 = null;
        ((C40601pw) AbstractC165617oR.A0m(c32828Fcv.A03, anonymousClass473, 68132)).A03(c32828Fcv.A0F);
    }
}

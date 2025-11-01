package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2m.logging.McomThreadIds;

/* renamed from: X.A6f, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class DialogInterfaceOnClickListenerC21083A6f implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f710$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DialogInterfaceOnClickListenerC21083A6f(int i, Object obj, Object obj2, Object obj3) {
        this.f710$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C208779w0 c208779w0;
        C9ZZ c9zz;
        switch (this.f710$t) {
            case 0:
                ((C135256Vv) ((C6WP) this.A00).A07.get()).A03(C0RG.A09, ((McomThreadIds) this.A02).A05);
                return;
            case 1:
                C77u c77u = (C77u) this.A02;
                Context context = (Context) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C273418w.A0G(c77u.A00);
                C9z4.A00(fbUserSession, context);
                c208779w0 = (C208779w0) C273418w.A0D(c77u.A03);
                c9zz = C9ZZ.PRIMARY_BUTTON_CLICK;
                break;
            default:
                C77u c77u2 = (C77u) this.A02;
                ((GTB) C273418w.A0D(c77u2.A01)).A0D((Context) this.A00, AbstractC93734aB.A0H(C18O.A0k(C1CO.A08(), 36888391773718296L)), (FbUserSession) this.A01, EnumC93794aH.A0h);
                c208779w0 = (C208779w0) C273418w.A0D(c77u2.A03);
                c9zz = C9ZZ.LEARN_MORE_BUTTON_CLICK;
                break;
        }
        c208779w0.A00(c9zz);
    }
}

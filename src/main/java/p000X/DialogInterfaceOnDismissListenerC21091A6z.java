package p000X;

import android.content.DialogInterface;
import java.util.concurrent.Future;

/* renamed from: X.A6z, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class DialogInterfaceOnDismissListenerC21091A6z implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f717$t;
    public final Object A00;
    public final Object A01;

    public DialogInterfaceOnDismissListenerC21091A6z(Object obj, Object obj2, int i) {
        this.f717$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f717$t) {
            case 0:
                Future future = (Future) this.A00;
                if (!future.isDone()) {
                    future.cancel(false);
                    ((NNL) C273418w.A0D(((C52W) this.A01).A0B)).A03(EnumC46610MHs.A0B);
                    break;
                }
                break;
            case 1:
                C200649fQ c200649fQ = (C200649fQ) this.A01;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                ((C40601pw) AbstractC165617oR.A0m(c200649fQ.A02, anonymousClass473, 68132)).A03(c200649fQ.A07);
                ((C40561pr) AbstractC165617oR.A0m(c200649fQ.A02, anonymousClass473, 68177)).A02(c200649fQ.A06);
                c200649fQ.A00 = null;
                break;
            case 2:
                ((InterfaceC22289Aj9) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 68165)).Cov(((C21059A0m) this.A01).A02);
                break;
        }
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import redex.C$StoreFenceHelper;

/* renamed from: X.8sZ */
/* loaded from: classes5.dex */
public final class C8sZ implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f532$t;
    public final Object A00;
    public final Object A01;

    public C8sZ(Context context, FbUserSession fbUserSession, int i) {
        this.f532$t = i;
        if (1 - i != 0) {
            this.A00 = context;
            this.A01 = fbUserSession;
        } else {
            this.A01 = fbUserSession;
            this.A00 = context;
        }
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        int i;
        switch (this.f532$t) {
            case 0:
                return ((FbUserSessionImpl) ((FbUserSession) this.A01)).A00;
            case 1:
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                C199799cP c199799cP = new C199799cP();
                c199799cP.A01 = fbUserSession;
                c199799cP.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c199799cP;
            case 2:
            case 4:
            default:
                i = 99756;
                break;
            case 3:
                i = 100121;
                break;
            case 5:
                return ((C186188pa) AbstractC272018e.A05(163)).A07((Context) this.A00, (FbUserSession) this.A01);
            case 6:
                return C18P.A0b(C1CO.A08(), 36313471746448598L);
        }
        return C28231Dh.A01((Context) this.A01, i);
    }

    public C8sZ(Object obj, Object obj2, int i) {
        this.f532$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }
}

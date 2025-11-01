package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.D4f */
/* loaded from: classes6.dex */
public final class C27788D4f {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C0WC A05;
    public C0WC A06;
    public InterfaceC880948m A07;

    @NeverInline
    public static CxB A00(C27788D4f c27788D4f) {
        return (CxB) c27788D4f.A03.A00.get();
    }

    public static final Object A01(C27788D4f c27788D4f, InterfaceC09350Kg interfaceC09350Kg) {
        C23921BQy c23921BQy;
        CxB cxBA00 = A00(c27788D4f);
        Iterator it = cxBA00.A00().iterator();
        while (true) {
            if (!it.hasNext()) {
                C17700kr c17700kr = C17700kr.A00;
                c23921BQy = new C23921BQy();
                c23921BQy.A01 = c17700kr;
                c23921BQy.A00 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                break;
            }
            if (!((C23934BRl) it.next()).A06.isEmpty()) {
                c23921BQy = cxBA00.A00;
                break;
            }
        }
        Object objEmit = c27788D4f.A05.emit(c23921BQy, interfaceC09350Kg);
        return objEmit != C0AY.A02 ? C0Es.A00 : objEmit;
    }

    public void A02() {
        InterfaceC880948m interfaceC880948m = this.A07;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A07 = AbstractC42681u7.A02(null, null, new C22411AlB(this, null, 14), AbstractC93754aD.A10(), 3);
    }
}

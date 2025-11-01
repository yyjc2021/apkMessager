package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentsSystrace;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Js2 */
/* loaded from: classes8.dex */
public abstract class AbstractC41936Js2 {
    public static L02 A00(FbUserSession fbUserSession, C42620KEp c42620KEp, L02 l02, C118825ig c118825ig) {
        if (((C42731KJe) l02).A02) {
            return l02;
        }
        InterfaceC44369KvX interfaceC44369KvXACq = l02.ACq();
        l02.DFs(new C42730KJd(fbUserSession, c42620KEp, interfaceC44369KvXACq, c118825ig, l02.BGX()));
        AbstractC42003Jtb.A03(c42620KEp, interfaceC44369KvXACq);
        C42731KJe c42731KJe = (C42731KJe) interfaceC44369KvXACq;
        C41676Jlb c41676Jlb = AbstractC42032JuC.A03(c118825ig).A01;
        C42033JuD.A08(c42731KJe.A02);
        c41676Jlb.A01(c42731KJe);
        return c42731KJe;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0029, code lost:
    
        r4 = new p000X.C42620KEp(r6);
        r3 = p000X.C18O.A0r(r7);
        r2 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x003a, code lost:
    
        if (r2.hasNext() == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x003c, code lost:
    
        r3.add(A00(p000X.AbstractC36939Hfp.A00(r6), r4, p000X.AbstractC36435HSq.A14(r2), r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0054, code lost:
    
        r7 = r3;
        r0 = r4.A00(r3);
        p000X.AbstractC36939Hfp.A00(r6);
        p000X.AbstractC42003Jtb.A04(r0, r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List A01(C118825ig c118825ig, List list) {
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            AbstractC42032JuC.A06(c118825ig).ABK("recursivelyRegisterAndAugmentRootTemplatesAndFireLoadActions");
        }
        try {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                L02 l02A14 = AbstractC36435HSq.A14(it);
                if (!(l02A14 instanceof C42731KJe)) {
                    AbstractC36971HgL.A02("ModelTraversal", "Trying cast BKSharedModel to InternalTemplate outside of NTs context.");
                } else if (!((C42731KJe) l02A14).A02) {
                    break;
                }
            }
            return list;
        } finally {
            if (zBc3) {
                L00.A00(c118825ig);
            }
        }
    }

    public static void A02(L02 l02, C118825ig c118825ig) {
        C42033JuD.A08(((C42731KJe) l02).A02);
        A03(new C42609KEd(c118825ig), l02);
    }

    public static boolean A03(InterfaceC44311KuW interfaceC44311KuW, L02 l02) {
        interfaceC44311KuW.DL9(l02);
        Boolean boolA0g = C18N.A0g();
        J2H j2h = new J2H();
        j2h.A00 = boolA0g;
        l02.DFs(new C42729KJc(interfaceC44311KuW, j2h, 1));
        return AnonymousClass001.A1U(j2h.A00);
    }
}

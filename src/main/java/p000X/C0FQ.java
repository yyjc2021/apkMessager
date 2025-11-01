package p000X;

import com.facebook.content.SecureContextHelper;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* renamed from: X.0FQ */
/* loaded from: classes.dex */
public abstract class C0FQ {
    public static C0FO A02() {
        return new C0FO(new C0FK((C070309c) C272118f.A01(11), (AnonymousClass119) C272118f.A01(12)), null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C0FP A06() {
        return new C0FP(new C0FL((C070309c) C272118f.A01(11), (AnonymousClass119) C272118f.A01(12)), null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C0FN A07() {
        return new C0FN(new C0FI((C070309c) C272118f.A01(11), (AnonymousClass119) C272118f.A01(12), false), null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C0FN A08() {
        return new C0FN(new C0FI((C070309c) C272118f.A01(11), (AnonymousClass119) C272118f.A01(12), C0FI.A00(), C0RG.A00), null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C0FN A09() {
        return new C0FN(new C0FJ((C070309c) C272118f.A01(11), (AnonymousClass119) C272118f.A01(12), C0RG.A01), null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C0zP A0A() {
        return new C0zP(new C0S4((C070309c) C272118f.A01(11), (AnonymousClass119) C272118f.A01(12)), null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C070909i A0B() {
        return new C070909i(new C070809h((C070309c) C272118f.A01(11), (AnonymousClass119) C272118f.A01(12)), null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C0FM A0C() {
        return new C0FM(new C0FH((C070309c) C272118f.A01(11), (AnonymousClass119) C272118f.A01(12), C0RG.A01), null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C25070zm A0D() {
        C070309c c070309c = (C070309c) C272118f.A01(11);
        AnonymousClass119 anonymousClass119 = (AnonymousClass119) C272118f.A01(12);
        C061504w c061504wA00 = AbstractC061404v.A00();
        C12280Xy c12280Xy = new C12280Xy(c070309c, anonymousClass119);
        c12280Xy.A00 = c061504wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C25070zm(c12280Xy, null, Collections.emptyList(), AbstractC070609f.A00);
    }

    public static C19120nX A00() {
        return new C19120nX(C272118f.A00(65727), 0);
    }

    public static C0FO A01() {
        return new C0FO(new C0FK(C070309c.A00(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592653211141163L)), new C19120nX(C272118f.A00(65727), 1)), null, Collections.emptyList(), Collections.emptySet());
    }

    public static C10E A03() {
        return ((SecureContextHelper) C272118f.A01(100653)).AT7();
    }

    public static C10E A04() {
        return ((SecureContextHelper) C272118f.A01(100653)).BlY();
    }

    public static C10E A05() {
        return ((SecureContextHelper) C272118f.A01(100653)).BlX();
    }

    public static C25070zm A0E() {
        C070309c c070309cA00 = C070309c.A00(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592653211075626L));
        AnonymousClass119 anonymousClass119 = (AnonymousClass119) C272118f.A01(12);
        C061504w c061504wA00 = AbstractC061404v.A00();
        C12280Xy c12280Xy = new C12280Xy(c070309cA00, anonymousClass119);
        c12280Xy.A00 = c061504wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C25070zm(c12280Xy, null, Collections.emptyList(), Collections.emptySet());
    }

    public static C070309c A0F() {
        return C070309c.A00(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592653210551335L));
    }
}

package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.1QU */
/* loaded from: classes2.dex */
public final class C1QU implements InterfaceC875245n {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C1QU() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        this.A00 = mobileConfigUnsafeContext.Ac4(2342155441579431095L);
        this.A02 = mobileConfigUnsafeContext.Ac4(2342155441579234485L);
        this.A03 = mobileConfigUnsafeContext.Ac4(2342155441579496632L);
        this.A01 = mobileConfigUnsafeContext.Ac4(2342155441579300022L);
    }

    @NeverInline
    public static C1QZ A00() {
        C1Qb c1Qb = new C1Qb();
        C1Qd c1Qd = new C1Qd(AbstractC93724aA.A00(1157));
        C3TK c3tk = new C3TK();
        c3tk.A00 = c1Qb;
        c3tk.A01 = c1Qd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C1QZ(c3tk);
    }

    public static C1QZ A01() {
        C47V c47v = new C47V("imageWidth", -1L);
        C47V c47v2 = new C47V("imageHeight", -1L);
        C47V c47v3 = new C47V("viewWidth", -1L);
        C47V c47v4 = new C47V("viewHeight", -1L);
        C3TM c3tm = new C3TM();
        c3tm.A01 = c47v;
        c3tm.A00 = c47v2;
        c3tm.A03 = c47v3;
        c3tm.A02 = c47v4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C1QZ(c3tm);
    }

    @NeverInline
    public static C1QZ A02() {
        C1Qb c1Qb = new C1Qb();
        C1Qd c1Qd = new C1Qd("origin");
        C3TL c3tl = new C3TL();
        c3tl.A00 = c1Qb;
        c3tl.A01 = c1Qd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C1QZ(c3tl);
    }

    public static C1QZ A03() {
        C47V c47v = new C47V("imageWidth", -1L);
        C47V c47v2 = new C47V("imageHeight", -1L);
        C47V c47v3 = new C47V("viewWidth", -1L);
        C47V c47v4 = new C47V("viewHeight", -1L);
        C3TN c3tn = new C3TN();
        c3tn.A01 = c47v;
        c3tn.A00 = c47v2;
        c3tn.A03 = c47v3;
        c3tn.A02 = c47v4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C1QZ(c3tn);
    }

    @Override // p000X.InterfaceC875245n
    public C1Qe ALh() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1QX(new C1QW(new C1QV(), 1001L, 1L, 0L)));
        arrayList.add(new C1QX(new C1QW(new C1QV(), 251L, 1L, 0L)));
        arrayList.add(new C1QZ(new C1QW(new C1QY("previousSuccessfulLoadCount", 0L), 1L, 1L, 0L)));
        if (this.A02) {
            arrayList.add(A02());
            arrayList.add(A00());
        }
        if (this.A03) {
            arrayList.add(A01());
            arrayList.add(A03());
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C1Qa());
        arrayList2.add(new C1Qb());
        arrayList2.add(new C1Qc());
        arrayList2.add(new C1Qd("mountSurface"));
        if (this.A01) {
            arrayList2.add(new C1Qd("mountSubsurface"));
        }
        return new C1Qe("images_outliers_android", (C45W[]) arrayList.toArray(new C45W[0]), (C44H[]) arrayList2.toArray(new C44H[0]), 42663937);
    }

    @Override // p000X.InterfaceC875245n
    public boolean isEnabled() {
        return this.A00;
    }
}

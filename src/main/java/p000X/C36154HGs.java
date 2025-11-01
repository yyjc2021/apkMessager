package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HGs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36154HGs implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2071$t;
    public final Object A00;
    public final Object A01;

    public C36154HGs(Object obj, Object obj2, int i) {
        this.f2071$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Iterable iterable;
        InterfaceC50857OfT interfaceC50857OfT;
        L80 l80;
        boolean z;
        boolean z2;
        C79B c79b;
        C36154HGs c36154HGs;
        Object obj2;
        int i;
        FVb fVb;
        switch (this.f2071$t) {
            case 0:
                F2m f2m = (F2m) this.A00;
                C34446GSu c34446GSu = (C34446GSu) this.A01;
                boolean zA1U = AnonymousClass001.A1U(obj);
                f2m.A0X = zA1U;
                c34446GSu.A0C(zA1U);
                if (f2m.A0X) {
                    ((C34158G9v) f2m.A0x.get()).A00(f2m.A06, new C35889H6b(c34446GSu, f2m));
                    return null;
                }
                c34446GSu.A0B(true);
                return null;
            case 1:
                C32671FVa c32671FVa = (C32671FVa) this.A00;
                iterable = (Iterable) this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = c32671FVa.A00;
                l80.A01(interfaceC50857OfT, iterable);
                return null;
            case 2:
                C32671FVa c32671FVa2 = (C32671FVa) this.A00;
                Object obj3 = this.A01;
                z = false;
                z2 = true;
                DBUtil__DBUtil_androidKt.A02(c32671FVa2.A01, new C50236OHw(4), false, true);
                if (obj3 == null) {
                    throw new NullPointerException();
                }
                c79b = c32671FVa2.A01;
                c36154HGs = new C36154HGs(obj3, c32671FVa2, 1);
                DBUtil__DBUtil_androidKt.A02(c79b, c36154HGs, z, z2);
                return C0Es.A00;
            case 3:
                FVb fVb2 = (FVb) this.A00;
                obj2 = this.A01;
                z = false;
                z2 = true;
                DBUtil__DBUtil_androidKt.A02(fVb2.A01, new C50236OHw(6), false, true);
                if (obj2 == null) {
                    throw new NullPointerException();
                }
                c79b = fVb2.A01;
                i = 4;
                fVb = fVb2;
                c36154HGs = new C36154HGs(obj2, fVb, i);
                DBUtil__DBUtil_androidKt.A02(c79b, c36154HGs, z, z2);
                return C0Es.A00;
            case 4:
                FVb fVb3 = (FVb) this.A00;
                iterable = (Iterable) this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = fVb3.A00;
                l80.A01(interfaceC50857OfT, iterable);
                return null;
            case 5:
                FY1 fy1 = (FY1) this.A00;
                iterable = (Iterable) this.A01;
                interfaceC50857OfT = (InterfaceC50857OfT) obj;
                l80 = fy1.A00;
                l80.A01(interfaceC50857OfT, iterable);
                return null;
            default:
                FY1 fy12 = (FY1) this.A00;
                obj2 = this.A01;
                z = false;
                z2 = true;
                DBUtil__DBUtil_androidKt.A02(fy12.A01, new C50236OHw(7), false, true);
                if (obj2 == null) {
                    throw new NullPointerException();
                }
                c79b = fy12.A01;
                i = 5;
                fVb = fy12;
                c36154HGs = new C36154HGs(obj2, fVb, i);
                DBUtil__DBUtil_androidKt.A02(c79b, c36154HGs, z, z2);
                return C0Es.A00;
        }
    }
}

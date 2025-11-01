package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.8tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188138tl extends C0JW {

    /* renamed from: $t */
    public final int f556$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C188138tl(int i) {
        this(null, null, StringTreeSet.OFFSET_BASE_ENCODING);
        this.f556$t = i;
    }

    public boolean equals(Object obj) {
        switch (this.f556$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C188138tl)) {
                    return false;
                }
                C188138tl c188138tl = (C188138tl) obj;
                return c188138tl.f556$t == 0 && C24750yX.areEqual(this.A03, c188138tl.A03) && this.A05 == c188138tl.A05 && C24750yX.areEqual(this.A02, c188138tl.A02) && this.A06 == c188138tl.A06 && C24750yX.areEqual(this.A01, c188138tl.A01) && C24750yX.areEqual(this.A00, c188138tl.A00) && this.A04 == c188138tl.A04;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C188138tl)) {
                    return false;
                }
                C188138tl c188138tl2 = (C188138tl) obj;
                return c188138tl2.f556$t == 1 && C24750yX.areEqual(this.A02, c188138tl2.A02) && C24750yX.areEqual(this.A00, c188138tl2.A00) && this.A06 == c188138tl2.A06 && this.A05 == c188138tl2.A05 && C24750yX.areEqual(this.A03, c188138tl2.A03) && this.A04 == c188138tl2.A04 && C24750yX.areEqual(this.A01, c188138tl2.A01);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f556$t) {
            case 0:
                return AbstractC93734aB.A00((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(C18N.A06(this.A03), this.A05)), this.A06) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00)) * 31, this.A04);
            case 1:
                return AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, C18N.A06(this.A02)), this.A06), this.A05) + AnonymousClass001.A00(this.A03)) * 31, this.A04) + AbstractC93734aB.A02(this.A01);
            default:
                return super.hashCode();
        }
    }

    public C188138tl(C207189sQ c207189sQ, InterfaceC22190AhJ interfaceC22190AhJ, int i) {
        this.f556$t = 0;
        InterfaceC22190AhJ interfaceC22190AhJ2 = interfaceC22190AhJ;
        if ((i & 1) != 0) {
            C21453ANh c21453ANh = new C21453ANh();
            c21453ANh.A00 = 5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC22190AhJ2 = c21453ANh;
        }
        C147256tw c147256tw = C147256tw.A00;
        c207189sQ = (i & 16) != 0 ? null : c207189sQ;
        this.f556$t = 0;
        C18O.A1L(interfaceC22190AhJ2, 1, c147256tw);
        this.A03 = interfaceC22190AhJ2;
        this.A05 = false;
        this.A02 = c147256tw;
        this.A06 = true;
        this.A01 = c207189sQ;
        this.A00 = null;
        this.A04 = false;
    }

    public C188138tl(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX, Boolean bool, int i, boolean z, boolean z2, boolean z3) {
        this.f556$t = 1;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        z3 = (i & 32) != 0 ? false : z3;
        bool = (i & 64) != 0 ? null : bool;
        this.f556$t = 1;
        C24750yX.A0H(interfaceC164647mX, 1, capabilities);
        this.A02 = interfaceC164647mX;
        this.A00 = capabilities;
        this.A06 = z;
        this.A05 = z2;
        this.A03 = null;
        this.A04 = z3;
        this.A01 = bool;
    }
}

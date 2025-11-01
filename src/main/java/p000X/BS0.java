package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class BS0 extends C0JW {

    /* renamed from: $t */
    public final int f1071$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    public BS0(C9ZB c9zb, Integer num, Integer num2, Integer num3, String str, String str2, Function0 function0, int i) {
        this.f1071$t = 1;
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        num = (i & 4) != 0 ? null : num;
        num2 = (i & 8) != 0 ? null : num2;
        num3 = (i & 16) != 0 ? null : num3;
        c9zb = (i & 32) != 0 ? null : c9zb;
        this.f1071$t = 1;
        this.A06 = str;
        this.A05 = str2;
        this.A03 = num;
        this.A01 = num2;
        this.A02 = num3;
        this.A04 = c9zb;
        this.A00 = function0;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (this.f1071$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BS0)) {
                return false;
            }
            BS0 bs0 = (BS0) obj;
            if (bs0.f1071$t != 1 || !C24750yX.areEqual(this.A06, bs0.A06) || !C24750yX.areEqual(this.A05, bs0.A05) || !C24750yX.areEqual(this.A03, bs0.A03) || !C24750yX.areEqual(this.A01, bs0.A01) || !C24750yX.areEqual(this.A02, bs0.A02) || this.A04 != bs0.A04) {
                return false;
            }
            obj2 = this.A00;
            obj3 = bs0.A00;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BS0)) {
                return false;
            }
            BS0 bs02 = (BS0) obj;
            if (bs02.f1071$t != 0 || !C24750yX.areEqual(this.A06, bs02.A06) || this.A04 != bs02.A04 || !C24750yX.areEqual(this.A05, bs02.A05) || this.A03 != bs02.A03 || this.A02 != bs02.A02 || !C24750yX.areEqual(this.A00, bs02.A00)) {
                return false;
            }
            obj2 = this.A01;
            obj3 = bs02.A01;
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int i = this.f1071$t;
        String str = this.A06;
        if (i != 0) {
            return C18N.A07(this.A00, ((((((((((C18P.A05(str) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A04)) * 31);
        }
        int iA03 = AbstractC93734aB.A03(str);
        Integer num = (Integer) this.A04;
        return ((((((((((iA03 + C18Q.A03(num, AbstractC26490CeP.A00(num))) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        if (this.f1071$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ItemModel(title=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC165597oP.A00(116));
        Integer num = (Integer) this.A04;
        sbA0k.append(num != null ? AbstractC26490CeP.A00(num) : StrictModeDI.empty);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A05);
        sbA0k.append(", iconName=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC36434HSp.A00(144));
        sbA0k.append(this.A02);
        sbA0k.append(", accessoryOn=");
        sbA0k.append(this.A00);
        sbA0k.append(", badgeCount=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public BS0(EnumC34141dR enumC34141dR, EnumC34131dQ enumC34131dQ, Boolean bool, Integer num, Integer num2, String str, String str2, int i) {
        this.f1071$t = 0;
        str2 = (i & 4) != 0 ? null : str2;
        enumC34131dQ = (i & 8) != 0 ? null : enumC34131dQ;
        enumC34141dR = (i & 16) != 0 ? null : enumC34141dR;
        bool = (i & 32) != 0 ? null : bool;
        num2 = (i & 64) != 0 ? null : num2;
        this.f1071$t = 0;
        C24750yX.A0G(num, 2);
        this.A06 = str;
        this.A04 = num;
        this.A05 = str2;
        this.A03 = enumC34131dQ;
        this.A02 = enumC34141dR;
        this.A00 = bool;
        this.A01 = num2;
    }
}

package p000X;

import java.util.NoSuchElementException;

/* renamed from: X.5JR, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5JR {
    public static final Integer A00(EnumC110885Ia enumC110885Ia) {
        return enumC110885Ia == EnumC110885Ia.A0E ? C0RG.A0j : enumC110885Ia == EnumC110885Ia.A04 ? C0RG.A0N : (enumC110885Ia == EnumC110885Ia.A05 || enumC110885Ia == EnumC110885Ia.A06) ? C0RG.A0Y : enumC110885Ia == EnumC110885Ia.A0M ? C0RG.A0C : C0RG.A15;
    }

    public static final Integer A01(Integer num) {
        int i;
        if (num == null) {
            return C0RG.A15;
        }
        try {
            for (Integer num2 : C0RG.A00(8)) {
                switch (num2.intValue()) {
                    case 1:
                        i = 1;
                        break;
                    case 2:
                        i = 2;
                        break;
                    case 3:
                        i = 3;
                        break;
                    case 4:
                        i = 4;
                        break;
                    case 5:
                        i = 5;
                        break;
                    case 6:
                        i = 6;
                        break;
                    case 7:
                        i = -1;
                        break;
                    default:
                        i = 0;
                        break;
                }
                if (i == num.intValue()) {
                    return num2;
                }
            }
            throw new NoSuchElementException(AbstractC22351AkC.A00(1));
        } catch (NoSuchElementException unused) {
            return C0RG.A15;
        }
    }
}

package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Jo */
/* loaded from: classes.dex */
public abstract class AbstractC09230Jo implements InterfaceC17490kV {
    public final int A00;
    public final Integer A01;
    public final InterfaceC09530Lf A02;

    public static /* synthetic */ Object A03(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17470kT interfaceC17470kT, AbstractC09230Jo abstractC09230Jo) {
        Object objA00 = AbstractC42831uN.A00(interfaceC09350Kg, new C0An(null, interfaceC17470kT, abstractC09230Jo));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    public abstract Object A05(C4KY c4ky, InterfaceC09350Kg interfaceC09350Kg);

    public abstract AbstractC09230Jo A09(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i);

    public String toString() {
        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
        String strA06 = A06();
        if (strA06 != null) {
            arrayListA0u.add(strA06);
        }
        InterfaceC09530Lf interfaceC09530Lf = this.A02;
        if (interfaceC09530Lf != C0AR.A00) {
            arrayListA0u.add(AnonymousClass001.A0Z(interfaceC09530Lf, "context=", AnonymousClass001.A0k()));
        }
        int i = this.A00;
        if (i != -3) {
            arrayListA0u.add(AbstractC10760Rg.A0V("capacity=", i));
        }
        Integer num = this.A01;
        if (num != C0RG.A00) {
            arrayListA0u.add(AbstractC10760Rg.A0Z("onBufferOverflow=", AbstractC69193Es.A00(num)));
        }
        return AbstractC10760Rg.A0c(AnonymousClass001.A0X(this), AbstractC12100Xa.A0b(", ", "", "", arrayListA0u, null, -1), '[', ']');
    }

    public String A06() {
        return null;
    }

    public C4CZ A07(C4D0 c4d0) {
        InterfaceC09530Lf interfaceC09530Lf = this.A02;
        int i = this.A00;
        if (i == -3) {
            i = -2;
        }
        return A04(this.A01, C0RG.A0C, interfaceC09530Lf, new C07390Aq(null, this), c4d0, i);
    }

    public InterfaceC17500kW A08() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001c A[PHI: r1
      0x001c: PHI (r1v1 int) = (r1v0 int), (r1v0 int), (r1v2 int) binds: [B:29:0x000f, B:32:0x0014, B:34:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC17490kV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC17500kW AVh(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        InterfaceC09530Lf interfaceC09530Lf2 = this.A02;
        InterfaceC09530Lf interfaceC09530LfPlus = interfaceC09530Lf.plus(interfaceC09530Lf2);
        if (num == C0RG.A00) {
            int i2 = this.A00;
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i != -2) {
                        i2 += i;
                        i = Integer.MAX_VALUE;
                        if (i2 >= 0) {
                        }
                    }
                }
            }
            num = this.A01;
        }
        return (C24750yX.areEqual(interfaceC09530LfPlus, interfaceC09530Lf2) && i == this.A00 && num == this.A01) ? this : A09(num, interfaceC09530LfPlus, i);
    }

    public AbstractC09230Jo(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        this.A02 = interfaceC09530Lf;
        this.A00 = i;
        this.A01 = num;
    }

    public static /* synthetic */ C43151uw A04(Integer num, Integer num2, InterfaceC09530Lf interfaceC09530Lf, Function2 function2, C4D0 c4d0, int i) {
        C43151uw c43151uw = new C43151uw(AbstractC42691u8.A02(interfaceC09530Lf, c4d0), AbstractC43111us.A00(num, i));
        c43151uw.A0X(num2, c43151uw, function2);
        return c43151uw;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        return A03(interfaceC09350Kg, interfaceC17470kT, this);
    }
}

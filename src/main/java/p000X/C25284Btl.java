package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Btl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25284Btl extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C25284Btl() {
        super("NTFDSGlimmerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Integer num;
        L02 l02 = this.A00;
        C18O.A1K(c41681s6, 0, l02);
        int i = l02.getInt(49, 0);
        String strBGC = l02.BGC(55, "DEFAULT");
        C24750yX.A0C(strBGC);
        String strBGC2 = l02.BGC(43, "LIGHT");
        C24750yX.A0C(strBGC2);
        boolean z = l02.getBoolean(44, false);
        int iA00 = AbstractC41182JdW.A00(l02.Ap7(45, 0.0f));
        Integer num2 = C0RG.A00;
        try {
            if (strBGC.equals("DEFAULT")) {
                num = num2;
            } else {
                if (!strBGC.equals("BACKGROUND")) {
                    throw AnonymousClass001.A0L(strBGC);
                }
                num = C0RG.A01;
            }
        } catch (Exception unused) {
            num = num2;
        }
        C24750yX.A0G(num, 0);
        try {
            if (!strBGC2.equals("LIGHT")) {
                if (strBGC2.equals("DARK")) {
                    num2 = C0RG.A01;
                } else if (strBGC2.equals("DEFAULT")) {
                    num2 = C0RG.A0C;
                } else {
                    if (!strBGC2.equals("WASH")) {
                        throw AnonymousClass001.A0L(strBGC2);
                    }
                    num2 = C0RG.A0N;
                }
            }
        } catch (Exception unused2) {
        }
        C24750yX.A0G(num2, 0);
        D50 d50 = new D50(num2, num, i, 200);
        BZJ bzjA05 = C25379Bvf.A05(c41681s6);
        bzjA05.A2Q(d50);
        bzjA05.A00.A00 = iA00;
        bzjA05.A2R(z ? EnumC25909CJh.A02 : iA00 == 0 ? EnumC25909CJh.A03 : EnumC25909CJh.A04);
        C25379Bvf c25379BvfA2N = bzjA05.A2N();
        C24750yX.A0C(c25379BvfA2N);
        return c25379BvfA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}

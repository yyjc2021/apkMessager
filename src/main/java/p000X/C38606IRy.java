package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* renamed from: X.IRy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38606IRy extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38606IRy() {
        super("NTHScrollRecyclerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        C37548Hsh c37548Hsh;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, l02, c118825ig);
        L02 l02B0l = l02.B0l(90);
        boolean z = l02B0l != null ? l02B0l.getBoolean(43, false) : false;
        float fAp7 = l02.Ap7(67, 0.0f);
        int iA00 = L02.A00(l02, 0.0f, 68);
        char cCharAt = 0;
        try {
            cCharAt = l02.BGC(55, "FREE").charAt(0);
            i = Integer.MAX_VALUE;
        } catch (Exception unused) {
        }
        if (cCharAt != 'C') {
            i = Integer.MIN_VALUE;
            if (cCharAt != 'F' && cCharAt == 'L') {
                i = -1;
            }
        }
        int iA002 = L02.A00(l02, 0.0f, 70);
        KAD kad = new KAD();
        kad.A02 = iA002;
        kad.A00 = fAp7;
        kad.A01 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2SX c2sx = new C2SX();
        c2sx.A01 = z;
        boolean z2 = l02.getBoolean(81, false);
        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
        c44261x0A00.A04 = z2 ? EnumC44251wz.A02 : EnumC44251wz.A03;
        c2sx.A00 = c44261x0A00.A00();
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A08 = false;
        c2sw.A02 = i;
        c2sw.A07 = c2sx.A00();
        c2sw.A06 = kad;
        InterfaceC44603KzN interfaceC44603KzNACS = c2sw.ACS();
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 65);
        AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c118825ig, 62);
        AbstractC41993JtO abstractC41993JtOA053 = C36597Ha8.A05(l02, c118825ig, 87);
        AbstractC41993JtO abstractC41993JtOA054 = C36597Ha8.A05(l02, c118825ig, 79);
        if (abstractC41993JtOA054 != null) {
            c37548Hsh = new C37548Hsh();
            c37548Hsh.A03 = false;
            c37548Hsh.A02 = false;
            c37548Hsh.A04 = zA1a;
            c37548Hsh.A01 = abstractC41993JtOA054;
            c37548Hsh.A00 = abstractC41993JtOA054;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c37548Hsh = null;
        }
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0W = false;
        c2SdA05.A0M();
        c2sv.A02 = L02.A00(l02, 0.0f, 75);
        c2sv.A06 = L02.A00(l02, 0.0f, 76);
        c2SdA05.A2Y(interfaceC44603KzNACS);
        c2SdA05.A2R(c37548Hsh);
        c2sv.A0d = false;
        C38947Icr c38947Icr = (C38947Icr) AbstractC42032JuC.A07(l02, c118825ig);
        c2SdA05.A2X(c38947Icr != null ? c38947Icr.A00 : null);
        c2sv.A03 = AbstractC36437HSs.A02(l02.getBoolean(61, false) ? 1 : 0);
        AbstractC22352AkD.A1I(c41681s6);
        C38737IXa c38737IXa = new C38737IXa();
        c38737IXa.A03 = abstractC41993JtOA05;
        c38737IXa.A02 = abstractC41993JtOA052;
        c38737IXa.A01 = abstractC41993JtOA053;
        c38737IXa.A00 = i;
        c38737IXa.A04 = l02;
        c38737IXa.A05 = c118825ig;
        c2SdA05.A2W(c38737IXa);
        if (!l02.getBoolean(84, false)) {
            c2SdA05.A2P(null);
        }
        if (iA00 != 0) {
            int size = L02.A09(l02).size();
            C37535HsU c37535HsU = new C37535HsU();
            c37535HsU.A00 = iA00;
            c37535HsU.A01 = i;
            c37535HsU.A02 = size;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2SdA05.A2Q(c37535HsU);
        }
        Object objA03 = L02.A03(l02);
        if (objA03 != null) {
            c2SdA05.A27(objA03);
        }
        return c2SdA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}

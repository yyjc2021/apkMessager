package p000X;

import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQH extends C1H4 {
    public float A00;
    public long A01;
    public C29X A02;
    public C39513IqG A03;
    public Function1 A04;
    public Function2 A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C1GB A05(InterfaceC881248q interfaceC881248q, C41744Jmp c41744Jmp) {
        boolean z;
        boolean z2;
        long jA05 = AbstractC42038JuL.A05(interfaceC881248q, EnumC40029Iyt.A1T);
        long jA07 = AbstractC22358AkJ.A07();
        long jA052 = AbstractC42038JuL.A05(interfaceC881248q, EnumC40029Iyt.A0w);
        C39513IqG c39513IqG = this.A03;
        if (!(c39513IqG.A02 instanceof C39506Iq9) || !(c39513IqG.A01 instanceof KM1) || (!c39513IqG.A09 && !c39513IqG.A08 && !c39513IqG.A0A)) {
            return AbstractC22352AkD.A0P();
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(c29xA0S, num2, c2gd, 1);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29X c29xA012 = C61692qy.A01(null, num2, c2gd, 1);
        long jA0G = AbstractC165627oS.A0G();
        Integer num3 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA012, num3, 1, jA0G);
        Integer num4 = C0RG.A0N;
        C29X c29xA002 = C61682qx.A00(c29xA00, num4, 1, jA0G);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C39513IqG c39513IqG2 = this.A03;
        if (c39513IqG2.A09 && (c39513IqG2.A02 instanceof C39506Iq9) && (c39513IqG2.A01 instanceof KM1)) {
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2B;
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3h;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3g;
            C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA05), num, 0, jA05);
            C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA07), num, 0, jA07);
            long jA0F = AbstractC165627oS.A0F();
            c2h4A0V2.A00(new IR5(c29xA003, C61682qx.A00(c29xA004, C0RG.A0B, 0, jA0F), enumC40032Iyw, enumC40033Iyx, enumC40033Iyx2, num, null, null, null, C43661Kj5.A00, C43992Kon.A01(this, 47), jA0F, true));
        }
        C39513IqG c39513IqG3 = this.A03;
        if (c39513IqG3.A08 && (c39513IqG3.A02 instanceof C39506Iq9) && (c39513IqG3.A01 instanceof KM1)) {
            EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A1l;
            C29X c29xA005 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA05), num, 0, jA05);
            EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3h;
            EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A3g;
            C29X c29xA006 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA07), num, 0, jA07);
            long jA0F2 = AbstractC165627oS.A0F();
            c2h4A0V2.A00(new IR5(c29xA005, C61682qx.A00(c29xA006, C0RG.A0B, 0, jA0F2), enumC40032Iyw2, enumC40033Iyx3, enumC40033Iyx4, num, null, null, null, C43661Kj5.A00, C43992Kon.A01(this, 48), jA0F2, true));
        }
        C39513IqG c39513IqG4 = this.A03;
        ImagineGeneratedMedia imagineGeneratedMedia = c39513IqG4.A04;
        EnumC39826IvX enumC39826IvX = imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null;
        EnumC39826IvX enumC39826IvX2 = EnumC39826IvX.A04;
        if (enumC39826IvX == enumC39826IvX2) {
            z = true;
        } else {
            z = false;
            if ((imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == EnumC39826IvX.A02) {
            }
        }
        if (this.A08 && z && !c39513IqG4.A08) {
            c2h4A0V2.A00(new IR5(C61682qx.A00(C61682qx.A00(null, num3, 0, jA052), num, 0, jA052), C61682qx.A00(C61682qx.A00(null, num3, 0, jA07), num, 0, jA07), EnumC40032Iyw.A1n, EnumC40033Iyx.A3h, EnumC40033Iyx.A3g, num, null, null, null, C43661Kj5.A00, C43992Kon.A01(this, 49), AbstractC165627oS.A0F(), true));
        }
        AbstractC22353AkE.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA002);
        C29X c29xA007 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num2, c2gd, 1), num4, 1, jA0G), num2, 1, jA0G);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        ImagineGeneratedMedia imagineGeneratedMedia2 = this.A03.A04;
        EnumC39826IvX enumC39826IvX3 = null;
        if (imagineGeneratedMedia2 == null || (enumC39826IvX3 = imagineGeneratedMedia2.A00) != enumC39826IvX2) {
            z2 = enumC39826IvX3 == EnumC39826IvX.A02;
        }
        if (this.A06 && z2 && !this.A07) {
            EnumC40032Iyw enumC40032Iyw3 = EnumC40032Iyw.A0U;
            C29X c29xA008 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA052), num, 0, jA052);
            EnumC40033Iyx enumC40033Iyx5 = EnumC40033Iyx.A3h;
            EnumC40033Iyx enumC40033Iyx6 = EnumC40033Iyx.A3g;
            C29X c29xA009 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA07), num, 0, jA07);
            long jA0F3 = AbstractC165627oS.A0F();
            c2h4A0V3.A00(new IR5(c29xA008, C61682qx.A00(c29xA009, C0RG.A0B, 0, jA0F3), enumC40032Iyw3, enumC40033Iyx5, enumC40033Iyx6, num, null, null, null, C43661Kj5.A00, C43990Kol.A01(this, 0), jA0F3, this.A03.A0A));
        }
        IR5 ir5 = new IR5(C61682qx.A00(C61682qx.A00(null, num3, 0, jA052), num, 0, jA052), C61682qx.A00(C61682qx.A00(null, num3, 0, jA07), num, 0, jA07).A00(c41744Jmp != null ? AbstractC165637oT.A0T(null, C0RG.A0D, c41744Jmp.A01) : null), EnumC40032Iyw.A27, EnumC40033Iyx.A3h, EnumC40033Iyx.A3g, num, null, null, null, C43661Kj5.A00, C43987Koe.A00(c41744Jmp, this, 12), AbstractC165627oS.A0F(), this.A03.A0A);
        if (c41744Jmp != null) {
            AbstractC138016dJ.A00(ir5, c41744Jmp.A00);
        }
        AbstractC165627oS.A1H(ir5, c41681s6, c2h4A0V3, c2h4A0V, c29xA007);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA01);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        String str2;
        AnonymousClass271 anonymousClass271A0J;
        C24750yX.A0G(c479229a, 0);
        C39513IqG c39513IqG = this.A03;
        ImagineGeneratedMedia imagineGeneratedMedia = c39513IqG.A04;
        if (imagineGeneratedMedia != null) {
            str = imagineGeneratedMedia.A0F;
            str2 = imagineGeneratedMedia.A08;
        } else {
            str = null;
            str2 = null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        Object objA0M = c41681s6.A0M(JAC.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0O();
        }
        JAC jac = (JAC) objA0M;
        float f = this.A00;
        int iA00 = AbstractC22359AkK.A00(c479229a, C43743KkR.A00(c479229a, 13), new Object[]{Float.valueOf(f)});
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0j, 0, AbstractC165617oR.A07(iA00));
        C41744Jmp c41744Jmp = (C41744Jmp) C2J4.A00(c479229a, C43743KkR.A00(jac, 12), AbstractC93744aC.A1a(jac.A03));
        C29X c29xA002 = AbstractC22362AkN.A0K(null, 8.0d, 0).A00(this.A02).A00(c29xA00);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iOrdinal = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : EnumC39826IvX.A04).ordinal();
        if (iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal == 3) {
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                long j = this.A01;
                C1GB c1gbA05 = A05(c2h4A0V2, c41744Jmp);
                C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A0Y, f, 1), 100.0f, 0);
                C43743KkR c43743KkRA00 = C43743KkR.A00(this, 11);
                C43917KnR c43917KnR = C43917KnR.A00;
                IO1 io1A0B = AbstractC36441HSw.A0B(str != null ? KPE.A00 : KPD.A00, str, str2);
                io1A0B.A07 = c43743KkRA00;
                io1A0B.A00 = j;
                io1A0B.A02 = c1gbA05;
                io1A0B.A03 = c29xA0S;
                io1A0B.A0C = false;
                io1A0B.A09 = null;
                io1A0B.A08 = c43917KnR;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass271A0J = AbstractC165617oR.A0J(io1A0B, c41681s62, c2h4A0V2, c29xA00);
            }
            return C2H5.A0B(c41681s6, c2h4A0V, c29xA002);
        }
        InterfaceC162197iL interfaceC162197iLA02 = str != null ? C5LL.A02(str, null) : null;
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        long j2 = this.A01;
        InterfaceC44191KsZ interfaceC44191KsZ = C24750yX.areEqual(c39513IqG.A01, KM0.A00) ? C42877KOz.A00 : KP0.A00;
        C22481AmL c22481AmL = new C22481AmL(str2, this, 46);
        K7Z k7z = new K7Z();
        k7z.A00 = c22481AmL;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass271A0J = AbstractC165617oR.A0J(new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, A05(c2h4A0V3, c41744Jmp), AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A0Y, f, 1), 100.0f, 0), interfaceC44191KsZ, null, k7z, null, null, null, C43753Kkb.A00(this, imagineGeneratedMedia, 19), C43990Kol.A01(interfaceC162197iLA02, 1), MapboxConstants.ANIMATION_DURATION_SHORT, j2, true, false), c41681s63, c2h4A0V3, c29xA00);
        c2h4A0V.A00(anonymousClass271A0J);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA002);
    }
}

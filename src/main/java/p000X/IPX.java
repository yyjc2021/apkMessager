package p000X;

import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPX extends C1H4 {
    public C29X A00;
    public C41995JtQ A01;
    public Function1 A02;
    public Function2 A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:105:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C1GB A05(InterfaceC881248q interfaceC881248q, InterfaceC44260Kth interfaceC44260Kth) {
        boolean z;
        boolean z2;
        long jA05 = AbstractC42038JuL.A05(interfaceC881248q, EnumC40029Iyt.A09);
        long jA052 = AbstractC42038JuL.A05(interfaceC881248q, EnumC40029Iyt.A08);
        long jA0A = AbstractC22357AkI.A0A();
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3g;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3h;
        if (!this.A04) {
            C41995JtQ c41995JtQ = this.A01;
            if (c41995JtQ.A0K && (c41995JtQ.A01 instanceof KM1) && (c41995JtQ.A0G || c41995JtQ.A0E || c41995JtQ.A0H || c41995JtQ.A0B || c41995JtQ.A0F)) {
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0);
                C2GD c2gd = C2GD.ABSOLUTE;
                Integer num2 = C0RG.A0Y;
                C29X c29xA01 = C61692qy.A01(c29xA0S, num2, c2gd, 1);
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4 = new C2H4(c41681s6AgU, AnonymousClass001.A0t());
                C29X c29xA012 = C61692qy.A01(null, num2, c2gd, 1);
                long jA0G = AbstractC165627oS.A0G();
                Integer num3 = C0RG.A0C;
                C29X c29xA00 = C61682qx.A00(c29xA012, num3, 1, jA0G);
                Integer num4 = C0RG.A0N;
                C29X c29xA002 = C61682qx.A00(c29xA00, num4, 1, jA0G);
                C41681s6 c41681s6 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C41995JtQ c41995JtQ2 = this.A01;
                if (c41995JtQ2.A0G && !this.A04 && (c41995JtQ2.A01 instanceof KM1)) {
                    EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2B;
                    C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA05), num, 0, jA05);
                    C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA0A), num, 0, jA0A);
                    long jA0F = AbstractC165627oS.A0F();
                    c2h4A0V.A00(new IR5(c29xA003, C61682qx.A00(c29xA004, C0RG.A0B, 0, jA0F), enumC40032Iyw, enumC40033Iyx2, enumC40033Iyx, num, null, null, null, C43661Kj5.A00, C43990Kol.A01(this, 37), jA0F, true));
                }
                C41995JtQ c41995JtQ3 = this.A01;
                if (c41995JtQ3.A0E && !this.A04 && (c41995JtQ3.A01 instanceof KM1)) {
                    EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A1l;
                    C29X c29xA005 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA05), num, 0, jA05);
                    C29X c29xA006 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA0A), num, 0, jA0A);
                    long jA0F2 = AbstractC165627oS.A0F();
                    c2h4A0V.A00(new IR5(c29xA005, C61682qx.A00(c29xA006, C0RG.A0B, 0, jA0F2), enumC40032Iyw2, enumC40033Iyx2, enumC40033Iyx, num, null, null, null, C43661Kj5.A00, C43990Kol.A01(this, 38), jA0F2, true));
                }
                C41995JtQ c41995JtQ4 = this.A01;
                ImagineGeneratedMedia imagineGeneratedMedia = c41995JtQ4.A03;
                EnumC39826IvX enumC39826IvX = imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null;
                EnumC39826IvX enumC39826IvX2 = EnumC39826IvX.A04;
                if (enumC39826IvX == enumC39826IvX2) {
                    z = true;
                } else {
                    EnumC39826IvX enumC39826IvX3 = imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null;
                    z = false;
                    if (enumC39826IvX3 == EnumC39826IvX.A02) {
                    }
                }
                if (c41995JtQ4.A0F && z && !c41995JtQ4.A0E) {
                    c2h4A0V.A00(new IR5(C61682qx.A00(C61682qx.A00(null, num3, 0, jA052), num, 0, jA052), C61682qx.A00(C61682qx.A00(null, num3, 0, jA0A), num, 0, jA0A), EnumC40032Iyw.A1n, enumC40033Iyx2, enumC40033Iyx, num, null, null, null, C43661Kj5.A00, C43990Kol.A01(this, 39), AbstractC165627oS.A0F(), true));
                }
                AbstractC22353AkE.A1J(c41681s6, c2h4A0V, c2h4, c29xA002);
                C29X c29xA007 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num2, c2gd, 1), num4, 1, jA0G), num2, 1, jA0G);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                C41995JtQ c41995JtQ5 = this.A01;
                ImagineGeneratedMedia imagineGeneratedMedia2 = c41995JtQ5.A03;
                EnumC39826IvX enumC39826IvX4 = null;
                if (imagineGeneratedMedia2 == null || (enumC39826IvX4 = imagineGeneratedMedia2.A00) != enumC39826IvX2) {
                    z2 = enumC39826IvX4 == EnumC39826IvX.A02;
                }
                if (c41995JtQ5.A0B && z2) {
                    EnumC40032Iyw enumC40032Iyw3 = EnumC40032Iyw.A0U;
                    C29X c29xA008 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA052), num, 0, jA052);
                    C29X c29xA009 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA0A), num, 0, jA0A);
                    long jA0F3 = AbstractC165627oS.A0F();
                    c2h4A0V2.A00(new IR5(c29xA008, C61682qx.A00(c29xA009, C0RG.A0B, 0, jA0F3), enumC40032Iyw3, enumC40033Iyx2, enumC40033Iyx, num, null, null, null, C43661Kj5.A00, C43990Kol.A01(this, 40), jA0F3, this.A01.A0H));
                }
                AbstractC165627oS.A1H(new IR5(C61682qx.A00(C61682qx.A00(null, num3, 0, jA052), num, 0, jA052), C61682qx.A00(C61682qx.A00(null, num3, 0, jA0A), num, 0, jA0A), EnumC40032Iyw.A27, enumC40033Iyx2, enumC40033Iyx, num, null, null, "meta_ai_report_button", C43661Kj5.A00, new C36486HVd(11, c2h4A0V2, interfaceC44260Kth, this), AbstractC165627oS.A0F(), this.A01.A0H), c41681s6, c2h4A0V2, c2h4, c29xA007);
                return C2H5.A0Y(c41681s6AgU, c2h4, c29xA01);
            }
        }
        return AbstractC22352AkD.A0P();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        String str2;
        AnonymousClass271 anonymousClass271A0J;
        C24750yX.A0G(c479229a, 0);
        C41995JtQ c41995JtQ = this.A01;
        ImagineGeneratedMedia imagineGeneratedMedia = c41995JtQ.A03;
        if (imagineGeneratedMedia != null) {
            str = imagineGeneratedMedia.A0F;
            str2 = imagineGeneratedMedia.A08;
        } else {
            str = null;
            str2 = null;
        }
        InterfaceC44260Kth interfaceC44260KthA01 = AbstractC41084Jbt.A01(c479229a, "android.permission.WRITE_EXTERNAL_STORAGE", null);
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43758Kkg.A01(c479229a, 49), new Object[0]);
        float f = c41995JtQ.A00;
        int iA00 = AbstractC22359AkK.A00(c479229a, C43758Kkg.A01(c479229a, 48), new Object[]{Float.valueOf(f)});
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0j, 0, AbstractC165617oR.A07(iA00));
        C29X c29xA002 = AbstractC22362AkN.A0K(null, 8.0d, 0).A00(this.A00).A00(c29xA00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iOrdinal = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : EnumC39826IvX.A04).ordinal();
        if (iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal == 3) {
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                InterfaceC44193Ksb interfaceC44193Ksb = C24750yX.areEqual(c41995JtQ.A01, KM0.A00) ? KPD.A00 : KPE.A00;
                C1GB c1gbA05 = A05(c2h4A0V2, interfaceC44260KthA01);
                C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A0Y, f, 1), 100.0f, 0);
                C43376KeO c43376KeO = new C43376KeO(imagineGeneratedMedia, this, str2, 21);
                C43990Kol c43990KolA01 = C43990Kol.A01(this, 42);
                IO1 io1A0B = AbstractC36441HSw.A0B(interfaceC44193Ksb, str, str2);
                io1A0B.A07 = c43376KeO;
                io1A0B.A00 = jA0C;
                io1A0B.A02 = c1gbA05;
                io1A0B.A03 = c29xA0S;
                io1A0B.A0C = false;
                io1A0B.A09 = null;
                io1A0B.A08 = c43990KolA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass271A0J = AbstractC165617oR.A0J(io1A0B, c41681s62, c2h4A0V2, c29xA00);
            }
            return C2H5.A0B(c41681s6, c2h4A0V, c29xA002);
        }
        InterfaceC162197iL interfaceC162197iLA02 = str != null ? C5LL.A02(str, null) : null;
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        InterfaceC44191KsZ interfaceC44191KsZ = C24750yX.areEqual(c41995JtQ.A01, KM0.A00) ? C42877KOz.A00 : KP0.A00;
        C22481AmL c22481AmL = new C22481AmL(str2, this, 49);
        K7Z k7z = new K7Z();
        k7z.A00 = c22481AmL;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass271A0J = AbstractC165617oR.A0J(new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, A05(c2h4A0V3, interfaceC44260KthA01), AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A0Y, f, 1), 100.0f, 0), interfaceC44191KsZ, null, k7z, null, null, null, new C43376KeO(imagineGeneratedMedia, this, str2, 20), C43990Kol.A01(interfaceC162197iLA02, 41), MapboxConstants.ANIMATION_DURATION_SHORT, jA0C, true, false), c41681s63, c2h4A0V3, c29xA00);
        c2h4A0V.A00(anonymousClass271A0J);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA002);
    }
}

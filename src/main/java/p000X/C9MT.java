package p000X;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.theme.custom.model.GradientBackground;
import com.facebook.xapp.messaging.threadview.theme.custom.model.GradientParams;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.BitSet;
import java.util.Calendar;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MT extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public C41681s6 A03;
    public C52082Sn A04;
    public MigColorScheme A05;
    public InterfaceC36401HRb A06;
    public C144736pJ A07;
    public ThreadThemeInfo A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C99Q c99q;
        float f;
        Object radialGradient;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = this.A03;
        Context contextA00 = C41681s6.A00(c41681s6);
        ThreadThemeInfo threadThemeInfo = this.A08;
        C24750yX.A0G(threadThemeInfo, 2);
        ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) AbstractC272018e.A07(contextA00, 66153);
        C24750yX.A0G(threadViewColorScheme, 2);
        AMU amu = new AMU();
        amu.A02 = new C147986v9(EnumC84603wV.A02, threadViewColorScheme, threadThemeInfo);
        amu.A01 = threadThemeInfo;
        amu.A00 = threadViewColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C168397uA c168397uA = new C168397uA(c41681s6, new C168387u9());
        FbUserSession fbUserSession = this.A02;
        c168397uA.A2P(fbUserSession);
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        long j = timeInMillis - C6ES.A00;
        C113905Vz c113905Vz = new C113905Vz();
        c113905Vz.A03("text_message_id_4");
        c113905Vz.A02 = AbstractC480029j.A08(c479229a, 2132034010);
        c113905Vz.A0G = true;
        ((AbstractC187598s8) c113905Vz).A02 = timeInMillis;
        C5W2 c5w2 = new C5W2(c113905Vz);
        C6ER c6er = C6ER.A05;
        Capabilities capabilities = Capabilities.A02;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C131016Ek c131016EkA0q = AbstractC165637oT.A0q(capabilities, c6er, c5w2);
        C113905Vz c113905Vz2 = new C113905Vz();
        c113905Vz2.A03("text_message_id_3");
        c113905Vz2.A02 = AbstractC480029j.A08(c479229a, 2132034014);
        c113905Vz2.A0G = false;
        ((AbstractC187598s8) c113905Vz2).A02 = j;
        C131016Ek c131016EkA0q2 = AbstractC165637oT.A0q(capabilities, c6er, new C5W2(c113905Vz2));
        C113905Vz c113905Vz3 = new C113905Vz();
        c113905Vz3.A03("text_message_id_2");
        c113905Vz3.A02 = AbstractC480029j.A08(c479229a, 2132034011);
        c113905Vz3.A0G = true;
        ((AbstractC187598s8) c113905Vz3).A02 = j;
        C131016Ek c131016EkA0q3 = AbstractC165637oT.A0q(capabilities, C6ER.A03, new C5W2(c113905Vz3));
        C113905Vz c113905Vz4 = new C113905Vz();
        c113905Vz4.A03("text_message_id_1");
        c113905Vz4.A02 = AbstractC480029j.A08(c479229a, 2132034009);
        c113905Vz4.A0G = true;
        ((AbstractC187598s8) c113905Vz4).A02 = j;
        List listA1H = AbstractC16250gj.A1H(c131016EkA0q, c131016EkA0q2, c131016EkA0q3, AbstractC165637oT.A0q(capabilities, C6ER.A02, new C5W2(c113905Vz4)));
        C130686Cw c130686Cw = InterfaceC142656lo.A00;
        C2N6.A06(c130686Cw);
        C130566Ck c130566Ck = c130686Cw.A09;
        Capabilities capabilities2 = c130686Cw.A05;
        Throwable th = c130686Cw.A0A;
        long j2 = c130686Cw.A01;
        long j3 = c130686Cw.A02;
        c168397uA.A2S(new C130686Cw(c130686Cw.A03, c130686Cw.A04, capabilities2, c130686Cw.A06, c130686Cw.A07, c130686Cw.A08, c130566Ck, th, listA1H, C18N.A0y(c130686Cw.A0C), c130686Cw.A00, j2, j3));
        c168397uA.A2R(null);
        C144736pJ c144736pJ = this.A07;
        C24750yX.A0G(c144736pJ, 2);
        C24750yX.A0G(fbUserSession, 0);
        C167377sO c167377sO = new C167377sO(contextA00);
        C165947oy c165947oy = C165947oy.A01;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) new C7s9(new C1509370m(C01882._name_removed__res_0x7f190119), new C2ZJ(enumC45451zD.A00()), new C2ZJ(enumC45451zD.A00()), new C2ZJ(115), null, c165947oy, c165947oy, c165947oy, c165947oy, false, false), (Object) new C167307sE(amu, C21421AMb.A00), (Object) C1508970i.A02);
        C168337u4 c168337u4 = C168337u4.A03;
        C168367u7 c168367u7A00 = C168367u7.A00(C5W3.A0U, new AnonymousClass706(), new C169287vh(null, new C169277vg(), amu, null, AnonymousClass277.VERTICAL, true, false, false, false, false, false, false, false, false, false, false));
        C1508770g c1508770g = new C1508770g();
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0e;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Integer num = C0RG.A00;
        C7sP.A00(new C168127ti(c144736pJ, num), amu, c167377sO, builderA0x);
        builderA0x.add((Object) new C169387vr(amu, c167377sO));
        builderA0x.addAll(immutableListM413of);
        c1508770g.A00(anonymousClass709, builderA0x.build());
        C24750yX.A0F(immutableListM413of);
        C168337u4 c168337u4A00 = C168377u8.A00(c168367u7A00, c1508770g, immutableListM413of);
        C168387u9 c168387u9 = c168397uA.A01;
        c168387u9.A0T = c168337u4A00;
        c168387u9.A0V = c144736pJ;
        c168387u9.A0K = this.A04;
        c168387u9.A0m = true;
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(AbstractC165637oT.A0Q(null, num, 0, 2), 125.0d, 0);
        C41681s6 c41681s62 = c479229a.A06;
        c168397uA.A2Q(C2H5.A0q(c41681s62, c29xA0J));
        c168387u9.A0X = this.A09;
        C147986v9 c147986v9 = amu.A02;
        Uri uri = c147986v9.A05.A0W;
        GradientBackground gradientBackgroundA05 = ((C84583wT) C273418w.A0D(c147986v9.A01)).A05(AbstractC93764aE.A08(contextA00), c147986v9.A05);
        if (gradientBackgroundA05 == null) {
            c99q = null;
        } else {
            C205659pH c205659pH = (C205659pH) C273418w.A0D(c147986v9.A00);
            C24750yX.A0C(contextA00.getResources());
            ImmutableList immutableList = gradientBackgroundA05.A02;
            C24750yX.A0C(immutableList);
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                GradientParams gradientParams = (GradientParams) c4ggA0e.next();
                ImmutableList immutableList2 = gradientParams.A05;
                C24750yX.A0C(immutableList2);
                int[] iArrA18 = AbstractC12100Xa.A18(AbstractC33064FjL.A00(immutableList2));
                String str = gradientParams.A07;
                int iHashCode = str.hashCode();
                if (iHashCode != -1102672091) {
                    if (iHashCode == -938579425 && str.equals("radial")) {
                        float f2 = gradientParams.A03;
                        float f3 = gradientParams.A04;
                        float f4 = gradientParams.A02;
                        ImmutableList immutableList3 = gradientParams.A06;
                        C24750yX.A0C(immutableList3);
                        radialGradient = new RadialGradient(f2, f3, f4, iArrA18, AbstractC12100Xa.A17(immutableList3), Shader.TileMode.CLAMP);
                        builder.add(radialGradient);
                    }
                } else if (str.equals(Property.RASTER_RESAMPLING_LINEAR)) {
                    float f5 = gradientParams.A03;
                    float f6 = gradientParams.A04;
                    float f7 = gradientParams.A00;
                    float f8 = gradientParams.A01;
                    ImmutableList immutableList4 = gradientParams.A06;
                    C24750yX.A0C(immutableList4);
                    radialGradient = new LinearGradient(f5, f6, f7, f8, iArrA18, AbstractC12100Xa.A17(immutableList4), Shader.TileMode.CLAMP);
                    builder.add(radialGradient);
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            C0M4 c0m4 = c205659pH.A00.A00;
            int iA07 = ((HTD) c0m4.get()).A07();
            int iA05 = ((HTD) c0m4.get()).A05();
            float f9 = gradientBackgroundA05.A01;
            float f10 = gradientBackgroundA05.A00;
            c99q = new C99Q();
            c99q.A05 = iA07;
            c99q.A04 = iA05;
            c99q.A08 = immutableListA01;
            c99q.A01 = f9;
            c99q.A00 = f10;
            c99q.A06 = new Paint();
            c99q.A07 = new RectF(0.0f, 0.0f, f9, f10);
            if (iA05 >= iA07) {
                f = iA05;
                c99q.A02 = f / f9;
            } else {
                c99q.A02 = iA07 / f9;
                f = iA05;
            }
            c99q.A03 = f / f10;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (uri != null) {
            c168387u9.A04 = uri;
        } else if (c99q != null) {
            c168387u9.A02 = c99q;
        }
        C147986v9 c147986v92 = amu.A02;
        Uri uri2 = c147986v92.A05.A0V;
        if (this.A0B && uri2 != null) {
            c168387u9.A03 = uri2;
        }
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0Q(null, num, c147986v92.A02.A02, 2), C0RG.A01, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, num, threadThemeInfo.A0O, 2);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        MigColorScheme migColorScheme = this.A05;
        String str2 = this.A0A ? threadThemeInfo.A0h : null;
        InterfaceC36401HRb interfaceC36401HRb = this.A06;
        String str3 = threadThemeInfo.A0f;
        C24750yX.A0C(str3);
        AbstractC165627oS.A1I(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, interfaceC36401HRb, null, AbstractC480029j.A09(c2h4A0V2, str3, 2132034015), str2, 0, false, false, false, true), c41681s63, c2h4A0V2, c2h4A0V, c29xA0Q);
        c2h4A0V.A00(c168397uA.A2N());
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A1G, 1, C18O.A05(enumC45451zD2)), C0RG.A0j, 1, jA04);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        BZB bzbA05 = C25459Bwx.A05(c41681s6);
        C25459Bwx c25459Bwx = bzbA05.A01;
        c25459Bwx.A03 = fbUserSession;
        BitSet bitSet = bzbA05.A02;
        bitSet.set(1);
        c25459Bwx.A0A = migColorScheme;
        bitSet.set(0);
        c25459Bwx.A0B = ((AbstractC88894Cm) bzbA05).A02.A0C(2132034007);
        bzbA05.A02.set(4);
        C113905Vz c113905Vz5 = new C113905Vz();
        c113905Vz5.A03("message_button_tint_id");
        c113905Vz5.A0G = false;
        int iAzL = amu.AzL(C41681s6.A00(this.A03), new C5W2(c113905Vz5));
        bzbA05.A01.A07 = new C2O6(iAzL, iAzL);
        bzbA05.A02.set(2);
        C113905Vz c113905Vz6 = new C113905Vz();
        c113905Vz6.A03("message_text_color_id");
        c113905Vz6.A0G = false;
        int iBIY = amu.BIY(C41681s6.A00(this.A03), new C5W2(c113905Vz6));
        bzbA05.A01.A08 = new C2O6(iBIY, iBIY);
        bzbA05.A02.set(3);
        AbstractC165617oR.A1G(bzbA05, enumC45451zD);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A07;
        AbstractC165617oR.A1H(bzbA05, enumC45451zD3);
        bzbA05.A0K();
        bzbA05.A01.A02 = this.A00;
        c2h4A0V3.A00(bzbA05.A2N());
        BZB bzbA052 = C25459Bwx.A05(c41681s6);
        C25459Bwx c25459Bwx2 = bzbA052.A01;
        c25459Bwx2.A03 = fbUserSession;
        BitSet bitSet2 = bzbA052.A02;
        bitSet2.set(1);
        c25459Bwx2.A0A = migColorScheme;
        bitSet2.set(0);
        c25459Bwx2.A0B = ((AbstractC88894Cm) bzbA052).A02.A0C(this.A0C ? 2132034008 : 2132034012);
        bzbA052.A02.set(4);
        C113905Vz c113905Vz7 = new C113905Vz();
        c113905Vz7.A03("message_button_tint_id");
        c113905Vz7.A0G = true;
        int iBMQ = amu.BMQ(C41681s6.A00(this.A03), new C5W2(c113905Vz7));
        bzbA052.A01.A07 = new C2O6(iBMQ, iBMQ);
        bzbA052.A02.set(2);
        C113905Vz c113905Vz8 = new C113905Vz();
        c113905Vz8.A03("message_text_color_id");
        c113905Vz8.A0G = true;
        int iBIY2 = amu.BIY(C41681s6.A00(this.A03), new C5W2(c113905Vz8));
        bzbA052.A01.A08 = new C2O6(iBIY2, iBIY2);
        bzbA052.A02.set(3);
        AbstractC165617oR.A1G(bzbA052, enumC45451zD2);
        AbstractC165617oR.A1H(bzbA052, enumC45451zD3);
        bzbA052.A0K();
        bzbA052.A01.A02 = this.A01;
        AbstractC165627oS.A1H(bzbA052.A2N(), c41681s63, c2h4A0V3, c2h4A0V, c29xA00);
        return C2H5.A0F(c41681s62, c2h4A0V, c29xA0P);
    }
}

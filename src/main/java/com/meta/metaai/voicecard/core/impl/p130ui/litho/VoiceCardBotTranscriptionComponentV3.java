package com.meta.metaai.voicecard.core.impl.p130ui.litho;

import android.graphics.Typeface;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22363AkO;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC40507JHa;
import p000X.AbstractC42038JuL;
import p000X.AbstractC43451vZ;
import p000X.AbstractC480329m;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C1GB;
import p000X.C1H4;
import p000X.C22373AkZ;
import p000X.C24750yX;
import p000X.C26217CYz;
import p000X.C28997Dkn;
import p000X.C28u;
import p000X.C29W;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2H4;
import p000X.C2H5;
import p000X.C2IM;
import p000X.C2J4;
import p000X.C2JB;
import p000X.C2JG;
import p000X.C41681s6;
import p000X.C43722Kk4;
import p000X.C43763Kkl;
import p000X.C479229a;
import p000X.C61672qw;
import p000X.C61682qx;
import p000X.C61692qy;
import p000X.D5X;
import p000X.ECG;
import p000X.EnumC40033Iyx;
import p000X.EnumC49692Gu;
import p000X.EnumC65342xb;
import p000X.IPG;
import p000X.InterfaceC09350Kg;

/* loaded from: classes8.dex */
public final class VoiceCardBotTranscriptionComponentV3 extends C1H4 {
    public static final Set A03 = ECG.A18(new String[]{".", "!", "?"});
    public long A00;
    public C26217CYz A01;
    public String A02;

    /* JADX WARN: Removed duplicated region for block: B:49:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(C2JG c2jg, VoiceCardBotTranscriptionComponentV3 voiceCardBotTranscriptionComponentV3, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        if (C28997Dkn.A00(39, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(voiceCardBotTranscriptionComponentV3, interfaceC09350Kg, 39);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c2jg = (C2JG) c28997Dkn.A02;
            voiceCardBotTranscriptionComponentV3 = (VoiceCardBotTranscriptionComponentV3) c28997Dkn.A01;
        }
        C0AX.A01(obj);
        while (!((D5X) c2jg.A00()).A03.isEmpty()) {
            String str = (String) ((D5X) c2jg.A00()).A03.poll();
            if (str != null) {
                c2jg.A05(new C22373AkZ(str, 41));
                long j = voiceCardBotTranscriptionComponentV3.A00;
                AbstractC36439HSu.A1V(voiceCardBotTranscriptionComponentV3, c2jg, c28997Dkn, 1);
                if (AbstractC43451vZ.A01(c28997Dkn, j) == c0ay) {
                    return c0ay;
                }
            }
        }
        return C0Es.A00;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43722Kk4.A00);
        C43763Kkl.A01(c479229a, c2jgA00, this, new Object[]{this.A02}, 43);
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, AbstractC36435HSq.A1N(this, 3), new Object[]{this.A01}));
        float fA00 = AbstractC40507JHa.A00(c479229a) * 0.88f;
        float f = 353.0f > fA00 ? fA00 : 353.0f;
        C29Y c29y = C29X.A02;
        long jA04 = AbstractC22352AkD.A04(f);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA04);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, c28u, 1);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61682qx.A00(AbstractC22363AkO.A0P(c29xA01, num2, 0.0f), C0RG.A0H, 0, Double.doubleToRawLongBits(25.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C26217CYz c26217CYz = this.A01;
        IPG ipg = null;
        if (c26217CYz != null && c26217CYz.A01) {
            ipg = new IPG(C61692qy.A01(C61682qx.A00(null, C0RG.A03, 0, AbstractC165617oR.A03()), num, C28u.FLEX_START, 1), EnumC65342xb.TEXT_START, num, null);
        }
        c2h4A0V.A00(ipg);
        IPG ipg2 = null;
        if (zA1U) {
            EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
            C26217CYz c26217CYz2 = this.A01;
            ipg2 = new IPG(C61692qy.A01(C61682qx.A00(null, C0RG.A03, 0, AbstractC165627oS.A0G()), num, C28u.FLEX_START, 1), enumC65342xb, num2, c26217CYz2 != null ? c26217CYz2.A00 : null);
        }
        c2h4A0V.A00(ipg2);
        C29X c29xA003 = C61672qw.A00(C61692qy.A01(null, num, c28u, 1), num, 100.0f, 0);
        Integer num3 = C0RG.A0u;
        C29X c29xA012 = C61692qy.A01(c29xA003, num3, true, 2);
        EnumC49692Gu enumC49692Gu = EnumC49692Gu.A06;
        Integer num4 = C0RG.A0j;
        C29X c29xA0b = AbstractC22362AkN.A0b(c29xA012, enumC49692Gu, num4, 0);
        C29W c29w = C29W.A08;
        String str = ((D5X) c2jgA00.A00()).A00;
        long jA042 = AbstractC22363AkO.A04(20.0f);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        int iA03 = AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, null);
        Typeface typeface = Typeface.DEFAULT;
        long jA043 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, str, 0, iA03);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 1, jA042);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA043);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA043);
        c2imA0Y.A01.A01 = AbstractC22358AkJ.A01(c2h4A0V, Float.floatToRawIntBits(10.0f / AbstractC36438HSt.A05(AbstractC480329m.A00(c2h4A0V))) | 9221683186994511872L);
        c2imA0Y.A2Z(0.0f);
        c2imA0Y.A39(false);
        c2imA0Y.A35(false);
        c2imA0Y.A38(false);
        c2imA0Y.A36(true);
        c2imA0Y.A1m(null);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA0b, c2imA0Y);
        if (((D5X) c2jgA00.A00()).A02.length() > 0) {
            C29X c29xA0K = AbstractC22362AkN.A0K(AbstractC22362AkN.A0b(C61692qy.A01(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num, c28u, 1), num, 100.0f, 0), num3, true, 2), enumC49692Gu, num4, 0), 20.0d, 0);
            String str2 = ((D5X) c2jgA00.A00()).A02;
            long jA044 = AbstractC22363AkO.A04(10.0f / AbstractC36438HSt.A05(AbstractC480329m.A00(c2h4A0V)));
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s62, str2, 0, AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, null));
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y2, 0, jA042);
            AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y2, jA043);
            c2imA0Y2.A30(c29w);
            AbstractC165647oU.A18(c2imA0Y2, false);
            AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y2, jA043);
            c2imA0Y2.A01.A01 = AbstractC22358AkJ.A01(c2h4A0V, jA044);
            c2imA0Y2.A2Z(0.0f);
            c2imA0Y2.A39(false);
            c2imA0Y2.A35(false);
            c2imA0Y2.A38(false);
            c2imA0Y2.A36(true);
            c2imA0Y2.A1m(null);
            AbstractC165637oT.A14(null, c2h4A0V, c29xA0K, c2imA0Y2);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA002);
    }
}

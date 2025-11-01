package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196519Nu extends C1H4 {
    public final ThreadKey A00;
    public final MigColorScheme A01;
    public final C4H5 A02;
    public final InterfaceC875945w A03;
    public final InterfaceC164647mX A04;
    public final InterfaceC21908AcS A05;
    public final InterfaceC22290AjA A06;
    public final InterfaceC90084Ig A07;
    public final Integer A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final FbUserSession A0C;
    public final C1GB A0D;

    public C196519Nu(FbUserSession fbUserSession, C1GB c1gb, ThreadKey threadKey, MigColorScheme migColorScheme, C4H5 c4h5, InterfaceC875945w interfaceC875945w, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, InterfaceC22290AjA interfaceC22290AjA, InterfaceC90084Ig interfaceC90084Ig, Integer num, String str, boolean z, boolean z2) {
        AbstractC165617oR.A1W(num, 11, str);
        this.A0C = fbUserSession;
        this.A01 = migColorScheme;
        this.A07 = interfaceC90084Ig;
        this.A06 = interfaceC22290AjA;
        this.A00 = threadKey;
        this.A03 = interfaceC875945w;
        this.A02 = c4h5;
        this.A0D = c1gb;
        this.A05 = interfaceC21908AcS;
        this.A04 = interfaceC164647mX;
        this.A08 = num;
        this.A09 = str;
        this.A0B = z;
        this.A0A = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01dc  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        CharSequence charSequenceA0G;
        MigColorScheme migColorScheme;
        U9Q c2o6;
        U9Q c2o62;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AZM.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, AZL.A00);
        Object objA00 = C187728sQ.A00(c479229a, c2jgA00, new Object[0], 4);
        C29Y c29y = C29X.A02;
        InterfaceC22290AjA interfaceC22290AjA = this.A06;
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        InterfaceC164647mX interfaceC164647mX = this.A04;
        int iAzL = interfaceC22290AjA.AzL(contextA00, interfaceC164647mX);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iAzL), 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(this.A0D);
        c2h4A0V.A00(C2H5.A0T(c41681s62, c2h4A0V2));
        FbUserSession fbUserSession = this.A0C;
        int i2 = AbstractC165627oS.A1Y(c2jgA00) ? Integer.MAX_VALUE : 2;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        boolean z = this.A0A;
        if (!z) {
            enumC45451zD = EnumC45451zD.A05;
        }
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(0, jA05), 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        Integer num2 = this.A08;
        int iIntValue = num2.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                i = 2132035363;
            } else {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        charSequenceA0G = this.A09;
                        c2heA05.A2q(charSequenceA0G);
                        migColorScheme = this.A01;
                        c2heA05.A2p(migColorScheme);
                        c2heA05.A2o(!z ? num2 == num ? C29T.A05 : (num2 == C0RG.A01 || num2 == C0RG.A0C) ? C29T.A04 : C29T.A09 : C29T.A09);
                        if (z) {
                        }
                        c2heA05.A2n(c2o6);
                        c2heA05.A2g(i2);
                        AbstractC49322Fi.A00(c2heA05, AbstractC165607oQ.A0d(null, new C3RC(num, AbstractC49422Fs.A00(new DVK(c2jgA002, 1), new Object[]{this.A09}, AZK.A00))));
                        AbstractC165617oR.A1S(c2heA05, C187128rE.A00(this, fbUserSession, 16));
                        AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
                        if (AbstractC165627oS.A1Y(c2jgA002)) {
                        }
                        if (this.A0B) {
                            C2HE c2heA052 = C2H9.A05(c41681s63, 0);
                            c2heA052.A2q(AbstractC165647oU.A0G(AbstractC480029j.A08(c2h4A0V3, 2132035356), 1));
                            c2heA052.A2p(migColorScheme);
                            c2heA052.A2b();
                            if (((AbstractC187088rA) interfaceC164647mX).A0F) {
                            }
                            c2heA052.A2n(c2o62);
                            AbstractC165617oR.A1S(c2heA052, C187118rD.A00(this, 13));
                            AbstractC93744aC.A1H(c2h4A0V3, c2heA052);
                        }
                        return AbstractC165607oQ.A0Y(C2H5.A0F(c41681s62, c2h4A0V3, c29xA0K), c41681s6, c2h4A0V, c29xA0d);
                    }
                    if (iIntValue != 4) {
                        throw C18N.A16();
                    }
                    i = 2132035364;
                    charSequenceA0G = AbstractC165647oU.A0G(AbstractC480029j.A08(c2h4A0V3, i), 2);
                    c2heA05.A2q(charSequenceA0G);
                    migColorScheme = this.A01;
                    c2heA05.A2p(migColorScheme);
                    c2heA05.A2o(!z ? num2 == num ? C29T.A05 : (num2 == C0RG.A01 || num2 == C0RG.A0C) ? C29T.A04 : C29T.A09 : C29T.A09);
                    if (z) {
                        int iBIY = interfaceC22290AjA.BIY(AbstractC480329m.A00(c2h4A0V3), interfaceC164647mX);
                        c2o6 = new C2O6(iBIY, iBIY);
                    } else {
                        boolean z2 = ((AbstractC187088rA) interfaceC164647mX).A0F;
                        int iIntValue2 = num2.intValue();
                        c2o6 = z2 ? (iIntValue2 == 0 || !(iIntValue2 == 1 || iIntValue2 == 2)) ? C29V.A0A : C29V.A0D : iIntValue2 != 0 ? (iIntValue2 == 1 || iIntValue2 == 2) ? C29V.A0B : C29V.A09 : C29V.A07;
                    }
                    c2heA05.A2n(c2o6);
                    c2heA05.A2g(i2);
                    AbstractC49322Fi.A00(c2heA05, AbstractC165607oQ.A0d(null, new C3RC(num, AbstractC49422Fs.A00(new DVK(c2jgA002, 1), new Object[]{this.A09}, AZK.A00))));
                    AbstractC165617oR.A1S(c2heA05, C187128rE.A00(this, fbUserSession, 16));
                    AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
                    if (AbstractC165627oS.A1Y(c2jgA002)) {
                        C2HE c2heA053 = C2H9.A05(c41681s63, 0);
                        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC480029j.A08(c2h4A0V3, AbstractC165627oS.A1Y(c2jgA00) ? 2132035361 : 2132035362));
                        spannableStringBuilderA0A.setSpan(objA00, 0, spannableStringBuilderA0A.length(), 33);
                        c2heA053.A2q(spannableStringBuilderA0A);
                        c2heA053.A2p(migColorScheme);
                        c2heA053.A2o(C29T.A05);
                        AbstractC165617oR.A1R(c2heA053, interfaceC22290AjA.BIY(AbstractC480329m.A00(c2h4A0V3), interfaceC164647mX));
                        AbstractC93744aC.A1H(c2h4A0V3, c2heA053);
                    }
                    if (this.A0B && (num2 == C0RG.A0C || num2 == C0RG.A0Y)) {
                        C2HE c2heA0522 = C2H9.A05(c41681s63, 0);
                        c2heA0522.A2q(AbstractC165647oU.A0G(AbstractC480029j.A08(c2h4A0V3, 2132035356), 1));
                        c2heA0522.A2p(migColorScheme);
                        c2heA0522.A2b();
                        if (((AbstractC187088rA) interfaceC164647mX).A0F) {
                            c2o62 = C29V.A07;
                        } else {
                            int iBIY2 = interfaceC22290AjA.BIY(AbstractC480329m.A00(c2h4A0V3), interfaceC164647mX);
                            c2o62 = new C2O6(iBIY2, iBIY2);
                        }
                        c2heA0522.A2n(c2o62);
                        AbstractC165617oR.A1S(c2heA0522, C187118rD.A00(this, 13));
                        AbstractC93744aC.A1H(c2h4A0V3, c2heA0522);
                    }
                    return AbstractC165607oQ.A0Y(C2H5.A0F(c41681s62, c2h4A0V3, c29xA0K), c41681s6, c2h4A0V, c29xA0d);
                }
                i = 2132035349;
            }
            if (!z) {
                charSequenceA0G = AbstractC165647oU.A0G(AbstractC480029j.A08(c2h4A0V3, i), 2);
            }
            c2heA05.A2q(charSequenceA0G);
            migColorScheme = this.A01;
            c2heA05.A2p(migColorScheme);
            c2heA05.A2o(!z ? num2 == num ? C29T.A05 : (num2 == C0RG.A01 || num2 == C0RG.A0C) ? C29T.A04 : C29T.A09 : C29T.A09);
            if (z) {
            }
            c2heA05.A2n(c2o6);
            c2heA05.A2g(i2);
            AbstractC49322Fi.A00(c2heA05, AbstractC165607oQ.A0d(null, new C3RC(num, AbstractC49422Fs.A00(new DVK(c2jgA002, 1), new Object[]{this.A09}, AZK.A00))));
            AbstractC165617oR.A1S(c2heA05, C187128rE.A00(this, fbUserSession, 16));
            AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
            if (AbstractC165627oS.A1Y(c2jgA002)) {
            }
            if (this.A0B) {
            }
            return AbstractC165607oQ.A0Y(C2H5.A0F(c41681s62, c2h4A0V3, c29xA0K), c41681s6, c2h4A0V, c29xA0d);
        }
        i = 2132025747;
        String strA08 = AbstractC480029j.A08(c2h4A0V3, i);
        SpannableStringBuilder spannableStringBuilderA0A2 = AbstractC165607oQ.A0A(strA08);
        spannableStringBuilderA0A2.setSpan(new StyleSpan(0), 0, strA08.length(), 33);
        charSequenceA0G = spannableStringBuilderA0A2;
        c2heA05.A2q(charSequenceA0G);
        migColorScheme = this.A01;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2o(!z ? num2 == num ? C29T.A05 : (num2 == C0RG.A01 || num2 == C0RG.A0C) ? C29T.A04 : C29T.A09 : C29T.A09);
        if (z) {
        }
        c2heA05.A2n(c2o6);
        c2heA05.A2g(i2);
        AbstractC49322Fi.A00(c2heA05, AbstractC165607oQ.A0d(null, new C3RC(num, AbstractC49422Fs.A00(new DVK(c2jgA002, 1), new Object[]{this.A09}, AZK.A00))));
        AbstractC165617oR.A1S(c2heA05, C187128rE.A00(this, fbUserSession, 16));
        AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
        if (AbstractC165627oS.A1Y(c2jgA002)) {
        }
        if (this.A0B) {
        }
        return AbstractC165607oQ.A0Y(C2H5.A0F(c41681s62, c2h4A0V3, c29xA0K), c41681s6, c2h4A0V, c29xA0d);
    }
}

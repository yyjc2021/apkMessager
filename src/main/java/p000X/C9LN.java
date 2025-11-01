package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.9LN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LN extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public InterfaceC187048r6 A02;
    public InterfaceC30123E9j A03;
    public C181488gO A04;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01bd  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        CharSequence quantityString;
        int i;
        C2GF c2gf;
        String str;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(68314);
        FbUserSession fbUserSession = this.A00;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 115408);
        C8Z1 c8z1 = (C8Z1) AbstractC29061Hl.A06(fbUserSession, 68163);
        C181488gO c181488gO = this.A04;
        Message message = c181488gO.A03;
        Integer numA01 = c8z1.A01(message, null, null);
        if (numA01 == C0RG.A15) {
            throw C18N.A0k();
        }
        int i2 = c181488gO.A0a ? -1275068417 : -1979711488;
        MessageRepliedTo messageRepliedTo = message.A0G;
        if (messageRepliedTo == null || (str = messageRepliedTo.A0E) == null) {
            quantityString = null;
        } else {
            C183868ky c183868ky = (C183868ky) C273418w.A0D(c273418wA02);
            quantityString = c183868ky.A05(str, C183868ky.A00(c183868ky));
        }
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        long jA04 = AbstractC480029j.A04(new C479229a(c41681s6));
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A1O, 0, AbstractC480029j.A03(new C479229a(c41681s6)));
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(c29x, c61682qxA0s), C0RG.A04, 0, jA04);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.FLEX_START;
        C29X c29xA002 = C61672qw.A00(null, C0RG.A0C, 0.0f, 1);
        long jA0H = AbstractC165627oS.A0H();
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(c29xA002, num, 0, jA0H), num, AbstractC165607oQ.A0f(i2), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        c2h4A0V.A00(C2H5.A0J(c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA01, c28u, null));
        if (messageRepliedTo == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(numA01, 0);
        int iIntValue = numA01.intValue();
        int iA09 = iIntValue != 2 ? iIntValue != 3 ? 0 : ((C83343tv) C273418w.A0D(c8z1.A01)).A09(messageRepliedTo) : 1;
        ThreadKey threadKey = message.A0V;
        C273418w c273418wA00 = C273518x.A00(68559);
        switch (iIntValue) {
            case 1:
                i = 2132025865;
                quantityString = AbstractC480029j.A08(c2h4A0V, i);
                C2IM c2imA05 = C2IK.A05(c41681s62, 0);
                c2imA05.A36(false);
                c2imA05.A37(false);
                c2imA05.A39(false);
                c2imA05.A34(quantityString);
                c2imA05.A0K();
                c2imA05.A2o(i2);
                c2imA05.A01.A0F = i2;
                c2imA05.A2t(C01882._name_removed__res_0x7f190017);
                c2imA05.A2l(2);
                c2imA05.A1r(AnonymousClass277.HORIZONTAL);
                AbstractC165617oR.A1L(c2imA05, new C29707Dx0(20, c2h4A0V, this));
                c2imA05.A2R();
                c2h4A0V.A00(c2imA05.A2N());
                if (numA01 != num || numA01 == C0RG.A0u) {
                    c2gf = null;
                } else {
                    C2GG c2ggA05 = C2GF.A05(c41681s62);
                    c2ggA05.A0H();
                    c2ggA05.A2S(C01892.msgr_ic_gallery);
                    c2ggA05.A2P(1627389952);
                    c2ggA05.A0p(18.0f);
                    c2ggA05.A0a(18.0f);
                    c2ggA05.A1s(AnonymousClass277.RIGHT, 15.0f);
                    c2ggA05.A0D();
                    c2gf = c2ggA05.A00;
                }
                return AbstractC165617oR.A0J(c2gf, c41681s6, c2h4A0V, c29xA00);
            case 2:
                quantityString = c2h4A0V.BAl().A02.getQuantityString(R.plurals._name_removed__res_0x7f12007d, 1);
                if (quantityString == null) {
                    throw AbstractC10760Rg.A04(C18M.A00(307), Integer.toHexString(R.plurals._name_removed__res_0x7f12007d));
                }
                C2IM c2imA052 = C2IK.A05(c41681s62, 0);
                c2imA052.A36(false);
                c2imA052.A37(false);
                c2imA052.A39(false);
                c2imA052.A34(quantityString);
                c2imA052.A0K();
                c2imA052.A2o(i2);
                c2imA052.A01.A0F = i2;
                c2imA052.A2t(C01882._name_removed__res_0x7f190017);
                c2imA052.A2l(2);
                c2imA052.A1r(AnonymousClass277.HORIZONTAL);
                AbstractC165617oR.A1L(c2imA052, new C29707Dx0(20, c2h4A0V, this));
                c2imA052.A2R();
                c2h4A0V.A00(c2imA052.A2N());
                if (numA01 != num) {
                    c2gf = null;
                    break;
                }
                return AbstractC165617oR.A0J(c2gf, c41681s6, c2h4A0V, c29xA00);
            case 3:
                quantityString = c2h4A0V.BAl().A02.getQuantityString(R.plurals._name_removed__res_0x7f12007d, iA09);
                if (quantityString == null) {
                    throw AbstractC10760Rg.A04(C18M.A00(307), Integer.toHexString(R.plurals._name_removed__res_0x7f12007d));
                }
                C2IM c2imA0522 = C2IK.A05(c41681s62, 0);
                c2imA0522.A36(false);
                c2imA0522.A37(false);
                c2imA0522.A39(false);
                c2imA0522.A34(quantityString);
                c2imA0522.A0K();
                c2imA0522.A2o(i2);
                c2imA0522.A01.A0F = i2;
                c2imA0522.A2t(C01882._name_removed__res_0x7f190017);
                c2imA0522.A2l(2);
                c2imA0522.A1r(AnonymousClass277.HORIZONTAL);
                AbstractC165617oR.A1L(c2imA0522, new C29707Dx0(20, c2h4A0V, this));
                c2imA0522.A2R();
                c2h4A0V.A00(c2imA0522.A2N());
                if (numA01 != num) {
                }
                return AbstractC165617oR.A0J(c2gf, c41681s6, c2h4A0V, c29xA00);
            case 4:
            case 5:
                i = 2132025862;
                quantityString = AbstractC480029j.A08(c2h4A0V, i);
                C2IM c2imA05222 = C2IK.A05(c41681s62, 0);
                c2imA05222.A36(false);
                c2imA05222.A37(false);
                c2imA05222.A39(false);
                c2imA05222.A34(quantityString);
                c2imA05222.A0K();
                c2imA05222.A2o(i2);
                c2imA05222.A01.A0F = i2;
                c2imA05222.A2t(C01882._name_removed__res_0x7f190017);
                c2imA05222.A2l(2);
                c2imA05222.A1r(AnonymousClass277.HORIZONTAL);
                AbstractC165617oR.A1L(c2imA05222, new C29707Dx0(20, c2h4A0V, this));
                c2imA05222.A2R();
                c2h4A0V.A00(c2imA05222.A2N());
                if (numA01 != num) {
                }
                return AbstractC165617oR.A0J(c2gf, c41681s6, c2h4A0V, c29xA00);
            case 6:
                if (threadKey != null) {
                    c273418wA00.get();
                    i = 2132025710;
                    if (!C143016mQ.A00(fbUserSession, threadKey)) {
                        i = 2132025711;
                    }
                    quantityString = AbstractC480029j.A08(c2h4A0V, i);
                }
                C2IM c2imA052222 = C2IK.A05(c41681s62, 0);
                c2imA052222.A36(false);
                c2imA052222.A37(false);
                c2imA052222.A39(false);
                c2imA052222.A34(quantityString);
                c2imA052222.A0K();
                c2imA052222.A2o(i2);
                c2imA052222.A01.A0F = i2;
                c2imA052222.A2t(C01882._name_removed__res_0x7f190017);
                c2imA052222.A2l(2);
                c2imA052222.A1r(AnonymousClass277.HORIZONTAL);
                AbstractC165617oR.A1L(c2imA052222, new C29707Dx0(20, c2h4A0V, this));
                c2imA052222.A2R();
                c2h4A0V.A00(c2imA052222.A2N());
                if (numA01 != num) {
                }
                return AbstractC165617oR.A0J(c2gf, c41681s6, c2h4A0V, c29xA00);
            default:
                if (quantityString == null) {
                    throw AnonymousClass001.A0O();
                }
                C2IM c2imA0522222 = C2IK.A05(c41681s62, 0);
                c2imA0522222.A36(false);
                c2imA0522222.A37(false);
                c2imA0522222.A39(false);
                c2imA0522222.A34(quantityString);
                c2imA0522222.A0K();
                c2imA0522222.A2o(i2);
                c2imA0522222.A01.A0F = i2;
                c2imA0522222.A2t(C01882._name_removed__res_0x7f190017);
                c2imA0522222.A2l(2);
                c2imA0522222.A1r(AnonymousClass277.HORIZONTAL);
                AbstractC165617oR.A1L(c2imA0522222, new C29707Dx0(20, c2h4A0V, this));
                c2imA0522222.A2R();
                c2h4A0V.A00(c2imA0522222.A2N());
                if (numA01 != num) {
                }
                return AbstractC165617oR.A0J(c2gf, c41681s6, c2h4A0V, c29xA00);
        }
    }
}

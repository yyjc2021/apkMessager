package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: X.9yG */
/* loaded from: classes5.dex */
public final class C209659yG {
    public C199759cL A00;
    public C207309sf A01;
    public A1f A02;
    public InterfaceC76673fl A03;
    public C40561pr A04;

    /* JADX WARN: Removed duplicated region for block: B:182:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C209219x1 c209219x1, C209659yG c209659yG, Boolean bool, Integer num, int i) {
        int i2;
        Integer numValueOf;
        Float fValueOf;
        Double dValueOf;
        Double dValueOf2;
        String strA00;
        C199759cL c199759cL;
        InterfaceC22022AeK agm;
        String str;
        C10130Oj c10130Oj;
        C10130Oj c10130Oj2;
        EffectItem effectItem = c209219x1.A0C;
        if (c209659yG.A07(effectItem)) {
            return;
        }
        C8I3 c8i3 = ((BaseItem) effectItem).A04;
        String strA03 = c8i3.A03();
        C24750yX.A0C(strA03);
        String str2 = null;
        String strValueOf = c209659yG.A08(effectItem) ? null : String.valueOf(effectItem.A01());
        String str3 = effectItem.A0X;
        String str4 = null;
        if (!c209659yG.A08(effectItem)) {
            str4 = str3;
        }
        A1f a1f = c209659yG.A02;
        String strA032 = c209659yG.A03();
        String strA002 = AbstractC202019iG.A00(num);
        EnumC44898LAw enumC44898LAw = effectItem.A0G;
        if (enumC44898LAw == null || enumC44898LAw.ordinal() != 0) {
            throw C18N.A16();
        }
        long j = c209219x1.A03;
        if (j != -1) {
            long j2 = c209219x1.A02;
            i2 = j2 != -1 ? (int) (j2 - j) : 0;
        }
        long j3 = i2;
        float f = c209219x1.A00;
        if (f != -1.0f) {
            float f2 = c209219x1.A06;
            numValueOf = f2 != -1.0f ? Integer.valueOf(C09670Ly.A01(100.0f * (f - f2))) : null;
        }
        float f3 = c209219x1.A01;
        if (f3 != -1.0f) {
            float f4 = c209219x1.A07;
            fValueOf = f4 != -1.0f ? Float.valueOf(f3 - f4) : null;
        }
        String strA003 = AbstractC110565Gk.A00(c209219x1.A0F);
        Integer num2 = c209219x1.A05;
        String strA004 = num2 != null ? AbstractC110565Gk.A00(num2) : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        C10130Oj c10130Oj3 = c209219x1.A09;
        if (c10130Oj3 == null || (c10130Oj2 = c209219x1.A04) == null) {
            dValueOf = null;
        } else {
            double d = (c10130Oj2.A03 + c10130Oj2.A02) - (c10130Oj3.A03 + c10130Oj3.A02);
            dValueOf = Double.valueOf(c209219x1.A02 - c209219x1.A08 <= 0 ? 0.0d : d / AbstractC93734aB.A07(r4));
        }
        if (c10130Oj3 == null || (c10130Oj = c209219x1.A04) == null) {
            dValueOf2 = null;
        } else {
            double d2 = (c10130Oj.A01 + c10130Oj.A00) - (c10130Oj3.A01 + c10130Oj3.A00);
            dValueOf2 = Double.valueOf(c209219x1.A02 - c209219x1.A08 <= 0 ? 0.0d : d2 / AbstractC93734aB.A07(r3));
        }
        ImmutableList immutableListA02 = c209659yG.A02();
        String str5 = c209219x1.A0G;
        switch (c209219x1.A0D.intValue()) {
            case 1:
                strA00 = AbstractC76793hO.A00(351);
                break;
            case 2:
                strA00 = AbstractC76793hO.A00(279);
                break;
            case 3:
                strA00 = AbstractC76793hO.A00(280);
                break;
            case 4:
                strA00 = "REAPPLY";
                break;
            case 5:
                strA00 = "COPLAY_GAME";
                break;
            case 6:
                strA00 = "USER_ACTION";
                break;
            case 7:
                strA00 = "END_CALL";
                break;
            case 8:
                strA00 = "PEER_ACTION";
                break;
            case 9:
                strA00 = AbstractC76793hO.A00(278);
                break;
            case 10:
                strA00 = AbstractC76793hO.A00(320);
                break;
            case 11:
                strA00 = AbstractC76793hO.A00(350);
                break;
            case 12:
                strA00 = "ASSISTANT";
                break;
            case 13:
                strA00 = "AUTO_REMOVE";
                break;
            case 14:
                strA00 = "PERSISTED";
                break;
            case 15:
                strA00 = "TEST_APPLICATION";
                break;
            case 16:
                strA00 = AbstractC76793hO.A00(339);
                break;
            case 17:
                strA00 = AbstractC76793hO.A00(283);
                break;
            default:
                strA00 = "CAMERA";
                break;
        }
        Integer num3 = c209219x1.A0E;
        if (num3 != null) {
            switch (num3.intValue()) {
                case 1:
                    str2 = "EFFECT_LINK";
                    break;
                case 2:
                    str2 = "EFFECT_FYP";
                    break;
                default:
                    str2 = "EFFECT_TRAY";
                    break;
            }
        }
        a1f.A01(immutableListA02, bool, Boolean.valueOf(c209659yG.A06()), dValueOf, dValueOf2, fValueOf, numValueOf, strA032, strA002, "kMNMediaFilterTypeMSQRDMask", strA03, strValueOf, str4, strA003, strA004, str5, strA00, str2, i, 0, j3);
        if (C0RG.A00 == num) {
            c199759cL = c209659yG.A00;
            String string = c8i3.toString();
            String string2 = enumC44898LAw.toString();
            C24750yX.A0G(fbUserSession, 0);
            agm = new AGN(strValueOf, string, str4, string2, strA00);
            str = "start_effect";
        } else {
            if (C0RG.A01 != num) {
                return;
            }
            c199759cL = c209659yG.A00;
            String string3 = c8i3.toString();
            String string4 = enumC44898LAw.toString();
            C24750yX.A0G(fbUserSession, 0);
            agm = new AGM(strValueOf, string3, str4, string4);
            str = "stop_effect";
        }
        ((C8p4) C273418w.A0D(c199759cL.A01)).A02(fbUserSession, agm, str, "EFFECT");
    }

    public int A01() {
        InterfaceC76673fl interfaceC76673fl = this.A03;
        return C8R2.A00((CallModel) ((C40561pr) C1C7.A03(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 68177)).A01().A05(CallModel.CONVERTER));
    }

    public ImmutableList A02() {
        InterfaceC76673fl interfaceC76673fl = this.A03;
        return ImmutableList.copyOf((Collection) C8R2.A07((CallModel) ((C40561pr) C1C7.A03(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 68177)).A01().A05(CallModel.CONVERTER)));
    }

    public String A03() {
        InterfaceC76673fl interfaceC76673fl = this.A03;
        C49W c49w = (C49W) C1C7.A03(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 65713);
        return c49w.BV1() ? ((C40531pn) c49w).A0j : "";
    }

    public void A04(FbUserSession fbUserSession, String str, String str2) {
        if (A06()) {
            return;
        }
        InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) C1C7.A03(this.A03, fbUserSession, 65971);
        ((C35261ff) C272118f.A01(16661)).A01(AbstractC10760Rg.A0Z("rtc_notification_shown.", str));
        HashMap mapA00 = AbstractC185028n2.A00("name", str2);
        AbstractC165637oT.A0n().A01(((C191188zH) interfaceC22288Aj8).A01, new AGJ(mapA00, "NOTIFICATION_SHOWN_"), AbstractC10760Rg.A0Z("NOTIFICATION_SHOWN_", str));
    }

    public void A05(String str, String str2) {
        if (A06()) {
            return;
        }
        ((C35261ff) C272118f.A01(16661)).A01(AbstractC10760Rg.A0x("rtc_notification_failed_to_show.", str, "_", str2));
    }

    public final boolean A06() {
        CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) AbstractC186988qx.A04(CryptoE2eeModel.CONVERTER, this.A04.A01());
        return cryptoE2eeModel != null && cryptoE2eeModel.mode == 2;
    }

    public boolean A07(EffectItem effectItem) {
        return (effectItem.A04() || effectItem.A07() || !A06() || C18N.A1X((InterfaceC88924Cq) ((C205379ol) AbstractC272018e.A09(this.A03, 67101)).A00.get(), 36316577007938790L)) ? false : true;
    }

    public boolean A08(EffectItem effectItem) {
        InterfaceC76673fl interfaceC76673fl = this.A03;
        AbstractC272018e.A09(interfaceC76673fl, 69391);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552));
        if (A06()) {
            return true;
        }
        return (effectItem.A04() || effectItem.A07()) && C18N.A1X(C1CO.A0A(fbUserSessionA08), 36313901246848948L);
    }
}

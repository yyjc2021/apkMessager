package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Ja3 */
/* loaded from: classes8.dex */
public final class C40973Ja3 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(FbUserSession fbUserSession, EnumC39761IuU enumC39761IuU, EnumC39821IvS enumC39821IvS, Boolean bool, Integer num, Integer num2, Integer num3, String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, long j, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, num, str, num2);
        C24750yX.A0G(num3, 15);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(985));
        C37657HuW c37657HuW = new C37657HuW();
        c37657HuW.A06("sticker_template_id", Long.valueOf(j));
        AbstractC36441HSw.A0V(c37657HuW, i, i5);
        AbstractC42029Ju9.A06(c37657HuW, num2, i2, i3);
        AbstractC36439HSu.A1J(c37657HuW, "", str2, i4);
        c37657HuW.A07("sticker_id", str3);
        c37657HuW.A03("is_social_sticker", bool);
        AbstractC36437HSs.A1N(c37657HuW, z);
        c37657HuW.A07("sticker_usage_type", num3.intValue() != 1 ? "story" : "message_thread");
        AbstractC42029Ju9.A05(c37657HuW, enumC39761IuU, enumC39821IvS);
        if (c62112rgA0A.isSampled()) {
            AbstractC42029Ju9.A03(c37657HuW, c62112rgA0A, num, str);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(FbUserSession fbUserSession, EnumC39761IuU enumC39761IuU, EnumC39821IvS enumC39821IvS, Integer num, Integer num2, Integer num3, String str, String str2, int i, int i2, int i3, int i4, int i5, long j) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, num, str, num2);
        C24750yX.A0G(num3, 13);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "avatar_stickers_measurement_avatar_sticker_tray_preview");
        C37659HuY c37659HuY = new C37659HuY();
        AbstractC42029Ju9.A04(c37659HuY, enumC39761IuU);
        c37659HuY.A06("sticker_template_id", Long.valueOf(j));
        AbstractC42029Ju9.A06(c37659HuY, num2, i2, i3);
        AbstractC36441HSw.A0V(c37659HuY, i, i4);
        AbstractC36439HSu.A1J(c37659HuY, "", str2, i5);
        c37659HuY.A07("sticker_usage_type", num3.intValue() != 1 ? "story" : "message_thread");
        if (AbstractC36436HSr.A1Y(c37659HuY, c62112rgA0A, AbstractC165597oP.A00(43), AbstractC42029Ju9.A02(enumC39821IvS))) {
            AbstractC42029Ju9.A03(c37659HuY, c62112rgA0A, num, str);
            c62112rgA0A.Beo();
        }
    }

    public final void A02(EnumC39761IuU enumC39761IuU, EnumC39821IvS enumC39821IvS, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(986));
        C37658HuX c37658HuX = new C37658HuX();
        AbstractC42029Ju9.A05(c37658HuX, enumC39761IuU, enumC39821IvS);
        if (c62112rgA0A.isSampled()) {
            AbstractC36439HSu.A1I(c37658HuX, c62112rgA0A, str);
            c62112rgA0A.Beo();
        }
    }

    public final void A03(Integer num, String str, int i, int i2, int i3) {
        AbstractC93754aD.A1K(num, str);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(984));
        C37656HuV c37656HuV = new C37656HuV();
        AbstractC36441HSw.A0V(c37656HuV, i, i3);
        AbstractC36438HSt.A1G(c37656HuV, i2);
        if (AbstractC36436HSr.A1Y(c37656HuV, c62112rgA0A, "search_query", "")) {
            AbstractC42029Ju9.A03(c37656HuV, c62112rgA0A, num, str);
            c62112rgA0A.Beo();
        }
    }
}

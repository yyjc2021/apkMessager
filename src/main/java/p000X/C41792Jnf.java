package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashSet;

/* renamed from: X.Jnf */
/* loaded from: classes8.dex */
public final class C41792Jnf {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public String A07;
    public HashSet A08;
    public String A09;

    private final String A00() {
        Integer num;
        C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A03)).A00;
        if (c141366jS == null || (num = c141366jS.A03) == null) {
            return null;
        }
        return num == C0RG.A01 ? "2" : ConstantsKt.CAMERA_ID_BACK;
    }

    public static final boolean A01(C41792Jnf c41792Jnf) {
        return ((C209329xN) C273418w.A0D(c41792Jnf.A01)).A01 == C0RG.A02;
    }

    public final void A02(FbUserSession fbUserSession, Sticker sticker, String str, String str2, int i, int i2, int i3, long j, boolean z, boolean z2) {
        C62112rg c62112rgA0A;
        Long lA0g;
        AbstractC93754aD.A1K(fbUserSession, sticker);
        C24750yX.A0G(str, 7);
        Integer num = AbstractC18130li.A0Q(str) ? C0RG.A00 : C0RG.A01;
        if (!z) {
            C273418w.A0G(this.A04);
            Integer num2 = C0RG.A0C;
            String str3 = this.A07;
            if (str3 != null) {
                Integer num3 = sticker.A01 != null ? C0RG.A00 : C0RG.A01;
                EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
                C273418w.A0G(this.A06);
                boolean zA1W = C18O.A1W(sticker.A0A, EnumC143496nE.AVATAR);
                C273418w.A0G(this.A06);
                boolean zA01 = C174048Ar.A01(sticker);
                C273418w.A0G(this.A06);
                boolean zA00 = C174048Ar.A00(sticker);
                String strA00 = A00();
                C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A03)).A00;
                String strA0r = c141366jS != null ? AbstractC165617oR.A0r(c141366jS.A02) : null;
                C18P.A1J(num2, num3);
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 36319798233743025L)) {
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(993));
                    C37666Huf c37666Huf = new C37666Huf();
                    c37666Huf.A06("avatar_results_size", AbstractC42029Ju9.A00(c37666Huf, num2, str3, i2));
                    AbstractC42029Ju9.A04(c37666Huf, enumC39761IuU);
                    AbstractC42029Ju9.A09(c37666Huf, num3, zA1W, zA01, zA00);
                    c37666Huf.A06("page_number", C18O.A0Z());
                    AbstractC36438HSt.A1G(c37666Huf, i);
                    AbstractC36437HSs.A1N(c37666Huf, z2);
                    C1BN.A0A();
                    AbstractC36438HSt.A1H(c37666Huf, strA00, strA0r, C18N.A1X(C1CO.A08(), 36319798233808562L) ? 1 : 0);
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7h(c37666Huf, "event_data");
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
                return;
            }
            C24750yX.A0O("traySessionId");
            throw C0RU.createAndThrow();
        }
        C40594JKk c40594JKk = (C40594JKk) C273418w.A0D(this.A05);
        String str4 = this.A07;
        if (str4 != null) {
            String str5 = ((C209329xN) C273418w.A0D(this.A01)).A02;
            String strA002 = ((C1719780x) C273418w.A0D(this.A02)).A00();
            Integer num4 = sticker.A01 != null ? C0RG.A00 : C0RG.A01;
            EnumC39761IuU enumC39761IuU2 = EnumC39761IuU.A02;
            String strA003 = sticker.A00();
            long jLongValue = (strA003 == null || (lA0g = AbstractC18180ln.A0g(strA003)) == null) ? 0L : lA0g.longValue();
            Integer num5 = C0RG.A01;
            boolean zA012 = A01(this);
            C273418w.A0G(this.A06);
            boolean zA013 = C174048Ar.A01(sticker);
            AvatarStickerMetadata avatarStickerMetadata = sticker.A0B;
            String str6 = avatarStickerMetadata != null ? avatarStickerMetadata.A03 : null;
            String strA0r2 = AbstractC93744aC.A0r(str);
            C18O.A1N(num, 1, num4);
            C24750yX.A0G(num5, 14);
            c62112rgA0A = C18O.A0A(C273418w.A03(c40594JKk.A00), C18M.A00(1014));
            C37681Huu c37681Huu = new C37681Huu();
            AbstractC42029Ju9.A07(c37681Huu, num4, i3, jLongValue);
            AbstractC42029Ju9.A04(c37681Huu, enumC39761IuU2);
            c37681Huu.A07("sticker_usage_type", num5.intValue() != 1 ? "story" : "message_thread");
            c37681Huu.A06("sticker_usage_id", Long.valueOf(j));
            AbstractC36437HSs.A1M(c37681Huu, zA012);
            c37681Huu.A07("search_query", strA0r2);
            c37681Huu.A07("sticker_template_name", str6);
            c37681Huu.A03("is_social_sticker", Boolean.valueOf(zA013));
            c37681Huu.A07("sticker_usage_id_extra", null);
            c37681Huu.A06("total_avatar_stickers", C18N.A0l(i2));
            c37681Huu.A07("tray_section", str2);
            c37681Huu.A07("composer_text_input_session_id", strA002);
            c37681Huu.A07("composer_session_id", str5);
            AbstractC36437HSs.A1N(c37681Huu, z2);
            if (c62112rgA0A.isSampled()) {
                AbstractC42029Ju9.A03(c37681Huu, c62112rgA0A, num, str4);
                c62112rgA0A.Beo();
                return;
            }
            return;
        }
        C24750yX.A0O("traySessionId");
        throw C0RU.createAndThrow();
    }

    public final void A03(Sticker sticker, String str, String str2, int i, int i2, int i3, boolean z, boolean z2) {
        C62112rg c62112rgA0A;
        Long lA0g;
        Long lA0g2;
        C18O.A1N(sticker, 1, str);
        Integer num = AbstractC18130li.A0Q(str) ? C0RG.A00 : C0RG.A01;
        String str3 = this.A07;
        if (str3 != null) {
            if (!str3.equals(this.A09)) {
                this.A09 = str3;
                this.A08.clear();
            }
            HashSet hashSet = this.A08;
            String str4 = sticker.A0D;
            if (hashSet.contains(str4)) {
                return;
            }
            hashSet.add(str4);
            long jLongValue = 0;
            if (z) {
                C40594JKk c40594JKk = (C40594JKk) C273418w.A0D(this.A05);
                FbUserSession fbUserSession = this.A00;
                String str5 = this.A07;
                if (str5 != null) {
                    String str6 = ((C209329xN) C273418w.A0D(this.A01)).A02;
                    String strA00 = ((C1719780x) C273418w.A0D(this.A02)).A00();
                    Integer num2 = sticker.A01 != null ? C0RG.A00 : C0RG.A01;
                    String strA002 = sticker.A00();
                    long jLongValue2 = (strA002 == null || (lA0g2 = AbstractC18180ln.A0g(strA002)) == null) ? 0L : lA0g2.longValue();
                    C273418w.A0G(this.A06);
                    boolean zA01 = C174048Ar.A01(sticker);
                    AvatarStickerMetadata avatarStickerMetadata = sticker.A0B;
                    String str7 = avatarStickerMetadata != null ? avatarStickerMetadata.A03 : null;
                    String strA0r = AbstractC93744aC.A0r(str);
                    boolean zA012 = A01(this);
                    Boolean boolValueOf = Boolean.valueOf(zA01);
                    C24750yX.A0G(fbUserSession, 0);
                    C24750yX.A0H(num, 1, strA0r);
                    C24750yX.A0G(num2, 6);
                    c62112rgA0A = C18O.A0A(C273418w.A03(c40594JKk.A00), C18M.A00(1011));
                    C37678Hur c37678Hur = new C37678Hur();
                    c37678Hur.A06("sticker_template_id", Long.valueOf(jLongValue2));
                    AbstractC42029Ju9.A08(c37678Hur, num2, 0L, i3);
                    c37678Hur.A06("total_avatar_stickers", C18N.A0l(i2));
                    AbstractC36437HSs.A1M(c37678Hur, zA012);
                    AbstractC36439HSu.A1J(c37678Hur, strA0r, str7, i);
                    c37678Hur.A07("sticker_id", str4);
                    c37678Hur.A03("is_social_sticker", boolValueOf);
                    AbstractC36437HSs.A1N(c37678Hur, z2);
                    c37678Hur.A07("tray_section", str2);
                    c37678Hur.A07("composer_text_input_session_id", strA00);
                    if (AbstractC36436HSr.A1Y(c37678Hur, c62112rgA0A, "composer_session_id", str6)) {
                        AbstractC42029Ju9.A03(c37678Hur, c62112rgA0A, num, str5);
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
            } else {
                C273418w.A0G(this.A04);
                FbUserSession fbUserSession2 = this.A00;
                Integer num3 = C0RG.A0C;
                String str8 = this.A07;
                if (str8 != null) {
                    Integer num4 = sticker.A01 != null ? C0RG.A00 : C0RG.A01;
                    C273418w.A0G(this.A06);
                    boolean zA1W = C18O.A1W(sticker.A0A, EnumC143496nE.AVATAR);
                    C273418w.A0G(this.A06);
                    Boolean boolValueOf2 = Boolean.valueOf(C174048Ar.A01(sticker));
                    C273418w.A0G(this.A06);
                    Boolean boolValueOf3 = Boolean.valueOf(C174048Ar.A00(sticker));
                    String strA003 = sticker.A00();
                    if (strA003 != null && (lA0g = AbstractC18180ln.A0g(strA003)) != null) {
                        jLongValue = lA0g.longValue();
                    }
                    Long lValueOf = Long.valueOf(jLongValue);
                    AvatarStickerMetadata avatarStickerMetadata2 = sticker.A0B;
                    String str9 = avatarStickerMetadata2 != null ? avatarStickerMetadata2.A03 : null;
                    String strA004 = A00();
                    C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A03)).A00;
                    String strA0r2 = c141366jS != null ? AbstractC165617oR.A0r(c141366jS.A02) : null;
                    AbstractC22360AkL.A0x(0, 1, fbUserSession2, num3, num4);
                    C1BN.A0A();
                    if (C18N.A1X(C1CO.A08(), 36319798233743025L)) {
                        c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(991));
                        C37664Hud c37664Hud = new C37664Hud();
                        c37664Hud.A06("avatar_results_size", AbstractC42029Ju9.A00(c37664Hud, num3, str8, i2));
                        c37664Hud.A07("referrer_surface", "message_thread");
                        c37664Hud.A06("sticker_rank", C18N.A0l(i3));
                        c37664Hud.A07("sticker_type", num4.intValue() != 0 ? "static" : "animated_sticker");
                        c37664Hud.A03("is_avatar_sticker", Boolean.valueOf(zA1W));
                        c37664Hud.A03("is_social_sticker", boolValueOf2);
                        c37664Hud.A03("is_instant_avatar_sticker", boolValueOf3);
                        AbstractC36437HSs.A1N(c37664Hud, z2);
                        c37664Hud.A06("page_number", C18O.A0Z());
                        AbstractC36438HSt.A1G(c37664Hud, i);
                        c37664Hud.A06("media_template_id", lValueOf);
                        c37664Hud.A07("media_template_name", str9);
                        C1BN.A0A();
                        AbstractC36438HSt.A1H(c37664Hud, strA004, strA0r2, C18N.A1X(C1CO.A08(), 36319798233808562L) ? 1 : 0);
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7h(c37664Hud, "event_data");
                            c62112rgA0A.Beo();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        C24750yX.A0O("traySessionId");
        throw C0RU.createAndThrow();
    }

    public final void A04(boolean z) {
        C62112rg c62112rgA0A;
        if (z) {
            C40594JKk c40594JKk = (C40594JKk) C273418w.A0D(this.A05);
            String str = this.A07;
            if (str != null) {
                String str2 = ((C209329xN) C273418w.A0D(this.A01)).A02;
                String strA00 = ((C1719780x) C273418w.A0D(this.A02)).A00();
                EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
                EnumC39821IvS enumC39821IvS = EnumC39821IvS.A04;
                boolean zA01 = A01(this);
                c62112rgA0A = C18O.A0A(C273418w.A03(c40594JKk.A00), C18M.A00(1012));
                C37679Hus c37679Hus = new C37679Hus();
                AbstractC42029Ju9.A05(c37679Hus, enumC39761IuU, enumC39821IvS);
                AbstractC36437HSs.A1M(c37679Hus, zA01);
                c37679Hus.A07("composer_text_input_session_id", strA00);
                if (AbstractC36436HSr.A1Y(c37679Hus, c62112rgA0A, "composer_session_id", str2)) {
                    AbstractC36439HSu.A1I(c37679Hus, c62112rgA0A, str);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            C24750yX.A0O("traySessionId");
            throw C0RU.createAndThrow();
        }
        C273418w.A0G(this.A04);
        FbUserSession fbUserSession = this.A00;
        String str3 = this.A07;
        if (str3 != null) {
            EnumC39761IuU enumC39761IuU2 = EnumC39761IuU.A02;
            String strA002 = A00();
            C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A03)).A00;
            String strA0r = c141366jS != null ? AbstractC165617oR.A0r(c141366jS.A02) : null;
            C24750yX.A0G(fbUserSession, 0);
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36319798233743025L)) {
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(992));
                C37665Hue c37665Hue = new C37665Hue();
                c37665Hue.A07("avatar_session_id", str3);
                c37665Hue.A07("product", "e2ee_ranking");
                c37665Hue.A06("avatar_results_size", C18O.A0Z());
                AbstractC42029Ju9.A04(c37665Hue, enumC39761IuU2);
                C1BN.A0A();
                AbstractC36438HSt.A1H(c37665Hue, strA002, strA0r, C18N.A1X(C1CO.A08(), 36319798233808562L) ? 1 : 0);
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7h(c37665Hue, "event_data");
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            return;
        }
        C24750yX.A0O("traySessionId");
        throw C0RU.createAndThrow();
    }

    public final void A05(boolean z, String str) {
        C24750yX.A0G(str, 1);
        if (z) {
            C40594JKk c40594JKk = (C40594JKk) C273418w.A0D(this.A05);
            String str2 = this.A07;
            if (str2 == null) {
                C24750yX.A0O("traySessionId");
                throw C0RU.createAndThrow();
            }
            String str3 = ((C209329xN) C273418w.A0D(this.A01)).A02;
            String strA00 = ((C1719780x) C273418w.A0D(this.A02)).A00();
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40594JKk.A00), C18M.A00(1010));
            C37677Huq c37677Huq = new C37677Huq();
            c37677Huq.A07("search_query", str);
            c37677Huq.A07("composer_text_input_session_id", strA00);
            if (AbstractC36436HSr.A1Y(c37677Huq, c62112rgA0A, "composer_session_id", str3)) {
                AbstractC36439HSu.A1I(c37677Huq, c62112rgA0A, str2);
                c62112rgA0A.Beo();
            }
        }
        this.A07 = C18O.A0e();
    }
}

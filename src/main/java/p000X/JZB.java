package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;

/* loaded from: classes8.dex */
public final class JZB {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final String A00(EnumC39902Iwl enumC39902Iwl) {
        switch (enumC39902Iwl) {
            case ANIMATION:
                return "ANIMATION";
            case STICKER:
                return "STICKER";
            case GIF_STICKER_FROM_GIPHY:
                return "GIF_STICKER_FROM_GIPHY";
            case GIF_FOR_AR_PLATFORM:
                return "GIF_FOR_AR_PLATFORM";
            case GIF_KEYBOARD_TINCAN:
                return "GIF_KEYBOARD_TINCAN";
            case GIF_SUPPORTED_IN_E2EE:
                return "GIF_SUPPORTED_IN_E2EE";
            case AVATAR_STICKER:
                return "AVATAR_STICKER";
            case GENERATED_STICKER:
                return "GENERATED_STICKER";
            case STICKER_SUGGESTIONS:
                return "STICKER_SUGGESTIONS";
            default:
                throw C18N.A16();
        }
    }

    public final void A01(ThreadKey threadKey, Sticker sticker, EnumC39902Iwl enumC39902Iwl, Boolean bool, String str, int i, int i2, int i3) {
        ((C41792Jnf) C273418w.A0D(this.A02)).A03(sticker, str, A00(enumC39902Iwl), i, i2, i3, true, false);
        C41620Jka c41620Jka = (C41620Jka) C273418w.A0D(this.A03);
        long j = i3;
        if (C41620Jka.A01(c41620Jka)) {
            return;
        }
        EnumC143496nE enumC143496nE = sticker.A0A;
        String strA00 = sticker.A0D;
        CO5 co5 = CO5.A0N;
        EnumC143496nE enumC143496nE2 = EnumC143496nE.AVATAR;
        if (enumC143496nE == enumC143496nE2) {
            strA00 = sticker.A00();
            if (strA00 == null) {
                strA00 = strA00;
            }
            co5 = CO5.A0H;
        }
        if (c41620Jka.A04.contains(strA00)) {
            return;
        }
        if (enumC143496nE != EnumC143496nE.PAIR_AI_GENERATED) {
            if (enumC143496nE != enumC143496nE2) {
                return;
            }
            C273418w.A0G(c41620Jka.A02);
            if (!C18N.A1X(C1CO.A0B(c41620Jka.A00, 0), 36310757328815449L)) {
                return;
            }
        }
        c41620Jka.A04.add(strA00);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "msg_impression_sticker");
        if (c62112rgA0A.isSampled()) {
            AbstractC36435HSq.A1T(c62112rgA0A, c41620Jka.A03);
            c62112rgA0A.A5q(co5, "send_source");
            c62112rgA0A.A6X("absolute_position", Long.valueOf(j));
            c62112rgA0A.A0D("is_download");
            c62112rgA0A.A7f("search_query", str);
            String str2 = sticker.A0F;
            c62112rgA0A.A7f("item_collection_id", str2);
            c62112rgA0A.A7f("item_id", strA00);
            c62112rgA0A.A5q(AbstractC202349io.A00(enumC143496nE, str2), "sticker_type");
            AbstractC36441HSw.A0W(c62112rgA0A, bool, C41620Jka.A00(threadKey, c41620Jka));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(ThreadKey threadKey, Sticker sticker, EnumC39902Iwl enumC39902Iwl, Boolean bool, String str, int i, int i2, int i3) {
        String str2;
        ((C41792Jnf) C273418w.A0D(this.A02)).A02(this.A00, sticker, str, A00(enumC39902Iwl), i, i2, i3, threadKey != null ? threadKey.A04 : 0L, true, false);
        C41620Jka c41620Jka = (C41620Jka) C273418w.A0D(this.A03);
        String str3 = sticker.A0D;
        String str4 = sticker.A0F;
        boolean zA0Q = AbstractC18130li.A0Q(str);
        EnumC143496nE enumC143496nE = sticker.A0A;
        boolean zA1W = C18O.A1W(enumC143496nE, EnumC143496nE.AVATAR);
        String strA00 = ((C208809w7) C273418w.A0D(this.A01)).A00(sticker);
        C24750yX.A0H(str3, 1, str4);
        if (C41620Jka.A01(c41620Jka)) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC165597oP.A00(24));
        if (c62112rgA0A.isSampled()) {
            AbstractC36435HSq.A1T(c62112rgA0A, c41620Jka.A03);
            c62112rgA0A.A5q(zA1W ? CO5.A0H : zA0Q ? CO5.A0P : CO5.A0N, "send_source");
            c62112rgA0A.A7f("item_id", str3);
            c62112rgA0A.A7f("item_collection_id", "");
            if (strA00 != null) {
                switch (strA00.hashCode()) {
                    case -1446666299:
                        str2 = "keyframes";
                        if (!strA00.equals(str2)) {
                            str2 = null;
                            break;
                        }
                        break;
                    case -1096937569:
                        str2 = "lottie";
                        if (!strA00.equals(str2)) {
                        }
                        break;
                    case 111145:
                        str2 = "png";
                        if (!strA00.equals(str2)) {
                        }
                        break;
                    case 3645340:
                        str2 = "webp";
                        if (!strA00.equals(str2)) {
                        }
                        break;
                }
            }
            c62112rgA0A.A7f("format", str2);
            c62112rgA0A.A5q(AbstractC202349io.A00(enumC143496nE, str4), "sticker_type");
            c62112rgA0A.A7f("search_query", str);
            AbstractC93734aB.A1K(AbstractC202359ip.A00(threadKey, true), c62112rgA0A);
            AbstractC36441HSw.A0W(c62112rgA0A, bool, C41620Jka.A00(threadKey, c41620Jka));
        }
    }

    public final void A03(Sticker sticker, String str, int i, int i2) {
        Long lA0g;
        C41792Jnf c41792Jnf = (C41792Jnf) C273418w.A0D(this.A02);
        C40594JKk c40594JKk = (C40594JKk) C273418w.A0D(c41792Jnf.A05);
        Integer num = AbstractC18130li.A0Q(str) ? C0RG.A00 : C0RG.A01;
        String str2 = c41792Jnf.A07;
        if (str2 == null) {
            C24750yX.A0O("traySessionId");
            throw C0RU.createAndThrow();
        }
        String str3 = ((C209329xN) C273418w.A0D(c41792Jnf.A01)).A02;
        String strA00 = ((C1719780x) C273418w.A0D(c41792Jnf.A02)).A00();
        Integer num2 = sticker.A01 != null ? C0RG.A00 : C0RG.A01;
        EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
        String strA002 = sticker.A00();
        long jLongValue = (strA002 == null || (lA0g = AbstractC18180ln.A0g(strA002)) == null) ? 0L : lA0g.longValue();
        boolean zA01 = C41792Jnf.A01(c41792Jnf);
        AvatarStickerMetadata avatarStickerMetadata = sticker.A0B;
        String str4 = avatarStickerMetadata != null ? avatarStickerMetadata.A03 : null;
        String strA0r = AbstractC93744aC.A0r(str);
        C24750yX.A0I(num, strA0r);
        C24750yX.A0G(num2, 5);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40594JKk.A00), C18M.A00(1013));
        C37680Hut c37680Hut = new C37680Hut();
        AbstractC42029Ju9.A04(c37680Hut, enumC39761IuU);
        AbstractC42029Ju9.A07(c37680Hut, num2, i2, jLongValue);
        AbstractC36437HSs.A1M(c37680Hut, zA01);
        AbstractC36439HSu.A1J(c37680Hut, strA0r, str4, i);
        c37680Hut.A07("composer_text_input_session_id", strA00);
        if (AbstractC36436HSr.A1Y(c37680Hut, c62112rgA0A, "composer_session_id", str3)) {
            AbstractC42029Ju9.A03(c37680Hut, c62112rgA0A, num, str2);
            c62112rgA0A.Beo();
        }
    }
}

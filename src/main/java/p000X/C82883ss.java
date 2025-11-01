package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.3ss */
/* loaded from: classes3.dex */
public final class C82883ss {
    public final C2A7 A03 = (C2A7) C272118f.A01(16759);
    public final C82893st A00 = (C82893st) C272118f.A01(32874);
    public final C82903su A02 = (C82903su) C272118f.A01(32875);
    public final C0M4 A01 = new C271818c(99625);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4DA A00(C82883ss c82883ss, Message message) {
        C5VO c5vo;
        C4ID c4id = C4ID.$redex_init_class;
        C2A9 c2a9A04 = message.A04();
        switch (c2a9A04.ordinal()) {
            case 1:
            case 28:
            case 29:
                if (message.A1w == null) {
                    ImmutableList immutableList = message.A10;
                    if (immutableList.size() != 1 || ((Attachment) immutableList.get(0)).A04 != EnumC55002cn.SELFIE_STICKER) {
                        ImmutableList immutableListA01 = C4IA.A01(message);
                        if (immutableListA01.size() != 1 || ((MediaResource) immutableListA01.get(0)).A0R != C5VO.A0H) {
                            C82893st c82893st = c82883ss.A00;
                            if (c82893st.A03(message)) {
                                return C4DA.PHOTOS;
                            }
                            if (C82893st.A01(message)) {
                                return C4DA.VIDEO_CLIP;
                            }
                            if (immutableList.size() == 1) {
                                c82893st.A00.get();
                                Attachment attachment = (Attachment) immutableList.get(0);
                                String str = attachment.A0I;
                                String str2 = attachment.A0N;
                                if (str2 == null || !str2.startsWith("audio/") || str == null) {
                                    if (immutableListA01.size() != 1 || ((c5vo = ((MediaResource) immutableListA01.get(0)).A0R) != C5VO.A04 && c5vo != C5VO.A05)) {
                                        return c82893st.A02(message) ? C4DA.PAYMENT : message.A07 != null ? C4DA.COMMERCE : C4DA.NORMAL;
                                    }
                                }
                            }
                            return C4DA.AUDIO_CLIP;
                        }
                    }
                }
                return C4DA.STICKER;
            case 2:
            case 3:
                return C4DA.GROUP_MEMBERSHIP_CHANGE;
            case 4:
                return C4DA.GROUP_NAME_CHANGE;
            case 5:
            case 8:
                return C4DA.GROUP_IMAGE_CHANGE;
            case 6:
            case 7:
                return C4DA.VIDEO_CALL;
            case 9:
            case 11:
            case 12:
            case 13:
            case 17:
            case 18:
            case 19:
            case 22:
                return C4DA.ADMIN;
            case 10:
            case 23:
                return C4DA.CALL_LOG;
            case 14:
            case 15:
            case 16:
                return C4DA.VOIP_CALL;
            case 20:
            case 21:
                return C4DA.TELEPHONE_COMMUNICATION_LOG;
            case 24:
            case 26:
            case 27:
            default:
                C18960nH.A0P("MessageClassifier", "Unexpected message type: %s", c2a9A04.name());
                return C4DA.UNKNOWN;
            case 25:
                return C4DA.TYPING_INDICATOR;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A01(FbUserSession fbUserSession, Message message) {
        String str;
        ImmutableList immutableList = message.A19;
        String strA0Z = "h";
        if ((immutableList == null || immutableList.isEmpty()) && message.A0S == null) {
            String str2 = message.A1w;
            if (AbstractC29281Ij.A09(str2)) {
                ImmutableList immutableList2 = message.A10;
                strA0Z = "i";
                str = "f";
                if (immutableList2 == null || immutableList2.isEmpty()) {
                    ImmutableList immutableList3 = message.A18;
                    if (immutableList3 == null || immutableList3.isEmpty()) {
                        str = "t";
                    } else {
                        MediaResource mediaResource = (MediaResource) immutableList3.get(0);
                        C5VO c5vo = mediaResource.A0R;
                        if (c5vo == C5VO.A04) {
                            strA0Z = "a";
                        } else if (c5vo == C5VO.A0I) {
                            strA0Z = "v";
                        } else if (c5vo == C5VO.A0G) {
                            if (mediaResource.A03()) {
                                strA0Z = "g";
                            }
                        }
                    }
                } else {
                    Attachment attachment = (Attachment) immutableList2.get(0);
                    String str3 = attachment.A0I;
                    String str4 = attachment.A0N;
                    if (str4 != null) {
                        if (!str4.startsWith("audio/") || str3 == null) {
                            if (str4.startsWith("video/")) {
                            }
                        }
                        strA0Z = "a";
                    }
                    if (!C82903su.A00(attachment)) {
                        if (!C82903su.A01(attachment)) {
                        }
                    }
                }
            } else {
                str = (AbstractC93724aA.A00(228).equals(str2) || AbstractC93724aA.A00(19).equals(str2) || AbstractC93724aA.A00(229).equals(str2) || AbstractC93724aA.A00(230).equals(str2)) ? OG9.__redex_internal_original_name : MDp.__redex_internal_original_name;
            }
            strA0Z = str;
        }
        C868442g c868442g = (C868442g) this.A01.get();
        ThreadKey threadKey = message.A0V;
        if (c868442g.A02(fbUserSession, threadKey)) {
            strA0Z = AbstractC10760Rg.A0Z("m", strA0Z);
        }
        return ThreadKey.A0t(threadKey) ? AbstractC10760Rg.A0Z(MDo.__redex_internal_original_name, strA0Z) : strA0Z;
    }

    public boolean A02(Message message) {
        C4DA c4daA00 = A00(this, message);
        if (c4daA00 == C4DA.GROUP_MEMBERSHIP_CHANGE || c4daA00 == C4DA.GROUP_NAME_CHANGE || c4daA00 == C4DA.GROUP_IMAGE_CHANGE) {
            return true;
        }
        ImmutableList immutableList = C2A7.A06;
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (!(genericAdminMessageInfo != null ? C2A7.A0W(message) : false) && !this.A03.A13(message) && (genericAdminMessageInfo == null || (!C2A7.A0J(message) && !C2A7.A0f(message) && !C2A7.A0g(message) && !C2A7.A0h(message) && !C2A7.A0e(message) && !"MN_REF_SEND_TEXT".equals(genericAdminMessageInfo.A09)))) {
            ImmutableMap immutableMap = message.A1B;
            if (!immutableMap.containsValue("chex:c2c") && !immutableMap.containsValue("marketplace:care") && c4daA00 == C4DA.ADMIN) {
                return true;
            }
        }
        return false;
    }
}

package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FMu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32502FMu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32502FMu[] A01;
    public static final EnumC32502FMu A02;
    public static final EnumC32502FMu A03;
    public static final EnumC32502FMu A04;
    public static final EnumC32502FMu A05;
    public static final EnumC32502FMu A06;
    public static final EnumC32502FMu A07;
    public static final EnumC32502FMu A08;
    public static final EnumC32502FMu A09;
    public static final EnumC32502FMu A0A;
    public static final EnumC32502FMu A0B;
    public static final EnumC32502FMu A0C;
    public static final EnumC32502FMu A0D;
    public static final EnumC32502FMu A0E;
    public static final EnumC32502FMu A0F;
    public static final EnumC32502FMu A0G;
    public static final EnumC32502FMu A0H;
    public static final EnumC32502FMu A0I;
    public static final EnumC32502FMu A0J;
    public final String text;

    static {
        EnumC32502FMu enumC32502FMu = new EnumC32502FMu(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, XplatRemoteAsset.UNKNOWN);
        A0I = enumC32502FMu;
        EnumC32502FMu enumC32502FMu2 = new EnumC32502FMu("EMPTY_THREAD", 1, "empty_thread");
        A07 = enumC32502FMu2;
        EnumC32502FMu enumC32502FMu3 = new EnumC32502FMu("BLOCKED_PEOPLE", 2, "blocked_people");
        A02 = enumC32502FMu3;
        EnumC32502FMu enumC32502FMu4 = new EnumC32502FMu("CANONICAL_THREAD", 3, "canonical_thread");
        A03 = enumC32502FMu4;
        EnumC32502FMu enumC32502FMu5 = new EnumC32502FMu("GROUP_THREAD", 4, "group_thread");
        A08 = enumC32502FMu5;
        EnumC32502FMu enumC32502FMu6 = new EnumC32502FMu("STORY", 5, "story");
        A0G = enumC32502FMu6;
        EnumC32502FMu enumC32502FMu7 = new EnumC32502FMu("PAGE", 6, "page");
        A0C = enumC32502FMu7;
        EnumC32502FMu enumC32502FMu8 = new EnumC32502FMu("USER", 7, "user");
        A0J = enumC32502FMu8;
        EnumC32502FMu enumC32502FMu9 = new EnumC32502FMu("INCOMING_CALL", 8, "incoming_call");
        A09 = enumC32502FMu9;
        EnumC32502FMu enumC32502FMu10 = new EnumC32502FMu("ONGOING_CALL", 9, "ongoing_call");
        A0B = enumC32502FMu10;
        EnumC32502FMu enumC32502FMu11 = new EnumC32502FMu("POST_CALL", 10, "post_call");
        A0D = enumC32502FMu11;
        EnumC32502FMu enumC32502FMu12 = new EnumC32502FMu("OFFLINE_RETRIES", 11, "offline_retries");
        A0A = enumC32502FMu12;
        EnumC32502FMu enumC32502FMu13 = new EnumC32502FMu("SUPPORT_INBOX", 12, "support_inbox");
        A0H = enumC32502FMu13;
        EnumC32502FMu enumC32502FMu14 = new EnumC32502FMu("DISAPPEARING_THREAD", 13, "disappearing_thread");
        A06 = enumC32502FMu14;
        EnumC32502FMu enumC32502FMu15 = new EnumC32502FMu("SECURE_OVER_WA_CANONICAL", 14, "secure_over_wa_canonical");
        A0E = enumC32502FMu15;
        EnumC32502FMu enumC32502FMu16 = new EnumC32502FMu("SECURE_OVER_WA_GROUP", 15, "secure_over_wa_group");
        A0F = enumC32502FMu16;
        EnumC32502FMu enumC32502FMu17 = new EnumC32502FMu("CONTACT_MANAGER", 16, "contact_manager");
        A05 = enumC32502FMu17;
        EnumC32502FMu enumC32502FMu18 = new EnumC32502FMu("COMMUNITY_CHANNEL", 17, "community_channel");
        A04 = enumC32502FMu18;
        EnumC32502FMu[] enumC32502FMuArr = {enumC32502FMu, enumC32502FMu2, enumC32502FMu3, enumC32502FMu4, enumC32502FMu5, enumC32502FMu6, enumC32502FMu7, enumC32502FMu8, enumC32502FMu9, enumC32502FMu10, enumC32502FMu11, enumC32502FMu12, enumC32502FMu13, enumC32502FMu14, enumC32502FMu15, enumC32502FMu16, enumC32502FMu17, enumC32502FMu18};
        A01 = enumC32502FMuArr;
        A00 = AbstractC269016z.A00(enumC32502FMuArr);
    }

    public EnumC32502FMu(String str, int i, String str2) {
        this.text = str2;
    }

    public static EnumC32502FMu valueOf(String str) {
        return (EnumC32502FMu) Enum.valueOf(EnumC32502FMu.class, str);
    }

    public static EnumC32502FMu[] values() {
        return (EnumC32502FMu[]) A01.clone();
    }

    public final FOI A00() {
        switch (ordinal()) {
            case 1:
                return FOI.EMPTY_THREAD;
            case 2:
                return FOI.BLOCKED_PEOPLE;
            case 3:
                return FOI.CANONICAL_THREAD;
            case 4:
                return FOI.GROUP_THREAD;
            case 5:
                return FOI.STORY;
            case 6:
                return FOI.PAGE;
            case 7:
                return FOI.USER;
            case 8:
                return FOI.INCOMING_CALL;
            case 9:
                return FOI.ONGOING_CALL;
            case 10:
                return FOI.POST_CALL;
            case 11:
                return FOI.OFFLINE_RETRIES;
            case 12:
                return FOI.SUPPORT_INBOX;
            case 13:
                return FOI.DISAPPEARING_THREAD;
            case 14:
                return FOI.SECURE_OVER_WA_CANONICAL;
            case 15:
                return FOI.SECURE_OVER_WA_GROUP;
            case 16:
                return FOI.CONTACT_MANAGER;
            case 17:
                return FOI.GROUP_COMMUNITY_MESSAGING_THREAD;
            default:
                return null;
        }
    }
}

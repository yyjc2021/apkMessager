package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FMv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32503FMv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32503FMv[] A01;
    public static final EnumC32503FMv A02;
    public static final EnumC32503FMv A03;
    public static final EnumC32503FMv A04;
    public static final EnumC32503FMv A05;
    public static final EnumC32503FMv A06;
    public static final EnumC32503FMv A07;
    public static final EnumC32503FMv A08;
    public static final EnumC32503FMv A09;
    public static final EnumC32503FMv A0A;
    public static final EnumC32503FMv A0B;
    public static final EnumC32503FMv A0C;
    public static final EnumC32503FMv A0D;
    public static final EnumC32503FMv A0E;
    public static final EnumC32503FMv A0F;
    public static final EnumC32503FMv A0G;
    public static final EnumC32503FMv A0H;
    public static final EnumC32503FMv A0I;
    public static final EnumC32503FMv A0J;
    public int dbValue;
    public String loggingName;

    static {
        EnumC32503FMv enumC32503FMv = new EnumC32503FMv(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0, XplatRemoteAsset.UNKNOWN);
        A0J = enumC32503FMv;
        EnumC32503FMv enumC32503FMv2 = new EnumC32503FMv("CONTACT", 1, 1, "contact");
        A06 = enumC32503FMv2;
        EnumC32503FMv enumC32503FMv3 = new EnumC32503FMv("NON_CONTACT", 2, 2, "non_contact");
        A0C = enumC32503FMv3;
        EnumC32503FMv enumC32503FMv4 = new EnumC32503FMv("GROUP", 3, 3, "group");
        A09 = enumC32503FMv4;
        EnumC32503FMv enumC32503FMv5 = new EnumC32503FMv("GROUP_PARTICIPANT", 4, 4, "group_participant");
        A0A = enumC32503FMv5;
        EnumC32503FMv enumC32503FMv6 = new EnumC32503FMv("PAGE", 5, 5, "page");
        A0D = enumC32503FMv6;
        EnumC32503FMv enumC32503FMv7 = new EnumC32503FMv("BOT", 6, 6, "bot");
        A03 = enumC32503FMv7;
        EnumC32503FMv enumC32503FMv8 = new EnumC32503FMv("SOFT_CONTACT", 7, 13, "soft_contact");
        A0F = enumC32503FMv8;
        EnumC32503FMv enumC32503FMv9 = new EnumC32503FMv("COMMUNITY_CHAT", 8, 14, "community_chat");
        A05 = enumC32503FMv9;
        EnumC32503FMv enumC32503FMv10 = new EnumC32503FMv("E2EE_ONE_TO_ONE", 9, 15, "e2ee_one_to_one");
        A08 = enumC32503FMv10;
        EnumC32503FMv enumC32503FMv11 = new EnumC32503FMv("E2EE_GROUP", 10, 16, "e2ee_group");
        A07 = enumC32503FMv11;
        EnumC32503FMv enumC32503FMv12 = new EnumC32503FMv("COMMUNITY", 11, 17, "community");
        A04 = enumC32503FMv12;
        EnumC32503FMv enumC32503FMv13 = new EnumC32503FMv("UNJOINED_COMMUNITIES", 12, 18, "unjoined_communities");
        A0I = enumC32503FMv13;
        EnumC32503FMv enumC32503FMv14 = new EnumC32503FMv("PUBLIC_CHAT", 13, 19, "public_chat");
        A0E = enumC32503FMv14;
        EnumC32503FMv enumC32503FMv15 = new EnumC32503FMv("UNJOINED_BROADCAST_CHANNEL", 14, 20, "unjoined_broadcast_channel");
        A0H = enumC32503FMv15;
        EnumC32503FMv enumC32503FMv16 = new EnumC32503FMv("JOINED_BROADCAST_CHANNEL", 15, 21, "joined_broadcast_channel");
        A0B = enumC32503FMv16;
        EnumC32503FMv enumC32503FMv17 = new EnumC32503FMv("AI_BOT", 16, 22, "ai_bot");
        A02 = enumC32503FMv17;
        EnumC32503FMv enumC32503FMv18 = new EnumC32503FMv("SUGGESTED_PUBLIC_CHANNEL", 17, 23, "suggested_public_channel");
        A0G = enumC32503FMv18;
        EnumC32503FMv[] enumC32503FMvArr = {enumC32503FMv, enumC32503FMv2, enumC32503FMv3, enumC32503FMv4, enumC32503FMv5, enumC32503FMv6, enumC32503FMv7, enumC32503FMv8, enumC32503FMv9, enumC32503FMv10, enumC32503FMv11, enumC32503FMv12, enumC32503FMv13, enumC32503FMv14, enumC32503FMv15, enumC32503FMv16, enumC32503FMv17, enumC32503FMv18};
        A01 = enumC32503FMvArr;
        A00 = AbstractC269016z.A00(enumC32503FMvArr);
    }

    public EnumC32503FMv(String str, int i, int i2, String str2) {
        this.dbValue = i2;
        this.loggingName = str2;
    }

    public static EnumC32503FMv valueOf(String str) {
        return (EnumC32503FMv) Enum.valueOf(EnumC32503FMv.class, str);
    }

    public static EnumC32503FMv[] values() {
        return (EnumC32503FMv[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.loggingName;
    }
}

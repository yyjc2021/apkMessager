package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3iL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC77263iL implements AnonymousClass088 {
    public static final /* synthetic */ EnumC77263iL[] A00;
    public static final EnumC77263iL A01;
    public static final EnumC77263iL A02;
    public static final EnumC77263iL A03;
    public static final EnumC77263iL A04;
    public static final EnumC77263iL A05;
    public static final EnumC77263iL A06;
    public static final EnumC77263iL A07;
    public static final EnumC77263iL A08;
    public static final EnumC77263iL A09;
    public static final EnumC77263iL A0A;
    public static final EnumC77263iL A0B;
    public static final EnumC77263iL A0C;
    public static final EnumC77263iL A0D;
    public static final EnumC77263iL A0E;
    public static final EnumC77263iL A0F;
    public static final EnumC77263iL A0G;
    public static final EnumC77263iL A0H;
    public static final EnumC77263iL A0I;
    public static final EnumC77263iL A0J;
    public static final EnumC77263iL A0K;
    public static final EnumC77263iL A0L;
    public final long mValue;

    static {
        EnumC77263iL enumC77263iL = new EnumC77263iL("COMMUNITY_FOLDER", 0, 17L);
        A06 = enumC77263iL;
        EnumC77263iL enumC77263iL2 = new EnumC77263iL("COMMUNITY_GROUP", 1, 18L);
        A07 = enumC77263iL2;
        EnumC77263iL enumC77263iL3 = new EnumC77263iL("COMMUNITY_GROUP_UNJOINED", 2, 19L);
        EnumC77263iL enumC77263iL4 = new EnumC77263iL("COMMUNITY_CHANNEL_CATEGORY", 3, 20L);
        A05 = enumC77263iL4;
        EnumC77263iL enumC77263iL5 = new EnumC77263iL("COMMUNITY_PRIVATE_HIDDEN_JOINED_THREAD", 4, 21L);
        EnumC77263iL enumC77263iL6 = new EnumC77263iL("COMMUNITY_PRIVATE_HIDDEN_UNJOINED_THREAD", 5, 22L);
        EnumC77263iL enumC77263iL7 = new EnumC77263iL("COMMUNITY_BROADCAST_JOINED_THREAD", 6, 23L);
        EnumC77263iL enumC77263iL8 = new EnumC77263iL("COMMUNITY_BROADCAST_UNJOINED_THREAD", 7, 24L);
        EnumC77263iL enumC77263iL9 = new EnumC77263iL("COMMUNITY_GROUP_INVITED_UNJOINED", 8, 25L);
        EnumC77263iL enumC77263iL10 = new EnumC77263iL("COMMUNITY_SUB_THREAD", 9, 26L);
        A08 = enumC77263iL10;
        EnumC77263iL enumC77263iL11 = new EnumC77263iL("COMMUNITY_ANNOUNCEMENT_JOINED_THREAD", 10, 27L);
        EnumC77263iL enumC77263iL12 = new EnumC77263iL("COMMUNITY_ANNOUNCEMENT_UNJOINED_THREAD", 11, 28L);
        EnumC77263iL enumC77263iL13 = new EnumC77263iL("DISCOVERABLE_PUBLIC_CHAT", 12, 150L);
        EnumC77263iL enumC77263iL14 = new EnumC77263iL("DISCOVERABLE_PUBLIC_CHAT_UNJOINED", 13, 151L);
        EnumC77263iL enumC77263iL15 = new EnumC77263iL("DISCOVERABLE_PUBLIC_BROADCAST_CHAT", 14, 152L);
        A09 = enumC77263iL15;
        EnumC77263iL enumC77263iL16 = new EnumC77263iL("DISCOVERABLE_PUBLIC_BROADCAST_CHAT_UNJOINED", 15, 153L);
        EnumC77263iL enumC77263iL17 = new EnumC77263iL("DISCOVERABLE_PUBLIC_CHAT_V2", 16, 154L);
        A0A = enumC77263iL17;
        EnumC77263iL enumC77263iL18 = new EnumC77263iL("DISCOVERABLE_PUBLIC_CHAT_V2_UNJOINED", 17, 155L);
        EnumC77263iL enumC77263iL19 = new EnumC77263iL("ONE_TO_ONE", 18, 1L);
        A0G = enumC77263iL19;
        EnumC77263iL enumC77263iL20 = new EnumC77263iL("GROUP", 19, 2L);
        A0C = enumC77263iL20;
        EnumC77263iL enumC77263iL21 = new EnumC77263iL("ROOM", 20, 3L);
        A0H = enumC77263iL21;
        EnumC77263iL enumC77263iL22 = new EnumC77263iL("MONTAGE", 21, 4L);
        A0F = enumC77263iL22;
        EnumC77263iL enumC77263iL23 = new EnumC77263iL("MARKETPLACE", 22, 5L);
        A0E = enumC77263iL23;
        EnumC77263iL enumC77263iL24 = new EnumC77263iL("FOLDER", 23, 6L);
        A0B = enumC77263iL24;
        EnumC77263iL enumC77263iL25 = new EnumC77263iL("TINCAN_ONE_TO_ONE", 24, 7L);
        A0K = enumC77263iL25;
        EnumC77263iL enumC77263iL26 = new EnumC77263iL("TINCAN_GROUP_DISAPPEARING", 25, 8L);
        A0J = enumC77263iL26;
        EnumC77263iL enumC77263iL27 = new EnumC77263iL("CARRIER_MESSAGING_ONE_TO_ONE", 26, 10L);
        EnumC77263iL enumC77263iL28 = new EnumC77263iL("CARRIER_MESSAGING_GROUP", 27, 11L);
        EnumC77263iL enumC77263iL29 = new EnumC77263iL("TINCAN_ONE_TO_ONE_DISAPPEARING", 28, 13L);
        EnumC77263iL enumC77263iL30 = new EnumC77263iL("PAGE_FOLLOW_UP", 29, 14L);
        EnumC77263iL enumC77263iL31 = new EnumC77263iL("SECURE_MESSAGE_OVER_WA_ONE_TO_ONE", 30, 15L);
        EnumC77263iL enumC77263iL32 = new EnumC77263iL("SECURE_MESSAGE_OVER_WA_GROUP", 31, 16L);
        EnumC77263iL enumC77263iL33 = new EnumC77263iL("PINNED", 32, 101L);
        EnumC77263iL enumC77263iL34 = new EnumC77263iL("LWG", 33, 102L);
        EnumC77263iL enumC77263iL35 = new EnumC77263iL("XAC_GROUP", 34, 200L);
        EnumC77263iL enumC77263iL36 = new EnumC77263iL("AI_BOT", 35, 201L);
        A01 = enumC77263iL36;
        EnumC77263iL enumC77263iL37 = new EnumC77263iL("GROUP_WITH_AI_BOT", 36, 202L);
        A0D = enumC77263iL37;
        EnumC77263iL enumC77263iL38 = new EnumC77263iL("BIZ_AI_AGENT", 37, 203L);
        A04 = enumC77263iL38;
        EnumC77263iL enumC77263iL39 = new EnumC77263iL(PaymentDetailChangeTypes$Companion.PHONE_NUMBER, 38, 204L);
        EnumC77263iL enumC77263iL40 = new EnumC77263iL(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 39, 0L);
        A0L = enumC77263iL40;
        EnumC77263iL enumC77263iL41 = new EnumC77263iL("SELF_THREAD", 40, 12L);
        A0I = enumC77263iL41;
        EnumC77263iL enumC77263iL42 = new EnumC77263iL("ARMADILLO_ONE_TO_ONE", 41, -1L);
        A03 = enumC77263iL42;
        EnumC77263iL enumC77263iL43 = new EnumC77263iL("ARMADILLO_GROUP", 42, -2L);
        A02 = enumC77263iL43;
        EnumC77263iL[] enumC77263iLArr = new EnumC77263iL[43];
        System.arraycopy(new EnumC77263iL[]{enumC77263iL, enumC77263iL2, enumC77263iL3, enumC77263iL4, enumC77263iL5, enumC77263iL6, enumC77263iL7, enumC77263iL8, enumC77263iL9, enumC77263iL10, enumC77263iL11, enumC77263iL12, enumC77263iL13, enumC77263iL14, enumC77263iL15, enumC77263iL16, enumC77263iL17, enumC77263iL18, enumC77263iL19, enumC77263iL20, enumC77263iL21, enumC77263iL22, enumC77263iL23, enumC77263iL24, enumC77263iL25, enumC77263iL26, enumC77263iL27}, 0, enumC77263iLArr, 0, 27);
        System.arraycopy(new EnumC77263iL[]{enumC77263iL28, enumC77263iL29, enumC77263iL30, enumC77263iL31, enumC77263iL32, enumC77263iL33, enumC77263iL34, enumC77263iL35, enumC77263iL36, enumC77263iL37, enumC77263iL38, enumC77263iL39, enumC77263iL40, enumC77263iL41, enumC77263iL42, enumC77263iL43}, 0, enumC77263iLArr, 27, 16);
        A00 = enumC77263iLArr;
    }

    public EnumC77263iL(String str, int i, long j) {
        this.mValue = j;
    }

    public static EnumC77263iL valueOf(String str) {
        return (EnumC77263iL) Enum.valueOf(EnumC77263iL.class, str);
    }

    public static EnumC77263iL[] values() {
        return (EnumC77263iL[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}

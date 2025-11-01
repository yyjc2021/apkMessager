package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1l6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC38231l6 {
    public static final EnumC38231l6[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC38231l6[] A02;
    public static final EnumC38231l6 A03;
    public static final EnumC38231l6 A04;
    public static final EnumC38231l6 A05;
    public static final EnumC38231l6 A06;
    public static final EnumC38231l6 A07;
    public static final EnumC38231l6 A08;
    public static final EnumC38231l6 A09;
    public static final EnumC38231l6 A0A;
    public static final EnumC38231l6 A0B;
    public static final EnumC38231l6 A0C;
    public static final EnumC38231l6 A0D;
    public final int dbValue;
    public final int msysDbValue;

    static {
        EnumC38231l6 enumC38231l6 = new EnumC38231l6(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0, -1);
        A0D = enumC38231l6;
        EnumC38231l6 enumC38231l62 = new EnumC38231l6("CONTACT", 1, 1, 0);
        A06 = enumC38231l62;
        EnumC38231l6 enumC38231l63 = new EnumC38231l6("NON_CONTACT", 2, 2, 1);
        A0A = enumC38231l63;
        EnumC38231l6 enumC38231l64 = new EnumC38231l6("GROUP", 3, 3, 2);
        A09 = enumC38231l64;
        EnumC38231l6 enumC38231l65 = new EnumC38231l6("PAGE", 4, 4, 3);
        A0B = enumC38231l65;
        EnumC38231l6 enumC38231l66 = new EnumC38231l6("BOT", 5, 5, 4);
        A03 = enumC38231l66;
        EnumC38231l6 enumC38231l67 = new EnumC38231l6("GAME", 6, 6, 5);
        A08 = enumC38231l67;
        EnumC38231l6 enumC38231l68 = new EnumC38231l6("COMMUNITY_MESSAGING_THREAD", 7, 7, 12);
        A04 = enumC38231l68;
        EnumC38231l6 enumC38231l69 = new EnumC38231l6("SIDE_CONVERSATIONS_COMMUNITY_MESSAGING_THREAD", 8, 8, 14);
        A0C = enumC38231l69;
        EnumC38231l6 enumC38231l610 = new EnumC38231l6("COMMUNITY_MESSAGING_THREAD_FOR_CC_SECTION", 9, 9, 15);
        A05 = enumC38231l610;
        EnumC38231l6 enumC38231l611 = new EnumC38231l6("CONTACT_BIRTHDAY", 10, 20, 20);
        A07 = enumC38231l611;
        EnumC38231l6[] enumC38231l6Arr = {enumC38231l6, enumC38231l62, enumC38231l63, enumC38231l64, enumC38231l65, enumC38231l66, enumC38231l67, enumC38231l68, enumC38231l69, enumC38231l610, enumC38231l611};
        A02 = enumC38231l6Arr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC38231l6Arr);
        A01 = c268916yA00;
        A00 = (EnumC38231l6[]) c268916yA00.toArray(new EnumC38231l6[0]);
    }

    public EnumC38231l6(String str, int i, int i2, int i3) {
        this.dbValue = i2;
        this.msysDbValue = i3;
    }

    public static EnumC38231l6 valueOf(String str) {
        return (EnumC38231l6) Enum.valueOf(EnumC38231l6.class, str);
    }

    public static EnumC38231l6[] values() {
        return (EnumC38231l6[]) A02.clone();
    }
}

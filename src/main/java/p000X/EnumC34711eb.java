package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.1eb */
/* loaded from: classes2.dex */
public final class EnumC34711eb extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC34711eb[] A01;
    public static final EnumC34711eb A02;
    public static final EnumC34711eb A03;
    public static final EnumC34711eb A04;
    public static final EnumC34711eb A05;
    public static final EnumC34711eb A07;
    public static final EnumC34711eb A09;
    public static final EnumC34711eb A0B;
    public static final EnumC34711eb A0C;
    public static final EnumC34711eb A0D;
    public static final EnumC34711eb A0F;
    public static final EnumC34711eb A0G;
    public static final EnumC34711eb A0H;
    public final String tabFinderKey;
    public static final EnumC34711eb A0A = new EnumC34711eb("INBOX", 0, "inbox");
    public static final EnumC34711eb A06 = new EnumC34711eb("CONTACTS", 1, "contacts");
    public static final EnumC34711eb A0E = new EnumC34711eb("PAGE_CONTACTS", 2, "page_contacts");
    public static final EnumC34711eb A08 = new EnumC34711eb("FRIENDS", 3, "friends");

    static {
        AbstractC34721ec.A00.A00.get();
        EnumC34711eb enumC34711eb = new EnumC34711eb("HIGHLIGHTS", 4, "highlights");
        A09 = enumC34711eb;
        EnumC34711eb enumC34711eb2 = new EnumC34711eb("COMPACT_INBOX", 5, "compact_inbox");
        A05 = enumC34711eb2;
        EnumC34711eb enumC34711eb3 = new EnumC34711eb("MONTAGE", 6, "montage");
        A0C = enumC34711eb3;
        EnumC34711eb enumC34711eb4 = new EnumC34711eb("PRIVATE_REPLIES", 7, "private_replies");
        A0G = enumC34711eb4;
        EnumC34711eb enumC34711eb5 = new EnumC34711eb("BUSINESS_TOOLS", 8, "business_tools");
        A04 = enumC34711eb5;
        EnumC34711eb enumC34711eb6 = new EnumC34711eb("MORE", 9, "more");
        A0D = enumC34711eb6;
        EnumC34711eb enumC34711eb7 = new EnumC34711eb(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 10, XplatRemoteAsset.UNKNOWN);
        A0H = enumC34711eb7;
        EnumC34711eb enumC34711eb8 = new EnumC34711eb("AI", 11, "ai");
        A02 = enumC34711eb8;
        EnumC34711eb enumC34711eb9 = new EnumC34711eb("FB", 12, "fb");
        A07 = enumC34711eb9;
        EnumC34711eb enumC34711eb10 = new EnumC34711eb("AI_STUDIO", 13, "ai_studio");
        A03 = enumC34711eb10;
        EnumC34711eb enumC34711eb11 = new EnumC34711eb("JEWEL", 14, "jewel");
        A0B = enumC34711eb11;
        EnumC34711eb enumC34711eb12 = new EnumC34711eb("PEOPLE", 15, "people");
        A0F = enumC34711eb12;
        EnumC34711eb[] enumC34711ebArr = {A0A, A06, A0E, A08, enumC34711eb, enumC34711eb2, enumC34711eb3, enumC34711eb4, enumC34711eb5, enumC34711eb6, enumC34711eb7, enumC34711eb8, enumC34711eb9, enumC34711eb10, enumC34711eb11, enumC34711eb12};
        A01 = enumC34711ebArr;
        A00 = AbstractC269016z.A00(enumC34711ebArr);
    }

    public EnumC34711eb(String str, int i, String str2) {
        super(str, i);
        this.tabFinderKey = str2;
    }

    public static EnumC34711eb valueOf(String str) {
        return (EnumC34711eb) Enum.valueOf(EnumC34711eb.class, str);
    }

    public static EnumC34711eb[] values() {
        return (EnumC34711eb[]) A01.clone();
    }
}

package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32536FOm implements C4BU {
    public static final EnumC32536FOm[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC32536FOm[] A02;
    public static final EnumC32536FOm A03;
    public static final EnumC32536FOm A04;
    public static final EnumC32536FOm A05;
    public static final EnumC32536FOm A06;
    public static final EnumC32536FOm A07;
    public static final EnumC32536FOm A08;
    public static final EnumC32536FOm A09;
    public static final EnumC32536FOm A0A;
    public static final EnumC32536FOm A0B;
    public static final EnumC32536FOm A0C;
    public static final EnumC32536FOm A0D;
    public static final EnumC32536FOm A0E;
    public static final EnumC32536FOm A0F;
    public static final EnumC32536FOm A0G;
    public final String loggingName;
    public final String oldLoggingName;

    static {
        EnumC32536FOm enumC32536FOm = new EnumC32536FOm(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN);
        A0G = enumC32536FOm;
        EnumC32536FOm enumC32536FOm2 = new EnumC32536FOm("INBOX", 1, "inbox", "thread_list");
        A09 = enumC32536FOm2;
        EnumC32536FOm enumC32536FOm3 = new EnumC32536FOm("GROUPS_TAB", 2, "groups_tab", "groups_tab");
        A04 = enumC32536FOm3;
        EnumC32536FOm enumC32536FOm4 = new EnumC32536FOm("THREAD_SETTINGS", 3, "thread_settings", "messenger_thread_settings");
        A0E = enumC32536FOm4;
        EnumC32536FOm enumC32536FOm5 = new EnumC32536FOm("THREAD_VIEW", 4, "thread_view", "messenger_thread_view");
        A0F = enumC32536FOm5;
        EnumC32536FOm enumC32536FOm6 = new EnumC32536FOm("BROADCAST_FLOW", 5, "broadcast_flow");
        A03 = enumC32536FOm6;
        EnumC32536FOm enumC32536FOm7 = new EnumC32536FOm("GROUP_THREAD_DETAILS_ADD", 6, "group_thread_details_add");
        A05 = enumC32536FOm7;
        EnumC32536FOm enumC32536FOm8 = new EnumC32536FOm("GROUP_THREAD_DETAILS_CREATE_NEW_GROUP", 7, "group_thread_details_create_new_group");
        A06 = enumC32536FOm8;
        EnumC32536FOm enumC32536FOm9 = new EnumC32536FOm("GROUP_THREAD_DETAILS_MEMBERSHIP_ADD", 8, "group_thread_details_membership_add");
        A07 = enumC32536FOm9;
        EnumC32536FOm enumC32536FOm10 = new EnumC32536FOm("ONE_ON_ONE_THREAD_DETAILS", 9, "one_on_one_thread_details");
        A0D = enumC32536FOm10;
        EnumC32536FOm enumC32536FOm11 = new EnumC32536FOm("GROUP_THREAD_VIEW_ADD_MEMBERS", 10, "group_thread_view_add_members");
        A08 = enumC32536FOm11;
        EnumC32536FOm enumC32536FOm12 = new EnumC32536FOm("INBOX_FAB", 11, "inbox_fab");
        A0A = enumC32536FOm12;
        EnumC32536FOm enumC32536FOm13 = new EnumC32536FOm("INBOX_THREAD_LONG_PRESS_MENU", 12, "inbox_thread_long_press_menu");
        A0B = enumC32536FOm13;
        EnumC32536FOm enumC32536FOm14 = new EnumC32536FOm("INBOX_THREAD_LONG_PRESS_MENU_ADD_MEMBER", 13, "inbox_thread_long_press_menu_add_member");
        A0C = enumC32536FOm14;
        EnumC32536FOm[] enumC32536FOmArr = {enumC32536FOm, enumC32536FOm2, enumC32536FOm3, enumC32536FOm4, enumC32536FOm5, enumC32536FOm6, enumC32536FOm7, enumC32536FOm8, enumC32536FOm9, enumC32536FOm10, enumC32536FOm11, enumC32536FOm12, enumC32536FOm13, enumC32536FOm14, new EnumC32536FOm("EVENTS", 14, "events")};
        A02 = enumC32536FOmArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC32536FOmArr);
        A01 = c268916yA00;
        A00 = (EnumC32536FOm[]) c268916yA00.toArray(new EnumC32536FOm[0]);
    }

    public EnumC32536FOm(String str, int i, String str2) {
        this.loggingName = str2;
        this.oldLoggingName = str2;
    }

    public static EnumC32536FOm valueOf(String str) {
        return (EnumC32536FOm) Enum.valueOf(EnumC32536FOm.class, str);
    }

    public static EnumC32536FOm[] values() {
        return (EnumC32536FOm[]) A02.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this.loggingName;
    }

    public EnumC32536FOm(String str, int i, String str2, String str3) {
        this.loggingName = str2;
        this.oldLoggingName = str3;
    }
}

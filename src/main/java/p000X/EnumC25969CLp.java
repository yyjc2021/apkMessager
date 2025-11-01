package p000X;

import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;

/* renamed from: X.CLp */
/* loaded from: classes6.dex */
public final class EnumC25969CLp extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25969CLp[] A01;
    public static final EnumC25969CLp A02;
    public static final EnumC25969CLp A03;
    public static final EnumC25969CLp A04;
    public static final EnumC25969CLp A05;
    public static final EnumC25969CLp A06;
    public static final EnumC25969CLp A07;
    public static final EnumC25969CLp A08;
    public final Function1 coolDownTimeSecQuery;
    public final Function1 maxImpressionCountQuery;
    public final CKI placement;
    public final Function1 resetKeyQuery;
    public final String storageKey;

    static {
        CKI cki = CKI.A04;
        EnumC25969CLp enumC25969CLp = new EnumC25969CLp(cki, "INBOX_BLOKS_LWI_BANNER", "inbox_bloks_lwi_banner", C29885E0e.A00, C29886E0f.A00, C29887E0g.A00, 0);
        A02 = enumC25969CLp;
        EnumC25969CLp enumC25969CLp2 = new EnumC25969CLp(CKI.A05, "INBOX_BLOKS_LWI_TOOLTIP", "inbox_bloks_lwi_tooltip", C29888E0h.A00, C29889E0i.A00, null, 1);
        A03 = enumC25969CLp2;
        EnumC25969CLp enumC25969CLp3 = new EnumC25969CLp(cki, "INBOX_PRIVATE_REPLY_TAB", "inbox_private_reply_tab", C29890E0j.A00, C29891E0k.A00, C29892E0l.A00, 2);
        A04 = enumC25969CLp3;
        EnumC25969CLp enumC25969CLp4 = new EnumC25969CLp(CKI.A02, "PRIVATE_REPLY_TAB_BOTTOM_SHEET", "private_reply_tab_bottom_sheet", C29893E0m.A00, E0W.A00, E0X.A00, 3);
        A05 = enumC25969CLp4;
        EnumC25969CLp enumC25969CLp5 = new EnumC25969CLp(CKI.A03, "PRO_MODE_BUSINESS_TOOLS_FULL_SCREEN", "pro_mode_business_tools_full_screen", E0Y.A00, E0Z.A00, null, 4);
        A07 = enumC25969CLp5;
        EnumC25969CLp enumC25969CLp6 = new EnumC25969CLp(CKI.A06, "PRO_MODE_ADS_CREATION_MENU_DOT", "pro_mode_ads_creation_menu_dot", C29881E0a.A00, C29882E0b.A00, null, 5);
        A06 = enumC25969CLp6;
        EnumC25969CLp enumC25969CLp7 = new EnumC25969CLp(CKI.A07, "SAVED_REPLY_UPSELL", "saved_reply_upsell", C29883E0c.A00, C29884E0d.A00, null, 6);
        A08 = enumC25969CLp7;
        EnumC25969CLp[] enumC25969CLpArr = {enumC25969CLp, enumC25969CLp2, enumC25969CLp3, enumC25969CLp4, enumC25969CLp5, enumC25969CLp6, enumC25969CLp7};
        A01 = enumC25969CLpArr;
        A00 = AbstractC269016z.A00(enumC25969CLpArr);
    }

    public EnumC25969CLp(CKI cki, String str, String str2, Function1 function1, Function1 function12, Function1 function13, int i) {
        super(str, i);
        this.placement = cki;
        this.storageKey = str2;
        this.maxImpressionCountQuery = function1;
        this.coolDownTimeSecQuery = function12;
        this.resetKeyQuery = function13;
    }

    public static EnumC25969CLp valueOf(String str) {
        return (EnumC25969CLp) Enum.valueOf(EnumC25969CLp.class, str);
    }

    public static EnumC25969CLp[] values() {
        return (EnumC25969CLp[]) A01.clone();
    }
}

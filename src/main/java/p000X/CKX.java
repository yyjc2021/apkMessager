package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKX[] A01;
    public static final CKX A02;
    public static final CKX A03;
    public static final CKX A04;
    public static final CKX A05;
    public static final CKX A06;
    public static final CKX A07;
    public static final CKX A08;
    public static final CKX A09;
    public static final CKX A0A;
    public static final CKX A0B;
    public static final CKX A0C;
    public static final CKX A0D;
    public static final CKX A0E;
    public static final CKX A0F;
    public static final CKX A0G;
    public static final CKX A0H;
    public static final CKX A0I;

    static {
        CKX ckx = new CKX(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A0I = ckx;
        CKX ckx2 = new CKX("DRAWER", 1);
        A0D = ckx2;
        CKX ckx3 = new CKX("DEEPLINK", 2);
        A0B = ckx3;
        CKX ckx4 = new CKX("ADMIN_NUX_DEEPLINK", 3);
        A02 = ckx4;
        CKX ckx5 = new CKX("CHAT_ENTITY_NUX_DEEPLINK", 4);
        A03 = ckx5;
        CKX ckx6 = new CKX("MULTI_GROUP_ADMIN_NUX_DEEPLINK", 5);
        A0H = ckx6;
        CKX ckx7 = new CKX("COMMUNITY_CONTAINER", 6);
        A04 = ckx7;
        CKX ckx8 = new CKX("COMMUNITY_PREVIEW_LEFT_NAV", 7);
        A07 = ckx8;
        CKX ckx9 = new CKX("COMMUNITY_PREVIEW_BUMPED_CONTAINER", 8);
        A05 = ckx9;
        CKX ckx10 = new CKX("COMMUNITY_PREVIEW_NOTIFICATION", 9);
        A09 = ckx10;
        CKX ckx11 = new CKX("COMMUNITY_PREVIEW_COMMUNITY_LINK", 10);
        A06 = ckx11;
        CKX ckx12 = new CKX("COMMUNITY_PREVIEW_NON_INVITE_LINK", 11);
        A08 = ckx12;
        CKX ckx13 = new CKX("COMMUNITY_PREVIEW_SEARCH", 12);
        A0A = ckx13;
        CKX ckx14 = new CKX("DEEPLINK_NAVIGATING_TO_CHANNEL", 13);
        A0C = ckx14;
        CKX ckx15 = new CKX("MENU_TAB", 14);
        A0G = ckx15;
        CKX ckx16 = new CKX("JEWEL_NOTIFICATION", 15);
        A0F = ckx16;
        CKX ckx17 = new CKX("INBOX_SHORTCUT", 16);
        A0E = ckx17;
        CKX[] ckxArr = {ckx, ckx2, ckx3, ckx4, ckx5, ckx6, ckx7, ckx8, ckx9, ckx10, ckx11, ckx12, ckx13, ckx14, ckx15, ckx16, ckx17};
        A01 = ckxArr;
        A00 = AbstractC269016z.A00(ckxArr);
    }

    public CKX(String str, int i) {
    }

    public static CKX valueOf(String str) {
        return (CKX) Enum.valueOf(CKX.class, str);
    }

    public static CKX[] values() {
        return (CKX[]) A01.clone();
    }
}

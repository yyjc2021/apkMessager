package p000X;

import com.facebook.messaging.navigation.home.drawer.model.ShortcutFolderKey;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FLh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32465FLh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32465FLh[] A01;
    public static final EnumC32465FLh A02;
    public static final EnumC32465FLh A03;
    public static final EnumC32465FLh A04;
    public static final EnumC32465FLh A05;
    public static final EnumC32465FLh A06;
    public static final EnumC32465FLh A07;
    public final String fallbackUrl;
    public final C52 icon;
    public final ShortcutFolderKey key;
    public final String title = null;
    public final String uri;

    static {
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4v;
        C29V c29v = C29V.A09;
        A06 = new EnumC32465FLh(new C52(enumC34131dQ, c29v), "MARKETPLACE", C33651cP.A0b, AbstractC10760Rg.A0Z("https://m.facebook.com/", "marketplace_home"), 0);
        A07 = new EnumC32465FLh(new C52(EnumC34131dQ.A7r, c29v), "VIDEO", C33651cP.A18, AbstractC10760Rg.A0Z("https://m.facebook.com/", "reel"), 1);
        A05 = new EnumC32465FLh(new C52(EnumC34131dQ.A47, c29v), "GROUPS", C33651cP.A0L, AbstractC10760Rg.A0Z("https://m.facebook.com/", "groups/tab"), 2);
        A04 = new EnumC32465FLh(new C52(EnumC34131dQ.A3r, c29v), "GAMES", C33651cP.A0J, AbstractC10760Rg.A0Z("https://m.facebook.com/", "gaming"), 3);
        A02 = new EnumC32465FLh(new C52(EnumC34131dQ.A4M, c29v), "DATING", AbstractC10760Rg.A0Z(C33651cP.A1C, "dating"), AbstractC10760Rg.A0Z("https://m.facebook.com/", "dating"), 4);
        EnumC32465FLh enumC32465FLh = new EnumC32465FLh(new C52(EnumC34131dQ.A1T, c29v), "EVENTS", C33651cP.A07, AbstractC10760Rg.A0Z("https://m.facebook.com/", "events"), 5);
        A03 = enumC32465FLh;
        EnumC32465FLh[] enumC32465FLhArr = {A06, A07, A05, A04, A02, enumC32465FLh};
        A01 = enumC32465FLhArr;
        A00 = AbstractC269016z.A00(enumC32465FLhArr);
    }

    public EnumC32465FLh(C52 c52, String str, String str2, String str3, int i) {
        this.icon = c52;
        this.uri = str2;
        this.fallbackUrl = str3;
        ShortcutFolderKey shortcutFolderKey = new ShortcutFolderKey();
        shortcutFolderKey.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.key = shortcutFolderKey;
    }

    public static EnumC32465FLh valueOf(String str) {
        return (EnumC32465FLh) Enum.valueOf(EnumC32465FLh.class, str);
    }

    public static EnumC32465FLh[] values() {
        return (EnumC32465FLh[]) A01.clone();
    }
}

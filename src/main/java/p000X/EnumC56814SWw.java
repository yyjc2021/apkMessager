package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "Composer types are only used for logging and are staged to be removed")
/* renamed from: X.SWw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56814SWw {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56814SWw[] A01;
    public static final EnumC56814SWw A02;
    public static final EnumC56814SWw A03;
    public static final EnumC56814SWw A04;
    public static final EnumC56814SWw A05;
    public static final EnumC56814SWw A06;
    public static final EnumC56814SWw A07;
    public final String analyticsName;

    static {
        EnumC56814SWw enumC56814SWw = new EnumC56814SWw("STATUS", 0, "status");
        A06 = enumC56814SWw;
        EnumC56814SWw enumC56814SWw2 = new EnumC56814SWw("SHARE", 1, "share");
        A05 = enumC56814SWw2;
        EnumC56814SWw enumC56814SWw3 = new EnumC56814SWw("SELL", 2, "sell");
        A04 = enumC56814SWw3;
        EnumC56814SWw enumC56814SWw4 = new EnumC56814SWw("GOODWILL_CAMPAIGN", 3, "goodwill_campaign");
        A02 = enumC56814SWw4;
        EnumC56814SWw enumC56814SWw5 = new EnumC56814SWw("STORY", 4, "story");
        A07 = enumC56814SWw5;
        EnumC56814SWw enumC56814SWw6 = new EnumC56814SWw("REELS", 5, "reels");
        A03 = enumC56814SWw6;
        EnumC56814SWw[] enumC56814SWwArr = {enumC56814SWw, enumC56814SWw2, enumC56814SWw3, enumC56814SWw4, enumC56814SWw5, enumC56814SWw6, new EnumC56814SWw("LIVE", 6, "live")};
        A01 = enumC56814SWwArr;
        A00 = AbstractC269016z.A00(enumC56814SWwArr);
    }

    public EnumC56814SWw(String str, int i, String str2) {
        this.analyticsName = str2;
    }

    public static EnumC56814SWw valueOf(String str) {
        return (EnumC56814SWw) Enum.valueOf(EnumC56814SWw.class, str);
    }

    public static EnumC56814SWw[] values() {
        return (EnumC56814SWw[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.analyticsName;
    }
}

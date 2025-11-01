package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLI[] A01;
    public static final CLI A02;
    public static final CLI A03;
    public static final CLI A04;
    public static final CLI A05;
    public static final CLI A06;
    public static final CLI A07;
    public final int value;

    static {
        CLI cli = new CLI(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0);
        A07 = cli;
        CLI cli2 = new CLI("PREFETCH_WHEN_COLD_START", 1, 1);
        A04 = cli2;
        CLI cli3 = new CLI("FETCH_WHEN_ENTER_TAB", 2, 2);
        A02 = cli3;
        CLI cli4 = new CLI("PULL_TO_REFRESH", 3, 3);
        A05 = cli4;
        CLI cli5 = new CLI("SCROLL_NEXT_PAGE", 4, 4);
        A06 = cli5;
        CLI cli6 = new CLI("PERIODIC_SYNC", 5, 5);
        A03 = cli6;
        CLI[] cliArr = {cli, cli2, cli3, cli4, cli5, cli6, new CLI("LIGHTWEIGHT_PREFETCH", 6, 6)};
        A01 = cliArr;
        A00 = AbstractC269016z.A00(cliArr);
    }

    public CLI(String str, int i, int i2) {
        this.value = i2;
    }

    public static CLI valueOf(String str) {
        return (CLI) Enum.valueOf(CLI.class, str);
    }

    public static CLI[] values() {
        return (CLI[]) A01.clone();
    }
}

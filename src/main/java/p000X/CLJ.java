package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLJ[] A01;
    public static final CLJ A07;
    public final String message;
    public static final CLJ A02 = new CLJ("DATA_INCOMPLETE", 0, "The memory data is incomplete");
    public static final CLJ A03 = new CLJ("DATA_NULL", 1, "The memory data is null");
    public static final CLJ A06 = new CLJ("OBSERVER_TIMEOUT", 2, "Detail view observer timed out");
    public static final CLJ A04 = new CLJ("MAILBOX_CALLBACK_RESULT_VALUE", 3, "MailboxCallback result failure");
    public static final CLJ A05 = new CLJ("MEMORIES_MAILBOX_FETCH_FAILED", 4, "Failed to retrieve memories table from mailbox");

    static {
        CLJ clj = new CLJ("THREAD_KEY_CUTOVER_RESOLUTION_FAILED", 5, "Failed to resolve cutover thread key");
        A07 = clj;
        CLJ[] cljArr = {A02, A03, A06, A04, A05, clj};
        A01 = cljArr;
        A00 = AbstractC269016z.A00(cljArr);
    }

    public CLJ(String str, int i, String str2) {
        this.message = AbstractC10760Rg.A0Z("Memory Client Error: ", str2);
    }

    public static CLJ valueOf(String str) {
        return (CLJ) Enum.valueOf(CLJ.class, str);
    }

    public static CLJ[] values() {
        return (CLJ[]) A01.clone();
    }
}

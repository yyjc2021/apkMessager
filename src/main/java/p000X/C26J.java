package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.26J, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C26J {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C26J[] A01;
    public static final C26J A02;

    static {
        C26J c26j = new C26J("INBOX_TRAY", 0);
        A02 = c26j;
        C26J[] c26jArr = {c26j, new C26J("PEOPLE_TAB", 1)};
        A01 = c26jArr;
        A00 = AbstractC269016z.A00(c26jArr);
    }

    public C26J(String str, int i) {
    }

    public static C26J valueOf(String str) {
        return (C26J) Enum.valueOf(C26J.class, str);
    }

    public static C26J[] values() {
        return (C26J[]) A01.clone();
    }
}

package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.892, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass892 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ AnonymousClass892[] A01;
    public static final AnonymousClass892 A02;
    public static final AnonymousClass892 A03;
    public static final AnonymousClass892 A04;
    public static final AnonymousClass892 A05;
    public static final AnonymousClass892 A06;
    public static final AnonymousClass892 A07;

    static {
        AnonymousClass892 anonymousClass892 = new AnonymousClass892("NOT_TIGGERED", 0);
        A04 = anonymousClass892;
        AnonymousClass892 anonymousClass8922 = new AnonymousClass892("STARTED", 1);
        A06 = anonymousClass8922;
        AnonymousClass892 anonymousClass8923 = new AnonymousClass892("REBOUND", 2);
        A05 = anonymousClass8923;
        AnonymousClass892 anonymousClass8924 = new AnonymousClass892("SUCCEEDED", 3);
        A07 = anonymousClass8924;
        AnonymousClass892 anonymousClass8925 = new AnonymousClass892("CANCELLED", 4);
        A02 = anonymousClass8925;
        AnonymousClass892 anonymousClass8926 = new AnonymousClass892("FAILED", 5);
        A03 = anonymousClass8926;
        AnonymousClass892[] anonymousClass892Arr = {anonymousClass892, anonymousClass8922, anonymousClass8923, anonymousClass8924, anonymousClass8925, anonymousClass8926};
        A01 = anonymousClass892Arr;
        A00 = AbstractC269016z.A00(anonymousClass892Arr);
    }

    public AnonymousClass892(String str, int i) {
    }

    public static AnonymousClass892 valueOf(String str) {
        return (AnonymousClass892) Enum.valueOf(AnonymousClass892.class, str);
    }

    public static AnonymousClass892[] values() {
        return (AnonymousClass892[]) A01.clone();
    }
}

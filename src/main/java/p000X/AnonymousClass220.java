package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.220, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass220 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ AnonymousClass220[] A01;
    public static final AnonymousClass220 A02;
    public static final AnonymousClass220 A03;
    public static final AnonymousClass220 A04;

    static {
        AnonymousClass220 anonymousClass220 = new AnonymousClass220("Unknown", 0);
        A04 = anonymousClass220;
        AnonymousClass220 anonymousClass2202 = new AnonymousClass220("Off", 1);
        A02 = anonymousClass2202;
        AnonymousClass220 anonymousClass2203 = new AnonymousClass220("On", 2);
        A03 = anonymousClass2203;
        AnonymousClass220[] anonymousClass220Arr = {anonymousClass220, anonymousClass2202, anonymousClass2203};
        A01 = anonymousClass220Arr;
        A00 = AbstractC269016z.A00(anonymousClass220Arr);
    }

    public AnonymousClass220(String str, int i) {
    }

    public static AnonymousClass220 valueOf(String str) {
        return (AnonymousClass220) Enum.valueOf(AnonymousClass220.class, str);
    }

    public static AnonymousClass220[] values() {
        return (AnonymousClass220[]) A01.clone();
    }
}

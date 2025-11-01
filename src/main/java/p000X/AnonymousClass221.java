package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.221, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass221 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ AnonymousClass221[] A01;
    public static final AnonymousClass221 A02;
    public static final AnonymousClass221 A03;
    public static final AnonymousClass221 A04;
    public static final AnonymousClass221 A05;
    public final boolean isLoadingFinished;

    static {
        AnonymousClass221 anonymousClass221 = new AnonymousClass221("Initial", 0, false);
        A04 = anonymousClass221;
        AnonymousClass221 anonymousClass2212 = new AnonymousClass221("Loading", 1, false);
        A05 = anonymousClass2212;
        AnonymousClass221 anonymousClass2213 = new AnonymousClass221("Finished", 2, true);
        A03 = anonymousClass2213;
        AnonymousClass221 anonymousClass2214 = new AnonymousClass221("Error", 3, true);
        A02 = anonymousClass2214;
        AnonymousClass221[] anonymousClass221Arr = {anonymousClass221, anonymousClass2212, anonymousClass2213, anonymousClass2214};
        A01 = anonymousClass221Arr;
        A00 = AbstractC269016z.A00(anonymousClass221Arr);
    }

    public AnonymousClass221(String str, int i, boolean z) {
        this.isLoadingFinished = z;
    }

    public static AnonymousClass221 valueOf(String str) {
        return (AnonymousClass221) Enum.valueOf(AnonymousClass221.class, str);
    }

    public static AnonymousClass221[] values() {
        return (AnonymousClass221[]) A01.clone();
    }
}

package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.432, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass432 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ AnonymousClass432[] A01;
    public static final AnonymousClass432 A02;
    public static final AnonymousClass432 A03;
    public static final AnonymousClass432 A04;

    static {
        AnonymousClass432 anonymousClass432 = new AnonymousClass432("LOW_QUALITY_FAST_LOADING", 0);
        A04 = anonymousClass432;
        AnonymousClass432 anonymousClass4322 = new AnonymousClass432("DEFAULT", 1);
        A02 = anonymousClass4322;
        AnonymousClass432 anonymousClass4323 = new AnonymousClass432("HIGH_QUALITY_SLOW_LOADING", 2);
        A03 = anonymousClass4323;
        AnonymousClass432[] anonymousClass432Arr = {anonymousClass432, anonymousClass4322, anonymousClass4323, new AnonymousClass432("HIGHEST_QUALITY_SLOWEST_LOADING", 3)};
        A01 = anonymousClass432Arr;
        A00 = AbstractC269016z.A00(anonymousClass432Arr);
    }

    public AnonymousClass432(String str, int i) {
    }

    public static AnonymousClass432 valueOf(String str) {
        return (AnonymousClass432) Enum.valueOf(AnonymousClass432.class, str);
    }

    public static AnonymousClass432[] values() {
        return (AnonymousClass432[]) A01.clone();
    }
}

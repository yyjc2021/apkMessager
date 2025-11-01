package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.048, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass048 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ AnonymousClass048[] A01;
    public static final AnonymousClass048 A02;
    public static final AnonymousClass048 A03;
    public static final AnonymousClass048 A04;
    public static final AnonymousClass048 A05;
    public static final AnonymousClass048 A06;
    public static final AnonymousClass048 A07;
    public static final AnonymousClass048 A08;
    public static final AnonymousClass048 A09;
    public static final AnonymousClass048 A0A;
    public static final AnonymousClass048 A0B;

    static {
        AnonymousClass048 anonymousClass048 = new AnonymousClass048("NO_ANR_DETECTED", 0);
        A04 = anonymousClass048;
        AnonymousClass048 anonymousClass0482 = new AnonymousClass048("DURING_ANR", 1);
        A03 = anonymousClass0482;
        AnonymousClass048 anonymousClass0483 = new AnonymousClass048("ANR_RECOVERED", 2);
        A02 = anonymousClass0483;
        AnonymousClass048 anonymousClass0484 = new AnonymousClass048("SIGQUIT_RECEIVED_AM_UNCONFIRMED_MT_BLOCKED", 3);
        A0A = anonymousClass0484;
        AnonymousClass048 anonymousClass0485 = new AnonymousClass048("SIGQUIT_RECEIVED_AM_CONFIRMED_MT_BLOCKED", 4);
        A07 = anonymousClass0485;
        AnonymousClass048 anonymousClass0486 = new AnonymousClass048("SIGQUIT_RECEIVED_AM_CONFIRMED_MT_UNBLOCKED", 5);
        A08 = anonymousClass0486;
        AnonymousClass048 anonymousClass0487 = new AnonymousClass048("SIGQUIT_RECEIVED_AM_UNCONFIRMED_MT_UNBLOCKED", 6);
        A0B = anonymousClass0487;
        AnonymousClass048 anonymousClass0488 = new AnonymousClass048("SIGQUIT_RECEIVED_AM_EXPIRED_MT_BLOCKED", 7);
        A09 = anonymousClass0488;
        AnonymousClass048 anonymousClass0489 = new AnonymousClass048("NO_SIGQUIT_AM_CONFIRMED_MT_BLOCKED", 8);
        A05 = anonymousClass0489;
        AnonymousClass048 anonymousClass04810 = new AnonymousClass048("NO_SIGQUIT_AM_CONFIRMED_MT_UNBLOCKED", 9);
        A06 = anonymousClass04810;
        AnonymousClass048[] anonymousClass048Arr = {anonymousClass048, anonymousClass0482, anonymousClass0483, anonymousClass0484, anonymousClass0485, anonymousClass0486, anonymousClass0487, anonymousClass0488, anonymousClass0489, anonymousClass04810};
        A01 = anonymousClass048Arr;
        A00 = AbstractC269016z.A00(anonymousClass048Arr);
    }

    public static AnonymousClass048 valueOf(String str) {
        return (AnonymousClass048) Enum.valueOf(AnonymousClass048.class, str);
    }

    public static AnonymousClass048[] values() {
        return (AnonymousClass048[]) A01.clone();
    }

    public AnonymousClass048(String str, int i) {
    }
}

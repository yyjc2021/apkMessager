package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1CR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1CR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C1CR[] A01;
    public static final C1CR A02;
    public static final C1CR A03;
    public static final C1CR A04;
    public static final C1CR A05;
    public static final C1CR A06;
    public static final C1CR A07;
    public static final C1CR A08;
    public static final C1CR A09;
    public static final C1CR A0A;
    public static final C1CR A0B;
    public static final C1CR A0C;
    public static final C1CR A0D;

    static {
        C1CR c1cr = new C1CR("FACEBOOK", 0);
        A03 = c1cr;
        C1CR c1cr2 = new C1CR("INSTAGRAM", 1);
        A05 = c1cr2;
        C1CR c1cr3 = new C1CR("PAGE", 2);
        A08 = c1cr3;
        C1CR c1cr4 = new C1CR("EVENT", 3);
        A02 = c1cr4;
        C1CR c1cr5 = new C1CR("GROUP", 4);
        A04 = c1cr5;
        C1CR c1cr6 = new C1CR("PARENT_APPROVED_USER", 5);
        A09 = c1cr6;
        C1CR c1cr7 = new C1CR("MESSENGER_CALL_GUEST_USER", 6);
        A07 = c1cr7;
        C1CR c1cr8 = new C1CR("REDUCED_MESSAGING_ACTOR", 7);
        A0A = c1cr8;
        C1CR c1cr9 = new C1CR("UNAVAILABLE_MESSAGING_ACTOR", 8);
        A0C = c1cr9;
        C1CR c1cr10 = new C1CR("LIVE_CHAT_ONLY_PERSON", 9);
        A06 = c1cr10;
        C1CR c1cr11 = new C1CR("RTC_ACTOR", 10);
        A0B = c1cr11;
        C1CR c1cr12 = new C1CR("UNSET", 11);
        A0D = c1cr12;
        C1CR[] c1crArr = {c1cr, c1cr2, c1cr3, c1cr4, c1cr5, c1cr6, c1cr7, c1cr8, c1cr9, c1cr10, c1cr11, c1cr12};
        A01 = c1crArr;
        A00 = AbstractC269016z.A00(c1crArr);
    }

    public C1CR(String str, int i) {
    }

    public static C1CR valueOf(String str) {
        return (C1CR) Enum.valueOf(C1CR.class, str);
    }

    public static C1CR[] values() {
        return (C1CR[]) A01.clone();
    }
}

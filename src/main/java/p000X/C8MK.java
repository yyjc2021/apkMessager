package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8MK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8MK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8MK[] A01;
    public static final C8MK A02;
    public static final C8MK A03;

    static {
        C8MK c8mk = new C8MK("SHOW_UI", 0);
        A03 = c8mk;
        C8MK c8mk2 = new C8MK("INCOMING_CALL", 1);
        A02 = c8mk2;
        C8MK[] c8mkArr = {c8mk, c8mk2};
        A01 = c8mkArr;
        A00 = AbstractC269016z.A00(c8mkArr);
    }

    public C8MK(String str, int i) {
    }

    public static C8MK valueOf(String str) {
        return (C8MK) Enum.valueOf(C8MK.class, str);
    }

    public static C8MK[] values() {
        return (C8MK[]) A01.clone();
    }
}

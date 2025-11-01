package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2AV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2AV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C2AV[] A01;
    public static final C2AV A02;
    public static final C2AV A03;

    static {
        C2AV c2av = new C2AV("SENDER", 0);
        A03 = c2av;
        C2AV c2av2 = new C2AV("RECEIVER", 1);
        A02 = c2av2;
        C2AV[] c2avArr = {c2av, c2av2};
        A01 = c2avArr;
        A00 = AbstractC269016z.A00(c2avArr);
    }

    public C2AV(String str, int i) {
    }

    public static C2AV valueOf(String str) {
        return (C2AV) Enum.valueOf(C2AV.class, str);
    }

    public static C2AV[] values() {
        return (C2AV[]) A01.clone();
    }
}

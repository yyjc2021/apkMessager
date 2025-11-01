package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MG0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MG0[] A01;
    public static final MG0 A02;
    public static final MG0 A03;
    public static final MG0 A04;

    static {
        MG0 mg0 = new MG0("E2EE", 0);
        A02 = mg0;
        MG0 mg02 = new MG0("OT", 1);
        A04 = mg02;
        MG0 mg03 = new MG0("NONE", 2);
        A03 = mg03;
        MG0[] mg0Arr = {mg0, mg02, mg03};
        A01 = mg0Arr;
        A00 = AbstractC269016z.A00(mg0Arr);
    }

    public MG0(String str, int i) {
    }

    public static MG0 valueOf(String str) {
        return (MG0) Enum.valueOf(MG0.class, str);
    }

    public static MG0[] values() {
        return (MG0[]) A01.clone();
    }
}

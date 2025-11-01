package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YQ[] A01;
    public static final C9YQ A02;
    public static final C9YQ A03;
    public final int value;

    static {
        C9YQ c9yq = new C9YQ("NONE", 0, 0);
        A02 = c9yq;
        C9YQ c9yq2 = new C9YQ("PAUSE", 1, 1);
        A03 = c9yq2;
        C9YQ[] c9yqArr = {c9yq, c9yq2, new C9YQ("PAUSE_SHOW_UI_HINTS", 2, 2)};
        A01 = c9yqArr;
        A00 = AbstractC269016z.A00(c9yqArr);
    }

    public C9YQ(String str, int i, int i2) {
        this.value = i2;
    }

    public static C9YQ valueOf(String str) {
        return (C9YQ) Enum.valueOf(C9YQ.class, str);
    }

    public static C9YQ[] values() {
        return (C9YQ[]) A01.clone();
    }
}

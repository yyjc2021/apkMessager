package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YF[] A01;
    public static final C9YF A02;
    public static final C9YF A03;
    public static final C9YF A04;

    static {
        C9YF c9yf = new C9YF("ANIMATED_IMAGE", 0);
        A02 = c9yf;
        C9YF c9yf2 = new C9YF("VIDEO", 1);
        A04 = c9yf2;
        C9YF c9yf3 = new C9YF("STICKER", 2);
        A03 = c9yf3;
        C9YF[] c9yfArr = {c9yf, c9yf2, c9yf3};
        A01 = c9yfArr;
        A00 = AbstractC269016z.A00(c9yfArr);
    }

    public C9YF(String str, int i) {
    }

    public static C9YF valueOf(String str) {
        return (C9YF) Enum.valueOf(C9YF.class, str);
    }

    public static C9YF[] values() {
        return (C9YF[]) A01.clone();
    }
}

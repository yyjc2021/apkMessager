package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YX[] A01;
    public static final C9YX A02;
    public static final C9YX A03;
    public static final C9YX A04;
    public static final C9YX A05;
    public static final C9YX A06;
    public static final C9YX A07;
    public static final C9YX A08;
    public static final C9YX A09;
    public final String jsonValue;

    static {
        C9YX c9yx = new C9YX("JPG", 0, "JPG");
        A03 = c9yx;
        C9YX c9yx2 = new C9YX("PNG", 1, "PNG");
        A07 = c9yx2;
        C9YX c9yx3 = new C9YX("GIF", 2, "GIF");
        A02 = c9yx3;
        C9YX c9yx4 = new C9YX("WEBP", 3, "WEBP");
        A09 = c9yx4;
        C9YX c9yx5 = new C9YX("MP4", 4, "MP4");
        A06 = c9yx5;
        C9YX c9yx6 = new C9YX("WEBM", 5, "WEBM");
        A08 = c9yx6;
        C9YX c9yx7 = new C9YX("KEYFRAMES2", 6, "KEYFRAMES2");
        A04 = c9yx7;
        C9YX c9yx8 = new C9YX("LOTTIE", 7, "LOTTIE");
        A05 = c9yx8;
        C9YX[] c9yxArr = {c9yx, c9yx2, c9yx3, c9yx4, c9yx5, c9yx6, c9yx7, c9yx8};
        A01 = c9yxArr;
        A00 = AbstractC269016z.A00(c9yxArr);
    }

    public C9YX(String str, int i, String str2) {
        this.jsonValue = str2;
    }

    public static C9YX valueOf(String str) {
        return (C9YX) Enum.valueOf(C9YX.class, str);
    }

    public static C9YX[] values() {
        return (C9YX[]) A01.clone();
    }
}

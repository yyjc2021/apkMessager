package p000X;

import androidx.compose.p002ui.layout.WindowInsetsRulers;

/* loaded from: classes5.dex */
public final class A0I {
    public static final WindowInsetsRulers A00;
    public static final WindowInsetsRulers A01;
    public static final WindowInsetsRulers A02;
    public static final WindowInsetsRulers A03;
    public static final WindowInsetsRulers A04;
    public static final WindowInsetsRulers A05;
    public static final WindowInsetsRulers A06;
    public static final WindowInsetsRulers A07;
    public static final WindowInsetsRulers A08;
    public static final WindowInsetsRulers A09;
    public static final WindowInsetsRulers A0A;
    public static final WindowInsetsRulers A0B;
    public static final WindowInsetsRulers A0C;
    public static final /* synthetic */ A0I A0D = new A0I();

    static {
        K2M k2m = new K2M("caption bar");
        A00 = k2m;
        K2M k2m2 = new K2M("display cutout");
        A01 = k2m2;
        K2M k2m3 = new K2M("ime");
        A02 = k2m3;
        K2M k2m4 = new K2M("mandatory system gestures");
        A03 = k2m4;
        K2M k2m5 = new K2M("navigation bars");
        A04 = k2m5;
        K2M k2m6 = new K2M("status bars");
        A05 = k2m6;
        A0C = new K2N("system bars", new WindowInsetsRulers[]{k2m6, k2m5, k2m});
        K2M k2m7 = new K2M("system gestures");
        A06 = k2m7;
        K2M k2m8 = new K2M("tappable element");
        A07 = k2m8;
        K2M k2m9 = new K2M("waterfall");
        A08 = k2m9;
        A0A = new K2N("safe drawing", new WindowInsetsRulers[]{k2m6, k2m5, k2m, k2m2, k2m3, k2m8});
        A0B = new K2N("safe gestures", new WindowInsetsRulers[]{k2m4, k2m7, k2m8, k2m9});
        A09 = new K2N("safe content", new WindowInsetsRulers[]{k2m6, k2m5, k2m, k2m3, k2m7, k2m4, k2m8, k2m2, k2m9});
    }
}

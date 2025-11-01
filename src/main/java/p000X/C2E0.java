package p000X;

import java.util.List;

/* renamed from: X.2E0, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2E0 {
    public static final C2Da A00;
    public static final C2Da A01;
    public static final C2Da A02;
    public static final C2Da A03;
    public static final C2Da A04;
    public static final C2Da A05;
    public static final C2Da A06;
    public static final C2Da A07;
    public static final C2Da A08;
    public static final C2Da A09;
    public static final C2Da A0A;
    public static final C2Da A0B;
    public static final C2Da A0C;
    public static final C2Da A0D;
    public static final List A0E;

    static {
        C2Da c2Da = new C2Da("JPEG", "jpeg");
        A07 = c2Da;
        C2Da c2Da2 = new C2Da("PNG", "png");
        A08 = c2Da2;
        C2Da c2Da3 = new C2Da("GIF", "gif");
        A04 = c2Da3;
        C2Da c2Da4 = new C2Da("BMP", "bmp");
        A02 = c2Da4;
        C2Da c2Da5 = new C2Da("ICO", "ico");
        A06 = c2Da5;
        C2Da c2Da6 = new C2Da("WEBP_SIMPLE", "webp");
        A0D = c2Da6;
        C2Da c2Da7 = new C2Da("WEBP_LOSSLESS", "webp");
        A0C = c2Da7;
        C2Da c2Da8 = new C2Da("WEBP_EXTENDED", "webp");
        A0A = c2Da8;
        C2Da c2Da9 = new C2Da("WEBP_EXTENDED_WITH_ALPHA", "webp");
        A0B = c2Da9;
        C2Da c2Da10 = new C2Da("WEBP_ANIMATED", "webp");
        A09 = c2Da10;
        C2Da c2Da11 = new C2Da("HEIF", "heif");
        A05 = c2Da11;
        A03 = new C2Da("DNG", "dng");
        C2Da c2Da12 = new C2Da("BINARY_XML", "xml");
        A01 = c2Da12;
        C2Da c2Da13 = new C2Da("AVIF", "avif");
        A00 = c2Da13;
        A0E = AbstractC16250gj.A1H(c2Da, c2Da2, c2Da3, c2Da4, c2Da5, c2Da6, c2Da7, c2Da8, c2Da9, c2Da10, c2Da11, c2Da12, c2Da13);
    }

    public static final boolean A00(C2Da c2Da) {
        C24750yX.A0G(c2Da, 0);
        return c2Da == A0D || c2Da == A0C || c2Da == A0A || c2Da == A0B || c2Da == A09;
    }
}

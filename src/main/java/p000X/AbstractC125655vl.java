package p000X;

/* renamed from: X.5vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC125655vl {
    public static boolean[] A00 = new boolean[3];

    public static void A00(C84333w0 c84333w0, C91044Mv c91044Mv, C84273vu c84273vu) {
        c91044Mv.A0D = -1;
        c91044Mv.A0Q = -1;
        Integer[] numArr = c84273vu.A11;
        Integer num = numArr[0];
        Integer num2 = C0RG.A01;
        if (num != num2 && c91044Mv.A11[0] == C0RG.A0N) {
            C84293vw c84293vw = c91044Mv.A0e;
            int i = c84293vw.A02;
            int iA07 = c84273vu.A07();
            C84293vw c84293vw2 = c91044Mv.A0f;
            int i2 = iA07 - c84293vw2.A02;
            c84293vw.A03 = c84333w0.A09(c84293vw);
            c84293vw2.A03 = c84333w0.A09(c84293vw2);
            c84333w0.A0D(c84293vw.A03, i);
            c84333w0.A0D(c84293vw2.A03, i2);
            c91044Mv.A0D = 2;
            c91044Mv.A0V = i;
            int i3 = i2 - i;
            c91044Mv.A0S = i3;
            int i4 = c91044Mv.A0N;
            if (i3 < i4) {
                c91044Mv.A0S = i4;
            }
        }
        if (numArr[1] == num2 || c91044Mv.A11[1] != C0RG.A0N) {
            return;
        }
        C84293vw c84293vw3 = c91044Mv.A0g;
        int i5 = c84293vw3.A02;
        int iA06 = c84273vu.A06();
        C84293vw c84293vw4 = c91044Mv.A0a;
        int i6 = iA06 - c84293vw4.A02;
        c84293vw3.A03 = c84333w0.A09(c84293vw3);
        c84293vw4.A03 = c84333w0.A09(c84293vw4);
        c84333w0.A0D(c84293vw3.A03, i5);
        c84333w0.A0D(c84293vw4.A03, i6);
        if (c91044Mv.A08 > 0 || c91044Mv.A0R == 8) {
            C84293vw c84293vw5 = c91044Mv.A0Z;
            C84343w1 c84343w1A09 = c84333w0.A09(c84293vw5);
            c84293vw5.A03 = c84343w1A09;
            c84333w0.A0D(c84343w1A09, c91044Mv.A08 + i5);
        }
        c91044Mv.A0Q = 2;
        c91044Mv.A0W = i5;
        int i7 = i6 - i5;
        c91044Mv.A0A = i7;
        int i8 = c91044Mv.A0M;
        if (i7 < i8) {
            c91044Mv.A0A = i8;
        }
    }
}

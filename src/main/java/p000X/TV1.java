package p000X;

/* loaded from: classes11.dex */
public final class TV1 {
    public static final int A00(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        int length = iArr.length;
        int i = 0;
        for (int i2 = (length / 2) + 5; i2 < length; i2++) {
            i += iArr[i2];
        }
        return i;
    }

    public static final int A01(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        int length = iArr.length;
        int i = 0;
        for (int i2 = (length / 2) + 3; i2 < length; i2++) {
            i += iArr[i2];
        }
        return i;
    }

    public static final int A02(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        int length = iArr.length;
        int i = 0;
        for (int i2 = (length / 2) + 4; i2 < length; i2++) {
            i += iArr[i2];
        }
        return i;
    }

    public static final int A03(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        int length = iArr.length;
        int i = 0;
        for (int i2 = (length / 2) + 2; i2 < length; i2++) {
            i += iArr[i2];
        }
        return i;
    }

    public static final int A04(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        int length = iArr.length;
        int i = 0;
        for (int i2 = length / 2; i2 < length; i2++) {
            i += iArr[i2];
        }
        return i;
    }

    public static final void A05(InterfaceC09780Mr interfaceC09780Mr, String str, int i) {
        C24750yX.A0G(str, 1);
        if (i != 0) {
            interfaceC09780Mr.B04().A02(str, i);
        }
    }

    public final void A06(InterfaceC09780Mr interfaceC09780Mr, String str, int[] iArr, String[] strArr) {
        C24750yX.A0J(iArr, strArr);
        int length = (iArr.length / 2) - 1;
        int i = 0;
        while (length > 0) {
            i += iArr[length];
            length--;
            A05(interfaceC09780Mr, AbstractC10760Rg.A0Z(str, strArr[length]), i);
        }
    }
}

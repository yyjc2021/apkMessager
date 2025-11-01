package p000X;

/* renamed from: X.64w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1287764w {
    public static final int A00(AnonymousClass277 anonymousClass277) {
        switch (anonymousClass277) {
            case LEFT:
            case START:
                return 0;
            case TOP:
                return 1;
            case RIGHT:
            case END:
                return 2;
            case BOTTOM:
                return 3;
            default:
                throw AbstractC10760Rg.A04("Given unsupported edge ", anonymousClass277.name());
        }
    }

    public final int A01(AnonymousClass277 anonymousClass277, int[] iArr) {
        C24750yX.A0G(iArr, 0);
        return iArr[A00(anonymousClass277)];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void A02(AnonymousClass277 anonymousClass277, int[] iArr, int i) {
        int iA00;
        int i2 = 0;
        switch (anonymousClass277) {
            case LEFT:
            case TOP:
            case RIGHT:
            case BOTTOM:
            case START:
            case END:
                iA00 = A00(anonymousClass277);
                iArr[iA00] = i;
                break;
            case HORIZONTAL:
                iArr[0] = i;
                iA00 = 2;
                iArr[iA00] = i;
                break;
            case VERTICAL:
                iArr[1] = i;
                iA00 = 3;
                iArr[iA00] = i;
                break;
            case ALL:
                do {
                    iArr[i2] = i;
                    i2++;
                } while (i2 < 4);
        }
    }
}

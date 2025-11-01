package p000X;

/* renamed from: X.Lwk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46324Lwk extends MFD {

    /* renamed from: $t */
    public final int f2773$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C46324Lwk(int i) {
        String str;
        int i2;
        this.f2773$t = i;
        switch (i) {
            case 0:
                str = "ENTER_PIN_V2";
                i2 = 1;
                break;
            case 1:
                str = "ENTER_PASSWORD_V2";
                i2 = 3;
                break;
            case 2:
                str = "ENTER_PASSWORD_V3";
                i2 = 4;
                break;
            case 3:
                str = "CONFIRMATION_V2";
                i2 = 5;
                break;
            case 4:
                str = "PIN_LOCKED";
                i2 = 6;
                break;
            default:
                str = "RESET_CVV_PAYPAL";
                i2 = 7;
                break;
        }
        super(str, i2);
    }
}

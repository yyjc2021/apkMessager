package p000X;

import com.facebook.msys.mci.AccountSession;

/* renamed from: X.1oj */
/* loaded from: classes2.dex */
public final class C39971oj {
    public C4BH A00;
    public C4BH A01;
    public C4BH A02;
    public C4BH A03;
    public final C4GV A04;
    public final AccountSession A05;

    public C39971oj(C4GV c4gv, AccountSession accountSession) {
        C24750yX.A0G(c4gv, 2);
        this.A05 = accountSession;
        this.A04 = c4gv;
        C1X5.A00();
    }

    public final void A00() {
        if (this.A01 != null) {
            this.A05.getSessionedNotificationCenter().removeEveryObserver(this.A01);
            this.A01 = null;
        }
        if (this.A02 != null) {
            this.A05.getSessionedNotificationCenter().removeEveryObserver(this.A02);
            this.A02 = null;
        }
        if (this.A03 != null) {
            this.A05.getSessionedNotificationCenter().removeEveryObserver(this.A03);
            this.A03 = null;
        }
        if (this.A00 != null) {
            this.A05.getSessionedNotificationCenter().removeEveryObserver(this.A00);
            this.A00 = null;
        }
    }

    public final void A01(boolean z) {
        if (this.A01 == null) {
            this.A01 = new C4MM(this, 0);
            this.A05.getSessionedNotificationCenter().addObserver(this.A01, "MEMContextConnectionStateChangeNotification", 5, null);
        }
        if (this.A02 == null) {
            this.A02 = new C4MM(this, 1);
            this.A05.getSessionedNotificationCenter().addObserver(this.A02, "MEMContextLoginFailureNotRegisteredNotification", 5, null);
        }
        if (z) {
            if (this.A03 == null) {
                this.A03 = new C4MM(this, 2);
                this.A05.getSessionedNotificationCenter().addObserver(this.A03, "MEMContextLoginFailureDeviceTooOldNotification", 5, null);
            }
            if (this.A00 == null) {
                this.A00 = new C4MM(this, 3);
                this.A05.getSessionedNotificationCenter().addObserver(this.A00, "MEMContextClientExpirationNotification", 5, null);
            }
        }
    }
}

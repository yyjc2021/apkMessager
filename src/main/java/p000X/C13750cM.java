package p000X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: X.0cM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13750cM implements InterfaceC12890ax {
    public int A00;
    public C13160bO A01;

    @Override // p000X.InterfaceC12890ax
    public void DC2(Message message) {
        C13160bO c13160bO;
        C24750yX.A0G(message, 0);
        int i = this.A00;
        if (i == 1) {
            c13160bO = this.A01;
        } else {
            if (i != 2) {
                return;
            }
            c13160bO = this.A01;
            c13160bO.A04(message);
        }
        c13160bO.A02();
    }

    @Override // p000X.InterfaceC12890ax
    public void AUh(Message message) {
        C13160bO c13160bO;
        int i = this.A00;
        if (i == 1) {
            c13160bO = this.A01;
        } else {
            if (i != 2) {
                return;
            }
            c13160bO = this.A01;
            c13160bO.A03();
        }
        c13160bO.A05 = SystemClock.uptimeMillis();
        c13160bO.A04 = SystemClock.currentThreadTimeMillis();
    }

    @Override // p000X.InterfaceC12890ax
    public void AUk() {
        C13160bO c13160bO;
        int i = this.A00;
        if (i == 1) {
            c13160bO = this.A01;
        } else {
            if (i != 2) {
                return;
            }
            c13160bO = this.A01;
            c13160bO.A03();
        }
        c13160bO.A05 = SystemClock.uptimeMillis();
        c13160bO.A04 = SystemClock.currentThreadTimeMillis();
    }

    @Override // p000X.InterfaceC12890ax
    public void DCS() {
        C13160bO c13160bO;
        int i = this.A00;
        if (i == 1) {
            c13160bO = this.A01;
        } else {
            if (i != 2) {
                return;
            }
            c13160bO = this.A01;
            c13160bO.A0A = true;
        }
        c13160bO.A02();
    }

    @Override // p000X.InterfaceC12890ax
    public void DCH(Looper looper, String str) {
    }
}

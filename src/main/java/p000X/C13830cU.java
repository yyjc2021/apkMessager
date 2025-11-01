package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13830cU implements InterfaceC12890ax {
    public long A00;
    public Handler A01;
    public C13320be A02;
    public ConcurrentHashMap A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.InterfaceC12890ax
    public void AUk() {
        AUh(null);
    }

    @Override // p000X.InterfaceC12890ax
    public void DCS() {
        if (this.A04) {
            DC2(null);
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void AUh(Message message) {
        C13320be c13320be;
        try {
            if (this.A04) {
                c13320be = this.A02;
                ((C13160bO) c13320be).A05 = SystemClock.uptimeMillis();
                ((C13160bO) c13320be).A04 = SystemClock.currentThreadTimeMillis();
                Iterator itA11 = AnonymousClass001.A11(this.A03);
                while (itA11.hasNext()) {
                    C13840cV c13840cV = (C13840cV) itA11.next();
                    if (!c13840cV.A0F) {
                        long jA01 = c13320be.A01();
                        if (((C13160bO) c13320be).A02 == -1) {
                            jA01 = ((C13160bO) c13320be).A05 - c13840cV.A08;
                        }
                        c13840cV.A02++;
                        c13840cV.A0B += jA01;
                        if (((C13160bO) c13320be).A0A) {
                            c13840cV.A03++;
                            c13840cV.A0A += jA01;
                        }
                        if (jA01 > 200) {
                            c13840cV.A04++;
                            if (jA01 > c13840cV.A05) {
                                c13840cV.A0D = c13320be.A06();
                            }
                        }
                        c13840cV.A05 = Math.max(jA01, c13840cV.A05);
                        long j = ((C13160bO) c13320be).A06;
                        long j2 = j > 0 ? ((C13160bO) c13320be).A02 - j : -1L;
                        if (j2 > c13840cV.A07) {
                            c13840cV.A07 = j2;
                            c13840cV.A0C = c13320be.A06();
                            c13840cV.A06 = c13320be.A01();
                        }
                    }
                }
            } else {
                c13320be = this.A02;
            }
            c13320be.A03();
        } catch (Throwable th) {
            this.A02.A03();
            throw th;
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void DC2(Message message) {
        if (this.A04) {
            C13320be c13320be = this.A02;
            c13320be.A09 = null;
            c13320be.A05 = -1L;
            c13320be.A04(message);
            c13320be.A02();
            c13320be.A01 = 0;
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void DCH(Looper looper, String str) {
    }
}

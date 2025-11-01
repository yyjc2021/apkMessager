package p000X;

import android.os.Debug;
import java.util.List;
import java.util.Properties;
import java.util.Random;

/* renamed from: X.0cR */
/* loaded from: classes.dex */
public final class C13800cR implements InterfaceC13260bY, InterfaceC13110bJ, InterfaceC13180bQ {
    public byte A00;
    public byte A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public RunnableC13340bg A08;
    public C13810cS A09;
    public C20670qJ A0A;
    public InterfaceC13780cP A0B;
    public C20700qN A0C;
    public C20830qb A0D;
    public String A0E;
    public Random A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public byte[] A0J;
    public Class[] A0K;
    public Class[] A0L;
    public C13320be A0M;

    @Override // p000X.InterfaceC13260bY
    public synchronized C13320be Ahi() {
        return this.A0M;
    }

    @Override // p000X.InterfaceC13250bX
    public final void Bk8(C13320be c13320be) {
        Integer num;
        byte[] bArr;
        int iIntValue;
        synchronized (c13320be) {
            this.A0M = null;
            C20700qN c20700qN = this.A0C;
            if (c20700qN != null) {
                Integer num2 = c13320be.A08;
                synchronized (c20700qN) {
                    if (A00(c13320be)) {
                        num = C0RG.A01;
                        if (num2 != num) {
                            if (num2 == C0RG.A00 || num2 == C0RG.A0Y) {
                                C13810cS c13810cS = this.A09;
                                bArr = this.A0J;
                                iIntValue = c13810cS.A03(c13320be, this.A0D, bArr, this.A05).intValue();
                            } else {
                                if (num2 == C0RG.A0N) {
                                    c20700qN.A0B();
                                }
                                C20830qb c20830qb = this.A0D;
                                bArr = this.A0J;
                                boolean zA02 = C13810cS.A02(c13320be, c20830qb, bArr, 0);
                                iIntValue = 3;
                                if (zA02) {
                                    iIntValue = 4;
                                }
                            }
                            C20700qN c20700qN2 = this.A0C;
                            if (c20700qN2 != null) {
                                try {
                                    try {
                                        c20700qN2.A0F(iIntValue, bArr);
                                    } catch (IllegalStateException unused) {
                                        c20700qN2.A0C();
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                        }
                    } else {
                        if (num2 == C0RG.A0C) {
                            c20700qN.A0B();
                        }
                        num = C0RG.A00;
                    }
                    c13320be.A08(num);
                }
            }
        }
    }

    @Override // p000X.InterfaceC13260bY
    public void BkC(C13320be c13320be) {
        Integer num;
        synchronized (c13320be) {
            C20700qN c20700qN = this.A0C;
            if (c20700qN != null && this.A0H) {
                Integer num2 = c13320be.A08;
                Integer num3 = C0RG.A01;
                if (num2 != num3 && ((C13160bO) c13320be).A05 == -1) {
                    synchronized (c20700qN) {
                        C13320be c13320be2 = this.A0M;
                        if (c13320be2 != null && c13320be2 == c13320be) {
                            Integer num4 = c13320be2.A08;
                            Integer num5 = C0RG.A0N;
                            if (num4 == num5) {
                                c20700qN.A0B();
                            } else if (num4 == C0RG.A00 || num4 == C0RG.A0Y) {
                                C13810cS c13810cS = this.A09;
                                byte[] bArr = this.A0J;
                                c13810cS.A03(c13320be2, this.A0D, bArr, this.A05);
                                Integer num6 = C0RG.A0C;
                                C20700qN c20700qN2 = this.A0C;
                                if (c20700qN2 != null) {
                                    try {
                                        try {
                                            c20700qN2.A0F(2, bArr);
                                        } catch (IllegalStateException unused) {
                                            c20700qN2.A0C();
                                        }
                                    } catch (Exception unused2) {
                                    }
                                }
                                this.A0M.A08(num6);
                            }
                            C13320be c13320be3 = this.A0M;
                            C20830qb c20830qb = this.A0D;
                            byte[] bArr2 = this.A0J;
                            C13810cS.A00(c13320be3.A01(), 0, bArr2);
                            C13810cS.A00(c13320be3.A00(), 4, bArr2);
                            if (C13130bL.A02.A01.get()) {
                                num3 = C0RG.A0C;
                            }
                            bArr2[8] = AbstractC13120bK.A00(num3);
                            List list = c13320be3.A0A;
                            if (list == null || list.isEmpty()) {
                                num = C0RG.A15;
                            } else {
                                C13810cS.A01(c13320be3, c20830qb, bArr2, 9);
                                num = C0RG.A0u;
                            }
                            int iIntValue = num.intValue();
                            C20700qN c20700qN3 = this.A0C;
                            if (c20700qN3 != null) {
                                try {
                                    try {
                                        c20700qN3.A0F(iIntValue, bArr2);
                                    } catch (IllegalStateException unused3) {
                                        c20700qN3.A0C();
                                    }
                                } catch (Exception unused4) {
                                }
                            }
                            this.A0M.A08(num5);
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC13250bX
    public final void BkD(C13320be c13320be) {
        synchronized (c13320be) {
            this.A0M = c13320be;
            C20700qN c20700qN = this.A0C;
            if (c20700qN != null) {
                c13320be.A08(C0RG.A00);
                if (!A00(c13320be)) {
                    if (((C13160bO) c13320be).A05 == -1) {
                        if (this.A0I) {
                            c13320be.A08(C0RG.A0Y);
                        }
                    }
                }
                synchronized (c20700qN) {
                    C13810cS c13810cS = this.A09;
                    byte[] bArr = this.A0J;
                    Integer numA03 = c13810cS.A03(c13320be, this.A0D, bArr, this.A05);
                    int iIntValue = numA03.intValue();
                    C20700qN c20700qN2 = this.A0C;
                    if (c20700qN2 != null) {
                        try {
                            try {
                                c20700qN2.A0F(iIntValue, bArr);
                            } catch (Exception unused) {
                            }
                        } catch (IllegalStateException unused2) {
                            c20700qN2.A0C();
                        }
                    }
                    Integer num = C0RG.A01;
                    if (numA03 != num && numA03 != C0RG.A0j) {
                        num = C0RG.A0C;
                    }
                    c13320be.A08(num);
                }
            }
        }
    }

    private boolean A00(C13320be c13320be) {
        if (c13320be.A05(this.A04)) {
            return true;
        }
        for (Class cls : this.A0L) {
            if (cls != null && ((C13160bO) c13320be).A09 == cls && ((C13160bO) c13320be).A07 == null) {
                return true;
            }
        }
        for (Class cls2 : this.A0K) {
            if (cls2 != null && ((C13160bO) c13320be).A07 == cls2) {
                return true;
            }
        }
        Integer num = c13320be.A08;
        return num == C0RG.A01 || num == C0RG.A0N;
    }

    @Override // p000X.InterfaceC13260bY
    public void Bpf(String str) {
        if (this.A0G || this.A0C == null) {
            return;
        }
        this.A0G = true;
        C20830qb c20830qb = this.A0D;
        String[] strArr = {"nativePollOnce:bg", "nativePollOnce", "android.view.Choreographer$FrameHandler", "android.view.Choreographer$FrameDisplayEventReceiver", "android.os.Handler", "android.app.ActivityThread$H", "android.os.Handler", "android.os.BinderProxy", "android.view.ViewRootImpl$ViewRootHandler", "android.app.ActivityThread$ContextCleanupInfo", "android.app.ActivityThread$CreateServiceData", "android.app.ActivityThread$BindServiceData"};
        synchronized (c20830qb) {
            int i = 0;
            do {
                String str2 = strArr[i];
                Properties properties = c20830qb.A02;
                if (properties.getProperty(str2) == null) {
                    short s = (short) (c20830qb.A03 + 1);
                    c20830qb.A03 = s;
                    properties.setProperty(str2, Short.toString(s));
                }
                i++;
            } while (i < 12);
            C20830qb.A00(c20830qb);
        }
        RunnableC13340bg runnableC13340bg = this.A08;
        if (runnableC13340bg == null || Debug.isDebuggerConnected()) {
            return;
        }
        runnableC13340bg.A00(0L, false);
    }

    @Override // p000X.InterfaceC13250bX
    public String getName() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC13110bJ
    public void ARy(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C20700qN c20700qN = this.A0C;
        if (c20700qN != null) {
            byte b = z ? (byte) 1 : (byte) 2;
            synchronized (c20700qN) {
                c20700qN.A0D(4, b);
                c20700qN.A0E(3, jCurrentTimeMillis);
                c20700qN.A0D(6, this.A01);
                c20700qN.A0E(5, this.A07);
            }
            this.A01 = b;
            this.A07 = jCurrentTimeMillis;
        }
    }

    @Override // p000X.InterfaceC13260bY
    public String BFR(long j) {
        throw AnonymousClass001.A0p();
    }
}

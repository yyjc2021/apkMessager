package p000X;

import android.graphics.Bitmap;
import android.os.Handler;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: X.R1z */
/* loaded from: classes10.dex */
public final class C54352R1z implements InterfaceC22295AjI {
    public int A00;
    public int A01;
    public Handler A02;
    public C174648Di A03;
    public QOU A04;
    public C52765Pt0 A05;
    public C52874Puu A06;
    public QP0 A07;
    public C174668Dk A08;
    public InterfaceC22225Ai3 A09;
    public C174378Ce A0A;
    public C174348Cb A0B;
    public Runnable A0C;
    public Runnable A0D;
    public Runnable A0E;
    public ThreadPoolExecutor A0F;
    public boolean A0G;
    public byte[] A0H;
    public volatile boolean A0I;
    public volatile boolean A0J;
    public volatile boolean A0K;

    public static void A00(Bitmap bitmap, C54352R1z c54352R1z, Exception exc, int i, boolean z, boolean z2) {
        C52874Puu c52874Puu = c54352R1z.A06;
        Integer num = C0RG.A0C;
        if (i == 0) {
            c52874Puu.A01(num);
            if (c54352R1z.A0K) {
                c52874Puu.A01(C0RG.A00);
            }
        } else {
            c52874Puu.A00(exc, num);
            if (c54352R1z.A0K) {
                c52874Puu.A00(exc, C0RG.A00);
            }
        }
        InterfaceC55789Rpf interfaceC55789Rpf = c54352R1z.A04.A03;
        if (interfaceC55789Rpf != null) {
            interfaceC55789Rpf.BtQ();
        }
        c54352R1z.A02.post(new RVY(bitmap, c54352R1z, exc, i, z2, z));
    }

    public static void A01(C54352R1z c54352R1z) {
        if (c54352R1z.A0J) {
            return;
        }
        c54352R1z.A0H = null;
        C174648Di c174648Di = c54352R1z.A03;
        if (c174648Di != null) {
            C8D2.A05(c174648Di.A00);
            c54352R1z.A03 = null;
        }
        c54352R1z.A0J = true;
    }

    public static void A02(C54352R1z c54352R1z) throws IOException {
        Bitmap bitmap;
        C174648Di c174648Di = c54352R1z.A03;
        if (c174648Di != null) {
            C8D2.A05(c174648Di.A00);
            c54352R1z.A03 = null;
        }
        int iIntValue = c54352R1z.A05.A00.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                bitmap = null;
            } else if (iIntValue == 2) {
                byte[] bArr = c54352R1z.A0H;
                if (bArr == null) {
                    throw AnonymousClass001.A0P("Not able to processFullSizeBitmapAndSaveFile, mJpegData should not be null.");
                }
                boolean zA02 = AbstractC174778Dv.A02(c54352R1z.A09.ASz(bArr), c54352R1z.A0A);
                bitmap = null;
                if (c54352R1z.A0G || !zA02) {
                    c54352R1z.A05(null, 1);
                    return;
                }
            } else if (iIntValue == 3) {
                try {
                    File fileCreateTempFile = File.createTempFile("fb_camera_temp", ".jpeg");
                    if (c54352R1z.A0H == null) {
                        throw AnonymousClass001.A0P("Not able to saveJpegDataToTempFile, mJpegData should not be null.");
                    }
                    C24750yX.A0G(fileCreateTempFile, 0);
                    (fileCreateTempFile instanceof C38161kz ? (C38161kz) fileCreateTempFile : new C38161kz(fileCreateTempFile.getPath())).A00(c54352R1z.A0H);
                    c54352R1z.A0H = null;
                    QEC qec = new QEC(c54352R1z);
                    ThreadPoolExecutor threadPoolExecutor = c54352R1z.A0F;
                    C52586Ppt c52586Ppt = new C52586Ppt();
                    c52586Ppt.A00 = 0;
                    if (threadPoolExecutor == null) {
                        throw AnonymousClass001.A0L("providerListener and executor are required.");
                    }
                    c52586Ppt.A01 = qec;
                    c52586Ppt.A03 = threadPoolExecutor;
                    synchronized (c52586Ppt) {
                        int i = c52586Ppt.A00;
                        if (i != 0) {
                            throw C18O.A0V("Invalid state to call prepare: ", i);
                        }
                        c52586Ppt.A02 = fileCreateTempFile;
                        c52586Ppt.A00 = 1;
                    }
                    c54352R1z.A06.A01(C0RG.A0N);
                    c54352R1z.A02.post(new RQ6(c54352R1z, c52586Ppt));
                    return;
                } catch (IOException e) {
                    A03(c54352R1z, new C51784P2p("Failed to save jpeg data to file.", e));
                }
            }
            c54352R1z.A0F.execute(new RQ4(bitmap, c54352R1z));
            return;
        }
        A01(c54352R1z);
    }

    public static void A03(C54352R1z c54352R1z, Exception exc) {
        c54352R1z.A06.A00(exc, C0RG.A0N);
        c54352R1z.A02.post(new RQ5(c54352R1z, exc));
    }

    public static void A04(C54352R1z c54352R1z, boolean z) {
        c54352R1z.A06.A02(z, C0RG.A00);
        c54352R1z.A0K = true;
        if (!z && c54352R1z.A05.A01) {
            c54352R1z.A02.postDelayed(c54352R1z.A0C, 200L);
            return;
        }
        C174668Dk c174668Dk = c54352R1z.A08;
        C174378Ce c174378Ce = c54352R1z.A0A;
        QHA qha = new QHA(c54352R1z, z);
        int i = c174378Ce.A01;
        int i2 = c174378Ce.A00;
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        C8D2 c8d2 = c174668Dk.A00.A00;
        c8d2.A0I(null, new R20(qha, c174668Dk), (C8D2.A09(c8d2) && c8d2.A06.A0B()) ? new C174378Ce(iMax, iMin) : new C174378Ce(iMin, iMax), null, false, false);
    }

    private void A05(C174378Ce c174378Ce, int i) {
        this.A01 = i;
        byte[] bArr = this.A0H;
        C174378Ce c174378Ce2 = this.A0A;
        Integer numValueOf = this.A0B.A01.BXU(98) ? Integer.valueOf(this.A00) : null;
        this.A0F.execute(new RWQ(this.A07, this.A09, c174378Ce, c174378Ce2, numValueOf, bArr, this.A0G));
    }

    @Override // p000X.InterfaceC22157Agl
    public void BtW(AbstractC52316PkX abstractC52316PkX) {
        C52765Pt0 c52765Pt0 = this.A05;
        if (c52765Pt0.A01) {
            A00(null, this, abstractC52316PkX, 1, false, false);
        }
        if (c52765Pt0.A00 != C0RG.A00) {
            A03(this, abstractC52316PkX);
        }
        A01(this);
    }

    @Override // p000X.InterfaceC22157Agl
    public void Bta() {
    }

    @Override // p000X.InterfaceC22295AjI
    public void Bte(byte[] bArr) throws IOException {
        if (this.A0J) {
            return;
        }
        this.A0I = false;
        if (bArr == null) {
            BtW(C51784P2p.A01("Jpeg data received from camera is null."));
            return;
        }
        this.A0H = bArr;
        if (!this.A05.A01) {
            A02(this);
            return;
        }
        C174378Ce c174378Ce = this.A0A;
        int i = c174378Ce.A01;
        int i2 = c174378Ce.A00;
        int i3 = i * i2;
        double d = i3 < 524288 ? 1.0d : i3 < 2097152 ? 0.8d : 0.7d;
        A05(new C174378Ce((int) (i * d), (int) (i2 * d)), 0);
    }

    @Override // p000X.InterfaceC22157Agl
    public void Btj() {
        this.A0I = true;
        InterfaceC55789Rpf interfaceC55789Rpf = this.A04.A03;
        if (interfaceC55789Rpf != null) {
            interfaceC55789Rpf.C0L();
        }
        C52765Pt0 c52765Pt0 = this.A05;
        if (c52765Pt0.A02) {
            A04(this, false);
        }
        if (c52765Pt0.A01) {
            this.A06.A02(false, C0RG.A0C);
        }
        if (c52765Pt0.A00 != C0RG.A00) {
            this.A06.A02(false, C0RG.A0N);
        }
    }
}

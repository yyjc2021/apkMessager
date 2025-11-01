package p000X;

import android.view.animation.AnimationUtils;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class S8v extends AbstractC58773TcR implements InterfaceC60143UAl, InterfaceC161697hX {
    public boolean A00;
    public C62D A03;
    public Runnable A04;
    public boolean A05;
    public final /* synthetic */ AbstractC59561TsQ A07;
    public long A02 = -1;
    public int A01 = 0;
    public final TCV A06 = new TCV();

    public S8v(AbstractC59561TsQ abstractC59561TsQ) {
        this.A07 = abstractC59561TsQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00() {
        float fSignum;
        float f;
        if (this.A03 == null) {
            TCV tcv = this.A06;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f2 = this.A02;
            int i = (tcv.A00 + 1) % 20;
            tcv.A00 = i;
            long[] jArr = tcv.A02;
            jArr[i] = jCurrentAnimationTimeMillis;
            float[] fArr = tcv.A01;
            fArr[i] = f2;
            C62D c62d = new C62D(new C62E());
            this.A03 = c62d;
            C62G c62g = new C62G();
            c62g.A02(1.0f);
            c62g.A03(200.0f);
            c62d.A07 = c62g;
            c62d.A02 = f2;
            c62d.A09 = true;
            c62d.A06(this);
            C62D c62d2 = this.A03;
            int i2 = tcv.A00;
            if (i2 != 0 || jArr[i2] != Long.MIN_VALUE) {
                long j = jArr[i2];
                int i3 = 0;
                long j2 = j;
                while (true) {
                    long j3 = jArr[i2];
                    if (j3 == Long.MIN_VALUE) {
                        break;
                    }
                    float f3 = j - j3;
                    float fAbs = Math.abs(j3 - j2);
                    if (f3 > 100.0f || fAbs > 40.0f) {
                        break;
                    }
                    if (i2 == 0) {
                        i2 = 20;
                    }
                    i2--;
                    i3++;
                    if (i3 >= 20) {
                        break;
                    } else {
                        j2 = j3;
                    }
                }
                if (i3 < 2) {
                    f = 0.0f;
                } else {
                    if (i3 == 2) {
                        int i4 = i2 - 1;
                        if (i2 == 0) {
                            i4 = 19;
                        }
                        float f4 = j - jArr[i4];
                        if (f4 != 0.0f) {
                            fSignum = (fArr[i2] - fArr[i4]) / f4;
                        }
                        f = 0.0f;
                    } else {
                        int i5 = (((i2 - i3) + 20) + 1) % 20;
                        int i6 = ((i2 + 1) + 20) % 20;
                        long j4 = jArr[i5];
                        float f5 = fArr[i5];
                        int i7 = i5 + 1;
                        float fSignum2 = 0.0f;
                        for (int i8 = i7 % 20; i8 != i6; i8 = (i8 + 1) % 20) {
                            long j5 = jArr[i8];
                            long j6 = j5 - j4;
                            if (j6 != 0.0f) {
                                float f6 = fArr[i8];
                                float f7 = (f6 - f5) / j6;
                                fSignum2 += (f7 - ((float) (Math.signum(fSignum2) * Math.sqrt(Math.abs(fSignum2) * 2.0f)))) * Math.abs(f7);
                                if (i8 == i7) {
                                    fSignum2 *= 0.5f;
                                }
                                f5 = f6;
                                j4 = j5;
                            }
                        }
                        fSignum = (float) (Math.signum(fSignum2) * Math.sqrt(Math.abs(fSignum2) * 2.0f));
                    }
                    f = fSignum * 1000.0f;
                }
            }
            c62d2.A03 = f;
            c62d2.A00 = this.A07.A04 + 1;
            c62d2.A01 = -1.0f;
            c62d2.A04 = 4.0f;
            c62d2.A05(new C42297K2c(this, 0));
        }
    }

    public void A03() {
        AbstractC59561TsQ abstractC59561TsQ = this.A07;
        long j = abstractC59561TsQ.A04 == 0 ? 1L : 0L;
        abstractC59561TsQ.A0Q(j, this.A02);
        this.A02 = j;
    }

    public void A04() {
        this.A00 = true;
        int i = this.A01;
        if (i == 1) {
            this.A01 = 0;
            A8L();
        } else if (i == 2) {
            this.A01 = 0;
            A8M(this.A04);
        }
    }

    public /* synthetic */ void A05(float f, boolean z) {
        AbstractC59561TsQ abstractC59561TsQ;
        UBI ubi;
        boolean z2;
        if (z) {
            return;
        }
        if (f < 1.0f) {
            AbstractC59561TsQ abstractC59561TsQ2 = this.A07;
            long j = abstractC59561TsQ2.A04;
            ArrayList arrayList = ((C56460S8l) abstractC59561TsQ2).A02;
            AbstractC59561TsQ abstractC59561TsQ3 = 0 >= arrayList.size() ? null : (AbstractC59561TsQ) arrayList.get(0);
            abstractC59561TsQ = abstractC59561TsQ3.A09;
            abstractC59561TsQ3.A09 = null;
            abstractC59561TsQ2.A0Q(-1L, this.A02);
            abstractC59561TsQ2.A0Q(j, -1L);
            this.A02 = j;
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
            abstractC59561TsQ2.A0F.clear();
            if (abstractC59561TsQ == null) {
                return;
            }
            ubi = UBI.A01;
            z2 = true;
        } else {
            abstractC59561TsQ = this.A07;
            ubi = UBI.A01;
            z2 = false;
        }
        AbstractC59561TsQ.A09(ubi, abstractC59561TsQ, abstractC59561TsQ, z2);
    }

    @Override // p000X.InterfaceC60143UAl
    public void A8L() {
        if (this.A00) {
            A00();
            this.A03.A04(this.A07.A04 + 1);
        } else {
            this.A01 = 1;
            this.A04 = null;
        }
    }

    @Override // p000X.InterfaceC60143UAl
    public void A8M(Runnable runnable) {
        this.A04 = runnable;
        if (!this.A00) {
            this.A01 = 2;
        } else {
            A00();
            this.A03.A04(0.0f);
        }
    }

    @Override // p000X.InterfaceC60143UAl
    public boolean BaO() {
        return this.A00;
    }

    @Override // p000X.InterfaceC161697hX
    public void BpE(float f) {
        AbstractC59561TsQ abstractC59561TsQ = this.A07;
        long jMax = Math.max(-1L, Math.min(abstractC59561TsQ.A04 + 1, Math.round(f)));
        abstractC59561TsQ.A0Q(jMax, this.A02);
        this.A02 = jMax;
    }

    @Override // p000X.AbstractC58773TcR, p000X.UAk
    public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
        this.A05 = true;
    }

    @Override // p000X.InterfaceC60143UAl
    public void Cxz(long j) {
        if (this.A03 != null) {
            throw AnonymousClass001.A0P("setCurrentPlayTimeMillis() called after animation has been started");
        }
        long j2 = this.A02;
        if (j == j2 || !this.A00) {
            return;
        }
        if (!this.A05) {
            if (j != 0 || j2 <= 0) {
                long j3 = this.A07.A04;
                if (j == j3 && j2 < j3) {
                    j = j3 + 1;
                }
            } else {
                j = -1;
            }
            if (j != j2) {
                this.A07.A0Q(j, j2);
                this.A02 = j;
            }
        }
        TCV tcv = this.A06;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i = (tcv.A00 + 1) % 20;
        tcv.A00 = i;
        tcv.A02[i] = jCurrentAnimationTimeMillis;
        tcv.A01[i] = j;
    }

    @Override // p000X.InterfaceC60143UAl
    public long getDurationMillis() {
        return this.A07.A04;
    }
}

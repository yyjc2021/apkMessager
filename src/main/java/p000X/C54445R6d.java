package p000X;

import android.opengl.GLES30;
import java.util.List;

/* renamed from: X.R6d, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54445R6d implements InterfaceC55911RsD {
    public int A00;
    public int A01;
    public int A02;
    public C52770Pt6 A03;
    public QEE A04;
    public QYK A05;
    public R6I A06;
    public R69 A07;
    public Object A08;
    public List A09;

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ InterfaceC55999Ru2 Apr(Long l) {
        C54443R6b c54443R6b;
        Object obj = this.A08;
        synchronized (obj) {
            R6I r6i = this.A06;
            if (r6i != null) {
                this.A03.A00(r6i);
            }
            this.A01--;
            while (!AbstractC165607oQ.A1b(this.A09)) {
                try {
                    obj.wait(this.A02);
                } catch (InterruptedException unused) {
                }
                if (!AbstractC165607oQ.A1b(this.A09)) {
                    throw AnonymousClass001.A0T("decoding took too long :(");
                }
            }
            Object objRemove = this.A09.remove(0);
            if (objRemove == null) {
                throw AnonymousClass001.A0O();
            }
            this.A06 = (R6I) objRemove;
            long j = this.A04.A00;
            if (j == 0) {
                throw AnonymousClass001.A0T("can't wait for non existing fence");
            }
            GLES30.glWaitSync(j, 0, -1L);
            R6I r6i2 = this.A06;
            C24750yX.A0F(r6i2);
            c54443R6b = r6i2.A0A;
            C24750yX.A0C(c54443R6b);
            obj.notifyAll();
        }
        return c54443R6b;
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ int AtD() {
        return 0;
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ void Czg(C52376PmE c52376PmE) {
    }

    @Override // p000X.InterfaceC55911RsD
    public void D1y(InterfaceC55685Rmm interfaceC55685Rmm) {
        throw AnonymousClass001.A0p();
    }
}

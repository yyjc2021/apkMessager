package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* loaded from: classes10.dex */
public final class QKn {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Integer A05;
    public Integer A06;
    public final QHC A07;
    public final C273418w A08;
    public final Context A09;

    public QKn() {
        Context contextA00 = FbInjector.A00();
        this.A09 = contextA00;
        C24750yX.A0C(contextA00);
        C273418w c273418wA01 = C273318u.A01(contextA00, 66397);
        this.A08 = c273418wA01;
        this.A06 = C0RG.A0N;
        this.A02 = ((C177158Rg) C273418w.A0D(c273418wA01)).A02();
        this.A01 = ((C177158Rg) C273418w.A0D(this.A08)).A01();
        C273418w.A0D(this.A08);
        this.A00 = 1;
        QHC qhc = new QHC();
        this.A07 = qhc;
        int i = this.A02;
        int i2 = this.A01;
        qhc.A00 = Math.max(i, i2);
        qhc.A01 = Math.min(i, i2);
        ((C177158Rg) C273418w.A0D(this.A08)).A03();
    }
}

package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RBv */
/* loaded from: classes10.dex */
public final class C54586RBv implements InterfaceC56028RuZ {
    public int A00;
    public long A01;
    public long A02;
    public Context A03;
    public CallerContext A04;
    public C2D2 A05;
    public InterfaceC55819RqF A06;
    public InterfaceC56003Ru7 A07;
    public QZ6 A08;
    public InterfaceC55826RqM A09;
    public boolean A0A;
    public long A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    /* JADX WARN: Finally extract failed */
    private final void A00() {
        if (this.A0A) {
            return;
        }
        try {
            if (!this.A0E) {
                this.A0E = true;
            }
            C2D2 c2d2 = this.A05;
            if (c2d2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
            InterfaceC56003Ru7 interfaceC56003Ru7 = this.A07;
            if (interfaceC56003Ru7 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC56003Ru7.DHe(this.A00, bitmapA0C);
            C2D2 c2d22 = this.A05;
            if (c2d22 != null) {
                c2d22.close();
            }
            this.A05 = null;
            this.A0A = true;
        } catch (Throwable th) {
            C2D2 c2d23 = this.A05;
            if (c2d23 != null) {
                c2d23.close();
            }
            this.A05 = null;
            throw th;
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AFa() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AHT(int i) {
        this.A00 = i;
        QZ6 qz6 = this.A08;
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        C53778Qax c53778QaxA07 = c54044Qmv.A07(PfR.A05, i);
        if (c53778QaxA07 != null) {
            List list = c53778QaxA07.A04;
            if (!AnonymousClass001.A0v(list).isEmpty()) {
                int i2 = ((C52891PvD) AnonymousClass001.A0v(list).get(0)).A00;
                this.A02 = AbstractC50864Ofz.A0e(list, 0).A02;
                QSX qsx = qz6.A0E;
                this.A0C = qsx.A1s();
                this.A0D = qsx.A1u();
                this.A01 = QVD.A00(i2, this.A02, this.A0C);
            }
        }
        this.A07 = this.A09.AK3();
    }

    @Override // p000X.InterfaceC56028RuZ
    public long AMt() {
        long jMin;
        double micros;
        long j;
        A00();
        long j2 = this.A0B;
        if (this.A0D) {
            long j3 = this.A02;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long micros2 = j3 - timeUnit.toMicros(1L);
            long j4 = this.A0B;
            if (j4 >= micros2) {
                jMin = j4 + QVD.A00;
            } else {
                micros = j4 + timeUnit.toMicros(1L);
                j = micros2 + QVD.A00;
                jMin = (long) Math.min(micros, j);
            }
        } else if (this.A0C) {
            long j5 = this.A02 - QVD.A01;
            if (j2 >= (0 < j5 ? j5 : 0L)) {
                jMin = j2 + QVD.A00;
            } else {
                micros = j2 + this.A01;
                j = 0;
                if (0 < j5) {
                    j = j5;
                }
                jMin = (long) Math.min(micros, j);
            }
        } else {
            jMin = this.A01 + j2;
        }
        this.A0B = jMin;
        return j2;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void AMu(long j) {
        A00();
        this.A0B = j;
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void AOP() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void AQX() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public long Ahd() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC56028RuZ
    public Map AyQ() {
        HashMap mapA0w = AnonymousClass001.A0w();
        QR4 qr4 = new QR4();
        qr4.A03 = 0L;
        qr4.A00 = this.A02;
        mapA0w.put(AbstractC93734aB.A10(), qr4);
        return mapA0w;
    }

    @Override // p000X.InterfaceC56028RuZ
    public long B1w() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ boolean BRA() {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ boolean BRQ(long j) {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BS2() {
        return true;
    }

    @Override // p000X.InterfaceC56028RuZ
    public void BUU() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public boolean BWP() {
        return false;
    }

    @Override // p000X.InterfaceC56028RuZ
    public long CuX(long j) {
        A00();
        this.A0B = j;
        return j;
    }

    @Override // p000X.InterfaceC56028RuZ
    public /* synthetic */ void DI7(long j) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void DJZ(C51764P1g c51764P1g) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void DLR(long j) {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void cancel() {
    }

    @Override // p000X.InterfaceC56028RuZ
    public void release() {
        if (this.A0E) {
            this.A0E = false;
        }
        InterfaceC56003Ru7 interfaceC56003Ru7 = this.A07;
        if (interfaceC56003Ru7 != null) {
            interfaceC56003Ru7.AUb();
        }
        C2D2 c2d2 = this.A05;
        if (c2d2 != null) {
            c2d2.close();
        }
    }

    @Override // p000X.InterfaceC56028RuZ
    public void start() throws IOException {
        C54044Qmv c54044Qmv = this.A08.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C53778Qax c53778QaxA07 = c54044Qmv.A07(PfR.A05, this.A00);
        if (c53778QaxA07 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        File file = ((C52891PvD) AnonymousClass001.A0v(c53778QaxA07.A04).get(0)).A04.A01;
        AbstractC54086QoK.A08(file);
        Uri uriFromFile = Uri.fromFile(file);
        InterfaceC55819RqF interfaceC55819RqF = this.A06;
        AbstractC54086QoK.A08(interfaceC55819RqF);
        Context context = this.A03;
        C24750yX.A0F(uriFromFile);
        C2D2 c2d2Be7 = interfaceC55819RqF.Be7(context, uriFromFile, this.A04);
        this.A05 = c2d2Be7;
        if (c2d2Be7 == null) {
            throw AnonymousClass001.A0H("Bitmap cannot be loaded");
        }
    }
}

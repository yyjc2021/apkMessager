package p000X;

import android.media.MediaCodec;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R79 implements InterfaceC55865RrJ {
    public final /* synthetic */ C53876Qhn A00;

    public R79(C53876Qhn c53876Qhn) {
        this.A00 = c53876Qhn;
    }

    @Override // p000X.InterfaceC55865RrJ
    public void BzC(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        try {
            this.A00.A0H.A01(bufferInfo, byteBuffer);
        } catch (IOException | InterruptedException unused) {
            QNZ qnz = this.A00.A0C;
            if (qnz != null) {
                qnz.A00();
            }
        }
    }

    @Override // p000X.InterfaceC55865RrJ
    public void BzL() {
        R3E r3e = (R3E) this.A00.A0A;
        if (r3e.A08 || r3e.A0A) {
            return;
        }
        long jAMT = r3e.A02.AMT();
        if (!r3e.A09) {
            r3e.A09 = true;
            r3e.A01 = jAMT;
        }
        long j = r3e.A01 + r3e.A00;
        Iterator it = r3e.A07.iterator();
        if (jAMT >= j) {
            while (it.hasNext()) {
                ((InterfaceC55639Rm2) it.next()).BwZ();
            }
            r3e.A08 = true;
        } else {
            while (it.hasNext()) {
                it.next();
            }
            InterfaceC22161Agp interfaceC22161Agp = r3e.A04;
            C24750yX.A0F(interfaceC22161Agp);
            interfaceC22161Agp.Blv(r3e);
        }
    }

    @Override // p000X.InterfaceC55865RrJ
    public void C3L(Exception exc, Map map) {
        QNZ qnz = this.A00.A0C;
        if (qnz != null) {
            qnz.A00();
        }
    }
}

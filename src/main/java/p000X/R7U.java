package p000X;

import android.util.Pair;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final /* synthetic */ class R7U implements InterfaceC55692Rmt {
    public final /* synthetic */ C51678OxX A00;

    public /* synthetic */ R7U(C51678OxX c51678OxX) {
        this.A00 = c51678OxX;
    }

    @Override // p000X.InterfaceC55692Rmt
    public final void CMA(C53726QZp c53726QZp) {
        R2Q r2q;
        ByteBuffer byteBuffer;
        C51678OxX c51678OxX = this.A00;
        InterfaceC55626Rlo interfaceC55626Rlo = c51678OxX.A06;
        InterfaceC56033Ruf interfaceC56033Ruf = c51678OxX.A0i;
        if (interfaceC56033Ruf == null || !interfaceC56033Ruf.isConnected() || interfaceC55626Rlo == null) {
            return;
        }
        try {
            int iBD3 = interfaceC56033Ruf.BD3();
            int i = c51678OxX.A00;
            if (i != -1) {
                iBD3 = ((iBD3 + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) + ((((AbstractC51679OxY) c51678OxX).A00 == 1 ? 90 : -90) * i)) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            }
            R2Q[] r2qArr = null;
            if (c53726QZp != null) {
                C53468QIs[] c53468QIsArr = c53726QZp.A0B;
                if (c53468QIsArr != null) {
                    int length = c53468QIsArr.length;
                    R2Q[] r2qArr2 = new R2Q[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        C53468QIs c53468QIs = c53468QIsArr[i2];
                        if (c53468QIs == null || (byteBuffer = c53468QIs.A02) == null) {
                            r2q = null;
                        } else {
                            int i3 = c53468QIs.A00;
                            int i4 = c53468QIs.A01;
                            r2q = new R2Q();
                            r2q.A02 = byteBuffer;
                            r2q.A00 = i3;
                            r2q.A01 = i4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        r2qArr2[i2] = r2q;
                    }
                    r2qArr = r2qArr2;
                }
                byte[] bArr = c53726QZp.A09;
                float[] fArr = c53726QZp.A0A;
                Pair pair = c53726QZp.A04;
                Long l = c53726QZp.A07;
                Float f = c53726QZp.A05;
                Long l2 = c53726QZp.A06;
                int i5 = c53726QZp.A01;
                long j = c53726QZp.A03;
                boolean z = c53726QZp.A08;
                int i6 = c53726QZp.A02;
                int i7 = c53726QZp.A00;
                C52720PsD c52720PsD = new C52720PsD();
                c52720PsD.A0A = bArr;
                c52720PsD.A0C = r2qArr;
                c52720PsD.A0B = fArr;
                c52720PsD.A05 = pair;
                c52720PsD.A08 = l;
                c52720PsD.A06 = f;
                c52720PsD.A07 = l2;
                c52720PsD.A01 = i5;
                c52720PsD.A04 = j;
                c52720PsD.A09 = z;
                c52720PsD.A03 = i6;
                c52720PsD.A00 = i7;
                c52720PsD.A02 = iBD3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC55626Rlo.onPreviewFrame(c52720PsD);
            }
        } catch (C55179Rbs unused) {
        }
    }
}

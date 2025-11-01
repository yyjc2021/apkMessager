package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBL implements InterfaceC55996Rty {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public MediaFormat A07;
    public MediaFormat A08;
    public InterfaceC55723RnO A09;
    public C53926Qj3 A0A;
    public InterfaceC55875RrU A0B;
    public PfR A0C;
    public InterfaceC55918RsM A0D;
    public QGH A0E;
    public QJj A0F;
    public QSX A0G;
    public String A0H;
    public String A0I;
    public Map A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public int A0O;
    public long A0P;
    public C38F A0Q;
    public InterfaceC55996Rty A0R;

    private final void A00(long j) {
        String path;
        long j2;
        if (this.A0L || (path = this.A0H) == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this.A0I);
            sbA0k.append("segmentingMuxer_");
            sbA0k.append(this.A0O);
            sbA0k.append("_");
            sbA0k.append(System.currentTimeMillis());
            sbA0k.append("_");
            sbA0k.append(this.A0C.name());
            File fileALx = this.A0B.ALx(C24750yX.A03(sbA0k), ".mp4");
            if (fileALx == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            path = fileALx.getPath();
        }
        boolean z = this.A0N;
        C38F c38f = new C38F(path);
        c38f.mListener = null;
        c38f.mIsClosed = false;
        c38f.mIsTailing = false;
        c38f.mFileCreatedCondition = new CountDownLatch(1);
        c38f.mIsTailing = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0Q = c38f;
        boolean z2 = this.A0M;
        QSX qsx = this.A0G;
        Map map = this.A0J;
        InterfaceC55723RnO interfaceC55723RnO = this.A09;
        boolean z3 = false;
        String str = null;
        int iA1M = qsx != null ? qsx.A1M() : -1;
        if (z2) {
            str = "1000000";
            z3 = true;
        }
        Map map2 = map != null ? map : null;
        InterfaceC55723RnO interfaceC55723RnO2 = interfaceC55723RnO != null ? interfaceC55723RnO : null;
        InterfaceC55918RsM interfaceC55918RsM = this.A0D;
        C52670PrO c52670PrO = new C52670PrO();
        c52670PrO.A00 = 20;
        c52670PrO.A03 = str;
        c52670PrO.A05 = z3;
        c52670PrO.A01 = iA1M;
        c52670PrO.A04 = map2;
        c52670PrO.A02 = interfaceC55723RnO2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC55996Rty interfaceC55996RtyAL9 = interfaceC55918RsM.AL9(c52670PrO);
        this.A0R = interfaceC55996RtyAL9;
        if (z) {
            C38F c38f2 = this.A0Q;
            if (c38f2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            RBI rbi = new RBI();
            rbi.A02 = interfaceC55996RtyAL9;
            rbi.A01 = c38f2;
            rbi.A00 = 2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0R = rbi;
            interfaceC55996RtyAL9 = rbi;
        }
        C38F c38f3 = this.A0Q;
        if (c38f3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC55996RtyAL9.AHW(AbstractC50863Ofy.A0s(c38f3));
        MediaFormat mediaFormat = this.A07;
        if (mediaFormat != null) {
            InterfaceC55996Rty interfaceC55996Rty = this.A0R;
            if (interfaceC55996Rty == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC55996Rty.CwS(mediaFormat);
            this.A0P = j;
        }
        MediaFormat mediaFormat2 = this.A08;
        if (mediaFormat2 != null) {
            InterfaceC55996Rty interfaceC55996Rty2 = this.A0R;
            if (interfaceC55996Rty2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC55996Rty2.D6N(mediaFormat2);
            InterfaceC55996Rty interfaceC55996Rty3 = this.A0R;
            if (interfaceC55996Rty3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC55996Rty3.D2I(this.A00);
            this.A06 = j;
        }
        InterfaceC55996Rty interfaceC55996Rty4 = this.A0R;
        if (interfaceC55996Rty4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC55996Rty4.start();
        this.A0O++;
        this.A01 = 0L;
        QJj qJj = this.A0F;
        if (qJj != null) {
            C38F c38f4 = this.A0Q;
            if (c38f4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            PfR pfR = this.A0C;
            C24750yX.A0G(pfR, 1);
            InterfaceC55970RtT interfaceC55970RtT = qJj.A03.A0D.A0B;
            if (interfaceC55970RtT != null) {
                if (pfR == PfR.A05) {
                    j2 = qJj.A01 / r1.A00;
                } else {
                    PfR pfR2 = PfR.A02;
                    j2 = qJj.A00;
                    if (pfR != pfR2) {
                        j2 += qJj.A01;
                    }
                }
                interfaceC55970RtT.CSo(c38f4, j2);
            }
        }
    }

    private final void A01(InterfaceC55996Rty interfaceC55996Rty, long j, boolean z) {
        QJj qJj;
        Map map;
        InterfaceC56022RuS interfaceC56022RuS;
        if (interfaceC55996Rty == null || (qJj = this.A0F) == null) {
            return;
        }
        C38F c38f = this.A0Q;
        if (c38f == null) {
            throw AnonymousClass001.A0O();
        }
        PfR pfR = this.A0C;
        MediaFormat mediaFormat = this.A08;
        C24750yX.A0G(pfR, 1);
        C52890PvC c52890PvC = qJj.A03;
        c52890PvC.A0J = z;
        QZ6 qz6 = c52890PvC.A0D;
        InterfaceC55970RtT interfaceC55970RtT = qz6.A0B;
        if (interfaceC55970RtT != null) {
            C53733QZw c53733QZw = qJj.A02;
            long j2 = c53733QZw.A08;
            long length = c38f.length();
            int i = c53733QZw.A05;
            int i2 = c53733QZw.A03;
            long j3 = c53733QZw.A06;
            C53734QZx c53734QZx = qz6.A0A;
            C53926Qj3 c53926Qj3 = c52890PvC.A08;
            if (pfR != PfR.A02 || (interfaceC56022RuS = c52890PvC.A0A) == null) {
                map = c52890PvC.A0I;
            } else {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put(0, interfaceC56022RuS.AyQ());
                map = mapA0w;
            }
            C24750yX.A0G(c53926Qj3, 12);
            C53774Qan c53774Qan = new C53774Qan(mediaFormat, c53926Qj3, c53734QZx, pfR, c38f, map, 0.0d, i, i2, -1, j2, length, j3, j, -1L, z);
            c52890PvC.A0F.add(c53774Qan);
            interfaceC55970RtT.CSq(c53774Qan);
        }
    }

    public static final void A02(RBL rbl, boolean z) {
        InterfaceC55996Rty interfaceC55996Rty = rbl.A0R;
        C38F c38f = rbl.A0Q;
        if (interfaceC55996Rty == null || !interfaceC55996Rty.BbR()) {
            return;
        }
        try {
            interfaceC55996Rty.stop();
            if (!z || c38f == null) {
                return;
            }
            c38f.delete();
        } catch (RuntimeException e) {
            if (c38f != null && c38f.exists()) {
                c38f.A00();
            }
            throw C18N.A0r("Cannot stop the muxer", e);
        }
    }

    @Override // p000X.InterfaceC55996Rty
    public void AHW(String str) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55996Rty
    public String B1T() {
        InterfaceC55996Rty interfaceC55996Rty = this.A0R;
        if (interfaceC55996Rty != null) {
            return interfaceC55996Rty.B1T();
        }
        return null;
    }

    @Override // p000X.InterfaceC55996Rty
    public boolean BbR() {
        return this.A0K;
    }

    @Override // p000X.InterfaceC55996Rty
    public void CwS(MediaFormat mediaFormat) {
        this.A07 = mediaFormat;
    }

    @Override // p000X.InterfaceC55996Rty
    public void D2I(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC55996Rty
    public void D6N(MediaFormat mediaFormat) {
        this.A08 = mediaFormat;
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMC(InterfaceC55876RrV interfaceC55876RrV) {
        MediaCodec.BufferInfo bufferInfoAcZ = interfaceC55876RrV.AcZ();
        if (this.A0P == -1) {
            this.A0P = bufferInfoAcZ.presentationTimeUs;
        }
        InterfaceC55996Rty interfaceC55996Rty = this.A0R;
        if (interfaceC55996Rty == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC55996Rty.DMC(interfaceC55876RrV);
        long j = this.A01 + bufferInfoAcZ.size;
        this.A01 = j;
        this.A0A.A03 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0085  */
    @Override // p000X.InterfaceC55996Rty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DMh(InterfaceC55876RrV interfaceC55876RrV) {
        C24750yX.A0G(interfaceC55876RrV, 0);
        MediaCodec.BufferInfo bufferInfoAcZ = interfaceC55876RrV.AcZ();
        if (this.A06 == -1) {
            this.A06 = bufferInfoAcZ.presentationTimeUs;
        }
        if ((bufferInfoAcZ.flags & 2) != 0) {
            List list = this.A0E.A00;
            RB4 rb4 = new RB4();
            if (interfaceC55876RrV.getByteBuffer() == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ByteBuffer byteBuffer = interfaceC55876RrV.getByteBuffer();
            if (byteBuffer == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.limit());
            byteBufferAllocateDirect.put(byteBuffer.asReadOnlyBuffer());
            rb4.A01 = byteBufferAllocateDirect;
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            rb4.A00 = bufferInfo;
            MediaCodec.BufferInfo bufferInfoAcZ2 = interfaceC55876RrV.AcZ();
            bufferInfo.set(bufferInfoAcZ2.offset, bufferInfoAcZ2.size, bufferInfoAcZ2.presentationTimeUs, bufferInfoAcZ2.flags);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(rb4);
        }
        boolean z = false;
        if ((bufferInfoAcZ.flags & 1) != 0) {
            long j = bufferInfoAcZ.presentationTimeUs;
            boolean zA1S = C18O.A1S(((j - this.A06) > this.A04 ? 1 : ((j - this.A06) == this.A04 ? 0 : -1)));
            long j2 = this.A03;
            if (j2 > 0) {
                boolean z2 = this.A01 >= j2;
                if (this.A05 - j >= this.A02 && (zA1S || z2)) {
                    z = true;
                }
            }
        }
        if (z) {
            A02(this, false);
            A01(this.A0R, bufferInfoAcZ.presentationTimeUs - this.A06, false);
            A00(bufferInfoAcZ.presentationTimeUs);
            QGH qgh = this.A0E;
            InterfaceC55996Rty interfaceC55996Rty = this.A0R;
            if (interfaceC55996Rty == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Iterator it = qgh.A00.iterator();
            while (it.hasNext()) {
                interfaceC55996Rty.DMh((InterfaceC55876RrV) it.next());
            }
        }
        bufferInfoAcZ.presentationTimeUs -= this.A06;
        InterfaceC55996Rty interfaceC55996Rty2 = this.A0R;
        if (interfaceC55996Rty2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC55996Rty2.DMh(interfaceC55876RrV);
        long j3 = this.A01 + bufferInfoAcZ.size;
        this.A01 = j3;
        this.A0A.A03 = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000a  */
    @Override // p000X.InterfaceC55996Rty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void start() {
        boolean z;
        if (this.A07 == null) {
            z = this.A08 != null;
        }
        AbstractC54086QoK.A09(z, null);
        A00(-1L);
        this.A0K = true;
    }

    @Override // p000X.InterfaceC55996Rty
    public void stop() {
        try {
            A02(this, false);
            long j = this.A05;
            long j2 = this.A06;
            if (j2 != -1) {
                j = j2;
            }
            if (this.A0P != -1 && (!this.A0G.A22() || PfR.A02 == this.A0C)) {
                double dMin = Math.min(j, this.A0P);
                j = (long) dMin;
            }
            A01(this.A0R, j - j, true);
        } finally {
            this.A0K = false;
        }
    }
}

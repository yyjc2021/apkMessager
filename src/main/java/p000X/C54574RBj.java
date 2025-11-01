package p000X;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.HandlerThread;
import java.io.IOException;
import java.util.List;

/* renamed from: X.RBj */
/* loaded from: classes10.dex */
public final class C54574RBj implements InterfaceC56003Ru7 {
    public HandlerThread A00;
    public C51346OrA A01;
    public final /* synthetic */ C54581RBq A02;

    public C54574RBj(C54581RBq c54581RBq) {
        this.A02 = c54581RBq;
    }

    @Override // p000X.InterfaceC56003Ru7
    public long AMv(long j) {
        C54581RBq c54581RBq = this.A02;
        RB6 rb6 = c54581RBq.A04;
        long j2 = -1;
        if (rb6 != null && rb6.A02 >= 0) {
            MediaCodec.BufferInfo bufferInfo = rb6.A00;
            long j3 = bufferInfo.presentationTimeUs;
            C53783Qb5 c53783Qb5 = c54581RBq.A06;
            if (c53783Qb5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c53783Qb5.A07(rb6, C18O.A1S((j3 > 0L ? 1 : (j3 == 0L ? 0 : -1))));
            if ((bufferInfo.flags & 4) != 0) {
                c54581RBq.A0A = true;
            } else {
                if (bufferInfo.presentationTimeUs >= 0) {
                    RB6 rb62 = c54581RBq.A04;
                    if (rb62 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    MediaCodec.BufferInfo bufferInfo2 = rb62.A00;
                    QL6 ql6 = c54581RBq.A08;
                    if (ql6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ql6.A01++;
                    C54109QpU c54109QpU = ql6.A0B;
                    if (c54109QpU == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c54109QpU.A00();
                    long j4 = bufferInfo2.presentationTimeUs;
                    C53448QHu c53448QHu = c54581RBq.A02;
                    if (c53448QHu == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (j4 >= c53448QHu.A00 && !c53448QHu.A01) {
                        C54581RBq.A00(c54581RBq);
                    }
                }
                j2 = j3;
            }
            c54581RBq.A04 = null;
        }
        C53783Qb5 c53783Qb52 = c54581RBq.A06;
        if (c53783Qb52 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        RB6 rb6A02 = c53783Qb52.A02(j);
        if (rb6A02 == null || rb6A02.A02 < 0) {
            return j2;
        }
        c54581RBq.A04 = rb6A02;
        c54581RBq.A00 = rb6A02.A00.presentationTimeUs;
        return j2;
    }

    @Override // p000X.InterfaceC56003Ru7
    public RB6 ANm(long j) {
        C53783Qb5 c53783Qb5 = this.A02.A06;
        if (c53783Qb5 != null) {
            return c53783Qb5.A01(j);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56003Ru7
    public void AUb() throws Throwable {
        IllegalStateException illegalStateExceptionA00;
        QZR qzr = new QZR();
        C53783Qb5 c53783Qb5 = this.A02.A06;
        if (c53783Qb5 != null) {
            try {
                c53783Qb5.A05();
            } finally {
                try {
                } catch (Throwable th) {
                }
            }
        }
        qzr.A02();
    }

    @Override // p000X.InterfaceC56003Ru7
    public long Aiq() {
        return this.A02.A00;
    }

    @Override // p000X.InterfaceC56003Ru7
    public String Air() {
        C53783Qb5 c53783Qb5 = this.A02.A06;
        if (c53783Qb5 != null) {
            return c53783Qb5.A01;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56003Ru7
    public String Ait() {
        C53783Qb5 c53783Qb5 = this.A02.A06;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        MediaCodec mediaCodec = c53783Qb5.A05;
        String name = null;
        try {
            name = mediaCodec.getName();
            return name;
        } catch (IllegalStateException unused) {
            return name;
        }
    }

    @Override // p000X.InterfaceC56003Ru7
    public boolean Bc7() {
        return this.A02.A0A;
    }

    @Override // p000X.InterfaceC56003Ru7
    public void Cik(MediaFormat mediaFormat, QSX qsx, List list, int i, boolean z) throws P6E, IOException {
        C54581RBq c54581RBq;
        C53783Qb5 c53783Qb5A00;
        C24750yX.A0G(qsx, 3);
        if (qsx.A14()) {
            HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V("videolite_AsyncVideoDecoderThread");
            this.A00 = handlerThreadA0V;
            this.A01 = new C51346OrA(handlerThreadA0V);
        }
        if (list.isEmpty()) {
            String strA0q = AbstractC50863Ofy.A0q(mediaFormat);
            c54581RBq = this.A02;
            C54048Qn3 c54048Qn3 = QYO.A01;
            if (strA0q == null) {
                strA0q = "";
            }
            QL6 ql6 = c54581RBq.A08;
            if (ql6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c53783Qb5A00 = c54048Qn3.A06(mediaFormat, ql6.A04, qsx, this.A01, strA0q);
        } else {
            c54581RBq = this.A02;
            QYO qyo = c54581RBq.A05;
            QL6 ql62 = c54581RBq.A08;
            if (ql62 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c53783Qb5A00 = qyo.A00(mediaFormat, ql62.A04, qsx, this.A01, list, false);
        }
        c54581RBq.A06 = c53783Qb5A00;
        c53783Qb5A00.A04();
    }

    @Override // p000X.InterfaceC56003Ru7
    public void CkV(RB6 rb6) throws MediaCodec.CryptoException {
        C53783Qb5 c53783Qb5 = this.A02.A06;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        c53783Qb5.A06(rb6);
    }

    @Override // p000X.InterfaceC56003Ru7
    public boolean D8v() {
        return this.A02.A09;
    }

    @Override // p000X.InterfaceC56003Ru7
    public void DHe(int i, Bitmap bitmap) {
    }

    @Override // p000X.InterfaceC56003Ru7
    public void flush() {
    }
}

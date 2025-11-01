package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.OrA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51346OrA extends MediaCodec.Callback {
    public long A00;
    public MediaCodec.CodecException A01;
    public MediaFormat A02;
    public MediaFormat A03;
    public Handler A04;
    public IllegalStateException A05;
    public boolean A06;
    public final HandlerThread A07;
    public final QJR A08;
    public final Object A09 = AnonymousClass001.A0S();
    public final ArrayDeque A0A;

    public C51346OrA(HandlerThread handlerThread) {
        this.A07 = handlerThread;
        QJR qjr = new QJR();
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        qjr.A00 = iHighestOneBit - 1;
        qjr.A03 = new int[iHighestOneBit];
        this.A08 = qjr;
        this.A0A = AbstractC50863Ofy.A11();
    }

    public static final void A00(C51346OrA c51346OrA) {
        ArrayDeque arrayDeque = c51346OrA.A0A;
        if (!arrayDeque.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C53482QJk) next).A02 != null) {
                    arrayListA0t.add(next);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                c51346OrA.A03 = ((C53482QJk) AbstractC12100Xa.A0W(arrayListA0t)).A02;
            }
        }
        QJR qjr = c51346OrA.A08;
        qjr.A02 = qjr.A01;
        arrayDeque.clear();
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        C24750yX.A0G(codecException, 1);
        synchronized (this.A09) {
            this.A01 = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.A09) {
            QJR qjr = this.A08;
            int[] iArr = qjr.A03;
            int i2 = qjr.A02;
            iArr[i2] = i;
            int i3 = qjr.A00 & (i2 + 1);
            qjr.A02 = i3;
            int i4 = qjr.A01;
            if (i3 == i4) {
                int length = iArr.length;
                int i5 = length - i4;
                int i6 = length << 1;
                if (i6 < 0) {
                    throw AnonymousClass001.A0T("Max array capacity exceeded");
                }
                int[] iArr2 = new int[i6];
                C14O.A0N(iArr, iArr2, 0, i4, length);
                C14O.A0N(qjr.A03, iArr2, i5, 0, qjr.A01);
                qjr.A03 = iArr2;
                qjr.A01 = 0;
                qjr.A02 = length;
                qjr.A00 = i6 - 1;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        C24750yX.A0G(bufferInfo, 2);
        synchronized (this.A09) {
            MediaFormat mediaFormat = this.A03;
            if (mediaFormat != null) {
                this.A0A.addLast(new C53482QJk(null, mediaFormat, this, -2));
                this.A03 = null;
            }
            this.A0A.addLast(new C53482QJk(bufferInfo, null, this, i));
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        C24750yX.A0G(mediaFormat, 1);
        synchronized (this.A09) {
            this.A0A.addLast(new C53482QJk(null, mediaFormat, this, -2));
            this.A03 = null;
        }
    }
}

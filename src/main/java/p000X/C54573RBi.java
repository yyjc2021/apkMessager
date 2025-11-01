package p000X;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.facebook.common.dextricks.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RBi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54573RBi implements InterfaceC56003Ru7 {
    public boolean A00;
    public final /* synthetic */ C54580RBp A01;

    public C54573RBi(C54580RBp c54580RBp) {
        this.A01 = c54580RBp;
    }

    @Override // p000X.InterfaceC56003Ru7
    public long AMv(long j) {
        C54580RBp c54580RBp = this.A01;
        RB6 rb6 = c54580RBp.A01;
        if (rb6 != null) {
            LinkedBlockingQueue linkedBlockingQueue = c54580RBp.A03;
            if (linkedBlockingQueue == null) {
                throw AnonymousClass001.A0O();
            }
            linkedBlockingQueue.offer(rb6);
            c54580RBp.A01 = null;
        }
        RB6 rb62 = (RB6) c54580RBp.A06.poll();
        c54580RBp.A01 = rb62;
        if (rb62 != null) {
            MediaCodec.BufferInfo bufferInfo = rb62.A00;
            if ((bufferInfo.flags & 4) == 0) {
                return bufferInfo.presentationTimeUs;
            }
            this.A00 = true;
            LinkedBlockingQueue linkedBlockingQueue2 = c54580RBp.A03;
            if (linkedBlockingQueue2 == null) {
                throw AnonymousClass001.A0O();
            }
            linkedBlockingQueue2.offer(rb62);
            c54580RBp.A01 = null;
        }
        return -1L;
    }

    @Override // p000X.InterfaceC56003Ru7
    public RB6 ANm(long j) {
        LinkedBlockingQueue linkedBlockingQueue = this.A01.A03;
        if (linkedBlockingQueue != null) {
            return (RB6) linkedBlockingQueue.poll(j, TimeUnit.MICROSECONDS);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56003Ru7
    public void AUb() {
        C54580RBp c54580RBp = this.A01;
        ArrayList arrayList = c54580RBp.A02;
        if (arrayList != null) {
            arrayList.clear();
        }
        LinkedBlockingQueue linkedBlockingQueue = c54580RBp.A03;
        if (linkedBlockingQueue == null) {
            throw AnonymousClass001.A0O();
        }
        linkedBlockingQueue.clear();
        c54580RBp.A06.clear();
        c54580RBp.A03 = null;
    }

    @Override // p000X.InterfaceC56003Ru7
    public long Aiq() {
        RB6 rb6 = this.A01.A01;
        if (rb6 == null) {
            return -1L;
        }
        return rb6.A00.presentationTimeUs;
    }

    @Override // p000X.InterfaceC56003Ru7
    public String Air() {
        return null;
    }

    @Override // p000X.InterfaceC56003Ru7
    public String Ait() {
        return "VideoTranscoderPassThrough";
    }

    @Override // p000X.InterfaceC56003Ru7
    public boolean Bc7() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56003Ru7
    public void Cik(MediaFormat mediaFormat, QSX qsx, List list, int i, boolean z) {
        C24750yX.A0G(qsx, 3);
        C54580RBp c54580RBp = this.A01;
        c54580RBp.A00 = mediaFormat;
        c54580RBp.A04.countDown();
        int iMax = Math.max(Constants.LOAD_RESULT_NEED_REOPTIMIZATION, Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
        if (qsx.A1x()) {
            iMax = mediaFormat.getInteger("max-input-size") + (qsx.A1N() * 1024);
        }
        int i2 = 0;
        do {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iMax);
            ArrayList arrayListA0t = c54580RBp.A02;
            if (arrayListA0t == null) {
                arrayListA0t = AnonymousClass001.A0t();
                c54580RBp.A02 = arrayListA0t;
            }
            arrayListA0t.add(byteBufferAllocateDirect);
            C24750yX.A0F(byteBufferAllocateDirect);
            RB6 rb6 = new RB6(0, byteBufferAllocateDirect, new MediaCodec.BufferInfo());
            LinkedBlockingQueue linkedBlockingQueue = c54580RBp.A03;
            if (linkedBlockingQueue == null) {
                throw AnonymousClass001.A0O();
            }
            linkedBlockingQueue.offer(rb6);
            i2++;
        } while (i2 < 5);
    }

    @Override // p000X.InterfaceC56003Ru7
    public void CkV(RB6 rb6) {
        this.A01.A06.offer(rb6);
    }

    @Override // p000X.InterfaceC56003Ru7
    public boolean D8v() {
        return false;
    }

    @Override // p000X.InterfaceC56003Ru7
    public void DHe(int i, Bitmap bitmap) {
    }

    @Override // p000X.InterfaceC56003Ru7
    public void flush() {
    }
}

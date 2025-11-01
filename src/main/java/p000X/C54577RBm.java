package p000X;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.facebook.common.dextricks.Constants;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RBm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54577RBm implements InterfaceC56014RuK {
    public final /* synthetic */ C54580RBp A00;

    public C54577RBm(C54580RBp c54580RBp) {
        this.A00 = c54580RBp;
    }

    @Override // p000X.InterfaceC56014RuK
    public void A5n(MediaEffect mediaEffect, String str, String str2, int i) {
    }

    @Override // p000X.InterfaceC56014RuK
    public RB6 ANo() {
        C54580RBp c54580RBp = this.A00;
        if (c54580RBp.A08) {
            c54580RBp.A08 = false;
            RB6 rb6 = new RB6(-1, null, new MediaCodec.BufferInfo());
            rb6.A01 = true;
            return rb6;
        }
        if (!c54580RBp.A07) {
            c54580RBp.A07 = true;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
            ArrayList arrayListA0t = c54580RBp.A02;
            if (arrayListA0t == null) {
                arrayListA0t = AnonymousClass001.A0t();
                c54580RBp.A02 = arrayListA0t;
            }
            arrayListA0t.add(byteBufferAllocateDirect);
            C24750yX.A0F(byteBufferAllocateDirect);
            RB6 rb62 = new RB6(0, byteBufferAllocateDirect, new MediaCodec.BufferInfo());
            MediaFormat mediaFormat = c54580RBp.A00;
            if (mediaFormat == null) {
                throw AnonymousClass001.A0O();
            }
            if (AbstractC53227Q8a.A00(mediaFormat, rb62)) {
                return rb62;
            }
        }
        return (RB6) c54580RBp.A05.poll(250000L, TimeUnit.MICROSECONDS);
    }

    @Override // p000X.InterfaceC56014RuK
    public void AOV(String str) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void AP3(long j) {
        C54580RBp c54580RBp = this.A00;
        RB6 rb6 = c54580RBp.A01;
        if (rb6 != null) {
            rb6.A00.presentationTimeUs = j;
            c54580RBp.A05.offer(rb6);
            c54580RBp.A01 = null;
        }
    }

    @Override // p000X.InterfaceC56014RuK
    public void AQh(String str) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void AUb() {
        this.A00.A05.clear();
    }

    @Override // p000X.InterfaceC56014RuK
    public String Am4() {
        return "VideoTranscoderPassThrough";
    }

    @Override // p000X.InterfaceC56014RuK
    public MediaFormat B3l() {
        try {
            AnonymousClass002.A0I(this.A00.A04);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        MediaFormat mediaFormat = this.A00.A00;
        if (mediaFormat != null) {
            return mediaFormat;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56014RuK
    public int B3s() {
        MediaFormat mediaFormatB3l = B3l();
        String str = "rotation-degrees";
        if (!mediaFormatB3l.containsKey("rotation-degrees")) {
            str = "rotation";
            if (!mediaFormatB3l.containsKey("rotation")) {
                return 0;
            }
        }
        return mediaFormatB3l.getInteger(str);
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cim(Context context, C53733QZw c53733QZw, C53734QZx c53734QZx, C52400Pmg c52400Pmg, QSX qsx) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cmx(RB6 rb6) {
        LinkedBlockingQueue linkedBlockingQueue;
        if (rb6.A02 < 0 || (linkedBlockingQueue = this.A00.A03) == null) {
            return;
        }
        linkedBlockingQueue.offer(rb6);
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cob(MediaEffect mediaEffect, String str, String str2) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cpy(long j) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void DAq() {
        RB6 rb6 = new RB6(0, null, new MediaCodec.BufferInfo());
        rb6.Cwk(0, 0L, 4);
        this.A00.A05.offer(rb6);
    }

    @Override // p000X.InterfaceC56014RuK
    public void flush() {
    }
}

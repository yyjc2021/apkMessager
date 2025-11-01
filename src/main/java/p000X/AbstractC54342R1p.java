package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: X.R1p, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54342R1p implements InterfaceC22332Ajt {
    public MediaCodec.BufferInfo A00;
    public MediaCodec A01;
    public MediaFormat A02;
    public Handler A03;
    public InterfaceC55786Rpb A04;
    public C201689hd A05;
    public InterfaceC22331Ajs A06;
    public QFR A07;
    public volatile Integer A08;

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A01(MediaCodec mediaCodec, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        ByteBuffer inputBuffer;
        InterfaceC55621Rlj interfaceC55621Rlj;
        Integer num = this.A08;
        Integer num2 = C0RG.A0C;
        if (num == num2 && this.A01 == mediaCodec) {
            z = true;
            if (mediaCodec == null) {
            }
        } else {
            z = false;
        }
        if (z) {
            if (this instanceof C51653Ox4) {
                inputBuffer = mediaCodec.getInputBuffers()[i];
                inputBuffer.clear();
            } else {
                inputBuffer = mediaCodec.getInputBuffer(i);
                if (inputBuffer == null) {
                    this.A04.C3K(AbstractC50864Ofz.A0n("encoderInputBuffer : %d was null", null, AnonymousClass001.A1Z(i)));
                }
            }
            try {
                RJS rjs = new RJS(mediaCodec, inputBuffer, i);
                try {
                    if (this.A08 != num2 || (interfaceC55621Rlj = this.A07.A00.A00) == null) {
                        rjs.close();
                        return 1;
                    }
                    int iC9Y = interfaceC55621Rlj.C9Y(rjs);
                    rjs.close();
                    return iC9Y;
                } finally {
                }
            } catch (Exception e) {
                this.A04.C3K(e);
                return 1;
            }
        }
        return 1;
    }

    public void A02(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        if (this.A08 == C0RG.A0C && this.A01 == mediaCodec && mediaCodec != null) {
            ByteBuffer outputBuffer = this instanceof C51653Ox4 ? mediaCodec.getOutputBuffers()[i] : mediaCodec.getOutputBuffer(i);
            if (outputBuffer == null) {
                this.A04.C3K(AbstractC50864Ofz.A0n("encoderOutputBuffer : %d was null", null, AnonymousClass001.A1Z(i)));
                return;
            }
            try {
                outputBuffer.position(bufferInfo.offset).limit(bufferInfo.size);
                this.A04.BzC(bufferInfo, outputBuffer);
            } finally {
                mediaCodec.releaseOutputBuffer(i, false);
            }
        }
    }

    @Override // p000X.InterfaceC22332Ajt
    public /* synthetic */ void Ain(Map map) {
    }

    @Override // p000X.InterfaceC22012AeA
    public MediaFormat B3m() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22332Ajt
    public void BUB(RJS rjs, int i, long j) {
        if (Looper.myLooper() != this.A03.getLooper()) {
            throw AnonymousClass001.A0P("inputData must be invoked on the same thread as the other methods");
        }
        if (this.A08 == C0RG.A0C) {
            try {
                rjs.A00 = i;
                rjs.A01 = j;
                rjs.A00();
            } catch (Exception e) {
                this.A04.C3K(e);
            }
        }
    }

    @Override // p000X.InterfaceC22332Ajt
    public void BUC(long j, int i, byte[] bArr) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC22332Ajt
    public void CiW(Handler handler, InterfaceC22086AfT interfaceC22086AfT) {
        this.A00 = new MediaCodec.BufferInfo();
        this.A03.post(new RunnableC54916RSv(handler, this, interfaceC22086AfT));
    }

    @Override // p000X.InterfaceC22332Ajt
    public void DBj(Handler handler, InterfaceC22086AfT interfaceC22086AfT) {
        this.A03.post(new RunnableC54917RSw(handler, this, interfaceC22086AfT));
    }

    @Override // p000X.InterfaceC22332Ajt
    public void DDC(Handler handler, InterfaceC22086AfT interfaceC22086AfT) {
        this.A03.post(new RunnableC54918RSx(handler, this, interfaceC22086AfT));
    }
}

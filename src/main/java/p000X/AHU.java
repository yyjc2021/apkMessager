package p000X;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AHU implements InterfaceC55979Rtf {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final AudioTimestamp A04;
    public final AudioTrack A05;
    public final Object A06 = new Object();
    public final AtomicBoolean A07;
    public final AtomicInteger A08;
    public final AtomicLong A09;
    public final AtomicLong A0A;
    public final AtomicLong A0B;
    public final AtomicLong A0C;
    public final C207229sV A0D;
    public volatile C207489t1 A0E;

    public AHU(int i, int i2, int i3, int i4) throws UnsupportedOperationException, IllegalArgumentException {
        int i5;
        AudioTrack audioTrack;
        this.A03 = i;
        TimeUnit.MILLISECONDS.toNanos(i3);
        this.A09 = new AtomicLong(-1L);
        this.A04 = new AudioTimestamp();
        this.A07 = new AtomicBoolean(false);
        this.A08 = new AtomicInteger(0);
        this.A0A = new AtomicLong(-1L);
        this.A0B = new AtomicLong(-1L);
        C207489t1 c207489t1 = new C207489t1();
        c207489t1.A02 = -1L;
        c207489t1.A01 = -1L;
        c207489t1.A00 = -1L;
        this.A0E = c207489t1;
        this.A0C = new AtomicLong(0L);
        if (i2 == 1) {
            i5 = 4;
        } else if (i2 == 2) {
            i5 = 12;
        } else {
            if (i2 != 6) {
                throw new IllegalStateException();
            }
            i5 = 252;
        }
        this.A00 = i5;
        this.A02 = 2;
        this.A01 = AudioTrack.getMinBufferSize(i, i5, 2) * i4;
        if (AbstractC54086QoK.A00 >= 29) {
            int i6 = this.A03;
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i6).setChannelMask(this.A00).setEncoding(this.A02).build();
            C24750yX.A0C(audioFormatBuild);
            AudioTrack.Builder builder = new AudioTrack.Builder();
            builder.setAudioFormat(audioFormatBuild).setTransferMode(1).setBufferSizeInBytes(this.A01);
            audioTrack = builder.build();
            C24750yX.A0C(audioTrack);
        } else {
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1).build();
            C24750yX.A0C(audioAttributesBuild);
            int i7 = this.A03;
            AudioFormat audioFormatBuild2 = new AudioFormat.Builder().setSampleRate(i7).setChannelMask(this.A00).setEncoding(this.A02).build();
            C24750yX.A0C(audioFormatBuild2);
            audioTrack = new AudioTrack(audioAttributesBuild, audioFormatBuild2, this.A01, 1, 0);
        }
        int state = audioTrack.getState();
        if (state != 1) {
            audioTrack.release();
            throw C18O.A0V("build audio track failed. State: ", state);
        }
        this.A05 = audioTrack;
        C207229sV c207229sV = new C207229sV();
        c207229sV.A01 = audioTrack;
        c207229sV.A00 = audioTrack.getSampleRate();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = c207229sV;
    }

    public long A00() {
        long nanos;
        synchronized (this.A06) {
            C207229sV c207229sV = this.A0D;
            long j = C207229sV.A02;
            nanos = this.A0C.get() + TimeUnit.MICROSECONDS.toNanos(((c207229sV.A01.getState() == 1 ? r2.getPlaybackHeadPosition() : 0L) * C207229sV.A02) / c207229sV.A00);
        }
        return nanos;
    }

    @Override // p000X.InterfaceC55979Rtf
    public AHU B9Y() {
        return this;
    }

    @Override // p000X.InterfaceC55979Rtf
    public void Cj9(ByteBuffer byteBuffer) throws IllegalStateException {
        C24750yX.A0G(byteBuffer, 0);
        if (byteBuffer.hasRemaining()) {
            this.A0C.compareAndSet(0L, System.nanoTime());
            AudioTrack audioTrack = this.A05;
            if (audioTrack.getPlayState() != 3) {
                try {
                    audioTrack.play();
                } catch (IllegalStateException e) {
                    throw new IllegalStateException(AbstractC10760Rg.A0r(e.getMessage(), " PlayerState: ", " AudioTrack state:", audioTrack.getPlayState(), audioTrack.getState()), e);
                }
            }
            audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
    }

    @Override // p000X.InterfaceC55979Rtf
    public boolean DAt() {
        return true;
    }

    @Override // p000X.InterfaceC55979Rtf
    public void DAu(Throwable th) {
    }

    @Override // p000X.InterfaceC55979Rtf
    public void DLJ() {
    }

    @Override // p000X.InterfaceC55979Rtf
    public void cancel() {
    }

    @Override // p000X.InterfaceC55979Rtf
    public void flush() throws IllegalStateException {
        AudioTrack audioTrack = this.A05;
        if (audioTrack.getState() == 1) {
            audioTrack.stop();
            audioTrack.flush();
            this.A0C.set(0L);
            this.A07.set(false);
            this.A09.set(-1L);
            this.A08.set(0);
            this.A0A.set(-1L);
            this.A0B.set(-1L);
        }
    }

    @Override // p000X.InterfaceC55979Rtf
    public void release() {
        synchronized (this.A06) {
            this.A05.release();
        }
    }
}

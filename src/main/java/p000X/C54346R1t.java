package p000X;

import android.os.SystemClock;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import java.util.HashMap;

/* renamed from: X.R1t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54346R1t implements InterfaceC22194AhS {
    public long A00 = 0;
    public final HashMap A01 = AnonymousClass001.A0w();
    public final /* synthetic */ AudioPipelineImpl A02;

    public C54346R1t(AudioPipelineImpl audioPipelineImpl) {
        this.A02 = audioPipelineImpl;
    }

    public void A00() {
        this.A00 = 0L;
        this.A02.mLastAudioRecordTimestampNs = 0L;
        this.A01.clear();
    }

    @Override // p000X.InterfaceC22194AhS
    public void BzB(RJS rjs, int i, long j) {
        AudioPipelineImpl audioPipelineImpl = this.A02;
        audioPipelineImpl.mLastAudioRecordTimestampNs = j;
        if (audioPipelineImpl.mDestructed.get() || audioPipelineImpl.mStopped.get()) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (audioPipelineImpl.mAudioTrack == null) {
            QPF qpf = audioPipelineImpl.mAudioOutputCallback;
            if (qpf != null) {
                qpf.A00(rjs, audioPipelineImpl.mGraphSampleRate, audioPipelineImpl.mPlatformSampleType, audioPipelineImpl.mPlatformNumChannels, i, jElapsedRealtimeNanos, j);
                this.A00++;
                return;
            }
            return;
        }
        int iProcessByteBuffer = AudioPipelineImpl.IS_UNIT_TEST ? 0 : audioPipelineImpl.processByteBuffer(rjs.A02, i);
        if (iProcessByteBuffer == 0) {
            QPF qpf2 = audioPipelineImpl.mAudioOutputCallback;
            if (qpf2 != null) {
                qpf2.A00(rjs, audioPipelineImpl.mGraphSampleRate, audioPipelineImpl.mPlatformSampleType, audioPipelineImpl.mPlatformNumChannels, i, jElapsedRealtimeNanos, j);
            }
        } else {
            HashMap map = this.A01;
            Integer numValueOf = Integer.valueOf(iProcessByteBuffer);
            Number numberA0j = AbstractC50863Ofy.A0j(numValueOf, map);
            AnonymousClass001.A1E(numValueOf, map, numberA0j != null ? numberA0j.intValue() + 1 : 1);
        }
        this.A00++;
        if (iProcessByteBuffer == 0 || iProcessByteBuffer == 101) {
            return;
        }
        HashMap map2 = this.A01;
        Integer numValueOf2 = Integer.valueOf(iProcessByteBuffer);
        Number numberA0j2 = AbstractC50863Ofy.A0j(numValueOf2, map2);
        AnonymousClass001.A1E(numValueOf2, map2, numberA0j2 != null ? numberA0j2.intValue() + 1 : 1);
    }

    @Override // p000X.InterfaceC22194AhS
    public void BzD(long j, int i, byte[] bArr) {
        AudioPipelineImpl audioPipelineImpl = this.A02;
        audioPipelineImpl.mLastAudioRecordTimestampNs = j;
        if (audioPipelineImpl.mDestructed.get() || audioPipelineImpl.mStopped.get()) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (audioPipelineImpl.mAudioTrack == null) {
            QPF qpf = audioPipelineImpl.mAudioOutputCallback;
            if (qpf != null) {
                qpf.A01(bArr, audioPipelineImpl.mGraphSampleRate, audioPipelineImpl.mPlatformSampleType, audioPipelineImpl.mPlatformNumChannels, i, jElapsedRealtimeNanos, j);
                this.A00++;
                return;
            }
            return;
        }
        int iProcessData = AudioPipelineImpl.IS_UNIT_TEST ? 0 : audioPipelineImpl.processData(bArr, i);
        if (iProcessData == 0) {
            QPF qpf2 = audioPipelineImpl.mAudioOutputCallback;
            if (qpf2 != null) {
                qpf2.A01(bArr, audioPipelineImpl.mGraphSampleRate, audioPipelineImpl.mPlatformSampleType, audioPipelineImpl.mPlatformNumChannels, i, jElapsedRealtimeNanos, j);
            }
        } else {
            HashMap map = this.A01;
            Integer numValueOf = Integer.valueOf(iProcessData);
            Number numberA0j = AbstractC50863Ofy.A0j(numValueOf, map);
            AnonymousClass001.A1E(numValueOf, map, numberA0j != null ? numberA0j.intValue() + 1 : 1);
        }
        this.A00++;
        if (iProcessData == 0 || iProcessData == 101) {
            return;
        }
        HashMap map2 = this.A01;
        Integer numValueOf2 = Integer.valueOf(iProcessData);
        Number numberA0j2 = AbstractC50863Ofy.A0j(numValueOf2, map2);
        AnonymousClass001.A1E(numValueOf2, map2, numberA0j2 != null ? 1 + numberA0j2.intValue() : 1);
    }

    @Override // p000X.InterfaceC22194AhS
    public void C3F(C51782P2n c51782P2n) {
        QEB qeb;
        C8EK c8ek;
        QPF qpf = this.A02.mAudioOutputCallback;
        if (qpf == null || (qeb = qpf.A00) == null || (c8ek = qeb.A00.A0K) == null) {
            return;
        }
        c8ek.A01(c51782P2n);
    }

    @Override // p000X.InterfaceC22194AhS
    public void C66() {
        InterfaceC56158Rwx interfaceC56158Rwx;
        QPF qpf = this.A02.mAudioOutputCallback;
        if (qpf == null || (interfaceC56158Rwx = qpf.A01) == null) {
            return;
        }
        interfaceC56158Rwx.C3f(19, AbstractC165597oP.A00(705));
    }
}

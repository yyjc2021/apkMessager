package p000X;

import android.os.Handler;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.8EE */
/* loaded from: classes5.dex */
public final class C8EE implements InterfaceC22210Ahn {
    public static final InterfaceC55800Rpu A0F = new C191468zq(0);
    public A5g A01;
    public A99 A04;
    public final InterfaceC22229Ai7 A05;
    public final WeakReference A06;
    public final Handler A08;
    public final InterfaceC22331Ajs A0B;
    public volatile C209519xh A0C;
    public volatile C209319xM A0D;
    public volatile C8EK A0E;
    public byte[] A02 = new byte[4096];
    public byte[] A03 = new byte[4096];
    public long A00 = -1;
    public final WeakHashMap A07 = new WeakHashMap();
    public final InterfaceC21926Ack A0A = new InterfaceC21926Ack() { // from class: X.8EF
        @Override // p000X.InterfaceC21926Ack
        public final C209519xh AW4() {
            return this.A00.A0C;
        }
    };
    public final InterfaceC55621Rlj A09 = new InterfaceC55621Rlj() { // from class: X.8EG
        @Override // p000X.InterfaceC55621Rlj
        public final int C9Y(RJS rjs) {
            C8EE c8ee = this.A00;
            A5g a5g = c8ee.A01;
            if (a5g != null) {
                return a5g.A03(rjs);
            }
            c8ee.A05.Bgo(new C51782P2n("Attempted to fill audio buffer with no audio pipeline present"), "inprogress_recording_audio_failure", "LegacyAudioPipeline", "", "high", "onInputBufferReady", AbstractC165607oQ.A06(c8ee));
            return 1;
        }
    };

    public C8EE(Handler handler, InterfaceC55641Rm4 interfaceC55641Rm4, InterfaceC22331Ajs interfaceC22331Ajs, InterfaceC22229Ai7 interfaceC22229Ai7) {
        this.A0B = interfaceC22331Ajs;
        this.A05 = interfaceC22229Ai7;
        this.A08 = handler;
        this.A06 = new WeakReference(interfaceC55641Rm4);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.8EE) */
    public static final synchronized boolean A00(C8EE c8ee) {
        AudioPlatformComponentHost audioPlatformComponentHostAa6;
        synchronized (c8ee) {
            InterfaceC55641Rm4 interfaceC55641Rm4 = (InterfaceC55641Rm4) c8ee.A06.get();
            if (interfaceC55641Rm4 != null && (audioPlatformComponentHostAa6 = interfaceC55641Rm4.Aa6()) != null) {
                WeakHashMap weakHashMap = c8ee.A07;
                Boolean bool = (Boolean) weakHashMap.get(audioPlatformComponentHostAa6);
                if (c8ee.A01 != null && (bool == null || !bool.booleanValue())) {
                    audioPlatformComponentHostAa6.startRecording(false);
                    weakHashMap.put(audioPlatformComponentHostAa6, true);
                    return true;
                }
            }
            return false;
        }
    }

    @Override // p000X.InterfaceC22210Ahn
    public void A7C(Handler handler, C209519xh c209519xh, C207829td c207829td, InterfaceC55800Rpu interfaceC55800Rpu, C8EK c8ek) {
        C24750yX.A0G(handler, 4);
        this.A0E = c8ek;
        c8ek.A00 = this.A09;
        if (c209519xh != null) {
            c209519xh.A01();
        }
        this.A0C = c209519xh;
        if (c207829td != null) {
            C209319xM c209319xM = new C209319xM(c207829td);
            c209319xM.A00();
            this.A0D = c209319xM;
        }
        A00(this);
        A5g a5g = this.A01;
        if (a5g != null) {
            a5g.A05(interfaceC55800Rpu, handler);
        } else {
            AbstractC53611QSv.A00(handler, new C51782P2n("mAudioRecorder is null while starting"), interfaceC55800Rpu);
        }
    }

    @Override // p000X.InterfaceC22210Ahn
    public Map Aio() {
        return null;
    }

    @Override // p000X.InterfaceC22210Ahn
    public void CiV(Handler handler, Handler handler2, A54 a54, InterfaceC55800Rpu interfaceC55800Rpu) {
        C24750yX.A0I(a54, handler);
        C24750yX.A0G(handler2, 3);
        A99 a99 = new A99(handler, a54, this);
        this.A04 = a99;
        InterfaceC21926Ack interfaceC21926Ack = this.A0A;
        InterfaceC22331Ajs interfaceC22331Ajs = this.A0B;
        A5g a5g = new A5g(handler, interfaceC21926Ack, a54, a99, interfaceC22331Ajs.Agb(1004), interfaceC22331Ajs.BXW(65));
        this.A01 = a5g;
        int length = this.A02.length;
        int i = a5g.A07;
        if (length < i) {
            this.A02 = new byte[i];
        }
        a5g.A04(interfaceC55800Rpu, handler2);
    }

    @Override // p000X.InterfaceC22210Ahn
    public void CpM(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        AudioPlatformComponentHost audioPlatformComponentHostAa6;
        C24750yX.A0G(handler, 2);
        synchronized (this) {
            InterfaceC55641Rm4 interfaceC55641Rm4 = (InterfaceC55641Rm4) this.A06.get();
            if (interfaceC55641Rm4 != null && (audioPlatformComponentHostAa6 = interfaceC55641Rm4.Aa6()) != null) {
                audioPlatformComponentHostAa6.stopRecording();
            }
        }
        C209319xM c209319xM = this.A0D;
        if (c209319xM != null) {
            C207829td c207829td = c209319xM.A02;
            c207829td.A03 = 0;
            C207819tc c207819tc = c209319xM.A00;
            c207829td.A03 = c207819tc.A02;
            c207829td.A00 = 0;
            c207829td.A00 = c207819tc.A01;
        }
        A5g a5g = this.A01;
        if (a5g != null) {
            a5g.A06(interfaceC55800Rpu, handler);
        } else {
            AbstractC53611QSv.A00(handler, new C51782P2n("mAudioRecorder is null while stopping"), interfaceC55800Rpu);
        }
        this.A0E = null;
        this.A0C = null;
        this.A0D = null;
    }

    @Override // p000X.InterfaceC22210Ahn
    public void release() {
        A99 a99 = this.A04;
        if (a99 != null) {
            a99.A05 = true;
            this.A04 = null;
        }
        A5g a5g = this.A01;
        if (a5g != null) {
            a5g.A06(A0F, this.A08);
            this.A01 = null;
        }
        this.A07.clear();
    }
}

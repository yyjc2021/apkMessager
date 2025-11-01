package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;

/* renamed from: X.7bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158297bb implements C6MN {
    public int A00;
    public int A01;
    public Context A02;
    public AudioManager A03;
    public Handler A04;
    public InterfaceC161187gi A05;
    public Oqs A06;
    public boolean A07;

    public static void A00(C158297bb c158297bb) {
        int streamMaxVolume;
        AudioManager audioManager = c158297bb.A03;
        int i = c158297bb.A00;
        try {
            streamMaxVolume = audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            AbstractC116545dq.A06("StreamVolumeManager", AbstractC10760Rg.A0V("Could not retrieve stream volume for stream type ", i), e);
            streamMaxVolume = audioManager.getStreamMaxVolume(i);
        }
        boolean zIsStreamMute = audioManager.isStreamMute(c158297bb.A00);
        if (c158297bb.A01 == streamMaxVolume && c158297bb.A07 == zIsStreamMute) {
            return;
        }
        c158297bb.A01 = streamMaxVolume;
        c158297bb.A07 = zIsStreamMute;
        C132586Ll c132586Ll = ((TextureViewSurfaceTextureListenerC132596Lm) c158297bb.A05).A00;
        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
        C6LQ c6lq = c132586Ll.A0j;
        c6lq.A03(new InterfaceC161707hY() { // from class: X.7bZ
            @Override // p000X.InterfaceC161707hY
            public final void BUk(Object obj) {
                ((InterfaceC56027RuY) obj).C0W();
            }
        }, 30);
        c6lq.A01();
    }

    @Override // p000X.C6MN
    public int Ay7() {
        return this.A03.getStreamMaxVolume(this.A00);
    }

    @Override // p000X.C6MN
    public int B0W() {
        return this.A03.getStreamMinVolume(this.A00);
    }

    @Override // p000X.C6MN
    public void D4w(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            A00(this);
            C132586Ll c132586Ll = ((TextureViewSurfaceTextureListenerC132596Lm) this.A05).A00;
            C6MN c6mn = c132586Ll.A0n;
            C6MT c6mt = new C6MT(c6mn.Ay7(), c6mn.B0W());
            if (c6mt.equals(c132586Ll.A09)) {
                return;
            }
            c132586Ll.A09 = c6mt;
            C6LQ c6lq = c132586Ll.A0j;
            c6lq.A03(new C54224Qyc(c6mt, 0), 29);
            c6lq.A01();
        }
    }

    @Override // p000X.C6MN
    public void release() {
        Oqs oqs = this.A06;
        if (oqs != null) {
            try {
                this.A02.unregisterReceiver(oqs);
            } catch (RuntimeException e) {
                AbstractC116545dq.A06("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            this.A06 = null;
        }
    }
}

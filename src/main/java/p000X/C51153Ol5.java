package p000X;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.media3.exoplayer.audio.DefaultAudioSink;

/* renamed from: X.Ol5 */
/* loaded from: classes10.dex */
public class C51153Ol5 extends AbstractC51152Ol3 implements InterfaceC164067lW {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public MediaFormat A05;
    public C132756Mc A06;
    public InterfaceC55511Rjc A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public long A0B;
    public boolean A0C;
    public final C132396Ks A0D;
    public final InterfaceC56025RuW A0E;
    public final C6KW A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final Context A0I;

    public C51153Ol5(Context context, Handler handler, InterfaceC164977n4 interfaceC164977n4, InterfaceC56025RuW interfaceC56025RuW, C6N3 c6n3, C6KA c6ka, C6KE c6ke, C6K7 c6k7, C6K2 c6k2, boolean z, boolean z2, boolean z3) {
        super(c6n3, c6ka, c6ke, c6k7, 1, 0, 0, z, false);
        this.A01 = 0;
        this.A02 = 0;
        this.A04 = 0L;
        this.A0I = context.getApplicationContext();
        this.A0E = interfaceC56025RuW;
        this.A0G = z2;
        this.A0H = z3;
        this.A0D = new C132396Ks(handler, interfaceC164977n4);
        DefaultAudioSink defaultAudioSink = (DefaultAudioSink) interfaceC56025RuW;
        defaultAudioSink.A08 = new C51162OlE(this);
        defaultAudioSink.A0C = c6k7.A0D;
        this.A0F = new C6KW(handler, c6k2);
    }

    private void A00() {
        long jAhr = this.A0E.Ahr(BX2());
        if (jAhr != Long.MIN_VALUE) {
            if (!this.A08) {
                jAhr = Math.max(this.A0B, jAhr);
            }
            this.A0B = jAhr;
            this.A08 = false;
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0b() {
        this.A0E.ChI();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0c() {
        A00();
        this.A0E.pause();
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0e() {
        try {
            super.A0e();
        } finally {
            this.A0E.reset();
        }
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0f() {
        try {
            try {
                this.A0E.flush();
                super.A0f();
                synchronized (((AbstractC51152Ol3) this).A05) {
                }
                this.A0D.A01(((AbstractC51152Ol3) this).A05);
            } catch (Throwable th) {
                super.A0f();
                synchronized (((AbstractC51152Ol3) this).A05) {
                    this.A0D.A01(((AbstractC51152Ol3) this).A05);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            synchronized (((AbstractC51152Ol3) this).A05) {
                this.A0D.A01(((AbstractC51152Ol3) this).A05);
                throw th2;
            }
        }
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) throws Exception {
        super.A0g(j, z);
        boolean z2 = this.A09;
        InterfaceC56025RuW interfaceC56025RuW = this.A0E;
        if (z2) {
            interfaceC56025RuW.ASt();
        } else {
            interfaceC56025RuW.flush();
        }
        this.A0B = j;
        this.A0C = true;
        this.A08 = true;
    }

    @Override // p000X.AbstractC51152Ol3, p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) throws IllegalStateException {
        super.A0h(z, z2);
        C132396Ks c132396Ks = this.A0D;
        C6P2 c6p2 = ((AbstractC51152Ol3) this).A05;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new C6P5(c6p2, c132396Ks));
        }
        boolean z3 = A0a().A00;
        InterfaceC56025RuW interfaceC56025RuW = this.A0E;
        if (z3) {
            interfaceC56025RuW.AQi();
        } else {
            DefaultAudioSink defaultAudioSink = (DefaultAudioSink) interfaceC56025RuW;
            if (defaultAudioSink.A0G) {
                defaultAudioSink.A0G = false;
                defaultAudioSink.flush();
            }
        }
        C6M5 c6m5 = ((AbstractC50896Oga) this).A06;
        if (c6m5 != null) {
            ((DefaultAudioSink) interfaceC56025RuW).A07 = c6m5;
        } else {
            AbstractC116205dI.A01(c6m5);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0u(C132756Mc c132756Mc) throws Exception {
        super.A0u(c132756Mc);
        this.A06 = c132756Mc;
        this.A0D.A00(c132756Mc, null);
    }

    @Override // p000X.AbstractC51152Ol3
    public void A0x(C6KI c6ki) {
        if (!this.A0C || c6ki.A00(Integer.MIN_VALUE)) {
            return;
        }
        long j = c6ki.A00;
        if (Math.abs(j - this.A0B) > 500000) {
            this.A0B = j;
        }
        this.A0C = false;
    }

    @Override // p000X.AbstractC51152Ol3
    public boolean A13(C116975eZ c116975eZ) {
        this.A0F.A02(c116975eZ.A03);
        return true;
    }

    @Override // p000X.InterfaceC164067lW
    public C6K1 B61() {
        return DefaultAudioSink.A02((DefaultAudioSink) this.A0E).A02;
    }

    @Override // p000X.InterfaceC164067lW
    public long B6f() {
        if (((AbstractC50896Oga) this).A01 == 2) {
            A00();
        }
        return this.A0B;
    }

    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC55597RlK
    public void BQT(int i, Object obj) {
        if (i == 2) {
            this.A0E.D6l(((Number) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.A0E.CwM((C132346Kn) obj);
            return;
        }
        if (i == 6) {
            this.A0E.CwW((C132356Ko) obj);
            return;
        }
        switch (i) {
            case 9:
                InterfaceC56025RuW interfaceC56025RuW = this.A0E;
                DefaultAudioSink defaultAudioSink = (DefaultAudioSink) interfaceC56025RuW;
                DefaultAudioSink.A08(DefaultAudioSink.A02(defaultAudioSink).A02, defaultAudioSink, ((Boolean) obj).booleanValue());
                break;
            case 10:
                this.A0E.CwU(AnonymousClass001.A01(obj));
                break;
            case 11:
                this.A07 = (InterfaceC55511Rjc) obj;
                break;
            case 12:
                this.A0E.D3I((AudioDeviceInfo) obj);
                break;
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return ((AbstractC51152Ol3) this).A0E && this.A0E.BX2();
    }

    @Override // p000X.AbstractC51152Ol3, p000X.InterfaceC56110RwA
    public boolean BaO() {
        return this.A0E.BRg() || super.BaO();
    }

    @Override // p000X.InterfaceC164067lW
    public void D2u(C6K1 c6k1) {
        this.A0E.D2u(c6k1);
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return "MediaCodecAudioRenderer";
    }
}

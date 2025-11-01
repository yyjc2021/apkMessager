package p000X;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.List;

/* renamed from: X.OtV */
/* loaded from: classes10.dex */
public abstract class AbstractC51448OtV extends AbstractC51441OtO implements InterfaceC164067lW {
    public Context A00;
    public InterfaceC55511Rjc A01;
    public C132396Ks A02;
    public InterfaceC56025RuW A03;
    public boolean A04;
    public boolean A05;
    public int A06;
    public long A07;
    public C132756Mc A08;
    public C132756Mc A09;
    public boolean A0A;
    public boolean A0B;

    public static ImmutableList A00(C132756Mc c132756Mc, InterfaceC56025RuW interfaceC56025RuW, C6KA c6ka, boolean z) {
        C116975eZ c116975eZA01;
        String str = c132756Mc.A0b;
        if (str == null) {
            return ImmutableList.m410of();
        }
        if (((DefaultAudioSink) interfaceC56025RuW).Apa(c132756Mc) != 0 && (c116975eZA01 = C116805eG.A01("audio/raw")) != null) {
            return ImmutableList.m411of((Object) c116975eZA01);
        }
        List listAis = c6ka.Ais(str, z, false);
        String strA02 = C116805eG.A02(c132756Mc);
        if (strA02 == null) {
            return ImmutableList.copyOf((Collection) listAis);
        }
        List listAis2 = c6ka.Ais(strA02, z, false);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(listAis);
        return C1C4.A02(builder, listAis2);
    }

    private void A01() {
        long jAhr = this.A03.Ahr(BX2());
        if (jAhr != Long.MIN_VALUE) {
            if (!this.A04) {
                jAhr = Math.max(this.A07, jAhr);
            }
            this.A07 = jAhr;
            this.A04 = false;
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0b() {
        this.A03.ChI();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0c() {
        A01();
        this.A03.pause();
    }

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0e() {
        try {
            super.A0e();
        } finally {
            if (this.A0B) {
                this.A0B = false;
                this.A03.reset();
            }
        }
    }

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0f() {
        this.A0B = true;
        this.A09 = null;
        try {
            this.A03.flush();
            super.A0f();
        } catch (Throwable th) {
            super.A0f();
            throw th;
        } finally {
            this.A02.A01(((AbstractC51441OtO) this).A0D);
        }
    }

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) throws Exception {
        super.A0g(j, z);
        boolean z2 = this.A05;
        InterfaceC56025RuW interfaceC56025RuW = this.A03;
        if (z2) {
            interfaceC56025RuW.ASt();
        } else {
            interfaceC56025RuW.flush();
        }
        this.A07 = j;
        this.A0A = true;
        this.A04 = true;
    }

    @Override // p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) throws IllegalStateException {
        super.A0h(z, z2);
        C132396Ks c132396Ks = this.A02;
        C6P2 c6p2 = ((AbstractC51441OtO) this).A0D;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new C6P5(c6p2, c132396Ks));
        }
        boolean z3 = A0a().A00;
        InterfaceC56025RuW interfaceC56025RuW = this.A03;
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

    @Override // p000X.AbstractC51441OtO
    public C53583QPp A0k(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ) {
        C53583QPp c53583QPpA05 = c116975eZ.A05(c132756Mc, c132756Mc2);
        int i = c53583QPpA05.A00;
        if (c132756Mc2.A0E > this.A06) {
            i |= 64;
        }
        return new C53583QPp(c132756Mc, c132756Mc2, c116975eZ.A03, i != 0 ? 0 : c53583QPpA05.A01, i);
    }

    @Override // p000X.AbstractC51441OtO
    public C53583QPp A0l(C6KH c6kh) throws Exception {
        C132756Mc c132756Mc = c6kh.A00;
        AbstractC116205dI.A01(c132756Mc);
        this.A09 = c132756Mc;
        C53583QPp c53583QPpA0l = super.A0l(c6kh);
        this.A02.A00(this.A09, c53583QPpA0l);
        return c53583QPpA0l;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x003d  */
    @Override // p000X.AbstractC51441OtO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6PI A0m(MediaCrypto mediaCrypto, C132756Mc c132756Mc, C116975eZ c116975eZ, float f) {
        C132756Mc c132756Mc2;
        C132756Mc[] c132756McArr = ((AbstractC50896Oga) this).A09;
        if (c132756McArr == null) {
            AbstractC116205dI.A01(c132756McArr);
            throw C0RU.createAndThrow();
        }
        int iMax = c132756Mc.A0E;
        if (c132756McArr.length != 1) {
            for (C132756Mc c132756Mc3 : c132756McArr) {
                if (c116975eZ.A05(c132756Mc, c132756Mc3).A01 != 0) {
                    iMax = Math.max(iMax, c132756Mc3.A0E);
                }
            }
        }
        this.A06 = iMax;
        MediaFormat mediaFormatA11 = A11(c132756Mc, c116975eZ.A01, f, iMax);
        if ("audio/raw".equals(c116975eZ.A02)) {
            c132756Mc2 = c132756Mc;
            if ("audio/raw".equals(c132756Mc.A0b)) {
                c132756Mc2 = null;
            }
        }
        this.A08 = c132756Mc2;
        return new C6PI(mediaCrypto, mediaFormatA11, null, c132756Mc, c116975eZ);
    }

    @Override // p000X.AbstractC51441OtO
    public void A0u(MediaFormat mediaFormat, C132756Mc c132756Mc) {
        int iA05;
        C132756Mc c132756McA0O = this.A08;
        if (c132756McA0O != null) {
            c132756Mc = c132756McA0O;
        } else if (this.A0I != null) {
            if ("audio/raw".equals(c132756Mc.A0b)) {
                iA05 = c132756Mc.A0H;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iA05 = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                iA05 = Util.A05(ByteOrder.LITTLE_ENDIAN, mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                iA05 = 2;
            }
            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
            c133136NoA0M.A02("audio/raw");
            c133136NoA0M.A0F = iA05;
            c133136NoA0M.A09 = c132756Mc.A0B;
            c133136NoA0M.A0A = c132756Mc.A0C;
            c133136NoA0M.A04 = mediaFormat.getInteger("channel-count");
            c133136NoA0M.A0J = mediaFormat.getInteger("sample-rate");
            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
            c132756Mc = c132756McA0O;
        }
        try {
            this.A03.AHY(c132756Mc);
        } catch (C155237Mw e) {
            throw A0Z(e.format, e, 5001, false);
        }
    }

    @Override // p000X.AbstractC51441OtO
    public void A0w(C6KI c6ki) {
        if (!this.A0A || c6ki.A00(Integer.MIN_VALUE)) {
            return;
        }
        long j = c6ki.A00;
        if (Math.abs(j - this.A07) > 500000) {
            this.A07 = j;
        }
        this.A0A = false;
    }

    @Override // p000X.AbstractC51441OtO
    public void A0x(C6PI c6pi, String str, long j, long j2) {
        this.A02.A02(str, j2);
    }

    @Override // p000X.AbstractC51441OtO
    public boolean A0z(C132756Mc c132756Mc, InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2) throws Ot0 {
        AbstractC116205dI.A01(byteBuffer);
        if (this.A08 != null && (i2 & 2) != 0) {
            AbstractC116205dI.A01(interfaceC56015RuL);
            interfaceC56015RuL.Cmy(i);
            return true;
        }
        if (z) {
            if (interfaceC56015RuL != null) {
                interfaceC56015RuL.Cmy(i);
            }
            ((AbstractC51441OtO) this).A0D.A0B += i3;
            ((DefaultAudioSink) this.A03).A0F = true;
            return true;
        }
        try {
            if (!this.A03.BPz(byteBuffer, i3, j3)) {
                return false;
            }
            if (interfaceC56015RuL != null) {
                interfaceC56015RuL.Cmy(i);
            }
            ((AbstractC51441OtO) this).A0D.A09 += i3;
            return true;
        } catch (C155227Mv e) {
            throw A0Z(c132756Mc, e, 5002, e.isRecoverable);
        } catch (C52310PkP e2) {
            throw A0Z(this.A09, e2, 5001, e2.isRecoverable);
        }
    }

    public MediaFormat A11(C132756Mc c132756Mc, String str, float f, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        int i2 = c132756Mc.A06;
        mediaFormat.setInteger("channel-count", i2);
        int i3 = c132756Mc.A0L;
        mediaFormat.setInteger("sample-rate", i3);
        C6PG.A02(mediaFormat, c132756Mc.A0c);
        C6PG.A01(mediaFormat, "max-input-size", i);
        int i4 = Util.A00;
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (i4 <= 28 && "audio/ac4".equals(c132756Mc.A0b)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (this.A03.Apa(Util.A0I(4, i2, i3)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i4 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    @Override // p000X.InterfaceC164067lW
    public C6K1 B61() {
        return DefaultAudioSink.A02((DefaultAudioSink) this.A03).A02;
    }

    @Override // p000X.InterfaceC164067lW
    public long B6f() {
        if (((AbstractC50896Oga) this).A01 == 2) {
            A01();
        }
        return this.A07;
    }

    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC55597RlK
    public void BQT(int i, Object obj) {
        if (i == 2) {
            this.A03.D6l(C18N.A00(obj));
            return;
        }
        if (i == 3) {
            this.A03.CwM((C132346Kn) obj);
            return;
        }
        if (i == 6) {
            this.A03.CwW((C132356Ko) obj);
            return;
        }
        switch (i) {
            case 9:
                InterfaceC56025RuW interfaceC56025RuW = this.A03;
                DefaultAudioSink defaultAudioSink = (DefaultAudioSink) interfaceC56025RuW;
                DefaultAudioSink.A08(DefaultAudioSink.A02(defaultAudioSink).A02, defaultAudioSink, AnonymousClass001.A1U(obj));
                break;
            case 10:
                this.A03.CwU(AnonymousClass001.A01(obj));
                break;
            case 11:
                this.A01 = (InterfaceC55511Rjc) obj;
                break;
            case 12:
                this.A03.D3I((AudioDeviceInfo) obj);
                break;
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return this.A0Y && this.A03.BX2();
    }

    @Override // p000X.AbstractC51441OtO, p000X.InterfaceC56110RwA
    public boolean BaO() {
        return this.A03.BRg() || super.BaO();
    }

    @Override // p000X.InterfaceC164067lW
    public void D2u(C6K1 c6k1) {
        this.A03.D2u(c6k1);
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return "MCAR3";
    }
}

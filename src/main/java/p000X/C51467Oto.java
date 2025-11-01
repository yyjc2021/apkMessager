package p000X;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.util.Util;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.nio.ByteBuffer;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oto */
/* loaded from: classes10.dex */
public class C51467Oto extends AbstractC51447OtU {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public long A08;
    public C6KW A09;
    public C6K7 A0A;
    public boolean A0B;
    public boolean A0C;
    public int A0D;
    public long A0E;

    /* JADX WARN: Illegal instructions before constructor call */
    public C51467Oto(Context context, Handler handler, InterfaceC55601RlO interfaceC55601RlO, C6KA c6ka, InterfaceC161257gp interfaceC161257gp, C6K7 c6k7, C6K2 c6k2, int i, int i2, int i3, int i4, int i5, long j, boolean z, boolean z2, boolean z3) {
        EnumC116615dx enumC116615dx = EnumC116615dx.A0w;
        super(context, handler, interfaceC55601RlO, c6ka, interfaceC161257gp, i, j, AbstractC116625dy.A02(enumC116615dx) ? true : z, z2);
        this.A07 = -9223372036854775807L;
        this.A06 = -9223372036854775807L;
        this.A08 = -9223372036854775807L;
        this.A0A = c6k7;
        this.A01 = i3;
        this.A00 = i4;
        this.A05 = i5;
        this.A0B = AbstractC116625dy.A02(enumC116615dx) ? z : true;
        this.A0C = z3;
        this.A09 = new C6KW(handler, c6k2);
        this.A04 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private void A01() {
        int i;
        int i2 = this.A04;
        if (i2 > 0 && (i = this.A0D) > 0 && i >= i2) {
            this.A09.A01(i, SystemClock.elapsedRealtime() - this.A0E);
        }
        this.A0D = 0;
        this.A0E = SystemClock.elapsedRealtime();
    }

    private boolean A02(Ot0 ot0) {
        int i;
        if (ot0.errorCode == 4001 && (i = this.A01) > 0) {
            long j = this.A07;
            if (j == -9223372036854775807L || AbstractC50863Ofy.A0I(j) <= i) {
                if (j == -9223372036854775807L) {
                    AbstractC116545dq.A04("HeroMCVR3", "Decoder initialization failed, retry");
                    this.A07 = SystemClock.elapsedRealtime();
                }
                super.A0p();
                return true;
            }
            this.A07 = -9223372036854775807L;
        }
        return false;
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC50896Oga
    public void A0b() {
        super.A0b();
        this.A02 = 0;
        this.A03 = 0;
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC50896Oga
    public void A0c() {
        super.A0c();
        A01();
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0f() {
        super.A0f();
        this.A02 = 0;
        this.A03 = 0;
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO, p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) throws Exception {
        try {
            super.A0g(j, z);
            this.A02 = 0;
            this.A03 = 0;
            A01();
        } catch (Ot0 e) {
            if (!A02(e)) {
                throw e;
            }
        }
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO
    public C53583QPp A0k(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ) {
        String str;
        C132756Mc c132756Mc3 = ((AbstractC51441OtO) this).A0B;
        return (c132756Mc3 != null && this.A0C && "video/av01".equalsIgnoreCase(c132756Mc3.A0b) && (str = c132756Mc.A0b) != null && str.equals(c132756Mc2.A0b) && c132756Mc.A0K == c132756Mc2.A0K) ? new C53583QPp(c132756Mc, c132756Mc2, c116975eZ.A03, 3, 0) : super.A0k(c132756Mc, c132756Mc2, c116975eZ);
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO
    public C53583QPp A0l(C6KH c6kh) throws Ot0 {
        try {
            return super.A0l(c6kh);
        } catch (Ot0 e) {
            if (A02(e)) {
                return null;
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x001d  */
    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6PI A0m(MediaCrypto mediaCrypto, C132756Mc c132756Mc, C116975eZ c116975eZ, float f) throws Throwable {
        boolean z;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        C6PI c6piA0m = super.A0m(mediaCrypto, c132756Mc, c116975eZ, f);
        MediaFormat mediaFormat = c6piA0m.A01;
        C6K7 c6k7 = this.A0A;
        boolean z2 = false;
        if (!c6k7.A0H || (codecCapabilities = c116975eZ.A00) == null) {
            z = false;
        } else {
            z = true;
            if (!codecCapabilities.isFeatureSupported("low-latency")) {
            }
        }
        if (c116975eZ.A03.equals(AbstractC93724aA.A00(130)) && c6k7.A0B) {
            z2 = true;
        }
        if ((Util.A00 < 30 && !c6k7.A0I) || !z || z2) {
            return c6piA0m;
        }
        mediaFormat.setFeatureEnabled("low-latency", true);
        mediaFormat.setInteger("low-latency", 1);
        C116975eZ c116975eZ2 = c6piA0m.A04;
        return new C6PI(c6piA0m.A00, mediaFormat, c6piA0m.A02, c6piA0m.A03, c116975eZ2);
    }

    @Override // p000X.AbstractC51441OtO
    public void A0p() {
        super.A0p();
        this.A07 = -9223372036854775807L;
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO
    public void A0x(C6PI c6pi, String str, long j, long j2) {
        super.A0x(c6pi, str, j, j2);
        this.A07 = -9223372036854775807L;
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO
    public boolean A0z(C132756Mc c132756Mc, InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2) throws Exception {
        C6P2 c6p2;
        int i4;
        float f;
        try {
            boolean zA0z = super.A0z(c132756Mc, interfaceC56015RuL, byteBuffer, i, i2, i3, j, j2, j3, z, z2);
            if (zA0z) {
                this.A08 = -9223372036854775807L;
            }
            long j4 = j3 - j;
            float f2 = c132756Mc.A01;
            float f3 = f2 != -1.0f ? f2 : 30.0f;
            UUID uuid = AbstractC51151Ol2.A04;
            int iA0C = (int) Util.A0C(j);
            int iA0C2 = (int) Util.A0C(j4);
            if (iA0C2 <= 1000 || iA0C2 >= 10000) {
                return zA0z;
            }
            int i5 = iA0C + iA0C2;
            int i6 = this.A02;
            int i7 = i6 + this.A03;
            if (i5 <= i7 + SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                return zA0z;
            }
            if (iA0C <= i6 || iA0C >= i7) {
                if (iA0C > i7) {
                    c6p2 = ((AbstractC51441OtO) this).A0D;
                    i4 = c6p2.A0E;
                    f = iA0C2;
                }
                this.A02 = iA0C;
                this.A03 = iA0C2;
                return zA0z;
            }
            c6p2 = ((AbstractC51441OtO) this).A0D;
            i4 = c6p2.A0E;
            f = i5 - i7;
            c6p2.A0E = i4 + ((int) ((f * f3) / 1000.0d));
            this.A02 = iA0C;
            this.A03 = iA0C2;
            return zA0z;
        } catch (IllegalStateException e) {
            int i8 = this.A05;
            if (i8 > 0) {
                long j5 = this.A08;
                boolean z3 = j5 == -9223372036854775807L || AbstractC50863Ofy.A0K(j5) <= ((long) i8);
                if (j5 == -9223372036854775807L) {
                    AbstractC116545dq.A04("HeroMCVR3", AbstractC93724aA.A00(831));
                    this.A08 = System.currentTimeMillis();
                }
                if (z3) {
                    return false;
                }
            }
            throw e;
        }
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO
    public boolean A10(C116975eZ c116975eZ) {
        boolean zA10 = super.A10(c116975eZ);
        if (zA10) {
            String str = c116975eZ.A03;
            if (str == null) {
                str = "";
            }
            C6KW c6kw = this.A09;
            C6K2 c6k2 = c6kw.A01;
            Handler handler = c6kw.A00;
            if (handler != null && c6k2 != null) {
                handler.post(new RunnableC51158OlA(c6k2, str));
            }
        }
        return zA10;
    }

    @Override // p000X.AbstractC51447OtU
    public void A11(int i, int i2) {
        super.A11(i, i2);
        this.A0D += i2;
    }

    @Override // p000X.AbstractC51447OtU
    public void A12(InterfaceC56015RuL interfaceC56015RuL, int i, long j, long j2) {
        super.A12(interfaceC56015RuL, i, j, j2);
        A01();
    }

    @Override // p000X.AbstractC51447OtU
    public boolean A13(C116975eZ c116975eZ) {
        return this.A0B && super.A13(c116975eZ);
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC50896Oga, p000X.InterfaceC55597RlK
    public void BQT(int i, Object obj) throws Exception {
        super.BQT(i, obj);
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO, p000X.InterfaceC56110RwA
    public void Cpp(long j, long j2) throws Exception {
        try {
            super.Cpp(j, j2);
            this.A06 = -9223372036854775807L;
        } catch (Ot0 e) {
            if (A02(e)) {
                return;
            }
            int i = this.A00;
            if (i > 0 && e.errorCode == 4003) {
                long j3 = this.A06;
                boolean z = j3 == -9223372036854775807L || AbstractC50863Ofy.A0I(j3) <= ((long) i);
                if (j3 == -9223372036854775807L) {
                    AbstractC116545dq.A04("HeroMCVR3", "Dequeue failed, retry");
                    try {
                        A0n();
                    } catch (IllegalStateException unused) {
                    }
                    this.A06 = SystemClock.elapsedRealtime();
                }
                if (z) {
                    return;
                }
            }
            throw e;
        }
    }

    @Override // p000X.AbstractC51447OtU, p000X.AbstractC51441OtO, p000X.AbstractC50896Oga, p000X.InterfaceC56110RwA
    public void D30(float f, float f2) throws Exception {
        try {
            super.D30(f, f2);
        } catch (Ot0 e) {
            if (!A02(e)) {
                throw e;
            }
        }
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return "HeroMCVR3";
    }
}

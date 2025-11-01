package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.facebook.media.attachment.Kaleidoscope;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.OtO */
/* loaded from: classes10.dex */
public abstract class AbstractC51441OtO extends AbstractC50896Oga {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public long A08;
    public MediaFormat A09;
    public C132756Mc A0A;
    public C132756Mc A0B;
    public C132756Mc A0C;
    public C6P2 A0D;
    public Ot0 A0E;
    public InterfaceC55972RtY A0F;
    public InterfaceC55972RtY A0G;
    public QNU A0H;
    public InterfaceC56015RuL A0I;
    public C116975eZ A0J;
    public C52311PkQ A0K;
    public C53679QWm A0L;
    public ByteBuffer A0M;
    public ArrayDeque A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public float A0b;
    public float A0c;
    public long A0d;
    public long A0e;
    public MediaCrypto A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public final MediaCodec.BufferInfo A0k;
    public final C6KI A0l;
    public final C6KI A0m;
    public final C6KL A0n;
    public final C6KA A0o;
    public final ArrayDeque A0p;
    public final ArrayList A0q;
    public final boolean A0r;
    public final float A0s;
    public final C6KI A0t;
    public final InterfaceC55601RlO A0u;

    public AbstractC51441OtO(InterfaceC55601RlO interfaceC55601RlO, C6KA c6ka, float f, int i, boolean z) {
        super(i);
        this.A0u = interfaceC55601RlO;
        this.A0o = c6ka;
        this.A0r = z;
        this.A0s = f;
        this.A0t = new C6KI(0);
        this.A0l = new C6KI(0);
        this.A0m = new C6KI(2);
        C6KL c6kl = new C6KL();
        this.A0n = c6kl;
        this.A0q = AnonymousClass001.A0t();
        this.A0k = new MediaCodec.BufferInfo();
        this.A00 = 1.0f;
        this.A0c = 1.0f;
        this.A0p = AbstractC50863Ofy.A11();
        A06(C53679QWm.A03);
        c6kl.A03(0);
        ((C6KI) c6kl).A01.order(ByteOrder.nativeOrder());
        this.A0b = -1.0f;
        this.A03 = 0;
        this.A04 = -1;
        this.A05 = -1;
        this.A0d = -9223372036854775807L;
        this.A06 = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        this.A0e = -9223372036854775807L;
        this.A02 = 0;
        this.A01 = 0;
    }

    private void A00() {
        this.A0O = false;
        this.A0n.A01();
        this.A0m.A01();
        this.A0Q = false;
        this.A0P = false;
    }

    private void A01() throws Exception {
        if (this.A0U) {
            this.A02 = 1;
            this.A01 = 3;
        } else {
            A0n();
            A0r();
        }
    }

    private void A02() {
        try {
            this.A0I.flush();
        } finally {
            A0q();
        }
    }

    private void A03() throws Exception {
        int i = this.A01;
        if (i == 1) {
            A02();
            return;
        }
        if (i == 2) {
            A02();
            A04();
        } else if (i != 3) {
            this.A0Y = true;
            A0o();
        } else {
            A0n();
            A0r();
        }
    }

    private void A04() throws MediaCryptoException, Ot0 {
        InterfaceC55509Rja interfaceC55509RjaAh4 = this.A0G.Ah4();
        if (interfaceC55509RjaAh4 instanceof C54246Qyy) {
            try {
                this.A0f.setMediaDrmSession(((C54246Qyy) interfaceC55509RjaAh4).A02);
            } catch (MediaCryptoException e) {
                throw AbstractC50896Oga.A0K(this.A0B, this, e, 6006);
            }
        }
        InterfaceC55972RtY interfaceC55972RtY = this.A0G;
        AbstractC50916Ogy.A00(this.A0F, interfaceC55972RtY);
        this.A0F = interfaceC55972RtY;
        this.A02 = 0;
        this.A01 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A05(MediaCrypto mediaCrypto, C116975eZ c116975eZ) throws ClassNotFoundException, Ot0 {
        boolean z;
        String str = c116975eZ.A03;
        int i = Util.A00;
        float f = this.A0c;
        C132756Mc[] c132756McArr = super.A09;
        if (c132756McArr != null) {
            float fA0j = A0j(c132756McArr, f);
            float f2 = fA0j > this.A0s ? fA0j : -1.0f;
            C132756Mc c132756Mc = this.A0B;
            if (this instanceof AbstractC51447OtU) {
                C52693Prl c52693Prl = ((AbstractC51447OtU) this).A0Z;
                if (c52693Prl.A08) {
                    if (c52693Prl.A07 != null) {
                        c52693Prl.A00 = Util.A0H(null);
                        AbstractC51447OtU abstractC51447OtU = c52693Prl.A03;
                        C133286Oe c133286Oe = c132756Mc.A0S;
                        if (c133286Oe == null) {
                            c133286Oe = C133286Oe.A07;
                            Pair.create(c133286Oe, c133286Oe);
                        } else {
                            int i2 = c133286Oe.A04;
                            if (i2 != 7) {
                                if (i2 != 6) {
                                }
                                Pair.create(c133286Oe, c133286Oe);
                            } else {
                                Pair.create(c133286Oe, new C133286Oe(c133286Oe.A06, c133286Oe.A03, c133286Oe.A02, 6, c133286Oe.A05, c133286Oe.A01));
                            }
                        }
                        try {
                            if (Plr.A00 == null || Plr.A04 == null || Plr.A02 == null) {
                                Class<?> cls = Class.forName("androidx.media3.exoplayer.effect.ScaleAndRotateTransformation$Builder");
                                Plr.A00 = cls.getConstructor(null);
                                Plr.A04 = cls.getMethod("setRotationDegrees", Float.TYPE);
                                Plr.A02 = cls.getMethod("build", null);
                            }
                            if (Plr.A01 == null || Plr.A03 == null) {
                                Class<?> cls2 = Class.forName("androidx.media3.exoplayer.effect.DefaultVideoFrameProcessor$Factory$Builder");
                                Plr.A01 = cls2.getConstructor(null);
                                Plr.A03 = cls2.getMethod("build", null);
                            }
                            AbstractC116205dI.A01(Plr.A03.invoke(Plr.A01.newInstance(null), null));
                            AbstractC116205dI.A01(c52693Prl.A07);
                            c52693Prl.A00.getClass();
                            throw AnonymousClass001.A0R("create");
                        } catch (Exception e) {
                            throw abstractC51447OtU.A0Z(c132756Mc, e, 7000, false);
                        }
                    }
                    c52693Prl.A08 = false;
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C6PI c6piA0m = A0m(mediaCrypto, c132756Mc, c116975eZ, f2);
            if (i >= 31) {
                C6M5 c6m5 = super.A06;
                if (c6m5 != null) {
                    AbstractC155897Tb.A00(c6m5, c6piA0m);
                } else {
                    AbstractC116205dI.A01(c6m5);
                }
            }
            try {
                AbstractC115865ce.A01(AbstractC10760Rg.A0Z("createCodec:", str));
                this.A0I = this.A0u.AJT(c6piA0m);
                AbstractC115865ce.A00();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (!c116975eZ.A0A(this.A0B)) {
                    AbstractC116545dq.A04("MCR3", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", C132756Mc.A00(this.A0B), str));
                }
                this.A0J = c116975eZ;
                this.A0b = f2;
                this.A0A = this.A0B;
                if (i == 29) {
                    z = "c2.android.aac.decoder".equals(str);
                }
                this.A0g = z;
                this.A0S = (i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(Util.A03) && "AFTS".equals(Util.A04) && c116975eZ.A06);
                if (this.A0I.Bl7()) {
                    this.A0h = true;
                    this.A03 = 1;
                }
                if ("c2.android.mp3.decoder".equals(str)) {
                    this.A0H = new QNU();
                }
                if (super.A01 == 2) {
                    this.A0d = SystemClock.elapsedRealtime() + 1000;
                }
                this.A0D.A02++;
                A0x(c6piA0m, str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
                return;
            } catch (Throwable th) {
                AbstractC115865ce.A00();
                throw th;
            }
        }
        AbstractC116205dI.A01(c132756McArr);
        throw C0RU.createAndThrow();
    }

    private void A06(C53679QWm c53679QWm) {
        this.A0L = c53679QWm;
        if (c53679QWm.A01 != -9223372036854775807L) {
            this.A0j = true;
        }
    }

    private boolean A07() throws Exception {
        if (this.A0I != null && this.A01 != 3 && super.A01 != 0) {
            float f = this.A0c;
            C132756Mc[] c132756McArr = super.A09;
            if (c132756McArr == null) {
                AbstractC116205dI.A01(c132756McArr);
                throw C0RU.createAndThrow();
            }
            float fA0j = A0j(c132756McArr, f);
            float f2 = this.A0b;
            if (f2 != fA0j) {
                if (fA0j == -1.0f) {
                    A01();
                    return false;
                }
                if (f2 != -1.0f || fA0j > this.A0s) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putFloat("operating-rate", fA0j);
                    this.A0I.D2W(bundleA0G);
                    this.A0b = fA0j;
                    return true;
                }
            }
        }
        return true;
    }

    private boolean A08(int i) throws Exception {
        C6KH c6kh = super.A0D;
        c6kh.A01 = null;
        c6kh.A00 = null;
        C6KI c6ki = this.A0t;
        c6ki.A01();
        int iA0Y = A0Y(c6ki, c6kh, i | 4);
        if (iA0Y == -5) {
            A0l(c6kh);
            return true;
        }
        if (iA0Y != -4 || !c6ki.A00(4)) {
            return false;
        }
        this.A0V = true;
        A03();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0029, code lost:
    
        if ((android.os.SystemClock.elapsedRealtime() - r1.A09) < 500) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(AbstractC51441OtO abstractC51441OtO) throws MediaCryptoException {
        if (abstractC51441OtO.A0I == null) {
            return false;
        }
        int i = abstractC51441OtO.A01;
        if (i != 3 && (!abstractC51441OtO.A0g || abstractC51441OtO.A0R)) {
            if (abstractC51441OtO instanceof AbstractC51447OtU) {
                AbstractC51447OtU abstractC51447OtU = (AbstractC51447OtU) abstractC51441OtO;
                if (abstractC51447OtU.A0I) {
                }
            }
            if (i == 2) {
                try {
                    abstractC51441OtO.A04();
                } catch (Ot0 e) {
                    AbstractC116545dq.A06("MCR3", "Failed to update the DRM session, releasing the codec instead.", e);
                    abstractC51441OtO.A0n();
                    return true;
                }
            }
            abstractC51441OtO.A02();
            return false;
        }
        abstractC51441OtO.A0n();
        return true;
    }

    private float A0j(C132756Mc[] c132756McArr, float f) {
        if (this instanceof AbstractC51447OtU) {
            float fMax = -1.0f;
            for (C132756Mc c132756Mc : c132756McArr) {
                float f2 = c132756Mc.A01;
                if (f2 != -1.0f) {
                    fMax = Math.max(fMax, f2);
                }
            }
            if (fMax != -1.0f) {
                return fMax * f;
            }
            return -1.0f;
        }
        int iMax = -1;
        for (C132756Mc c132756Mc2 : c132756McArr) {
            int i = c132756Mc2.A0L;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax != -1) {
            return f * iMax;
        }
        return -1.0f;
    }

    private void A0o() throws Ot0 {
        if (this instanceof AbstractC51448OtV) {
            AbstractC51448OtV abstractC51448OtV = (AbstractC51448OtV) this;
            try {
                abstractC51448OtV.A03.ChW();
            } catch (C155227Mv e) {
                throw abstractC51448OtV.A0Z(e.format, e, 5002, e.isRecoverable);
            }
        }
    }

    private void A0y(Exception exc) {
        Handler handler;
        Runnable rpv;
        if (this instanceof AbstractC51447OtU) {
            AbstractC116545dq.A05("MCVR3", AbstractC93724aA.A00(907), exc);
            C6KT c6kt = ((AbstractC51447OtU) this).A0b;
            handler = c6kt.A00;
            if (handler == null) {
                return;
            } else {
                rpv = new RPi(c6kt, exc);
            }
        } else {
            AbstractC116545dq.A05("MCAR3", AbstractC93724aA.A00(590), exc);
            C132396Ks c132396Ks = ((AbstractC51448OtV) this).A02;
            handler = c132396Ks.A00;
            if (handler == null) {
                return;
            } else {
                rpv = new RPV(c132396Ks, exc);
            }
        }
        handler.post(rpv);
    }

    @Override // p000X.AbstractC50896Oga
    public void A0e() {
        try {
            A00();
            A0n();
        } finally {
            AbstractC50916Ogy.A00(this.A0G, null);
            this.A0G = null;
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0f() throws MediaCryptoException {
        this.A0B = null;
        A06(C53679QWm.A03);
        this.A0p.clear();
        A09(this);
    }

    @Override // p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) throws Exception {
        int i;
        this.A0V = false;
        this.A0Y = false;
        this.A0Z = false;
        if (this.A0P) {
            this.A0n.A01();
            this.A0m.A01();
            this.A0Q = false;
        } else if (A09(this)) {
            A0r();
        }
        C6KN c6kn = this.A0L.A02;
        synchronized (c6kn) {
            i = c6kn.A01;
        }
        if (i > 0) {
            this.A0a = true;
        }
        this.A0L.A02.A02();
        this.A0p.clear();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) {
        this.A0D = new C6P2();
        this.A08 = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x002c, code lost:
    
        if (r1 >= r5) goto L39;
     */
    @Override // p000X.AbstractC50896Oga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
        if (this.A0L.A01 == -9223372036854775807L) {
            A06(new C53679QWm(-9223372036854775807L, j2));
            return;
        }
        ArrayDeque arrayDeque = this.A0p;
        if (arrayDeque.isEmpty()) {
            long j3 = this.A06;
            if (j3 != -9223372036854775807L) {
                long j4 = this.A0e;
                if (j4 != -9223372036854775807L) {
                }
            }
            A06(new C53679QWm(-9223372036854775807L, j2));
            if (this.A0L.A01 != -9223372036854775807L) {
                if (this instanceof AbstractC51447OtU) {
                    AbstractC51447OtU.A05((AbstractC51447OtU) this);
                    return;
                } else {
                    ((DefaultAudioSink) ((AbstractC51448OtV) this).A03).A0F = true;
                    return;
                }
            }
            return;
        }
        arrayDeque.add(new C53679QWm(this.A06, j2));
    }

    public abstract C53583QPp A0k(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ);

    /* JADX WARN: Code restructure failed: missing block: B:116:0x00b0, code lost:
    
        if (A07() == false) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53583QPp A0l(C6KH c6kh) throws Exception {
        int i;
        String str;
        int i2;
        InterfaceC55509Rja interfaceC55509RjaAh4;
        InterfaceC55509Rja interfaceC55509RjaAh42;
        AbstractC116205dI.A01(c6kh.A00);
        this.A0a = true;
        C132756Mc c132756Mc = c6kh.A00;
        AbstractC116205dI.A01(c132756Mc);
        String str2 = c132756Mc.A0b;
        if (str2 == null) {
            throw AbstractC50896Oga.A0K(c132756Mc, this, AbstractC50863Ofy.A0f(), 4005);
        }
        InterfaceC55972RtY interfaceC55972RtY = c6kh.A01;
        AbstractC50916Ogy.A00(this.A0G, interfaceC55972RtY);
        this.A0G = interfaceC55972RtY;
        this.A0B = c132756Mc;
        C53583QPp c53583QPpA0k = null;
        if (this.A0P) {
            this.A0O = true;
        } else {
            InterfaceC56015RuL interfaceC56015RuL = this.A0I;
            if (interfaceC56015RuL == null) {
                this.A0N = null;
                A0r();
                return null;
            }
            C116975eZ c116975eZ = this.A0J;
            C132756Mc c132756Mc2 = this.A0A;
            InterfaceC55972RtY interfaceC55972RtY2 = this.A0F;
            if (interfaceC55972RtY2 != interfaceC55972RtY) {
                if (interfaceC55972RtY != null && interfaceC55972RtY2 != null && (interfaceC55509RjaAh4 = interfaceC55972RtY.Ah4()) != null && (interfaceC55509RjaAh42 = interfaceC55972RtY2.Ah4()) != null && interfaceC55509RjaAh4.getClass().equals(interfaceC55509RjaAh42.getClass())) {
                    if (interfaceC55509RjaAh4 instanceof C54246Qyy) {
                        if (interfaceC55972RtY.BBy().equals(interfaceC55972RtY2.BBy())) {
                            UUID uuid = AbstractC51151Ol2.A02;
                            if (!uuid.equals(interfaceC55972RtY2.BBy()) && !uuid.equals(interfaceC55972RtY.BBy())) {
                                boolean zCrk = interfaceC55972RtY.Crk(str2);
                                if (c116975eZ.A06 || !zCrk) {
                                }
                                return new C53583QPp(c132756Mc2, c132756Mc, str, i2, i);
                            }
                        }
                    }
                }
                A01();
                str = c116975eZ.A03;
                i2 = 0;
                i = 128;
                return new C53583QPp(c132756Mc2, c132756Mc, str, i2, i);
            }
            boolean zA1X = AbstractC93744aC.A1X(this.A0G, this.A0F);
            c53583QPpA0k = A0k(c132756Mc2, c132756Mc, c116975eZ);
            int i3 = c53583QPpA0k.A01;
            if (i3 == 0) {
                A01();
                return c53583QPpA0k;
            }
            if (i3 == 1) {
                if (A07()) {
                    this.A0A = c132756Mc;
                    if (!zA1X) {
                        if (this.A0U) {
                            this.A02 = 1;
                            this.A01 = 1;
                        }
                    }
                    i = 0;
                    if (this.A0I == interfaceC56015RuL) {
                    }
                    str = c116975eZ.A03;
                    i2 = 0;
                    return new C53583QPp(c132756Mc2, c132756Mc, str, i2, i);
                }
                i = 16;
                if (this.A0I == interfaceC56015RuL) {
                }
                str = c116975eZ.A03;
                i2 = 0;
                return new C53583QPp(c132756Mc2, c132756Mc, str, i2, i);
            }
            if (i3 == 2) {
                if (A07()) {
                    this.A0h = true;
                    this.A03 = 1;
                    this.A0A = c132756Mc;
                    if (zA1X) {
                        if (this.A0U) {
                            this.A02 = 1;
                            this.A01 = 2;
                        } else {
                            A04();
                        }
                    }
                    i = 0;
                    if (this.A0I == interfaceC56015RuL || this.A01 == 3) {
                        str = c116975eZ.A03;
                        i2 = 0;
                        return new C53583QPp(c132756Mc2, c132756Mc, str, i2, i);
                    }
                }
                i = 16;
                if (this.A0I == interfaceC56015RuL) {
                }
                str = c116975eZ.A03;
                i2 = 0;
                return new C53583QPp(c132756Mc2, c132756Mc, str, i2, i);
            }
            if (i3 != 3) {
                throw AbstractC50863Ofy.A0g();
            }
        }
        return c53583QPpA0k;
    }

    public abstract C6PI A0m(MediaCrypto mediaCrypto, C132756Mc c132756Mc, C116975eZ c116975eZ, float f);

    public void A0n() {
        Handler handler;
        Runnable runnableC133656Pq;
        try {
            InterfaceC56015RuL interfaceC56015RuL = this.A0I;
            if (interfaceC56015RuL != null) {
                interfaceC56015RuL.release();
                this.A0D.A03++;
                if (this instanceof AbstractC51447OtU) {
                    C6KT c6kt = ((AbstractC51447OtU) this).A0b;
                    handler = c6kt.A00;
                    if (handler != null) {
                        runnableC133656Pq = new RunnableC51169OlQ(c6kt);
                        handler.post(runnableC133656Pq);
                    }
                } else {
                    C132396Ks c132396Ks = ((AbstractC51448OtV) this).A02;
                    handler = c132396Ks.A00;
                    if (handler != null) {
                        runnableC133656Pq = new RunnableC133656Pq(c132396Ks);
                        handler.post(runnableC133656Pq);
                    }
                }
            }
            this.A0I = null;
            try {
                MediaCrypto mediaCrypto = this.A0f;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.A0I = null;
            try {
                MediaCrypto mediaCrypto2 = this.A0f;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public void A0p() {
        A0q();
        this.A0E = null;
        this.A0H = null;
        this.A0N = null;
        this.A0J = null;
        this.A0A = null;
        this.A09 = null;
        this.A0T = false;
        this.A0R = false;
        this.A0b = -1.0f;
        this.A0g = false;
        this.A0S = false;
        this.A0h = false;
        this.A03 = 0;
        this.A0i = false;
    }

    public void A0q() {
        this.A04 = -1;
        this.A0l.A01 = null;
        this.A05 = -1;
        this.A0M = null;
        this.A0d = -9223372036854775807L;
        this.A0U = false;
        this.A0W = false;
        this.A0X = false;
        this.A0q.clear();
        this.A06 = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        this.A0e = -9223372036854775807L;
        QNU qnu = this.A0H;
        if (qnu != null) {
            qnu.A00 = 0L;
            qnu.A01 = 0L;
            qnu.A02 = false;
        }
        this.A02 = 0;
        this.A01 = 0;
        this.A03 = this.A0h ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x0140 A[Catch: PkQ -> 0x022f, TryCatch #3 {PkQ -> 0x022f, blocks: (B:182:0x00a6, B:184:0x00af, B:186:0x00b8, B:187:0x00c3, B:192:0x00da, B:194:0x00df, B:195:0x00e9, B:197:0x00f3, B:205:0x012f, B:198:0x010e, B:200:0x0118, B:201:0x011b, B:202:0x011e, B:204:0x0124, B:190:0x00ce, B:206:0x0138, B:208:0x0140, B:209:0x0146, B:211:0x014a, B:213:0x0158, B:217:0x0161, B:219:0x016e, B:221:0x0172, B:222:0x0179, B:224:0x017b, B:226:0x01a9, B:227:0x01b0, B:229:0x01c9, B:230:0x01cb, B:232:0x01d3, B:244:0x022e, B:233:0x01d6, B:239:0x0215, B:241:0x0218, B:243:0x0224), top: B:255:0x00a6, inners: #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0218 A[Catch: PkQ -> 0x022f, TryCatch #3 {PkQ -> 0x022f, blocks: (B:182:0x00a6, B:184:0x00af, B:186:0x00b8, B:187:0x00c3, B:192:0x00da, B:194:0x00df, B:195:0x00e9, B:197:0x00f3, B:205:0x012f, B:198:0x010e, B:200:0x0118, B:201:0x011b, B:202:0x011e, B:204:0x0124, B:190:0x00ce, B:206:0x0138, B:208:0x0140, B:209:0x0146, B:211:0x014a, B:213:0x0158, B:217:0x0161, B:219:0x016e, B:221:0x0172, B:222:0x0179, B:224:0x017b, B:226:0x01a9, B:227:0x01b0, B:229:0x01c9, B:230:0x01cb, B:232:0x01d3, B:244:0x022e, B:233:0x01d6, B:239:0x0215, B:241:0x0218, B:243:0x0224), top: B:255:0x00a6, inners: #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0r() throws Exception {
        C132756Mc c132756Mc;
        C132756Mc c132756Mc2;
        int i;
        List listA00;
        List listA002;
        if (this.A0I != null || this.A0P || (c132756Mc = this.A0B) == null) {
            return;
        }
        if (this.A0G == null && (this instanceof AbstractC51448OtV) && AnonymousClass001.A1N(((DefaultAudioSink) ((AbstractC51448OtV) this).A03).Apa(c132756Mc))) {
            C132756Mc c132756Mc3 = this.A0B;
            A00();
            String str = c132756Mc3.A0b;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                this.A0n.A00 = 32;
            } else {
                this.A0n.A00 = 1;
            }
            this.A0P = true;
            return;
        }
        InterfaceC55972RtY interfaceC55972RtY = this.A0G;
        AbstractC50916Ogy.A00(this.A0F, interfaceC55972RtY);
        this.A0F = interfaceC55972RtY;
        String str2 = this.A0B.A0b;
        if (interfaceC55972RtY != null) {
            InterfaceC55509Rja interfaceC55509RjaAh4 = interfaceC55972RtY.Ah4();
            if (this.A0f == null) {
                if (interfaceC55509RjaAh4 == null) {
                    if (this.A0F.AmY() == null) {
                        return;
                    }
                } else if (interfaceC55509RjaAh4 instanceof C54246Qyy) {
                    C54246Qyy c54246Qyy = (C54246Qyy) interfaceC55509RjaAh4;
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(c54246Qyy.A01, c54246Qyy.A02);
                        this.A0f = mediaCrypto;
                        this.A0i = AnonymousClass001.A1N(mediaCrypto.requiresSecureDecoderComponent(str2) ? 1 : 0);
                    } catch (MediaCryptoException e) {
                        e = e;
                        c132756Mc2 = this.A0B;
                        i = 6006;
                    }
                }
            }
            if (C54246Qyy.A03 && (interfaceC55509RjaAh4 instanceof C54246Qyy)) {
                int iBFJ = this.A0F.BFJ();
                if (iBFJ == 1) {
                    C155117Mh c155117MhAmY = this.A0F.AmY();
                    AbstractC116205dI.A01(c155117MhAmY);
                    throw AbstractC50896Oga.A0K(this.A0B, this, c155117MhAmY, c155117MhAmY.errorCode);
                }
                if (iBFJ != 4) {
                    return;
                }
            }
            try {
                MediaCrypto mediaCrypto2 = this.A0f;
                boolean z = this.A0i;
                if (this.A0N == null) {
                    try {
                        C6KA c6ka = this.A0o;
                        C132756Mc c132756Mc4 = this.A0B;
                        boolean z2 = this instanceof AbstractC51447OtU;
                        if (z2) {
                            AbstractC51447OtU abstractC51447OtU = (AbstractC51447OtU) this;
                            listA00 = AbstractC51447OtU.A03(abstractC51447OtU.A0Y, c132756Mc4, c6ka, z, abstractC51447OtU.A0Q);
                        } else {
                            listA00 = AbstractC51448OtV.A00(c132756Mc4, ((AbstractC51448OtV) this).A03, c6ka, z);
                        }
                        ArrayList arrayListA03 = C116805eG.A03(c132756Mc4, listA00);
                        if (arrayListA03.isEmpty() && z) {
                            C132756Mc c132756Mc5 = this.A0B;
                            if (z2) {
                                AbstractC51447OtU abstractC51447OtU2 = (AbstractC51447OtU) this;
                                listA002 = AbstractC51447OtU.A03(abstractC51447OtU2.A0Y, c132756Mc5, c6ka, false, abstractC51447OtU2.A0Q);
                            } else {
                                listA002 = AbstractC51448OtV.A00(c132756Mc5, ((AbstractC51448OtV) this).A03, c6ka, false);
                            }
                            arrayListA03 = C116805eG.A03(c132756Mc5, listA002);
                            if (!arrayListA03.isEmpty()) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Drm session requires secure decoder for ");
                                sbA0k.append(this.A0B.A0b);
                                AbstractC116545dq.A04("MCR3", AbstractC50865Og0.A0u(arrayListA03, ", but no secure decoder available. Trying to proceed with ", sbA0k));
                            }
                        }
                        ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
                        this.A0N = arrayDequeA11;
                        if (this.A0r) {
                            arrayDequeA11.addAll(arrayListA03);
                        } else if (!arrayListA03.isEmpty()) {
                            this.A0N.add(arrayListA03.get(0));
                        }
                        this.A0K = null;
                    } catch (C52280Pjn e2) {
                        throw new C52311PkQ(this.A0B, e2, -49998, z);
                    }
                }
                if (!this.A0N.isEmpty()) {
                    throw new C52311PkQ(this.A0B, null, -49999, z);
                }
                Object objPeekFirst = this.A0N.peekFirst();
                while (this.A0I == null) {
                    C116975eZ c116975eZ = (C116975eZ) this.A0N.peekFirst();
                    if (!A10(c116975eZ)) {
                        return;
                    }
                    try {
                        A05(mediaCrypto2, c116975eZ);
                    } catch (Exception e3) {
                        if (c116975eZ != objPeekFirst) {
                            throw e3;
                        }
                        try {
                            AbstractC116545dq.A04("MCR3", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                            int iA00 = AbstractC116625dy.A00(EnumC116635dz.A04);
                            Thread.sleep(iA00 >= 0 ? iA00 : 50L);
                            A05(mediaCrypto2, c116975eZ);
                        } catch (Exception e4) {
                            AbstractC116545dq.A06("MCR3", AnonymousClass001.A0Z(c116975eZ, "Failed to initialize decoder: ", AnonymousClass001.A0k()), e4);
                            this.A0N.removeFirst();
                            C132756Mc c132756Mc6 = this.A0B;
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Decoder init failed: ");
                            sbA0k2.append(c116975eZ.A03);
                            String strA0Z = AnonymousClass001.A0Z(c132756Mc6, ", ", sbA0k2);
                            String str3 = c132756Mc6.A0b;
                            String diagnosticInfo = e4 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e4).getDiagnosticInfo() : null;
                            C52311PkQ c52311PkQ = new C52311PkQ(strA0Z, e4);
                            c52311PkQ.mimeType = str3;
                            c52311PkQ.secureDecoderRequired = z;
                            c52311PkQ.codecInfo = c116975eZ;
                            c52311PkQ.diagnosticInfo = diagnosticInfo;
                            c52311PkQ.fallbackDecoderInitializationException = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            A0y(c52311PkQ);
                            C52311PkQ c52311PkQ2 = this.A0K;
                            if (c52311PkQ2 == null) {
                                this.A0K = c52311PkQ;
                            } else {
                                String message = c52311PkQ2.getMessage();
                                Throwable cause = c52311PkQ2.getCause();
                                String str4 = c52311PkQ2.mimeType;
                                boolean z3 = c52311PkQ2.secureDecoderRequired;
                                C116975eZ c116975eZ2 = c52311PkQ2.codecInfo;
                                String str5 = c52311PkQ2.diagnosticInfo;
                                C52311PkQ c52311PkQ3 = new C52311PkQ(message, cause);
                                c52311PkQ3.mimeType = str4;
                                c52311PkQ3.secureDecoderRequired = z3;
                                c52311PkQ3.codecInfo = c116975eZ2;
                                c52311PkQ3.diagnosticInfo = str5;
                                c52311PkQ3.fallbackDecoderInitializationException = c52311PkQ;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0K = c52311PkQ3;
                            }
                            if (this.A0N.isEmpty()) {
                                throw this.A0K;
                            }
                        }
                    }
                }
                this.A0N = null;
                return;
            } catch (C52311PkQ e5) {
                e = e5;
                c132756Mc2 = this.A0B;
                i = 4001;
            }
        } else {
            MediaCrypto mediaCrypto22 = this.A0f;
            boolean z4 = this.A0i;
            if (this.A0N == null) {
            }
            if (!this.A0N.isEmpty()) {
            }
        }
        throw AbstractC50896Oga.A0K(c132756Mc2, this, e, i);
    }

    public void A0s(long j) {
        this.A0e = j;
        while (true) {
            ArrayDeque arrayDeque = this.A0p;
            if (arrayDeque.isEmpty() || j < ((C53679QWm) arrayDeque.peek()).A00) {
                return;
            }
            A06((C53679QWm) arrayDeque.poll());
            if (this instanceof AbstractC51447OtU) {
                AbstractC51447OtU.A05((AbstractC51447OtU) this);
            } else {
                ((DefaultAudioSink) ((AbstractC51448OtV) this).A03).A0F = true;
            }
        }
    }

    public final void A0t(long j) {
        C132756Mc c132756Mc = (C132756Mc) this.A0L.A02.A01(j);
        if (c132756Mc != null || (this.A0j && this.A09 != null && (c132756Mc = (C132756Mc) this.A0L.A02.A00()) != null)) {
            this.A0C = c132756Mc;
        } else if (!this.A0T || (c132756Mc = this.A0C) == null) {
            return;
        }
        A0u(this.A09, c132756Mc);
        this.A0T = false;
        this.A0j = false;
    }

    public abstract void A0u(MediaFormat mediaFormat, C132756Mc c132756Mc);

    public void A0v(C6KI c6ki) {
    }

    public abstract void A0w(C6KI c6ki);

    public abstract void A0x(C6PI c6pi, String str, long j, long j2);

    public abstract boolean A0z(C132756Mc c132756Mc, InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2);

    public abstract boolean A10(C116975eZ c116975eZ);

    /* JADX WARN: Removed duplicated region for block: B:37:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0038 A[ORIG_RETURN, RETURN] */
    @Override // p000X.InterfaceC56110RwA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BaO() {
        Integer num;
        if (this.A0B != null) {
            if (!A0d() && this.A05 < 0) {
                num = C0RG.A0N;
            }
            if (this.A0B != null) {
                return false;
            }
            if (A0d() || this.A05 >= 0) {
                return true;
            }
            long j = this.A0d;
            return j != -9223372036854775807L && SystemClock.elapsedRealtime() < j;
        }
        num = C0RG.A01;
        super.A07 = num;
        if (this.A0B != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:427:0x0241, code lost:
    
        if (r40.A03 != 2) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0243, code lost:
    
        r5.A01();
        r40.A03 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0248, code lost:
    
        r40.A0V = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x024c, code lost:
    
        if (r40.A0U != false) goto L478;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x024e, code lost:
    
        A03();
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0356, code lost:
    
        if (r40.A0S != false) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x0358, code lost:
    
        r40.A0I.CkX(r40.A04, 0, 0, 4);
        r40.A04 = -1;
        r5.A01 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:315:0x007d A[Catch: IllegalStateException -> 0x0390, DONT_GENERATE, TryCatch #0 {IllegalStateException -> 0x0390, blocks: (B:292:0x0011, B:294:0x0015, B:296:0x0019, B:298:0x001d, B:301:0x0025, B:303:0x0030, B:304:0x0035, B:306:0x0042, B:308:0x0069, B:312:0x0077, B:313:0x007a, B:314:0x007c, B:315:0x007d, B:309:0x0071, B:311:0x0075, B:317:0x0080, B:319:0x0084, B:320:0x008f, B:322:0x0093, B:324:0x0097, B:327:0x00a4, B:328:0x00b7, B:485:0x038b, B:486:0x038f, B:345:0x00f2, B:347:0x00f6, B:348:0x00f9, B:350:0x00fd, B:352:0x0101, B:335:0x00c9, B:337:0x00d0, B:338:0x00d3, B:340:0x00d7, B:341:0x00e3, B:343:0x00ec, B:344:0x00ef, B:355:0x0107, B:357:0x010b, B:358:0x0113, B:360:0x0117, B:364:0x0124, B:365:0x0131, B:367:0x0135, B:369:0x0139, B:384:0x0194, B:385:0x0197, B:387:0x019b, B:389:0x01a0, B:391:0x01a4, B:393:0x01a8, B:395:0x01b0, B:396:0x01bd, B:398:0x01c1, B:400:0x01c5, B:401:0x01d8, B:402:0x01dc, B:405:0x01e1, B:407:0x01eb, B:408:0x01fd, B:409:0x01ff, B:410:0x020e, B:411:0x0212, B:413:0x0218, B:420:0x022a, B:422:0x022e, B:423:0x0233, B:424:0x0238, B:426:0x023f, B:428:0x0243, B:429:0x0248, B:431:0x024e, B:478:0x0354, B:480:0x0358, B:432:0x0253, B:434:0x0257, B:436:0x025d, B:438:0x0264, B:439:0x0268, B:441:0x0270, B:442:0x0275, B:444:0x027b, B:445:0x028d, B:447:0x0295, B:448:0x029a, B:450:0x029e, B:452:0x02a6, B:453:0x02ac, B:458:0x02cf, B:454:0x02b5, B:456:0x02c8, B:457:0x02cb, B:460:0x02d4, B:462:0x02ed, B:461:0x02de, B:484:0x037c, B:415:0x0220, B:464:0x0301, B:380:0x018a, B:382:0x018e, B:465:0x030c, B:467:0x0318, B:468:0x0327, B:470:0x0332, B:472:0x033e, B:476:0x0348, B:372:0x013f, B:473:0x0342, B:373:0x0144, B:375:0x0174, B:377:0x0181, B:481:0x036a), top: B:507:0x0011, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0080 A[Catch: IllegalStateException -> 0x0390, TryCatch #0 {IllegalStateException -> 0x0390, blocks: (B:292:0x0011, B:294:0x0015, B:296:0x0019, B:298:0x001d, B:301:0x0025, B:303:0x0030, B:304:0x0035, B:306:0x0042, B:308:0x0069, B:312:0x0077, B:313:0x007a, B:314:0x007c, B:315:0x007d, B:309:0x0071, B:311:0x0075, B:317:0x0080, B:319:0x0084, B:320:0x008f, B:322:0x0093, B:324:0x0097, B:327:0x00a4, B:328:0x00b7, B:485:0x038b, B:486:0x038f, B:345:0x00f2, B:347:0x00f6, B:348:0x00f9, B:350:0x00fd, B:352:0x0101, B:335:0x00c9, B:337:0x00d0, B:338:0x00d3, B:340:0x00d7, B:341:0x00e3, B:343:0x00ec, B:344:0x00ef, B:355:0x0107, B:357:0x010b, B:358:0x0113, B:360:0x0117, B:364:0x0124, B:365:0x0131, B:367:0x0135, B:369:0x0139, B:384:0x0194, B:385:0x0197, B:387:0x019b, B:389:0x01a0, B:391:0x01a4, B:393:0x01a8, B:395:0x01b0, B:396:0x01bd, B:398:0x01c1, B:400:0x01c5, B:401:0x01d8, B:402:0x01dc, B:405:0x01e1, B:407:0x01eb, B:408:0x01fd, B:409:0x01ff, B:410:0x020e, B:411:0x0212, B:413:0x0218, B:420:0x022a, B:422:0x022e, B:423:0x0233, B:424:0x0238, B:426:0x023f, B:428:0x0243, B:429:0x0248, B:431:0x024e, B:478:0x0354, B:480:0x0358, B:432:0x0253, B:434:0x0257, B:436:0x025d, B:438:0x0264, B:439:0x0268, B:441:0x0270, B:442:0x0275, B:444:0x027b, B:445:0x028d, B:447:0x0295, B:448:0x029a, B:450:0x029e, B:452:0x02a6, B:453:0x02ac, B:458:0x02cf, B:454:0x02b5, B:456:0x02c8, B:457:0x02cb, B:460:0x02d4, B:462:0x02ed, B:461:0x02de, B:484:0x037c, B:415:0x0220, B:464:0x0301, B:380:0x018a, B:382:0x018e, B:465:0x030c, B:467:0x0318, B:468:0x0327, B:470:0x0332, B:472:0x033e, B:476:0x0348, B:372:0x013f, B:473:0x0342, B:373:0x0144, B:375:0x0174, B:377:0x0181, B:481:0x036a), top: B:507:0x0011, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x01dc A[Catch: IllegalStateException -> 0x0390, TryCatch #0 {IllegalStateException -> 0x0390, blocks: (B:292:0x0011, B:294:0x0015, B:296:0x0019, B:298:0x001d, B:301:0x0025, B:303:0x0030, B:304:0x0035, B:306:0x0042, B:308:0x0069, B:312:0x0077, B:313:0x007a, B:314:0x007c, B:315:0x007d, B:309:0x0071, B:311:0x0075, B:317:0x0080, B:319:0x0084, B:320:0x008f, B:322:0x0093, B:324:0x0097, B:327:0x00a4, B:328:0x00b7, B:485:0x038b, B:486:0x038f, B:345:0x00f2, B:347:0x00f6, B:348:0x00f9, B:350:0x00fd, B:352:0x0101, B:335:0x00c9, B:337:0x00d0, B:338:0x00d3, B:340:0x00d7, B:341:0x00e3, B:343:0x00ec, B:344:0x00ef, B:355:0x0107, B:357:0x010b, B:358:0x0113, B:360:0x0117, B:364:0x0124, B:365:0x0131, B:367:0x0135, B:369:0x0139, B:384:0x0194, B:385:0x0197, B:387:0x019b, B:389:0x01a0, B:391:0x01a4, B:393:0x01a8, B:395:0x01b0, B:396:0x01bd, B:398:0x01c1, B:400:0x01c5, B:401:0x01d8, B:402:0x01dc, B:405:0x01e1, B:407:0x01eb, B:408:0x01fd, B:409:0x01ff, B:410:0x020e, B:411:0x0212, B:413:0x0218, B:420:0x022a, B:422:0x022e, B:423:0x0233, B:424:0x0238, B:426:0x023f, B:428:0x0243, B:429:0x0248, B:431:0x024e, B:478:0x0354, B:480:0x0358, B:432:0x0253, B:434:0x0257, B:436:0x025d, B:438:0x0264, B:439:0x0268, B:441:0x0270, B:442:0x0275, B:444:0x027b, B:445:0x028d, B:447:0x0295, B:448:0x029a, B:450:0x029e, B:452:0x02a6, B:453:0x02ac, B:458:0x02cf, B:454:0x02b5, B:456:0x02c8, B:457:0x02cb, B:460:0x02d4, B:462:0x02ed, B:461:0x02de, B:484:0x037c, B:415:0x0220, B:464:0x0301, B:380:0x018a, B:382:0x018e, B:465:0x030c, B:467:0x0318, B:468:0x0327, B:470:0x0332, B:472:0x033e, B:476:0x0348, B:372:0x013f, B:473:0x0342, B:373:0x0144, B:375:0x0174, B:377:0x0181, B:481:0x036a), top: B:507:0x0011, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x01c1 A[SYNTHETIC] */
    @Override // p000X.InterfaceC56110RwA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpp(long j, long j2) throws Exception {
        int iA0Y;
        boolean z;
        boolean z2 = false;
        if (this.A0Z) {
            this.A0Z = false;
            A03();
        }
        Ot0 ot0 = this.A0E;
        if (ot0 != null) {
            this.A0E = null;
            throw ot0;
        }
        try {
            if (this.A0Y) {
                A0o();
                return;
            }
            if (this.A0B == null && !A08(2)) {
                return;
            }
            A0r();
            if (this.A0P) {
                AbstractC115865ce.A01("bypassRender");
                while (true) {
                    AbstractC116205dI.A06(!this.A0Y);
                    C6KL c6kl = this.A0n;
                    int i = c6kl.A01;
                    if (i > 0) {
                        if (!A0z(this.A0C, null, ((C6KI) c6kl).A01, this.A05, 0, i, j, j2, ((C6KI) c6kl).A00, c6kl.A00(Integer.MIN_VALUE), c6kl.A00(4))) {
                            break;
                        }
                        A0s(c6kl.A02);
                        c6kl.A01();
                        if (!this.A0V) {
                            this.A0Y = true;
                            break;
                        }
                        if (this.A0Q) {
                            AbstractC116205dI.A06(c6kl.A04(this.A0m));
                            this.A0Q = false;
                        }
                        if (this.A0O) {
                            if (c6kl.A01 <= 0) {
                                A00();
                                this.A0O = false;
                                A0r();
                                if (!this.A0P) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        AbstractC116205dI.A06(!this.A0V);
                        C6KH c6kh = super.A0D;
                        c6kh.A01 = null;
                        c6kh.A00 = null;
                        C6KI c6ki = this.A0m;
                        c6ki.A01();
                        while (true) {
                            c6ki.A01();
                            int iA0Y2 = A0Y(c6ki, c6kh, 0);
                            if (iA0Y2 == -5) {
                                A0l(c6kh);
                                break;
                            }
                            if (iA0Y2 == -4) {
                                if (c6ki.A00(4)) {
                                    this.A0V = true;
                                    break;
                                }
                                if (this.A0a) {
                                    C132756Mc c132756Mc = this.A0B;
                                    AbstractC116205dI.A01(c132756Mc);
                                    this.A0C = c132756Mc;
                                    A0u(null, c132756Mc);
                                    this.A0a = false;
                                }
                                c6ki.A02();
                                if (!c6kl.A04(c6ki)) {
                                    this.A0Q = true;
                                    break;
                                }
                            } else {
                                if (iA0Y2 != -3) {
                                    throw AbstractC50863Ofy.A0g();
                                }
                            }
                        }
                        if (c6kl.A01 > 0) {
                            c6kl.A02();
                        }
                        if (c6kl.A01 <= 0 && !this.A0V && !this.A0O) {
                            break;
                        }
                    } else if (!this.A0V) {
                    }
                    synchronized (this.A0D) {
                    }
                    return;
                }
            }
            if (this.A0I != null) {
                SystemClock.elapsedRealtime();
                AbstractC115865ce.A01("drainAndFeed");
                while (true) {
                    if (this.A05 < 0) {
                        InterfaceC56015RuL interfaceC56015RuL = this.A0I;
                        MediaCodec.BufferInfo bufferInfo = this.A0k;
                        int iANq = interfaceC56015RuL.ANq(bufferInfo);
                        if (iANq < 0) {
                            if (iANq != -2) {
                                if (this.A0S && (this.A0V || this.A02 == 2)) {
                                    break;
                                }
                            } else {
                                this.A0R = true;
                                this.A09 = this.A0I.B3l();
                                this.A0T = true;
                            }
                        } else {
                            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                                break;
                            }
                            this.A05 = iANq;
                            ByteBuffer byteBufferB3j = this.A0I.B3j(iANq);
                            this.A0M = byteBufferB3j;
                            if (byteBufferB3j != null) {
                                byteBufferB3j.position(bufferInfo.offset);
                                this.A0M.limit(bufferInfo.offset + bufferInfo.size);
                            }
                            long j3 = bufferInfo.presentationTimeUs;
                            ArrayList arrayList = this.A0q;
                            int size = arrayList.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= size) {
                                    z = false;
                                    break;
                                } else {
                                    if (AnonymousClass001.A07(arrayList.get(i2)) == j3) {
                                        arrayList.remove(i2);
                                        z = true;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            this.A0W = z;
                            this.A0X = AnonymousClass001.A1O((this.A07 > j3 ? 1 : (this.A07 == j3 ? 0 : -1)));
                            A0t(j3);
                        }
                    }
                    InterfaceC56015RuL interfaceC56015RuL2 = this.A0I;
                    ByteBuffer byteBuffer = this.A0M;
                    int i3 = this.A05;
                    MediaCodec.BufferInfo bufferInfo2 = this.A0k;
                    if (!A0z(this.A0C, interfaceC56015RuL2, byteBuffer, i3, bufferInfo2.flags, 1, j, j2, bufferInfo2.presentationTimeUs, this.A0W, this.A0X)) {
                        break;
                    }
                    A0s(bufferInfo2.presentationTimeUs);
                    boolean zA1N = AnonymousClass001.A1N(bufferInfo2.flags & 4);
                    this.A05 = -1;
                    this.A0M = null;
                    if (zA1N) {
                        break;
                    }
                }
                A03();
                while (true) {
                    InterfaceC56015RuL interfaceC56015RuL3 = this.A0I;
                    if (interfaceC56015RuL3 == null || this.A02 == 2 || this.A0V) {
                        break;
                    }
                    if (this.A04 < 0) {
                        int iANk = interfaceC56015RuL3.ANk();
                        this.A04 = iANk;
                        if (iANk < 0) {
                            break;
                        }
                        C6KI c6ki2 = this.A0l;
                        c6ki2.A01 = this.A0I.AtC(iANk);
                        c6ki2.A01();
                        if (this.A02 != 1) {
                            if (!this.A0S) {
                                this.A0I.CkX(this.A04, 0, 0L, 4);
                                this.A04 = -1;
                                this.A0l.A01 = null;
                            }
                            this.A02 = 2;
                        } else {
                            if (this.A03 == 1) {
                                for (int i4 = 0; i4 < this.A0A.A0c.size(); i4++) {
                                    this.A0l.A01.put(AbstractC50863Ofy.A1X(this.A0A.A0c, i4));
                                }
                                this.A03 = 2;
                            }
                            C6KI c6ki3 = this.A0l;
                            int iPosition = c6ki3.A01.position();
                            C6KH c6kh2 = super.A0D;
                            c6kh2.A01 = null;
                            c6kh2.A00 = null;
                            try {
                                iA0Y = A0Y(c6ki3, c6kh2, 0);
                                if (BRm() || c6ki3.A00(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION)) {
                                    this.A07 = this.A06;
                                }
                            } catch (C52325Pkg e) {
                                A0y(e);
                                A08(0);
                                A02();
                            }
                            if (iA0Y == -3) {
                                break;
                            }
                            if (iA0Y == -5) {
                                if (this.A03 == 2) {
                                    c6ki3.A01();
                                    this.A03 = 1;
                                }
                                A0l(c6kh2);
                            } else {
                                if (c6ki3.A00(4)) {
                                    break;
                                }
                                if (this.A0U || c6ki3.A00(1)) {
                                    boolean zA00 = c6ki3.A00(Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                                    if (zA00) {
                                        c6ki3.A05.A00(iPosition);
                                    }
                                    long jA00 = c6ki3.A00;
                                    QNU qnu = this.A0H;
                                    if (qnu != null) {
                                        jA00 = qnu.A00(this.A0B, c6ki3);
                                        this.A06 = AbstractC50896Oga.A0J(this.A0B, this.A0H, this.A06);
                                    }
                                    if (c6ki3.A00(Integer.MIN_VALUE)) {
                                        C18N.A1R(this.A0q, jA00);
                                    }
                                    if (this.A0a) {
                                        ArrayDeque arrayDeque = this.A0p;
                                        (!arrayDeque.isEmpty() ? (C53679QWm) arrayDeque.peekLast() : this.A0L).A02.A03(jA00, this.A0B);
                                        this.A0a = false;
                                    }
                                    this.A06 = Math.max(this.A06, jA00);
                                    c6ki3.A02();
                                    if (c6ki3.A00(268435456)) {
                                        A0v(c6ki3);
                                    }
                                    A0w(c6ki3);
                                    if (zA00) {
                                        try {
                                            this.A0I.CkY(c6ki3.A05, this.A04, jA00);
                                        } catch (MediaCodec.CryptoException e2) {
                                            throw A0Z(this.A0B, e2, Util.A02(e2.getErrorCode()), false);
                                        }
                                    } else {
                                        this.A0I.CkX(this.A04, c6ki3.A01.limit(), jA00, 0);
                                    }
                                    this.A04 = -1;
                                    c6ki3.A01 = null;
                                    this.A0U = true;
                                    this.A03 = 0;
                                    this.A0D.A08++;
                                } else {
                                    c6ki3.A01();
                                    if (this.A03 == 2) {
                                        this.A03 = 1;
                                    }
                                }
                            }
                        }
                    } else if (this.A02 != 1) {
                    }
                    synchronized (this.A0D) {
                    }
                }
            } else {
                this.A0D.A0A += A0X(j);
                A08(1);
                synchronized (this.A0D) {
                }
            }
            AbstractC115865ce.A00();
            synchronized (this.A0D) {
            }
        } catch (IllegalStateException e3) {
            boolean z3 = e3 instanceof MediaCodec.CodecException;
            if (!z3) {
                StackTraceElement[] stackTrace = e3.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e3;
                }
            }
            A0y(e3);
            if (z3 && ((MediaCodec.CodecException) e3).isRecoverable()) {
                z2 = true;
                A0n();
            }
            C116975eZ c116975eZ = this.A0J;
            throw A0Z(this.A0B, this instanceof AbstractC51447OtU ? new C51446OtT(((AbstractC51447OtU) this).A0B, c116975eZ, e3) : new C51436OtJ(c116975eZ, e3), 4003, z2);
        }
    }

    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC56110RwA
    public void D30(float f, float f2) throws Exception {
        this.A00 = f;
        this.A0c = f2;
        A07();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00bb A[Catch: Pjn -> 0x00d7, EDGE_INSN: B:129:0x00b3->B:133:0x00bb BREAK  A[LOOP:0: B:123:0x009d->B:128:0x00b0], PHI: r2 r4
      0x00bb: PHI (r2v4 boolean) = (r2v2 boolean), (r2v7 boolean) binds: [B:131:0x00b7, B:129:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x00bb: PHI (r4v4 X.5eZ) = (r4v2 X.5eZ), (r4v5 X.5eZ) binds: [B:131:0x00b7, B:129:0x00b3] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Pjn -> 0x00d7, blocks: (B:79:0x0000, B:81:0x0007, B:83:0x000b, B:85:0x000f, B:89:0x001d, B:91:0x0024, B:95:0x0032, B:102:0x0044, B:105:0x0050, B:109:0x005b, B:111:0x0063, B:113:0x006d, B:115:0x0081, B:120:0x0090, B:123:0x009d, B:125:0x00a3, B:133:0x00bb, B:136:0x00c3, B:141:0x00ce, B:128:0x00b0), top: B:148:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x003e  */
    @Override // p000X.InterfaceC55898Rs0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int DED(C132756Mc c132756Mc) throws Ot0 {
        boolean z;
        boolean z2;
        try {
            C6KA c6ka = this.A0o;
            if (this instanceof C51467Oto) {
                C51467Oto c51467Oto = (C51467Oto) this;
                if (c132756Mc != null && c51467Oto.A0C && "video/av01".equalsIgnoreCase(c132756Mc.A0b)) {
                    return 20;
                }
                return AbstractC51447OtU.A00(((AbstractC51447OtU) c51467Oto).A0Y, c132756Mc, c6ka);
            }
            AbstractC51448OtV abstractC51448OtV = (AbstractC51448OtV) this;
            String str = c132756Mc.A0b;
            if (!AbstractC116985ea.A05(str)) {
                return 128;
            }
            int i = c132756Mc.A07;
            boolean zA1N = AnonymousClass001.A1N(i);
            if (i != 0) {
                z = i == 2;
            }
            int i2 = 8;
            int i3 = 4;
            if (z && ((DefaultAudioSink) abstractC51448OtV.A03).Apa(c132756Mc) != 0 && (!zA1N || C116805eG.A01("audio/raw") != null)) {
                return 172;
            }
            if ("audio/raw".equals(str) && ((DefaultAudioSink) abstractC51448OtV.A03).Apa(c132756Mc) == 0) {
                return 129;
            }
            InterfaceC56025RuW interfaceC56025RuW = abstractC51448OtV.A03;
            if (((DefaultAudioSink) interfaceC56025RuW).Apa(Util.A0I(2, c132756Mc.A06, c132756Mc.A0L)) == 0) {
                return 129;
            }
            ImmutableList immutableListA00 = AbstractC51448OtV.A00(c132756Mc, interfaceC56025RuW, c6ka, false);
            if (immutableListA00.isEmpty()) {
                return 129;
            }
            if (!z) {
                return 130;
            }
            C116975eZ c116975eZ = (C116975eZ) immutableListA00.get(0);
            boolean zA0A = c116975eZ.A0A(c132756Mc);
            if (zA0A) {
                z2 = true;
                if (zA0A) {
                }
            } else {
                for (int i4 = 1; i4 < immutableListA00.size(); i4++) {
                    C116975eZ c116975eZ2 = (C116975eZ) immutableListA00.get(i4);
                    if (c116975eZ2.A0A(c132756Mc)) {
                        c116975eZ = c116975eZ2;
                        z2 = false;
                        break;
                    }
                }
                z2 = true;
                if (zA0A) {
                    i3 = 3;
                } else if (c116975eZ.A0B(c132756Mc)) {
                    i2 = 16;
                }
            }
            return i3 | i2 | 32 | (c116975eZ.A05 ? 64 : 0) | (z2 ? 128 : 0);
        } catch (C52280Pjn e) {
            throw AbstractC50896Oga.A0K(c132756Mc, this, e, 4002);
        }
    }
}

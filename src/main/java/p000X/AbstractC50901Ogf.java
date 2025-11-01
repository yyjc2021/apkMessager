package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.media3.common.util.Util;
import com.facebook.media.attachment.Kaleidoscope;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* renamed from: X.Ogf */
/* loaded from: classes10.dex */
public abstract class AbstractC50901Ogf extends AbstractC50896Oga {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public MediaFormat A0A;
    public C132756Mc A0B;
    public C132756Mc A0C;
    public C132756Mc A0D;
    public C6P2 A0E;
    public Ot0 A0F;
    public InterfaceC55972RtY A0G;
    public QNU A0H;
    public InterfaceC56015RuL A0I;
    public C116975eZ A0J;
    public C52315PkV A0K;
    public C6KM A0L;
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
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public float A0e;
    public float A0f;
    public long A0g;
    public long A0h;
    public long A0i;
    public MediaCrypto A0j;
    public InterfaceC55972RtY A0k;
    public Object A0l;
    public String A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public final int A0t;
    public final MediaCodec.BufferInfo A0u;
    public final C6KI A0v;
    public final C6KI A0w;
    public final C6KL A0x;
    public final C6KA A0y;
    public final C6K7 A0z;
    public final ArrayDeque A10;
    public final ArrayList A11;
    public final boolean A12;
    public final float A13;
    public final int A14;
    public final C6KI A15;
    public final InterfaceC55601RlO A16;
    public final C6KE A17;
    public final boolean A18;

    public AbstractC50901Ogf(InterfaceC55601RlO interfaceC55601RlO, C6KA c6ka, C6KE c6ke, C6K7 c6k7, Object obj, float f, int i, int i2, int i3, boolean z, boolean z2) {
        super(i);
        this.A0c = false;
        this.A0Y = false;
        this.A0h = -9223372036854775807L;
        this.A06 = -9223372036854775807L;
        this.A0z = c6k7;
        this.A17 = c6ke;
        this.A0l = obj;
        this.A16 = interfaceC55601RlO;
        this.A0y = c6ka;
        this.A12 = z;
        this.A13 = f;
        this.A14 = i2;
        this.A0t = i3;
        this.A0s = z2;
        this.A15 = new C6KI(0);
        this.A0v = new C6KI(0);
        this.A0w = new C6KI(2);
        C6KL c6kl = new C6KL();
        this.A0x = c6kl;
        this.A11 = AnonymousClass001.A0t();
        this.A0u = new MediaCodec.BufferInfo();
        this.A00 = 1.0f;
        this.A0f = 1.0f;
        this.A10 = AbstractC50863Ofy.A11();
        A0T(C6KM.A03);
        c6kl.A03(0);
        ((C6KI) c6kl).A01.order(ByteOrder.nativeOrder());
        this.A0e = -1.0f;
        this.A03 = 0;
        this.A04 = -1;
        this.A05 = -1;
        this.A0g = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        this.A08 = -9223372036854775807L;
        this.A0i = -9223372036854775807L;
        this.A02 = 0;
        this.A01 = 0;
        this.A0r = AbstractC116625dy.A02(EnumC116615dx.A1V);
        this.A18 = AbstractC116625dy.A02(EnumC116615dx.A1h);
    }

    private void A0L() {
        this.A0O = false;
        this.A0x.A01();
        this.A0w.A01();
        this.A0Q = false;
        this.A0P = false;
    }

    private void A0M() {
        if (this.A0U) {
            this.A02 = 1;
            this.A01 = 3;
        } else {
            A0q();
            A0t();
        }
    }

    private void A0N() {
        try {
            this.A0I.flush();
        } finally {
            A0s();
        }
    }

    private void A0O() throws MediaCryptoException, Ot0 {
        int i = this.A01;
        if (i == 1) {
            A0N();
            return;
        }
        if (i == 2) {
            A0N();
            A0Q();
        } else if (i != 3) {
            this.A0Z = true;
            A0r();
        } else {
            A0q();
            A0t();
        }
    }

    private void A0P() {
        A0s();
        this.A0F = null;
        this.A0H = null;
        this.A0N = null;
        this.A0J = null;
        this.A0B = null;
        this.A0A = null;
        this.A0T = false;
        this.A0R = false;
        this.A0e = -1.0f;
        this.A0n = false;
        this.A0S = false;
        this.A0o = false;
        this.A03 = 0;
        this.A0p = false;
        this.A0h = -9223372036854775807L;
        this.A06 = -9223372036854775807L;
    }

    private void A0Q() throws MediaCryptoException, Ot0 {
        InterfaceC55509Rja interfaceC55509RjaAh4 = this.A0G.Ah4();
        if (interfaceC55509RjaAh4 instanceof C54246Qyy) {
            try {
                this.A0j.setMediaDrmSession(((C54246Qyy) interfaceC55509RjaAh4).A02);
            } catch (MediaCryptoException e) {
                throw AbstractC50896Oga.A0K(this.A0C, this, e, 6006);
            }
        }
        A0S(this.A0G);
        this.A02 = 0;
        this.A01 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0R(MediaCrypto mediaCrypto, C116975eZ c116975eZ) {
        boolean z;
        String str = c116975eZ.A03;
        this.A0m = str;
        int i = Util.A00;
        float f = this.A0f;
        C132756Mc[] c132756McArr = super.A09;
        if (c132756McArr != null) {
            float fA0j = A0j(c132756McArr, f);
            float f2 = fA0j > this.A13 ? fA0j : -1.0f;
            if (this.A18) {
                A11(this.A0C);
            } else {
                A10(this.A0C);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C6PI c6piA0n = A0n(mediaCrypto, this.A0C, c116975eZ, f2);
            if (i >= 31) {
                C6M5 c6m5 = super.A06;
                if (c6m5 != null) {
                    C6PK.A00(c6m5, c6piA0n);
                } else {
                    AbstractC116205dI.A01(c6m5);
                }
            }
            try {
                AbstractC115865ce.A01(AbstractC10760Rg.A0Z("createCodec:", this.A0m));
                this.A0I = this.A16.AJT(c6piA0n);
                AbstractC115865ce.A00();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (!c116975eZ.A0A(this.A0C)) {
                    AbstractC116545dq.A04("MediaCodecRenderer2", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", C132756Mc.A00(this.A0C), this.A0m));
                }
                this.A0J = c116975eZ;
                this.A0e = f2;
                this.A0B = this.A0C;
                String str2 = this.A0m;
                if (i == 29) {
                    z = "c2.android.aac.decoder".equals(str2);
                }
                this.A0n = z;
                this.A0S = (i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(Util.A03) && "AFTS".equals(Util.A04) && c116975eZ.A06);
                if (this.A0I.Bl7()) {
                    this.A0o = true;
                    this.A03 = 1;
                }
                if ("c2.android.mp3.decoder".equals(str)) {
                    this.A0H = new QNU();
                }
                if (super.A01 == 2) {
                    this.A0g = SystemClock.elapsedRealtime() + 1000;
                }
                this.A0h = -9223372036854775807L;
                this.A0E.A02++;
                A15(str2, jElapsedRealtime2 - jElapsedRealtime);
                return;
            } catch (Throwable th) {
                AbstractC115865ce.A00();
                throw th;
            }
        }
        AbstractC116205dI.A01(c132756McArr);
        throw C0RU.createAndThrow();
    }

    private void A0S(InterfaceC55972RtY interfaceC55972RtY) {
        InterfaceC55972RtY interfaceC55972RtY2 = this.A0k;
        if (interfaceC55972RtY2 != interfaceC55972RtY) {
            AbstractC50916Ogy.A00(interfaceC55972RtY2, interfaceC55972RtY);
        }
        this.A0k = interfaceC55972RtY;
    }

    private void A0T(C6KM c6km) {
        this.A0L = c6km;
        if (c6km.A01 != -9223372036854775807L) {
            this.A0q = true;
        }
    }

    private boolean A0U() {
        if (this.A0I != null && this.A01 != 3 && super.A01 != 0) {
            float f = this.A0f;
            C132756Mc[] c132756McArr = super.A09;
            if (c132756McArr == null) {
                AbstractC116205dI.A01(c132756McArr);
                throw C0RU.createAndThrow();
            }
            float fA0j = A0j(c132756McArr, f);
            float f2 = this.A0e;
            if (f2 != fA0j) {
                if (fA0j == -1.0f) {
                    A0M();
                    return false;
                }
                if (f2 != -1.0f || fA0j > this.A13) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putFloat("operating-rate", fA0j);
                    this.A0I.D2W(bundleA0G);
                    this.A0e = fA0j;
                    return true;
                }
            }
        }
        return true;
    }

    private boolean A0V(int i) throws MediaCryptoException, Ot0 {
        C6KH c6kh = super.A0D;
        c6kh.A01 = null;
        c6kh.A00 = null;
        C6KI c6ki = this.A15;
        c6ki.A01();
        int iA0Y = A0Y(c6ki, c6kh, i | 4);
        if (iA0Y == -5) {
            A0m(c6kh);
            return true;
        }
        if (iA0Y != -4 || !c6ki.A00(4)) {
            return false;
        }
        this.A0V = true;
        A0O();
        return false;
    }

    public static boolean A0W(AbstractC50901Ogf abstractC50901Ogf) throws MediaCryptoException {
        if (abstractC50901Ogf.A0I == null) {
            return false;
        }
        int i = abstractC50901Ogf.A01;
        if (i == 3 || ((abstractC50901Ogf.A0n && !abstractC50901Ogf.A0R) || abstractC50901Ogf.A16())) {
            abstractC50901Ogf.A0q();
            return true;
        }
        if (i == 2) {
            try {
                abstractC50901Ogf.A0Q();
            } catch (Ot0 e) {
                AbstractC116545dq.A06("MediaCodecRenderer2", "Failed to update the DRM session, releasing the codec instead.", e);
                abstractC50901Ogf.A0q();
                return true;
            }
        }
        abstractC50901Ogf.A0N();
        return false;
    }

    @Override // p000X.AbstractC50896Oga
    public void A0e() {
        try {
            A0L();
            A0q();
        } finally {
            InterfaceC55972RtY interfaceC55972RtY = this.A0G;
            if (interfaceC55972RtY != null) {
                interfaceC55972RtY.Cmj(null);
            }
            this.A0G = null;
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0f() throws MediaCryptoException {
        this.A0C = null;
        A0T(C6KM.A03);
        this.A10.clear();
        if (this.A0r) {
            A0e();
        } else {
            A0W(this);
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) {
        int i;
        this.A0V = false;
        this.A0Z = false;
        this.A0a = false;
        if (this.A0P) {
            this.A0x.A01();
            this.A0w.A01();
            this.A0Q = false;
        } else if (A0W(this)) {
            A0t();
        }
        C6KN c6kn = this.A0L.A02;
        synchronized (c6kn) {
            i = c6kn.A01;
        }
        if (i > 0) {
            this.A0d = true;
        }
        this.A0L.A02.A02();
        this.A10.clear();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) {
        this.A0E = new C6P2();
        this.A09 = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x002c, code lost:
    
        if (r1 >= r5) goto L35;
     */
    @Override // p000X.AbstractC50896Oga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
        if (this.A0L.A01 == -9223372036854775807L) {
            A0T(new C6KM(-9223372036854775807L, j2));
            return;
        }
        ArrayDeque arrayDeque = this.A10;
        if (arrayDeque.isEmpty()) {
            long j3 = this.A07;
            if (j3 != -9223372036854775807L) {
                long j4 = this.A0i;
                if (j4 != -9223372036854775807L) {
                }
            }
            A0T(new C6KM(-9223372036854775807L, j2));
            if (this.A0L.A01 != -9223372036854775807L) {
                A0v();
                return;
            }
            return;
        }
        arrayDeque.add(new C6KM(this.A07, j2));
    }

    public abstract float A0j(C132756Mc[] c132756McArr, float f);

    public abstract int A0k(C132756Mc c132756Mc, C6KA c6ka);

    public abstract C53583QPp A0l(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ);

    /* JADX WARN: Code restructure failed: missing block: B:134:0x00b3, code lost:
    
        if (A0U() == false) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53583QPp A0m(C6KH c6kh) {
        int i;
        int i2;
        String str;
        int i3;
        InterfaceC55509Rja interfaceC55509RjaAh4;
        InterfaceC55509Rja interfaceC55509RjaAh42;
        C132756Mc c132756Mc = c6kh.A00;
        if (c132756Mc != null) {
            A0z(c132756Mc);
            this.A0d = true;
            C132756Mc c132756Mc2 = c6kh.A00;
            if (c132756Mc2 != null) {
                String str2 = c132756Mc2.A0b;
                if (str2 == null) {
                    throw AbstractC50896Oga.A0K(c132756Mc2, this, AbstractC50863Ofy.A0f(), 4005);
                }
                InterfaceC55972RtY interfaceC55972RtY = c6kh.A01;
                InterfaceC55972RtY interfaceC55972RtY2 = this.A0G;
                if (interfaceC55972RtY2 != interfaceC55972RtY) {
                    AbstractC50916Ogy.A00(interfaceC55972RtY2, interfaceC55972RtY);
                }
                this.A0G = interfaceC55972RtY;
                this.A0C = c132756Mc2;
                if (this.A0P) {
                    this.A0O = true;
                    return null;
                }
                InterfaceC56015RuL interfaceC56015RuL = this.A0I;
                if (interfaceC56015RuL == null) {
                    this.A0N = null;
                    A0t();
                    return null;
                }
                C116975eZ c116975eZ = this.A0J;
                C132756Mc c132756Mc3 = this.A0B;
                InterfaceC55972RtY interfaceC55972RtY3 = this.A0k;
                if (interfaceC55972RtY3 == interfaceC55972RtY) {
                    boolean zA1X = AbstractC93744aC.A1X(this.A0G, this.A0k);
                    C53583QPp c53583QPpA0l = A0l(c132756Mc3, c132756Mc2, c116975eZ);
                    i = c53583QPpA0l.A01;
                    if (i != 0) {
                        A0M();
                    } else if (i == 1) {
                        if (A0U()) {
                            this.A0B = c132756Mc2;
                            if (!zA1X) {
                                if (this.A0U) {
                                    this.A02 = 1;
                                    this.A01 = 1;
                                }
                            }
                            i2 = 0;
                            if (this.A0I == interfaceC56015RuL) {
                            }
                            str = c116975eZ.A03;
                            i3 = 0;
                        }
                        i2 = 16;
                        if (this.A0I == interfaceC56015RuL) {
                        }
                        str = c116975eZ.A03;
                        i3 = 0;
                    } else if (i == 2) {
                        if (A0U()) {
                            this.A0o = true;
                            this.A03 = 1;
                            this.A0B = c132756Mc2;
                            if (zA1X) {
                                if (this.A0U) {
                                    this.A02 = 1;
                                    this.A01 = 2;
                                } else {
                                    A0Q();
                                }
                            }
                            i2 = 0;
                            if (this.A0I == interfaceC56015RuL || this.A01 == 3) {
                                str = c116975eZ.A03;
                                i3 = 0;
                            }
                        }
                        i2 = 16;
                        if (this.A0I == interfaceC56015RuL) {
                        }
                        str = c116975eZ.A03;
                        i3 = 0;
                    } else if (i != 3) {
                        throw AbstractC50863Ofy.A0g();
                    }
                    return c53583QPpA0l;
                }
                if (interfaceC55972RtY != null && interfaceC55972RtY3 != null && (interfaceC55509RjaAh4 = interfaceC55972RtY.Ah4()) != null && (interfaceC55509RjaAh42 = interfaceC55972RtY3.Ah4()) != null && interfaceC55509RjaAh4.getClass().equals(interfaceC55509RjaAh42.getClass())) {
                    if (interfaceC55509RjaAh4 instanceof C54246Qyy) {
                        if (interfaceC55972RtY.BBy().equals(interfaceC55972RtY3.BBy())) {
                            UUID uuid = AbstractC51151Ol2.A02;
                            if (!uuid.equals(interfaceC55972RtY3.BBy()) && !uuid.equals(interfaceC55972RtY.BBy())) {
                                boolean zCrk = interfaceC55972RtY.Crk(str2);
                                if (c116975eZ.A06 || !zCrk) {
                                }
                            }
                        }
                    }
                    boolean zA1X2 = AbstractC93744aC.A1X(this.A0G, this.A0k);
                    C53583QPp c53583QPpA0l2 = A0l(c132756Mc3, c132756Mc2, c116975eZ);
                    i = c53583QPpA0l2.A01;
                    if (i != 0) {
                    }
                    return c53583QPpA0l2;
                }
                A0M();
                str = c116975eZ.A03;
                i3 = 0;
                i2 = 128;
                return new C53583QPp(c132756Mc3, c132756Mc2, str, i3, i2);
            }
            AbstractC116205dI.A01(c132756Mc2);
        } else {
            AbstractC116205dI.A01(c132756Mc);
        }
        throw C0RU.createAndThrow();
    }

    public abstract C6PI A0n(MediaCrypto mediaCrypto, C132756Mc c132756Mc, C116975eZ c116975eZ, float f);

    public C51436OtJ A0o(C116975eZ c116975eZ, Throwable th) {
        return new C51436OtJ(c116975eZ, th);
    }

    public abstract ArrayList A0p(C132756Mc c132756Mc, C6KA c6ka, boolean z);

    public void A0q() {
        try {
            InterfaceC56015RuL interfaceC56015RuL = this.A0I;
            if (interfaceC56015RuL != null) {
                interfaceC56015RuL.release();
                this.A0E.A03++;
                A0u();
            }
            this.A0I = null;
            this.A0m = null;
            try {
                MediaCrypto mediaCrypto = this.A0j;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.A0I = null;
            this.A0m = null;
            try {
                MediaCrypto mediaCrypto2 = this.A0j;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public void A0r() {
    }

    public void A0s() {
        this.A04 = -1;
        this.A0v.A01 = null;
        this.A05 = -1;
        this.A0M = null;
        this.A0g = -9223372036854775807L;
        this.A0U = false;
        this.A0W = false;
        this.A0X = false;
        this.A11.clear();
        this.A07 = -9223372036854775807L;
        this.A08 = -9223372036854775807L;
        this.A0i = -9223372036854775807L;
        QNU qnu = this.A0H;
        if (qnu != null) {
            qnu.A00 = 0L;
            qnu.A01 = 0L;
            qnu.A02 = false;
        }
        this.A02 = 0;
        this.A01 = 0;
        this.A03 = this.A0o ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0158 A[Catch: PkV -> 0x01d5, TryCatch #2 {PkV -> 0x01d5, blocks: (B:202:0x0095, B:204:0x009e, B:207:0x00af, B:209:0x00bb, B:210:0x00d6, B:212:0x00dc, B:214:0x00e0, B:216:0x00e8, B:218:0x00f9, B:221:0x0100, B:223:0x010b, B:224:0x010e, B:225:0x0111, B:227:0x0117, B:230:0x012e, B:232:0x0132, B:234:0x0136, B:236:0x013a, B:238:0x0140, B:239:0x0150, B:241:0x0158, B:242:0x015e, B:244:0x0162, B:246:0x0170, B:250:0x0179, B:252:0x0186, B:254:0x018a, B:255:0x0191, B:258:0x019e, B:260:0x01be, B:261:0x01c0, B:263:0x01c8, B:264:0x01ca, B:265:0x01cb, B:266:0x01d2, B:256:0x0192, B:229:0x0122), top: B:295:0x0095, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0192 A[Catch: PkV -> 0x01d5, TRY_ENTER, TryCatch #2 {PkV -> 0x01d5, blocks: (B:202:0x0095, B:204:0x009e, B:207:0x00af, B:209:0x00bb, B:210:0x00d6, B:212:0x00dc, B:214:0x00e0, B:216:0x00e8, B:218:0x00f9, B:221:0x0100, B:223:0x010b, B:224:0x010e, B:225:0x0111, B:227:0x0117, B:230:0x012e, B:232:0x0132, B:234:0x0136, B:236:0x013a, B:238:0x0140, B:239:0x0150, B:241:0x0158, B:242:0x015e, B:244:0x0162, B:246:0x0170, B:250:0x0179, B:252:0x0186, B:254:0x018a, B:255:0x0191, B:258:0x019e, B:260:0x01be, B:261:0x01c0, B:263:0x01c8, B:264:0x01ca, B:265:0x01cb, B:266:0x01d2, B:256:0x0192, B:229:0x0122), top: B:295:0x0095, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0t() {
        C132756Mc c132756Mc;
        C132756Mc c132756Mc2;
        int i;
        C132756Mc c132756Mc3;
        C52315PkV c52315PkV;
        if (this.A0I != null || this.A0P || (c132756Mc = this.A0C) == null) {
            return;
        }
        if (this.A0G == null && A18(c132756Mc)) {
            C132756Mc c132756Mc4 = this.A0C;
            A0L();
            String str = c132756Mc4.A0b;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                this.A0x.A00 = 32;
            } else {
                this.A0x.A00 = 1;
            }
            this.A0P = true;
            return;
        }
        A0S(this.A0G);
        String str2 = this.A0C.A0b;
        InterfaceC55972RtY interfaceC55972RtY = this.A0k;
        if (interfaceC55972RtY != null) {
            InterfaceC55509Rja interfaceC55509RjaAh4 = interfaceC55972RtY.Ah4();
            if (this.A0j == null) {
                if (interfaceC55509RjaAh4 == null) {
                    if (this.A0k.AmY() == null) {
                        return;
                    }
                } else if (interfaceC55509RjaAh4 instanceof C54246Qyy) {
                    C54246Qyy c54246Qyy = (C54246Qyy) interfaceC55509RjaAh4;
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(c54246Qyy.A01, c54246Qyy.A02);
                        this.A0j = mediaCrypto;
                        this.A0p = AnonymousClass001.A1N(mediaCrypto.requiresSecureDecoderComponent(str2) ? 1 : 0);
                    } catch (MediaCryptoException e) {
                        throw AbstractC50896Oga.A0K(this.A0C, this, e, 6006);
                    }
                }
            }
            if (C54246Qyy.A03 && (interfaceC55509RjaAh4 instanceof C54246Qyy)) {
                int iBFJ = this.A0k.BFJ();
                if (iBFJ != 1) {
                    if (iBFJ != 4) {
                        return;
                    }
                    MediaCrypto mediaCrypto2 = this.A0j;
                    boolean z = this.A0p;
                    if (this.A0N == null) {
                    }
                    if (!this.A0Y) {
                        ArrayDeque arrayDeque = this.A0N;
                        String str3 = c132756Mc3.A0b;
                        arrayDeque.addFirst(C116975eZ.A00(null, "meta.dav1d.av1.decoder", str3, str3, false, true));
                    }
                    if (!this.A0N.isEmpty()) {
                    }
                } else {
                    C155117Mh c155117MhAmY = this.A0k.AmY();
                    AbstractC116205dI.A01(c155117MhAmY);
                    c132756Mc2 = this.A0C;
                    i = c155117MhAmY.errorCode;
                    c52315PkV = c155117MhAmY;
                }
            } else {
                try {
                    MediaCrypto mediaCrypto22 = this.A0j;
                    boolean z2 = this.A0p;
                    if (this.A0N == null) {
                        try {
                            C6KA c6ka = this.A0y;
                            ArrayList arrayListA0p = A0p(this.A0C, c6ka, z2);
                            boolean zIsEmpty = arrayListA0p.isEmpty();
                            ArrayList arrayList = arrayListA0p;
                            arrayList = arrayListA0p;
                            if (zIsEmpty && z2) {
                                ArrayList arrayListA0p2 = A0p(this.A0C, c6ka, false);
                                boolean zIsEmpty2 = arrayListA0p2.isEmpty();
                                arrayList = arrayListA0p2;
                                if (!zIsEmpty2) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Drm session requires secure decoder for ");
                                    sbA0k.append(this.A0C.A0b);
                                    AbstractC116545dq.A04("MediaCodecRenderer2", AbstractC50865Og0.A0u(arrayListA0p2, ", but no secure decoder available. Trying to proceed with ", sbA0k));
                                    arrayList = arrayListA0p2;
                                }
                            }
                            boolean zIsEmpty3 = arrayList.isEmpty();
                            List list = arrayList;
                            if (zIsEmpty3) {
                                list = arrayList;
                                if (this.A0b) {
                                    String strA02 = C116805eG.A02(this.A0C);
                                    list = arrayList;
                                    if (strA02 != null) {
                                        List listAis = c6ka.Ais(strA02, false, false);
                                        list = arrayList;
                                        if ("video/dolby-vision".equals(this.A0C.A0b)) {
                                            list = arrayList;
                                            if (!listAis.isEmpty()) {
                                                list = listAis;
                                            }
                                        }
                                    }
                                }
                            }
                            ArrayDeque arrayDeque2 = new ArrayDeque();
                            this.A0N = arrayDeque2;
                            if (this.A12) {
                                arrayDeque2.addAll(list);
                            } else if (!list.isEmpty()) {
                                this.A0N.add(list.get(0));
                            }
                            this.A0K = null;
                        } catch (C52280Pjn e2) {
                            throw new C52315PkV(this.A0C, e2, -49998, z2);
                        }
                    }
                    if (!this.A0Y && (c132756Mc3 = this.A0C) != null && this.A0c && A17(c132756Mc3)) {
                        ArrayDeque arrayDeque3 = this.A0N;
                        String str32 = c132756Mc3.A0b;
                        arrayDeque3.addFirst(C116975eZ.A00(null, "meta.dav1d.av1.decoder", str32, str32, false, true));
                    }
                    if (!this.A0N.isEmpty()) {
                        throw new C52315PkV(this.A0C, (Throwable) null, -49999, z2);
                    }
                    Object objPeekFirst = this.A0N.peekFirst();
                    while (this.A0I == null) {
                        C116975eZ c116975eZ = (C116975eZ) this.A0N.peekFirst();
                        if (!A1A(c116975eZ)) {
                            return;
                        }
                        try {
                            A0R(mediaCrypto22, c116975eZ);
                        } catch (Exception e3) {
                            if (c116975eZ != objPeekFirst) {
                                throw e3;
                            }
                            try {
                                AbstractC116545dq.A04("MediaCodecRenderer2", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                                int iA00 = AbstractC116625dy.A00(EnumC116635dz.A04);
                                Thread.sleep(iA00 >= 0 ? iA00 : 50L);
                                A0R(mediaCrypto22, c116975eZ);
                            } catch (Exception e4) {
                                AbstractC116545dq.A06("MediaCodecRenderer2", AnonymousClass001.A0Z(c116975eZ, "Failed to initialize decoder: ", AnonymousClass001.A0k()), e4);
                                this.A0N.removeFirst();
                                C52315PkV c52315PkV2 = new C52315PkV(this.A0C, c116975eZ, e4, z2);
                                A14(c52315PkV2);
                                C52315PkV c52315PkV3 = this.A0K;
                                if (c52315PkV3 == null) {
                                    this.A0K = c52315PkV2;
                                } else {
                                    this.A0K = C52315PkV.A00(c52315PkV3, c52315PkV2);
                                }
                                if (this.A0N.isEmpty()) {
                                    throw this.A0K;
                                }
                            }
                        }
                    }
                    this.A0N = null;
                    return;
                } catch (C52315PkV e5) {
                    int i2 = this.A14;
                    if (i2 > 0) {
                        long j = this.A0h;
                        if (j == -9223372036854775807L || AbstractC50863Ofy.A0I(j) <= i2) {
                            if (j == -9223372036854775807L) {
                                AbstractC116545dq.A04("MediaCodecRenderer2", "Decoder initialization failed, retry");
                                this.A0h = SystemClock.elapsedRealtime();
                            }
                            ArrayDeque arrayDeque4 = this.A0N;
                            if (arrayDeque4 == null || !arrayDeque4.isEmpty()) {
                                return;
                            }
                            this.A0N = null;
                            return;
                        }
                    }
                    c132756Mc2 = this.A0C;
                    i = 4001;
                    c52315PkV = e5;
                }
            }
        }
        throw AbstractC50896Oga.A0K(c132756Mc2, this, c52315PkV, i);
    }

    public abstract void A0u();

    public abstract void A0v();

    public void A0w(long j) {
        this.A0i = j;
        while (true) {
            ArrayDeque arrayDeque = this.A10;
            if (arrayDeque.isEmpty() || j < ((C6KM) arrayDeque.peek()).A00) {
                return;
            }
            A0T((C6KM) arrayDeque.poll());
            A0v();
        }
    }

    public final void A0x(long j) {
        C132756Mc c132756Mc = (C132756Mc) this.A0L.A02.A01(j);
        if (c132756Mc != null || (this.A0q && this.A0A != null && (c132756Mc = (C132756Mc) this.A0L.A02.A00()) != null)) {
            this.A0D = c132756Mc;
        } else if (!this.A0T || (c132756Mc = this.A0D) == null) {
            return;
        }
        A0y(this.A0A, c132756Mc);
        this.A0T = false;
        this.A0q = false;
    }

    public abstract void A0y(MediaFormat mediaFormat, C132756Mc c132756Mc);

    public void A0z(C132756Mc c132756Mc) {
    }

    public void A10(C132756Mc c132756Mc) {
    }

    public void A11(C132756Mc c132756Mc) {
        A10(c132756Mc);
    }

    public void A12(C6KI c6ki) {
    }

    public abstract void A13(C6KI c6ki);

    public abstract void A14(Exception exc);

    public abstract void A15(String str, long j);

    public boolean A16() {
        return false;
    }

    public boolean A17(C132756Mc c132756Mc) {
        return this.A0c && "video/av01".equalsIgnoreCase(c132756Mc.A0b);
    }

    public boolean A18(C132756Mc c132756Mc) {
        return false;
    }

    public abstract boolean A19(C132756Mc c132756Mc, InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2);

    public boolean A1A(C116975eZ c116975eZ) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0038 A[ORIG_RETURN, RETURN] */
    @Override // p000X.InterfaceC56110RwA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BaO() {
        Integer num;
        if (this.A0C != null) {
            if (!A0d() && this.A05 < 0) {
                num = C0RG.A0N;
            }
            if (this.A0C != null) {
                return false;
            }
            if (A0d() || this.A05 >= 0) {
                return true;
            }
            long j = this.A0g;
            return j != -9223372036854775807L && SystemClock.elapsedRealtime() < j;
        }
        num = C0RG.A01;
        super.A07 = num;
        if (this.A0C != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:453:0x0236, code lost:
    
        if (r28.A03 != 2) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0238, code lost:
    
        r6.A01();
        r28.A03 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x023d, code lost:
    
        r28.A0V = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0241, code lost:
    
        if (r28.A0U != false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0243, code lost:
    
        A0O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x0249, code lost:
    
        if (r28.A0S != false) goto L430;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x024b, code lost:
    
        r28.A0I.CkX(r28.A04, 0, 0, 4);
        r28.A04 = -1;
        r6.A01 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:341:0x007e A[Catch: IllegalStateException -> 0x03d9, DONT_GENERATE, TryCatch #3 {IllegalStateException -> 0x03d9, blocks: (B:318:0x0013, B:320:0x0017, B:322:0x001b, B:324:0x001f, B:327:0x0027, B:329:0x0032, B:330:0x0037, B:332:0x0044, B:334:0x006a, B:338:0x0078, B:339:0x007b, B:340:0x007d, B:341:0x007e, B:335:0x0072, B:337:0x0076, B:343:0x0081, B:345:0x0085, B:346:0x0090, B:348:0x0094, B:350:0x0098, B:353:0x00a5, B:354:0x00b8, B:536:0x03d4, B:537:0x03d8, B:371:0x00f3, B:373:0x00f7, B:374:0x00fa, B:376:0x00fe, B:378:0x0102, B:361:0x00ca, B:363:0x00d1, B:364:0x00d4, B:366:0x00d8, B:367:0x00e4, B:369:0x00ed, B:370:0x00f0, B:381:0x0108, B:383:0x010c, B:535:0x03d0, B:530:0x03b7, B:384:0x010f, B:385:0x0114, B:387:0x0118, B:391:0x0125, B:392:0x0132, B:394:0x0136, B:396:0x013a, B:412:0x018d, B:413:0x0190, B:415:0x0194, B:417:0x0199, B:419:0x019d, B:421:0x01a1, B:423:0x01a9, B:424:0x01b6, B:426:0x01ba, B:428:0x01be, B:429:0x01d3, B:431:0x01de, B:434:0x01e3, B:436:0x01ed, B:437:0x01ff, B:438:0x0201, B:439:0x0210, B:440:0x0214, B:442:0x021a, B:461:0x025f, B:463:0x0263, B:464:0x0268, B:450:0x022d, B:452:0x0234, B:454:0x0238, B:455:0x023d, B:457:0x0243, B:458:0x0247, B:460:0x024b, B:513:0x0372, B:514:0x0380, B:465:0x026d, B:467:0x0271, B:469:0x0277, B:471:0x027e, B:472:0x0282, B:474:0x028a, B:475:0x028f, B:477:0x0295, B:478:0x02a7, B:480:0x02af, B:481:0x02b4, B:483:0x02b8, B:485:0x02c0, B:486:0x02c6, B:491:0x02e9, B:487:0x02cf, B:489:0x02e2, B:490:0x02e5, B:493:0x02ee, B:495:0x030a, B:494:0x02f8, B:444:0x0222, B:497:0x031e, B:430:0x01d5, B:408:0x0183, B:410:0x0187, B:498:0x0329, B:500:0x0335, B:501:0x0344, B:503:0x034f, B:505:0x035b, B:509:0x0365, B:399:0x0140, B:506:0x035f, B:400:0x0145, B:402:0x016d, B:405:0x017a, B:516:0x0382, B:518:0x0387, B:520:0x0392, B:525:0x03a0, B:526:0x03a8, B:527:0x03ad, B:532:0x03c8, B:533:0x03ce), top: B:560:0x0013, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0081 A[Catch: IllegalStateException -> 0x03d9, TryCatch #3 {IllegalStateException -> 0x03d9, blocks: (B:318:0x0013, B:320:0x0017, B:322:0x001b, B:324:0x001f, B:327:0x0027, B:329:0x0032, B:330:0x0037, B:332:0x0044, B:334:0x006a, B:338:0x0078, B:339:0x007b, B:340:0x007d, B:341:0x007e, B:335:0x0072, B:337:0x0076, B:343:0x0081, B:345:0x0085, B:346:0x0090, B:348:0x0094, B:350:0x0098, B:353:0x00a5, B:354:0x00b8, B:536:0x03d4, B:537:0x03d8, B:371:0x00f3, B:373:0x00f7, B:374:0x00fa, B:376:0x00fe, B:378:0x0102, B:361:0x00ca, B:363:0x00d1, B:364:0x00d4, B:366:0x00d8, B:367:0x00e4, B:369:0x00ed, B:370:0x00f0, B:381:0x0108, B:383:0x010c, B:535:0x03d0, B:530:0x03b7, B:384:0x010f, B:385:0x0114, B:387:0x0118, B:391:0x0125, B:392:0x0132, B:394:0x0136, B:396:0x013a, B:412:0x018d, B:413:0x0190, B:415:0x0194, B:417:0x0199, B:419:0x019d, B:421:0x01a1, B:423:0x01a9, B:424:0x01b6, B:426:0x01ba, B:428:0x01be, B:429:0x01d3, B:431:0x01de, B:434:0x01e3, B:436:0x01ed, B:437:0x01ff, B:438:0x0201, B:439:0x0210, B:440:0x0214, B:442:0x021a, B:461:0x025f, B:463:0x0263, B:464:0x0268, B:450:0x022d, B:452:0x0234, B:454:0x0238, B:455:0x023d, B:457:0x0243, B:458:0x0247, B:460:0x024b, B:513:0x0372, B:514:0x0380, B:465:0x026d, B:467:0x0271, B:469:0x0277, B:471:0x027e, B:472:0x0282, B:474:0x028a, B:475:0x028f, B:477:0x0295, B:478:0x02a7, B:480:0x02af, B:481:0x02b4, B:483:0x02b8, B:485:0x02c0, B:486:0x02c6, B:491:0x02e9, B:487:0x02cf, B:489:0x02e2, B:490:0x02e5, B:493:0x02ee, B:495:0x030a, B:494:0x02f8, B:444:0x0222, B:497:0x031e, B:430:0x01d5, B:408:0x0183, B:410:0x0187, B:498:0x0329, B:500:0x0335, B:501:0x0344, B:503:0x034f, B:505:0x035b, B:509:0x0365, B:399:0x0140, B:506:0x035f, B:400:0x0145, B:402:0x016d, B:405:0x017a, B:516:0x0382, B:518:0x0387, B:520:0x0392, B:525:0x03a0, B:526:0x03a8, B:527:0x03ad, B:532:0x03c8, B:533:0x03ce), top: B:560:0x0013, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x01de A[Catch: IllegalStateException -> 0x0381, all -> 0x03cf, TryCatch #2 {IllegalStateException -> 0x0381, blocks: (B:384:0x010f, B:385:0x0114, B:387:0x0118, B:391:0x0125, B:392:0x0132, B:394:0x0136, B:396:0x013a, B:412:0x018d, B:413:0x0190, B:415:0x0194, B:417:0x0199, B:419:0x019d, B:421:0x01a1, B:423:0x01a9, B:424:0x01b6, B:426:0x01ba, B:428:0x01be, B:429:0x01d3, B:431:0x01de, B:434:0x01e3, B:436:0x01ed, B:437:0x01ff, B:438:0x0201, B:439:0x0210, B:440:0x0214, B:442:0x021a, B:461:0x025f, B:463:0x0263, B:464:0x0268, B:450:0x022d, B:452:0x0234, B:454:0x0238, B:455:0x023d, B:457:0x0243, B:458:0x0247, B:460:0x024b, B:513:0x0372, B:514:0x0380, B:465:0x026d, B:467:0x0271, B:469:0x0277, B:471:0x027e, B:472:0x0282, B:474:0x028a, B:475:0x028f, B:477:0x0295, B:478:0x02a7, B:480:0x02af, B:481:0x02b4, B:483:0x02b8, B:485:0x02c0, B:486:0x02c6, B:491:0x02e9, B:487:0x02cf, B:489:0x02e2, B:490:0x02e5, B:493:0x02ee, B:495:0x030a, B:494:0x02f8, B:444:0x0222, B:497:0x031e, B:430:0x01d5, B:408:0x0183, B:410:0x0187, B:498:0x0329, B:500:0x0335, B:501:0x0344, B:503:0x034f, B:505:0x035b, B:509:0x0365, B:399:0x0140, B:506:0x035f, B:400:0x0145, B:402:0x016d, B:405:0x017a), top: B:559:0x010f, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:598:0x01ba A[SYNTHETIC] */
    @Override // p000X.InterfaceC56110RwA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpp(long j, long j2) {
        int iA0Y;
        boolean z;
        boolean z2 = false;
        if (this.A0a) {
            this.A0a = false;
            A0O();
        }
        Ot0 ot0 = this.A0F;
        if (ot0 != null) {
            this.A0F = null;
            throw ot0;
        }
        try {
            if (this.A0Z) {
                A0r();
                return;
            }
            if (this.A0C == null && !A0V(2)) {
                return;
            }
            A0t();
            if (this.A0P) {
                AbstractC115865ce.A01("bypassRender");
                while (true) {
                    AbstractC116205dI.A06(!this.A0Z);
                    C6KL c6kl = this.A0x;
                    int i = c6kl.A01;
                    if (i > 0) {
                        if (!A19(this.A0D, null, ((C6KI) c6kl).A01, this.A05, 0, i, j, j2, ((C6KI) c6kl).A00, c6kl.A00(Integer.MIN_VALUE), c6kl.A00(4))) {
                            break;
                        }
                        A0w(c6kl.A02);
                        c6kl.A01();
                        if (!this.A0V) {
                            this.A0Z = true;
                            break;
                        }
                        if (this.A0Q) {
                            AbstractC116205dI.A06(c6kl.A04(this.A0w));
                            this.A0Q = false;
                        }
                        if (this.A0O) {
                            if (c6kl.A01 <= 0) {
                                A0L();
                                this.A0O = false;
                                A0t();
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
                        C6KI c6ki = this.A0w;
                        c6ki.A01();
                        while (true) {
                            c6ki.A01();
                            int iA0Y2 = A0Y(c6ki, c6kh, 0);
                            if (iA0Y2 == -5) {
                                A0m(c6kh);
                                break;
                            }
                            if (iA0Y2 == -4) {
                                if (c6ki.A00(4)) {
                                    this.A0V = true;
                                    break;
                                }
                                if (this.A0d) {
                                    C132756Mc c132756Mc = this.A0C;
                                    AbstractC116205dI.A01(c132756Mc);
                                    this.A0D = c132756Mc;
                                    A0y(null, c132756Mc);
                                    this.A0d = false;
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
                    synchronized (this.A0E) {
                    }
                    return;
                }
            }
            if (this.A0I != null) {
                try {
                    SystemClock.elapsedRealtime();
                    try {
                        AbstractC115865ce.A01("drainAndFeed");
                        while (true) {
                            if (this.A05 < 0) {
                                InterfaceC56015RuL interfaceC56015RuL = this.A0I;
                                MediaCodec.BufferInfo bufferInfo = this.A0u;
                                int iANq = interfaceC56015RuL.ANq(bufferInfo);
                                if (iANq < 0) {
                                    if (iANq != -2) {
                                        if (this.A0S && (this.A0V || this.A02 == 2)) {
                                            break;
                                        }
                                    } else {
                                        this.A0R = true;
                                        this.A0A = this.A0I.B3l();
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
                                    ArrayList arrayList = this.A11;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= size) {
                                            z = false;
                                            break;
                                        } else {
                                            if (AbstractC93734aB.A08(arrayList.get(i2)) == j3) {
                                                arrayList.remove(i2);
                                                z = true;
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                    this.A0W = z;
                                    this.A0X = this.A08 == j3;
                                    A0x(j3);
                                }
                            }
                            InterfaceC56015RuL interfaceC56015RuL2 = this.A0I;
                            ByteBuffer byteBuffer = this.A0M;
                            int i3 = this.A05;
                            MediaCodec.BufferInfo bufferInfo2 = this.A0u;
                            if (!A19(this.A0D, interfaceC56015RuL2, byteBuffer, i3, bufferInfo2.flags, 1, j, j2, bufferInfo2.presentationTimeUs, this.A0W, this.A0X)) {
                                break;
                            }
                            A0w(bufferInfo2.presentationTimeUs);
                            boolean z3 = (bufferInfo2.flags & 4) != 0;
                            this.A05 = -1;
                            this.A0M = null;
                            if (z3) {
                                break;
                            }
                        }
                        A0O();
                    } catch (IllegalStateException e) {
                        int i4 = this.A0t;
                        if (i4 > 0) {
                            long j4 = this.A06;
                            boolean z4 = j4 == -9223372036854775807L || AbstractC50863Ofy.A0I(j4) <= ((long) i4);
                            if (j4 == -9223372036854775807L) {
                                AbstractC116545dq.A04("MediaCodecRenderer2", "Dequeue failed, retry");
                                try {
                                    this.A0N = null;
                                    A0q();
                                } catch (IllegalStateException unused) {
                                }
                                this.A06 = SystemClock.elapsedRealtime();
                            }
                            if (z4) {
                            }
                        }
                        throw A0Z(this.A0C, e, 4003, false);
                    }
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
                            C6KI c6ki2 = this.A0v;
                            c6ki2.A01 = this.A0I.AtC(iANk);
                            c6ki2.A01();
                            if (this.A02 != 1) {
                                if (!this.A0S) {
                                    this.A0I.CkX(this.A04, 0, 0L, 4);
                                    this.A04 = -1;
                                    this.A0v.A01 = null;
                                }
                                this.A02 = 2;
                            } else {
                                if (this.A03 == 1) {
                                    for (int i5 = 0; i5 < this.A0B.A0c.size(); i5++) {
                                        this.A0v.A01.put(AbstractC50863Ofy.A1X(this.A0B.A0c, i5));
                                    }
                                    this.A03 = 2;
                                }
                                C6KI c6ki3 = this.A0v;
                                int iPosition = c6ki3.A01.position();
                                C6KH c6kh2 = super.A0D;
                                c6kh2.A01 = null;
                                c6kh2.A00 = null;
                                try {
                                    iA0Y = A0Y(c6ki3, c6kh2, 0);
                                    if (BRm() || c6ki3.A00(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION)) {
                                        this.A08 = this.A07;
                                    }
                                } catch (C52325Pkg e2) {
                                    A14(e2);
                                    A0V(0);
                                    A0N();
                                }
                                if (iA0Y == -3) {
                                    break;
                                }
                                if (iA0Y != -5) {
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
                                            jA00 = qnu.A00(this.A0C, c6ki3);
                                            this.A07 = AbstractC50896Oga.A0J(this.A0C, this.A0H, this.A07);
                                        }
                                        if (c6ki3.A00(Integer.MIN_VALUE)) {
                                            C18N.A1R(this.A11, jA00);
                                        }
                                        if (this.A0d) {
                                            ArrayDeque arrayDeque = this.A10;
                                            (!arrayDeque.isEmpty() ? (C6KM) arrayDeque.peekLast() : this.A0L).A02.A03(jA00, this.A0C);
                                            this.A0d = false;
                                        }
                                        this.A07 = Math.max(this.A07, jA00);
                                        c6ki3.A02();
                                        if (c6ki3.A00(268435456)) {
                                            A12(c6ki3);
                                        }
                                        A13(c6ki3);
                                        if (zA00) {
                                            try {
                                                this.A0I.CkY(c6ki3.A05, this.A04, jA00);
                                            } catch (MediaCodec.CryptoException e3) {
                                                throw A0Z(this.A0C, e3, Util.A02(e3.getErrorCode()), false);
                                            }
                                        } else {
                                            this.A0I.CkX(this.A04, c6ki3.A01.limit(), jA00, 0);
                                        }
                                        this.A04 = -1;
                                        c6ki3.A01 = null;
                                        this.A0U = true;
                                        this.A03 = 0;
                                        this.A0E.A08++;
                                    } else {
                                        c6ki3.A01();
                                        if (this.A03 == 2) {
                                            this.A03 = 1;
                                        }
                                    }
                                    throw A0Z(this.A0C, e3, Util.A02(e3.getErrorCode()), false);
                                }
                                if (this.A03 == 2) {
                                    c6ki3.A01();
                                    this.A03 = 1;
                                }
                                A0m(c6kh2);
                            }
                        } else if (this.A02 != 1) {
                        }
                        synchronized (this.A0E) {
                        }
                    }
                    this.A06 = -9223372036854775807L;
                } catch (Throwable th) {
                    AbstractC115865ce.A00();
                    throw th;
                }
            } else {
                this.A0E.A0A += A0X(j);
                A0V(1);
                synchronized (this.A0E) {
                }
            }
            AbstractC115865ce.A00();
            synchronized (this.A0E) {
            }
        } catch (IllegalStateException e4) {
            boolean z5 = e4 instanceof MediaCodec.CodecException;
            if (!z5) {
                StackTraceElement[] stackTrace = e4.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e4;
                }
            }
            A14(e4);
            if (z5 && ((MediaCodec.CodecException) e4).isRecoverable()) {
                z2 = true;
                A0q();
            }
            throw A0Z(this.A0C, A0o(this.A0J, e4), 4003, z2);
        }
    }

    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC56110RwA
    public void D30(float f, float f2) {
        this.A00 = f;
        this.A0f = f2;
        A0U();
    }

    @Override // p000X.InterfaceC55898Rs0
    public final int DED(C132756Mc c132756Mc) throws Ot0 {
        try {
            return A0k(c132756Mc, this.A0y);
        } catch (C52280Pjn e) {
            throw AbstractC50896Oga.A0K(c132756Mc, this, e, 4002);
        }
    }
}

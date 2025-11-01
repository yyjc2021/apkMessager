package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.facebook.media.attachment.Kaleidoscope;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Ol3 */
/* loaded from: classes10.dex */
public abstract class AbstractC51152Ol3 extends AbstractC50896Oga {
    public int A00;
    public long A01;
    public long A02;
    public MediaFormat A03;
    public C132756Mc A04;
    public C6P2 A05;
    public InterfaceC55972RtY A06;
    public InterfaceC165207nX A07;
    public C116975eZ A08;
    public C52314PkU A09;
    public OlM A0A;
    public ByteBuffer A0B;
    public ArrayDeque A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public long A0N;
    public InterfaceC55972RtY A0O;
    public String A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public final int A0W;
    public final C6KA A0X;
    public final C6K7 A0Y;
    public final List A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final int A0c;
    public final MediaCodec.BufferInfo A0d;
    public final C6KI A0e;
    public final C6KI A0f;
    public final C6KH A0g;
    public final C6N3 A0h;
    public final ArrayDeque A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final C6KE A0l;
    public final boolean A0m;

    public AbstractC51152Ol3(C6N3 c6n3, C6KA c6ka, C6KE c6ke, C6K7 c6k7, int i, int i2, int i3, boolean z, boolean z2) {
        super(i);
        this.A0L = -9223372036854775807L;
        this.A01 = -9223372036854775807L;
        this.A0G = false;
        this.A0D = false;
        this.A0Y = c6k7;
        this.A0l = c6ke;
        this.A0X = c6ka;
        this.A0h = c6n3;
        this.A0b = z;
        this.A0a = z2;
        this.A0c = i2;
        this.A0W = i3;
        this.A0e = new C6KI(0);
        this.A0f = new C6KI(0);
        this.A0g = new C6KH();
        this.A0Z = AnonymousClass001.A0t();
        this.A0d = new MediaCodec.BufferInfo();
        this.A0i = AbstractC50863Ofy.A11();
        this.A0A = OlM.A01;
        this.A0H = 0;
        this.A0I = 0;
        this.A0M = -9223372036854775807L;
        this.A0N = -9223372036854775807L;
        this.A0k = AbstractC116625dy.A02(EnumC116615dx.A1w);
        this.A0m = AbstractC116625dy.A02(EnumC116615dx.A1h);
        this.A0j = AbstractC116625dy.A02(EnumC116615dx.A18);
    }

    private void A0D() throws Exception {
        if (this.A0I == 2) {
            A0o();
            A0p();
        } else {
            this.A0E = true;
            A0m();
        }
    }

    private void A0E() {
        this.A0J = -1;
        this.A0e.A01 = null;
    }

    private void A0F(MediaCrypto mediaCrypto, C116975eZ c116975eZ) throws Exception {
        String str = c116975eZ.A03;
        InterfaceC165207nX interfaceC165207nXA01 = null;
        try {
            if (this.A0m) {
                A0w(this.A04);
            } else {
                A0v(this.A04);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            AbstractC115865ce.A01(AbstractC10760Rg.A0Z("createCodec:", str));
            C118085gw c118085gw = C118085gw.A06;
            boolean zA0z = A0z();
            interfaceC165207nXA01 = c118085gw.A01(this.A0l.A00, this.A0Y, C0RG.A01, str, zA0z);
            this.A0P = str;
            AbstractC115865ce.A00();
            AbstractC115865ce.A01("configureCodec");
            A0r(mediaCrypto, this.A04, interfaceC165207nXA01, c116975eZ);
            AbstractC115865ce.A00();
            AbstractC115865ce.A01("startCodec");
            interfaceC165207nXA01.start();
            AbstractC115865ce.A00();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.A07 = interfaceC165207nXA01;
            this.A08 = c116975eZ;
            A0y(str, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Exception e) {
            if (interfaceC165207nXA01 != null) {
                interfaceC165207nXA01.release();
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0G() throws Exception {
        int iPosition;
        int iA0Y;
        InterfaceC165207nX interfaceC165207nX = this.A07;
        if (interfaceC165207nX != null && this.A0I != 2 && !this.A0S) {
            if (this.A0J < 0) {
                int iANk = interfaceC165207nX.ANk();
                this.A0J = iANk;
                if (iANk >= 0) {
                    C6KI c6ki = this.A0e;
                    c6ki.A01 = this.A07.AtC(iANk);
                    c6ki.A01();
                    if (this.A0I != 1) {
                        this.A07.CkX(this.A0J, 0, 0L, 4);
                        A0E();
                        this.A0I = 2;
                    } else {
                        if (this.A0V) {
                            iA0Y = -4;
                            iPosition = 0;
                        } else {
                            if (this.A0H == 1) {
                                for (int i = 0; i < this.A04.A0c.size(); i++) {
                                    this.A0e.A01.put(AbstractC50863Ofy.A1X(this.A04.A0c, i));
                                }
                                this.A0H = 2;
                            }
                            C6KI c6ki2 = this.A0e;
                            iPosition = c6ki2.A01.position();
                            if (AbstractC116625dy.A02(EnumC116615dx.A0y)) {
                                try {
                                    iA0Y = A0Y(c6ki2, this.A0g, 0);
                                } catch (C52325Pkg unused) {
                                    A0H(0);
                                    A0n();
                                    return true;
                                }
                            } else {
                                iA0Y = A0Y(c6ki2, this.A0g, 0);
                            }
                        }
                        if (BRm() || this.A0e.A00(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION)) {
                            this.A0N = this.A0M;
                        }
                        if (iA0Y != -3) {
                            if (iA0Y == -5) {
                                if (this.A0H == 2) {
                                    this.A0e.A01();
                                    this.A0H = 1;
                                }
                                A0u(this.A0g.A00);
                            } else {
                                C6KI c6ki3 = this.A0e;
                                try {
                                    if (c6ki3.A00(4)) {
                                        if (this.A0H == 2) {
                                            c6ki3.A01();
                                            this.A0H = 1;
                                        }
                                        this.A0S = true;
                                        if (!this.A0Q) {
                                            A0D();
                                            return false;
                                        }
                                        this.A07.CkX(this.A0J, 0, 0L, 4);
                                        A0E();
                                        return false;
                                    }
                                    if (!this.A0U || c6ki3.A00(1)) {
                                        this.A0U = false;
                                        boolean zA00 = c6ki3.A00(Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                                        if (this.A0l.A01 && zA00) {
                                            c6ki3.A05.A00(iPosition);
                                        }
                                        InterfaceC55972RtY interfaceC55972RtY = this.A06;
                                        boolean z = false;
                                        if (interfaceC55972RtY != null && (zA00 || !this.A0b)) {
                                            int iBFJ = interfaceC55972RtY.BFJ();
                                            if (iBFJ == 1) {
                                                C155117Mh c155117MhAmY = this.A06.AmY();
                                                AbstractC116205dI.A01(c155117MhAmY);
                                                throw A0Z(this.A04, this.A06.AmY(), c155117MhAmY.errorCode, false);
                                            }
                                            if (iBFJ != 4) {
                                                z = true;
                                            }
                                        }
                                        this.A0V = z;
                                        if (!z) {
                                            long j = c6ki3.A00;
                                            if (!super.A0E && c6ki3.A00(Integer.MIN_VALUE)) {
                                                AbstractC50863Ofy.A1E(j, this.A0Z);
                                            }
                                            this.A0M = Math.max(this.A0M, j);
                                            c6ki3.A02();
                                            A0x(c6ki3);
                                            if (zA00) {
                                                this.A07.CkY(c6ki3.A05, this.A0J, j);
                                            } else {
                                                this.A07.CkX(this.A0J, c6ki3.A01.limit(), j, 0);
                                            }
                                            A0E();
                                            this.A0Q = true;
                                            this.A0H = 0;
                                            this.A05.A08++;
                                            return true;
                                        }
                                    } else {
                                        c6ki3.A01();
                                        if (this.A0H == 2) {
                                            this.A0H = 1;
                                            return true;
                                        }
                                    }
                                } catch (MediaCodec.CryptoException e) {
                                    throw A0Z(this.A04, e, Util.A02(e.getErrorCode()), false);
                                }
                            }
                            return true;
                        }
                    }
                }
            } else if (this.A0I != 1) {
            }
        }
        return false;
    }

    private boolean A0H(int i) throws Exception {
        C6KH c6kh = super.A0D;
        c6kh.A01 = null;
        c6kh.A00 = null;
        C6KI c6ki = this.A0f;
        c6ki.A01();
        int iA0Y = A0Y(c6ki, c6kh, i | 4);
        if (iA0Y == -5) {
            A0u(c6kh.A00);
            return true;
        }
        if (iA0Y != -4 || !c6ki.A00(4)) {
            return false;
        }
        this.A0S = true;
        A0D();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0L(long j, long j2) throws Exception {
        InterfaceC165207nX interfaceC165207nX;
        ByteBuffer byteBuffer;
        int i;
        MediaCodec.BufferInfo bufferInfo;
        if (this.A00 >= 0) {
            interfaceC165207nX = this.A07;
            byteBuffer = this.A0B;
            i = this.A00;
            bufferInfo = this.A0d;
            if (A12(interfaceC165207nX, byteBuffer, i, bufferInfo.flags, j, j2, bufferInfo.presentationTimeUs, this.A0T)) {
            }
        } else {
            InterfaceC165207nX interfaceC165207nX2 = this.A07;
            MediaCodec.BufferInfo bufferInfo2 = this.A0d;
            int iANq = interfaceC165207nX2.ANq(bufferInfo2);
            if (iANq >= 0) {
                if (bufferInfo2.size != 0 || (bufferInfo2.flags & 4) == 0) {
                    this.A00 = iANq;
                    ByteBuffer byteBufferB3j = this.A07.B3j(iANq);
                    this.A0B = byteBufferB3j;
                    if (byteBufferB3j != null) {
                        byteBufferB3j.position(bufferInfo2.offset);
                        this.A0B.limit(bufferInfo2.offset + bufferInfo2.size);
                    }
                    long j3 = bufferInfo2.presentationTimeUs;
                    boolean z = true;
                    if (super.A0E) {
                        if (j3 >= super.A02) {
                            z = false;
                        }
                        this.A0T = z;
                        interfaceC165207nX = this.A07;
                        byteBuffer = this.A0B;
                        i = this.A00;
                        bufferInfo = this.A0d;
                        if (A12(interfaceC165207nX, byteBuffer, i, bufferInfo.flags, j, j2, bufferInfo.presentationTimeUs, this.A0T)) {
                            A0q(bufferInfo.presentationTimeUs);
                            boolean z2 = (bufferInfo.flags & 4) != 0;
                            this.A00 = -1;
                            this.A0B = null;
                            if (!z2) {
                                return true;
                            }
                        }
                    } else {
                        List list = this.A0Z;
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            if (ECI.A08(list, i2) == j3) {
                                list.remove(i2);
                                break;
                            }
                        }
                        z = false;
                        this.A0T = z;
                        interfaceC165207nX = this.A07;
                        byteBuffer = this.A0B;
                        i = this.A00;
                        bufferInfo = this.A0d;
                        if (A12(interfaceC165207nX, byteBuffer, i, bufferInfo.flags, j, j2, bufferInfo.presentationTimeUs, this.A0T)) {
                        }
                    }
                }
                A0D();
            } else {
                if (iANq == -2) {
                    MediaFormat mediaFormatB3l = this.A07.B3l();
                    this.A03 = mediaFormatB3l;
                    A0s(mediaFormatB3l, this.A07);
                    return true;
                }
                if (iANq == -3) {
                    return true;
                }
            }
        }
        return false;
    }

    private void A0m() throws Ot0 {
        if (this instanceof C51153Ol5) {
            C51153Ol5 c51153Ol5 = (C51153Ol5) this;
            try {
                c51153Ol5.A0E.ChW();
            } catch (C155227Mv e) {
                throw c51153Ol5.A0Z(e.format, e, 5002, e.isRecoverable);
            }
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0e() {
        if (this.A0k) {
            A0o();
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0f() {
        this.A04 = null;
        this.A0A = OlM.A01;
        this.A0i.clear();
        this.A0C = null;
        try {
            A0o();
            try {
                InterfaceC55972RtY interfaceC55972RtY = this.A06;
                if (interfaceC55972RtY != null) {
                    interfaceC55972RtY.Cmj(null);
                }
                try {
                    InterfaceC55972RtY interfaceC55972RtY2 = this.A0O;
                    if (interfaceC55972RtY2 != null && interfaceC55972RtY2 != this.A06) {
                        interfaceC55972RtY2.Cmj(null);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    InterfaceC55972RtY interfaceC55972RtY3 = this.A0O;
                    if (interfaceC55972RtY3 != null && interfaceC55972RtY3 != this.A06) {
                        interfaceC55972RtY3.Cmj(null);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                InterfaceC55972RtY interfaceC55972RtY4 = this.A06;
                if (interfaceC55972RtY4 != null) {
                    interfaceC55972RtY4.Cmj(null);
                }
                try {
                    InterfaceC55972RtY interfaceC55972RtY5 = this.A0O;
                    if (interfaceC55972RtY5 != null && interfaceC55972RtY5 != this.A06) {
                        interfaceC55972RtY5.Cmj(null);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    InterfaceC55972RtY interfaceC55972RtY6 = this.A0O;
                    if (interfaceC55972RtY6 != null && interfaceC55972RtY6 != this.A06) {
                        interfaceC55972RtY6.Cmj(null);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) throws Exception {
        this.A0S = false;
        this.A0E = false;
        if (this.A07 != null) {
            A0n();
        }
        synchronized (this.A0A.A00) {
        }
        this.A0A.A00.A02();
        this.A0i.clear();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) {
        this.A05 = new C6P2();
        this.A02 = 0L;
    }

    @Override // p000X.AbstractC50896Oga
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
    }

    public int A0j(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ) {
        int i;
        C51153Ol5 c51153Ol5 = (C51153Ol5) this;
        return (c51153Ol5.A0Y.A0N && c132756Mc2.A0E <= c51153Ol5.A00 && ((i = c116975eZ.A05(c132756Mc, c132756Mc2).A01) == 2 || i == 3) && c132756Mc.A0B == 0 && c132756Mc.A0C == 0 && c132756Mc2.A0B == 0 && c132756Mc2.A0C == 0) ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A0k(C132756Mc c132756Mc, C6KA c6ka) {
        boolean z;
        C51153Ol5 c51153Ol5 = (C51153Ol5) this;
        String str = c132756Mc.A0b;
        if (!AbstractC116985ea.A05(str)) {
            return 0;
        }
        int i = c132756Mc.A07;
        if (i != 0) {
            z = i == 2;
        }
        int i2 = 4;
        int i3 = 8;
        if (z && !"audio/raw".equals(str) && ((DefaultAudioSink) c51153Ol5.A0E).Apa(c132756Mc) != 0 && C116805eG.A01("audio/raw") != null) {
            return 44;
        }
        if ("audio/raw".equals(str) && !c51153Ol5.A0E.DEJ(c132756Mc.A06, c132756Mc.A0H)) {
            return 1;
        }
        InterfaceC56025RuW interfaceC56025RuW = c51153Ol5.A0E;
        int i4 = c132756Mc.A06;
        if (!interfaceC56025RuW.DEJ(i4, 2)) {
            return 1;
        }
        List listA0l = c51153Ol5.A0l(c132756Mc, c6ka, false);
        if (listA0l.isEmpty()) {
            return 129;
        }
        if (!z) {
            return 130;
        }
        C116975eZ c116975eZ = (C116975eZ) listA0l.get(0);
        int i5 = c132756Mc.A0L;
        if ((i5 != -1 && !c116975eZ.A08(i5)) || (i4 != -1 && !c116975eZ.A07(i4))) {
            i2 = 3;
        } else if (c116975eZ.A0B(c132756Mc)) {
            i3 = 16;
        }
        return i3 | 32 | i2;
    }

    public List A0l(C132756Mc c132756Mc, C6KA c6ka, boolean z) {
        C116975eZ c116975eZA01;
        C51153Ol5 c51153Ol5 = (C51153Ol5) this;
        String str = c132756Mc.A0b;
        return str == null ? Collections.emptyList() : ("audio/raw".equals(str) || ((DefaultAudioSink) c51153Ol5.A0E).Apa(c132756Mc) == 0 || (c116975eZA01 = C116805eG.A01("audio/raw")) == null) ? Collections.unmodifiableList(c6ka.Ais(str, z, false)) : Collections.singletonList(c116975eZA01);
    }

    public void A0n() throws Exception {
        this.A0K = -9223372036854775807L;
        A0E();
        this.A00 = -1;
        this.A0B = null;
        this.A0U = true;
        this.A0V = false;
        this.A0T = false;
        this.A0Z.clear();
        this.A0N = -9223372036854775807L;
        if (A10() || this.A0I != 0) {
            A0o();
            A0p();
        } else {
            this.A07.flush();
            this.A0Q = false;
        }
        if (!this.A0R || this.A04 == null) {
            return;
        }
        this.A0H = 1;
    }

    public void A0o() {
        this.A0K = -9223372036854775807L;
        this.A0L = -9223372036854775807L;
        this.A01 = -9223372036854775807L;
        A0E();
        this.A00 = -1;
        this.A0B = null;
        this.A03 = null;
        this.A0V = false;
        this.A0T = false;
        this.A0Z.clear();
        this.A08 = null;
        this.A0R = false;
        this.A0Q = false;
        this.A0H = 0;
        this.A0I = 0;
        InterfaceC165207nX interfaceC165207nX = this.A07;
        if (interfaceC165207nX != null) {
            this.A05.A03++;
            try {
                C118085gw.A06.A02(interfaceC165207nX, this.A0l.A00, this.A0Y, C0RG.A01, this.A0P, A0z());
                this.A07 = null;
                InterfaceC55972RtY interfaceC55972RtY = this.A06;
                if (interfaceC55972RtY == null || this.A0O == interfaceC55972RtY) {
                    return;
                }
                try {
                    interfaceC55972RtY.Cmj(null);
                } finally {
                }
            } catch (Throwable th) {
                this.A07 = null;
                InterfaceC55972RtY interfaceC55972RtY2 = this.A06;
                if (interfaceC55972RtY2 != null && this.A0O != interfaceC55972RtY2) {
                    try {
                        interfaceC55972RtY2.Cmj(null);
                    } finally {
                    }
                }
                throw th;
            }
        }
    }

    public final void A0p() throws Exception {
        C132756Mc c132756Mc;
        MediaCrypto mediaCrypto;
        String strA02;
        C132756Mc c132756Mc2;
        if (this.A07 != null || (c132756Mc = this.A04) == null) {
            return;
        }
        InterfaceC55972RtY interfaceC55972RtY = this.A0O;
        this.A06 = interfaceC55972RtY;
        String str = c132756Mc.A0b;
        boolean z = false;
        if (interfaceC55972RtY == null) {
            mediaCrypto = null;
        } else {
            C54246Qyy c54246Qyy = (C54246Qyy) interfaceC55972RtY.Ah4();
            if (c54246Qyy == null) {
                if (this.A06.AmY() == null) {
                    return;
                }
                mediaCrypto = null;
            } else {
                mediaCrypto = c54246Qyy.A00;
                if (mediaCrypto.requiresSecureDecoderComponent(str)) {
                    z = true;
                }
            }
        }
        try {
            ArrayDeque arrayDeque = this.A0C;
            if (arrayDeque == null) {
                try {
                    C6KA c6ka = this.A0X;
                    List listA0l = A0l(this.A04, c6ka, z);
                    if (listA0l.isEmpty() && z) {
                        listA0l = A0l(this.A04, c6ka, false);
                        if (!listA0l.isEmpty()) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Drm session requires secure decoder for ");
                            sbA0k.append(this.A04.A0b);
                            AbstractC116545dq.A04("MediaCodecRenderer", AbstractC50865Og0.A0u(listA0l, ", but no secure decoder available. Trying to proceed with ", sbA0k));
                        }
                    }
                    if (listA0l.isEmpty() && this.A0F && (strA02 = C116805eG.A02(this.A04)) != null) {
                        List listAis = c6ka.Ais(strA02, false, false);
                        if ("video/dolby-vision".equals(this.A04.A0b) && !listAis.isEmpty()) {
                            listA0l = listAis;
                        }
                    }
                    arrayDeque = this.A0a ? new ArrayDeque(listA0l) : new ArrayDeque(Collections.singletonList(listA0l.get(0)));
                    this.A0C = arrayDeque;
                    this.A09 = null;
                } catch (C52280Pjn e) {
                    throw new C52314PkU(this.A04, e, -49998, z);
                }
            }
            if (!this.A0D && (c132756Mc2 = this.A04) != null && this.A0G && A11(c132756Mc2)) {
                String str2 = c132756Mc2.A0b;
                arrayDeque.addFirst(C116975eZ.A00(null, "meta.dav1d.av1.decoder", str2, str2, false, true));
            }
            if (this.A0C.isEmpty()) {
                throw new C52314PkU(this.A04, (Throwable) null, -49999, z);
            }
            Object objPeekFirst = this.A0C.peekFirst();
            do {
                C116975eZ c116975eZ = (C116975eZ) this.A0C.peekFirst();
                if (!A13(c116975eZ)) {
                    return;
                }
                try {
                    int iA00 = AbstractC116625dy.A00(EnumC116635dz.A04);
                    if (iA00 >= 0) {
                        try {
                            A0F(mediaCrypto, c116975eZ);
                        } catch (Exception e2) {
                            if (c116975eZ != objPeekFirst) {
                                throw e2;
                            }
                            AbstractC116545dq.A04("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping then retrying.");
                            Thread.sleep(iA00);
                        }
                    } else {
                        A0F(mediaCrypto, c116975eZ);
                    }
                    this.A0K = super.A01 == 2 ? SystemClock.elapsedRealtime() + 1000 : -9223372036854775807L;
                    A0E();
                    this.A00 = -1;
                    this.A0B = null;
                    this.A0L = -9223372036854775807L;
                    this.A0U = true;
                    this.A05.A02++;
                    return;
                } catch (Exception e3) {
                    AbstractC116545dq.A06("MediaCodecRenderer", AnonymousClass001.A0Z(c116975eZ, "Failed to initialize decoder: ", AnonymousClass001.A0k()), e3);
                    this.A0C.removeFirst();
                    C52314PkU c52314PkU = new C52314PkU(this.A04, c116975eZ, e3, z);
                    C52314PkU c52314PkU2 = this.A09;
                    if (c52314PkU2 == null) {
                        this.A09 = c52314PkU;
                    } else {
                        this.A09 = C52314PkU.A00(c52314PkU2, c52314PkU);
                    }
                }
            } while (!this.A0C.isEmpty());
        } catch (C52314PkU e4) {
            int i = this.A0c;
            if (i > 0) {
                long j = this.A0L;
                if (j == -9223372036854775807L || AbstractC50863Ofy.A0I(j) <= i) {
                    if (j == -9223372036854775807L) {
                        AbstractC116545dq.A04("MediaCodecRenderer", "Decoder initialization failed, retry");
                        this.A0L = SystemClock.elapsedRealtime();
                    }
                    ArrayDeque arrayDeque2 = this.A0C;
                    if (arrayDeque2 == null || !arrayDeque2.isEmpty()) {
                        return;
                    }
                    this.A0C = null;
                    return;
                }
            }
            throw AbstractC50896Oga.A0K(this.A04, this, e4, 4001);
        }
    }

    public void A0q(long j) {
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0r(MediaCrypto mediaCrypto, C132756Mc c132756Mc, InterfaceC165207nX interfaceC165207nX, C116975eZ c116975eZ) {
        boolean z;
        C51153Ol5 c51153Ol5 = (C51153Ol5) this;
        C132756Mc[] c132756McArr = ((AbstractC50896Oga) c51153Ol5).A09;
        if (c132756McArr == null) {
            AbstractC116205dI.A01(c132756McArr);
            throw C0RU.createAndThrow();
        }
        int i = c132756Mc.A0E;
        c51153Ol5.A00 = i;
        if ("audio/raw".equals(c116975eZ.A02)) {
            z = "audio/raw".equals(c132756Mc.A0b) ? false : true;
        }
        c51153Ol5.A0A = z;
        String str = c116975eZ.A01;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", c132756Mc.A06);
        mediaFormat.setInteger("sample-rate", c132756Mc.A0L);
        C6PG.A02(mediaFormat, c132756Mc.A0c);
        C6PG.A01(mediaFormat, "max-input-size", i);
        mediaFormat.setInteger("priority", 0);
        String str2 = c132756Mc.A0W;
        if (str2 != null && str2.equals("mp4a.40.42")) {
            C6K7 c6k7 = c51153Ol5.A0Y;
            if (c6k7.A0G) {
                int iA00 = c6k7.A09;
                if (c6k7.A0F) {
                    iA00 = C7VB.A00(c6k7.A03, c6k7.A04, c6k7.A05);
                }
                mediaFormat.setInteger("aac-drc-effect-type", iA00);
                mediaFormat.setInteger("aac-target-ref-level", c6k7.A0A);
            }
        }
        interfaceC165207nX.AHZ(mediaCrypto, mediaFormat, null, null);
        if (!c51153Ol5.A0A) {
            c51153Ol5.A05 = null;
        } else {
            c51153Ol5.A05 = mediaFormat;
            mediaFormat.setString("mime", c132756Mc.A0b);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0s(MediaFormat mediaFormat, InterfaceC56015RuL interfaceC56015RuL) throws Ot0 {
        int i;
        MediaFormat mediaFormat2;
        boolean zEquals;
        C51153Ol5 c51153Ol5 = (C51153Ol5) this;
        MediaFormat mediaFormat3 = c51153Ol5.A05;
        if (mediaFormat3 != null) {
            String strA0q = AbstractC50863Ofy.A0q(mediaFormat3);
            i = 5;
            switch (strA0q.hashCode()) {
                case -2123537834:
                    if (!strA0q.equals("audio/eac3-joc")) {
                        i = 0;
                        break;
                    } else {
                        i = 18;
                        break;
                    }
                case -1095064472:
                    if (strA0q.equals("audio/vnd.dts")) {
                        i = 7;
                        break;
                    }
                    break;
                case 187078296:
                    zEquals = strA0q.equals("audio/ac3");
                    if (!zEquals) {
                    }
                    break;
                case 187078297:
                    if (strA0q.equals("audio/ac4")) {
                        i = 17;
                        break;
                    }
                    break;
                case 1504578661:
                    zEquals = strA0q.equals("audio/eac3");
                    i = 6;
                    if (!zEquals) {
                    }
                    break;
                case 1505942594:
                    if (strA0q.equals("audio/vnd.dts.hd")) {
                        i = 8;
                        break;
                    }
                    break;
                case 1556697186:
                    if (strA0q.equals("audio/true-hd")) {
                        i = 14;
                        break;
                    }
                    break;
            }
            mediaFormat2 = c51153Ol5.A05;
        } else {
            C132756Mc c132756Mc = c51153Ol5.A06;
            i = "audio/raw".equals(c132756Mc.A0b) ? c132756Mc.A0H : 2;
            mediaFormat2 = mediaFormat;
        }
        c51153Ol5.A03 = mediaFormat2.getInteger("sample-rate") * mediaFormat2.getInteger("channel-count");
        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
        c133136NoA0M.A02("audio/raw");
        c133136NoA0M.A0F = i;
        c133136NoA0M.A04 = mediaFormat.getInteger("channel-count");
        c133136NoA0M.A0J = mediaFormat.getInteger("sample-rate");
        try {
            c51153Ol5.A0E.AHY(AbstractC50863Ofy.A0O(c133136NoA0M));
        } catch (C155237Mw e) {
            throw c51153Ol5.A0Z(e.format, e, 5001, false);
        }
    }

    public void A0t(C132756Mc c132756Mc) {
    }

    public void A0u(C132756Mc c132756Mc) throws Exception {
        A0t(c132756Mc);
        C132756Mc c132756Mc2 = this.A04;
        this.A04 = c132756Mc;
        if (!AbstractC57752iI.A00(c132756Mc.A0T, c132756Mc2 == null ? null : c132756Mc2.A0T)) {
            C132756Mc c132756Mc3 = this.A04;
            if (c132756Mc3.A0T != null) {
                C6N3 c6n3 = this.A0h;
                if (c6n3 == null) {
                    throw AbstractC50896Oga.A0K(c132756Mc3, this, new C155257My("Media requires a DrmSessionManager"), 4005);
                }
                InterfaceC55972RtY interfaceC55972RtYA3t = c6n3.A3t(c132756Mc3, null);
                this.A0O = interfaceC55972RtYA3t;
                if (interfaceC55972RtYA3t == this.A06) {
                    interfaceC55972RtYA3t.Cmj(null);
                }
            } else {
                this.A0O = null;
            }
        }
        if (this.A0O == this.A06 && this.A07 != null) {
            int iA0j = A0j(c132756Mc2, this.A04, this.A08);
            if (iA0j != 0) {
                if (iA0j != 1) {
                    if (iA0j != 3) {
                        throw AbstractC50863Ofy.A0g();
                    }
                    this.A0R = true;
                    this.A0H = 1;
                    return;
                }
                return;
            }
        }
        this.A0C = null;
        if (this.A0Q) {
            this.A0I = 1;
        } else {
            A0o();
            A0p();
        }
    }

    public void A0v(C132756Mc c132756Mc) {
    }

    public void A0w(C132756Mc c132756Mc) {
        A0v(c132756Mc);
    }

    public abstract void A0x(C6KI c6ki);

    public void A0y(String str, long j) {
        ((C51153Ol5) this).A0D.A02(str, j);
    }

    public boolean A0z() {
        return false;
    }

    public boolean A10() {
        return false;
    }

    public boolean A11(C132756Mc c132756Mc) {
        return this.A0G && "video/av01".equalsIgnoreCase(c132756Mc.A0b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A12(InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, long j, long j2, long j3, boolean z) throws Ot0 {
        C132756Mc c132756Mc;
        boolean z2;
        int i3;
        C52310PkP c52310PkP;
        C51153Ol5 c51153Ol5 = (C51153Ol5) this;
        if (c51153Ol5.A0A && (i2 & 2) != 0) {
            interfaceC56015RuL.Cmy(i);
            return true;
        }
        if (z) {
            interfaceC56015RuL.Cmy(i);
            ((AbstractC51152Ol3) c51153Ol5).A05.A0B++;
            ((DefaultAudioSink) c51153Ol5.A0E).A0F = true;
            return true;
        }
        if (c51153Ol5.A0H) {
            C132756Mc c132756Mc2 = c51153Ol5.A06;
            if ((!"audio/raw".equals(c132756Mc2.A0b) || c132756Mc2.A0H == 2) && i2 == 0 && c51153Ol5.A03 > 0 && byteBuffer.limit() - byteBuffer.position() >= 12) {
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit();
                byteBuffer.position(10);
                short s = byteBuffer.getShort();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                int iLimit2 = c51153Ol5.A01 + (byteBuffer.limit() - byteBuffer.position());
                c51153Ol5.A01 = iLimit2;
                int i4 = c51153Ol5.A02 + 1;
                c51153Ol5.A02 = i4;
                long jAbs = c51153Ol5.A04 + Math.abs((int) s);
                c51153Ol5.A04 = jAbs;
                if (iLimit2 >= c51153Ol5.A03 * 2) {
                    c51153Ol5.A0F.A00((int) (jAbs / i4));
                    c51153Ol5.A01 = 0;
                    c51153Ol5.A02 = 0;
                    c51153Ol5.A04 = 0L;
                }
            }
        }
        if (c51153Ol5.A0G && byteBuffer.limit() > byteBuffer.position()) {
            int iPosition2 = byteBuffer.position();
            int iLimit3 = byteBuffer.limit();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLimit3 - iPosition2);
            byteBufferAllocate.put(byteBuffer);
            byteBufferAllocate.flip();
            byteBuffer.position(iPosition2);
            byteBuffer.limit(iLimit3);
            c51153Ol5.A0F.A03(byteBufferAllocate.array(), AbstractC93734aB.A07(j3));
        }
        try {
            if (!c51153Ol5.A0E.BPz(byteBuffer, 1, j3)) {
                return false;
            }
            interfaceC56015RuL.Cmy(i);
            ((AbstractC51152Ol3) c51153Ol5).A05.A09++;
            return true;
        } catch (C155227Mv e) {
            c132756Mc = ((AbstractC51152Ol3) c51153Ol5).A04;
            z2 = e.isRecoverable;
            i3 = 5002;
            c52310PkP = e;
            throw c51153Ol5.A0Z(c132756Mc, c52310PkP, i3, z2);
        } catch (C52310PkP e2) {
            c132756Mc = c51153Ol5.A06;
            z2 = e2.isRecoverable;
            i3 = 5001;
            c52310PkP = e2;
            throw c51153Ol5.A0Z(c132756Mc, c52310PkP, i3, z2);
        }
    }

    public abstract boolean A13(C116975eZ c116975eZ);

    @Override // p000X.InterfaceC56110RwA
    public boolean BaO() {
        Integer num;
        if (this.A04 == null) {
            num = C0RG.A01;
        } else {
            if (!this.A0V) {
                if (!A0d() && this.A00 < 0) {
                    num = C0RG.A0N;
                }
                if (this.A04 == null && !this.A0V) {
                    if (A0d() || this.A00 >= 0) {
                        return true;
                    }
                    long j = this.A0K;
                    return j != -9223372036854775807L && SystemClock.elapsedRealtime() < j;
                }
            }
            num = C0RG.A0C;
        }
        super.A07 = num;
        return this.A04 == null ? false : false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x010b, code lost:
    
        if (r10 != false) goto L186;
     */
    @Override // p000X.InterfaceC56110RwA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpp(long j, long j2) throws Exception {
        if (!this.A0j) {
            if (this.A0E) {
                A0m();
                return;
            }
            if (this.A04 != null || A0H(2)) {
                A0p();
                try {
                    if (this.A07 != null) {
                        try {
                            AbstractC115865ce.A01("drainAndFeed");
                            while (A0L(j, j2)) {
                            }
                            while (A0G()) {
                            }
                            this.A01 = -9223372036854775807L;
                        } catch (IllegalStateException e) {
                            int i = this.A0W;
                            if (i > 0) {
                                long j3 = this.A01;
                                boolean z = j3 == -9223372036854775807L || AbstractC50863Ofy.A0I(j3) <= ((long) i);
                                if (j3 == -9223372036854775807L) {
                                    AbstractC116545dq.A04("MediaCodecRenderer", "Dequeue failed, retry");
                                    try {
                                        this.A0C = null;
                                        A0o();
                                    } catch (IllegalStateException unused) {
                                    }
                                    this.A01 = SystemClock.elapsedRealtime();
                                }
                            }
                            throw AbstractC50896Oga.A0K(this.A04, this, e, 4003);
                        }
                    } else {
                        this.A05.A0A += A0X(j);
                        A0H(1);
                    }
                    synchronized (this.A05) {
                    }
                    return;
                } finally {
                    AbstractC115865ce.A00();
                }
            }
            return;
        }
        boolean z2 = true;
        try {
            if (this.A0E) {
                A0m();
                return;
            }
            if (this.A04 != null || A0H(2)) {
                A0p();
                if (this.A07 != null) {
                    AbstractC116205dI.A01(super.A05);
                    SystemClock.elapsedRealtime();
                    AbstractC115865ce.A01("drainAndFeed");
                    while (A0L(j, j2)) {
                    }
                    while (A0G()) {
                    }
                    AbstractC115865ce.A00();
                } else {
                    this.A05.A0A += A0X(j);
                    A0H(1);
                }
                synchronized (this.A05) {
                }
            }
        } catch (MediaCodec.CryptoException e2) {
            throw AbstractC50896Oga.A0K(this.A04, this, e2, Util.A02(e2.getErrorCode()));
        } catch (IllegalStateException e3) {
            boolean z3 = e3 instanceof MediaCodec.CodecException;
            if (!z3) {
                StackTraceElement[] stackTrace = e3.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e3;
                }
            }
            if (z3 && ((MediaCodec.CodecException) e3).isRecoverable()) {
                A0o();
            } else {
                z2 = false;
            }
            C51436OtJ c51436OtJ = new C51436OtJ(this.A08, e3);
            throw A0Z(this.A04, c51436OtJ, c51436OtJ.errorCode == 1101 ? 4006 : 4003, z2);
        }
    }

    @Override // p000X.InterfaceC55898Rs0
    public final int DED(C132756Mc c132756Mc) throws Ot0 {
        try {
            return A0k(c132756Mc, this.A0X);
        } catch (C52280Pjn e) {
            throw AbstractC50896Oga.A0K(c132756Mc, this, e, 4002);
        }
    }
}

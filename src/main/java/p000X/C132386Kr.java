package p000X;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.facebook.common.dextricks.Constants;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.6Kr */
/* loaded from: classes4.dex */
public class C132386Kr extends AbstractC50901Ogf implements InterfaceC164067lW {
    public InterfaceC55511Rjc A00;
    public boolean A01;
    public boolean A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public C132756Mc A09;
    public C132756Mc A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final C132396Ks A0E;
    public final InterfaceC56025RuW A0F;
    public final Context A0G;
    public final C6KW A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C132386Kr(Context context, Handler handler, InterfaceC164977n4 interfaceC164977n4, InterfaceC56025RuW interfaceC56025RuW, InterfaceC55601RlO interfaceC55601RlO, C6KA c6ka, C6KE c6ke, C6K7 c6k7, boolean z, boolean z2, boolean z3) {
        super(interfaceC55601RlO, c6ka, c6ke, c6k7, null, 44100.0f, 1, 0, 0, false, z3);
        this.A04 = 0;
        this.A05 = 0;
        this.A08 = 0L;
        this.A0G = context.getApplicationContext();
        this.A0F = interfaceC56025RuW;
        this.A0I = z;
        this.A0J = z2;
        this.A0D = AbstractC116625dy.A02(EnumC116615dx.A1W);
        this.A0E = new C132396Ks(handler, interfaceC164977n4);
        DefaultAudioSink defaultAudioSink = (DefaultAudioSink) interfaceC56025RuW;
        defaultAudioSink.A08 = new InterfaceC164897mw() { // from class: X.6Kt
            @Override // p000X.InterfaceC164897mw
            public void BqL(Exception exc) {
                AbstractC116545dq.A05("MediaCodecAudioRenderer2", AbstractC50862Ofx.A00(141), exc);
                C132396Ks c132396Ks = this.A00.A0E;
                Handler handler2 = c132396Ks.A00;
                if (handler2 != null) {
                    handler2.post(new RPW(c132396Ks, exc));
                }
            }

            @Override // p000X.InterfaceC164897mw
            public void BqO(C133556Pg c133556Pg) {
                C132396Ks c132396Ks = this.A00.A0E;
                Handler handler2 = c132396Ks.A00;
                if (handler2 != null) {
                    handler2.post(new RunnableC133566Ph(c132396Ks, c133556Pg));
                }
            }

            @Override // p000X.InterfaceC164897mw
            public void BqQ(C133556Pg c133556Pg) {
                C132396Ks c132396Ks = this.A00.A0E;
                Handler handler2 = c132396Ks.A00;
                if (handler2 != null) {
                    handler2.post(new Ol0(c132396Ks, c133556Pg));
                }
            }

            @Override // p000X.InterfaceC164897mw
            public void CIB() {
                InterfaceC55511Rjc interfaceC55511Rjc = this.A00.A00;
                if (interfaceC55511Rjc != null) {
                    ((C6LR) ((C6P4) interfaceC55511Rjc).A00.A0L).A00.sendEmptyMessage(2);
                }
            }

            @Override // p000X.InterfaceC164897mw
            public void CIC() {
                InterfaceC55511Rjc interfaceC55511Rjc = this.A00.A00;
                if (interfaceC55511Rjc != null) {
                    ((C6P4) interfaceC55511Rjc).A00.A1A = true;
                }
            }

            @Override // p000X.InterfaceC164897mw
            public void CLB() {
                C132396Ks c132396Ks = this.A00.A0E;
                Handler handler2 = c132396Ks.A00;
                if (handler2 != null) {
                    handler2.post(new RunnableC51150Ol1(c132396Ks));
                }
            }

            @Override // p000X.InterfaceC164897mw
            public void CLD() {
                this.A00.A01 = true;
            }

            @Override // p000X.InterfaceC164897mw
            public void CUo(boolean z4) {
                C132396Ks c132396Ks = this.A00.A0E;
                Handler handler2 = c132396Ks.A00;
                if (handler2 != null) {
                    handler2.post(new RunnableC133576Pi(c132396Ks, z4));
                }
            }

            @Override // p000X.InterfaceC164897mw
            public void Cc0() {
                C132396Ks c132396Ks = this.A00.A0E;
                Handler handler2 = c132396Ks.A00;
                if (handler2 != null) {
                    handler2.post(new RLE(c132396Ks));
                }
            }
        };
        defaultAudioSink.A0C = c6k7.A0D;
        this.A0H = new C6KW(handler, null);
    }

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
        long jAhr = this.A0F.Ahr(BX2());
        if (jAhr != Long.MIN_VALUE) {
            if (!this.A01) {
                jAhr = Math.max(this.A07, jAhr);
            }
            this.A07 = jAhr;
            this.A01 = false;
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0b() {
        this.A0F.ChI();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0c() {
        A01();
        this.A0F.pause();
    }

    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0e() {
        try {
            super.A0e();
        } finally {
            if (this.A0C) {
                this.A0C = false;
                this.A0F.reset();
            }
        }
    }

    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0f() {
        this.A0C = true;
        this.A0A = null;
        try {
            this.A0F.flush();
            super.A0f();
        } catch (Throwable th) {
            super.A0f();
            throw th;
        } finally {
            this.A0E.A01(((AbstractC50901Ogf) this).A0E);
        }
    }

    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) {
        super.A0g(j, z);
        boolean z2 = this.A02;
        InterfaceC56025RuW interfaceC56025RuW = this.A0F;
        if (z2) {
            interfaceC56025RuW.ASt();
        } else {
            interfaceC56025RuW.flush();
        }
        this.A07 = j;
        this.A0B = true;
        this.A01 = true;
    }

    @Override // p000X.AbstractC50901Ogf, p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) throws IllegalStateException {
        super.A0h(z, z2);
        C132396Ks c132396Ks = this.A0E;
        C6P2 c6p2 = ((AbstractC50901Ogf) this).A0E;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new C6P5(c6p2, c132396Ks));
        }
        boolean z3 = A0a().A00;
        InterfaceC56025RuW interfaceC56025RuW = this.A0F;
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

    @Override // p000X.AbstractC50901Ogf
    public float A0j(C132756Mc[] c132756McArr, float f) {
        if (!this.A0D) {
            int iMax = -1;
            for (C132756Mc c132756Mc : c132756McArr) {
                int i = c132756Mc.A0L;
                if (i != -1) {
                    iMax = Math.max(iMax, i);
                }
            }
            if (iMax != -1) {
                return iMax * f;
            }
        }
        return -1.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0092 A[EDGE_INSN: B:109:0x0090->B:110:0x0092 BREAK  A[LOOP:0: B:105:0x007e->B:126:0x00be], PHI: r3 r6
      0x0092: PHI (r3v5 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:128:0x00c2, B:109:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r6v3 X.5eZ) = (r6v1 X.5eZ), (r6v4 X.5eZ) binds: [B:128:0x00c2, B:109:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0016 A[PHI: r1
      0x0016: PHI (r1v1 boolean) = (r1v0 boolean), (r1v10 boolean) binds: [B:75:0x000f, B:77:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC50901Ogf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A0k(C132756Mc c132756Mc, C6KA c6ka) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        String str = c132756Mc.A0b;
        if (!AbstractC116985ea.A05(str)) {
            return 128;
        }
        int i3 = c132756Mc.A07;
        boolean z3 = false;
        if (i3 != 0) {
            z3 = true;
            z = i3 == 2;
        }
        int i4 = 8;
        int i5 = 4;
        if (!z || ((DefaultAudioSink) this.A0F).Apa(c132756Mc) == 0 || (z3 && C116805eG.A01("audio/raw") == null)) {
            if ("audio/raw".equals(str) && ((DefaultAudioSink) this.A0F).Apa(c132756Mc) == 0) {
                return 129;
            }
            InterfaceC56025RuW interfaceC56025RuW = this.A0F;
            if (((DefaultAudioSink) interfaceC56025RuW).Apa(Util.A0I(2, c132756Mc.A06, c132756Mc.A0L)) == 0) {
                return 129;
            }
            ImmutableList immutableListA00 = A00(c132756Mc, interfaceC56025RuW, c6ka, false);
            if (immutableListA00.isEmpty()) {
                return 129;
            }
            if (!z) {
                return 130;
            }
            C116975eZ c116975eZ = (C116975eZ) immutableListA00.get(0);
            boolean zA0A = c116975eZ.A0A(c132756Mc);
            if (zA0A || this.A0s) {
                z2 = true;
                if (zA0A) {
                    i5 = 3;
                } else if (c116975eZ.A0B(c132756Mc)) {
                    i4 = 16;
                }
                int i6 = c116975eZ.A05 ? 64 : 0;
                if (AbstractC116625dy.A02(EnumC116615dx.A1X)) {
                    i6 = 0;
                }
                i = AbstractC116625dy.A02(EnumC116615dx.A1Z) ? 0 : z2 ? 128 : 0;
                i2 = i5 | i4 | 32 | i6;
            } else {
                for (int i7 = 1; i7 < immutableListA00.size(); i7++) {
                    C116975eZ c116975eZ2 = (C116975eZ) immutableListA00.get(i7);
                    if (c116975eZ2.A0A(c132756Mc)) {
                        c116975eZ = c116975eZ2;
                        z2 = false;
                        break;
                    }
                }
                z2 = true;
                if (zA0A) {
                }
                if (c116975eZ.A05) {
                }
                if (AbstractC116625dy.A02(EnumC116615dx.A1X)) {
                }
                if (AbstractC116625dy.A02(EnumC116615dx.A1Z)) {
                }
                i2 = i5 | i4 | 32 | i6;
            }
        } else {
            i = 128;
            i2 = 44;
        }
        return i2 | i;
    }

    @Override // p000X.AbstractC50901Ogf
    public C53583QPp A0l(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ) {
        int i;
        String str;
        int i2;
        if (!AbstractC116625dy.A02(EnumC116615dx.A0O) || this.A0z.A0N) {
            C53583QPp c53583QPpA05 = c116975eZ.A05(c132756Mc, c132756Mc2);
            i = c53583QPpA05.A00;
            if (c132756Mc2.A0E > this.A03) {
                i |= 64;
            }
            if (AbstractC116625dy.A02(EnumC116615dx.A0M) && (c132756Mc.A0B != 0 || c132756Mc.A0C != 0 || c132756Mc2.A0B != 0 || c132756Mc2.A0C != 0)) {
                i |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            }
            str = c116975eZ.A03;
            i2 = i != 0 ? 0 : c53583QPpA05.A01;
        } else {
            str = c116975eZ.A03;
            i2 = 0;
            i = 4;
        }
        return new C53583QPp(c132756Mc, c132756Mc2, str, i2, i);
    }

    @Override // p000X.AbstractC50901Ogf
    public C53583QPp A0m(C6KH c6kh) {
        C132756Mc c132756Mc = c6kh.A00;
        AbstractC116205dI.A01(c132756Mc);
        this.A0A = c132756Mc;
        C53583QPp c53583QPpA0m = super.A0m(c6kh);
        this.A0E.A00(this.A0A, c53583QPpA0m);
        return c53583QPpA0m;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00ec  */
    @Override // p000X.AbstractC50901Ogf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6PI A0n(MediaCrypto mediaCrypto, C132756Mc c132756Mc, C116975eZ c116975eZ, float f) {
        C132756Mc c132756Mc2;
        C132756Mc[] c132756McArr = ((AbstractC50896Oga) this).A09;
        if (c132756McArr == null) {
            AbstractC116205dI.A01(c132756McArr);
            throw C0RU.createAndThrow();
        }
        int iMax = c132756Mc.A0E;
        if (!AbstractC116625dy.A02(EnumC116615dx.A08) && (c132756McArr.length) != 1) {
            for (C132756Mc c132756Mc3 : c132756McArr) {
                if (c116975eZ.A05(c132756Mc, c132756Mc3).A01 != 0) {
                    iMax = Math.max(iMax, c132756Mc3.A0E);
                }
            }
        }
        this.A03 = iMax;
        int i = Util.A00;
        String str = c116975eZ.A01;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        int i2 = c132756Mc.A06;
        mediaFormat.setInteger("channel-count", i2);
        int i3 = c132756Mc.A0L;
        mediaFormat.setInteger("sample-rate", i3);
        C6PG.A02(mediaFormat, c132756Mc.A0c);
        C6PG.A01(mediaFormat, "max-input-size", iMax);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        String str2 = c132756Mc.A0W;
        if (str2 != null && str2.equals("mp4a.40.42")) {
            C6K7 c6k7 = this.A0z;
            if (c6k7.A0G) {
                String strA00 = AbstractC50862Ofx.A00(178);
                int iA00 = c6k7.A09;
                if (c6k7.A0F) {
                    iA00 = C7VB.A00(c6k7.A03, c6k7.A04, c6k7.A05);
                }
                mediaFormat.setInteger(strA00, iA00);
                mediaFormat.setInteger(AbstractC50862Ofx.A00(179), c6k7.A0A);
            }
        }
        if (i <= 28 && "audio/ac4".equals(c132756Mc.A0b)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (this.A0F.Apa(Util.A0I(4, i2, i3)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if ("audio/raw".equals(c116975eZ.A02)) {
            c132756Mc2 = c132756Mc;
            if ("audio/raw".equals(c132756Mc.A0b)) {
                c132756Mc2 = null;
            }
        }
        this.A09 = c132756Mc2;
        return new C6PI(mediaCrypto, mediaFormat, null, c132756Mc, c116975eZ);
    }

    @Override // p000X.AbstractC50901Ogf
    public ArrayList A0p(C132756Mc c132756Mc, C6KA c6ka, boolean z) {
        return C116805eG.A03(c132756Mc, A00(c132756Mc, this.A0F, c6ka, z));
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0r() throws Ot0 {
        try {
            this.A0F.ChW();
        } catch (C155227Mv e) {
            throw A0Z(e.format, e, 5002, e.isRecoverable);
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0u() {
        C132396Ks c132396Ks = this.A0E;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new RunnableC133656Pq(c132396Ks));
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0v() {
        ((DefaultAudioSink) this.A0F).A0F = true;
    }

    @Override // p000X.AbstractC50901Ogf
    public void A0y(MediaFormat mediaFormat, C132756Mc c132756Mc) throws Ot0 {
        int iA05;
        C132756Mc c132756Mc2 = this.A09;
        if (c132756Mc2 != null) {
            c132756Mc = c132756Mc2;
        } else if (super.A0I != null) {
            if ("audio/raw".equals(c132756Mc.A0b)) {
                iA05 = c132756Mc.A0H;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iA05 = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                iA05 = Util.A05(ByteOrder.LITTLE_ENDIAN, mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                iA05 = 2;
            }
            this.A06 = mediaFormat.getInteger("sample-rate") * mediaFormat.getInteger("channel-count");
            C133136No c133136No = new C133136No();
            c133136No.A02("audio/raw");
            c133136No.A0F = iA05;
            c133136No.A04 = mediaFormat.getInteger("channel-count");
            c133136No.A0J = mediaFormat.getInteger("sample-rate");
            if (!AbstractC116625dy.A02(EnumC116615dx.A09)) {
                c133136No.A09 = c132756Mc.A0B;
                c133136No.A0A = c132756Mc.A0C;
            }
            c132756Mc2 = new C132756Mc(c133136No);
            c132756Mc = c132756Mc2;
        }
        try {
            this.A0F.AHY(c132756Mc);
        } catch (C155237Mw e) {
            throw A0Z(e.format, e, 5001, false);
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A13(C6KI c6ki) {
        if (!this.A0B || c6ki.A00(Integer.MIN_VALUE)) {
            return;
        }
        long j = c6ki.A00;
        if (Math.abs(j - this.A07) > 500000) {
            this.A07 = j;
        }
        this.A0B = false;
    }

    @Override // p000X.AbstractC50901Ogf
    public void A14(Exception exc) {
        AbstractC116545dq.A05("MediaCodecAudioRenderer2", "Audio codec error", exc);
        C132396Ks c132396Ks = this.A0E;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new RPV(c132396Ks, exc));
        }
    }

    @Override // p000X.AbstractC50901Ogf
    public void A15(String str, long j) {
        this.A0E.A02(str, j);
    }

    @Override // p000X.AbstractC50901Ogf
    public boolean A18(C132756Mc c132756Mc) {
        return ((DefaultAudioSink) this.A0F).Apa(c132756Mc) != 0;
    }

    @Override // p000X.AbstractC50901Ogf
    public boolean A19(C132756Mc c132756Mc, InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2) throws Ot0 {
        AbstractC116205dI.A01(byteBuffer);
        if (this.A09 != null && (i2 & 2) != 0) {
            AbstractC116205dI.A01(interfaceC56015RuL);
            interfaceC56015RuL.Cmy(i);
            return true;
        }
        if (z) {
            if (interfaceC56015RuL != null) {
                interfaceC56015RuL.Cmy(i);
            }
            ((AbstractC50901Ogf) this).A0E.A0B += i3;
            ((DefaultAudioSink) this.A0F).A0F = true;
            return true;
        }
        if (this.A0J) {
            C132756Mc c132756Mc2 = this.A0A;
            if ((!"audio/raw".equals(c132756Mc2.A0b) || c132756Mc2.A0H == 2) && i2 == 0 && this.A06 > 0 && byteBuffer.limit() - byteBuffer.position() >= 12) {
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit();
                byteBuffer.position(10);
                short s = byteBuffer.getShort();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                int iLimit2 = this.A04 + (byteBuffer.limit() - byteBuffer.position());
                this.A04 = iLimit2;
                int i4 = this.A05 + 1;
                this.A05 = i4;
                long jAbs = this.A08 + Math.abs((int) s);
                this.A08 = jAbs;
                if (iLimit2 >= this.A06 * 2) {
                    this.A0H.A00((int) (jAbs / i4));
                    this.A04 = 0;
                    this.A05 = 0;
                    this.A08 = 0L;
                }
            }
        }
        if (this.A0I && byteBuffer.limit() > byteBuffer.position()) {
            int iPosition2 = byteBuffer.position();
            int iLimit3 = byteBuffer.limit();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLimit3 - iPosition2);
            byteBufferAllocate.put(byteBuffer);
            byteBufferAllocate.flip();
            byteBuffer.position(iPosition2);
            byteBuffer.limit(iLimit3);
            this.A0H.A03(byteBufferAllocate.array(), AbstractC93734aB.A07(j3));
        }
        try {
            if (!this.A0F.BPz(byteBuffer, i3, j3)) {
                return false;
            }
            if (interfaceC56015RuL != null) {
                interfaceC56015RuL.Cmy(i);
            }
            ((AbstractC50901Ogf) this).A0E.A09 += i3;
            return true;
        } catch (C155227Mv e) {
            throw A0Z(c132756Mc, e, 5002, e.isRecoverable);
        } catch (C52310PkP e2) {
            throw A0Z(this.A0A, e2, 5001, e2.isRecoverable);
        }
    }

    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC56110RwA
    public InterfaceC164067lW AyN() {
        return this;
    }

    @Override // p000X.InterfaceC164067lW
    public C6K1 B61() {
        return DefaultAudioSink.A02((DefaultAudioSink) this.A0F).A02;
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
            this.A0F.D6l(((Number) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.A0F.CwM((C132346Kn) obj);
            return;
        }
        if (i == 6) {
            this.A0F.CwW((C132356Ko) obj);
            return;
        }
        switch (i) {
            case 9:
                InterfaceC56025RuW interfaceC56025RuW = this.A0F;
                DefaultAudioSink defaultAudioSink = (DefaultAudioSink) interfaceC56025RuW;
                DefaultAudioSink.A08(DefaultAudioSink.A02(defaultAudioSink).A02, defaultAudioSink, ((Boolean) obj).booleanValue());
                break;
            case 10:
                this.A0F.CwU(AnonymousClass001.A01(obj));
                break;
            case 11:
                this.A00 = (InterfaceC55511Rjc) obj;
                break;
            case 12:
                this.A0F.D3I((AudioDeviceInfo) obj);
                break;
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return this.A0Z && this.A0F.BX2();
    }

    @Override // p000X.AbstractC50901Ogf, p000X.InterfaceC56110RwA
    public boolean BaO() {
        return this.A0F.BRg() || super.BaO();
    }

    @Override // p000X.InterfaceC164067lW
    public void D2u(C6K1 c6k1) {
        this.A0F.D2u(c6k1);
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return "MediaCodecAudioRenderer2";
    }
}

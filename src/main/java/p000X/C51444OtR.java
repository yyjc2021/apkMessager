package p000X;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.OtR */
/* loaded from: classes10.dex */
public class C51444OtR extends AbstractC51448OtV {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C132756Mc A04;
    public boolean A05;
    public final C6K7 A06;
    public final Context A07;
    public final C132396Ks A08;
    public final C6KW A09;
    public final boolean A0A;
    public final boolean A0B;

    public C51444OtR(Context context, Handler handler, InterfaceC164977n4 interfaceC164977n4, InterfaceC56025RuW interfaceC56025RuW, InterfaceC55601RlO interfaceC55601RlO, C6KA c6ka, C6K7 c6k7, C6K2 c6k2, boolean z, boolean z2) {
        super(interfaceC55601RlO, c6ka, 44100.0f, 1, false);
        ((AbstractC51448OtV) this).A00 = context.getApplicationContext();
        ((AbstractC51448OtV) this).A03 = interfaceC56025RuW;
        ((AbstractC51448OtV) this).A02 = new C132396Ks(handler, interfaceC164977n4);
        DefaultAudioSink defaultAudioSink = (DefaultAudioSink) interfaceC56025RuW;
        defaultAudioSink.A08 = new C54261QzF(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = 0L;
        this.A07 = context.getApplicationContext();
        this.A06 = c6k7;
        this.A0A = z;
        this.A0B = z2;
        this.A08 = new C132396Ks(handler, interfaceC164977n4);
        defaultAudioSink.A0C = c6k7.A0D;
        this.A09 = new C6KW(handler, c6k2);
    }

    @Override // p000X.AbstractC51448OtV, p000X.AbstractC51441OtO
    public C53583QPp A0k(C132756Mc c132756Mc, C132756Mc c132756Mc2, C116975eZ c116975eZ) {
        return (!AbstractC116625dy.A02(EnumC116615dx.A0O) || this.A06.A0N) ? super.A0k(c132756Mc, c132756Mc2, c116975eZ) : new C53583QPp(c132756Mc, c132756Mc2, c116975eZ.A03, 0, 4);
    }

    @Override // p000X.AbstractC51448OtV, p000X.AbstractC51441OtO
    public C53583QPp A0l(C6KH c6kh) {
        C132756Mc c132756Mc = c6kh.A00;
        AbstractC116205dI.A01(c132756Mc);
        this.A04 = c132756Mc;
        return super.A0l(c6kh);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0013  */
    @Override // p000X.AbstractC51448OtV, p000X.AbstractC51441OtO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6PI A0m(MediaCrypto mediaCrypto, C132756Mc c132756Mc, C116975eZ c116975eZ, float f) {
        boolean z;
        if ("audio/raw".equals(c116975eZ.A02)) {
            z = "audio/raw".equals(c132756Mc.A0b) ? false : true;
        }
        this.A05 = z;
        return super.A0m(mediaCrypto, c132756Mc, c116975eZ, f);
    }

    @Override // p000X.AbstractC51448OtV, p000X.AbstractC51441OtO
    public void A0u(MediaFormat mediaFormat, C132756Mc c132756Mc) {
        super.A0u(mediaFormat, c132756Mc);
        if (mediaFormat != null) {
            this.A02 = mediaFormat.getInteger("sample-rate") * mediaFormat.getInteger("channel-count");
        }
    }

    @Override // p000X.AbstractC51448OtV, p000X.AbstractC51441OtO
    public boolean A0z(C132756Mc c132756Mc, InterfaceC56015RuL interfaceC56015RuL, ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2) {
        if (byteBuffer != null && ((!this.A05 || (i2 & 2) == 0) && !z)) {
            if (this.A0B) {
                C132756Mc c132756Mc2 = this.A04;
                if ((!"audio/raw".equals(c132756Mc2.A0b) || c132756Mc2.A0H == 2) && i2 == 0 && this.A02 > 0 && byteBuffer.limit() - byteBuffer.position() >= 12) {
                    int iPosition = byteBuffer.position();
                    int iLimit = byteBuffer.limit();
                    byteBuffer.position(10);
                    short s = byteBuffer.getShort();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    int iLimit2 = this.A00 + (byteBuffer.limit() - byteBuffer.position());
                    this.A00 = iLimit2;
                    int i4 = this.A01 + 1;
                    this.A01 = i4;
                    long jAbs = this.A03 + Math.abs((int) s);
                    this.A03 = jAbs;
                    if (iLimit2 >= this.A02 * 2) {
                        this.A09.A00((int) (jAbs / i4));
                        this.A00 = 0;
                        this.A01 = 0;
                        this.A03 = 0L;
                    }
                }
            }
            if (this.A0A && byteBuffer.limit() > byteBuffer.position()) {
                int iPosition2 = byteBuffer.position();
                int iLimit3 = byteBuffer.limit();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLimit3 - iPosition2);
                byteBufferAllocate.put(byteBuffer);
                byteBufferAllocate.flip();
                byteBuffer.position(iPosition2);
                byteBuffer.limit(iLimit3);
                this.A09.A03(byteBufferAllocate.array(), AbstractC93734aB.A07(j3));
            }
        }
        return super.A0z(c132756Mc, interfaceC56015RuL, byteBuffer, i, i2, i3, j, j2, j3, z, z2);
    }

    @Override // p000X.AbstractC51441OtO
    public boolean A10(C116975eZ c116975eZ) {
        if (c116975eZ != null) {
            this.A09.A02(c116975eZ.A03);
        }
        return true;
    }

    @Override // p000X.AbstractC51448OtV
    public MediaFormat A11(C132756Mc c132756Mc, String str, float f, int i) {
        MediaFormat mediaFormatA11 = super.A11(c132756Mc, str, f, i);
        String str2 = c132756Mc.A0W;
        if (str2 != null && str2.equals("mp4a.40.42")) {
            C6K7 c6k7 = this.A06;
            if (c6k7.A0G) {
                int iA00 = c6k7.A09;
                if (c6k7.A0F) {
                    iA00 = C7VB.A00(iA00, c6k7.A04, c6k7.A05);
                }
                mediaFormatA11.setInteger("aac-drc-effect-type", iA00);
                mediaFormatA11.setInteger("aac-target-ref-level", c6k7.A0A);
            }
        }
        return mediaFormatA11;
    }
}

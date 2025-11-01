package p000X;

import android.media.MediaExtractor;
import com.facebook.auth.usersession.FbUserSession;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RWB implements Runnable {
    public static final String __redex_internal_original_name = "VideoResizeOperation$extractDecodeEncodeMuxForVideoWithMultiThread$extractFuture$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ MediaExtractor A04;
    public final /* synthetic */ FbUserSession A05;
    public final /* synthetic */ QLB A06;
    public final /* synthetic */ QOR A07;
    public final /* synthetic */ InterfaceC56013RuJ A08;

    public RWB(MediaExtractor mediaExtractor, FbUserSession fbUserSession, QLB qlb, QOR qor, InterfaceC56013RuJ interfaceC56013RuJ, int i, int i2, long j, long j2) {
        this.A01 = i;
        this.A08 = interfaceC56013RuJ;
        this.A00 = i2;
        this.A06 = qlb;
        this.A05 = fbUserSession;
        this.A04 = mediaExtractor;
        this.A07 = qor;
        this.A03 = j;
        this.A02 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC13400bm.A00(this.A01, 707542752);
        while (!Thread.currentThread().isInterrupted()) {
            InterfaceC56013RuJ interfaceC56013RuJ = this.A08;
            C54538R9z c54538R9zANl = interfaceC56013RuJ.ANl(this.A00);
            if (c54538R9zANl != null) {
                QLB qlb = this.A06;
                MediaExtractor mediaExtractor = this.A04;
                long j = this.A03;
                long j2 = this.A02;
                C28051Cd c28051Cd = QLB.A0I;
                ByteBuffer byteBuffer = c54538R9zANl.getByteBuffer();
                if (byteBuffer == null) {
                    throw AnonymousClass001.A0P("byteBuffer cannot be null");
                }
                int sampleData = mediaExtractor.readSampleData(byteBuffer, 0);
                long sampleTime = mediaExtractor.getSampleTime();
                if (sampleData <= 0 || sampleTime > j2) {
                    c54538R9zANl.A00(0, 0L, 4);
                    interfaceC56013RuJ.CkU(c54538R9zANl);
                    return;
                } else {
                    c54538R9zANl.A00(sampleData, sampleTime - j, mediaExtractor.getSampleFlags());
                    interfaceC56013RuJ.CkU(c54538R9zANl);
                    mediaExtractor.advance();
                    if (qlb.A0H) {
                        qlb.A0H = false;
                    }
                }
            }
        }
    }
}

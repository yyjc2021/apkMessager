package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import java.nio.ByteBuffer;

/* renamed from: X.6PR */
/* loaded from: classes4.dex */
public final class C6PR implements InterfaceC165207nX {
    public InterfaceC165207nX A00;
    public C6KF A01;
    public String A02;

    @Override // p000X.InterfaceC165207nX
    public void AHZ(MediaCrypto mediaCrypto, MediaFormat mediaFormat, Surface surface, Object obj) {
        this.A00.AHZ(mediaCrypto, mediaFormat, surface, obj);
    }

    @Override // p000X.InterfaceC56015RuL
    public int ANk() {
        return this.A00.ANk();
    }

    @Override // p000X.InterfaceC56015RuL
    public int ANq(MediaCodec.BufferInfo bufferInfo) {
        return this.A00.ANq(bufferInfo);
    }

    @Override // p000X.InterfaceC56015RuL
    public ByteBuffer AtC(int i) {
        return this.A00.AtC(i);
    }

    @Override // p000X.InterfaceC56015RuL
    public ByteBuffer B3j(int i) {
        return this.A00.B3j(i);
    }

    @Override // p000X.InterfaceC56015RuL
    public MediaFormat B3l() {
        return this.A00.B3l();
    }

    @Override // p000X.InterfaceC165207nX
    public Pair B58() {
        return this.A00.B58();
    }

    @Override // p000X.InterfaceC165207nX
    public int BKS() {
        return this.A00.BKS();
    }

    @Override // p000X.InterfaceC165207nX
    public boolean Bai(int i) {
        return this.A00.Bai(i);
    }

    @Override // p000X.InterfaceC56015RuL
    public boolean Bl7() {
        return this.A00.Bl7();
    }

    @Override // p000X.InterfaceC56015RuL
    public void CkX(int i, int i2, long j, int i3) {
        this.A00.CkX(i, i2, j, i3);
    }

    @Override // p000X.InterfaceC56015RuL
    public void CkY(C6KJ c6kj, int i, long j) {
        this.A00.CkY(c6kj, i, j);
    }

    @Override // p000X.InterfaceC56015RuL
    public void Cmu(int i, long j) {
        this.A00.Cmu(i, j);
    }

    @Override // p000X.InterfaceC56015RuL
    public void Cmy(int i) {
        this.A00.Cmy(i);
    }

    @Override // p000X.InterfaceC56015RuL
    public void D22(Handler handler, InterfaceC55602RlP interfaceC55602RlP) {
        this.A00.D22(handler, interfaceC55602RlP);
    }

    @Override // p000X.InterfaceC56015RuL
    public void D2P(Surface surface) {
        this.A00.D2P(surface);
    }

    @Override // p000X.InterfaceC56015RuL
    public void D2W(Bundle bundle) {
        this.A00.D2W(bundle);
    }

    @Override // p000X.InterfaceC56015RuL
    public void D6W(int i) {
        this.A00.D6W(i);
    }

    @Override // p000X.InterfaceC56015RuL
    public void flush() {
        this.A00.flush();
    }

    @Override // p000X.InterfaceC56015RuL
    public void release() {
        C6KF c6kf = this.A01;
        InterfaceC165207nX interfaceC165207nX = this.A00;
        String str = this.A02;
        C118085gw c118085gw = C118085gw.A06;
        boolean z = c6kf.A02;
        c118085gw.A02(interfaceC165207nX, c6kf.A00.A00, c6kf.A01, C0RG.A01, str, z);
    }

    @Override // p000X.InterfaceC165207nX
    public void reset() {
        this.A00.reset();
    }

    @Override // p000X.InterfaceC165207nX
    public void start() {
        this.A00.start();
    }

    @Override // p000X.InterfaceC165207nX
    public void stop() {
        this.A00.stop();
    }
}

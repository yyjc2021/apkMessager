package p000X;

import android.media.MediaFormat;

/* loaded from: classes10.dex */
public final class RBI implements InterfaceC55996Rty {
    public int A00;
    public C38F A01;
    public InterfaceC55996Rty A02;
    public int A03;
    public boolean A04;

    @Override // p000X.InterfaceC55996Rty
    public void AHW(String str) {
        this.A02.AHW(AbstractC44811L6q.A0e(this.A01));
    }

    @Override // p000X.InterfaceC55996Rty
    public String B1T() {
        return this.A02.B1T();
    }

    @Override // p000X.InterfaceC55996Rty
    public boolean BbR() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55996Rty
    public void CwS(MediaFormat mediaFormat) {
        this.A02.CwS(mediaFormat);
        this.A01.A01();
    }

    @Override // p000X.InterfaceC55996Rty
    public void D2I(int i) {
        this.A02.D2I(i);
        this.A01.A01();
    }

    @Override // p000X.InterfaceC55996Rty
    public void D6N(MediaFormat mediaFormat) {
        this.A02.D6N(mediaFormat);
        this.A01.A01();
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMC(InterfaceC55876RrV interfaceC55876RrV) {
        this.A02.DMC(interfaceC55876RrV);
        if (this.A03 % this.A00 == 0) {
            this.A01.A01();
        }
        this.A03++;
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMh(InterfaceC55876RrV interfaceC55876RrV) {
        C24750yX.A0G(interfaceC55876RrV, 0);
        this.A02.DMh(interfaceC55876RrV);
        if (this.A03 % this.A00 == 0) {
            this.A01.A01();
        }
        this.A03++;
    }

    @Override // p000X.InterfaceC55996Rty
    public void start() {
        this.A02.start();
        this.A04 = true;
    }

    @Override // p000X.InterfaceC55996Rty
    public void stop() {
        this.A02.stop();
        this.A04 = false;
        this.A01.A00();
    }
}

package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.RAg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54545RAg implements InterfaceC55979Rtf {
    @Override // p000X.InterfaceC55979Rtf
    public AHU B9Y() {
        return null;
    }

    @Override // p000X.InterfaceC55979Rtf
    public void Cj9(ByteBuffer byteBuffer) {
    }

    @Override // p000X.InterfaceC55979Rtf
    public synchronized boolean DAt() {
        notify();
        return true;
    }

    @Override // p000X.InterfaceC55979Rtf
    public void DAu(Throwable th) {
    }

    @Override // p000X.InterfaceC55979Rtf
    public synchronized void DLJ() {
        wait();
    }

    @Override // p000X.InterfaceC55979Rtf
    public void cancel() {
    }

    @Override // p000X.InterfaceC55979Rtf
    public void flush() {
    }

    @Override // p000X.InterfaceC55979Rtf
    public void release() {
    }
}

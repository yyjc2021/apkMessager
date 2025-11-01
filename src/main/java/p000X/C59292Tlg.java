package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Tlg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59292Tlg implements InterfaceC78003jp {
    public U8W A00;
    public C30421Nt A01;
    public AtomicReference A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.InterfaceC78003jp
    public void AGf() {
        if (this.A03) {
            throw AnonymousClass001.A0T("Cannot close store in a reducer");
        }
        this.A04 = true;
    }

    @Override // p000X.InterfaceC78003jp, p000X.U8U
    public void AOu(Object obj) {
        if (this.A04) {
            return;
        }
        if (this.A03) {
            throw AnonymousClass001.A0T("Cannot dispatch in a reducer");
        }
        try {
            this.A03 = true;
            AtomicReference atomicReference = this.A02;
            atomicReference.set(this.A00.Clm(atomicReference.get(), obj));
            this.A03 = false;
            this.A01.A00();
        } catch (Throwable th) {
            this.A03 = false;
            throw th;
        }
    }

    @Override // p000X.InterfaceC78003jp
    public Object BDG() {
        return null;
    }

    @Override // p000X.InterfaceC78003jp
    public Object getState() {
        return this.A02.get();
    }
}

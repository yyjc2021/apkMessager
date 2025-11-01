package p000X;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.3bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74613bT extends WeakReference implements InterfaceC89394Ex {
    public AnonymousClass441 A00;

    @Override // p000X.InterfaceC89394Ex
    public InterfaceC89394Ex AId(AnonymousClass441 queue, Object value, ReferenceQueue entry) {
        C74613bT c74613bT = new C74613bT(value, entry);
        c74613bT.A00 = queue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c74613bT;
    }

    @Override // p000X.InterfaceC89394Ex
    public AnonymousClass441 AmT() {
        return this.A00;
    }

    @Override // p000X.InterfaceC89394Ex
    public int BOZ() {
        return 1;
    }

    @Override // p000X.InterfaceC89394Ex
    public boolean BV1() {
        return true;
    }

    @Override // p000X.InterfaceC89394Ex
    public boolean BYo() {
        return false;
    }

    @Override // p000X.InterfaceC89394Ex
    public void BmX(Object newValue) {
    }

    @Override // p000X.InterfaceC89394Ex
    public Object DLH() {
        return get();
    }
}

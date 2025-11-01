package p000X;

import java.util.Iterator;

/* renamed from: X.Rzs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56300Rzs implements InterfaceC60207UDm {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final UAb A03;
    public final Iterator A04;
    public volatile boolean A05;

    public C56300Rzs(UAb uAb, Iterator it) {
        this.A03 = uAb;
        this.A04 = it;
    }

    @Override // p000X.UAO
    public final void Bn4(Object obj) {
        throw AnonymousClass001.A0q(AbstractC44809L6o.A00(94));
    }

    @Override // p000X.InterfaceC60208UDn
    public int CrM() {
        this.A02 = true;
        return 1;
    }

    @Override // p000X.UAO
    public void clear() {
        this.A01 = true;
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        this.A05 = true;
    }

    @Override // p000X.UAO
    public Object poll() {
        Object next = null;
        if (!this.A01) {
            if (!this.A00) {
                this.A00 = true;
            } else if (!this.A04.hasNext()) {
                this.A01 = true;
            }
            next = this.A04.next();
            if (next == null) {
                throw AnonymousClass001.A0R("The iterator returned a null value");
            }
        }
        return next;
    }

    public C56300Rzs() {
    }
}

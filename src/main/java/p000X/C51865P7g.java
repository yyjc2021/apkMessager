package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.P7g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51865P7g extends AbstractC51866P7h {
    public static final long serialVersionUID = 1;

    public C51865P7g(Class cls) {
        this._scope = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4XP
    public C4XP A00(Class cls) {
        if (cls == this._scope) {
            return this;
        }
        C51865P7g c51865P7g = new C51865P7g();
        c51865P7g._scope = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51865P7g;
    }

    @Override // p000X.C4XP
    public Object A01(Object obj) {
        throw AnonymousClass001.A0p();
    }
}

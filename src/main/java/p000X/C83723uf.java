package p000X;

import java.io.Serializable;

/* renamed from: X.3uf */
/* loaded from: classes3.dex */
public final class C83723uf implements InterfaceC89324Ep, Serializable {
    public static final long serialVersionUID = 1;
    public final EnumC83733ug _access;
    public final Object _nullValue;
    public static final C83723uf A01 = new C83723uf(null);
    public static final C83723uf A00 = new C83723uf(null);

    public C83723uf(Object obj) {
        this._nullValue = obj;
        this._access = obj == null ? EnumC83733ug.ALWAYS_NULL : EnumC83733ug.CONSTANT;
    }

    @Override // p000X.InterfaceC89324Ep
    public /* synthetic */ Object AWl(C4MV c4mv) {
        return this._nullValue;
    }

    @Override // p000X.InterfaceC89324Ep
    public Object B2d(C4MV c4mv) {
        return this._nullValue;
    }
}

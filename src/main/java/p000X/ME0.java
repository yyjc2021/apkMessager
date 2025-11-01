package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ME0 extends ME2 implements C4IN {
    public C1CI A00;
    public C0M4 A01;
    public C4IN A02;
    public AnonymousClass469 A03;

    public ME0() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.A02;
    }

    @Override // p000X.C4IN
    public Object BLi(Object key) {
        return this.A02.BLi(key);
    }

    @Override // p000X.C4IN
    public void Clq(Object key) {
        this.A02.Clq(key);
    }

    @Override // p000X.C4IN, com.google.common.base.Function
    public Object apply(Object key) {
        return this.A02.apply(key);
    }

    @Override // p000X.C4IN
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        this.A00.A09("Calling this method may trigger synchronous loading, so it should not be done on UI thread");
        return this.A02.get(obj);
    }

    @Override // p000X.C4IG
    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("Cached(%s)", this.A01);
    }
}

package p000X;

import com.facebook.user.model.User;

/* renamed from: X.Gvg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35605Gvg implements E8N {

    /* renamed from: $t */
    public final int f1936$t;
    public final Object A00;
    public final Object A01;

    public C35605Gvg(Object obj, Object obj2, int i) {
        this.f1936$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.E8N
    public final void C17(boolean z) {
        if (this.f1936$t == 0) {
            if (z) {
                ((GLK) this.A01).A02((C31761EsB) this.A00);
            }
        } else if (z) {
            EVV evv = (EVV) this.A01;
            C32947Ffn c32947Ffn = evv.A01;
            if (c32947Ffn == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            c32947Ffn.A00((User) this.A00);
            evv.A1X();
        }
    }
}

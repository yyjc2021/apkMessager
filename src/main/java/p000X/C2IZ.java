package p000X;

import android.view.View;

/* renamed from: X.2IZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2IZ implements AnonymousClass488 {
    @Override // p000X.AnonymousClass488
    public float AVu(C2I1 c2i1) {
        C24750yX.A0G(c2i1, 0);
        C42051so c42051so = c2i1.A03;
        if (c42051so == null || (c42051so.A0H & 1048576) == 0) {
            return 1.0f;
        }
        return c42051so.A00;
    }

    @Override // p000X.AnonymousClass488
    public float AVv(Object obj) {
        C24750yX.A0G(obj, 0);
        if (obj instanceof View) {
            return ((View) obj).getAlpha();
        }
        throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Tried to get alpha of unsupported mount content: ", AnonymousClass001.A0k()));
    }

    @Override // p000X.AnonymousClass488
    public void Crq(Object obj) {
        C24750yX.A0G(obj, 0);
        Cvl(obj, 1.0f);
    }

    @Override // p000X.AnonymousClass488
    public void Cvl(Object obj, float f) {
        C24750yX.A0G(obj, 0);
        if (!(obj instanceof View)) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Setting alpha on unsupported mount content: ", AnonymousClass001.A0k()));
        }
        ((View) obj).setAlpha(f);
    }

    @Override // p000X.AnonymousClass488
    public String getName() {
        return "alpha";
    }
}

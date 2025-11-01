package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;

/* renamed from: X.4an */
/* loaded from: classes4.dex */
public final class C94094an extends AbstractC88894Cm {
    public C94084am A00;
    public C41681s6 A01;

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    public /* bridge */ /* synthetic */ C1GB A2N() {
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A00;
    }

    public void A2O(float f) {
        this.A00.A05 = this.A02.A02(f);
    }

    public void A2P(int i) {
        this.A00.A00 = this.A02.A08(i, 0);
    }

    public void A2Q(int i) {
        this.A00.A05 = this.A02.A05(i);
    }

    public void A2R(C7QV c7qv) {
        C94084am c94084am = this.A00;
        List listA0t = c94084am.A0I;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c94084am.A0I = listA0t;
        }
        listA0t.add(c7qv);
    }
}

package p000X;

import com.facebook.inspiration.model.InspirationVideoTemplateTransitionContext;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QYd */
/* loaded from: classes10.dex */
public final class C53702QYd {
    public PhA A00;
    public Integer A01;
    public Integer A02;
    public Set A03;

    public C53702QYd(InspirationVideoTemplateTransitionContext inspirationVideoTemplateTransitionContext) {
        this.A03 = AnonymousClass001.A0x();
        this.A01 = inspirationVideoTemplateTransitionContext.A01;
        this.A02 = inspirationVideoTemplateTransitionContext.A02;
        this.A00 = inspirationVideoTemplateTransitionContext.A00;
        this.A03 = C18N.A0y(inspirationVideoTemplateTransitionContext.A03);
    }

    public void A00(PhA phA) {
        this.A00 = phA;
        C2N6.A07(phA, "transitionType");
        if (this.A03.contains("transitionType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A03);
        this.A03 = hashSetA0y;
        hashSetA0y.add("transitionType");
    }

    public C53702QYd() {
        this.A03 = AnonymousClass001.A0x();
        Integer numA10 = AbstractC93734aB.A10();
        this.A01 = numA10;
        this.A02 = numA10;
    }
}

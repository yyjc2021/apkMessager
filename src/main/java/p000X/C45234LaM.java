package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.ComponentHost;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.LaM */
/* loaded from: classes9.dex */
public final class C45234LaM extends AbstractC48709NLw {
    public ViewGroup A00;
    public HashMap A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.NLw] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.LaL, X.NLw, java.lang.Object] */
    private final AbstractC48709NLw A00(AbstractC48709NLw abstractC48709NLw, ComponentHost componentHost, C68653Ch c68653Ch) {
        List list;
        AbstractC48709NLw abstractC48709NLwA00 = abstractC48709NLw;
        if (c68653Ch != null && (list = c68653Ch.A03) != null && !list.isEmpty()) {
            AbstractC48709NLw abstractC48709NLw2 = (AbstractC48709NLw) this.A01.get(AbstractC12100Xa.A0U(list));
            if (abstractC48709NLw2 != null) {
                return abstractC48709NLw2;
            }
            abstractC48709NLwA00 = A00(abstractC48709NLw, componentHost, c68653Ch.A02);
            for (int iA05 = AnonymousClass001.A05(list); -1 < iA05; iA05--) {
                Object obj = list.get(iA05);
                HashMap map = this.A01;
                ?? c45233LaL = (AbstractC48709NLw) map.get(obj);
                if (c45233LaL == 0) {
                    C48664NFn c48664NFn = super.A01;
                    C24750yX.A0G(obj, 4);
                    c45233LaL = new C45233LaL(componentHost, abstractC48709NLwA00, c48664NFn, C0RG.A01, obj);
                    c45233LaL.A00 = componentHost;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC48709NLwA00.A04.add(c45233LaL);
                    map.put(obj, c45233LaL);
                }
                abstractC48709NLwA00 = c45233LaL;
            }
        }
        return abstractC48709NLwA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0085  */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.NLw] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C45234LaM c45234LaM, ComponentHost componentHost) {
        C45235LaN c45235LaN;
        C45235LaN c45235LaN2;
        C24750yX.A0G(componentHost, 0);
        int iA0R = componentHost.A0R();
        for (int i = 0; i < iA0R; i++) {
            Object obj = componentHost.A0S(i).A04;
            if (obj instanceof ComponentHost) {
                A01(c45234LaM, (ComponentHost) obj);
            } else {
                C68653Ch c68653Ch = C49912Hs.A00(componentHost.A0S(i).A01.A08).A05;
                if (c68653Ch != null) {
                    AbstractC48709NLw abstractC48709NLwA00 = c45234LaM.A00(c45234LaM, componentHost, c68653Ch);
                    if (obj instanceof View) {
                        ?? A01 = ((AbstractC48709NLw) c45234LaM).A01.A01((View) obj, componentHost, abstractC48709NLwA00, C0RG.A01);
                        c45235LaN2 = A01;
                        if (A01 != 0) {
                            int i2 = c68653Ch.A00;
                            ((AbstractC48709NLw) c45235LaN2).A00 = i2 == 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? "BORDER" : "HOST" : "FOREGROUND" : "BACKGROUND" : "CONTENT";
                            abstractC48709NLwA00.A04.add(c45235LaN2);
                        }
                    } else if (obj instanceof Drawable) {
                        C48664NFn c48664NFn = ((AbstractC48709NLw) c45234LaM).A01;
                        Drawable drawable = (Drawable) obj;
                        Integer num = C0RG.A01;
                        if (c48664NFn instanceof C45238LaS) {
                            AbstractC93764aE.A0j(0, abstractC48709NLwA00, drawable, num);
                            C45232LaK c45232LaK = new C45232LaK(componentHost, abstractC48709NLwA00, c48664NFn, num, drawable);
                            ((C45235LaN) c45232LaK).A01 = abstractC48709NLwA00;
                            ((C45235LaN) c45232LaK).A00 = componentHost;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c45232LaK.A01 = abstractC48709NLwA00;
                            c45232LaK.A00 = componentHost;
                            c45235LaN = c45232LaK;
                        } else {
                            AbstractC93764aE.A0j(0, abstractC48709NLwA00, drawable, num);
                            C45235LaN c45235LaN3 = new C45235LaN(componentHost, abstractC48709NLwA00, c48664NFn, num, drawable);
                            c45235LaN3.A01 = abstractC48709NLwA00;
                            c45235LaN3.A00 = componentHost;
                            c45235LaN = c45235LaN3;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c45235LaN2 = c45235LaN;
                        int i22 = c68653Ch.A00;
                        ((AbstractC48709NLw) c45235LaN2).A00 = i22 == 0 ? i22 != 1 ? i22 != 2 ? i22 != 3 ? "BORDER" : "HOST" : "FOREGROUND" : "BACKGROUND" : "CONTENT";
                        abstractC48709NLwA00.A04.add(c45235LaN2);
                    }
                }
            }
        }
    }
}

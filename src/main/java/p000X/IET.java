package p000X;

import java.util.concurrent.CopyOnWriteArraySet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IET extends AbstractC878046y {
    public static final JYG A00(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 1);
        JYG jyg = new JYG();
        jyg.A02 = AbstractC29061Hl.A02(anonymousClass473, 66476);
        jyg.A03 = AbstractC29061Hl.A02(anonymousClass473, 66477);
        jyg.A06 = new CopyOnWriteArraySet();
        jyg.A05 = new C38814IaT(jyg, 1);
        jyg.A04 = new C38813IaS(jyg, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jyg;
    }
}

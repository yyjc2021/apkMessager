package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.3je, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC77903je {
    public static final void A00(int i, String str) {
        FbInjector.A00();
        C0NX c0nx = (C0NX) AbstractC272018e.A05(66216);
        C4BJ c4bj = (C4BJ) C272118f.A01(66262);
        ViewerContext viewerContextAx1 = c4bj.Ax1();
        String str2 = viewerContextAx1 != ViewerContext.A01 ? viewerContextAx1.mUserId : StrictModeDI.empty;
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(" isLoggedIn: ");
        sbA0n.append(c4bj.BYw());
        c0nx.ACl(C18P.A0n(" AuthDataStoreVC userId: ", str2, sbA0n), i).report();
    }

    public static final void A01(String str, int i, String str2, String str3) {
        C24750yX.A0G(str3, 3);
        AbstractC056702i.A00();
        if (str == null || str2 == null || str.equals(str2) || !C1CO.A06().Ac4(18302118369176756L)) {
            return;
        }
        A00(i, AbstractC10760Rg.A12(str3, "InjectedUserId: ", str, " PropagatedUserId: ", str2));
    }
}

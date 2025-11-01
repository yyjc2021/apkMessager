package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGC implements Callable {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C85413yO A01;
    public final /* synthetic */ String A02;

    public HGC(FbUserSession fbUserSession, C85413yO c85413yO, String str) {
        this.A01 = c85413yO;
        this.A00 = fbUserSession;
        this.A02 = str;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        boolean z;
        C58462jc c58462jc;
        C58462jc c58462jcA16;
        C58462jc c58462jcA0z;
        ImmutableList immutableListA1K;
        C85413yO c85413yO = this.A01;
        String str = c85413yO.A04;
        if (str != null && !str.equals(C85413yO.A01())) {
            c85413yO.A03 = null;
            return null;
        }
        try {
            FbUserSession fbUserSession = this.A00;
            C1080455k c1080455k = (C1080455k) C1C7.A04(fbUserSession, 49615);
            String str2 = this.A02;
            C1080155h c1080155h = c1080455k.A02;
            EnumC1080255i enumC1080255i = EnumC1080255i.A04;
            if (c1080155h.A02(enumC1080255i)) {
                str2 = "FORCED_SERVER_FETCH";
            }
            if (str2.equals("FORCED_SERVER_FETCH")) {
                z = false;
            } else {
                if (!str2.equals("USE_CACHE_IF_NOT_STALE")) {
                    throw C18O.A0W("invalid fetch type ", str2);
                }
                z = true;
            }
            FbUserSession fbUserSessionA06 = c1080455k.A01;
            ViewerContext viewerContextA01 = C1CL.A01(fbUserSessionA06);
            if (C1CL.A02(fbUserSessionA06).mIsPageContext) {
                fbUserSessionA06 = C18O.A0C().A06(viewerContextA01);
            }
            C84793wt c84793wtA00 = C84793wt.A00(C64352vo.A00(69));
            c84793wtA00.A0C(C2AO.A00());
            c84793wtA00.A00 = viewerContextA01;
            if (z) {
                c84793wtA00.A0B(C2AO.A00());
            }
            AbstractC93734aB.A1N(c84793wtA00, 367103207806489L);
            C1OB c1obA02 = C1O9.A02(fbUserSessionA06);
            AbstractC93734aB.A1N(c84793wtA00, 367103207806489L);
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) AbstractC100424mS.A01(C1080655m.class, c1obA02.A06(c84793wtA00));
            if (abstractC1519679d == null) {
                c58462jc = null;
            } else {
                if (!z) {
                    c1080455k.A02.A03(enumC1080255i, C18N.A0g());
                }
                c58462jc = (C58462jc) abstractC1519679d.A03;
            }
            synchronized (c85413yO) {
                C85413yO.A02(c58462jc, c85413yO);
                c85413yO.A00 = C18P.A0D(c85413yO.A07);
                c85413yO.A03 = null;
                c85413yO.A05 = false;
                c85413yO.A06.Cus("com.facebook.orca.ACTION_ADMINED_PAGES_UPDATED");
                C85413yO.A03(c85413yO);
                C0M4 c0m4 = c85413yO.A0B;
                ((C1080755n) c0m4.get()).A04();
                C58462jc c58462jc2 = c85413yO.A02;
                if (c58462jc2 != null && (c58462jcA16 = c58462jc2.A16()) != null && (c58462jcA0z = c58462jcA16.A0z()) != null && (immutableListA1K = c58462jcA0z.A1K(-64262029, 1252421754)) != null) {
                    C4GG it = immutableListA1K.iterator();
                    while (it.hasNext()) {
                        C58462jc c58462jcA0S = ECF.A0S(it);
                        ((C1080755n) c0m4.get()).A05(fbUserSession, c58462jcA0S.A0m(), c58462jcA0S.getIntValue(-1305806265));
                    }
                }
            }
        } catch (C1080655m e) {
            synchronized (c85413yO) {
                c85413yO.A03 = null;
                C18N.A0I(c85413yO.A08).DBI("AdminedPagesDataStore", AbstractC10760Rg.A1C("Fetch Admined Pages Error. ", e));
            }
        }
        return c85413yO.A02;
    }
}

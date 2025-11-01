package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;

/* renamed from: X.29p */
/* loaded from: classes2.dex */
public final class C480529p extends C1H4 {
    public final FbUserSession A00;
    public final C480429o A01;

    public C480529p(FbUserSession fbUserSession, C480429o c480429o) {
        this.A01 = c480429o;
        this.A00 = fbUserSession;
    }

    public static final void A05(C480529p c480529p, long j) {
        C480429o c480429o = c480529p.A01;
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(ThreadKey.A0K(j, Long.parseLong(((FbUserSessionImpl) c480529p.A00).A00)));
        c141006ie.A02(EnumC28021Bz.A27);
        final ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
        if (c480429o.A03 || c480429o.A00.A00()) {
            return;
        }
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            c22367AkTA0G.A0F(C41681s6.A00(c480429o.A01), c480429o.A02.A00, threadViewParams.A0E.toString());
            return;
        }
        final C34871er c34871er = c480429o.A02.A02.A00;
        CallerContext callerContext = C34871er.A1R;
        C273418w.A07(c34871er.A0o).A04(new Runnable() { // from class: X.3Y0
            public static final String __redex_internal_original_name = "InboxFragment$searchBarFactory$2$1$launchThreadView$1";

            @Override // java.lang.Runnable
            public final void run() {
                C34871er c34871er2 = c34871er;
                CallerContext callerContext2 = C34871er.A1R;
                c34871er2.A0M.Cg8(threadViewParams);
            }
        });
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
        C273418w c273418wA00 = C273318u.A00(69308);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        if ((!c34781ei.A0p() || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052367144021L) || C34781ei.A0O() || C34781ei.A0N() || c34781ei.A0n()) && !c34781ei.A0n()) {
            return new C479929i();
        }
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 68231);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A01, "android.widget.Button", 0)), new C61692qy(C0RG.A0u, true, 2)), new C61692qy(C0RG.A1G, new C61972rR(1, c34781ei, this, c273418wA02, c273418wA00), 2)), new C50192Ix(C0RG.A00, new C61972rR(2, c34781ei, this, c273418wA02, c273418wA00)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C41681s6 c41681s62 = c2h4.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        Context context = c41681s62.A0C;
        C24750yX.A0C(context);
        c49312FhA05.A2S(c50202Iy.A04(context, fbUserSession, C2J0.A0B));
        Resources resources = context.getResources();
        c49312FhA05.A1J((int) resources.getDimension(C01882._name_removed__res_0x7f190014));
        c49312FhA05.A19((int) resources.getDimension(C01882._name_removed__res_0x7f190014));
        c49312FhA05.A17(2132018304);
        c2h4.A00(c49312FhA05.A2N());
        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}

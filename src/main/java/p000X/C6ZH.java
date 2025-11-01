package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.widget.CustomFrameLayout;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6ZH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ZH {
    public static final C6ZI A04 = new C6ZI(null, C134346Si.A04, null);
    public C6ZI A00 = A04;
    public C6ZG A01;
    public final ViewGroup A02;
    public final Set A03;

    public C6ZH(ViewGroup viewGroup, C6ZG c6zg) {
        Set setA0B = AbstractC272018e.A0B(viewGroup.getContext(), 99);
        this.A02 = viewGroup;
        this.A03 = setA0B;
        this.A01 = c6zg;
    }

    public static C6ZI A00(FbUserSession fbUserSession, C181728gv c181728gv, C6ZI c6zi, C6ZH c6zh, C134346Si c134346Si, C181718gu c181718gu) throws Resources.NotFoundException {
        c6zi.A03.equals(c134346Si);
        ViewGroup viewGroup = c6zh.A02;
        C273418w.A0G(c181728gv.A04);
        FbUserSession fbUserSessionA05 = C273418w.A05(c181728gv.A03);
        C24750yX.A0G(fbUserSessionA05, 0);
        Context context = viewGroup.getContext();
        C41681s6 c41681s6 = new C41681s6(context);
        MigColorScheme migColorSchemeA00 = c181718gu.A06;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        C24750yX.A0G(migColorSchemeA00, 2);
        C154647Kb c154647Kb = new C154647Kb();
        c154647Kb.A00 = fbUserSessionA05;
        c154647Kb.A01 = migColorSchemeA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA04 = LithoView.A04(c41681s6, ComponentTree.A01(c154647Kb, c41681s6).A00());
        CustomFrameLayout customFrameLayout = new CustomFrameLayout(context);
        customFrameLayout.addView(lithoViewA04, 0);
        customFrameLayout.addView(new LithoView(c41681s6), 1);
        if (viewGroup.getChildCount() > 0) {
            AbstractC79713n7.A00(viewGroup.getChildAt(0), customFrameLayout);
        } else {
            viewGroup.addView(customFrameLayout);
        }
        viewGroup.setVisibility(0);
        C6ZG c6zg = c6zh.A01;
        C18O.A1L(fbUserSession, 0, c6zg);
        String strA15 = AbstractC93734aB.A15(c181718gu.A03);
        ((C22991Av2) C273418w.A0D(c181728gv.A05)).A00(fbUserSession, new ABU(customFrameLayout, fbUserSession, c181728gv, c181718gu, c6zg, strA15), strA15, c181718gu.A07);
        return new C6ZI(customFrameLayout, c134346Si, c181718gu);
    }
}

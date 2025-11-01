package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.views.common.QuicksilverShareMenuDialogFragment;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Nyi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49779Nyi implements EB9 {
    public final /* synthetic */ QuicksilverActivity A00;

    public C49779Nyi(QuicksilverActivity quicksilverActivity) {
        this.A00 = quicksilverActivity;
    }

    @Override // p000X.EB9
    public void BpP() {
        QuicksilverActivity.A1J(this.A00);
    }

    @Override // p000X.EB9
    public void Bvx() {
        QuicksilverActivity quicksilverActivity = this.A00;
        AbstractC44810L6p.A0Q(quicksilverActivity.A07).A0M(false);
        QuicksilverActivity.A1H(quicksilverActivity);
    }

    @Override // p000X.EB9
    public void BwL() {
        QuicksilverActivity quicksilverActivity = this.A00;
        if (quicksilverActivity.A0C != null) {
            C18O.A0C().A03(quicksilverActivity);
            LT8 lt8 = quicksilverActivity.A0C;
            C273418w.A0G(lt8.A0y);
            if (NPR.A01()) {
                lt8.A1b("community_hud", null, "NT Community Hud Dialog", null, null);
                return;
            }
            AbstractC44811L6q.A1M(lt8);
            try {
                FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC165617oR.A0l(lt8, 65552));
                C46938MXc c46938MXc = lt8.A0J;
                if (c46938MXc == null) {
                    C24750yX.A0O("ntViewQueryHelper");
                    throw C0RU.createAndThrow();
                }
                JSONObject jSONObjectA00 = c46938MXc.A00("community_hud", "communityHudPromiseId", null);
                C40294J8p c40294J8p = lt8.A0N;
                if (c40294J8p != null) {
                    c40294J8p.A01(fbUserSessionA0A, lt8.A0I, new NzF(lt8, 4), LT8.A01(lt8), "community_hud", jSONObjectA00.toString(), null);
                }
                lt8.A1Z(MI0.A04);
            } catch (JSONException e) {
                AbstractC44811L6q.A1N(lt8);
                NP2 np2 = lt8.A08;
                if (np2 != null) {
                    NP2.A04(np2, "Error rendering NT Community Hud Dialog", e);
                }
            }
        }
    }

    @Override // p000X.EB9
    public void ByL() {
        QuicksilverActivity quicksilverActivity = this.A00;
        QuicksilverActivity.A1M(quicksilverActivity);
        QuicksilverActivity.A1N(quicksilverActivity, AnonymousClass001.A0K());
    }

    @Override // p000X.EB9
    public void CA6() {
        LT8 lt8 = this.A00.A0C;
        if (lt8 != null) {
            C273418w.A0G(lt8.A0y);
            if (NPR.A01()) {
                lt8.A1b("friend_finder", null, "NT Player Invite Dialog", null, null);
                return;
            }
            AbstractC44811L6q.A1M(lt8);
            try {
                FbUserSession fbUserSessionA0B = AbstractC44813L6s.A0B(lt8);
                C46938MXc c46938MXc = lt8.A0J;
                if (c46938MXc == null) {
                    C24750yX.A0O("ntViewQueryHelper");
                    throw C0RU.createAndThrow();
                }
                JSONObject jSONObjectA00 = c46938MXc.A00("friend_finder", null, null);
                C40294J8p c40294J8p = lt8.A0N;
                if (c40294J8p != null) {
                    c40294J8p.A01(fbUserSessionA0B, lt8.A0I, new NzF(lt8, 6), LT8.A01(lt8), "friend_finder", jSONObjectA00.toString(), null);
                }
            } catch (JSONException e) {
                AbstractC44811L6q.A1N(lt8);
                NP2 np2 = lt8.A08;
                if (np2 != null) {
                    NP2.A04(np2, "Error rendering NT Player Invite Dialog", e);
                }
            }
        }
    }

    @Override // p000X.EB9
    public void CFX() {
        this.A00.A0K = !r1.A0K;
    }

    @Override // p000X.EB9
    public void CNl() {
        QuicksilverActivity quicksilverActivity = this.A00;
        AbstractC44810L6p.A0Q(quicksilverActivity.A07).A0M(true);
        QuicksilverActivity.A1K(quicksilverActivity);
    }

    @Override // p000X.EB9
    public void CNm() {
        QuicksilverActivity quicksilverActivity = this.A00;
        AbstractC44810L6p.A0Q(quicksilverActivity.A07).A0M(true);
        QuicksilverActivity.A1L(quicksilverActivity);
    }

    @Override // p000X.EB9
    public void CNn() {
        QuicksilverActivity quicksilverActivity = this.A00;
        boolean zA3G = quicksilverActivity.A3G();
        NP2 np2A0Q = AbstractC44810L6p.A0Q(quicksilverActivity.A07);
        if (zA3G) {
            np2A0Q.A0M(true);
            QuicksilverActivity.A1K(quicksilverActivity);
        } else {
            np2A0Q.A0M(false);
            QuicksilverActivity.A1H(quicksilverActivity);
        }
    }

    @Override // p000X.EB9
    public void CQp() {
        QuicksilverActivity quicksilverActivity = this.A00;
        if (quicksilverActivity.A0F == null || !quicksilverActivity.A3G()) {
            return;
        }
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(quicksilverActivity);
        C37780HxL c37780HxL = quicksilverActivity.A0F;
        c0a7A0F.A0J(c37780HxL);
        c0a7A0F.A0I(c37780HxL);
        c0a7A0F.A06();
    }

    @Override // p000X.EB9
    public void CRm(InterfaceC50472OUj interfaceC50472OUj) {
        C48215Mw4 c48215Mw4;
        InterfaceC50565OYz interfaceC50565OYz;
        QuicksilverActivity quicksilverActivity = this.A00;
        NH0 nh0 = quicksilverActivity.A0E;
        C48215Mw4 c48215Mw42 = nh0.A09;
        if (c48215Mw42 != null && !c48215Mw42.A0u && quicksilverActivity.A0I) {
            LT8 lt8 = quicksilverActivity.A0C;
            if (lt8 != null && (interfaceC50565OYz = lt8.A0L) != null) {
                interfaceC50565OYz.CvA(MJD.A0K);
            }
        } else if (C0RG.A01.equals(nh0.A0E) || quicksilverActivity.A0C == null) {
            if (quicksilverActivity.A0C != null) {
                quicksilverActivity.A04.get();
                View viewA2e = quicksilverActivity.A2e(R.id._name_removed__res_0x7f0b13ab);
                C24750yX.A0G(viewA2e, 0);
                viewA2e.animate().cancel();
                viewA2e.setAlpha(0.0f);
                viewA2e.setVisibility(0);
                viewA2e.animate().alpha(1.0f).setDuration(30L).setListener(new C39076Ifn(viewA2e, 5));
                LT8 lt82 = quicksilverActivity.A0C;
                NH0 nh02 = lt82.A0E;
                if (nh02 == null || (c48215Mw4 = nh02.A09) == null) {
                    return;
                }
                C273418w.A0J(lt82.A1B, L9u.A00(lt82, interfaceC50472OUj, 35), L7R.A00(ECH.A0p(lt82.A0o), lt82, c48215Mw4, 27));
                return;
            }
            return;
        }
        interfaceC50472OUj.BwM();
    }

    @Override // p000X.EB9
    public void CUC() {
        QuicksilverActivity quicksilverActivity = this.A00;
        C48215Mw4 c48215Mw4 = quicksilverActivity.A0E.A09;
        if (c48215Mw4 == null || c48215Mw4.A09 != EnumC25981CMb.PORTRAIT) {
            return;
        }
        AbstractC44810L6p.A0Q(quicksilverActivity.A07).A0A(EnumC46668MKu.A0w);
        LT8 lt8 = quicksilverActivity.A0C;
        if (lt8 != null) {
            lt8.A1Z(MI0.A04);
        }
        JOQ joq = new JOQ(quicksilverActivity);
        QuicksilverShareMenuDialogFragment quicksilverShareMenuDialogFragment = new QuicksilverShareMenuDialogFragment();
        quicksilverShareMenuDialogFragment.A00 = joq;
        try {
            quicksilverShareMenuDialogFragment.A0x(quicksilverActivity.BH4(), "quicksilver_menu_popover");
        } catch (IllegalArgumentException | IllegalStateException unused) {
            C18N.A0I(quicksilverActivity.A0X).DBI(AbstractC22351AkC.A00(25), "saveInstantceState has already been called");
            C0M4 c0m4 = quicksilverActivity.A07;
            if (c0m4 != null) {
                AbstractC44810L6p.A0Q(c0m4).A0J("quicksilver_view_error", "saveInstanceState has already been called");
            }
        }
    }

    @Override // p000X.EB9
    public void CV7() {
        InterfaceC50565OYz interfaceC50565OYz;
        LT8 lt8 = this.A00.A0C;
        if (lt8 == null || (interfaceC50565OYz = lt8.A0L) == null) {
            return;
        }
        interfaceC50565OYz.DAa();
    }

    @Override // p000X.EB9
    public void CZB() {
    }

    @Override // p000X.EB9
    public void Cal() {
        LT8 lt8 = this.A00.A0C;
        if (lt8 != null) {
            FbUserSession fbUserSessionA0B = AbstractC44813L6s.A0B(lt8);
            C40340JAj c40340JAjA1X = lt8.A1X();
            if (c40340JAjA1X != null) {
                c40340JAjA1X.A01(fbUserSessionA0B);
            }
        }
    }
}

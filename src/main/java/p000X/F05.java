package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.orca.R;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F05 extends F06 implements InterfaceC60180UCk {
    public Fragment A00;
    public Fragment A01;
    public Fragment A02;
    public Fragment A03;
    public Fragment A04;
    public C41161r5 A05;
    public InterfaceC877446q A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C56333S1c A0H;
    public C4CP A0I;
    public C33891cx A0J;

    public static final int A00(F05 f05) {
        if (!((C41121qz) C273418w.A0D(f05.A0A)).A01()) {
            return R.id._name_removed__res_0x7f0b08f6;
        }
        C273418w.A0G(f05.A0C);
        return !C34831en.A00() ? R.id._name_removed__res_0x7f0b1632 : R.id._name_removed__res_0x7f0b08f6;
    }

    public static final void A01(Fragment fragment, F05 f05, BRJ brj, EnumC680738j enumC680738j) {
        if (C24750yX.areEqual(fragment, f05.A02) || !ECG.A1W(f05)) {
            return;
        }
        if (enumC680738j == EnumC680738j.MENU_TAB) {
            f05.A0J.A1c(fragment);
            return;
        }
        DrawerFolderKey drawerFolderKey = brj.A03;
        if (drawerFolderKey instanceof CommunityDrawerFolderKey) {
            C24750yX.A0K(drawerFolderKey, AbstractC93724aA.A00(187));
            CommunityDrawerFolderKey communityDrawerFolderKey = (CommunityDrawerFolderKey) drawerFolderKey;
            Intent intentA00 = ((C34155G9s) C272118f.A01(98400)).A00();
            f05.A0J.A1b(null, EnumC34711eb.A0A);
            intentA00.putExtra("group_id", communityDrawerFolderKey.A02);
            intentA00.putExtra("community_id", communityDrawerFolderKey.A00);
            intentA00.putExtra(AbstractC76793hO.A00(200), true);
            AbstractC10200Or.A09(f05.getContext(), intentA00);
            return;
        }
        f05.A0J.A1b(null, EnumC34711eb.A0A);
        C0A7 c0a7A07 = ECH.A07(f05);
        if (f05.A01 != null) {
            c0a7A07.A0T(fragment, "drawer_folder_fragment_tag", R.id._name_removed__res_0x7f0b16eb);
        } else {
            c0a7A07.A0S(fragment, "drawer_folder_fragment_tag", R.id._name_removed__res_0x7f0b16eb);
            f05.A0J.A1e(false);
        }
        c0a7A07.A06();
        f05.A01 = fragment;
        f05.A0J.A1Z();
    }

    public static final void A03(F05 f05) {
        Fragment fragment = f05.A01;
        if (fragment == null || !ECG.A1W(f05)) {
            return;
        }
        C0A7 c0a7A07 = ECH.A07(f05);
        c0a7A07.A0L(fragment);
        c0a7A07.A06();
        f05.A0J.A1e(true);
        f05.A01 = null;
        f05.A0J.A1Z();
    }

    public static final void A04(F05 f05, boolean z) {
        Fragment fragment = f05.A00;
        if (fragment == null || !ECG.A1W(f05)) {
            return;
        }
        C273418w.A0G(f05.A0F);
        C34261df.A00(fragment);
        C0A7 c0a7A07 = ECH.A07(f05);
        c0a7A07.A0L(fragment);
        if (z) {
            c0a7A07.A0N(f05.A0J);
        }
        c0a7A07.A06();
        f05.A00 = null;
    }

    @Override // p000X.LWD
    public void A0W() {
        ViewGroup viewGroup;
        AbstractC165637oT.A12(getContext());
        C41161r5 c41161r5 = this.A05;
        if (c41161r5 != null) {
            c41161r5.A06();
        }
        this.A05 = null;
        if (((C41121qz) C273418w.A0D(this.A0A)).A01()) {
            C273418w.A0G(this.A0C);
            if (C34831en.A00()) {
                return;
            }
            View viewFindViewById = findViewById(A00(this));
            if (!(viewFindViewById instanceof C4BE) || viewFindViewById == null) {
                return;
            }
            ViewParent parent = viewFindViewById.getParent();
            if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null) {
                return;
            }
            viewGroup.removeView(viewFindViewById);
        }
    }

    @Override // p000X.LWD
    public void A0X() throws IOException {
        if (this.A05 != null) {
            throw C18N.A0k();
        }
        Context context = getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C0X0 c0x0A0V = A0V();
        C24750yX.A0C(c0x0A0V);
        View viewAVz = this.A06.AVz();
        C24750yX.A0K(viewAVz, "null cannot be cast to non-null type android.view.ViewGroup");
        this.A05 = C41161r5.A03((ViewGroup) viewAVz, c0x0A0V, null, false);
        A0V().A1J(new C34547GbK(c0x0A0V, this, 2));
        C0X0 c0x0A0V2 = A0V();
        C24750yX.A0C(c0x0A0V2);
        C35227Gnm c35227Gnm = new C35227Gnm();
        c35227Gnm.A00 = c0x0A0V2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (((C41121qz) C273418w.A0D(this.A0A)).A01()) {
            C273418w.A0G(this.A0C);
            if (!C34831en.A00()) {
                int iA00 = A00(this);
                if (findViewById(iA00) != null) {
                    throw C18N.A0k();
                }
                C24750yX.A0G(fbUserSessionA0G, 0);
                C4BE c4be = new C4BE(context, c0x0A0V2, fbUserSessionA0G, c35227Gnm);
                c4be.setId(iA00);
                View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b08f6);
                C24750yX.A0K(viewFindViewById, AbstractC93724aA.A00(428));
                ((ViewGroup) viewFindViewById).addView(c4be);
            }
        }
        int iA002 = A00(this);
        if (c0x0A0V2.A0X(iA002) == null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0A0V2);
            c0a7A0F.A0P(this.A0J, iA002);
            c0a7A0F.A06();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // p000X.LWD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Y(Fragment fragment) throws Throwable {
        C4CP c4cp;
        C4Hf c4Hf;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(getContext());
        if (!(fragment instanceof C33891cx)) {
            String str = fragment.mTag;
            if ("contextual_fragment_tag".equals(str)) {
                this.A00 = fragment;
                C273418w.A0G(this.A0F);
                C4CP c4cp2 = this.A0I;
                C24750yX.A0G(c4cp2, 1);
                if (fragment instanceof C34271dg) {
                    ((C34271dg) fragment).A0A = new C69603Gm(c4cp2);
                }
                ((C34281dh) C273418w.A0D(this.A0E)).A00(fragment, fbUserSessionA0G, c4cp2);
            } else if ("folder_fragment_tag".equals(str)) {
                this.A03 = fragment;
                C34471e0 c34471e0A00 = ((C34311dk) C273418w.A0D(this.A08)).A00(fbUserSessionA0G);
                if (c34471e0A00 != null) {
                    c4cp = this.A0I;
                    if ((fragment instanceof C34491e2) || (fragment instanceof MessageRequestsHomeFragment)) {
                        c4Hf = c34471e0A00.A01;
                    }
                }
            } else if ("secondary_folder_fragment_tag".equals(str)) {
                this.A04 = fragment;
                C273418w.A0G(this.A0G);
                C34301dj.A00(fragment, this.A0I);
            } else if (C18M.A00(87).equals(str)) {
                this.A02 = fragment;
            } else if ("drawer_folder_fragment_tag".equals(str)) {
                this.A01 = fragment;
            }
            if (fragment instanceof C4EI) {
                ((C4EI) fragment).Czm(this.A0I);
            }
            AbstractC34501e4.A00(fragment, this.A06);
        }
        C33891cx c33891cx = (C33891cx) fragment;
        this.A0J = c33891cx;
        c4cp = this.A0I;
        C24750yX.A0G(c4cp, 0);
        c4Hf = c33891cx.A0h;
        c4Hf.A00 = c4cp;
        if (fragment instanceof C4EI) {
        }
        AbstractC34501e4.A00(fragment, this.A06);
    }

    @Override // p000X.LWD, p000X.UB0
    public String AYy() {
        return AbstractC10760Rg.A0Z("tab_", this.A0J.A1X().name());
    }

    @Override // p000X.LWD, p000X.UB0
    public boolean Bqr() {
        C41161r5 c41161r5 = this.A05;
        if (c41161r5 != null && c41161r5.Baj() && !c41161r5.A07()) {
            Context context = getContext();
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
            if (this.A00 != null) {
                C273418w.A0G(this.A0E);
                Fragment fragment = this.A00;
                if (fragment instanceof C34291di) {
                    ((C34291di) fragment).A1X();
                }
                A04(this, !this.A0J.A1V());
            } else {
                Fragment fragment2 = this.A02;
                if ((fragment2 == null || ((C41301rJ) C273418w.A0D(this.A09)).A02.getValue() == null || !C141206j6.A02(fragment2, fbUserSessionA0G)) && !this.A0J.A1g()) {
                    Fragment fragment3 = this.A01;
                    if (fragment3 == null) {
                        return false;
                    }
                    if (((C41301rJ) C273418w.A0D(this.A09)).A02.getValue() == null || !C141206j6.A02(fragment3, fbUserSessionA0G)) {
                        if (!((C41121qz) C272118f.A01(83029)).A00()) {
                            return false;
                        }
                        A03(this);
                    }
                    ((C124375tN) C28231Dh.A01(context, 82511)).A00(new FolderNameDrawerFolderKey(EnumC28011By.A0M));
                    return true;
                }
            }
        }
        return true;
    }
}

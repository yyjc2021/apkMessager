package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVb extends C62082rd {
    public static final String __redex_internal_original_name = "UniversalSearchBlockPeoplePickerFragment";
    public FbUserSession A00;
    public FKW A01;
    public C34111G5x A02;
    public LithoView A03;
    public C93774aF A04;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C273418w A06 = C273318u.A00(99569);

    public static final void A01(InterfaceC82763se interfaceC82763se, EVb eVb, ImmutableList immutableList, boolean z) {
        String str;
        if (eVb.getContext() == null) {
            FragmentActivity activity = eVb.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        FbUserSession fbUserSession = eVb.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(eVb.A05);
            GwU gwUA00 = GwU.A00(eVb, 35);
            C24750yX.A0G(migColorSchemeA0o, 2);
            C31936Ew2 c31936Ew2 = new C31936Ew2();
            c31936Ew2.A00 = fbUserSession;
            c31936Ew2.A02 = migColorSchemeA0o;
            c31936Ew2.A03 = gwUA00;
            c31936Ew2.A01 = interfaceC82763se;
            c31936Ew2.A05 = z;
            c31936Ew2.A04 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LithoView lithoView = eVb.A03;
            if (lithoView != null) {
                lithoView.A10(c31936Ew2);
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        C34111G5x c34111G5x = this.A02;
        if (c34111G5x == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        if (!c34111G5x.A0D) {
            C33970Fz6 c33970Fz6 = c34111G5x.A09;
            if (c33970Fz6 == null) {
                throw AnonymousClass001.A0O();
            }
            c33970Fz6.A00.A0E(c34111G5x.A0C);
            return;
        }
        EVb eVb = c34111G5x.A0A;
        InterfaceC82763se interfaceC82763se = c34111G5x.A02;
        C24750yX.A0G(interfaceC82763se, 0);
        A01(interfaceC82763se, eVb, C18N.A0c(), true);
        AbstractC272018e.A05(98585);
        Context contextA00 = C34111G5x.A00(c34111G5x);
        FbUserSession fbUserSession = c34111G5x.A00;
        C35381Gr2 c35381Gr2 = c34111G5x.A08;
        C35236Gnv c35236Gnv = new C35236Gnv(1);
        C2B8 c2b8 = C2B8.A02;
        c34111G5x.A06 = C34265GFj.A00(contextA00, fbUserSession, null, null, c35236Gnv, null, c2b8, c35381Gr2, null);
        AbstractC272018e.A05(99570);
        C271918d c271918dA00 = C271918d.A00(99232);
        AbstractC272018e.A05(98582);
        Context contextA002 = C34111G5x.A00(c34111G5x);
        FbUserSession fbUserSession2 = c34111G5x.A00;
        C35347GqU c35347GqU = new C35347GqU(contextA002, null, fbUserSession2, null, FN5.A0P, c2b8, null, c34111G5x.A08, null, null, null);
        HNW hnw = c34111G5x.A03;
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(c34111G5x.A05);
        Context contextA003 = C34111G5x.A00(c34111G5x);
        C18O.A1L(hnw, 0, fbUserSession2);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.putAll(F3T.A00(fbUserSession2, c2b8, ((GCG) AbstractC272018e.A07(contextA003, 99171)).A01(fbUserSession2, c2b8), C272118f.A01(99200)));
        GLC glcA00 = GLC.A00(c35347GqU, immutableListA0y, "block_people_search");
        glcA00.A08.add((Object) F3L.A01);
        glcA00.A09.add((Object) hnw);
        glcA00.A02(linkedHashMapA10.keySet());
        c271918dA00.get();
        c34111G5x.A09 = new C33970Fz6(C34259GFd.A00(contextA003, fbUserSession2, glcA00));
        AbstractC272018e.A05(99571);
        C24750yX.A0G(c34111G5x.A07, 1);
        ImmutableList immutableListA0y2 = AbstractC93734aB.A0y(c34111G5x.A04);
        EMP emp = c34111G5x.A06;
        if (emp == null) {
            throw AnonymousClass001.A0O();
        }
        Context contextA004 = C34111G5x.A00(c34111G5x);
        FbUserSession fbUserSession3 = c34111G5x.A00;
        C24750yX.A0G(fbUserSession3, 3);
        GLC glcA002 = GLC.A00(emp, immutableListA0y2, "block_people_search_null_state");
        ImmutableList.Builder builder = ImmutableList.builder();
        AbstractC272018e.A05(164215);
        glcA002.A02(AbstractC22358AkJ.A0r(builder, C34266GFl.A00(contextA004, fbUserSession3, c2b8)));
        AbstractC272018e.A05(99232);
        C34259GFd.A00(contextA004, fbUserSession3, glcA002).A0E(new C34222GDf(null, null, null, 0, 40, false, false));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        this.A04 = (C93774aF) AbstractC272018e.A05(49152);
        if (bundle == null) {
            bundle = requireArguments();
        }
        String string = bundle.getString("block_people_type");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = FKW.valueOf(string);
        C273418w.A0G(this.A06);
        FKW fkw = this.A01;
        if (fkw == null) {
            throw AnonymousClass001.A0O();
        }
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C34111G5x c34111G5x = new C34111G5x();
        c34111G5x.A0A = this;
        c34111G5x.A01 = AbstractC165607oQ.A0N();
        c34111G5x.A0B = C18N.A0c();
        c34111G5x.A0D = true;
        c34111G5x.A07 = fkw;
        c34111G5x.A02 = new C35292GpZ(c34111G5x, 7);
        c34111G5x.A05 = new F3M(c34111G5x, 7);
        c34111G5x.A04 = new F3M(c34111G5x, 6);
        c34111G5x.A03 = new C35309Gpr(c34111G5x, 7);
        C34140G8r c34140G8r = new C34140G8r(c34111G5x);
        C35381Gr2 c35381Gr2 = new C35381Gr2();
        c35381Gr2.A00 = c34140G8r;
        c34111G5x.A08 = c35381Gr2;
        c34111G5x.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c34111G5x;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LithoView lithoView;
        String str;
        int iA02 = C0DX.A02(1748632366);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        this.A03 = new LithoView(fragmentActivityRequireActivity, (AttributeSet) null);
        Window window = fragmentActivityRequireActivity.getWindow();
        if (window == null) {
            lithoView = this.A03;
            if (lithoView == null) {
                C0DX.A08(-1596366621, iA02);
                return lithoView;
            }
            str = "lithoView";
        } else {
            C93774aF c93774aF = this.A04;
            if (c93774aF == null) {
                str = "migSystemBarUiHelper";
            } else {
                c93774aF.A02(window, AbstractC165627oS.A0o(this.A05));
                lithoView = this.A03;
                if (lithoView == null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putString("block_people_type", String.valueOf(this.A01));
        super.onSaveInstanceState(bundle);
    }
}

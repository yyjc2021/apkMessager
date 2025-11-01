package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5m, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23366B5m extends C62082rd implements InterfaceC30064E7b, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "ReshareHubMediaGalleryFragment";
    public InterfaceC44599KzJ A00;
    public ReshareHubTabModel A01;
    public ThreadKey A02;
    public Integer A04;
    public ViewGroup A05;
    public FbUserSession A06;
    public C4EB A07;
    public C49Y A08;
    public String A09;
    public Map A0A;
    public MigColorScheme A03 = LightColorScheme.A00();
    public final C273418w A0B = C273318u.A00(82858);

    public static final void A01(C23366B5m c23366B5m) {
        ReshareHubTabModel reshareHubTabModel = c23366B5m.A01;
        if (reshareHubTabModel != null) {
            Map map = c23366B5m.A0A;
            if (map != null) {
                if (!map.containsKey(reshareHubTabModel)) {
                    return;
                }
                C273418w.A0G(c23366B5m.A0B);
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(c23366B5m);
                ReshareHubTabModel reshareHubTabModel2 = c23366B5m.A01;
                Map map2 = c23366B5m.A0A;
                if (map2 != null) {
                    Object obj = map2.get(reshareHubTabModel2);
                    if (obj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Fragment fragment = (Fragment) obj;
                    C24750yX.A0G(fragment, 2);
                    if (reshareHubTabModel2 != null) {
                        String string = reshareHubTabModel2.A03.toString();
                        Fragment fragmentA0a = c0x0A0C.A0a(string);
                        if (fragmentA0a != null) {
                            fragment = fragmentA0a;
                        }
                        C0A7 c0a7 = new C0A7(c0x0A0C);
                        Iterator itA00 = C07L.A00(c0x0A0C);
                        while (itA00.hasNext()) {
                            Fragment fragment2 = (Fragment) itA00.next();
                            if (fragment2 != null && fragment2.mFragmentId == R.id._name_removed__res_0x7f0b1300) {
                                c0a7.A0K(fragment2);
                            }
                        }
                        if (fragment.isAdded()) {
                            c0a7.A0N(fragment);
                        } else {
                            c0a7.A0S(fragment, string, R.id._name_removed__res_0x7f0b1300);
                        }
                        c0a7.A08();
                        return;
                    }
                    return;
                }
            }
            C24750yX.A0O("tabFragmentMap");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A06 = C18P.A0L(this);
        C49Y c49y = (C49Y) AbstractC22356AkH.A0l(this, 65619);
        this.A08 = c49y;
        if (c49y == null) {
            C24750yX.A0O("fbBroadcastManager");
            throw C0RU.createAndThrow();
        }
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(new C28352DVv(this, 6), "com.facebook.orca.ACTION_RESHARE_HUB_MEDIA_SELECTED");
        c1Dq.A05(new C28352DVv(this, 7), "com.facebook.orca.ACTION_RESHARE_HUB_MEDIA_SENT");
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A07 = c28301DrA02;
        c28301DrA02.Cm1();
    }

    @Override // p000X.InterfaceC30064E7b
    public void Ca3(ThreadViewColorScheme threadViewColorScheme) {
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        C24750yX.A0C(migColorScheme);
        if (this.A03.equals(migColorScheme)) {
            return;
        }
        this.A03 = migColorScheme;
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A00 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1063732197);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06d2, viewGroup, false);
        C0DX.A08(1643312779, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1670118574);
        C4EB c4eb = this.A07;
        if (c4eb == null) {
            C24750yX.A0O("selfRegistrableReceiver");
            throw C0RU.createAndThrow();
        }
        c4eb.DGl();
        super.onDestroy();
        C0DX.A08(-1002243249, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Integer num;
        String string;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        this.A02 = bundle2 != null ? AbstractC22355AkG.A0T(bundle2) : null;
        Bundle bundle3 = this.mArguments;
        String string2 = bundle3 != null ? bundle3.getString("entry_point") : null;
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (string2.equals("THREAD_VIEW")) {
            num = C0RG.A00;
        } else {
            if (!string2.equals("QP")) {
                throw AnonymousClass001.A0L(string2);
            }
            num = C0RG.A01;
        }
        this.A04 = num;
        Bundle bundle4 = this.mArguments;
        if (bundle4 == null || (string = bundle4.getString("session_id")) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A09 = string;
        C0M4 c0m4 = this.A0B.A00;
        ((C26921Clk) c0m4.get()).A00.add(this);
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b1301);
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        this.A05 = viewGroup;
        if (viewGroup != null) {
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.A06;
            if (fbUserSession != null) {
                MigColorScheme migColorScheme = this.A03;
                C26921Clk c26921Clk = (C26921Clk) c0m4.get();
                String str = this.A09;
                if (str != null) {
                    ThreadKey threadKey = this.A02;
                    C24750yX.A0J(migColorScheme, c26921Clk);
                    C24504Bgr c24504Bgr = new C24504Bgr();
                    c24504Bgr.A00 = fbUserSession;
                    c24504Bgr.A03 = migColorScheme;
                    c24504Bgr.A01 = c26921Clk;
                    c24504Bgr.A04 = str;
                    c24504Bgr.A02 = threadKey;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    viewGroup.addView(LithoView.A01(contextRequireContext, c24504Bgr));
                    C27796D4r c27796D4r = (C27796D4r) AbstractC272018e.A05(82140);
                    FbUserSession fbUserSession2 = this.A06;
                    if (fbUserSession2 != null) {
                        Context contextRequireContext2 = requireContext();
                        String str2 = this.A09;
                        if (str2 != null) {
                            if (c27796D4r.A02(contextRequireContext2, fbUserSession2, this.A02, str2).size() < 2) {
                                ViewGroup viewGroup2 = this.A05;
                                if (viewGroup2 != null) {
                                    viewGroup2.setVisibility(8);
                                }
                                C24750yX.A0O("tabContainer");
                            }
                            FbUserSession fbUserSession3 = this.A06;
                            if (fbUserSession3 != null) {
                                Context contextRequireContext3 = requireContext();
                                String str3 = this.A09;
                                if (str3 != null) {
                                    this.A01 = c27796D4r.A01(contextRequireContext3, fbUserSession3, this.A02, str3);
                                    FbUserSession fbUserSession4 = this.A06;
                                    if (fbUserSession4 != null) {
                                        Context contextRequireContext4 = requireContext();
                                        String str4 = this.A09;
                                        if (str4 != null) {
                                            List<ReshareHubTabModel> listA02 = c27796D4r.A02(contextRequireContext4, fbUserSession4, this.A02, str4);
                                            ArrayList arrayListA1R = AnonymousClass177.A1R(listA02);
                                            for (ReshareHubTabModel reshareHubTabModel : listA02) {
                                                MigColorScheme migColorScheme2 = this.A03;
                                                C18O.A1K(reshareHubTabModel, 0, migColorScheme2);
                                                EVO evo = new EVO();
                                                Bundle bundleA0G = C18N.A0G();
                                                bundleA0G.putParcelable("reshare_hub_model", reshareHubTabModel);
                                                bundleA0G.putParcelable("color_scheme", migColorScheme2);
                                                evo.setArguments(bundleA0G);
                                                AbstractC22356AkH.A1V(reshareHubTabModel, evo, arrayListA1R);
                                            }
                                            this.A0A = C05A.A08(arrayListA1R);
                                            A01(this);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O("fbUserSession");
                }
                C24750yX.A0O("sessionId");
            } else {
                C24750yX.A0O("fbUserSession");
            }
        } else {
            C24750yX.A0O("tabContainer");
        }
        throw C0RU.createAndThrow();
    }
}

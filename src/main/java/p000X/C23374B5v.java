package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.navigation.home.drawer.model.DiscoverPublicChannelsDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;

/* renamed from: X.B5v, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23374B5v extends C62082rd implements C4EI, C4AH, C4IY {
    public static final String __redex_internal_original_name = "RecommendedPublicChannelsSeeMoreFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C4CP A02;
    public CXT A03;
    public EnumC28021Bz A04;
    public SJ0 A05;
    public boolean A06;
    public LithoView A07;
    public final C273418w A08;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C0K4 A0E;
    public final C273418w A09 = AbstractC22354AkF.A0C();
    public final C0K4 A0D = AnonymousClass016.A01(new C22590Ao9(this, 35));

    public C23374B5v() {
        C0K4 c0k4A00 = C22590Ao9.A00(C0RG.A0C, new C22590Ao9(this, 36), 37);
        C08O c08oA1G = AbstractC93734aB.A1G(C23130Axh.class);
        this.A0E = AbstractC22352AkD.A0C(new C22590Ao9(c0k4A00, 38), new C22490AmU(32, this, c0k4A00), new C22490AmU(31, c0k4A00, (Object) null), c08oA1G);
        this.A0C = AbstractC165607oQ.A0J();
        this.A08 = AbstractC22354AkF.A0I();
        this.A0A = C273518x.A00(16730);
        this.A0B = C273518x.A00(82528);
        this.A06 = true;
    }

    public static final Pj8 A01(C23374B5v c23374B5v) {
        EnumC28021Bz enumC28021Bz = c23374B5v.A04;
        if (enumC28021Bz == null) {
            C24750yX.A0O("entryPoint");
            throw C0RU.createAndThrow();
        }
        switch (enumC28021Bz.ordinal()) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 83:
                return Pj8.A0o;
            case 47:
                return Pj8.A0f;
            case 65:
                return Pj8.A0h;
            case 81:
                return Pj8.A0c;
            case 87:
                return Pj8.A0b;
            default:
                return Pj8.A0t;
        }
    }

    public static final ThreadViewParams A02(C23374B5v c23374B5v, Boolean bool, String str, String str2, long j) {
        FKV fkv = FKV.A02;
        boolean zEquals = str.equals(AbstractC93724aA.A00(48));
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(ThreadKey.A07(j));
        ECm eCm = new ECm();
        eCm.A0N = true;
        c141006ie.A0C = eCm.A00();
        c141006ie.A02(EnumC28021Bz.A1z);
        c141006ie.A09 = NavigationTrigger.A03(str);
        Parcelable.Creator creator = ThreadPreviewParams.CREATOR;
        c141006ie.A0F = new ThreadPreviewParams(A01(c23374B5v), "", C2TH.A00(fkv, zEquals), zEquals);
        c141006ie.A0D = fkv;
        c141006ie.A0G = str2;
        c141006ie.A0W = AbstractC22358AkJ.A1a(bool);
        return new ThreadViewParams(c141006ie);
    }

    public static final void A03(Context context, ThreadViewParams threadViewParams) {
        Intent intentA00 = ((C135486Wt) AbstractC272018e.A05(65802)).A00(context, threadViewParams.A08);
        intentA00.putExtra(AbstractC76793hO.A00(461), threadViewParams);
        intentA00.putExtra(AbstractC76793hO.A00(98), true);
        intentA00.putExtra("disable_composer", true);
        AbstractC10200Or.A09(context, intentA00);
    }

    public static final void A04(InterfaceC875145m interfaceC875145m, EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(interfaceC875145m, 1);
        C23374B5v c23374B5v = new C23374B5v();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("arg_entry_point", enumC28021Bz);
        c23374B5v.setArguments(bundleA0G);
        if (interfaceC875145m.Baj()) {
            AbstractC22352AkD.A18(c23374B5v, interfaceC875145m, __redex_internal_original_name);
        }
    }

    public static final void A05(C23374B5v c23374B5v, int i, long j) {
        EnumC28021Bz enumC28021Bz = c23374B5v.A04;
        String str = "entryPoint";
        if (enumC28021Bz != null) {
            if (enumC28021Bz != EnumC28021Bz.A1y && enumC28021Bz != EnumC28021Bz.A1G) {
                return;
            }
            C273418w.A0G(c23374B5v.A0B);
            if (c23374B5v.A00 == null) {
                str = "fbUserSession";
            } else {
                EnumC28021Bz enumC28021Bz2 = c23374B5v.A04;
                if (enumC28021Bz2 != null) {
                    C27821D5x.A01(C27821D5x.A00(Integer.valueOf(i), Long.valueOf(j)), 1, enumC28021Bz2.ordinal() == 65 ? 23 : 20);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1F() {
        super.A1F();
        CXT cxt = this.A03;
        if (cxt == null || hashCode() != cxt.A00) {
            return;
        }
        cxt.A06 = null;
        cxt.A05 = null;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        EnumC28021Bz enumC28021Bz;
        EnumC28021Bz enumC28021Bz2;
        this.A00 = C18P.A0L(this);
        Serializable serializable = bundle != null ? bundle.getSerializable("arg_entry_point") : null;
        if (!(serializable instanceof EnumC28021Bz) || (enumC28021Bz2 = (EnumC28021Bz) serializable) == null) {
            Bundle bundle2 = this.mArguments;
            Serializable serializable2 = bundle2 != null ? bundle2.getSerializable("arg_entry_point") : null;
            if (!(serializable2 instanceof EnumC28021Bz) || (enumC28021Bz = (EnumC28021Bz) serializable2) == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            enumC28021Bz = enumC28021Bz2;
        }
        this.A04 = enumC28021Bz;
        FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A09);
        CXT cxt = (CXT) AbstractC29061Hl.A06(fbUserSessionA0C, 82454);
        this.A03 = cxt;
        if (cxt != null) {
            C26972Cma c26972Cma = new C26972Cma(this);
            int iHashCode = hashCode();
            cxt.A06 = c26972Cma;
            cxt.A00 = iHashCode;
        }
        this.A05 = (SJ0) AbstractC29061Hl.A06(fbUserSessionA0C, 68617);
        DN0.A00(this, 8);
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new DiscoverPublicChannelsDrawerFolderKey(C18M.A00(245));
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        InterfaceC875145m interfaceC875145m;
        EnumC28021Bz enumC28021Bz = this.A04;
        if (enumC28021Bz == null) {
            C24750yX.A0O("entryPoint");
            throw C0RU.createAndThrow();
        }
        if (enumC28021Bz == EnumC28021Bz.A1G) {
            return false;
        }
        InterfaceC875145m interfaceC875145m2 = this.A01;
        if (interfaceC875145m2 == null || !interfaceC875145m2.Baj() || (interfaceC875145m = this.A01) == null) {
            return true;
        }
        interfaceC875145m.Coh(__redex_internal_original_name);
        return true;
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        C24750yX.A0G(c4cp, 0);
        this.A02 = c4cp;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -631459022);
        Context contextRequireContext = requireContext();
        EnumC28021Bz enumC28021Bz = this.A04;
        String str = "entryPoint";
        if (enumC28021Bz != null) {
            int iOrdinal = enumC28021Bz.ordinal();
            if (iOrdinal != 33) {
                boolean z = iOrdinal == 83;
                EnumC28021Bz enumC28021Bz2 = EnumC28021Bz.A1G;
                boolean zA1W = C18O.A1W(enumC28021Bz, enumC28021Bz2);
                if (enumC28021Bz == EnumC28021Bz.A1y || enumC28021Bz == enumC28021Bz2) {
                    DGL.A00(this, ((C23130Axh) this.A0E.getValue()).A00, C22404Al4.A0B(this, 16), 99);
                }
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    MutableLiveData mutableLiveData = ((C23130Axh) this.A0E.getValue()).A00;
                    C28180DPe c28180DPe = new C28180DPe(contextRequireContext, this);
                    MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(this.A0D);
                    C27159Cpq c27159Cpq = new C27159Cpq(contextRequireContext, this);
                    C18O.A1M(mutableLiveData, 2, migColorSchemeA0d);
                    C24688Bjp c24688Bjp = new C24688Bjp();
                    c24688Bjp.A01 = fbUserSession;
                    c24688Bjp.A00 = mutableLiveData;
                    c24688Bjp.A03 = c28180DPe;
                    c24688Bjp.A04 = migColorSchemeA0d;
                    c24688Bjp.A06 = z;
                    c24688Bjp.A05 = zA1W;
                    c24688Bjp.A02 = c27159Cpq;
                    LithoView lithoViewA0M = AbstractC22364AkP.A0M(contextRequireContext, this, c24688Bjp);
                    AbstractC22359AkK.A19(lithoViewA0M);
                    this.A07 = lithoViewA0M;
                    C0DX.A08(-1648633774, iA05);
                    return lithoViewA0M;
                }
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1342426471);
        super.onDestroyView();
        this.A07 = null;
        C0DX.A08(-589932636, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        EnumC28021Bz enumC28021Bz = this.A04;
        if (enumC28021Bz == null) {
            C24750yX.A0O("entryPoint");
            throw C0RU.createAndThrow();
        }
        bundle.putSerializable("arg_entry_point", enumC28021Bz);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        this.A01 = AbstractC44921yC.A00(view);
        super.onViewCreated(view, bundle);
    }
}

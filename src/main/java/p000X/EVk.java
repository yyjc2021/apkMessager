package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.UserKey;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVk extends C62082rd {
    public static final String __redex_internal_original_name = "GroupCreateListFragment";
    public FbUserSession A00;
    public HTL A01;
    public HTL A02;
    public LithoView A03;
    public EnumC36031h3 A04;
    public C33763FvJ A05;
    public C33764FvK A06;
    public C32813FcY A07;
    public C32880Fdu A08;
    public HRN A09;
    public GBs A0A;
    public String A0D;
    public final G7q A0F = new G7q(this);
    public final FvL A0G = new FvL(this);
    public final C33765FvM A0H = new C33765FvM(this);
    public final ViewTreeObserver.OnPreDrawListener A0K = new ViewTreeObserverOnPreDrawListenerC34522Gau(this, 0);
    public final ViewTreeObserver.OnPreDrawListener A0E = new ViewTreeObserverOnPreDrawListenerC34522Gau(this, 1);
    public final C33766FvN A0I = new C33766FvN(this);
    public final C33767FvO A0L = new C33767FvO(this);
    public ImmutableList A0B = ImmutableList.m410of();
    public ImmutableList A0C = ImmutableList.m410of();
    public final ArrayList A0J = AnonymousClass001.A0t();

    public static EVk A01(EnumC36031h3 enumC36031h3, CreateGroupFragmentParams createGroupFragmentParams, ImmutableList immutableList, String str) {
        EVk eVk = new EVk();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelableArrayList("preselected_contact_list", AnonymousClass001.A0v(immutableList));
        if (enumC36031h3 == null) {
            enumC36031h3 = EnumC36031h3.A0D;
        }
        bundleA0G.putSerializable("main_friend_list_type", enumC36031h3);
        bundleA0G.putSerializable("suggested_friend_list_type", null);
        bundleA0G.putString("optional_header", createGroupFragmentParams.A0D);
        bundleA0G.putString("optional_fb_group_id", str);
        bundleA0G.putString("optional_entry_point", createGroupFragmentParams.A0C);
        eVk.setArguments(bundleA0G);
        return eVk;
    }

    public static void A02(EVk eVk) {
        C36051h5 c36051h5A01;
        eVk.A0B = ImmutableList.m410of();
        HRN hrn = eVk.A09;
        Preconditions.checkNotNull(hrn);
        AnonymousClass066.A00(eVk.A00);
        EnumC36031h3 enumC36031h3 = eVk.A04;
        C33767FvO c33767FvO = eVk.A0L;
        C35130Gl5 c35130Gl5 = (C35130Gl5) hrn;
        C18P.A1I(enumC36031h3, c33767FvO);
        C24750yX.A0C(ImmutableList.m410of());
        C36021h2 c36021h2 = (C36021h2) C272118f.A01(99344);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        int iOrdinal = enumC36031h3.ordinal();
        if (iOrdinal == 0) {
            c36051h5A01 = C36021h2.A01(30);
        } else {
            if (iOrdinal != 9) {
                throw AnonymousClass002.A05(enumC36031h3, "Unsupported friend list type: ", AnonymousClass001.A0k());
            }
            c36051h5A01 = c36021h2.A03(fbUserSessionA02, c35130Gl5.A01, -1);
        }
        c35130Gl5.A00 = c36051h5A01;
        c36051h5A01.A01 = new C34695Gdn(0, c33767FvO, c35130Gl5, enumC36031h3);
    }

    public static void A03(EVk eVk) {
        Executor executorA17 = ECH.A17();
        String string = eVk.requireArguments().getString("optional_header");
        C32880Fdu c32880Fdu = eVk.A08;
        FbUserSession fbUserSession = eVk.A00;
        AnonymousClass066.A00(fbUserSession);
        ImmutableList immutableList = eVk.A0C;
        EDM.A02(c32880Fdu.A01.submit(new HGN(fbUserSession, ImmutableList.copyOf((Collection) eVk.A0J), immutableList, c32880Fdu, string, 0)), eVk, executorA17, 21);
    }

    public static void A04(EVk eVk, ImmutableList immutableList) {
        C41681s6 c41681s6 = eVk.A03.A0A;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
        FbUserSession fbUserSession = eVk.A00;
        AnonymousClass066.A00(fbUserSession);
        c31881EuyA05.A2R(fbUserSession);
        c31881EuyA05.A2S(immutableList);
        c31881EuyA05.A0K();
        C26T c26tA0X = AbstractC165607oQ.A0X(c26uA01, c31881EuyA05.A2N());
        LithoView lithoView = eVk.A03;
        ComponentTree componentTree = lithoView.A00;
        if (componentTree == null) {
            ECI.A1N(c26tA0X, lithoView.A0A, lithoView);
        } else {
            componentTree.A0M(c26tA0X);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        this.A00 = ECJ.A09(this);
        this.A09 = (HRN) AbstractC272018e.A05(99547);
        this.A0A = (GBs) AbstractC272018e.A05(99903);
        this.A02 = (HTL) AbstractC272018e.A05(485);
        this.A01 = (HTL) AbstractC272018e.A05(484);
        if (bundle != null) {
            this.A0C = AbstractC93764aE.A0S(bundle.getParcelableArrayList("loaded_users_list"));
            str = "selected_contact_list";
        } else {
            bundle = requireArguments();
            str = "preselected_contact_list";
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
        if (parcelableArrayList != null) {
            this.A0J.addAll(parcelableArrayList);
        }
        this.A04 = (EnumC36031h3) requireArguments().getSerializable("main_friend_list_type");
        requireArguments().getSerializable("suggested_friend_list_type");
        this.A0D = requireArguments().getString("optional_fb_group_id");
        A02(this);
    }

    /* JADX WARN: Finally extract failed */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1055572759);
        ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(getContext(), R.attr._name_removed__res_0x7f040311, C01942._name_removed__res_0x7f1f035c);
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        HTL htl = this.A01;
        Preconditions.checkNotNull(htl);
        Context context = getContext();
        EnumC36031h3 enumC36031h3 = this.A04;
        G7q g7q = this.A0F;
        FvL fvL = this.A0G;
        C33765FvM c33765FvM = this.A0H;
        String str = this.A0D;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        AbstractC272018e.A0F(htl);
        try {
            C32813FcY c32813FcY = new C32813FcY();
            c32813FcY.A05 = new C35309Gpr(c32813FcY, 1);
            c32813FcY.A06 = (UserKey) ECF.A1B();
            c32813FcY.A08 = ImmutableList.m410of();
            c32813FcY.A02 = g7q;
            c32813FcY.A01 = enumC36031h3;
            c32813FcY.A00 = fbUserSessionA09;
            C35345GqR c35345GqR = new C35345GqR(context, c32813FcY, ((HTL) AbstractC272018e.A05(485)).A0U(context, fvL));
            C35350GqX c35350GqX = new C35350GqX(c32813FcY);
            GLC glc = new GLC(c35345GqR, "group_create_list_search");
            glc.A01(c35350GqX);
            glc.A08.addAll(ImmutableList.m411of((Object) new F3H()));
            glc.A09.add((Object) c32813FcY.A05);
            C34796GfT c34796GfT = new C34796GfT(c32813FcY, (C32867Fdf) AbstractC272018e.A07(context, 98760));
            if (c32813FcY.A01 != EnumC36031h3.A0B || Platform.stringIsNullOrEmpty(str)) {
                HTL htl2 = (HTL) AbstractC272018e.A05(438);
                FbUserSession fbUserSession = c32813FcY.A00;
                EY6 ey6A0M = htl2.A0M(fbUserSession);
                ey6A0M.BTM(null);
                ey6A0M.D4E(c34796GfT);
                F3G f3g = new F3G(ey6A0M, new F3R(c32813FcY, EnumC32537FOn.A0B));
                ImmutableList.Builder builder = glc.A06;
                builder.add((Object) f3g);
                AbstractC272018e.A05(99285);
                EY7 ey7 = new EY7(fbUserSession, context);
                ey7.BTM(null);
                ey7.D4E(c34796GfT);
                builder.add((Object) new F3G(ey7, new F3R(c32813FcY, EnumC32537FOn.A0K)));
                AbstractC272018e.A05(147819);
            } else {
                C34800GfX c34800GfXA00 = ((C32921Fes) AbstractC272018e.A07(context, 99283)).A00((C35131Gl6) AbstractC272018e.A07(context, 99432), Long.parseLong(str));
                c34800GfXA00.BTM(null);
                c34800GfXA00.D4E(c34796GfT);
                glc.A06.add((Object) new F3G(c34800GfXA00, new F3R(c32813FcY, EnumC32537FOn.A0A)));
            }
            AbstractC272018e.A05(99232);
            c32813FcY.A04 = C34259GFd.A00(context, c32813FcY.A00, glc);
            c32813FcY.A03 = c33765FvM;
            c32813FcY.A07 = immutableListM410of;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A07 = c32813FcY;
            this.A03 = new LithoView(contextThemeWrapperA06, (AttributeSet) null);
            this.A03.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
            HTL htl3 = this.A02;
            this.A08 = htl3.A0U(ECG.A05(this, htl3), fvL);
            A03(this);
            LithoView lithoView = this.A03;
            C0DX.A08(-414993192, iA02);
            return lithoView;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelableArrayList("loaded_users_list", AnonymousClass001.A0v(this.A0C));
        bundle.putParcelableArrayList("selected_contact_list", this.A0J);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1968892062);
        super.onStart();
        if (this.A0C.isEmpty()) {
            HRN hrn = this.A09;
            Preconditions.checkNotNull(hrn);
            AnonymousClass066.A00(this.A00);
            C36051h5 c36051h5 = ((C35130Gl5) hrn).A00;
            if (c36051h5 != null) {
                c36051h5.A0A();
            }
        }
        C0DX.A08(545985687, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1064033602);
        super.onStop();
        HRN hrn = this.A09;
        Preconditions.checkNotNull(hrn);
        AnonymousClass066.A00(this.A00);
        C36051h5 c36051h5 = ((C35130Gl5) hrn).A00;
        if (c36051h5 != null) {
            c36051h5.AEA();
        }
        C0DX.A08(1094634700, iA02);
    }
}

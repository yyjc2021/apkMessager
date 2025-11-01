package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.messaging.groups.create.model.GroupCreationParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.uicontrib.fab.FabView;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVq extends C62082rd {
    public static final String __redex_internal_original_name = "CreateGroupFragment";
    public MenuItem A00;
    public View.OnClickListener A01;
    public InputMethodManager A02;
    public SearchView A03;
    public Toolbar A04;
    public FbUserSession A05;
    public InterfaceC36345HOw A06;
    public EVk A07;
    public C34334GIq A08;
    public GDZ A09;
    public GBs A0A;
    public C32975FgT A0B;
    public CreateGroupFragmentParams A0C;
    public GroupCreationParams A0D;
    public ThreadKey A0E;
    public C51S A0F;
    public C27462CvW A0G;
    public C30601EVp A0H;
    public C33919Fy8 A0I;
    public FabView A0J;
    public C43961wV A0K;
    public Integer A0M;
    public Executor A0N;
    public final C0M4 A0U = C271818c.A00(68224);
    public final C0M4 A0O = ECF.A0V(this, 49365);
    public final C0M4 A0T = C271818c.A00(99900);
    public final C0M4 A0Q = AbstractC93744aC.A0G();
    public final C0M4 A0S = C271918d.A00(100039);
    public final C0M4 A0R = C271918d.A00(100040);
    public final C0M4 A0P = ECF.A0V(this, 98769);
    public final C0M4 A0V = ECF.A0V(this, 99924);
    public final C0M4 A0X = C271918d.A00(147817);
    public final ArrayList A0W = AnonymousClass001.A0t();
    public ImmutableList A0L = ImmutableList.m410of();
    public final InterfaceC44448Kwq A0Z = new C35239Gny(this);
    public final C33763FvJ A0Y = new C33763FvJ(this);

    private void A01() {
        SearchView searchView;
        InterfaceC44203Ksl c34537GbA;
        if (this.A00 == null || (searchView = this.A03) == null) {
            return;
        }
        C30601EVp c30601EVp = this.A0H;
        if (c30601EVp == null) {
            EVk eVk = this.A07;
            if (eVk != null && eVk.isAdded()) {
                C33763FvJ c33763FvJ = this.A0Y;
                InputMethodManager inputMethodManager = (InputMethodManager) AbstractC22356AkH.A0l(eVk, 131209);
                eVk.A05 = c33763FvJ;
                C33766FvN c33766FvN = eVk.A0I;
                View view = eVk.mView;
                Preconditions.checkNotNull(view);
                searchView.mOnQueryChangeListener = new C34540GbD(view.getWindowToken(), inputMethodManager, c33766FvN);
                c34537GbA = new C34537GbA(c33766FvN);
            }
            this.A03.setMaxWidth(Integer.MAX_VALUE);
        }
        c30601EVp.A0H = this.A0Z;
        searchView.mOnQueryChangeListener = new C34541GbE(this.A02, c30601EVp, 3);
        c34537GbA = new C34538GbB(c30601EVp);
        searchView.mOnCloseListener = c34537GbA;
        this.A03.setMaxWidth(Integer.MAX_VALUE);
    }

    private void A02() {
        if (this.A0C.A0L) {
            C0M4 c0m4 = this.A0V;
            ((C34665GdJ) c0m4.get()).A01();
            ((C34665GdJ) c0m4.get()).A02(this.A05, AbstractC33099Fjv.A00(ECH.A0h(), ImmutableList.copyOf((Collection) this.A0W), false, false));
        }
    }

    private void A03() {
        ArrayList arrayList = this.A0W;
        boolean zIsEmpty = arrayList.isEmpty();
        FabView fabView = this.A0J;
        if (zIsEmpty) {
            AbstractC93754aD.A17(fabView);
            this.A0K.A03();
        } else {
            if (fabView != null) {
                fabView.setVisibility(0);
            }
            this.A0K.A04();
        }
        C34334GIq c34334GIq = this.A08;
        c34334GIq.A01.A03 = C34334GIq.A00(ImmutableList.copyOf((Collection) arrayList));
        c34334GIq.A01.A07();
        C34334GIq c34334GIq2 = this.A08;
        Context context = getContext();
        CreateGroupFragmentParams createGroupFragmentParams = this.A0C;
        boolean z = true;
        if (createGroupFragmentParams.A0L || ECG.A1X(createGroupFragmentParams)) {
            z = !arrayList.isEmpty();
        } else if (arrayList.size() <= 1) {
            z = false;
        }
        View view = c34334GIq2.A00;
        if (view == null || !(view instanceof GlyphButton)) {
            return;
        }
        ((GlyphButton) c34334GIq2.A00).A02(z ? ECI.A00(context, R.attr._name_removed__res_0x7f040a24) : context.getColor(C01872._name_removed__res_0x7f180101));
    }

    public static void A04(EVq eVq) {
        AbstractC22359AkK.A1A(eVq.A04, eVq.A02);
    }

    public static void A05(EVq eVq) {
        ThreadKey threadKeyA0S;
        ArrayList arrayList = eVq.A0W;
        if (arrayList.size() != 1 || ECG.A1X(eVq.A0C)) {
            threadKeyA0S = eVq.A0E;
            if (threadKeyA0S == null) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                CreateGroupFragmentParams createGroupFragmentParams = eVq.A0C;
                String str = createGroupFragmentParams.A09;
                String str2 = createGroupFragmentParams.A0I;
                String str3 = createGroupFragmentParams.A0K;
                String str4 = createGroupFragmentParams.A0J;
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                HashSet hashSetA0m = ECJ.A0m(immutableListCopyOf, "participants", hashSetA0x, hashSetA0x);
                long jA02 = ((C51X) eVq.A0U.get()).A02();
                String str5 = eVq.A0C.A0C;
                GroupCreationParams groupCreationParams = eVq.A0D;
                String str6 = groupCreationParams.A0A;
                MediaResource mediaResource = groupCreationParams.A06;
                CreateCustomizableGroupParams createCustomizableGroupParams = new CreateCustomizableGroupParams(null, null, null, null, TriState.UNSET, null, null, mediaResource, null, immutableListCopyOf, str5, str, eVq.A0D.A09, str6, null, str2, str4, str3, AbstractC22362AkN.A13("requireApprovalState", hashSetA0m), jA02, false, false, false, false);
                CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = (CreateGroupAggregatedLatencyLogger) eVq.A0T.get();
                FbUserSession fbUserSession = eVq.A05;
                AnonymousClass066.A00(fbUserSession);
                createGroupAggregatedLatencyLogger.A03(fbUserSession, createCustomizableGroupParams.A00);
                GDZ gdz = eVq.A09;
                FbUserSession fbUserSession2 = eVq.A05;
                AnonymousClass066.A00(fbUserSession2);
                ListenableFuture listenableFutureA01 = gdz.A01(fbUserSession2, createCustomizableGroupParams, true);
                AnonymousClass066.A00(eVq.A05);
                Context context = eVq.getContext();
                C34820Gfu c34820GfuA01 = ((GDQ) AbstractC272018e.A07(context, 82473)).A01(context, 2132021135);
                c34820GfuA01.ABM();
                C1E6.A0E(new EGA(6, createCustomizableGroupParams, c34820GfuA01, eVq), listenableFutureA01, eVq.A0N);
                return;
            }
        } else {
            threadKeyA0S = ECG.A0S(eVq.A0F, ((User) arrayList.get(0)).A0n);
        }
        ((C1289265n) AbstractC22356AkH.A0l(eVq, 68269)).A06(threadKeyA0S, "group create ui chat mode");
        if (eVq.mFragmentManager != null) {
            eVq.A06.close();
        }
        eVq.A06.onFinish();
    }

    public static void A06(EVq eVq, User user) {
        ArrayList arrayList = eVq.A0W;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (ECG.A14(it).equals(user.A17)) {
                return;
            }
        }
        A09(eVq, user, true);
        arrayList.add(user);
        eVq.A0D.A00(ImmutableList.copyOf((Collection) arrayList));
        eVq.A03();
        eVq.A02();
    }

    public static void A07(EVq eVq, User user) {
        ArrayList arrayList = eVq.A0W;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            if (userA0Z.A17.equals(user.A17)) {
                A09(eVq, user, false);
                arrayList.remove(userA0Z);
                eVq.A0D.A00(ImmutableList.copyOf((Collection) arrayList));
                eVq.A03();
                eVq.A02();
                return;
            }
        }
    }

    public static void A08(EVq eVq, User user, boolean z) {
        C30299EHe c30299EHe = (C30299EHe) AbstractC165617oR.A0l(eVq, 66697);
        if (!z) {
            A07(eVq, user);
        } else {
            c30299EHe.A03(new C35067Gjy(eVq, user, 1), user.A0n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(EVq eVq, User user, boolean z) {
        boolean z2;
        if (eVq.A0H == null) {
            z2 = eVq.A07 != null;
        }
        AnonymousClass066.A04(z2);
        C30601EVp c30601EVp = eVq.A0H;
        C32975FgT c32975FgT = eVq.A0B;
        if (c30601EVp != null) {
            c32975FgT.A01(eVq.A0D, c30601EVp.mFragmentId);
            eVq.A0H.A1X(ECG.A0S(eVq.A0F, user.A0n), z);
            return;
        }
        c32975FgT.A01(eVq.A0D, eVq.A07.mFragmentId);
        EVk eVk = eVq.A07;
        ArrayList arrayList = eVk.A0J;
        boolean zA00 = GDZ.A00(user, arrayList);
        if (z) {
            if (!zA00) {
                arrayList.add(user);
            }
        } else if (zA00) {
            ArrayList arrayList2 = eVk.A0J;
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                User userA0Z = C18N.A0Z(it);
                if (userA0Z.A17.equals(user.A17)) {
                    arrayList2.remove(userA0Z);
                    break;
                }
            }
        }
        EVk.A03(eVk);
        C33763FvJ c33763FvJ = eVk.A05;
        if (c33763FvJ != null) {
            A0B(c33763FvJ.A00);
        }
    }

    public static boolean A0A(EVq eVq) {
        if (eVq.A03 != null) {
            A04(eVq);
            if (!AbstractC29281Ij.A0A(eVq.A03.mSearchSrcTextView.getText())) {
                eVq.A03.setQuery("", false);
                return true;
            }
        }
        return false;
    }

    public static boolean A0B(EVq eVq) {
        SearchView searchView = eVq.A03;
        if (searchView == null || searchView.getVisibility() != 0) {
            return false;
        }
        if (AbstractC93744aC.A1S(eVq)) {
            return A0A(eVq);
        }
        eVq.A03.setVisibility(8);
        A0A(eVq);
        eVq.A00.setVisible(true);
        return true;
    }

    public static boolean A0C(EVq eVq) {
        if (!C18O.A1U(eVq.A0W.size(), 2)) {
            GBs gBs = eVq.A0A;
            AnonymousClass066.A00(eVq.A05);
            gBs.A01((short) 4);
            return false;
        }
        try {
            Context context = eVq.getContext();
            if (context == null) {
                return true;
            }
            C23061AwO c23061AwOA04 = ECH.A0U().A04(context);
            c23061AwOA04.A0M(2132030541);
            c23061AwOA04.A05(2132030539);
            c23061AwOA04.A04();
            c23061AwOA04.A0B(null, 2132030540);
            GUS.A02(c23061AwOA04, eVq, 28, 2132030538);
            AbstractC22355AkG.A17(c23061AwOA04);
            return true;
        } catch (Exception e) {
            C18N.A0I(eVq.A0Q).softReport("exit_alert_crash", "Crash showing exit alert", e);
            return false;
        }
    }

    public static boolean A0D(EVq eVq) throws Resources.NotFoundException {
        ArrayList arrayList = eVq.A0W;
        if (arrayList.size() != 1 || !eVq.A0C.A0L) {
            if (!ECG.A1X(eVq.A0C) && arrayList.size() <= 1) {
                eVq.A09.A02(eVq.getContext());
                return false;
            }
            eVq.A0O.get();
            AnonymousClass066.A00(eVq.A05);
            ArrayList arrayList2 = eVq.A0W;
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                builder.add((Object) C18N.A0Z(it).A0n);
            }
            ImmutableList immutableListA01 = ((C48332Ba) C1C7.A04(eVq.A05, 65744)).A01(builder.build());
            eVq.getChildFragmentManager();
            if (!immutableListA01.isEmpty()) {
                C4GG it2 = immutableListA01.iterator();
                User user = null;
                while (it2.hasNext()) {
                    User userA0Z = C18N.A0Z(it2);
                    if (userA0Z.A02() == C2MA.BLOCKED_ON_MESSENGER && user == null) {
                        user = userA0Z;
                    }
                }
            }
        }
        return true;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A05 = ECJ.A09(this);
        this.A0G = (C27462CvW) AbstractC272018e.A05(82531);
        this.A02 = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A09 = (GDZ) AbstractC165617oR.A0l(this, 99877);
        this.A0N = ECH.A17();
        this.A0F = (C51S) AbstractC22356AkH.A0l(this, 65901);
        this.A0A = (GBs) AbstractC272018e.A05(99903);
        this.A08 = (C34334GIq) AbstractC272018e.A05(99878);
        this.A0B = (C32975FgT) C1C7.A04(this.A05, 99904);
        this.A0C = (CreateGroupFragmentParams) this.mArguments.getParcelable("create_group_fragment_params");
        ImmutableList.Builder builder = ImmutableList.builder();
        if (bundle != null) {
            this.A0D = (GroupCreationParams) bundle.getParcelable("group_creation_params");
            builder.addAll(bundle.getParcelableArrayList("selected_user_list_key"));
            this.A0E = AbstractC22352AkD.A0a(bundle, "participants_thread_key");
            if (bundle.getInt("two_step_flow_current_step_key", -1) != -1) {
                this.A0M = C0RG.A00(2)[bundle.getInt("two_step_flow_current_step_key")];
            }
        } else {
            C1F6 c1f6A17 = ECF.A17();
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            ImmutableList immutableList = this.A0C.A04;
            if (!C0DB.A01(immutableList)) {
                builder.addAll(immutableList);
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    c1f6A17.A08(ECG.A14(it));
                }
            }
            ImmutableSet immutableSetBuild = c1f6A17.build();
            ImmutableList immutableList2 = this.A0C.A05;
            if (!C0DB.A01(immutableList2)) {
                C4GG it2 = immutableList2.iterator();
                while (it2.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it2);
                    if (!immutableSetBuild.contains(strA0h)) {
                        builderA0x.add((Object) C18N.A0a(strA0h));
                    }
                }
                C30299EHe c30299EHe = (C30299EHe) AbstractC165617oR.A0l(this, 66697);
                ImmutableList immutableListBuild = builderA0x.build();
                C35067Gjy c35067Gjy = new C35067Gjy(this, builder, 0);
                C24750yX.A0G(immutableListBuild, 0);
                C34337GIt c34337GIt = C34337GIt.A05;
                C24750yX.A0G(c34337GIt, 1);
                ListenableFuture listenableFutureATu = c30299EHe.A01.ATu(c30299EHe.A00, c34337GIt, immutableListBuild);
                C24750yX.A0G(listenableFutureATu, 0);
                AbstractC33075FjX.A00(C2BG.A00, c35067Gjy, listenableFutureATu);
            }
            CreateGroupFragmentParams createGroupFragmentParams = this.A0C;
            String str = createGroupFragmentParams.A0G;
            MediaResource mediaResource = createGroupFragmentParams.A03;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.A0W);
            CreateGroupFragmentParams createGroupFragmentParams2 = this.A0C;
            FKD fkd = createGroupFragmentParams2.A02;
            String str2 = createGroupFragmentParams2.A09;
            GroupCreationParams groupCreationParams = new GroupCreationParams();
            groupCreationParams.A0C = AnonymousClass001.A0t();
            groupCreationParams.A0A = null;
            groupCreationParams.A0B = str;
            groupCreationParams.A03 = 0;
            groupCreationParams.A06 = mediaResource;
            groupCreationParams.A07 = immutableListCopyOf;
            groupCreationParams.A05 = fkd;
            groupCreationParams.A08 = str2;
            groupCreationParams.A09 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0D = groupCreationParams;
        }
        this.A0L = builder.build();
        GBs gBs = this.A0A;
        if (C273418w.A0C(gBs.A00).isMarkerOn(5505176)) {
            C273418w.A0C(gBs.A00).markerPoint(5505176, "status", "group_create_fragment_created");
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof C30601EVp) {
            C30601EVp c30601EVp = (C30601EVp) fragment;
            this.A0H = c30601EVp;
            c30601EVp.A0G = new C35238Gnx(this, 0);
            c30601EVp.A04 = new EXl(this, 4);
            A01();
            return;
        }
        if (fragment instanceof EVk) {
            EVk eVk = (EVk) fragment;
            this.A07 = eVk;
            eVk.A06 = new C33764FvK(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-222970417);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e046b);
        C0DX.A08(970376286, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-934565012);
        C32975FgT c32975FgT = this.A0B;
        C2R7 c2r7A06 = ECJ.A06(this, "dismiss");
        GroupCreationParams groupCreationParams = this.A0D;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = groupCreationParams.A07.iterator();
        while (it.hasNext()) {
            builder.add((Object) ECG.A14(it));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0G(immutableListBuild, 0);
        C77173i9 c77173i9A0i = ECG.A0i();
        Iterator<E> it2 = immutableListBuild.iterator();
        while (it2.hasNext()) {
            c77173i9A0i.A0i(AnonymousClass001.A0h(it2));
        }
        c2r7A06.A0C("recipient_count", immutableListBuild.size());
        c2r7A06.A09(c77173i9A0i, "recipient_ids");
        c2r7A06.A0E("name", this.A0D.A0A);
        c2r7A06.A0G("has_photo", AnonymousClass001.A1S(this.A0D.A06));
        c32975FgT.A00(c2r7A06);
        super.onDestroy();
        C0DX.A08(562284532, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA00 = ECL.A00(this, 207519859);
        A04(this);
        super.onPause();
        C0DX.A08(110036906, iA00);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-2032056678);
        super.onResume();
        A01();
        C0DX.A08(-1253321473, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelableArrayList("selected_user_list_key", AnonymousClass001.A0v(this.A0W));
        bundle.putParcelable("group_creation_params", this.A0D);
        bundle.putParcelable("participants_thread_key", this.A0E);
        Integer num = this.A0M;
        if (num != null) {
            bundle.putInt("two_step_flow_current_step_key", num.intValue());
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b1  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws NumberFormatException {
        boolean zA1X;
        EVk eVkA01;
        super.onViewCreated(view, bundle);
        C43961wV c43961wVA0e = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b098f);
        c43961wVA0e.A02 = new C35866H5e(this, 2);
        c43961wVA0e.A04();
        if (ECG.A1X(this.A0C)) {
            Long.parseLong(this.A0C.A09);
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = this.A0L.iterator();
            while (it.hasNext()) {
                builder.add((Object) ECG.A0S(this.A0F, C18N.A0Z(it).A0n));
            }
            builder.build();
        }
        if (getChildFragmentManager().A0a("msgr_create_group_fragment") == null) {
            boolean zA1X2 = ECG.A1X(this.A0C);
            ImmutableList immutableList = this.A0L;
            if (zA1X2) {
                EnumC36031h3 enumC36031h3 = EnumC36031h3.A0B;
                CreateGroupFragmentParams createGroupFragmentParams = this.A0C;
                eVkA01 = EVk.A01(enumC36031h3, createGroupFragmentParams, immutableList, createGroupFragmentParams.A09);
            } else {
                CreateGroupFragmentParams createGroupFragmentParams2 = this.A0C;
                eVkA01 = EVk.A01(createGroupFragmentParams2.A00, createGroupFragmentParams2, immutableList, null);
            }
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0S(eVkA01, "msgr_create_group_fragment", R.id._name_removed__res_0x7f0b098b);
            c0a7A0L.A06();
        }
        if (!AbstractC93744aC.A1S(this)) {
            CreateGroupFragmentParams createGroupFragmentParams3 = this.A0C;
            zA1X = !createGroupFragmentParams3.A0L ? ECG.A1X(createGroupFragmentParams3) : true;
        }
        ViewStub viewStub = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0987);
        int i = C01932._name_removed__res_0x7f1e0469;
        if (zA1X) {
            i = C01932._name_removed__res_0x7f1e046a;
        }
        viewStub.setLayoutResource(i);
        this.A0K = C43961wV.A00(viewStub);
        C34334GIq c34334GIq = this.A08;
        FbUserSession fbUserSession = this.A05;
        AnonymousClass066.A00(fbUserSession);
        C43961wV c43961wV = this.A0K;
        C33762FvI c33762FvI = new C33762FvI(this);
        ArrayList arrayList = this.A0W;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        InterfaceC36346HOx interfaceC36346HOx = (InterfaceC36346HOx) (zA1X ? this.A0R : this.A0S).get();
        ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this, 45);
        AbstractC272018e.A0F(c34334GIq.A04);
        try {
            C30464EOo c30464EOo = new C30464EOo();
            c30464EOo.A03 = ImmutableList.m410of();
            c30464EOo.A00 = fbUserSession;
            c30464EOo.A0D(true);
            c30464EOo.A02 = interfaceC36346HOx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c34334GIq.A01 = c30464EOo;
            c30464EOo.A03 = C34334GIq.A00(immutableListCopyOf);
            c34334GIq.A01.A01 = c33762FvI;
            c43961wV.A02 = new C35867H5f(viewOnClickListenerC34510GaiA00, fbUserSession, c34334GIq, zA1X);
            if (!AbstractC93744aC.A1S(this)) {
                CreateGroupFragmentParams createGroupFragmentParams4 = this.A0C;
                if (!createGroupFragmentParams4.A0L && !ECG.A1X(createGroupFragmentParams4)) {
                    FabView fabView = (FabView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0989);
                    this.A0J = fabView;
                    ViewOnClickListenerC34510Gai.A01(fabView, this, 46);
                }
            }
            arrayList.addAll(this.A0L);
            this.A0D.A00(ImmutableList.copyOf((Collection) arrayList));
            A03();
            if (ECG.A1X(this.A0C)) {
                C0M4 c0m4 = this.A0P;
                ((FX4) c0m4.get()).A02 = new C33761FvH(this);
                FX4 fx4 = (FX4) c0m4.get();
                FbUserSession fbUserSession2 = this.A05;
                AnonymousClass066.A00(fbUserSession2);
                String str = this.A0C.A09;
                boolean zA1X3 = AbstractC165627oS.A1X(1, fbUserSession2, str);
                C32708FZn c32708FZn = (C32708FZn) C273418w.A0D(fx4.A01);
                G0I g0i = new G0I(fbUserSession2, fx4);
                if (str.length() != 0) {
                    C34627Gcd c34627Gcd = c32708FZn.A03;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("group_id", str);
                    graphQlQueryParamSetA0U.A05(C18M.A00(545), 40);
                    C84783ws c84783ws = new C84783ws(C31272Ejs.class, null, "AssociatedGroupQuery", null, "fbandroid", null, 2078851832, zA1X3 ? 1 : 0, 1901344594L, 1901344594L, zA1X3, true);
                    AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
                    C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
                    ECI.A1K(c84793wtA07);
                    c84793wtA07.A01 = AbstractC93744aC.A0C(c34627Gcd);
                    AbstractC93734aB.A1N(c84793wtA07, 1699980486824338L);
                    C1OB c1obA02 = C1O9.A02(fbUserSession2);
                    AbstractC93734aB.A1N(c84793wtA07, 1699980486824338L);
                    C273418w.A0J(c32708FZn.A02, new EGA(22, g0i, c32708FZn, fbUserSession2), AbstractC119455kA.A00(c1obA02.A06(c84793wtA07)));
                }
            }
            if (this.A0C.A0L) {
                ((C34665GdJ) this.A0V.get()).A02 = new EXl(this, 5);
            }
            this.A0X.get();
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}

package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.oxygen.preloads.integration.install.layout.LayoutFeatures;
import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.tiles.UserTileView;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class CHM extends AbstractC37359Hoh {
    public static final String __redex_internal_original_name = "InstallFragmentBase";
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final InterfaceC30141EAb A01 = new C28303DTx();
    public Function0 A00 = C29689Dwi.A01(this, 30);

    public CHM() {
        Integer num = C0RG.A0C;
        this.A03 = C29689Dwi.A00(num, this, 29);
        this.A02 = C29689Dwi.A00(num, this, 28);
        C29689Dwi c29689DwiA01 = C29689Dwi.A01(this, 31);
        C0K4 c0k4A00 = C29689Dwi.A00(num, C29689Dwi.A01(this, 36), 37);
        this.A04 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A00, 38), c29689DwiA01, C29679DwY.A00(c0k4A00, null, 20), AbstractC93734aB.A1G(C23105AxC.class));
        C29689Dwi c29689DwiA012 = C29689Dwi.A01(this, 32);
        C0K4 c0k4A002 = C29689Dwi.A00(num, C29689Dwi.A01(this, 39), 40);
        this.A05 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A002, 41), c29689DwiA012, C29679DwY.A00(c0k4A002, null, 21), AbstractC93734aB.A1G(C23133Axk.class));
    }

    public static BSh A05() {
        return new BSh(C01932._name_removed__res_0x7f1e0362, C01942._name_removed__res_0x7f1f001f, R.id._name_removed__res_0x7f0b08f6, 2);
    }

    public static P1K A06() {
        return new P1K(2132019750, 2132019747, 2132019746, 2132019745, 1);
    }

    public static C23929BRg A07(Fragment fragment) {
        return new C23929BRg(2132018647, 2132018644, 2132018645, 2132018646, C41601rw.A02.A03(fragment.getContext(), EnumC41571rt.A0z), 0);
    }

    public static String A08(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "INSTALLABLE";
            case 2:
                return "NOT_INSTALLABLE_BY_OXYGEN";
            case 3:
                return "APP_INSTALLED";
            case 4:
                return "NOT_INSTALLABLE_BY_OXYGEN_SDK";
            case 5:
                return "AM_DISABLED";
            case 6:
                return "IN_DISABLED";
            case 7:
                return "NOT_PRELOADED";
            default:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
    }

    public static final void A09(CHM chm) {
        int i = ((C23133Axk) chm.A05.getValue()).A01.A00;
        if (i > 0) {
            if (i > 1) {
                C27316CsW c27316CsW = (C27316CsW) chm.A03.getValue();
                CHM chm2 = c27316CsW.A01;
                if (c27316CsW.A04) {
                    chm2.A0z();
                    return;
                } else if (!chm2.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    AbstractC22355AkG.A0E(chm2).launchWhenStarted(new C22556Anb(chm2, c27316CsW, (InterfaceC09350Kg) null, 46));
                    return;
                } else {
                    AbstractC42681u7.A02(null, null, new C22556Anb(chm2, c27316CsW, (InterfaceC09350Kg) null, 47), LifecycleKt.getCoroutineScope(chm2.getLifecycle()), 3);
                    return;
                }
            }
            C03R c03rA00 = AbstractC26539CfN.A00(chm.getContext(), chm.A12());
            AbstractC22353AkE.A0k(chm.A04).A01(new CDG(chm.A14(), C05A.A0D(C18N.A17("isLaunched", String.valueOf(AnonymousClass001.A1U(c03rA00.first))), C18N.A17("reason", c03rA00.second), chm.A17())));
        }
        chm.A0z();
    }

    public static final void A0A(CHM chm, ErrorType errorType) {
        String str;
        String str2;
        String str3;
        C111455Kn c111455Kn;
        FragmentActivity activity;
        Integer numA14 = chm.A14();
        C03R c03rA17 = chm.A17();
        String strName = errorType.name();
        Map mapA0D = C05A.A0D(c03rA17, C18N.A17("errorType", strName));
        C24750yX.A0G(numA14, 1);
        CDC cdc = new CDC(null, C0RG.A1O, C0RG.A01, numA14, "fallback_due_to_error", null, mapA0D, 48);
        cdc.A00 = numA14;
        cdc.A01 = mapA0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22353AkE.A0k(chm.A04).A01(cdc);
        C23105AxC c23105AxCA0k = AbstractC22353AkE.A0k(chm.A04);
        InterfaceC30052E6p interfaceC30052E6p = chm instanceof CDA ? ((CDA) chm).A02 : chm instanceof CD3 ? ((CD3) chm).A01 : chm instanceof CD2 ? ((CD2) chm).A01 : ((CD1) chm).A01;
        String strA00 = c23105AxCA0k.A08.A00();
        C24750yX.A0C(strA00);
        C34415GQg c34415GQg = c23105AxCA0k.A00;
        C28300DTu c28300DTu = (C28300DTu) interfaceC30052E6p;
        switch (c28300DTu.f1355$t) {
            case 0:
                Fragment fragment = (Fragment) c28300DTu.A00;
                FragmentActivity activity2 = fragment.getActivity();
                if (activity2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MZH mzh = (MZH) C28231Dh.A01(activity2, 132487);
                str = c34415GQg.A04;
                C24750yX.A0C(str);
                str2 = c34415GQg.A03;
                str3 = c34415GQg.A00;
                String str4 = c34415GQg.A02;
                C24750yX.A0C(str4);
                mzh.A02(str, str2, str3, str4, AbstractC10760Rg.A0Z("fb_bottomsheet_", strName));
                c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                activity = fragment.getActivity();
                if (activity == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            case 1:
                Fragment fragment2 = (Fragment) c28300DTu.A00;
                FragmentActivity activity3 = fragment2.getActivity();
                if (activity3 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                MZH mzh2 = (MZH) C28231Dh.A01(activity3, 132487);
                str = c34415GQg.A04;
                C24750yX.A0C(str);
                str2 = c34415GQg.A03;
                str3 = c34415GQg.A00;
                String str5 = c34415GQg.A02;
                C24750yX.A0C(str5);
                mzh2.A02(str, str2, str3, str5, AbstractC10760Rg.A0Z("fb_fullscreen_", strName));
                c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                activity = fragment2.getActivity();
                if (activity == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                break;
            case 2:
                FragmentActivity activity4 = ((Fragment) c28300DTu.A00).getActivity();
                if (activity4 != null) {
                    C111455Kn.A03(activity4, (C111455Kn) AbstractC272018e.A05(67683), strA00, c34415GQg.A04, c34415GQg.A00, c34415GQg.A03, 1);
                }
                chm.A0z();
            default:
                C111455Kn c111455Kn2 = (C111455Kn) AbstractC272018e.A05(67683);
                FragmentActivity activity5 = ((Fragment) c28300DTu.A00).getActivity();
                if (activity5 == null) {
                    throw C18N.A0j();
                }
                c111455Kn2.A07(activity5, strA00, c34415GQg.A04, c34415GQg.A00, c34415GQg.A03);
                chm.A0z();
        }
        c111455Kn.A07(activity, strA00, str, str3, str2);
        chm.A0z();
    }

    public static final void A0B(CHM chm, InterfaceC09800Mt interfaceC09800Mt) {
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(chm);
        int i = ((BSh) chm.A11().A01).A00;
        if (interfaceC09800Mt.BYW(c0x0A0C.A0X(i))) {
            return;
        }
        C0A7 c0a7A0H = AbstractC22360AkL.A0H(chm);
        c0a7A0H.A0G(null, AbstractC069308o.A00(interfaceC09800Mt), i);
        c0a7A0H.A06();
    }

    @Override // p000X.C09Z
    public int A0w() {
        return ((BSh) A11().A01).A02;
    }

    @Override // p000X.AbstractC37359Hoh, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        return new CHL(requireContext(), this, A0w());
    }

    public BSZ A11() {
        return this instanceof CD5 ? ((CD5) this).A00 : this instanceof CD9 ? ((CD9) this).A00 : this instanceof CD8 ? ((CD8) this).A02 : this instanceof CD7 ? ((CD7) this).A00 : this instanceof CD6 ? ((CD6) this).A00 : this instanceof CD3 ? ((CD3) this).A00 : this instanceof CD2 ? ((CD2) this).A00 : ((CD1) this).A00;
    }

    public AbstractC26202CYj A12() {
        return this instanceof CD5 ? ((CD5) this).A01 : this instanceof CD9 ? ((CD9) this).A01 : this instanceof CD8 ? ((CD8) this).A03 : this instanceof CD7 ? ((CD7) this).A01 : this instanceof CD6 ? ((CD6) this).A01 : this instanceof CD3 ? ((CD3) this).A03 : this instanceof CD2 ? ((CD2) this).A02 : ((CD1) this).A02;
    }

    public EAN A13() {
        return this instanceof CDA ? ((CDA) this).A04 : ((CD4) this).A03;
    }

    public final Integer A14() {
        Fragment fragmentA0X = AbstractC22355AkG.A0C(this).A0X(((BSh) A11().A01).A00);
        Class<?> cls = fragmentA0X != null ? fragmentA0X.getClass() : null;
        if (!C24750yX.areEqual(cls, CHM.class)) {
            if (C24750yX.areEqual(cls, C23070Awb.class)) {
                return C0RG.A00;
            }
            if (C24750yX.areEqual(cls, C23068AwZ.class)) {
                return C0RG.A01;
            }
            if (C24750yX.areEqual(cls, C23069Awa.class)) {
                return C0RG.A0Y;
            }
            if (C24750yX.areEqual(cls, C23067AwY.class)) {
                return C0RG.A0N;
            }
            if (C24750yX.areEqual(cls, C23066AwX.class)) {
                return C0RG.A0C;
            }
        }
        return C0RG.A0j;
    }

    public String A15() {
        return this instanceof CD5 ? "M4A_Fb4aInstallValuePropsScreen" : this instanceof CD9 ? ((CD9) this).A02 : this instanceof CD8 ? "M4A_Fb4aInstallProfileFullScreen" : ((this instanceof CD7) || (this instanceof CD6)) ? "M4A_Fb4aInstallFullScreen" : this instanceof CD3 ? ((CD3) this).A04 : this instanceof CD2 ? "FB4A_BarcelonaInstallFullScreen" : "FB4A_ThreadsInstallBottomSheet";
    }

    public final LinkedHashMap A16() {
        Bundle bundle;
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (bundle = bundle2.getBundle("flow_ids")) == null) {
            bundle = new Bundle(0);
        }
        Set<String> setKeySet = bundle.keySet();
        C24750yX.A0C(setKeySet);
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(setKeySet));
        Iterator<String> it = setKeySet.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C24750yX.A0F(strA0h);
            Integer numValueOf = Integer.valueOf(Integer.parseInt(strA0h));
            Object obj = bundle.get(strA0h);
            C24750yX.A0K(obj, AbstractC44809L6o.A00(0));
            linkedHashMapA0s.put(numValueOf, obj);
        }
        return linkedHashMapA0s;
    }

    public final C03R A17() {
        return C18N.A17("supportStatus", A08(AbstractC22353AkE.A0k(this.A04).A0A));
    }

    public void A18(View view) throws Resources.NotFoundException {
        String strA0l;
        Resources resourcesA05;
        int i;
        if (this instanceof CDA) {
            CDA cda = (CDA) this;
            if (cda instanceof CD8) {
                CD8 cd8 = (CD8) cda;
                C0K4 c0k4 = ((CDA) cd8).A05;
                if (C18N.A08(AbstractC22353AkE.A0j(c0k4), 72624031505712677L) > 0 && C18N.A08(AbstractC22353AkE.A0j(c0k4), 72624031505712677L) != 1) {
                    UserTileView userTileView = (UserTileView) view.findViewById(R.id._name_removed__res_0x7f0b1222);
                    view.findViewById(R.id._name_removed__res_0x7f0b0d29).setVisibility(8);
                    userTileView.setVisibility(0);
                    if (C18N.A08(AbstractC22353AkE.A0j(c0k4), 72624031505712677L) == 2) {
                        PicSquare picSquare = cd8.A00;
                        userTileView.A03(picSquare != null ? new C53512a1(null, null, picSquare, EnumC53502a0.PIC_SQUARE, null, EnumC51172Oe.A0D, null, 0) : null);
                        c0k4.getValue();
                        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0D;
                        C0M4 c0m4 = userTileView.A00;
                        Preconditions.checkNotNull(c0m4);
                        C53472Zx c53472Zx = (C53472Zx) c0m4.get();
                        C53612aB c53612aB = C53612aB.A0C;
                        C53622aC c53622aC = new C53622aC();
                        c53622aC.A01(c53472Zx.A0G);
                        c53622aC.A00(enumC51172Oe, R.mipmap.f_logo_blue);
                        c53472Zx.A0G = new C53612aB(c53622aC);
                        C53472Zx.A02(c53472Zx);
                    } else if (C18N.A08(AbstractC22353AkE.A0j(c0k4), 72624031505712677L) == 3) {
                        PicSquare picSquare2 = cd8.A00;
                        userTileView.A03(picSquare2 != null ? C53512a1.A05(picSquare2) : null);
                    }
                }
                if (C18N.A08(AbstractC22353AkE.A0j(c0k4), 72624031505647140L) > 0) {
                    TextView textView = (TextView) view.findViewById(R.id._name_removed__res_0x7f0b1707);
                    if (C18N.A08(AbstractC22353AkE.A0j(c0k4), 72624031505647140L) != 1) {
                        if (C18N.A08(AbstractC22353AkE.A0j(c0k4), 72624031505647140L) == 2) {
                            strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A05(cd8), cd8.A01, 2132022467);
                        } else if (C18N.A08(AbstractC22353AkE.A0j(c0k4), 72624031505647140L) == 3) {
                            resourcesA05 = AbstractC93744aC.A05(cd8);
                            i = 2132022468;
                        } else {
                            strA0l = "";
                        }
                        textView.setText(strA0l);
                    }
                    resourcesA05 = AbstractC93744aC.A05(cd8);
                    i = 2132022466;
                    strA0l = resourcesA05.getString(i);
                    textView.setText(strA0l);
                }
            }
        }
    }

    public final boolean A19() {
        BSZ bszA11 = A11();
        InterfaceC09800Mt interfaceC09800Mt = (InterfaceC09800Mt) ((BSP) bszA11.A03).A04;
        if (!interfaceC09800Mt.BYW(AbstractC22355AkG.A0C(this).A0X(((BSh) bszA11.A01).A00))) {
            return false;
        }
        AbstractC22353AkE.A0k(this.A04).A01(CDX.A00);
        return C0X0.A0S(AbstractC22355AkG.A0C(this), AbstractC069308o.A00(interfaceC09800Mt).getName(), -1, 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00a9, code lost:
    
        if (r1.equals(r0) != false) goto L124;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00c0  */
    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttach(Context context) throws OxInstallSdkException {
        LayoutFeatures layoutFeatures;
        String strA00;
        int i;
        Parcelable.Creator creator;
        int i2 = 0;
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        Bundle bundle = this.mArguments;
        if (bundle != null) {
            Object objA0r = AbstractC22355AkG.A0r(LayoutFeatures.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(LayoutFeatures.class);
            }
            layoutFeatures = (LayoutFeatures) AbstractC22358AkJ.A0I(bundle, creator, LayoutFeatures.class, "features");
            if (layoutFeatures == null) {
                layoutFeatures = LayoutFeatures.A04;
            }
        }
        C0K4 c0k4 = this.A05;
        C23133Axk c23133Axk = (C23133Axk) c0k4.getValue();
        String str = layoutFeatures.A02;
        C25799CDl c25799CDl = null;
        if (str != null && str.equals(AnonymousClass000.A00(65))) {
            if (str.isEmpty()) {
                throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName cannot be empty");
            }
            switch (str.hashCode()) {
                case -1914449536:
                    if (str.equals("com.facebook.mlite")) {
                        i2 = 2;
                        c25799CDl = new C25799CDl(i2);
                        break;
                    }
                    throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName isn't supported");
                case -1547699361:
                    if (str.equals("com.whatsapp")) {
                        i2 = 7;
                        c25799CDl = new C25799CDl(i2);
                        break;
                    }
                    throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName isn't supported");
                case -662003450:
                    if (str.equals(AnonymousClass000.A00(20))) {
                        i2 = 4;
                        c25799CDl = new C25799CDl(i2);
                        break;
                    }
                    throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName isn't supported");
                case -122760062:
                    i2 = 6;
                    c25799CDl = new C25799CDl(i2);
                    break;
                case 419128298:
                    strA00 = AnonymousClass000.A00(28);
                    break;
                case 714499313:
                    strA00 = "com.facebook.katana";
                    break;
                case 908042537:
                    if (str.equals(AnonymousClass000.A00(118))) {
                        i = 1;
                        c25799CDl = new C25799CDl(i);
                        break;
                    }
                    throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName isn't supported");
                case 908140028:
                    if (str.equals("com.facebook.orca")) {
                        i = 3;
                        c25799CDl = new C25799CDl(i);
                        break;
                    }
                    throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName isn't supported");
                case 960643064:
                    if (str.equals(AnonymousClass000.A00(44))) {
                        i = 8;
                        c25799CDl = new C25799CDl(i);
                        break;
                    }
                    throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName isn't supported");
                case 2095523191:
                    if (str.equals(AnonymousClass000.A00(66))) {
                        i = 5;
                        c25799CDl = new C25799CDl(i);
                        break;
                    }
                    throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName isn't supported");
                default:
                    throw new OxInstallSdkException(ErrorType.INTERNAL_UNRECOVERABLE, "packageName isn't supported");
            }
        }
        c23133Axk.A02 = c25799CDl;
        c23133Axk.A03 = layoutFeatures.A01;
        c23133Axk.A01 = layoutFeatures.A00;
        C0K4 c0k42 = this.A04;
        C23105AxC c23105AxCA0k = AbstractC22353AkE.A0k(c0k42);
        Bundle bundle2 = this.mArguments;
        c23105AxCA0k.A00 = C34415GQg.A00(bundle2 != null ? bundle2.getBundle("utm") : null);
        DGL.A00(this, AbstractC22353AkE.A0k(c0k42).A03, new C29977E3s(this, 4), 119);
        AbstractC26202CYj abstractC26202CYj = ((C23133Axk) c0k4.getValue()).A02;
        if (abstractC26202CYj != null) {
            C29679DwY c29679DwYA00 = C29679DwY.A00(this, abstractC26202CYj, 19);
            C0K4 c0k4A00 = C29689Dwi.A00(C0RG.A0C, C29689Dwi.A01(this, 33), 34);
            ViewModelLazy viewModelLazyA0C = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A00, 35), c29679DwYA00, C29679DwY.A00(c0k4A00, null, 18), AbstractC93734aB.A1G(CDB.class));
            C23105AxC c23105AxC = (C23105AxC) viewModelLazyA0C.getValue();
            Bundle bundle3 = this.mArguments;
            c23105AxC.A00 = C34415GQg.A00(bundle3 != null ? bundle3.getBundle("utm") : null);
            DGL.A00(this, ((C23105AxC) viewModelLazyA0C.getValue()).A03, new C29977E3s(this, 5), 119);
            DGL.A00(this, ((C23105AxC) viewModelLazyA0C.getValue()).A07, C29919E1m.A00, 119);
        }
        QOE qoe = (QOE) (this instanceof CDA ? ((CDA) this).A07 : ((CD4) this).A05).getValue();
        if (qoe != null) {
            DGL.A00(this, qoe.A00, new C29977E3s(this, 7), 119);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        QR8 qr8;
        View viewInflate;
        int i;
        int iA02 = C0DX.A02(826149329);
        C24750yX.A0G(layoutInflater, 0);
        switch (A14().intValue()) {
            case 0:
                qr8 = CDP.A00;
                break;
            case 1:
                qr8 = CDT.A00;
                break;
            case 2:
                qr8 = CDH.A00;
                break;
            case 3:
                qr8 = CDJ.A00;
                break;
            case 4:
                qr8 = CDY.A00;
                break;
            default:
                qr8 = CDO.A00;
                break;
        }
        AbstractC22353AkE.A0k(this.A04).A01(qr8);
        C0K4 c0k4 = this.A04;
        int iIntValue = AbstractC22353AkE.A0k(c0k4).A0A.intValue();
        if (iIntValue != 1) {
            viewInflate = null;
            EAN eanA13 = A13();
            if (iIntValue != 3) {
                eanA13.DBI("OxygenInstallSDK_SupportStatus", AbstractC10760Rg.A0Z("Fallback on supportStatus = ", A08(AbstractC22353AkE.A0k(c0k4).A0A)));
                A0A(this, ErrorType.INTERNAL_UNRECOVERABLE);
                i = -548204524;
            } else {
                eanA13.DBI("OxygenInstallSDK_AppInstalled", "Install isn't needed since app is already installed");
                A09(this);
                i = -748115519;
            }
        } else {
            viewInflate = layoutInflater.inflate(((BSh) A11().A01).A01, viewGroup, false);
            i = -1734357711;
        }
        C0DX.A08(i, iA02);
        return viewInflate;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        QR8 c25788CDa;
        C24750yX.A0G(dialogInterface, 0);
        Integer numA14 = A14();
        int iIntValue = numA14.intValue();
        C03R c03rA17 = A17();
        switch (iIntValue) {
            case 0:
                c25788CDa = new C25793CDf(C03S.A01(c03rA17));
                break;
            case 1:
                c25788CDa = new C25796CDi(C03S.A01(c03rA17));
                break;
            case 2:
                c25788CDa = new C25788CDa(C03S.A01(c03rA17));
                break;
            case 3:
                c25788CDa = new C25791CDd(C03S.A01(c03rA17));
                break;
            case 4:
                c25788CDa = new C25789CDb(C03S.A01(c03rA17));
                break;
            default:
                Map mapA01 = C03S.A01(c03rA17);
                CDD cdd = new CDD(C25797CDj.A00, C0RG.A1G, C0RG.A00, numA14, "screen_closed", null, mapA01, 32);
                cdd.A00 = numA14;
                cdd.A01 = mapA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25788CDa = cdd;
                break;
        }
        AbstractC22353AkE.A0k(this.A04).A01(c25788CDa);
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        try {
            A0B(this, ((C23911BQo) A11().A06).A05);
            DGL.A00(this, AbstractC22353AkE.A0k(this.A04).A07, new C29977E3s(this, 6), 119);
        } catch (Throwable th) {
            A13().softReport("OxygenInstallSDK_UnexpectedException", th);
            A0A(this, ErrorType.INTERNAL_UNRECOVERABLE);
        }
    }
}

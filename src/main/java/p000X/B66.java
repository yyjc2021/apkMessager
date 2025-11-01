package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.customization.emoji.fragment.EmojiCustomizationPickerFragment;
import com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.hotlike.model.LikeIconCustomizationPickerParams;
import com.facebook.xapp.messaging.composer.theme.customization.model.ThemeCustomizationPickerParams;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B66 extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "CustomizeChatFragment";
    public int A00;
    public LithoView A01;
    public List A02;
    public FbUserSession A03;
    public B53 A04;
    public EmojiCustomizationPickerFragment A05;
    public ThemeCustomizationPickerFragment A06;
    public InterfaceC30151EAl A07;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C273418w A08 = C273518x.A00(66149);
    public final C273418w A09 = AbstractC22354AkF.A0D();
    public final C273418w A0A = C273318u.A00(67373);
    public final C149576xw A0G = new C149576xw();

    public B66() {
        Integer num = C0RG.A0C;
        this.A0D = C22475AmF.A06(num, this, 36);
        this.A0E = C22475AmF.A06(num, this, 37);
        this.A0F = C22475AmF.A06(num, this, 38);
        this.A0C = C22475AmF.A06(num, this, 35);
        this.A0B = C22475AmF.A06(num, this, 34);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01be  */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment] */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.facebook.messaging.msys.thread.customization.emoji.fragment.EmojiCustomizationPickerFragment] */
    /* JADX WARN: Type inference failed for: r4v12, types: [androidx.fragment.app.Fragment, com.facebook.messaging.msys.thread.customization.emoji.fragment.EmojiCustomizationPickerFragment] */
    /* JADX WARN: Type inference failed for: r4v13, types: [X.B53] */
    /* JADX WARN: Type inference failed for: r4v14, types: [X.B53, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(B66 b66, int i) {
        ?? A00;
        InterfaceC90164Io interfaceC90164IoA00;
        long j;
        boolean z;
        b66.A00 = i;
        List list = b66.A02;
        if (list == null) {
            C24750yX.A0O("eligibleTabs");
            throw C0RU.createAndThrow();
        }
        CLW clw = (CLW) list.get(i);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(b66);
        C273418w.A0G(b66.A0A);
        C0K4 c0k4 = b66.A0E;
        CompositeThreadThemeInfo compositeThreadThemeInfoAfc = ((ThreadSummary) c0k4.getValue()).Afc();
        C24750yX.A0C(compositeThreadThemeInfoAfc);
        ThreadThemeInfo threadThemeInfoA00 = C113965Wh.A00(migColorSchemeA0V, compositeThreadThemeInfoAfc);
        C0K4 c0k42 = b66.A0B;
        long jA0C = AbstractC22358AkJ.A0C(c0k42) != -1 ? AbstractC22358AkJ.A0C(c0k42) : threadThemeInfoA00.A0S;
        int iOrdinal = clw.ordinal();
        if (iOrdinal == 0) {
            A00 = b66.A06;
            if (A00 == 0) {
                ImmutableList.m410of();
                ImmutableList immutableListM410of = ImmutableList.m410of();
                C2N6.A07(immutableListM410of, "themeOptions");
                ThreadThemeInfo threadThemeInfo = (jA0C == -1 || threadThemeInfoA00.A0S != -1) ? threadThemeInfoA00 : null;
                C0K4 c0k43 = b66.A0D;
                ThemeCustomizationPickerParams themeCustomizationPickerParams = new ThemeCustomizationPickerParams((ThreadKey) c0k43.getValue(), threadThemeInfo, immutableListM410of, jA0C);
                boolean zA15 = ((ThreadKey) c0k43.getValue()).A15();
                C0M4 c0m4 = b66.A08.A00;
                C131156Fa c131156Fa = (C131156Fa) c0m4.get();
                InterfaceC90164Io interfaceC90164IoA002 = C131156Fa.A00(c131156Fa);
                if (zA15) {
                    if (!C18N.A1X(interfaceC90164IoA002, 36323045228826412L)) {
                        interfaceC90164IoA00 = C131156Fa.A00(c131156Fa);
                        j = 36323045230399291L;
                        if (C18N.A1X(interfaceC90164IoA00, j)) {
                        }
                    }
                    z = true;
                    if (!b66.A02()) {
                    }
                    String str = (String) b66.A0F.getValue();
                    if (C18N.A1X(C131156Fa.A00((C131156Fa) c0m4.get()), !((ThreadKey) c0k43.getValue()).A15() ? 36323045228760875L : 36323045228891949L)) {
                    }
                } else {
                    if (!C18N.A1X(interfaceC90164IoA002, 36323045228695338L)) {
                        interfaceC90164IoA00 = C131156Fa.A00(c131156Fa);
                        j = 36323045230333754L;
                        if (C18N.A1X(interfaceC90164IoA00, j)) {
                            z = false;
                            String str2 = (String) b66.A0F.getValue();
                            if (C18N.A1X(C131156Fa.A00((C131156Fa) c0m4.get()), !((ThreadKey) c0k43.getValue()).A15() ? 36323045228760875L : 36323045228891949L)) {
                                boolean z2 = b66.A02();
                                A00 = AbstractC26457Cdr.A00(themeCustomizationPickerParams, null, str2, z, false, false, z2, true, true, true);
                                b66.A06 = A00;
                            }
                        }
                    }
                    z = true;
                    if (!b66.A02()) {
                    }
                    String str22 = (String) b66.A0F.getValue();
                    if (C18N.A1X(C131156Fa.A00((C131156Fa) c0m4.get()), !((ThreadKey) c0k43.getValue()).A15() ? 36323045228760875L : 36323045228891949L)) {
                    }
                }
            }
        } else if (iOrdinal == 1) {
            A00 = b66.A05;
            ThreadCustomization threadCustomizationBIp = ((ThreadSummary) c0k4.getValue()).BIp();
            C24750yX.A0C(threadCustomizationBIp);
            String str3 = threadCustomizationBIp.A02;
            BasicEmoji basicEmojiA03 = C24750yX.areEqual(str3, ThreadCustomization.A03.A02) ? null : C2IP.A03((C2IP) AbstractC165627oS.A0y(b66.A09), str3);
            if (A00 == 0) {
                ImmutableList.m410of();
                int iAXN = migColorSchemeA0V.AXN();
                ImmutableList immutableList = (ImmutableList) b66.A0G.A00.getValue();
                C2N6.A07(immutableList, AbstractC93724aA.A00(145));
                boolean z3 = threadCustomizationBIp.A01 != null;
                ThreadKey threadKey = (ThreadKey) b66.A0D.getValue();
                C2N6.A07(threadKey, "threadKey");
                LikeIconCustomizationPickerParams likeIconCustomizationPickerParams = new LikeIconCustomizationPickerParams(threadKey, basicEmojiA03, immutableList, iAXN, true, z3, true, ((Capabilities) b66.A0C.getValue()).A00(293), true);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("args_picker_params_model", likeIconCustomizationPickerParams);
                A00 = new EmojiCustomizationPickerFragment();
                A00.setArguments(bundleA0G);
                b66.A05 = A00;
            }
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            A00 = b66.A04;
            if (A00 == 0) {
                ThreadKey threadKey2 = (ThreadKey) b66.A0D.getValue();
                C24750yX.A0G(threadKey2, 0);
                Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey2);
                bundleA0A.putString("entry_point_key", "thread details");
                bundleA0A.putParcelable("prefilled_magic_word_key", null);
                bundleA0A.putBoolean("hide_title_bar", true);
                A00 = new B53();
                A00.setArguments(bundleA0A);
                b66.A04 = A00;
            }
        }
        Fragment fragment = (Fragment) A00;
        C0A7 c0a7A0H = AbstractC22360AkL.A0H(b66);
        if (!fragment.isAdded()) {
            c0a7A0H.A0P(fragment, R.id._name_removed__res_0x7f0b062c);
        }
        c0a7A0H.A06();
    }

    private final boolean A02() {
        if (((Capabilities) this.A0C.getValue()).A00(281)) {
            return true;
        }
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession != null) {
            return C18N.A1X(((GE9) C1C7.A05(fbUserSession, 81932)).A00, 72343359687763850L);
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        C24750yX.A0G(interfaceC30151EAl, 0);
        this.A07 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(42162888);
        C24750yX.A0G(layoutInflater, 0);
        this.A03 = C18P.A0L(this);
        CLW[] clwArrValues = CLW.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (CLW clw : clwArrValues) {
            if (((Capabilities) this.A0C.getValue()).A00(clw.requireCapability)) {
                arrayListA0t.add(clw);
            }
        }
        this.A02 = arrayListA0t;
        if (arrayListA0t.isEmpty()) {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("No eligible tabs found");
            C0DX.A08(-210091382, iA02);
            throw illegalStateExceptionA0P;
        }
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0171, false);
        C0DX.A08(-1683505187, iA02);
        return viewA0F;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putInt("selected_tab", this.A00);
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC30151EAl interfaceC30151EAl = this.A07;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132034258);
        }
        this.A01 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b062b);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        int i = bundle != null ? bundle.getInt("selected_tab", this.A00) : 0;
        this.A00 = i;
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            List list = this.A02;
            if (list == null) {
                C24750yX.A0O("eligibleTabs");
                throw C0RU.createAndThrow();
            }
            DST dst = new DST(this, 3);
            C24750yX.A0G(migColorSchemeA0V, 3);
            C24350BeN c24350BeN = new C24350BeN();
            c24350BeN.A00 = i;
            c24350BeN.A03 = list;
            c24350BeN.A01 = migColorSchemeA0V;
            c24350BeN.A02 = dst;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24350BeN);
        }
        A01(this, this.A00);
    }
}

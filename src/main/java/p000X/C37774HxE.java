package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.HxE */
/* loaded from: classes8.dex */
public final class C37774HxE extends C62082rd {
    public FrameLayout A00;
    public FbUserSession A01;
    public JT7 A02;
    public C41681s6 A03;
    public LithoView A04;
    public ImmutableSet A05;
    public static final String __redex_internal_original_name = "FbAvatarStickersListFragment";
    public static final CallerContext A0G = CallerContext.A0B(__redex_internal_original_name);
    public final C273418w A0C = C27791Ba.A01(this, 99750);
    public final C273418w A0E = C273318u.A00(115079);
    public final C273418w A0D = C273318u.A02(this, 98579);
    public final C273418w A09 = C27791Ba.A01(this, 115562);
    public final C273418w A0B = C273518x.A00(66011);
    public final C273418w A0A = C273318u.A02(this, 100761);
    public final C40587JKd A0F = new C40587JKd(this);
    public final C40589JKf A06 = new C40589JKf(this);
    public final C40591JKh A08 = new C40591JKh(this);
    public final C40590JKg A07 = new C40590JKg(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        ArrayList<String> stringArrayList;
        this.A01 = ((C19p) C273418w.A0D(this.A0B)).A05(this);
        Context contextRequireContext = requireContext();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        AbstractC272018e.A05(164054);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        JT7 jt7 = new JT7();
        jt7.A01 = fbUserSession;
        jt7.A00 = fragmentActivityRequireActivity;
        jt7.A03 = AbstractC22352AkD.A0L(fragmentActivityRequireActivity);
        ImmutableList.Builder builder = ImmutableList.builder();
        C41681s6 c41681s6 = jt7.A03;
        I1E i1eA00 = JCF.A00(c41681s6);
        AbstractC42040JuP.A0E(SY2.A1G, i1eA00, AbstractC42040JuP.A05(i1eA00, c41681s6, 2132022583));
        i1eA00.A02 = K09.A00(jt7, 21);
        builder.add((Object) new C40599JKq(i1eA00));
        C41681s6 c41681s62 = jt7.A03;
        I1E i1eA002 = JCF.A00(c41681s62);
        AbstractC42040JuP.A0E(SY2.A6M, i1eA002, AbstractC42040JuP.A05(i1eA002, c41681s62, 2132022582));
        i1eA002.A02 = K09.A00(jt7, 19);
        builder.add((Object) new C40599JKq(i1eA002));
        C41681s6 c41681s63 = jt7.A03;
        I1E i1eA003 = JCF.A00(c41681s63);
        AbstractC42040JuP.A0E(SY2.AHT, i1eA003, AbstractC42040JuP.A05(i1eA003, c41681s63, 2132022584));
        i1eA003.A02 = K09.A00(jt7, 20);
        builder.add((Object) new C40599JKq(i1eA003));
        C41681s6 c41681s64 = jt7.A03;
        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s64).A00(jt7.A00);
        jyrA00.A0C = JCH.A00(c41681s64).A0Q(builder.build());
        jyrA00.A0I = true;
        jt7.A02 = jyrA00.A01(JT7.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = jt7;
        C0M4 c0m4 = this.A0A.A00;
        ((InterfaceC44506Kxo) c0m4.get()).Cxb(new C34200GCd("StickersListGroupSectionSpec", 6.0f, 6.0f, 3));
        ((InterfaceC44506Kxo) c0m4.get()).ByW(contextRequireContext, this);
        C1F6 c1f6 = new C1F6();
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("new_stickers_template_ids")) != null) {
            c1f6.A07(stringArrayList);
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        C24750yX.A0C(immutableSetBuild);
        this.A05 = immutableSetBuild;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-1891684071);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01fb, viewGroup, false);
        Context contextRequireContext = requireContext();
        this.A03 = AbstractC22352AkD.A0L(contextRequireContext);
        this.A04 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0815);
        FrameLayout frameLayout = (FrameLayout) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0814);
        this.A00 = frameLayout;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(AbstractC22353AkE.A03(contextRequireContext, EnumC41571rt.A0I));
            LithoView lithoView = this.A04;
            if (lithoView == null) {
                str = "topSectionView";
            } else {
                C41681s6 c41681s6 = this.A03;
                if (c41681s6 == null) {
                    str = "componentContext";
                } else {
                    IT2 it2 = new IT2();
                    IGG igg = new IGG(it2, c41681s6, 0, 0);
                    str = "fbUserSession";
                    igg.A03 = new String[]{"fbUserSession", "listener", "showExitButton"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                    igg.A02 = bitSetA1D;
                    igg.A00 = it2;
                    igg.A01 = c41681s6;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession = this.A01;
                    if (fbUserSession != null) {
                        it2.A00 = fbUserSession;
                        bitSetA1D.set(0);
                        it2.A01 = this.A06;
                        bitSetA1D.set(1);
                        Bundle bundle2 = this.mArguments;
                        igg.A00.A02 = bundle2 == null ? false : bundle2.getBoolean(AbstractC44809L6o.A00(550), false);
                        BitSet bitSet = igg.A02;
                        bitSet.set(2);
                        AbstractC88894Cm.A05(bitSet, igg.A03, 3);
                        igg.A0D();
                        lithoView.A10(igg.A00);
                        FrameLayout frameLayout2 = this.A00;
                        if (frameLayout2 != null) {
                            frameLayout2.addView(((InterfaceC44506Kxo) C273418w.A0D(this.A0A)).Byl(contextRequireContext, this, new C40588JKe(this)));
                            C42028Ju8 c42028Ju8 = (C42028Ju8) C273418w.A0D(this.A09);
                            AvatarScubaLoggerParams avatarScubaLoggerParams = c42028Ju8.A01;
                            c42028Ju8.A0C("avatar_stickers_list", avatarScubaLoggerParams.A01, avatarScubaLoggerParams.A00);
                            C0DX.A08(-1235067577, iA02);
                            return viewInflate;
                        }
                        str = "listContainer";
                    }
                }
            }
        } else {
            str = "listContainer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1167496501);
        super.onPause();
        C273418w.A0G(this.A0D);
        C0DX.A08(779868632, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1418475788);
        super.onResume();
        C273418w.A0G(this.A0D);
        C0DX.A08(-969514981, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1211554202);
        super.onStart();
        LithoView lithoView = this.A04;
        if (lithoView == null) {
            C24750yX.A0O("topSectionView");
            throw C0RU.createAndThrow();
        }
        lithoView.postDelayed(new RunnableC42919KQx(lithoView), 500L);
        C0DX.A08(1423973974, iA02);
    }
}

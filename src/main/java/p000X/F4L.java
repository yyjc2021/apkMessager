package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.endtoend.EndToEnd;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class F4L extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "PageAudioAndVideoCallsSettingFragment";
    public FbUserSession A00;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final C0M4 A0F = ECF.A0V(this, 99498);
    public final C0M4 A0R = ECF.A0V(this, 99499);
    public final C0M4 A0G = ECF.A0V(this, 69059);
    public final C0M4 A0H = C271918d.A00(82246);
    public final C0M4 A0B = C271918d.A00(67833);
    public final C0M4 A0D = C271918d.A00(82124);
    public final C93784aG A0Q = ECH.A0U();
    public final C0M4 A0C = AbstractC93744aC.A0F();
    public final C0M4 A0E = C271918d.A00(99644);
    public Boolean A01 = false;
    public final UBW A0O = Gv5.A03(this, 10);
    public final UBW A0N = Gv5.A03(this, 11);
    public final UBW A0K = new AEJ(this, 0);
    public final UBW A0P = Gv5.A03(this, 12);
    public final UBW A0M = Gv5.A03(this, 13);
    public final UBW A0L = Gv5.A03(this, 14);
    public final UBW A0J = Gv5.A03(this, 15);
    public final InterfaceC36277HMd A0I = new C35007Giz(this);

    private void A01() {
        C28061Ce c28061CeA06 = C1DM.A7I;
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl.A04) {
            c28061CeA06 = c28061CeA06.A06(fbUserSessionImpl.A00);
        }
        AbstractC22359AkK.A1Q(C18P.A0V(this.A0C), c28061CeA06);
    }

    public static final void A02(F4L f4l) {
        f4l.A04 = !f4l.A04;
        f4l.A07 = !f4l.A07;
        f4l.A1d();
        A2P a2p = (A2P) f4l.A0G.get();
        String strA0y = ECI.A0y(f4l);
        boolean z = f4l.A04 && f4l.A07;
        if (A2P.A00(a2p)) {
            C0M4 c0m4 = a2p.A00;
            InterfaceC12540aG interfaceC12540aGA0J = AbstractC93734aB.A0J(c0m4);
            String strA00 = C18M.A00(1978);
            C1OD c1od = C1OD.A02;
            C56332fO c56332fOA0I = ECF.A0I(C1NF.A00((C1NF) interfaceC12540aGA0J, c1od, strA00), 181);
            C56332fO c56332fOA0I2 = ECF.A0I(AbstractC93734aB.A0K(c1od, AbstractC93734aB.A0J(c0m4), C18M.A00(1977)), 180);
            if (z) {
                if (C0JZ.A00(c56332fOA0I)) {
                    c56332fOA0I.A0C("page_id", strA0y);
                    c56332fOA0I.Beo();
                }
            } else if (C0JZ.A00(c56332fOA0I2)) {
                c56332fOA0I = c56332fOA0I2;
                c56332fOA0I2.A0C("page_id", strA0y);
                c56332fOA0I.Beo();
            }
        }
        A04(f4l, f4l.A04, f4l.A07, f4l.A05, f4l.A06);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(F4L f4l, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        f4l.A04 = z;
        f4l.A07 = z2;
        f4l.A03 = z3;
        f4l.A05 = z4;
        f4l.A06 = z5;
        f4l.A02 = str;
        if (str != null) {
            z6 = str.isEmpty() ? false : true;
        }
        f4l.A0A = z6;
        C0M4 c0m4 = f4l.A0E;
        C18N.A1I(C273418w.A0A(((C34319GHz) c0m4.get()).A00), C34319GHz.A01, z);
        C18N.A1I(C273418w.A0A(((C34319GHz) c0m4.get()).A00), C34319GHz.A05, z2);
        C18N.A1I(C273418w.A0A(((C34319GHz) c0m4.get()).A00), C34319GHz.A03, z3);
        C18N.A1I(C273418w.A0A(((C34319GHz) c0m4.get()).A00), C34319GHz.A02, z4);
        C18N.A1I(C273418w.A0A(((C34319GHz) c0m4.get()).A00), C34319GHz.A04, z5);
    }

    public static void A04(F4L f4l, boolean z, boolean z2, boolean z3, boolean z4) {
        FWX fwx = (FWX) f4l.A0R.get();
        FbUserSession fbUserSession = f4l.A00;
        Preconditions.checkNotNull(fbUserSession);
        String strA0y = ECI.A0y(f4l);
        C24750yX.A0G(fbUserSession, 0);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA0y, "page_id");
        C06T.A00(c06tA0Q, Boolean.valueOf(z), "is_audio_enabled");
        C06T.A00(c06tA0Q, Boolean.valueOf(z2), "is_video_enabled");
        C06T.A00(c06tA0Q, Boolean.valueOf(z3), "is_call_summarization_enabled");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, Boolean.valueOf(z4), "is_ring_target_3p");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        ECH.A0d(fwx.A02).A04(new C30613EWf(0), ECI.A0p(C1O9.A02(fbUserSession), AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C30815EcS.class, "UpdatePageRTCSettings", null, "input", "fbandroid", 755545319, 384, 2775276913L, 2775276913L, false, true)), 2308150205997943L), "page_rtc_setting_mutation");
        A03(f4l, f4l.A02, z, z2, f4l.A03, f4l.A05, f4l.A06);
    }

    private boolean A05(EnumC32456FKy enumC32456FKy) {
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        if (((FbUserSessionImpl) fbUserSession).A04 || enumC32456FKy == EnumC32456FKy.A03 || enumC32456FKy == EnumC32456FKy.A02 || C18N.A0Q(this.A0C).Ac7(C1DM.A7I.A06(ECI.A0y(this)), false)) {
            return false;
        }
        C0M4 c0m4 = this.A0B;
        c0m4.get();
        if (!C120015lE.A01()) {
            return false;
        }
        c0m4.get();
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36313570533055857L) && !EndToEnd.isRunningEndToEndTest();
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() throws Resources.NotFoundException {
        C1GB c1gbA1Z;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1c();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(getContext());
        if (this.A09) {
            Context context = getContext();
            Cu5 cu5 = (Cu5) this.A0D.get();
            FbUserSession fbUserSession = this.A00;
            Preconditions.checkNotNull(fbUserSession);
            c1gbA1Z = cu5.A00(context, ViewOnClickListenerC34510Gai.A00(this, 11), null, fbUserSession);
        } else {
            C27605CyS c27605CyS = new C27605CyS();
            c27605CyS.A01 = 2132030845;
            C27357CtL c27357CtLA00 = c27605CyS.A00();
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6A0L);
            DBB dbbA00 = ((C27464CvY) this.A0H.get()).A00(c41681s6A0L, A1a());
            C0M4 c0m4 = this.A0B;
            c0m4.get();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36313570535808394L) && this.A0A) {
                String strA0l = AbstractC93744aC.A0l(resourcesA09, this.A02, 2132030702);
                String strA0l2 = AbstractC93744aC.A0l(resourcesA09, this.A02, 2132030703);
                String strA0l3 = AbstractC93744aC.A0l(resourcesA09, this.A02, 2132030701);
                boolean z = this.A06;
                if (z) {
                    strA0l = strA0l2;
                }
                dbbA00.A0I(this.A0L, strA0l3, strA0l, z);
                dbbA00.A0G(this.A0J, resourcesA09.getString(2132030700));
            }
            String strA0l4 = AbstractC93744aC.A0l(resourcesA09, resourcesA09.getString(2132026101), 2132030846);
            c0m4.get();
            if (C120015lE.A00()) {
                strA0l4 = AbstractC93744aC.A0l(resourcesA09, resourcesA09.getString(2132026101), 2132030835);
            }
            c0m4.get();
            if (!C120015lE.A01()) {
                dbbA00.A0L(strA0l4);
            } else if (this.A04) {
                dbbA00.A0H(this.A0K, resourcesA09.getString(2132030843), resourcesA09.getString(2132030842));
            }
            c0m4.get();
            AbstractC165637oT.A12(FbInjector.A00());
            if (C18N.A1X(C1CO.A08(), 36313570532466029L)) {
                dbbA00.A0G(this.A0O, resourcesA09.getString(2132030844));
            }
            c0m4.get();
            C1BN.A0A();
            if (!C18N.A1X(C1CO.A08(), 36313570535808394L) || !this.A0A || !this.A06) {
                String strA0y = ECI.A0y(this);
                if (getContext() != null && this.A00 != null) {
                    c0m4.get();
                    getContext();
                    FbUserSession fbUserSession2 = this.A00;
                    C24750yX.A0G(fbUserSession2, 1);
                    InterfaceC76703fo interfaceC76703foA00 = ((C3Ck) C1C7.A05(fbUserSession2, 131597)).A00();
                    C24750yX.A0C(interfaceC76703foA00);
                    C1DO c1do = C1DO.A0A;
                    if (interfaceC76703foA00.AcD(c1do, 54324734929666186L) || interfaceC76703foA00.AcD(c1do, 54324734929993868L)) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(((A2P) this.A0G.get()).A00), C18M.A00(2091));
                        if (c62112rgA0A.isSampled()) {
                            AbstractC165617oR.A12(c62112rgA0A, strA0y);
                        }
                        dbbA00.A0I(this.A0M, resourcesA09.getString(2132030704), resourcesA09.getString(2132030791), this.A05);
                    }
                }
            }
            int i = 2132030848;
            int i2 = 2132030847;
            if (!this.A04) {
                i = 2132030850;
                i2 = 2132030849;
            }
            dbbA00.A0H(this.A0P, resourcesA09.getString(i), resourcesA09.getString(i2));
            c0m4.get();
            AbstractC93764aE.A0h();
            if (C18N.A1X(C1CO.A08(), 36313570533318004L)) {
                dbbA00.A0G(this.A0N, "[Debug] Reset BizRTC (Business Calling) Nux Counters");
                dbbA00.A0L("[Debug] After counter reset, please close and re-open the app");
            }
            c1gbA1Z = A1Z(dbbA00.A0A(), c41681s6A0L, c27357CtLA00);
        }
        ComponentTree componentTree = lithoView.A00;
        if (componentTree == null) {
            ECI.A1N(c1gbA1Z, c41681s6A0L, lithoView);
        } else {
            componentTree.A0M(c1gbA1Z);
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.A00 = ECJ.A09(this);
        C0M4 c0m4 = this.A0E;
        this.A04 = C273418w.A0B(((C34319GHz) c0m4.get()).A00).Ac7(C34319GHz.A01, false);
        this.A07 = C273418w.A0B(((C34319GHz) c0m4.get()).A00).Ac7(C34319GHz.A05, false);
        C34319GHz c34319GHz = (C34319GHz) c0m4.get();
        Preconditions.checkNotNull(this.A00);
        this.A03 = C273418w.A0B(c34319GHz.A00).Ac7(C34319GHz.A03, false);
        this.A06 = C273418w.A0B(((C34319GHz) c0m4.get()).A00).Ac7(C34319GHz.A04, false);
        C32876Fdp c32876Fdp = (C32876Fdp) this.A0F.get();
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        c32876Fdp.A00(fbUserSession, this.A0I, ECI.A0y(this));
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EnumC32456FKy enumC32456FKy;
        C62112rg c62112rgA0A;
        int iA02 = C0DX.A02(-441203166);
        if (EndToEnd.isRunningEndToEndTest()) {
            A01();
        }
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            enumC32456FKy = (EnumC32456FKy) bundle2.getSerializable("rtc_settings_entrypoint");
            if (this.mArguments.getBoolean("auto_turn_on")) {
                A04(this, true, true, this.A05, this.A06);
                this.A08 = true;
                A1d();
            }
            if (enumC32456FKy == EnumC32456FKy.A04) {
                this.A0B.get();
                if (C120015lE.A01()) {
                    A01();
                }
            }
        } else {
            enumC32456FKy = null;
        }
        this.A09 = A05(enumC32456FKy);
        boolean zA05 = A05(enumC32456FKy);
        A2P a2p = (A2P) this.A0G.get();
        if (zA05) {
            Preconditions.checkNotNull(this.A00);
            String strA0y = ECI.A0y(this);
            this.A0B.get();
            boolean zA01 = C120015lE.A01();
            if (A2P.A00(a2p)) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("has_call_hours_enabled", String.valueOf(zA01));
                c62112rgA0A = C18O.A0A(ECJ.A07(a2p, "nux_in_settings", mapA0w, true), "page_rtc_nux_impression");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("page_id", strA0y);
                    c62112rgA0A.A6Z("extra_info", mapA0w);
                    c62112rgA0A.Beo();
                }
            }
        } else {
            String strA0y2 = ECI.A0y(this);
            String strName = enumC32456FKy != null ? enumC32456FKy.name() : null;
            if (A2P.A00(a2p)) {
                c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(a2p.A00), C18M.A00(1976));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("page_id", strA0y2);
                    if (strName == null) {
                        strName = "";
                    }
                    c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, strName);
                    c62112rgA0A.Beo();
                }
            }
        }
        if (this.A09) {
            A01();
        }
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-650706740, iA02);
        return lithoViewA1Y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-931375285);
        super.onResume();
        A1d();
        C0DX.A08(1952283861, iA02);
    }
}

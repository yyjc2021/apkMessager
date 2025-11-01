package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4H extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "M4AuthAppLockPreferenceFragment";
    public FbUserSession A00;
    public InterfaceC12750aj A02;
    public ImmutableList A01 = C18N.A0c();
    public final C273418w A0A = C273518x.A00(67665);
    public final C273418w A04 = C273518x.A00(67647);
    public final C273418w A06 = C273318u.A00(99351);
    public final C273418w A03 = C273318u.A00(98425);
    public final C273418w A05 = C273318u.A00(101069);
    public final C273418w A07 = C273318u.A00(98311);
    public final UBW A08 = Gv5.A03(this, 8);
    public final Function1 A09 = new C29960E3b(this, 41);

    public static final C1UO A01(F4H f4h) {
        return (C1UO) C273418w.A0D(f4h.A0A);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        C24134Bat c24134BatA1Z;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        Context context = getContext();
        if (lithoView == null || context == null) {
            return;
        }
        C41681s6 c41681s6A07 = AbstractC25831CFz.A07(context, this);
        if (this.A01.isEmpty()) {
            FbUserSession fbUserSession = ((AbstractC25831CFz) this).A00;
            AnonymousClass066.A00(fbUserSession);
            MigColorScheme migColorSchemeA1a = A1a();
            C18P.A1I(fbUserSession, migColorSchemeA1a);
            C31886EvD c31886EvD = new C31886EvD();
            c31886EvD.A00 = fbUserSession;
            c31886EvD.A01 = migColorSchemeA1a;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c24134BatA1Z = c31886EvD;
        } else {
            C27605CyS c27605CyS = new C27605CyS();
            C273418w.A0G(this.A05);
            c27605CyS.A01 = 2132026106;
            C27357CtL c27357CtLA00 = c27605CyS.A00();
            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
            ImmutableList immutableList = this.A01;
            Function1 function1 = this.A09;
            UBW ubw = this.A08;
            boolean zA01 = A01(this).A01();
            boolean zA1W = C18N.A1W(C273418w.A0B(A01(this).A03), C1UP.A03);
            Integer numValueOf = Integer.valueOf(C273418w.A0B(A01(this).A03).Atr(C1UP.A04, 60));
            AbstractC93764aE.A0k(2, immutableList, function1, ubw);
            C31942Ew8 c31942Ew8 = new C31942Ew8();
            c31942Ew8.A02 = migColorSchemeA0k;
            c31942Ew8.A03 = immutableList;
            c31942Ew8.A05 = function1;
            c31942Ew8.A01 = ubw;
            c31942Ew8.A06 = zA01;
            c31942Ew8.A07 = zA1W;
            c31942Ew8.A04 = numValueOf;
            c31942Ew8.A00 = C273318u.A00(82246);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c24134BatA1Z = A1Z(c31942Ew8, c41681s6A07, c27357CtLA00);
        }
        lithoView.A10(c24134BatA1Z);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A00 = C18P.A0L(this);
        this.A02 = new EGU(context, 1);
        A01(this).A00 = new FuI(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1334727662);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(294553011, iA05);
        return lithoViewA1Y;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-821457216);
        super.onDetach();
        A01(this).A00 = null;
        C0DX.A08(839793333, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1471732940);
        super.onResume();
        C24750yX.A0K(requireContext().getSystemService(AbstractC165597oP.A00(201)), AbstractC44809L6o.A00(139));
        A1d();
        C0DX.A08(-1964159290, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1226789080);
        super.onStart();
        Context context = ((FuH) C273418w.A0D(this.A05)).A00;
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) C18O.A0y(C18O.A0f(context, context.getResources().getString(2132026101), 2132026113), 0), (Object) C18O.A0y(C18O.A0f(context, ECG.A0v(context, 2132026101), 2132026115), 60), (Object) C18O.A0y(C18O.A0f(context, ECG.A0v(context, 2132026101), 2132026111), 900), (Object) C18O.A0y(C18O.A0f(context, ECG.A0v(context, 2132026101), 2132026114), ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS));
        C24750yX.A0C(immutableListM414of);
        this.A01 = immutableListM414of;
        C0DX.A08(-438391021, iA02);
    }
}

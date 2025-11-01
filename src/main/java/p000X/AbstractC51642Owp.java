package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.location.picker.NearbyPlacesView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Owp */
/* loaded from: classes10.dex */
public abstract class AbstractC51642Owp extends C62082rd {
    public static final String __redex_internal_original_name = "PlacesSearchResultsFragment";
    public Handler A01;
    public NearbyPlace A02;
    public C53079Q0z A03;
    public InterfaceC55677Rme A04;
    public C54377R3c A05;
    public NearbyPlacesView A06;
    public Runnable A07;
    public String A08;
    public FbUserSession A0A;
    public HTL A0B;
    public final C0M4 A0D = C271818c.A00(65663);
    public final C0M4 A0C = C271918d.A00(98420);
    public int A00 = 2;
    public boolean A09 = false;

    public static ImmutableList A01(AbstractC51642Owp abstractC51642Owp) {
        C0M4 c0m4 = abstractC51642Owp.A0D;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = C1DM.A4L;
        String strBGI = fbSharedPreferences.BGI(c28051Cd, null);
        if (strBGI == null || strBGI.length() == 0) {
            return ImmutableList.m410of();
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        try {
            ImmutableList immutableList = (ImmutableList) ((C47P) abstractC51642Owp.A0C.get()).A0N(new FGZ(abstractC51642Owp), strBGI);
            return immutableList == null ? immutableListM410of : immutableList;
        } catch (IOException unused) {
            C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
            c48cEdit.CkF(c28051Cd, null);
            c48cEdit.commit();
            return immutableListM410of;
        }
    }

    public static void A02(NearbyPlace nearbyPlace, AbstractC51642Owp abstractC51642Owp) {
        nearbyPlace.A0B = true;
        ImmutableList immutableListA01 = A01(abstractC51642Owp);
        if (immutableListA01.contains(nearbyPlace)) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) nearbyPlace);
        int size = immutableListA01.size();
        int i = abstractC51642Owp.A00;
        if (size < i) {
            builder.addAll(immutableListA01);
        } else if (i == 0) {
            return;
        } else {
            builder.addAll(immutableListA01.subList(0, i - 1));
        }
        A03(abstractC51642Owp, builder);
    }

    public static void A03(AbstractC51642Owp abstractC51642Owp, ImmutableList.Builder builder) {
        try {
            String strA0T = ((C47P) abstractC51642Owp.A0C.get()).A0T(builder.build());
            C48c c48cEdit = ((FbSharedPreferences) abstractC51642Owp.A0D.get()).edit();
            c48cEdit.CkF(C1DM.A4L, strA0T);
            c48cEdit.commit();
        } catch (AbstractC79203mA e) {
            C18960nH.A07(AbstractC51642Owp.class, "Could not write recently picked locations as a JSON.", e);
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A0A = ((C19p) C272118f.A01(66011)).A05(this);
        this.A0B = (HTL) AbstractC272018e.A05(459);
        this.A03 = (C53079Q0z) AbstractC272018e.A05(163902);
        this.A01 = new Handler();
        HTL htl = this.A0B;
        FbUserSession fbUserSession = this.A0A;
        Context contextRequireContext = requireContext();
        InterfaceC44275Ktw interfaceC44275KtwA1X = A1X();
        InterfaceC55678Rmf interfaceC55678RmfA1Y = A1Y();
        AbstractC272018e.A0F(htl);
        try {
            C54377R3c c54377R3c = new C54377R3c();
            c54377R3c.A02 = C271918d.A00(49277);
            c54377R3c.A01 = fbUserSession;
            c54377R3c.A00 = contextRequireContext;
            c54377R3c.A03 = interfaceC44275KtwA1X;
            c54377R3c.A04 = interfaceC55678RmfA1Y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A05 = c54377R3c;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public abstract InterfaceC44275Ktw A1X();

    public abstract InterfaceC55678Rmf A1Y();

    public void A1Z(NearbyPlace nearbyPlace) {
        this.A02 = nearbyPlace;
        if (nearbyPlace != null) {
            NearbyPlacesView nearbyPlacesView = this.A06;
            C37506Hs1 c37506Hs1 = nearbyPlacesView.A04;
            c37506Hs1.A03 = ImmutableList.m411of((Object) nearbyPlace);
            c37506Hs1.A07();
            nearbyPlacesView.A01.setVisibility(0);
            nearbyPlacesView.A06.A03();
        }
    }

    public void A1a(String str) {
        ((C5LB) this.A05.A02.get()).A02();
        NearbyPlacesView nearbyPlacesView = this.A06;
        nearbyPlacesView.A00.setVisibility(0);
        nearbyPlacesView.A01.setVisibility(8);
        nearbyPlacesView.A06.A03();
        Runnable runnable = this.A07;
        if (runnable != null) {
            this.A01.removeCallbacksAndMessages(runnable);
        }
        RunnableC54855RQg runnableC54855RQg = new RunnableC54855RQg(this, str);
        this.A07 = runnableC54855RQg;
        this.A01.postAtTime(C0w1.A01(runnableC54855RQg, __redex_internal_original_name, 0), this.A07, SystemClock.uptimeMillis() + 300);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-920640081);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0651, viewGroup, false);
        C0DX.A08(-306149030, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1982992292);
        super.onDestroy();
        Runnable runnable = this.A07;
        if (runnable != null) {
            this.A01.removeCallbacksAndMessages(runnable);
        }
        ((C5LB) this.A05.A02.get()).A02();
        C0DX.A08(439305393, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        this.A06 = (NearbyPlacesView) view;
        this.A06.setBackgroundColor(((MigColorScheme) new C271918d(requireContext(), 66203).get()).BHB());
        FbUserSession fbUserSession = this.A0A;
        AnonymousClass066.A00(fbUserSession);
        NearbyPlacesView nearbyPlacesView = this.A06;
        nearbyPlacesView.A01.A1G(new LinearLayoutManager(nearbyPlacesView.getContext(), 1, false));
        C37506Hs1 c37506Hs1 = new C37506Hs1();
        c37506Hs1.A02 = fbUserSession;
        nearbyPlacesView.A04 = c37506Hs1;
        c37506Hs1.A01 = new ViewOnClickListenerC54169QxZ(nearbyPlacesView, 6);
        c37506Hs1.A00 = new ViewOnClickListenerC54169QxZ(nearbyPlacesView, 7);
        nearbyPlacesView.A01.A19(c37506Hs1);
        NearbyPlacesView nearbyPlacesView2 = this.A06;
        nearbyPlacesView2.A03 = new R5I(fbUserSession, this, 0);
        nearbyPlacesView2.A05 = new QHZ(fbUserSession, this);
        nearbyPlacesView2.A02 = new R5I(fbUserSession, this, 1);
        FbUserSession fbUserSession2 = this.A0A;
        AnonymousClass066.A00(fbUserSession2);
        C54377R3c c54377R3c = this.A05;
        c54377R3c.A05 = new QNA(fbUserSession2, this);
        c54377R3c.A00(null, this.A08);
    }
}

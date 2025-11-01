package p000X;

import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Calendar;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F2l extends F2m {
    public static final String __redex_internal_original_name = "M4OmnipickerCreateLocationSharingGroupFragment";
    public long A00;
    public C58472je A01;
    public NearbyPlace A02;
    public C3HI A03;
    public M4OmnipickerParam A04;
    public String A05;
    public String A06;
    public String A07;
    public Calendar A08;
    public FbUserSession A09;
    public C1072752b A0A;
    public C33797Fvs A0B;
    public A6P A0C;
    public C5QQ A0D;
    public ScheduledExecutorService A0E;
    public final Fx2 A0F = new Fx2(this);

    private void A02(ThreadKey threadKey) {
        String str = this.A05;
        if (str == null) {
            str = "";
        }
        if (Platform.stringIsNullOrEmpty(str)) {
            return;
        }
        C5QQ c5qq = this.A0D;
        A6P a6p = this.A0C;
        FbUserSession fbUserSession = this.A09;
        AnonymousClass066.A00(fbUserSession);
        String str2 = this.A05;
        if (str2 == null) {
            str2 = "";
        }
        C1E6.A0E(EDM.A00(this, 56), c5qq.A0O(C5QV.A11, a6p.A0J(fbUserSession, threadKey, str2), NavigationTrigger.A03(AbstractC93724aA.A00(1643)), "thread_view"), this.A0E);
    }

    private void A03(ThreadKey threadKey) {
        Double d;
        EnumC32494FMm enumC32494FMm = EnumC32494FMm.SAFETY_LOCATION_SHARE;
        C1072752b c1072752b = this.A0A;
        int size = ThreadKey.A0q(threadKey) ? 1 : C1072752b.A01(c1072752b, c1072752b.A00.A05(threadKey), true).size();
        this.A08.getTimeInMillis();
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C33797Fvs c33797Fvs = this.A0B;
        FbUserSession fbUserSession = this.A09;
        AnonymousClass066.A00(fbUserSession);
        long timeInMillis = this.A08.getTimeInMillis();
        NearbyPlace nearbyPlace = this.A02;
        String str = this.A06;
        String str2 = this.A07;
        C58472je c58472je = this.A01;
        AbstractC22363AkO.A0u(0, fbUserSession, str, str2, c58472je);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C33137Fka c33137Fka = new C33137Fka();
        if (timeInMillis != 0) {
            G26 g26 = c33797Fvs.A00;
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            String strValueOf = String.valueOf(enumC32494FMm);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(26);
            c58472jeA0H.A0A("surface", "messaging");
            c58472jeA0H.A0A("mechanism", XplatRemoteAsset.UNKNOWN);
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(26);
            c58472jeA0H2.A0A("surface", "messaging");
            c58472jeA0H2.A0A("mechanism", "reminder_action_sheet");
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            c2l6A0v.A0n("conversation_size", size);
            if (timeInMillis > 0) {
                c2l6A0v.A0o("time_until_reminder", Math.max(0L, timeInMillis - C273418w.A00(g26.A00)));
            }
            c58472jeA0H2.A0A("extra_data", C24750yX.A03(c2l6A0v));
            C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(27);
            c58472jeA0H3.A0B("event_action_history", ImmutableList.m412of((Object) c58472jeA0H, (Object) c58472jeA0H2));
            C06T c06tA0H = ECI.A0H(anonymousClass067, c58472jeA0H3, "context");
            Long lA0j = AbstractC165617oR.A0j(threadKey);
            C06T.A00(c06tA0H, String.valueOf(lA0j), "thread_id");
            C06T.A00(c06tA0H, strValueOf, "event_type");
            C06T.A00(c06tA0H, Integer.valueOf((int) TimeUnit.MILLISECONDS.toSeconds(timeInMillis)), "event_time");
            C06T.A00(c06tA0H, null, "trigger_message_id");
            C06T.A00(c06tA0H, "NO_XMA", "creation_xma_behavior");
            C06T.A00(c06tA0H, 900, "seconds_to_notify_before");
            C06T.A00(c06tA0H, str, "title");
            if (nearbyPlace != null) {
                C06T.A00(c06tA0H, nearbyPlace.A06, AbstractC50862Ofx.A00(35));
                C06T.A00(c06tA0H, nearbyPlace.A07, "location_name");
                Double d2 = nearbyPlace.A01;
                if (d2 != null && (d = nearbyPlace.A02) != null) {
                    C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, d2, Location.LATITUDE);
                    C06T.A00(c06tA0Q, d, "longitude");
                    c06tA0H.A0I(c06tA0Q, "location_coordinates");
                }
            }
            C06T.A00(c06tA0H, str2, "location_sharing_subtype");
            c06tA0H.A0I(c58472je.A03(), "reminder_notif_params");
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0H, graphQlQueryParamSetA0U, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30906Edv.class, "LightweightEventCreate", null, "input", "fbandroid", -628365109, 384, 2547103110L, 2547103110L, false, true));
            FbInjector.A00();
            ECH.A0d(g26.A02).A04(new C30616EWi(g26, c33137Fka, 9), ECI.A0p(C1O9.A02(fbUserSession), c99824lLA02, 815497278857058L), AnonymousClass001.A0Z(lA0j, "tasks-createEvent:", AnonymousClass001.A0k()));
        }
    }

    @Override // p000X.F2m, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        InterfaceC36390HQp interfaceC36390HQpA00;
        ImmutableMap immutableMap;
        super.A1S(bundle);
        this.A09 = ECJ.A09(this);
        this.A03 = (C3HI) AbstractC165617oR.A0l(this, 99907);
        this.A0B = (C33797Fvs) AbstractC272018e.A05(99873);
        this.A0E = (ScheduledExecutorService) C272118f.A01(16426);
        this.A0A = (C1072752b) C1C7.A04(this.A09, 49244);
        this.A0C = (A6P) AbstractC22356AkH.A0l(this, 69572);
        this.A0D = (C5QQ) C1C7.A04(this.A09, 49653);
        C32845FdD c32845FdD = (C32845FdD) AbstractC165617oR.A0l(this, 99876);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            M4OmnipickerParam m4OmnipickerParam = (M4OmnipickerParam) bundle2.getParcelable("omnipicker_param");
            this.A04 = m4OmnipickerParam;
            if (m4OmnipickerParam == null || (str = m4OmnipickerParam.A0J) == null || (interfaceC36390HQpA00 = c32845FdD.A00(str)) == null || (immutableMap = this.A04.A05) == null) {
                return;
            }
            interfaceC36390HQpA00.ATO(new GAB(bundle, interfaceC36390HQpA00, this), immutableMap);
        }
    }

    @Override // p000X.F2m
    public Ev0 A1X(ImmutableList immutableList, boolean z) {
        Ev0 ev0A1X = super.A1X(immutableList, z);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        C32054EyE c32054EyE = ev0A1X.A01;
        c32054EyE.A16 = true;
        String str = this.A05;
        if (str == null) {
            str = "";
        }
        c32054EyE.A0k = str;
        long j = this.A00;
        if (j > 0) {
            this.A08.setTimeInMillis(j);
        }
        if (this.A08 == null) {
            Calendar calendar = Calendar.getInstance();
            this.A08 = calendar;
            calendar.add(10, 1);
        }
        C3HI c3hi = this.A03;
        long timeInMillis = this.A08.getTimeInMillis();
        C24750yX.A0G(C0RG.A00, 1);
        ev0A1X.A01.A0p = C3HI.A00(c3hi, timeInMillis);
        NearbyPlace nearbyPlace = this.A02;
        String string = nearbyPlace == null ? getString(2132024843) : nearbyPlace.A07;
        C32054EyE c32054EyE2 = ev0A1X.A01;
        c32054EyE2.A0l = string;
        c32054EyE2.A0C = this.A0F;
        ev0A1X.A2b(getString(2132029539));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            ev0A1X.A01.A01 = displayMetrics.heightPixels;
        }
        return ev0A1X;
    }

    @Override // p000X.F2m
    public void A1a(C34820Gfu c34820Gfu, GDZ gdz, ThreadSummary threadSummary) {
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            A02(threadKey);
            A03(threadKey);
        }
        super.A1a(c34820Gfu, gdz, threadSummary);
    }

    @Override // p000X.F2m
    public void A1c(ThreadKey threadKey, boolean z) {
        A03(threadKey);
        A02(threadKey);
        super.A1c(threadKey, z);
    }

    @Override // p000X.F2m
    public void A1d(boolean z) {
        super.A1d(false);
    }

    @Override // p000X.F2m, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        String str = this.A05;
        if (str != null) {
            bundle.putString("customized_message_key", str);
        }
        NearbyPlace nearbyPlace = this.A02;
        if (nearbyPlace != null) {
            bundle.putParcelable("customized_location_key", nearbyPlace);
        }
        long j = this.A00;
        if (j != 0) {
            bundle.putLong("customized_time_key", j);
        }
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.activitycleaner.ActivityStackManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.TigonErrorException;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes8.dex */
public final class HUO implements U8O {
    public long A00;
    public C32650FTk A01;
    public InterfaceC44466Kx8 A02;
    public String A03;
    public final Context A05;
    public final HTL A06;
    public final C0M4 A07;
    public final C35261ff A09;
    public final FbUserSession A0A;
    public final C0M4 A0B;
    public boolean A04 = false;
    public final HUQ A08 = (HUQ) C272118f.A01(114783);

    public HUO(Context context, FbUserSession fbUserSession, C32650FTk c32650FTk, InterfaceC44466Kx8 interfaceC44466Kx8, String str) {
        C271818c c271818cA0H = AbstractC93744aC.A0H();
        this.A0B = c271818cA0H;
        this.A09 = (C35261ff) C272118f.A01(16661);
        this.A07 = AbstractC36436HSr.A0X();
        this.A0A = fbUserSession;
        this.A05 = context;
        this.A06 = AbstractC36435HSq.A0s(255);
        this.A03 = str;
        this.A01 = c32650FTk;
        this.A02 = interfaceC44466Kx8;
        this.A00 = ((InterfaceC17960lN) c271818cA0H.get()).now();
    }

    public Context A00(boolean z) {
        Context context = this.A05;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            if (this.A04) {
                Activity activityA00 = ((ActivityStackManager) C272118f.A01(16698)).A00();
                if (activityA00 != null) {
                    return activityA00;
                }
            } else if (z) {
                C18O.A0D().DBJ("survey_platform_launch_on_dead_context", String.format("trying to launch a survey on a context that is either not an Activity or dead %s", this.A03), 1);
            }
        }
        if (context == null) {
            C18O.A0D().DBJ("survey_platform_launch_with_null_context", String.format("trying to launch a survey on a context that is null %s", this.A03), 1);
        }
        return context;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0088  */
    @Override // p000X.U8O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Ct5() {
        boolean z;
        int iOrdinal;
        Object obj;
        HT4 ht4;
        C58462jc c58462jcA0K;
        C58462jc c58462jcA15;
        Object[] objArr;
        String str;
        HUQ huq = this.A08;
        FbUserSession fbUserSession = this.A0A;
        String str2 = this.A03;
        Map map = huq.A06;
        if (!map.containsKey(str2)) {
            C0M4 c0m4 = huq.A04;
            c0m4.get();
            if (C18N.A0Q(c0m4).Ac7(HUS.A00, false)) {
                z = true;
            } else {
                C0M4 c0m42 = huq.A05;
                if (!C18N.A1X(C18N.A0N(c0m42), 36310697198552325L)) {
                    if (!huq.A07.contains(str2)) {
                        long jAxM = C18N.A0Q(c0m4).AxM(C18N.A0S(HUQ.A09.A06(str2), ""), 0L) + (((long) ((MobileConfigUnsafeContext) C18N.A0N(c0m42)).AkJ(37155122128748634L)) * 1000);
                        C0M4 c0m43 = huq.A03;
                        if (C18P.A0D(c0m43) >= jAxM) {
                            long jAxM2 = C18N.A0Q(c0m4).AxM(HUQ.A08, 0L);
                            if (jAxM2 == 0 || C18P.A0D(c0m43) - jAxM2 > huq.A02) {
                            }
                        }
                    }
                    z = true;
                }
                z = false;
            }
        }
        if (z) {
            C32650FTk c32650FTk = this.A01;
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(c32650FTk.A00);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = immutableMapCopyOf.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                c58472jeA0H.A0A("context_key", AnonymousClass001.A0j(entryA13));
                c58472jeA0H.A0A(C18M.A00(387), AnonymousClass001.A0i(entryA13));
                arrayListA0t.add(c58472jeA0H);
            }
            C64352vo c64352voA00 = C64352vo.A00(128);
            c64352voA00.A0A(str2, "integration_point_id");
            c64352voA00.A04(ImmutableList.copyOf((Collection) arrayListA0t), "survey_context_data");
            c64352voA00.A08(AbstractC93724aA.A00(492), "2_0_0");
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            c84793wtA00.A0C.add(str2);
            if (map.containsKey(str2)) {
                AbstractC93754aD.A1B(c84793wtA00, false);
            } else {
                long j = huq.A01;
                c84793wtA00.A0C(j);
                c84793wtA00.A0B(j);
            }
            Context context = this.A05;
            try {
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) AbstractC93744aC.A0T(fbUserSession, c84793wtA00).get();
                C28051Cd c28051CdA0S = C18N.A0S(HUQ.A09.A06(str2), "");
                C0M4 c0m44 = huq.A04;
                C48c c48cA0V = C18P.A0V(c0m44);
                c48cA0V.CkB(c28051CdA0S, C18P.A0D(huq.A03));
                c48cA0V.commit();
                if (abstractC1519679d != null && (obj = abstractC1519679d.A03) != null && (ht4 = (HT4) ((HT4) obj).A0T(C58462jc.class, 1510421945)) != null && (c58462jcA0K = C18N.A0K(ht4, -12855631, 1971818010)) != null && (c58462jcA15 = c58462jcA0K.A15()) != null) {
                    if (C18N.A0K(c58462jcA0K, -1354792126, 1675310908) == null) {
                        objArr = new Object[]{"Survey Remix: ", "RemixNativeIntegrationOperation", str2};
                        str = "%s %s: integration point id: %s is missing Config Object. Please fix.";
                    } else if (c58462jcA15.A0L(592157427, C58462jc.class, 1012143089) == null) {
                        objArr = new Object[]{"Survey Remix: ", "RemixNativeIntegrationOperation", str2};
                        str = "%s %s: integration point id: %s is missing SurveyFlow Object. Please fix.";
                    } else if (C18P.A0D(this.A0B) - this.A00 <= ((long) huq.A00) * 1000) {
                        C0M4 c0m45 = this.A07;
                        C18N.A0V(c0m45).markerStart(20774913);
                        C18N.A0V(c0m45).markerPoint(20774913, "Survey Fetched");
                        huq.A00();
                        C28051Cd c28051Cd = HUS.A01;
                        String strBGI = C18N.A0Q(c0m44).BGI(c28051Cd, null);
                        ArrayList arrayListA0v = strBGI != null ? AnonymousClass001.A0v(Arrays.asList(strBGI.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1))) : AnonymousClass001.A0t();
                        arrayListA0v.remove(str2);
                        arrayListA0v.add(0, str2);
                        if (arrayListA0v.size() > 3) {
                            arrayListA0v.remove(3);
                        }
                        C48c c48cA0V2 = C18P.A0V(c0m44);
                        c48cA0V2.CkF(c28051Cd, TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0v));
                        c48cA0V2.commit();
                        JYO jyoA1P = this.A06.A1P(context, fbUserSession, c58462jcA0K, c32650FTk, this.A02.AVl(), null, true);
                        C58462jc c58462jcA0K2 = C18N.A0K(jyoA1P.A02, 592157427, 1012143089);
                        if (c58462jcA0K2 != null) {
                            c58462jcA0K2.A1K(-687553526, 530867323).size();
                        }
                        C18N.A0V(c0m45).markerPoint(20774913, "Survey Manager Initialized");
                        AnonymousClass001.A09().post(new KVF(jyoA1P, this));
                        return true;
                    }
                    C18960nH.A0P("Survey Remix: ", str, objArr);
                }
            } catch (InterruptedException | CancellationException unused) {
                AnonymousClass001.A09().post(new RunnableC36463HUe(this));
                return false;
            } catch (ExecutionException e) {
                if (!(e.getCause() instanceof TigonErrorException) || (iOrdinal = ((TigonErrorException) e.getCause()).tigonError.category.ordinal()) == 3 || iOrdinal == 4 || iOrdinal == 5) {
                    this.A09.A00("remix_net_tessa_eligibility_bad_request");
                    C18960nH.A0K("Survey Remix: ", "%s %s: Fetching survey integration point: %s failed", e, "Survey Remix: ", "RemixNativeIntegrationOperation", str2);
                }
            }
        }
        AnonymousClass001.A09().post(new RunnableC36463HUe(this));
        return false;
    }
}

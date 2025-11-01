package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.endtoend.EndToEnd;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GRZ {
    public CallerContext A00;
    public FK6 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public List A0B;

    private final C2AC A00(Context context, FbUserSession fbUserSession) {
        return C2AA.A00(new EL1(new C29972E3n(29, fbUserSession, context, this), 1), AbstractC47460MiU.A00(context, this.A0A, AbstractC93724aA.A00(1076), C18N.A13(EnumC1081956b.A09), C18N.A13(EnumC1082056c.A02)), C273418w.A0E(this.A04));
    }

    public static final ArrayList A01(String str, HashSet hashSet, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C57E c57e = ((C58F) it.next()).A01;
            String str2 = c57e.A01.A02;
            String str3 = c57e.A00;
            if (str3.length() != 0 && !hashSet.contains(str2)) {
                if (str2.length() != 0) {
                    hashSet.add(str2);
                }
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(29);
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
                c58472jeA0H2.A0A(AbstractC22351AkC.A00(29), str3);
                c58472jeA0H.A06(c58472jeA0H2, "access_token");
                c58472jeA0H.A0A(AbstractC44809L6o.A00(MapboxConstants.ANIMATION_DURATION), str);
                c58472jeA0H.A0A("app_source", "INSTAGRAM");
                c58472jeA0H.A0A(C18M.A00(41), "INSTAGRAM");
                arrayListA0t.add(c58472jeA0H);
            }
        }
        return arrayListA0t;
    }

    public static final void A02(Context context, SXx sXx, FbUserSession fbUserSession, GRZ grz) {
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(context, sXx);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(grz.A06);
        quickPerformanceLoggerA0C.markerStart(929769794, false);
        quickPerformanceLoggerA0C.markerAnnotate(929769794, "entry_point", sXx.name());
        FK6 fk6 = grz.A01;
        String str = grz.A09;
        CallerContext callerContext = grz.A00;
        C24750yX.A0B(callerContext);
        if (fk6.A02(callerContext, str)) {
            ((G7U) C273418w.A0D(grz.A05)).A00(sXx, "upsells_targeting_account_already_linked");
            C273418w.A0C(grz.A06).markerEnd(929769794, (short) 34);
            return;
        }
        A03(context, sXx.toString(), "native auth fetch start");
        ((G7U) C273418w.A0D(grz.A05)).A00(sXx, "upsells_targeting_native_auth_verification_initiated");
        grz.A08 = C0RG.A00;
        C2AC c2acA00 = C2AA.A00(new EL1(new C29979E3u(5, context, sXx, grz, fbUserSession), 1), grz.A00(context, fbUserSession), C273418w.A0E(grz.A04));
        C273418w.A0J(grz.A03, new C30357EJp(0, context, grz, sXx, fbUserSession), c2acA00);
    }

    public static final void A03(Context context, String str, String str2) {
        if (C18N.A1X(C1CO.A08(), 36321245638116758L)) {
            if (EndToEnd.isRunningEndToEndTest() || EndToEnd.A03()) {
                ((C133746Pz) AbstractC165627oS.A12(context, 49494)).A02(new C152387Av(AbstractC10760Rg.A0k(str, ": ", str2)));
            }
        }
    }

    public final void A04(FbUserSession fbUserSession, Context context) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36319265657666724L)) {
            FK6 fk6 = this.A01;
            String str = this.A09;
            CallerContext callerContext = this.A00;
            C24750yX.A0B(callerContext);
            if (fk6.A02(callerContext, str)) {
                return;
            }
        }
        C2AA.A00(new EL1(new C29972E3n(30, fbUserSession, context, this), 1), A00(context, fbUserSession), C273418w.A0E(this.A04));
    }
}

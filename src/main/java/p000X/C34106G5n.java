package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsProposedChanges;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* renamed from: X.G5n */
/* loaded from: classes7.dex */
public final class C34106G5n {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public F4F A09;
    public ListenableFuture A0A;

    public static final void A00(C34106G5n c34106G5n, ReachabilitySetting reachabilitySetting, String str, String str2, boolean z, boolean z2) {
        AbstractC22356AkH.A1W(c34106G5n.A0A);
        String str3 = reachabilitySetting.A02.A00;
        C24750yX.A0C(str3);
        c34106G5n.A09.A1e();
        String strA0i = C18P.A0i();
        GRg gRg = (GRg) C273418w.A0D(c34106G5n.A07);
        FbUserSession fbUserSession = c34106G5n.A01;
        String str4 = reachabilitySetting.A06;
        C24750yX.A0C(str4);
        gRg.A04(reachabilitySetting.A00(), fbUserSession, str4, strA0i);
        C33980FzI c33980FzI = (C33980FzI) C273418w.A0D(c34106G5n.A05);
        boolean zA0Q = C24750yX.A0Q(0, c34106G5n.A00, fbUserSession);
        EZI ezi = new EZI(33);
        ezi.A0A("setting_audience", reachabilitySetting.A06);
        ezi.A0A("delivery_option", str2);
        ezi.A0A(TraceFieldType.RequestID, strA0i);
        if (str != null) {
            ezi.A0A("ob_id", str);
        }
        if (z2 && !reachabilitySetting.A05.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e(reachabilitySetting.A05);
            while (c4ggA0e.hasNext()) {
                ReachabilitySettingsProposedChanges reachabilitySettingsProposedChanges = (ReachabilitySettingsProposedChanges) c4ggA0e.next();
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(143);
                String str5 = reachabilitySettingsProposedChanges.A00;
                if (str5 != null) {
                    c58472jeA0H.A0A("audience", str5);
                }
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(144);
                String str6 = reachabilitySettingsProposedChanges.A03;
                if (str6 != null && str6.length() > 0) {
                    c58472jeA0H2.A0A("single_linked_option", str6);
                }
                c58472jeA0H2.A0B("multi_linked_options", AnonymousClass001.A0t());
                c58472jeA0H.A06(c58472jeA0H2, "delivery_options");
                arrayListA0t.add(c58472jeA0H);
            }
            ezi.A0B("accepted_changes", arrayListA0t);
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31423EmO.class, "ReachabilitySettingDeliveryUpdateMutation", null, "input", "fbandroid", 2025686476, 32, 3003760811L, 3003760811L, false, zA0Q));
        c99824lLA02.A04(5);
        ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), c99824lLA02, 131090082449123L);
        C2AH c2ahA0Z = ECJ.A0Z(c33980FzI.A00, ECW.A01(new HK8(reachabilitySetting, c33980FzI, str2, 21), 67), listenableFutureA0p);
        c34106G5n.A0A = c2ahA0Z;
        C273418w.A0J(c34106G5n.A08, new H8R(c34106G5n, reachabilitySetting, str3, str2, strA0i, z), c2ahA0Z);
    }
}

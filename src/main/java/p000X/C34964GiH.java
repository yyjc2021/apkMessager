package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GiH */
/* loaded from: classes7.dex */
public final class C34964GiH implements InterfaceC44515Kxx {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C112715Pz A05;

    @Override // p000X.InterfaceC44515Kxx
    public void DCn(InterfaceC36417HRx interfaceC36417HRx, Location location, String str, long j) {
        int iA04 = AbstractC93754aD.A04(str, location, 0);
        long jA00 = C273418w.A00(this.A02);
        ThreadKey threadKeyA01 = C8A2.A01(str);
        SettableFuture settableFutureA0f = C18N.A0f();
        this.A05.A00(new ECr(settableFutureA0f, 39), threadKeyA01.A0x());
        SettableFuture settableFutureA0f2 = C18N.A0f();
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A03);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, iA04);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C56232Ryg(mailboxFeatureA0Z, mailboxFutureImplA04, iA04), false);
        mailboxFutureImplA04.addResultCallback(new EDN(20, location, settableFutureA0f2, this));
        C1E6.A05(settableFutureA0f, settableFutureA0f2);
        Long l = (Long) AbstractC85763z2.A00(settableFutureA0f);
        C03R c03r = (C03R) AbstractC85763z2.A00(settableFutureA0f2);
        if (l == null || c03r == null) {
            interfaceC36417HRx.onError(AnonymousClass001.A0T("Failed to get server thread key or encryption key"));
            return;
        }
        C1OB c1obA02 = C1O9.A02(this.A01);
        String string = l.toString();
        Object obj = c03r.second;
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, string, "thread_key");
        C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, obj, "encrypted_coordinates");
        C06T.A00(c06tA0Q2, 0, "timestamp_ms");
        c06tA0Q.A0I(c06tA0Q2, "live_location_data");
        C06T.A00(c06tA0Q, String.valueOf(j), "expiration_timestamp_ms_string");
        C06T.A00(c06tA0Q, 0, AbstractC36434HSp.A00(105));
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, AbstractC22361AkM.A0s(this.A04), "device_id");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C1E6.A0E(new C35936H8a(interfaceC36417HRx, threadKeyA01, l, str, c03r, j, jA00), c1obA02.A05(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31060EgP.class, "LiveLocationShareStartMutation", null, "input", "fbandroid", -2051275501, 288, 3356182297L, 3356182297L, false, true)), C1081055s.A01), C4aJ.A00);
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DDP(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSession liveLocationSession) {
        String str = liveLocationSession.A07;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        C1OB c1obA02 = C1O9.A02(this.A01);
        String str2 = liveLocationSession.A08;
        C24750yX.A0C(str2);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "session_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, "thread_key");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C1E6.A0E(EDM.A00(interfaceC36416HRw, 27), c1obA02.A05(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31062EgR.class, "LiveLocationShareStopMutation", null, "input", "fbandroid", 398792667, 288, 359067416L, 359067416L, false, true)), C1081055s.A01), C4aJ.A00);
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DJA(InterfaceC36416HRw interfaceC36416HRw, Location location, ImmutableList immutableList) {
        C24750yX.A0I(immutableList, location);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            LiveLocationSession liveLocationSession = (LiveLocationSession) c4ggA0e.next();
            String str = liveLocationSession.A04;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str2 = liveLocationSession.A07;
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            SettableFuture settableFutureA0f = C18N.A0f();
            ((C56585SIz) C273418w.A0D(this.A03)).A01(StringFormatUtil.formatStrLocaleSafe("%f,%f", Double.valueOf(location.A00), Double.valueOf(location.A01)), str).addResultCallback(new ECr(settableFutureA0f, 38));
            C1E6.A0E(new C35961H8z(interfaceC36416HRw, liveLocationSession, this, str2, 2), settableFutureA0f, C4aJ.A00);
        }
    }
}

package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Fj9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33052Fj9 {
    public static final void A00(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, C31734ErZ c31734ErZ, Integer num, int i) {
        C24750yX.A0I(fbUserSession, num);
        C24750yX.A0G(c0x0, 5);
        C1C7.A02(null, fbUserSession, 99908);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "ls_inbox2_click");
        if (c62112rgA0A.isSampled()) {
            EQN eqn = new EQN();
            String strA1C = ECK.A1C(eqn);
            eqn.A06("rank", C18O.A0Z());
            AbstractC165607oQ.A1I(eqn, "type", 64);
            AbstractC165607oQ.A1I(eqn, Property.SYMBOL_Z_ORDER_SOURCE, 14);
            AbstractC165607oQ.A1I(eqn, "service_type", 0);
            EQM eqm = new EQM();
            Long lA0l = C18N.A0l(i);
            eqm.A06("absolute_position", lA0l);
            ECK.A1Q(eqm, lA0l, strA1C, c31734ErZ.A01);
            eqm.A01(GRX.A00(num), "type");
            eqm.A01(C2w4.NONE, "item_presence");
            EQL eql = new EQL();
            eql.A07("type", "community");
            eql.A06("member_cnt", Long.valueOf(c31734ErZ.A02));
            eql.A07("membership", c31734ErZ.A06 ? "yes" : "no");
            c62112rgA0A.A7h(eqn, "unit");
            c62112rgA0A.A7h(eqm, "item");
            c62112rgA0A.A7h(eql, "community");
            c62112rgA0A.Beo();
        }
        AbstractC272018e.A05(163933);
        D0A.A00(context, c0x0, Pj8.A0u, fbUserSession, null, CommunityMessagingJoinFlowEntrypoint.A0J, null, new C29706Dwz(16, context, view)).A05(fbUserSession, String.valueOf(c31734ErZ.A01), String.valueOf(c31734ErZ.A00));
    }
}

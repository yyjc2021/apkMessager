package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public abstract class GEf {
    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, C31737Erc c31737Erc, ThreadKey threadKey, Integer num, int i) {
        boolean zA0V = C24750yX.A0V(num, threadKey);
        AbstractC93754aD.A1M(c0x0, fbUserSession);
        if (context != null) {
            C1C7.A02(null, fbUserSession, 99908);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "ls_inbox2_click");
            if (c62112rgA0A.isSampled()) {
                EQN eqn = new EQN();
                String strA1C = ECK.A1C(eqn);
                eqn.A06("rank", 0L);
                AbstractC165607oQ.A1I(eqn, "type", 63);
                AbstractC165607oQ.A1I(eqn, Property.SYMBOL_Z_ORDER_SOURCE, 14);
                AbstractC165607oQ.A1I(eqn, "service_type", 0);
                EQM eqm = new EQM();
                Long lA0l = C18N.A0l(i);
                eqm.A06("absolute_position", lA0l);
                ECK.A1Q(eqm, lA0l, strA1C, c31737Erc.A05);
                eqm.A01(GRX.A00(num), "type");
                long j = c31737Erc.A04;
                eqm.A01(j > 0 ? C2w4.ACTIVE_NOW : C2w4.NONE, "item_presence");
                EQL eql = new EQL();
                eql.A07("type", "channel");
                ECL.A0G(eql, c31737Erc.A06, j);
                eql.A07("membership", c31737Erc.A0C ? "yes" : "no");
                c62112rgA0A.A7h(eqn, "unit");
                c62112rgA0A.A7h(eqm, "item");
                c62112rgA0A.A7h(eql, "community");
                c62112rgA0A.Beo();
            }
            if (!c31737Erc.A0B) {
                AbstractC272018e.A05(163933);
                D0A.A00(context, c0x0, Pj8.A0u, fbUserSession, new C35044Gjb(context, fbUserSession, c31737Erc, threadKey), CommunityMessagingJoinFlowEntrypoint.A0E, null, HKR.A00).A06(fbUserSession, String.valueOf(c31737Erc.A03), String.valueOf(c31737Erc.A05), String.valueOf(c31737Erc.A02), zA0V);
                return;
            }
            if (c31737Erc.A0C) {
                A01(context, c31737Erc);
                return;
            }
            C34820Gfu c34820GfuA02 = ((GDQ) AbstractC272018e.A07(context, 82473)).A02(context, 2132024534, false);
            AbstractC272018e.A05(163933);
            c34820GfuA02.ABM();
            D0A.A00(context, c0x0, Pj8.A0u, fbUserSession, null, CommunityMessagingJoinFlowEntrypoint.A03, null, HKS.A00).A07(fbUserSession, new C22534AnD(10, c31737Erc, context, c34820GfuA02, threadKey, fbUserSession), c31737Erc.A03, c31737Erc.A05);
        }
    }

    public static final void A01(Context context, C31737Erc c31737Erc) {
        C27800D4x c27800D4x = (C27800D4x) AbstractC272018e.A05(83051);
        String strValueOf = String.valueOf(c31737Erc.A05);
        String strA00 = C18M.A00(267);
        C24750yX.A0G(context, 4);
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("fb-messenger").authority("community_channel").appendPath(AbstractC10760Rg.A0Z(AbstractC56223RyW.A00(20), strValueOf));
        if (!AbstractC18130li.A0Q(strA00)) {
            builderAppendPath.appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, strA00);
        }
        ((InterfaceC15950gF) C273418w.A0D(c27800D4x.A02)).Bd4(context, ECG.A06(builderAppendPath));
    }
}

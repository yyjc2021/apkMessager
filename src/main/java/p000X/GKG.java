package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class GKG {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC88804Cb A03;
    public EnumC35341fo A04;
    public boolean A05;

    public static final C29B A00(GKG gkg, ThreadSummary threadSummary) {
        Context context = gkg.A00;
        C273318u.A05(context, 67498);
        StaticUnitConfig staticUnitConfig = C22806As0.A04;
        return C37221j9.A01(TriState.UNSET, AbstractC26334Cbl.A00(), threadSummary, new C37221j9(context, gkg.A02, EnumC35341fo.A06), C4BY.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C31737Erc c31737Erc, GKG gkg, int i) {
        Integer num;
        FbUserSession fbUserSession = gkg.A02;
        AbstractC29061Hl.A04(gkg.A00, fbUserSession, 99908);
        boolean z = gkg.A05;
        C24750yX.A0G(c31737Erc, 0);
        boolean z2 = c31737Erc.A0C;
        if (!z) {
            num = z2 ? C0RG.A15 : c31737Erc.A0B ? C0RG.A1G : C0RG.A0u;
        } else if (z2) {
            num = C0RG.A0Y;
        } else if (c31737Erc.A0B) {
            num = C0RG.A0j;
        }
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(num, c31737Erc);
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
        AbstractC165627oS.A0N().A06(new RunnableC36028HBw(c31737Erc, gkg));
    }

    public final void A02(C31737Erc c31737Erc, int i) {
        C24750yX.A0G(c31737Erc, 0);
        EnumC35341fo enumC35341fo = this.A04;
        if (enumC35341fo != null && enumC35341fo.ordinal() == 0) {
            C2RD c2rd = (C2RD) C272118f.A01(67225);
            FbUserSession fbUserSession = this.A02;
            C24750yX.A0G(fbUserSession, 0);
            C2RD.A05(fbUserSession, c2rd, EnumC28201Db.A07, null, 5);
        }
        if (!c31737Erc.A0B) {
            Context context = this.A00;
            C273318u.A05(context, 163933);
            FbUserSession fbUserSession2 = this.A02;
            C0X0 c0x0 = this.A01;
            CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint = CommunityMessagingJoinFlowEntrypoint.A0E;
            HKP hkp = HKP.A00;
            D0A.A00(context, c0x0, Pj8.A0u, fbUserSession2, new C35043Gja(c31737Erc, this, i), communityMessagingJoinFlowEntrypoint, null, hkp).A06(fbUserSession2, String.valueOf(c31737Erc.A03), String.valueOf(c31737Erc.A05), String.valueOf(c31737Erc.A02), true);
            return;
        }
        if (enumC35341fo == EnumC35341fo.A0A) {
            C272118f.A01(163937);
            if (C18N.A1X(C1CO.A0B(this.A02, 0), 36320257796489362L)) {
                A01(c31737Erc, this, i);
                return;
            }
        }
        Context context2 = this.A00;
        C34820Gfu c34820GfuA01 = ((GDQ) C273318u.A05(context2, 82473)).A01(context2, 2132024534);
        C273318u.A05(context2, 163933);
        c34820GfuA01.ABM();
        FbUserSession fbUserSession3 = this.A02;
        D0A.A00(context2, this.A01, Pj8.A0u, fbUserSession3, null, CommunityMessagingJoinFlowEntrypoint.A0E, null, HKQ.A00).A07(fbUserSession3, new C43756Kke(i, 1, c31737Erc, this, c34820GfuA01), c31737Erc.A03, c31737Erc.A05);
    }
}

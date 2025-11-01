package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.block.network.messagesandcalls.graphql.MessengerBlockHandlerGraphQLImpl$OfflineResult;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public abstract class GLE {
    public static final void A01(C31762EsC c31762EsC, C08S c08s) {
        String str = c31762EsC.A05;
        ThreadKey threadKey = c31762EsC.A01;
        Long lA0c = C18O.A0c(c31762EsC.A07);
        FOX foxA01 = c31762EsC.A02.A01();
        EnumC32502FMu enumC32502FMu = c31762EsC.A03;
        c08s.invoke(str, threadKey, lA0c, foxA01, enumC32502FMu != null ? enumC32502FMu.A00() : null, c31762EsC.A00);
    }

    public static final void A02(C31762EsC c31762EsC, C08T c08t) {
        c08t.invoke(c31762EsC.A01, c31762EsC.A07, c31762EsC.A05, c31762EsC.A02, c31762EsC.A00, c31762EsC.A03, c31762EsC.A04);
    }

    public GSU A03() {
        return this instanceof C32233F6m ? (GSU) C273418w.A0D(((C32233F6m) this).A02) : (GSU) C273418w.A0D(((C32232F6l) this).A02);
    }

    public C180958fI A04() {
        return this instanceof C32233F6m ? (C180958fI) C273418w.A0D(((C32233F6m) this).A09) : (C180958fI) C273418w.A0D(((C32232F6l) this).A07);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(FbUserSession fbUserSession, C31762EsC c31762EsC, InterfaceC36350HPb interfaceC36350HPb) {
        C24750yX.A0G(fbUserSession, 0);
        GvX gvX = new GvX(fbUserSession, c31762EsC, interfaceC36350HPb, this);
        boolean z = this instanceof C32233F6m;
        if (z) {
            C32233F6m c32233F6m = (C32233F6m) this;
            ThreadKey threadKey = c31762EsC.A01;
            String str = c31762EsC.A06;
            if (threadKey == null || str == null || !threadKey.A15()) {
                C32233F6m.A00(c31762EsC, gvX, c32233F6m);
            } else {
                C273418w.A0G(c32233F6m.A0A);
                if (!C30341Nf.A08()) {
                    ((C34136G8n) C273418w.A0D(c32233F6m.A03)).A00(c32233F6m.A01, new EDN(42, gvX, c31762EsC, c32233F6m), str, Long.parseLong(c31762EsC.A07));
                }
            }
        } else {
            C32232F6l c32232F6l = (C32232F6l) this;
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, c31762EsC.A07, "target_id");
            C06T.A00(c06tA0Q, c31762EsC.A05, TraceFieldType.RequestID);
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, Boolean.valueOf(c31762EsC.A08), "should_be_blocked");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31416EmH.class, "BlockMessagesMutation", null, "input", "fbandroid", -1371292386, 384, 2761989173L, 2761989173L, false, true));
            C1081055s c1081155t = C1081055s.A01;
            C24750yX.A0D(c1081155t);
            if (!FbNetworkManager.A07(c32232F6l.A05.A00)) {
                c1081155t = new C1081155t(new MessengerBlockHandlerGraphQLImpl$OfflineResult(null, EnumC94414bQ.A07, null, null, null, null, null, null, null, null, System.currentTimeMillis(), -1L, -1L, true));
            } else if (C18N.A1X(C180958fI.A00((C180958fI) C273418w.A0D(c32232F6l.A07)), 36313467451743444L)) {
                c99824lLA02.A04(10);
            }
            boolean zA1X = AbstractC93744aC.A1X(c1081155t, c1081155t);
            C1OB c1obA02 = C1O9.A02(c32232F6l.A01);
            AbstractC93734aB.A1N(c99824lLA02, 529121621636450L);
            C273418w.A0J(c32232F6l.A08, new H8P(2, gvX, c32232F6l, c31762EsC, zA1X), c1obA02.A05(c99824lLA02, c1081155t));
        }
        if (ECK.A1a(A04())) {
            return;
        }
        A02(c31762EsC, new HIs(z ? (C34447GSv) ((C32233F6m) this).A0B.getValue() : ((C32232F6l) this).A09, c31762EsC.A08 ? 0 : 1));
    }
}

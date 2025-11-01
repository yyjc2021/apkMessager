package p000X;

import android.os.Bundle;
import com.facebook.browserextensions.ipc.messengerplatform.permission.AskPermissionJSBridgeCall;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;

/* renamed from: X.NhZ */
/* loaded from: classes9.dex */
public final class C49149NhZ implements InterfaceC50585Ob1 {
    public AskPermissionJSBridgeCall A00;
    public final C273418w A01 = AbstractC165607oQ.A0O();

    public final void A00(Throwable th) {
        int iA00;
        String strA03;
        AskPermissionJSBridgeCall askPermissionJSBridgeCall = this.A00;
        if (askPermissionJSBridgeCall == null) {
            C273418w.A06(this.A01).DBI("AskPermissionDataHandler", "JS bridge is empty");
            return;
        }
        GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
        if (graphQLErrorFromException != null) {
            iA00 = graphQLErrorFromException.code;
            strA03 = graphQLErrorFromException.A03();
        } else {
            iA00 = AbstractC48424N4m.A00(C0RG.A0J);
            strA03 = null;
        }
        askPermissionJSBridgeCall.A05(iA00, strA03);
    }

    @Override // p000X.OTL
    public boolean BRt(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        return AbstractC47083Mc1.A00(bundle) == C0RG.A0N;
    }

    @Override // p000X.InterfaceC50585Ob1
    public void C3w(Bundle bundle) {
        this.A00 = null;
    }

    @Override // p000X.InterfaceC50585Ob1
    public void CQd(Bundle bundle) {
    }
}

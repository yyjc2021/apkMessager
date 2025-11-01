package p000X;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.payments.p2p.phases.PaymentPhaseActivity;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class NvO implements InterfaceC50515OWh {
    public final DialogInterface.OnClickListener A00 = DialogInterfaceOnClickListenerC48749NQv.A01(this, 52);

    public void A00(DialogInterface dialogInterface) {
        if (this instanceof LxY) {
            return;
        }
        if (this instanceof LxX) {
            NwA nwA = (NwA) ((LxX) this).A00.A00;
            if (nwA.A05 != null) {
                nwA.A05.A05(new C47959MrA(null, C0RG.A01));
                return;
            }
            return;
        }
        if (this instanceof LxW) {
            return;
        }
        if (!(this instanceof C46344Lxa)) {
            C24750yX.A0G(dialogInterface, 0);
            dialogInterface.dismiss();
            return;
        }
        C46344Lxa c46344Lxa = (C46344Lxa) this;
        switch (c46344Lxa.f2776$t) {
            case 0:
                ((C46319Lwf) c46344Lxa.A00).A00.AGE(0, null);
                break;
            case 1:
                ((C47792MoL) c46344Lxa.A00).A00.AGE(0, null);
                break;
            case 2:
                Activity activityA1Q = ((C62082rd) c46344Lxa.A00).A1Q();
                if (activityA1Q != null) {
                    activityA1Q.setResult(0);
                    activityA1Q.finish();
                    break;
                }
                break;
            case 3:
                ((C47812Mof) c46344Lxa.A00).A00.A04.onCancel();
                break;
            default:
                ((PaymentPhaseActivity) c46344Lxa.A00).finish();
                break;
        }
    }

    @Override // p000X.InterfaceC50515OWh
    public InterfaceC50514OWg B1g() {
        String strA0c;
        Uri.Builder builderBuildUpon;
        if (!(this instanceof LxZ)) {
            return null;
        }
        LxZ lxZ = (LxZ) this;
        C79183m8 c79183m8 = (C79183m8) AbstractC059703u.A01(C79183m8.class, lxZ.A00);
        if (c79183m8 == null) {
            return null;
        }
        GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(c79183m8);
        int iA00 = graphQLErrorFromException != null ? graphQLErrorFromException.A00() : c79183m8.result.mErrorSubCode;
        Map map = LxZ.A02;
        Integer numValueOf = Integer.valueOf(iA00);
        int i = map.containsKey(numValueOf) ? 2132029950 : 2132029949;
        if (map.containsKey(numValueOf)) {
            builderBuildUpon = AbstractC93734aB.A0G("https://www.facebook.com/help/").buildUpon();
            strA0c = AnonymousClass001.A0c(numValueOf, map);
        } else {
            Uri uriA0G = AbstractC93734aB.A0G("https://www.facebook.com/help/contact/");
            Map map2 = LxZ.A01;
            strA0c = map2.containsKey(numValueOf) ? AnonymousClass001.A0c(numValueOf, map2) : "1333677766662195";
            builderBuildUpon = uriA0G.buildUpon();
        }
        Uri uriA0A = AbstractC22356AkH.A0A(builderBuildUpon.appendPath(strA0c), "entry", String.valueOf(iA00));
        C24750yX.A0F(uriA0A);
        return new NvM(uriA0A, lxZ, i);
    }

    @Override // p000X.InterfaceC50515OWh
    public InterfaceC50514OWg B6g() {
        return new NvL(this, 2);
    }
}

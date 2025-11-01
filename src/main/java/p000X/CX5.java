package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.List;

/* loaded from: classes6.dex */
public final class CX5 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public C22479AmJ A00(List list, List list2) {
        C27164Cpv c27164Cpv = (C27164Cpv) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A00;
        Context contextA0D = C18N.A0D();
        C24750yX.A0G(fbUserSession, 0);
        EZI ezi = new EZI(79);
        ezi.A0A("client_mutation_id", C18P.A0i());
        ezi.A0B("users_to_add", list);
        ezi.A0B("users_to_remove", list2);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "data");
        return new C22479AmJ(C22372AkY.A00(C22440Alf.A00(c27164Cpv, AbstractC22357AkI.A0X(c27164Cpv.A01).A01(contextA0D, fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23736BJt.class, "FbQuicksnapMuteOrUnmuteMutation", null, "data", "fbandroid", 1101262715, 32, 3038437091L, 3038437091L, false, true)), C18P.A0i()), 32), 22), 17);
    }
}

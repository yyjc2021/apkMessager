package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.ErO */
/* loaded from: classes7.dex */
public final class C31723ErO extends AbstractC46989MZk {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public C31723ErO() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC46989MZk
    public NG4 A00() {
        return (NG4) C273418w.A0D(this.A04);
    }

    @Override // p000X.AbstractC46989MZk
    public C5LB A01() {
        return ECH.A0d(this.A03);
    }

    @Override // p000X.AbstractC46989MZk
    public final ListenableFuture A02(FbUserSession fbUserSession, String str, String str2, String str3) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C06T c06tA0H = ECI.A0H(GraphQlCallInput.A02, ((C84883x4) C273418w.A0D(this.A02)).A00(), "nt_context");
        C06T.A00(c06tA0H, str2, AbstractC44809L6o.A00(564));
        C06T.A00(c06tA0H, str, AbstractC44809L6o.A00(30));
        C06T.A00(c06tA0H, str3, AbstractC44809L6o.A00(50));
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0H, graphQlQueryParamSetA0U, "input");
        C84803wu c84803wu = new C84803wu(C30777Ebo.class, "IXTEnrolmentTriggerMutation", null, "input", "fbandroid", 1552878889, 96, 2728713471L, 2728713471L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6A17 = ECF.A17();
        ECG.A1R(c1f6A17, 109250890);
        ECG.A1R(c1f6A17, -338181066);
        ECG.A1R(c1f6A17, 1735518709);
        c1f6A17.build();
        return ECI.A0p(c1obA02, new C99824lL(c84803wu), 615301026105948L);
    }

    @Override // p000X.AbstractC46989MZk
    public /* bridge */ /* synthetic */ Object A03(Object obj) {
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4 = (HT4) obj;
        C24750yX.A0G(ht4, 0);
        HT4 ht4A0J3 = C18N.A0J(ht4, C30776Ebn.class, -1399152957, 537694790);
        if (ht4A0J3 == null || (ht4A0J = C18N.A0J(ht4A0J3, C30775Ebm.class, -907689876, -597379722)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C30774Ebl.class, 336560847, 685613968)) == null) {
            return null;
        }
        return AbstractC165607oQ.A0H(ht4A0J2, C58462jc.class, -650232105, -988564847);
    }

    @Override // p000X.AbstractC46989MZk
    public final boolean A04() {
        return false;
    }
}

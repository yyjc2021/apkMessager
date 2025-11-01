package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.J8q */
/* loaded from: classes8.dex */
public final class C40295J8q {
    public MutableLiveData A00;
    public FbUserSession A01;
    public MZZ A02;
    public OW6 A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public Function0 A09;
    public Function1 A0A;
    public boolean A0B;

    public final void A00(EnumC40006IyV enumC40006IyV) {
        int iOrdinal = enumC40006IyV.ordinal();
        this.A0B = (iOrdinal == 3 || iOrdinal == 1) ? false : true;
        AbstractC22357AkI.A0G(this.A06).A00(this.A00, iOrdinal != 1 ? iOrdinal != 5 ? TriState.UNSET : TriState.NO : TriState.YES);
    }

    public final void A01(boolean z, boolean z2) {
        Function1 function1;
        EnumC39760IuT enumC39760IuT;
        this.A02.A01(z ? EnumC40006IyV.CONSENTED : EnumC40006IyV.WITHDRAWN);
        if (z) {
            function1 = this.A0A;
            if (function1 != null) {
                enumC39760IuT = EnumC39760IuT.A02;
                function1.invoke(enumC39760IuT);
            }
        } else {
            C51711Oyf c51711Oyf = new C51711Oyf(C273418w.A0B(this.A08), ((G7O) AbstractC272018e.A05(98659)).A00());
            C48c c48cEdit = c51711Oyf.A00.edit();
            c48cEdit.Cph(c51711Oyf.A01);
            c48cEdit.commit();
            function1 = this.A0A;
            if (function1 != null) {
                enumC39760IuT = EnumC39760IuT.A04;
                function1.invoke(enumC39760IuT);
            }
        }
        if (z2) {
            C273418w.A0G(this.A05);
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, z ? "CONSENTED" : "WITHDRAWN", "consent_state");
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            c1obA02.A04(ECJ.A0C(graphQlQueryParamSetA0U, new C84803wu(I31.class, "UpsertConsentStateMutation", null, "input", "fbandroid", -420099781, 384, 451143828L, 451143828L, false, true)));
        }
    }
}

package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.OKa */
/* loaded from: classes9.dex */
public final class C50279OKa extends Thread {
    public static final String __redex_internal_original_name = "FBAutofillSoftKeyboardInitHandler$initializePaymentSoftKeyboard$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ NG9 A02;
    public final /* synthetic */ MOM A03;

    public C50279OKa(Context context, View view, NG9 ng9, MOM mom) {
        this.A03 = mom;
        this.A02 = ng9;
        this.A00 = context;
        this.A01 = view;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        AbstractC272018e.A05(68643);
        FbUserSession fbUserSession = this.A03.A00;
        NG9 ng9 = this.A02;
        C99414kg c99414kg = new C99414kg(this.A00, fbUserSession, ng9.A07.A03.A03);
        View view = this.A01;
        MZY mzy = new MZY();
        mzy.A01 = ng9;
        mzy.A00 = view;
        C49107Ngd c49107Ngd = new C49107Ngd(mzy);
        FbUserSession fbUserSession2 = c99414kg.A03;
        C273418w c273418wA00 = C273518x.A00(81950);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, c273418wA00);
        C84783ws c84783ws = new C84783ws(C45520LfI.class, null, "FBIABAutofillBloksGraphQLRootQuery", null, "fbandroid", null, -1477252608, 0, 3067395366L, 3067395366L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        ECG.A1R(c1f6, -338181066);
        c1f6.build();
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C1E6.A0D(L9u.A00(OPY.A00, c49107Ngd, 5), ECG.A0A(fbUserSession2, c84793wtA07));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ng9.A0B = mzy;
    }
}

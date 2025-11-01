package p000X;

import android.content.Context;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DEO implements Preference.OnPreferenceClickListener {

    /* renamed from: $t */
    public final int f1170$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DEO(Context context, FbUserSession fbUserSession, C27382Cty c27382Cty, int i) {
        this.f1170$t = i;
        this.A02 = c27382Cty;
        if (1 - i != 0) {
            this.A00 = context;
            this.A01 = fbUserSession;
        } else {
            this.A01 = fbUserSession;
            this.A00 = context;
        }
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        Function1 function1;
        Object c29706Dwz;
        Object obj;
        Object obj2;
        int i;
        switch (this.f1170$t) {
            case 0:
                ((MXy) this.A02).A00();
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06(AbstractC44809L6o.A00(30), "TEST_HELLO_WORLD");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(B84.class, null, "TestIXTEnrolmentHeaderResponseQuery", null, "fbandroid", null, 846153445, 0, 3049821981L, 3049821981L, false, true));
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                c84793wtA0F.A00 = C1CL.A02(fbUserSession);
                LIY liy = (LIY) this.A00;
                C85303yD c85303yDA03 = C1O9.A02(fbUserSession).A03(c84793wtA0F);
                C1E6.A0C(liy.A02, C28534DcO.A00(this, 1), c85303yDA03);
                break;
            case 1:
                C27382Cty c27382Cty = (C27382Cty) this.A02;
                ((C468224d) C273418w.A0D(c27382Cty.A03)).A04();
                Context context = (Context) this.A00;
                AbstractC22362AkN.A15(context, C4TN.A00(context, AbstractC44809L6o.A00(117)), c27382Cty.A0F);
                break;
            case 2:
                function1 = (Function1) this.A00;
                c29706Dwz = new C29706Dwz(42, this.A01, this.A02);
                function1.invoke(c29706Dwz);
                break;
            case 3:
                C27382Cty c27382Cty2 = (C27382Cty) this.A02;
                C27382Cty.A00((Context) this.A00, "Delete recovery code from Block store", 0);
                C100514mk c100514mk = (C100514mk) C273418w.A0D(c27382Cty2.A01);
                C48c c48cEdit = C100514mk.A01(c100514mk).edit();
                c48cEdit.Cph(AbstractC462821t.A01(C100514mk.A00(c100514mk), C1DM.A5S));
                c48cEdit.Cph(AbstractC462821t.A01(C100514mk.A00(c100514mk), C1DM.A5T));
                c48cEdit.Cph(AbstractC462821t.A01(C100514mk.A00(c100514mk), C1DM.A5U));
                c48cEdit.commitImmediately();
                C105174wg c105174wg = (C105174wg) C273418w.A0D(c27382Cty2.A02);
                C48c c48cA0A = C273418w.A0A(c105174wg.A01);
                C28061Ce c28061Ce = C1DM.A5W;
                C0M4 c0m4 = c105174wg.A02.A00;
                c48cA0A.Cph(AbstractC462821t.A01((C462721s) c0m4.get(), c28061Ce));
                c48cA0A.Cph(AbstractC462821t.A01((C462721s) c0m4.get(), C1DM.A5X));
                c48cA0A.commitImmediately();
                break;
            case 4:
                function1 = (Function1) this.A00;
                obj = this.A02;
                obj2 = this.A01;
                i = 15;
                c29706Dwz = new C29970E3l(i, obj2, obj);
                function1.invoke(c29706Dwz);
                break;
            case 5:
                function1 = (Function1) this.A00;
                obj = this.A02;
                obj2 = this.A01;
                i = 16;
                c29706Dwz = new C29970E3l(i, obj2, obj);
                function1.invoke(c29706Dwz);
                break;
            default:
                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(((C27382Cty) this.A02).A0A)).A04((Context) this.A01);
                c23061AwOA04.A0P("Sender Ids");
                C23050Aw5 c23050Aw5 = (C23050Aw5) this.A00;
                DialogInterfaceOnClickListenerC27902DCq dialogInterfaceOnClickListenerC27902DCq = DialogInterfaceOnClickListenerC27902DCq.A00;
                C40243J6g c40243J6g = ((HT8) c23061AwOA04).A00;
                c40243J6g.A0G = c23050Aw5;
                c40243J6g.A07 = dialogInterfaceOnClickListenerC27902DCq;
                c23061AwOA04.A03();
                break;
        }
        return true;
    }

    public DEO(int i, Object obj, Object obj2, Object obj3) {
        this.f1170$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }
}

package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes5.dex */
public final class A6g implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f711$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public A6g(Object obj, Object obj2, String str, int i) {
        this.f711$t = i;
        this.A01 = obj2;
        this.A02 = str;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f711$t) {
            case 0:
                ((C135256Vv) ((C6WO) this.A00).A03.get()).A03(C0RG.A02, this.A02);
                break;
            case 1:
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A02, ECE.A00(575)), graphQlQueryParamSetA0U, "input");
                C1OB c1obA02 = C1O9.A02((FbUserSession) this.A00);
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C194389Fe.class, "MentorshipProgramLeaveMutation", null, "input", "fbandroid", 1705366931, 192, 3442519553L, 3442519553L, false, true));
                AbstractC93734aB.A1N(c99824lLA02, 318929669316346L);
                c1obA02.A04(c99824lLA02);
                dialogInterface.dismiss();
                break;
            default:
                C8GS c8gs = (C8GS) this.A01;
                ((C8GT) C273418w.A0D(c8gs.A0D)).A04(this.A02, C0RG.A0Y);
                C8GS.A00((Context) this.A00, new C207029ru("stop_screen_sharing_nux", AbstractC165637oT.A1Y(c8gs.A08)), c8gs);
                break;
        }
    }
}

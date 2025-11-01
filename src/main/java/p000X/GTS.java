package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GTS implements DialogInterface.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C32818Fcf A02;
    public final /* synthetic */ User A03;

    public GTS(C273418w c273418w, C32818Fcf c32818Fcf, User user, int i) {
        this.A03 = user;
        this.A02 = c32818Fcf;
        this.A00 = i;
        this.A01 = c273418w;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C57772iK c57772iK = (C57772iK) C273418w.A0D(this.A01);
        UserKey userKey = this.A03.A0n;
        C24750yX.A0C(userKey);
        C57792iM c57792iM = c57772iK.A05;
        FbUserSession fbUserSession = c57772iK.A01;
        String str = userKey.f3830id;
        C24750yX.A0C(str);
        c57792iM.A03(str);
        if (C18N.A1X(C1CO.A03(), 72341693240974848L)) {
            EZI ezi = new EZI(59);
            ezi.A0B("participants", ImmutableList.m411of((Object) userKey.f3830id));
            ezi.A0A("action_name", "UNMUTE");
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0U, new C84803wu(C31207Eip.class, "MontageUnmuteOrUnsnoozeMutation", null, "input", "fbandroid", -1487012596, 192, 37112697L, 37112697L, false, true));
            ED8.A03(ECI.A0p(C1O9.A02(fbUserSession), c99824lLA00, 1567251216773138L), c57772iK, userKey, ECI.A18(), 36);
        } else {
            C273418w.A0E(c57772iK.A02).execute(new HC7(c57772iK, userKey));
        }
        C30469EOt c30469EOt = this.A02.A07;
        int i2 = this.A00;
        c30469EOt.A09.remove(i2);
        c30469EOt.A09(i2);
    }
}

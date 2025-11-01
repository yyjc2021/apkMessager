package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.6WA */
/* loaded from: classes4.dex */
public final class C6WA extends C7L8 {
    public static void A00(FbUserSession fbUserSession, C58462jc c58462jc) {
        HT4 ht4A0J;
        String strA0m;
        C7IX c7ix;
        C84803wu c84803wu;
        if (c58462jc == null || (ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 1400838279, -495572513)) == null || (strA0m = ht4A0J.A0m()) == null || (c7ix = (C7IX) ht4A0J.A0W(C7IX.class, 2065169800, 2645995, 392555168)) == null || c7ix.A0w() == null) {
            return;
        }
        boolean zA01 = A01(c58462jc);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "MESSENGER_BANNER", "surface");
        if (zA01) {
            C06T.A00(c06tA0Q, strA0m, "followee_id");
            c84803wu = new C84803wu() { // from class: X.7H0
            };
        } else {
            C06T.A00(c06tA0Q, strA0m, "followee_id");
            c84803wu = new C84803wu() { // from class: X.7Gz
            };
        }
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c84803wu).A00, "input");
        C99824lL c99824lL = new C99824lL(c84803wu);
        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("MarketplaceUserProfile", C64Z.class, -493539821);
        c64z.setString("id", ((HT4) c7ix.A0w().A0M(-142346046, C58462jc.class, -493539821)).A0m());
        c64z.A0A(AbstractC50862Ofx.A00(249), !A01(c58462jc));
        c99824lL.A0A((HT4) c64z.getResult(C58462jc.class, -493539821));
        C1O9.A02(fbUserSession).A04(c99824lL);
    }

    public static boolean A01(C58462jc c58462jc) {
        C7IX c7ix;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 1400838279, -495572513);
        return (ht4A0J == null || (c7ix = (C7IX) ht4A0J.A0W(C7IX.class, 2065169800, 2645995, 392555168)) == null || c7ix.A0w() == null || !c7ix.A0w().A0M(-142346046, C58462jc.class, -493539821).getBooleanValue(-1829945575)) ? false : true;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "TOGGLE_FOLLOW_SELLER";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        A00(fbUserSession, this.A00);
    }
}

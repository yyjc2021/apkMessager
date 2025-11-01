package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes6.dex */
public final class DWt implements InterfaceC164337lz {
    public Context A00;
    public FbUserSession A01;
    public BOZ A02;
    public C27461CvV A03;

    @Override // p000X.InterfaceC164337lz
    public String Azh() {
        return "PrivateReplyTabMessageSender";
    }

    @Override // p000X.InterfaceC164337lz
    public void Csk(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
    }

    @Override // p000X.InterfaceC164337lz
    public void CvF(FbUserSession fbUserSession, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2) {
        String strA0t;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC164647mX, fbUserSession);
        CU3 cu3 = (CU3) C1C7.A02(null, fbUserSession, 83000);
        String str3 = ((C5W2) interfaceC164647mX).A03;
        int length = str3.length() - (zA0Q ? 1 : 0);
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean zA1K = AbstractC93764aE.A1K(str3, i2);
            if (z) {
                if (!zA1K) {
                    break;
                } else {
                    length--;
                }
            } else if (zA1K) {
                i++;
            } else {
                z = true;
            }
        }
        String string = str3.subSequence(i, length + 1).toString();
        this.A03.A00.onBackPressed();
        Context context = this.A00;
        BOZ boz = this.A02;
        C28534DcO c28534DcOA00 = C28534DcO.A00(this, 59);
        C24750yX.A0G(context, 0);
        C24750yX.A0H(boz, zA0Q ? 1 : 0, string);
        String strA0m = boz.A0m();
        if (strA0m == null || (strA0t = boz.A0t(-1315071412)) == null) {
            return;
        }
        FbUserSession fbUserSession2 = cu3.A00;
        AbstractC22363AkO.A1T(C18O.A0c(strA0m), AbstractC22354AkF.A04(fbUserSession2, 0), fbUserSession2, "biim_private_reply_send_click");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA0t, AbstractC50862Ofx.A00(78));
        C06T.A00(c06tA0Q, strA0t, "activity_id");
        C06T.A00(c06tA0Q, string, "message_body");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23688BHx.class, "PrivateReplyCommentReplyMutation", null, "input", "fbandroid", 1165681781, 384, 3823756330L, 3823756330L, false, zA0Q));
        D38 d38 = (D38) AbstractC29061Hl.A06(fbUserSession2, 83034);
        d38.A02.add(strA0m);
        D38.A00(d38);
        C273418w.A0J(cu3.A01, new C35961H8z(d38, c28534DcOA00, cu3, strA0m, 5), AbstractC22359AkK.A0t(fbUserSession2, c99824lLA02));
    }
}

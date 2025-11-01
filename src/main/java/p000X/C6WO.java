package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.6WO */
/* loaded from: classes4.dex */
public final class C6WO extends AbstractC1518678r {
    public ThreadSummary A00;
    public InterfaceC76673fl A01;
    public final Context A04 = (Context) AbstractC272018e.A09(null, 66026);
    public final C0M4 A03 = new C271918d((InterfaceC76673fl) null, 69316);
    public final C0M4 A05 = new C271818c(16421);
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 68401);

    public C6WO(C45U c45u) {
        this.A01 = c45u.BBz();
    }

    public void A00(Context context, FbUserSession fbUserSession, Boolean bool, String str, String str2, String str3) {
        ((C135256Vv) this.A03.get()).A03(C0RG.A1O, str3);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "message_thread_id");
        C06T.A00(c06tA0Q, bool, "should_update_thread_label");
        C06T.A00(c06tA0Q, "MESSENGER_BANNER", "surface");
        C06T.A00(c06tA0Q, AnonymousClass001.A0K(), "is_mark_as_paid");
        C84803wu c84803wu = new C84803wu() { // from class: X.7Gy
        };
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c84803wu).A00, "input");
        Object obj = HTY.A01;
        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("ProfileSellingInvoiceCreateResponsePayload", C64Z.class, 149793892);
        TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MessageThread", C64Z.class, -1903542271);
        treeBuilderJNI2.setString("id", str);
        treeBuilderJNI.setTree("thread", treeBuilderJNI2.getResult(C58462jc.class, -1903542271));
        HT4 ht4 = (HT4) treeBuilderJNI.getResult(C58462jc.class, 149793892);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C99824lL c99824lL = new C99824lL(c84803wu);
        c99824lL.A0A(ht4);
        ListenableFuture listenableFutureA05 = c1obA02.A05(c99824lL, C1081055s.A01);
        C1E6.A0C(this.A05, new AOK(context, fbUserSession, this, str3), listenableFutureA05);
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025180;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "MARK_AS_PAID";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        C58462jc c58462jc = super.A00;
        C58462jc c58462jc2 = super.A01;
        if (c58462jc == null || c58462jc2 == null) {
            return;
        }
        String strA0m = c58462jc2.A0m();
        ThreadSummary threadSummary = this.A00;
        String strA05 = AbstractC42030JuA.A05(threadSummary);
        String strA0m2 = c58462jc.A0m();
        String strA04 = AbstractC42030JuA.A04(threadSummary);
        if (strA0m2 == null || strA0m == null || strA05 == null || strA04 == null) {
            return;
        }
        ((C135256Vv) this.A03.get()).A03(C0RG.A1G, strA0m2);
        C23061AwO c23061AwOA04 = ((C93784aG) this.A02.get()).A04(context);
        c23061AwOA04.A0M(2132025183);
        c23061AwOA04.A0J(C18O.A0f(context, strA04, C18N.A1X(C1CO.A08(), 36311100927576804L) ? 2132025182 : 2132025181));
        c23061AwOA04.A0D(new DialogInterfaceOnClickListenerC42085JvE(context, fbUserSession, this, strA0m, strA05, strA0m2), 2132021597);
        c23061AwOA04.A06(new A6Y(fbUserSession, this, strA0m2));
        c23061AwOA04.A07(new A6g(this, fbUserSession, strA0m2, 0));
        c23061AwOA04.A0L().show();
    }
}

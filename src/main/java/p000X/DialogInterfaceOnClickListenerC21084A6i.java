package p000X;

import android.content.DialogInterface;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.A6i */
/* loaded from: classes5.dex */
public final class DialogInterfaceOnClickListenerC21084A6i implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f712$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public DialogInterfaceOnClickListenerC21084A6i(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f712$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A03 = obj4;
        this.A01 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.f712$t == 0) {
            C136146Zv c136146Zv = (C136146Zv) this.A03;
            C136146Zv.A01((Intent) this.A01, (Fragment) this.A00, c136146Zv, (ThreadKey) this.A02);
            return;
        }
        C6WP c6wp = (C6WP) this.A00;
        NLB nlb = (NLB) c6wp.A06.get();
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        ML0 ml0 = ML0.INIT;
        ML2 ml2 = ML2.MARK_AS_SHIPPED;
        McomThreadIds mcomThreadIds = (McomThreadIds) this.A03;
        nlb.A02(fbUserSession, ml0, ml2, mcomThreadIds, null, "mas_update_invoice");
        ((C135256Vv) c6wp.A07.get()).A03(C0RG.A08, mcomThreadIds.A05);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, mcomThreadIds.A04, "message_thread_id");
        C06T.A00(c06tA0Q, "MARK_AS_SHIPPED", "invoice_action");
        C06T.A00(c06tA0Q, AbstractC93724aA.A00(116), "surface");
        String str = mcomThreadIds.A01;
        if (str != null) {
            C06T.A00(c06tA0Q, str, "invoice_id");
        }
        C193849Dc c193849Dc = new C193849Dc();
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c193849Dc).A00, "input");
        ImmutableList.builder().build();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C99824lL c99824lL = new C99824lL(c193849Dc);
        Object obj = HTY.A01;
        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(C18M.A00(142), C64Z.class, 1974034426);
        TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("ProfileSellingInvoiceActionResponsePayload", C64Z.class, -161871889);
        TreeBuilderJNI treeBuilderJNI3 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(AbstractC93724aA.A00(60), C64Z.class, -1679975646);
        treeBuilderJNI3.setString("id", mcomThreadIds.A03);
        treeBuilderJNI2.setTree("thread", treeBuilderJNI3.getResult(C58462jc.class, -1679975646));
        treeBuilderJNI.setTree("profile_selling_invoice_action", treeBuilderJNI2.getResult(C58462jc.class, -161871889));
        c99824lL.A0A((HT4) treeBuilderJNI.getResult(C58462jc.class, 1974034426));
        ListenableFuture listenableFutureA04 = c1obA02.A04(c99824lL);
        C1E6.A0C(c6wp.A08, new C191138zB(this, 3), listenableFutureA04);
    }
}

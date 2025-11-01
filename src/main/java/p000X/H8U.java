package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.attachment.image.ThreadViewImageAttachmentView;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class H8U implements C4LW {

    /* renamed from: $t */
    public final int f2040$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public H8U(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2040$t = i2;
        this.A04 = obj4;
        this.A01 = obj2;
        this.A00 = i;
        this.A03 = obj3;
        this.A02 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2040$t) {
            case 0:
                C24750yX.A0G(th, 0);
                break;
            case 1:
                int i = this.A00;
                if (i != -1) {
                    C273418w.A0C(AbstractC34434GRt.A00).markerEnd(5507423, i, (short) 3);
                }
                F2m f2m = (F2m) this.A01;
                F2m.A0A((CreateCustomizableGroupParams) this.A02, f2m, th);
                ((C34446GSu) f2m.A0C.get()).A08(i, th.toString(), false);
                GDZ gdz = (GDZ) this.A03;
                C34820Gfu.A01(this.A04);
                gdz.A03(ServiceException.A00(th));
                f2m.A0d = false;
                ECG.A1H((D8Q) f2m.A0r.get(), 40);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                if (!(th instanceof CancellationException)) {
                    CallerContext callerContext = ThreadViewImageAttachmentView.A0Q;
                    C18960nH.A08(ThreadViewImageAttachmentView.class, "Failed to get ImageSource from ImagePipelineWrapper.", th, new Object[0]);
                    break;
                }
                break;
            default:
                C18N.A0V(((C41697Jlz) this.A01).A03).markerPoint(238954909, this.A00, "mutation_fail_in_mutation_listener", th.getMessage());
                ((InterfaceC44474KxG) this.A03).onFailure(th);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC162197iL interfaceC162197iLA01;
        C1076953w c1076953wA03;
        boolean zEquals;
        switch (this.f2040$t) {
            case 0:
                ECS ecs = (ECS) obj;
                boolean z = ecs != null ? ecs.mResultSet.getBoolean(0, 2) : false;
                AbstractC165617oR.A1Z((Function1) this.A02, z);
                if (!z) {
                    ((C27859DAp) this.A04).A08();
                    return;
                }
                long j = ecs != null ? ecs.mResultSet.getLong(0, 0) : Long.MIN_VALUE;
                C27859DAp c27859DAp = (C27859DAp) this.A04;
                int i = this.A00;
                Object obj2 = this.A03;
                Object obj3 = this.A01;
                c27859DAp.A04 = j;
                c27859DAp.A0B(c27859DAp.A09, new C43756Kke(i, 2, obj3, c27859DAp, obj2));
                c27859DAp.A07().A02(c27859DAp.A0G.A01);
                c27859DAp.A01++;
                return;
            case 1:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                F2m f2m = (F2m) this.A01;
                CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) this.A02;
                if (threadSummary != null) {
                    ThreadKey threadKey = threadSummary.A0i;
                    List list = (List) f2m.A1A.clone();
                    list.add(f2m.A0t.get());
                    long jA0x = createCustomizableGroupParams.A0K ? threadKey.A0x() : threadKey.A03;
                    FOW fowA00 = AbstractC33234FmA.A00(f2m.A0K);
                    ((C78643l3) f2m.A08.get()).A03(AbstractC77253iK.A00(threadKey), fowA00, ImmutableList.copyOf((Collection) list), createCustomizableGroupParams.A0E, jA0x);
                    ((C78643l3) f2m.A08.get()).A04(fowA00, jA0x);
                    C34446GSu c34446GSu = (C34446GSu) f2m.A0C.get();
                    int i2 = this.A00;
                    c34446GSu.A08(i2, null, true);
                    if (i2 != -1) {
                        ECr.A01(((C112715Pz) C1C7.A04(f2m.A06, 66406)).A01(null, threadKey.A01), this, 81);
                    }
                } else {
                    F2m.A0A(createCustomizableGroupParams, f2m, ECF.A1I("Result is null on success."));
                    ((C34446GSu) f2m.A0C.get()).A08(this.A00, "Result is null on success.", false);
                }
                f2m.A1a((C34820Gfu) this.A04, (GDZ) this.A03, threadSummary);
                return;
            case 2:
                G1B g1b = (G1B) obj;
                C24750yX.A0G(g1b, 0);
                ThreadViewImageAttachmentView threadViewImageAttachmentView = (ThreadViewImageAttachmentView) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                CallerContext callerContext = ThreadViewImageAttachmentView.A0Q;
                ImmutableList immutableList = threadViewImageAttachmentView.A0F;
                C24750yX.A0F(immutableList);
                ImageAttachmentData imageAttachmentData = (ImageAttachmentData) AbstractC93744aC.A0g(immutableList, this.A00);
                synchronized (threadViewImageAttachmentView) {
                    AnonymousClass541 anonymousClass541A00 = C53Y.A00((C2CD[]) g1b.A01.toArray(new C2CD[0]));
                    C2A6 c2a6 = threadViewImageAttachmentView.A0O;
                    Message message = threadViewImageAttachmentView.A0C;
                    C24750yX.A0F(message);
                    if (c2a6.A02(imageAttachmentData, C0RG.A00, C2A7.A0B(fbUserSession, message))) {
                        Message message2 = threadViewImageAttachmentView.A0C;
                        C24750yX.A0F(message2);
                        interfaceC162197iLA01 = C53Y.A01(c2a6.A00(imageAttachmentData, message2));
                    } else {
                        interfaceC162197iLA01 = C53Y.A01(g1b.A00);
                    }
                    c1076953wA03 = C5LL.A03(interfaceC162197iLA01, anonymousClass541A00);
                }
                AbstractC1286864n.A04((View) this.A02, new EZA(fbUserSession, g1b, threadViewImageAttachmentView), new C53F((C53G) this.A03), c1076953wA03, ThreadViewImageAttachmentView.A0Q);
                return;
            default:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                C41697Jlz c41697Jlz = (C41697Jlz) this.A01;
                C0M4 c0m4 = c41697Jlz.A03;
                QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                int i3 = this.A00;
                quickPerformanceLoggerA0V.markerPoint(238954909, i3, "mutation_success_in_mutation_listener");
                C1O2 c1o2 = (C1O2) this.A04;
                C18N.A0V(c0m4).markerAnnotate(238954909, i3, "optin_state_post_mutation", C41697Jlz.A00(graphQLResult));
                if (c1o2 != null) {
                    C18N.A0V(c0m4).markerAnnotate(238954909, i3, "token_refresh_type", c1o2.mValue);
                }
                String strA00 = C41697Jlz.A00(graphQLResult);
                if (strA00 == null) {
                    zEquals = false;
                } else {
                    zEquals = strA00.equals("in");
                    if (zEquals) {
                        C18N.A0V(c0m4).markerPoint(238954909, i3, "optin_state_changed_to_in_successfully");
                    }
                }
                if (c1o2 == null) {
                    C18N.A0V(c0m4).markerPoint(238954909, i3, "token_refresh_type_null");
                    ((InterfaceC44474KxG) this.A03).onSuccess(C41697Jlz.A00(graphQLResult));
                    C18N.A0V(c0m4).markerEnd(238954909, i3, (short) 2);
                    return;
                } else {
                    KII kii = new KII(graphQLResult, this, 0);
                    if (zEquals) {
                        C18N.A0V(c0m4).markerPoint(238954909, i3, "fetch_dialtone_token_request_sent");
                    }
                    C0M4 c0m42 = c41697Jlz.A02;
                    ((C41771sF) c0m42.get()).A0M(kii);
                    ((C41771sF) c0m42.get()).A0O(c1o2, "optin");
                    return;
                }
        }
    }
}

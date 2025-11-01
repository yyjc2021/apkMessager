package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.HashSet;

/* renamed from: X.Gl4 */
/* loaded from: classes7.dex */
public final class C35129Gl4 implements InterfaceC30069E7g {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C182398i9 A02;
    public final /* synthetic */ ThreadSummary A03;

    public C35129Gl4(Context context, FbUserSession fbUserSession, C182398i9 c182398i9, ThreadSummary threadSummary) {
        this.A02 = c182398i9;
        this.A01 = fbUserSession;
        this.A03 = threadSummary;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC30069E7g
    public void AKW(ImmutableList immutableList) throws Resources.NotFoundException {
        C182398i9 c182398i9 = this.A02;
        FbUserSession fbUserSession = this.A01;
        ThreadSummary threadSummary = this.A03;
        ImmutableList immutableList2 = threadSummary.A1B;
        ImmutableList.Builder builder = ImmutableList.builder();
        C48332Ba c48332BaA0f = ECH.A0f(fbUserSession);
        C4GG it = immutableList2.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
            C4GG it2 = immutableList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    User userA00 = c48332BaA0f.A00(C2NN.A00(threadParticipantA0j));
                    if (userA00 != null) {
                        builder.add((Object) userA00);
                    }
                } else if (C18N.A0Z(it2).A0n.equals(C2NN.A00(threadParticipantA0j))) {
                    break;
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        Context context = this.A00;
        if (immutableListBuild.size() <= 2) {
            ((GDZ) c182398i9.A04.get()).A02(context);
            return;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableListBuild);
        CreateCustomizableGroupParams createCustomizableGroupParams = new CreateCustomizableGroupParams(null, null, null, null, null, null, null, null, null, immutableListCopyOf, AbstractC33014Fhr.A00(C0RG.A0A), null, null, threadSummary.A1s, null, null, null, null, ECJ.A0m(immutableListCopyOf, "participants", hashSetA0x, hashSetA0x), ((C51X) c182398i9.A05.get()).A02(), false, false, false, false);
        ((CreateGroupAggregatedLatencyLogger) c182398i9.A02.get()).A03(fbUserSession, createCustomizableGroupParams.A00);
        ListenableFuture listenableFutureA01 = ((GDZ) c182398i9.A04.get()).A01(fbUserSession, createCustomizableGroupParams, true);
        C1E6.A0C(c182398i9.A06, new C30357EJp(4, c182398i9, threadSummary, fbUserSession, createCustomizableGroupParams), listenableFutureA01);
    }
}

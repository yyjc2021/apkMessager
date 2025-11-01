package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.contacts.plugins.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ACS implements HNC {

    /* renamed from: $t */
    public final int f774$t;
    public final Object A00;

    public ACS(Object obj, int i) {
        this.f774$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HNC
    public final void Bwj(ImmutableList immutableList) {
        Capabilities capabilities;
        String str;
        switch (this.f774$t) {
            case 0:
                C24750yX.A0G(immutableList, 0);
                ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation = (ThreadViewOtherUserLoaderImplementation) this.A00;
                C273418w.A07(threadViewOtherUserLoaderImplementation.A02).A04(new RunnableC21568ARs(threadViewOtherUserLoaderImplementation, immutableList));
                return;
            case 1:
                C24750yX.A0G(immutableList, 0);
                User user = (User) AbstractC12100Xa.A0V(immutableList);
                if (user == null || (capabilities = user.A0r) == null || capabilities.equals(C141726k5.A0C)) {
                    return;
                }
                C141726k5 c141726k5 = (C141726k5) this.A00;
                ((C23K) C273418w.A0D(c141726k5.A06)).A01(c141726k5.A08);
                C141726k5.A00(c141726k5, capabilities);
                return;
            default:
                C24750yX.A0G(immutableList, 0);
                User user2 = (User) AbstractC12100Xa.A0a(immutableList, 0);
                A4Z a4z = (A4Z) this.A00;
                Capabilities capabilities2 = A4Z.A0B;
                if ((user2 != null ? user2.A0g : null) != C2LD.A0L) {
                    if (C24750yX.areEqual(user2 != null ? user2.A0r : null, A4Z.A0B)) {
                        return;
                    }
                    ((C23K) C273418w.A0D(a4z.A06)).A01(a4z.A08);
                    ThreadSummary threadSummary = a4z.A02;
                    if (threadSummary == null) {
                        str = "threadSummary";
                    } else {
                        C0X0 c0x0 = a4z.A01;
                        if (c0x0 != null) {
                            A4Z.A00(c0x0, threadSummary, a4z, user2);
                            return;
                        }
                        str = "fragmentManager";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
        }
    }
}

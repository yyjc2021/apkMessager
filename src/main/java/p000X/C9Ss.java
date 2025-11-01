package p000X;

import com.facebook.messaging.msys.contacts.plugins.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation;
import com.facebook.messaging.presence.plugins.core.communitythreadsubtitledata.CommunityPresenceThreadSubtitleData;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.9Ss */
/* loaded from: classes5.dex */
public final class C9Ss extends AbstractC63362tn {

    /* renamed from: $t */
    public final int f697$t = 3;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9Ss(CVQ cvq) {
        super("contact_share_settings_by_id");
        this.A00 = cvq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        boolean z;
        C475527g c475527g;
        ImmutableList immutableListM411of;
        int i;
        ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation;
        switch (this.f697$t) {
            case 0:
                CVQ cvq = (CVQ) this.A00;
                ((C2XI) C273418w.A0D(cvq.A02)).A00(cvq.A05);
                return;
            case 1:
                ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation2 = (ThreadViewOtherUserLoaderImplementation) this.A00;
                if (threadViewOtherUserLoaderImplementation2.A09.get()) {
                    c475527g = (C475527g) C273418w.A0D(threadViewOtherUserLoaderImplementation2.A03);
                    immutableListM411of = ImmutableList.m411of((Object) Long.valueOf(threadViewOtherUserLoaderImplementation2.A06.A02));
                    i = 0;
                    threadViewOtherUserLoaderImplementation = threadViewOtherUserLoaderImplementation2;
                    break;
                } else {
                    return;
                }
            case 2:
                CommunityPresenceThreadSubtitleData communityPresenceThreadSubtitleData = (CommunityPresenceThreadSubtitleData) this.A00;
                synchronized (this) {
                    z = communityPresenceThreadSubtitleData.A00;
                }
                if (z) {
                    CommunityPresenceThreadSubtitleData.A00(communityPresenceThreadSubtitleData.A07, communityPresenceThreadSubtitleData);
                    return;
                }
                return;
            default:
                A4Z a4z = (A4Z) this.A00;
                Capabilities capabilities = A4Z.A0B;
                if (a4z.A00 != -1) {
                    c475527g = (C475527g) C273418w.A0D(a4z.A03);
                    immutableListM411of = ImmutableList.m411of((Object) Long.valueOf(a4z.A00));
                    i = 2;
                    threadViewOtherUserLoaderImplementation = a4z;
                    break;
                } else {
                    return;
                }
        }
        c475527g.A07(new ACS(threadViewOtherUserLoaderImplementation, i), immutableListM411of);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9Ss(CommunityPresenceThreadSubtitleData communityPresenceThreadSubtitleData) {
        super("get_channel_active_count");
        this.A00 = communityPresenceThreadSubtitleData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9Ss(A4Z a4z) {
        super("orca_contact_list");
        this.A00 = a4z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9Ss(ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation) {
        super("orca_contact_list");
        this.A00 = threadViewOtherUserLoaderImplementation;
    }
}

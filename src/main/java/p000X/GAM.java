package p000X;

import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GAM {
    public final /* synthetic */ ThreadSummaryGroupMemberDataProviderImplementation A00;
    public final /* synthetic */ User A01;
    public final /* synthetic */ List A02;

    public GAM(ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation, User user, List list) {
        this.A00 = threadSummaryGroupMemberDataProviderImplementation;
        this.A02 = list;
        this.A01 = user;
    }

    public final void A00(C2C1 c2c1) {
        if (c2c1 != null) {
            ImmutableList immutableList = c2c1.A02;
            User user = this.A01;
            List list = this.A02;
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                User userA0Z = C18N.A0Z(it);
                if (!C24750yX.areEqual(user.A0n, userA0Z.A0n)) {
                    list.add(userA0Z);
                }
            }
        }
        ThreadSummaryGroupMemberDataProviderImplementation.A01(this.A00, this.A02);
    }
}

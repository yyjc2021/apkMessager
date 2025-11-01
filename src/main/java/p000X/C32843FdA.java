package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.AddAdminsToGroupParams;
import com.facebook.messaging.service.model.RemoveAdminsFromGroupParams;
import com.facebook.messaging.service.model.RemoveMemberParams;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.FdA */
/* loaded from: classes7.dex */
public final class C32843FdA {
    public C1Ae A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle A00(ThreadKey threadKey, UserKey userKey, String str) {
        int i;
        RemoveMemberParams removeMemberParams;
        Bundle bundleA0G = C18N.A0G();
        int iHashCode = str.hashCode();
        if (iHashCode == 1161540277) {
            if (str.equals("remove_member")) {
                UserFbidIdentifier userFbidIdentifier = new UserFbidIdentifier(userKey.f3830id);
                boolean zAreEqual = C24750yX.areEqual(AbstractC93744aC.A0f(this.A00, 66271), userKey);
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) userFbidIdentifier);
                boolean zA1N = AnonymousClass001.A1N(zAreEqual ? 1 : 0);
                RemoveMemberParams removeMemberParams2 = new RemoveMemberParams();
                removeMemberParams2.A00 = threadKey;
                removeMemberParams2.A03 = zA1N;
                removeMemberParams2.A02 = ImmutableList.copyOf((Collection) immutableListM411of);
                removeMemberParams2.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                i = 236;
                removeMemberParams = removeMemberParams2;
                bundleA0G.putParcelable(C18M.A00(i), removeMemberParams);
                return bundleA0G;
            }
            throw C18O.A0S("Unable to process Operation Type: ", str, " for AdminDialogFragment.");
        }
        if (iHashCode == 1358248696) {
            if (str.equals("add_admins_to_group")) {
                ImmutableList immutableListM411of2 = ImmutableList.m411of((Object) userKey);
                AddAdminsToGroupParams addAdminsToGroupParams = new AddAdminsToGroupParams();
                if (!threadKey.A1L()) {
                    boolean z = threadKey.A18();
                    Preconditions.checkArgument(z);
                    Preconditions.checkArgument(!immutableListM411of2.isEmpty());
                    C4GG it = immutableListM411of2.iterator();
                    while (it.hasNext()) {
                        Preconditions.checkArgument(C18O.A1W(((UserKey) it.next()).type, EnumC27841Bf.FACEBOOK));
                    }
                    addAdminsToGroupParams.A01 = immutableListM411of2;
                    addAdminsToGroupParams.A00 = threadKey;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    i = 914;
                    removeMemberParams = addAdminsToGroupParams;
                }
                bundleA0G.putParcelable(C18M.A00(i), removeMemberParams);
                return bundleA0G;
            }
            throw C18O.A0S("Unable to process Operation Type: ", str, " for AdminDialogFragment.");
        }
        if (iHashCode == 1888614090 && str.equals("remove_admins_from_group")) {
            ImmutableList immutableListM411of3 = ImmutableList.m411of((Object) userKey);
            RemoveAdminsFromGroupParams removeAdminsFromGroupParams = new RemoveAdminsFromGroupParams();
            if (!threadKey.A1L()) {
                boolean z2 = threadKey.A18();
                Preconditions.checkArgument(z2);
                Preconditions.checkArgument(!immutableListM411of3.isEmpty());
                C4GG it2 = immutableListM411of3.iterator();
                while (it2.hasNext()) {
                    Preconditions.checkArgument(C18O.A1W(((UserKey) it2.next()).type, EnumC27841Bf.FACEBOOK));
                }
                removeAdminsFromGroupParams.A01 = immutableListM411of3;
                removeAdminsFromGroupParams.A00 = threadKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                i = 2063;
                removeMemberParams = removeAdminsFromGroupParams;
            }
            bundleA0G.putParcelable(C18M.A00(i), removeMemberParams);
            return bundleA0G;
        }
        throw C18O.A0S("Unable to process Operation Type: ", str, " for AdminDialogFragment.");
    }
}

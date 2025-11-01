package p000X;

import com.facebook.assistant.stella.ipc.common.model.StellaContact;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserIdentifier;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes7.dex */
public final class EUG extends StellaContact {
    public final /* synthetic */ C37991kY A00;
    public final /* synthetic */ H7J A01;
    public final /* synthetic */ User A02;
    public final /* synthetic */ HashMap A03;
    public final /* synthetic */ HashMap A04;
    public final /* synthetic */ HashMap A05;
    public final /* synthetic */ HashSet A06;
    public final /* synthetic */ HashSet A07;
    public final /* synthetic */ Map A08;

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EUG(C37991kY c37991kY, H7J h7j, User user, HashMap map, HashMap map2, HashMap map3, HashSet hashSet, HashSet hashSet2, Map map4, float f, long j, long j2, boolean z, boolean z2, boolean z3) {
        Integer numValueOf;
        Integer numValueOf2;
        this.A01 = h7j;
        this.A02 = user;
        this.A04 = map;
        this.A00 = c37991kY;
        this.A03 = map2;
        this.A05 = map3;
        this.A07 = hashSet;
        this.A06 = hashSet2;
        this.A08 = map4;
        UserIdentifier userIdentifier = user.A0l;
        UserFbidIdentifier userFbidIdentifier = userIdentifier instanceof UserFbidIdentifier ? (UserFbidIdentifier) userIdentifier : null;
        Preconditions.checkNotNull(userFbidIdentifier);
        this.threadId = userFbidIdentifier.A00;
        this.fullName = AbstractC22353AkE.A0z(user);
        if (z) {
            this.profilePictureSquareUrl = user.A06();
        }
        if (map.containsKey(this.threadId)) {
            this.nickName = ((NicknamesMap) map.get(this.threadId)).A02(c37991kY, this.threadId);
        }
        this.isEpdRestricted = C18O.A1W(user.A0s, C1CS.A02);
        this.userRank = map2.containsKey(this.threadId) ? ((C4LD) map2.get(this.threadId)).A00 / f : 0.0f;
        EnumC50742Ll enumC50742Ll = user.A0k;
        if (enumC50742Ll != null && enumC50742Ll != EnumC50742Ll.A0T) {
            this.relationship = enumC50742Ll.toString();
        }
        boolean z4 = true;
        if (z2) {
            map3.size();
        } else if (!hashSet.contains(this.threadId) && !hashSet2.contains(this.threadId)) {
            z4 = false;
        }
        this.isE2ee = z4;
        this.isGroup = false;
        this.groupChatParticipant = null;
        int i = map2.containsKey(this.threadId) ? ((C4LD) map2.get(this.threadId)).A01 : 0;
        if (!z3) {
            if (map3.containsKey(this.threadId)) {
                numValueOf = (Integer) map3.get(this.threadId);
                if (numValueOf.intValue() < j) {
                }
            }
            ThreadKey threadKeyA0N = ThreadKey.A0N(Long.parseLong(this.threadId), j2);
            if (!z3) {
                numValueOf2 = Integer.valueOf(i);
            } else {
                if (!map4.containsKey(threadKeyA0N)) {
                    return;
                }
                numValueOf2 = (Integer) map4.get(threadKeyA0N);
                if (numValueOf2.intValue() >= j) {
                    return;
                }
            }
            this.callRank = numValueOf2;
        }
        numValueOf = Integer.valueOf(i);
        this.msgRank = numValueOf;
        ThreadKey threadKeyA0N2 = ThreadKey.A0N(Long.parseLong(this.threadId), j2);
        if (!z3) {
        }
        this.callRank = numValueOf2;
    }
}

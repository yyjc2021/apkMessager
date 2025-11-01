package p000X;

import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;

/* renamed from: X.AqK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22717AqK {
    public static final CommunityMessagingCommunityType A00(Integer num) {
        for (CommunityMessagingCommunityType communityMessagingCommunityType : CommunityMessagingCommunityType.values()) {
            int i = communityMessagingCommunityType.value;
            if (num != null && i == num.intValue()) {
                return communityMessagingCommunityType;
            }
        }
        return null;
    }
}

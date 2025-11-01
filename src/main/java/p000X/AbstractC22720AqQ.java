package p000X;

import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;

/* renamed from: X.AqQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22720AqQ {
    public static final CommunityMessagingFbGroupType A00(Integer num) {
        for (CommunityMessagingFbGroupType communityMessagingFbGroupType : CommunityMessagingFbGroupType.values()) {
            int i = communityMessagingFbGroupType.value;
            if (num != null && i == num.intValue()) {
                return communityMessagingFbGroupType;
            }
        }
        return null;
    }
}

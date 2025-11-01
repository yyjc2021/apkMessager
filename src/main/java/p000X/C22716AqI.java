package p000X;

import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.AqI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22716AqI {
    public final ImmutableSet A00(Integer num, Integer num2) {
        EnumC22728AqY enumC22728AqY;
        EnumC22728AqY enumC22728AqY2;
        C1F6 c1f6 = new C1F6();
        if (num != null) {
            CommunityChannelPrivacyType communityChannelPrivacyType = (CommunityChannelPrivacyType) AbstractC93744aC.A0h(CommunityChannelPrivacyType.reverseMap, num.intValue());
            if (communityChannelPrivacyType == null) {
                communityChannelPrivacyType = CommunityChannelPrivacyType.PUBLIC;
            }
            switch (communityChannelPrivacyType.ordinal()) {
                case 0:
                    enumC22728AqY2 = EnumC22728AqY.A08;
                    break;
                case 1:
                    enumC22728AqY2 = EnumC22728AqY.A02;
                    break;
                case 2:
                    enumC22728AqY2 = EnumC22728AqY.A03;
                    break;
                case 3:
                    enumC22728AqY2 = EnumC22728AqY.A09;
                    break;
                case 4:
                    enumC22728AqY2 = EnumC22728AqY.A07;
                    break;
                case 5:
                    enumC22728AqY2 = EnumC22728AqY.A05;
                    break;
                case 6:
                    enumC22728AqY2 = EnumC22728AqY.A04;
                    break;
                default:
                    throw C18N.A16();
            }
            c1f6.add((Object) enumC22728AqY2);
        }
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (iIntValue == 21 || iIntValue == 22) {
                enumC22728AqY = EnumC22728AqY.A07;
            } else if (iIntValue == 23 || iIntValue == 24) {
                enumC22728AqY = EnumC22728AqY.A05;
            }
            c1f6.add((Object) enumC22728AqY);
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        C24750yX.A0C(immutableSetBuild);
        return immutableSetBuild;
    }
}

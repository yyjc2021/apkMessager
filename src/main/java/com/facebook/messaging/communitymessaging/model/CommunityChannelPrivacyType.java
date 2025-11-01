package com.facebook.messaging.communitymessaging.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC269016z;
import p000X.C26327Cbe;

/* loaded from: classes6.dex */
public final class CommunityChannelPrivacyType extends Enum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommunityChannelPrivacyType[] $VALUES;
    public static final C26327Cbe Companion;
    public static final Map reverseMap;
    public final int chatPrivacy;
    public static final CommunityChannelPrivacyType PUBLIC = new CommunityChannelPrivacyType("PUBLIC", 0, 0);
    public static final CommunityChannelPrivacyType ADMIN_ONLY_CHAT_PRIVACY = new CommunityChannelPrivacyType("ADMIN_ONLY_CHAT_PRIVACY", 1, 1);
    public static final CommunityChannelPrivacyType ADMIN_AND_MOD_CHAT_PRIVACY = new CommunityChannelPrivacyType("ADMIN_AND_MOD_CHAT_PRIVACY", 2, 2);
    public static final CommunityChannelPrivacyType SUPPORTERS_ONLY = new CommunityChannelPrivacyType("SUPPORTERS_ONLY", 3, 3);
    public static final CommunityChannelPrivacyType PRIVATE = new CommunityChannelPrivacyType("PRIVATE", 4, 4);
    public static final CommunityChannelPrivacyType BROADCAST = new CommunityChannelPrivacyType("BROADCAST", 5, 5);
    public static final CommunityChannelPrivacyType ANNOUNCEMENT = new CommunityChannelPrivacyType("ANNOUNCEMENT", 6, 6);

    public static final /* synthetic */ CommunityChannelPrivacyType[] $values() {
        return new CommunityChannelPrivacyType[]{PUBLIC, ADMIN_ONLY_CHAT_PRIVACY, ADMIN_AND_MOD_CHAT_PRIVACY, SUPPORTERS_ONLY, PRIVATE, BROADCAST, ANNOUNCEMENT};
    }

    static {
        CommunityChannelPrivacyType[] communityChannelPrivacyTypeArr$values = $values();
        $VALUES = communityChannelPrivacyTypeArr$values;
        $ENTRIES = AbstractC269016z.A00(communityChannelPrivacyTypeArr$values);
        Companion = new C26327Cbe();
        CommunityChannelPrivacyType[] communityChannelPrivacyTypeArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(communityChannelPrivacyTypeArrValues.length));
        for (CommunityChannelPrivacyType communityChannelPrivacyType : communityChannelPrivacyTypeArrValues) {
            linkedHashMapA0s.put(Integer.valueOf(communityChannelPrivacyType.chatPrivacy), communityChannelPrivacyType);
        }
        reverseMap = linkedHashMapA0s;
    }

    public CommunityChannelPrivacyType(String str, int i, int i2) {
        super(str, i);
        this.chatPrivacy = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CommunityChannelPrivacyType valueOf(String str) {
        return (CommunityChannelPrivacyType) Enum.valueOf(CommunityChannelPrivacyType.class, str);
    }

    public static CommunityChannelPrivacyType[] values() {
        return (CommunityChannelPrivacyType[]) $VALUES.clone();
    }

    public final int getChatPrivacy() {
        return this.chatPrivacy;
    }
}

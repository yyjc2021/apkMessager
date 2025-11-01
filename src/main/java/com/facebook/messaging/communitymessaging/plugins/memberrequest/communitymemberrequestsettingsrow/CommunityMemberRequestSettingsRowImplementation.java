package com.facebook.messaging.communitymessaging.plugins.memberrequest.communitymemberrequestsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C273418w;
import p000X.C33901cz;
import p000X.CY6;

/* loaded from: classes7.dex */
public final class CommunityMemberRequestSettingsRowImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public ThreadKey A04;
    public C33901cz A05;

    public static final int A00(CommunityMemberRequestSettingsRowImplementation communityMemberRequestSettingsRowImplementation) {
        Object objA01 = communityMemberRequestSettingsRowImplementation.A05.A01(Community.class);
        if (objA01 == null) {
            throw AnonymousClass001.A0O();
        }
        Community community = (Community) objA01;
        return (int) ((((CY6) AbstractC29061Hl.A04(communityMemberRequestSettingsRowImplementation.A00, communityMemberRequestSettingsRowImplementation.A01, 83062)).A00(AbstractC22357AkI.A0B(community)) ? community.A0H : community.A0I) + community.A0B);
    }
}

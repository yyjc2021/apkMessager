package com.facebook.auth.viewercontext;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.google.common.base.Preconditions;
import java.util.Locale;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C38791m0;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.EnumC38671lo;

/* loaded from: classes2.dex */
public class ViewerContextSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ViewerContextSerializer(), ViewerContext.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ViewerContext viewerContext = (ViewerContext) obj;
        Preconditions.checkNotNull(abstractC90784Lo, "Must give a non null SerializerProvider");
        C38791m0 c38791m0 = abstractC90784Lo._config;
        EnumC38671lo enumC38671lo = EnumC38671lo.NON_NULL;
        EnumC38671lo enumC38671lo2 = c38791m0._configOverrides._defaultInclusion._valueInclusion;
        if (enumC38671lo2 == EnumC38671lo.USE_DEFAULTS) {
            enumC38671lo2 = EnumC38671lo.ALWAYS;
        }
        if (!enumC38671lo.equals(enumC38671lo2)) {
            throw AnonymousClass001.A0L(String.format(Locale.US, "Currently, we only support serialization inclusion %s. You are using %s.", enumC38671lo, enumC38671lo2));
        }
        if (viewerContext == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "user_id", viewerContext.mUserId);
        AbstractC39481nm.A0E(c4mk, "auth_token", viewerContext.mAuthToken);
        AbstractC39481nm.A0E(c4mk, "session_cookies_string", viewerContext.mSessionCookiesString);
        boolean z = viewerContext.mIsPageContext;
        c4mk.A16("is_page_context");
        c4mk.A1D(z);
        boolean z2 = viewerContext.mIsTimelineViewAsContext;
        c4mk.A16("is_timeline_view_as_context");
        c4mk.A1D(z2);
        boolean z3 = viewerContext.mIsContextualProfileContext;
        c4mk.A16("is_contextual_profile_context");
        c4mk.A1D(z3);
        boolean z4 = viewerContext.mIsPPlusContinuityModeContext;
        c4mk.A16("is_pplus_continuity_mode_context");
        c4mk.A1D(z4);
        boolean z5 = viewerContext.mIsRoomGuestContext;
        c4mk.A16("is_room_guest_context");
        c4mk.A1D(z5);
        boolean z6 = viewerContext.mIsGroupsAnonymousVoice;
        c4mk.A16("is_groups_anonymous_voice");
        c4mk.A1D(z6);
        AbstractC39481nm.A0E(c4mk, "session_secret", viewerContext.mSessionSecret);
        AbstractC39481nm.A0E(c4mk, "session_key", viewerContext.mSessionKey);
        AbstractC39481nm.A0E(c4mk, "username", viewerContext.mUsername);
        c4mk.A0j();
    }
}

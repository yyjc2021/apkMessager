package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01925;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.APt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21517APt implements Runnable {
    public static final String __redex_internal_original_name = "AvatarInRtcEffectsManagerImpl$initStaticIconAssetsAsync$1";
    public final /* synthetic */ A2B A00;

    public RunnableC21517APt(A2B a2b) {
        this.A00 = a2b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A2B a2b = this.A00;
        C273418w.A0G(a2b.A03);
        FbUserSession fbUserSession = a2b.A00;
        if (C18N.A1V(C1DO.A0A, C1CO.A0A(fbUserSession), 36313901243637668L)) {
            C21053A0f c21053A0f = (C21053A0f) C273418w.A0D(a2b.A04);
            ImmutableList immutableListM420of = ImmutableList.m420of((Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_primaries_msn_thumb, 2132026309, C01925.messenger_rtc_avatar_backgrounds_primaries_msn_bg, 1L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_primaries_orange_thumb, 2132026310, C01925.messenger_rtc_avatar_backgrounds_primaries_orange_bg, 2L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_primaries_tropical_thumb, 2132026311, C01925.messenger_rtc_avatar_backgrounds_primaries_tropical_bg, 3L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_muted_cold_thumb, 2132026306, C01925.messenger_rtc_avatar_backgrounds_muted_cold_bg, 4L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_muted_neutral_thumb, 2132026307, C01925.messenger_rtc_avatar_backgrounds_muted_neutral_bg, 5L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_muted_sage_thumb, 2132026308, C01925.messenger_rtc_avatar_backgrounds_muted_sage_bg, 6L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_daylight_morning_thumb, 2132026301, C01925.messenger_rtc_avatar_backgrounds_daylight_morning_bg, 7L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_daylight_noon_thumb, 2132026303, C01925.messenger_rtc_avatar_backgrounds_daylight_noon_bg, 8L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_daylight_sunset_thumb, 2132026304, C01925.messenger_rtc_avatar_backgrounds_daylight_sunset_bg, 9L), (Object) new C207979u1(fbUserSession, c21053A0f, C01925.messenger_rtc_avatar_backgrounds_daylight_night_thumb, 2132026302, C01925.messenger_rtc_avatar_backgrounds_daylight_night_bg, 10L));
            C24750yX.A0C(immutableListM420of);
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListM420of);
            Iterator<E> it = immutableListM420of.iterator();
            while (it.hasNext()) {
                C207979u1 c207979u1 = (C207979u1) it.next();
                C24750yX.A0F(c207979u1);
                arrayListA1R.add(new AD4(c207979u1));
            }
            a2b.A0D = arrayListA1R;
        }
        A2B.A01(a2b);
    }
}

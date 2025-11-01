package p000X;

import kotlin.Deprecated;

@Deprecated(message = "Use [UserPrefsConstants] instead. These preferences are shared between multiple users\n      logging in on the same device/app.")
/* renamed from: X.64C, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C64C {
    public static final C28051Cd A00;
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public static final C28051Cd A07;

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("airbender/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A07 = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("nux_completed_by_user");
        C24750yX.A0C(c4jcA062);
        A01 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("user_has_avatar");
        C24750yX.A0C(c4jcA063);
        A05 = (C28051Cd) c4jcA063;
        C4JC c4jcA064 = c28051Cd.A06("refresh_satps");
        C24750yX.A0C(c4jcA064);
        A03 = (C28051Cd) c4jcA064;
        C4JC c4jcA065 = c28051Cd.A06("refresh_categorized_satps");
        C24750yX.A0C(c4jcA065);
        A02 = (C28051Cd) c4jcA065;
        C4JC c4jcA066 = c28051Cd.A06("user_has_saved_but_never_used_avatar_stickers");
        C24750yX.A0C(c4jcA066);
        A06 = (C28051Cd) c4jcA066;
        C4JC c4jcA067 = c28051Cd.A06("sticker_tab_badge_expiration_time_in_millis");
        C24750yX.A0C(c4jcA067);
        A04 = (C28051Cd) c4jcA067;
        C4JC c4jcA068 = c28051Cd.A06("comment_upsell_initial_impression_timestamp_ms");
        C24750yX.A0C(c4jcA068);
        A00 = (C28051Cd) c4jcA068;
    }
}

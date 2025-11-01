package p000X;

/* renamed from: X.Fsw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33637Fsw {
    public static final C28061Ce A00;
    public static final C28061Ce A01;
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;

    static {
        C28061Ce c28061Ce = C1DM.A6u;
        C28061Ce c28061CeA06 = c28061Ce.A06("speakeasy/");
        A07 = c28061CeA06;
        C28061Ce c28061CeA062 = c28061Ce.A06("meetup/");
        A06 = c28061CeA062;
        A00 = c28061CeA06.A06("interested_room_ids");
        A04 = c28061CeA062.A06("nux_seen/");
        A02 = c28061CeA062.A06("meetup_create_deeplink_legal_disclaimer_shown_count/");
        A01 = c28061CeA062.A06("meetup_choose_topic_legal_disclaimer_shown_count/");
        A03 = c28061CeA062.A06("meetup_invite_to_room_singlestep_legal_disclaimer_show_count");
        A05 = c28061CeA062.A06("meetup_should_show_end_call_scheduling_screen");
    }
}

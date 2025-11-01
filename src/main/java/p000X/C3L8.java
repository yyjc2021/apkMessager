package p000X;

import com.google.common.base.Function;
import redex.C$StoreFenceHelper;

/* renamed from: X.3L8 */
/* loaded from: classes2.dex */
public final class C3L8 {
    public static final Function A05 = new H75(4);
    public static final String[] A06 = {"profile_pic_square", "aloha_proxy_users_owned", "display_name", "is_ig_creator_account", "is_ig_business_account", "first_name", "last_name", "restriction_type", "requires_multiway", "is_blocked_by_viewer", "is_message_blocked_by_viewer", "capabilities", "capabilities2", "fb_unblocked_since_timestamp_seconds"};
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public static final C3L8 A00(C45U c45u) {
        C3L8 c3l8 = new C3L8();
        c3l8.A03 = new C271918d((InterfaceC76673fl) null, 67092);
        c3l8.A02 = C271818c.A00(16587);
        c3l8.A01 = new C271918d((InterfaceC76673fl) null, 147469);
        c3l8.A00 = C271818c.A00(67424);
        c3l8.A04 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3l8;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.1z0 */
/* loaded from: classes2.dex */
public final class C45351z0 {
    public int A00;
    public String A01;
    public final FbUserSession A02;

    public C45351z0(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
    }

    public static final EnumC45391z7 A00(EnumC34711eb enumC34711eb) {
        AbstractC45381z6 abstractC45381z6 = AbstractC45381z6.$redex_init_class;
        switch (enumC34711eb.ordinal()) {
            case 0:
                return EnumC45391z7.CHATS;
            case 1:
                return EnumC45391z7.CONTACTS;
            case 2:
                return EnumC45391z7.PAGE_CONTACTS;
            case 3:
            case 15:
                return EnumC45391z7.PEOPLE;
            case 4:
                return EnumC45391z7.HIGHLIGHTS;
            case 5:
                return EnumC45391z7.COMPACT_INBOX;
            case 6:
                return EnumC45391z7.STORIES;
            case 7:
                return EnumC45391z7.PRIVATE_REPLIES;
            case 8:
                return EnumC45391z7.BUSINESS_TOOLS;
            case 9:
                return EnumC45391z7.MORE_MENU;
            case 10:
            case 12:
            default:
                return EnumC45391z7.UNKNOWN;
            case 11:
                return EnumC45391z7.META_AI;
            case 13:
                return EnumC45391z7.AI_STUDIO;
            case 14:
                return EnumC45391z7.JEWEL_NOTIFICATIONS;
        }
    }

    public static final void A01(EnumC45391z7 enumC45391z7, EnumC45391z7 enumC45391z72, C1z1 c1z1, C45351z0 c45351z0, Long l, List list, int i) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_inbox_tab_events");
        String str = c45351z0.A01;
        if (!c62112rgA00.isSampled() || str == null) {
            return;
        }
        c62112rgA00.A7f("messenger_inbox_tab_session_id", str);
        c62112rgA00.A6X("sequence_number", Long.valueOf(c45351z0.A00));
        c62112rgA00.A69("action", Integer.valueOf(i));
        c62112rgA00.A5q(enumC45391z7, "tab_name");
        c62112rgA00.A7h(c1z1, "badge_counts");
        c62112rgA00.A5q(enumC45391z72, "prev_tab_name");
        c62112rgA00.A6X("tab_position", l);
        c62112rgA00.A7u("tab_displayed", list);
        c62112rgA00.Beo();
        c45351z0.A00++;
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33675Ftd {
    public final C4ZL A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public C33675Ftd(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary, EnumC35341fo enumC35341fo, User user, Capabilities capabilities, String str) {
        C34753Gek c34753Gek;
        switch (str.hashCode()) {
            case -1586042920:
                if (str.equals(AbstractC76793hO.A00(275))) {
                    C34751Gei c34751Gei = new C34751Gei();
                    c34751Gei.A06 = C1Y9.A02;
                    c34751Gei.A00 = -1;
                    c34751Gei.A09 = C1YE.A01;
                    c34751Gei.A01 = context;
                    c34751Gei.A08 = threadSummary;
                    c34751Gei.A03 = c0x0;
                    c34751Gei.A0A = enumC35341fo;
                    c34751Gei.A0C = capabilities;
                    c34751Gei.A04 = fbUserSession;
                    c34751Gei.A05 = callerContext;
                    c34751Gei.A0B = user;
                    c34751Gei.A07 = inboxTrackableItem;
                    c34751Gei.A02 = abstractC10740Re;
                    c34753Gek = c34751Gei;
                    break;
                }
                throw C18P.A0h(str);
            case -749203430:
                if (str.equals("BubblesMenuItems")) {
                    C34752Gej c34752Gej = new C34752Gej();
                    c34752Gej.A06 = C1Y9.A02;
                    c34752Gej.A00 = -1;
                    c34752Gej.A09 = C1YE.A01;
                    c34752Gej.A01 = context;
                    c34752Gej.A08 = threadSummary;
                    c34752Gej.A03 = c0x0;
                    c34752Gej.A0A = enumC35341fo;
                    c34752Gej.A0C = capabilities;
                    c34752Gej.A04 = fbUserSession;
                    c34752Gej.A05 = callerContext;
                    c34752Gej.A0B = user;
                    c34752Gej.A07 = inboxTrackableItem;
                    c34752Gej.A02 = abstractC10740Re;
                    c34753Gek = c34752Gej;
                    break;
                }
                throw C18P.A0h(str);
            case -317822113:
                if (str.equals(AbstractC76793hO.A00(274))) {
                    C34750Geh c34750Geh = new C34750Geh();
                    c34750Geh.A06 = C1Y9.A02;
                    c34750Geh.A00 = -1;
                    c34750Geh.A09 = C1YE.A01;
                    c34750Geh.A01 = context;
                    c34750Geh.A08 = threadSummary;
                    c34750Geh.A03 = c0x0;
                    c34750Geh.A0B = capabilities;
                    c34750Geh.A04 = fbUserSession;
                    c34750Geh.A05 = callerContext;
                    c34750Geh.A0A = user;
                    c34750Geh.A07 = inboxTrackableItem;
                    c34750Geh.A02 = abstractC10740Re;
                    c34753Gek = c34750Geh;
                    break;
                }
                throw C18P.A0h(str);
            case 456885633:
                if (str.equals("MenuItems")) {
                    C34753Gek c34753Gek2 = new C34753Gek();
                    c34753Gek2.A06 = C1Y9.A02;
                    c34753Gek2.A00 = -1;
                    c34753Gek2.A09 = C1YE.A01;
                    c34753Gek2.A01 = context;
                    c34753Gek2.A08 = threadSummary;
                    c34753Gek2.A03 = c0x0;
                    c34753Gek2.A0A = enumC35341fo;
                    c34753Gek2.A0C = capabilities;
                    c34753Gek2.A04 = fbUserSession;
                    c34753Gek2.A05 = callerContext;
                    c34753Gek2.A0B = user;
                    c34753Gek2.A07 = inboxTrackableItem;
                    c34753Gek2.A02 = abstractC10740Re;
                    c34753Gek = c34753Gek2;
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34753Gek;
    }
}

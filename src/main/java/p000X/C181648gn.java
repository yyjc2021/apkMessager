package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.growth.plugins.adminmessages.genericgrowthadminmessage.GrowthGenericAdminMessageListItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.plugins.collapsingadminmessages.linedivider.LineDividerMessageListItem;
import com.facebook.messaging.threadview.plugins.loadmore.loadmoreoldmessages.LoadMoreOldMessagesListItem;
import com.facebook.messaging.threadview.plugins.loadmore.loadmorerecentmessages.LoadMoreRecentMessagesListItem;
import com.facebook.messaging.threadview.plugins.unreaditem.unreaddivider.UnreadDividerMessageListItem;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181648gn {
    public GrowthGenericAdminMessageListItem A00;
    public LineDividerMessageListItem A01;
    public LoadMoreOldMessagesListItem A02;
    public LoadMoreRecentMessagesListItem A03;
    public UnreadDividerMessageListItem A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public final Context A0O;
    public final AbstractC10740Re A0P;
    public final C0X0 A0Q;
    public final C0X0 A0R;
    public final FbUserSession A0S;
    public final ThreadKey A0U;
    public final ThreadSummary A0V;
    public final InterfaceC30148EAi A0X;
    public final InterfaceC165037nE A0Y;
    public final C6T5 A0Z;
    public final InterfaceC22326Ajn A0a;
    public final HPX A0b;
    public final InterfaceC21998Adv A0c;
    public final C6ZV A0d;
    public final User A0e;
    public final Capabilities A0f;
    public final C4H2 A0T = C1Y9.A02;
    public final C1YE A0W = C1YE.A01;

    public C181648gn(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, C0X0 c0x02, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30148EAi interfaceC30148EAi, InterfaceC165037nE interfaceC165037nE, C6T5 c6t5, InterfaceC22326Ajn interfaceC22326Ajn, HPX hpx, InterfaceC21998Adv interfaceC21998Adv, C6ZV c6zv, User user, Capabilities capabilities) {
        this.A0O = context;
        this.A0U = threadKey;
        this.A0S = fbUserSession;
        this.A0V = threadSummary;
        this.A0e = user;
        this.A0R = c0x0;
        this.A0Q = c0x02;
        this.A0b = hpx;
        this.A0Z = c6t5;
        this.A0c = interfaceC21998Adv;
        this.A0Y = interfaceC165037nE;
        this.A0a = interfaceC22326Ajn;
        this.A0d = c6zv;
        this.A0X = interfaceC30148EAi;
        this.A0f = capabilities;
        this.A0P = abstractC10740Re;
    }

    public static boolean A00(C181648gn c181648gn) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c181648gn.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c181648gn.A0W;
            c1ye.A02("messaging.growth.adminmessages.genericgrowthadminmessage.GrowthGenericAdminMessageListItem");
            try {
                try {
                    Boolean boolBZU = c181648gn.A0T.BZU("com.facebook.messaging.growth.plugins.adminmessages.GrowthAdminmessagesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Z3.A00 != i || (bool = C8Z3.A01) == null) ? C8Z3.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c181648gn.A0O;
                        C24750yX.A0G(context, 1);
                        GrowthGenericAdminMessageListItem growthGenericAdminMessageListItem = new GrowthGenericAdminMessageListItem();
                        growthGenericAdminMessageListItem.A00 = C273318u.A01(context, 82288);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c181648gn.A00 = growthGenericAdminMessageListItem;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c181648gn.A0N = obj;
                } catch (Exception e) {
                    c181648gn.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c181648gn.A0N != C1Y5.A03;
    }
}

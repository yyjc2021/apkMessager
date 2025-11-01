package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.avatardetail.plugins.contextmenu.contactrowmenuitem.AvatarDetailContactRowMenuItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G5B {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public AvatarDetailContactRowMenuItem A03;
    public ThreadSummary A04;
    public C1YE A05;
    public User A06;
    public Object A07;

    public static boolean A00(G5B g5b) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (g5b.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = g5b.A05;
            c1ye.A02(AbstractC93724aA.A00(1346));
            try {
                try {
                    C4H2 c4h2 = g5b.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.avatar.avatardetail.plugins.contextmenu.AvatarDetailContextMenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33565Frj.A00 != i || (bool = AbstractC33565Frj.A01) == null) ? AbstractC33565Frj.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = g5b.A01;
                        Context context = g5b.A00;
                        ThreadSummary threadSummary = g5b.A04;
                        User user = g5b.A06;
                        C24750yX.A0H(fbUserSession, 1, context);
                        AvatarDetailContactRowMenuItem avatarDetailContactRowMenuItem = new AvatarDetailContactRowMenuItem();
                        avatarDetailContactRowMenuItem.A01 = fbUserSession;
                        avatarDetailContactRowMenuItem.A00 = context;
                        avatarDetailContactRowMenuItem.A02 = threadSummary;
                        avatarDetailContactRowMenuItem.A03 = user;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        g5b.A03 = avatarDetailContactRowMenuItem;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    g5b.A07 = obj;
                } catch (Exception e) {
                    g5b.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return g5b.A07 != C1Y5.A03;
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockoverflowmenuitem.BlockOverflowMenuItemImplementation;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.FpP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33424FpP {
    public static BlockOverflowMenuItemImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        C18P.A1J(context, c0x0);
        C24750yX.A0G(fbUserSession, 5);
        BlockOverflowMenuItemImplementation blockOverflowMenuItemImplementation = new BlockOverflowMenuItemImplementation();
        blockOverflowMenuItemImplementation.A00 = context;
        blockOverflowMenuItemImplementation.A04 = user;
        blockOverflowMenuItemImplementation.A01 = c0x0;
        blockOverflowMenuItemImplementation.A03 = threadSummary;
        blockOverflowMenuItemImplementation.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return blockOverflowMenuItemImplementation;
    }
}

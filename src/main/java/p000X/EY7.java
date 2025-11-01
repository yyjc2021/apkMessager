package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserIdentifier;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EY7 extends FFw implements CallerContextable {
    public static final ImmutableSet A04;
    public static final String __redex_internal_original_name = "ContactPickerNonFriendUsersFilter";
    public boolean A00;
    public final Context A01;
    public final C273418w A02;
    public final C32750Far A03;

    static {
        ImmutableSet immutableSetA04 = ImmutableSet.A04(AbstractC22354AkF.A0s(), 1, AbstractC165607oQ.A11());
        C24750yX.A0C(immutableSetA04);
        A04 = immutableSetA04;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EY7(FbUserSession fbUserSession, Context context) {
        super((C1BC) C272118f.A01(16458));
        C24750yX.A0H(context, 1, fbUserSession);
        this.A01 = C18N.A0D();
        C273318u.A05(context, 99279);
        C32750Far c32750Far = new C32750Far();
        c32750Far.A02 = C271818c.A00(16397);
        c32750Far.A00 = context;
        c32750Far.A01 = fbUserSession;
        c32750Far.A03 = (G8X) AbstractC272018e.A07(context, 99349);
        c32750Far.A04 = (C34227GDm) AbstractC272018e.A07(context, 100324);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c32750Far;
        this.A02 = C273318u.A01(context, 163860);
        this.A00 = true;
    }

    public static final void A00(EY7 ey7, ImmutableList.Builder builder, ImmutableList immutableList, Set set) {
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            User userA0Z = C18N.A0Z(c4ggA0e);
            UserKey userKey = userA0Z.A0n;
            if (!set.contains(userKey)) {
                UserIdentifier userIdentifier = userA0Z.A0l;
                if ((userIdentifier instanceof UserFbidIdentifier) && userIdentifier != null && !ey7.A08(userIdentifier) && ((FFw) ey7).A00.AJL(C34794GfR.A02, userA0Z) != null) {
                    builder.add((Object[]) new InterfaceC36419HRz[0]);
                    C24750yX.A0C(userKey);
                    set.add(userKey);
                }
            }
        }
    }
}

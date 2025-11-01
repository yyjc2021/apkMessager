package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.4Gw */
/* loaded from: classes3.dex */
public final class C89824Gw {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final String A03;
    public final FbUserSession A04;

    public C89824Gw(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 16774);
        this.A03 = ((FbUserSessionImpl) fbUserSession).A00;
        this.A00 = C273518x.A00(65663);
        this.A01 = C273518x.A00(68117);
    }

    public final boolean A00(Message message) {
        User user;
        String str;
        String str2;
        String strA0N;
        ImmutableList immutableList = message.A16;
        if (immutableList != null && !immutableList.isEmpty() && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(this.A03, ((ProfileRange) it.next()).f3531id)) {
                    break;
                }
            }
            this.A01.A00.get();
            return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322667272293659L) ? false : false;
        }
        this.A01.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322667272293659L) || (user = (User) AbstractC272018e.A05(66265)) == null || (str = message.A0F().A00) == null) {
            return false;
        }
        Name name = user.A0a;
        String strA00 = name.A00();
        C24750yX.A0C(strA00);
        String strA0Z = AbstractC10760Rg.A0Z("@", strA00);
        C24750yX.A0C(strA0Z);
        if (!AbstractC18130li.A0V(str, strA0Z, false) && ((str2 = name.firstName) == null || (strA0N = AbstractC10760Rg.A0N(str2, '@')) == null || !AbstractC18130li.A0V(str, strA0N, false))) {
            return false;
        }
        return true;
    }

    public final boolean A01(Message message) {
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            return false;
        }
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A00);
        C28051Cd c28051Cd = C1DM.A0I;
        return fbSharedPreferencesA0B.Ac7(C5S3.A03(threadKey), false);
    }
}

package com.facebook.messaging.avatar.avatardetail.plugins.threadsettings.avatardetailbutton;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC07270Ab;
import p000X.AbstractC141836kH;
import p000X.AnonymousClass701;
import p000X.BQN;
import p000X.C0WC;
import p000X.C18Q;
import p000X.C1C7;
import p000X.C209469xc;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECH;
import p000X.EnumC34141dR;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class AvatarDetailButton {
    public final Context A00;
    public final ThreadKey A01;
    public final User A02;
    public final FbUserSession A03;

    public AvatarDetailButton(Context context, FbUserSession fbUserSession, ThreadKey threadKey, User user) {
        C18Q.A0W(context, fbUserSession, threadKey);
        this.A00 = context;
        this.A03 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = user;
    }

    public static final Uri A00(Context context, FbUserSession fbUserSession, String str) {
        Object objPutIfAbsent;
        if (str == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = ((AvatarDetailConfigRepository) C1C7.A02(context, fbUserSession, 82575)).A05;
        Object objA00 = concurrentHashMap.get(str);
        if (objA00 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (objA00 = AbstractC07270Ab.A00(null)))) != null) {
            objA00 = objPutIfAbsent;
        }
        BQN bqn = (BQN) ((C0WC) objA00).getValue();
        if (bqn != null) {
            return bqn.A01;
        }
        return null;
    }

    public static final boolean A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        ThreadKey threadKey;
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !AbstractC141836kH.A00.A00(context, threadKey) || A00(context, fbUserSession, ECH.A0y(user)) == null) {
            return false;
        }
        return zA0Q;
    }

    public final C209469xc A02() {
        ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this, 9);
        EnumC34141dR enumC34141dR = AnonymousClass701.A00().migButtonIconName;
        C2N6.A07(enumC34141dR, "migButtonIconName");
        return new C209469xc(A00(this.A00, this.A03, ECH.A0y(this.A02)), viewOnClickListenerC34510GaiA00, enumC34141dR, 2132018957, 2132018957, true, false, false);
    }
}

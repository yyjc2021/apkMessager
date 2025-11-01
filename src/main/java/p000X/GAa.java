package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GAa {
    public final C273418w A00;
    public final C273418w A01;
    public final UserKey A02;
    public final Context A03;

    public GAa(Context context, UserKey userKey) {
        C24750yX.A0G(userKey, 2);
        this.A03 = context;
        this.A02 = userKey;
        this.A00 = C273518x.A00(65894);
        this.A01 = C273318u.A01(context, 66697);
    }

    public final void A00(LifecycleOwner lifecycleOwner, Observer observer, FbUserSession fbUserSession, ThreadKey threadKey) {
        LiveData liveDataAU7 = ((E9N) C273418w.A0D(this.A00)).AU7(threadKey);
        C24750yX.A0G(liveDataAU7, 2);
        C32877Fdr c32877Fdr = new C32877Fdr();
        c32877Fdr.A01 = fbUserSession;
        c32877Fdr.A00 = liveDataAU7;
        c32877Fdr.A02 = AbstractC93744aC.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32877Fdr.A00(lifecycleOwner, observer);
    }
}

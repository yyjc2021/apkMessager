package p000X;

import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0N {
    public static final C26196CYc A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, User user, ImmutableList immutableList) {
        C26196CYc c26196CYc = new C26196CYc();
        c26196CYc.A00 = context;
        c26196CYc.A05 = fbUserSession;
        c26196CYc.A08 = immutableList;
        c26196CYc.A07 = user;
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        c26196CYc.A04 = mutableLiveDataA0A;
        c26196CYc.A01 = Transformations.switchMap(mutableLiveDataA0A, new C22395Akv(c26196CYc, 34));
        c26196CYc.A02 = Transformations.switchMap(mutableLiveDataA0A, new C22395Akv(c26196CYc, 35));
        c26196CYc.A03 = new MediatorLiveData();
        c26196CYc.A06 = C273518x.A00(65894);
        ((C22G) C272118f.A01(67682)).A00(mutableLiveDataA0A, threadKey);
        C4GG c4ggA0e = C18N.A0e(c26196CYc.A08);
        while (c4ggA0e.hasNext()) {
            String strA0h = AnonymousClass001.A0h(c4ggA0e);
            MediatorLiveData mediatorLiveData = c26196CYc.A03;
            C24750yX.A0F(strA0h);
            mediatorLiveData.addSource(Transformations.switchMap(c26196CYc.A04, new C22481AmL(strA0h, AbstractC29061Hl.A06(c26196CYc.A05, 69389), 7)), new DGJ(c26196CYc, 17));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26196CYc;
    }
}

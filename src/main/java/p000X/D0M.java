package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0M {
    public static CZR A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 2);
        CZR czr = new CZR();
        czr.A00 = context;
        czr.A06 = fbUserSession;
        czr.A0D = C273318u.A01(context, 101332);
        C273318u.A01(context, 99858);
        czr.A0B = C273318u.A01(context, 66870);
        czr.A0A = AbstractC22354AkF.A0F();
        czr.A07 = C273318u.A01(context, 83087);
        czr.A08 = C273318u.A00(100163);
        czr.A0C = C273318u.A00(67367);
        czr.A09 = C273318u.A00(147472);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        czr.A05 = mutableLiveDataA0A;
        LiveData liveDataSwitchMap = Transformations.switchMap(mutableLiveDataA0A, new C22395Akv(czr, 28));
        czr.A03 = liveDataSwitchMap;
        czr.A01 = Transformations.map(liveDataSwitchMap, new C22395Akv(czr, 26));
        czr.A04 = AbstractC22352AkD.A0A();
        czr.A0E = new C22497Amb(czr, 8);
        czr.A02 = Transformations.map(liveDataSwitchMap, new C22395Akv(czr, 27));
        AbstractC22360AkL.A13(mutableLiveDataA0A, czr.A0A, threadKey);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return czr;
    }
}

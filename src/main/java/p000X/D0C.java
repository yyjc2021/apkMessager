package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0C {
    public static CWA A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        CWA cwa = new CWA();
        cwa.A0E = threadKey;
        cwa.A00 = context;
        cwa.A09 = fbUserSession;
        cwa.A0D = C273518x.A00(65894);
        cwa.A0A = AbstractC29061Hl.A00(context, fbUserSession, 100309);
        cwa.A0B = AbstractC22354AkF.A0F();
        cwa.A0C = C273318u.A01(context, 67367);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        cwa.A08 = mutableLiveDataA0A;
        LiveData liveDataSwitchMap = Transformations.switchMap(mutableLiveDataA0A, C29964E3f.A00(cwa, 3));
        cwa.A06 = liveDataSwitchMap;
        LiveData map = Transformations.map(liveDataSwitchMap, C29818Dyz.A00);
        cwa.A07 = map;
        LiveData liveDataSwitchMap2 = Transformations.switchMap(map, C29964E3f.A00(cwa, 2));
        cwa.A03 = liveDataSwitchMap2;
        LiveData map2 = Transformations.map(map, C29964E3f.A00(cwa, 1));
        cwa.A02 = map2;
        cwa.A01 = map2;
        cwa.A05 = liveDataSwitchMap;
        cwa.A04 = liveDataSwitchMap2;
        AbstractC22360AkL.A13(mutableLiveDataA0A, cwa.A0B, threadKey);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cwa;
    }
}

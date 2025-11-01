package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D1C {
    public static C27857DAn A00(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC30112E8y interfaceC30112E8y, InterfaceC30112E8y interfaceC30112E8y2, boolean z) {
        C18P.A1I(fbUserSession, threadKey);
        C27857DAn c27857DAn = new C27857DAn();
        c27857DAn.A04 = fbUserSession;
        c27857DAn.A0C = threadKey;
        c27857DAn.A0F = interfaceC30112E8y;
        c27857DAn.A0E = interfaceC30112E8y2;
        c27857DAn.A0K = z;
        c27857DAn.A07 = AbstractC22354AkF.A0F();
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        c27857DAn.A03 = mutableLiveDataA0A;
        MutableLiveData mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
        c27857DAn.A02 = mutableLiveDataA0A2;
        c27857DAn.A05 = AbstractC29061Hl.A02(fbUserSession, 115560);
        c27857DAn.A09 = C273318u.A00(148122);
        c27857DAn.A0B = C273518x.A00(16426);
        c27857DAn.A06 = C273518x.A00(68452);
        c27857DAn.A0A = C273318u.A00(69268);
        c27857DAn.A08 = AbstractC22354AkF.A0A();
        c27857DAn.A01 = mutableLiveDataA0A;
        c27857DAn.A00 = mutableLiveDataA0A2;
        c27857DAn.A0G = "";
        c27857DAn.A0D = new DIP(c27857DAn);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27857DAn;
    }
}

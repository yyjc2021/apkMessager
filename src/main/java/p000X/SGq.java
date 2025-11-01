package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGq extends AbstractC878046y {
    public static final TG3 A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        TG3 tg3 = new TG3();
        tg3.A02 = fbUserSessionA0A;
        tg3.A00 = C18N.A0D();
        tg3.A03 = C273318u.A00(163932);
        List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0t());
        C24750yX.A0C(listSynchronizedList);
        tg3.A07 = listSynchronizedList;
        tg3.A08 = new TreeMap(HG3.A00);
        tg3.A01 = EnumC198449Za.UNKNOWN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tg3;
    }
}

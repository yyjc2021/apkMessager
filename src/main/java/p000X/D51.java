package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.litecamera.richmediaviewer.ardelivery.fb4a.C0091x76f81158;
import java.util.Map;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class D51 {
    public static final D51 $redex_init_class = null;
    public String A00;
    public final C273418w A04 = C273318u.A00(65552);
    public final C273418w A03 = C273318u.A00(69211);
    public final C273418w A02 = C273318u.A00(83270);
    public final C17340kF A01 = new C17340kF(1);

    static {
        Map map = C08O.A03;
        AbstractC069208n.A01(D51.class);
    }

    public void A00(E9D e9d, String str) {
        C24750yX.A0I(e9d, str);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A04);
        String str2 = this.A00;
        if (str2 != null) {
            C0091x76f81158 c0091x76f81158 = new C0091x76f81158(CoroutineExceptionHandler.Key, e9d);
            AbstractC42681u7.A02(null, C0AQ.A02(AbstractC43031uk.A01(), c0091x76f81158), new C29042Dm4(fbUserSessionA04, e9d, this, str, str2, null), AbstractC93754aD.A10(), 2);
        }
    }

    public void A01(String str) {
        this.A00 = str;
    }
}

package p000X;

import com.facebook.messaging.media.photoquality.PhotoQualityQueryResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Noc */
/* loaded from: classes9.dex */
public final class C49456Noc implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "PhotoQualityMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        long jA07 = AnonymousClass001.A07(obj);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("fbid", String.valueOf(jA07)), arrayListA0t);
        ECF.A1P(c864640tA0M, C18M.A00(1361));
        c864640tA0M.A0F = "me/message_media_quality";
        return AbstractC44812L6r.A0V(c864640tA0M, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        ((Number) obj).longValue();
        AbstractC44814L6t.A1D(c867842a);
        Object objA1G = c867842a.A00().A1G(PhotoQualityQueryResult.class);
        C24750yX.A0C(objA1G);
        return objA1G;
    }
}

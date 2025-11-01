package p000X;

import java.net.URLEncoder;
import java.util.List;

/* renamed from: X.Md8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47145Md8 {
    public static final C864740u A00(String str, String str2, List list, boolean z) {
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        String strA0n = AbstractC10760Rg.A0n("/v6.0/", str2, str, '/');
        if (z) {
            strA0n = AbstractC10760Rg.A0Z("ajax/payment/token_proxy.php?tpe=", URLEncoder.encode(AbstractC10760Rg.A0n("/v6.0/", str2, str, '/'), "utf-8"));
            c864640tA0G.A0P = true;
        }
        c864640tA0G.A0F = strA0n;
        ECF.A1P(c864640tA0G, AbstractC10760Rg.A0Z("GraphQLPaymentsFetcher", str));
        c864640tA0G.A0J = list;
        return AbstractC44811L6q.A0B(c864640tA0G);
    }
}

package p000X;

import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class CWT {
    public C23118AxU A00;
    public Function0 A01;

    public final void A00(BQY bqy) {
        Object value;
        Set setA0w;
        boolean z;
        List list;
        C0WC c0wc = this.A00.A03;
        do {
            value = c0wc.getValue();
            BTJ btj = (BTJ) value;
            setA0w = AbstractC12100Xa.A0w((Iterable) btj.A01);
            AbstractC22361AkM.A1Q(bqy, setA0w);
            z = btj.A02;
            list = (List) btj.A00;
            C24750yX.A0G(list, 2);
        } while (!c0wc.AH4(value, new BTJ(list, setA0w, z)));
    }
}

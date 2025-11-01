package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JGB {
    /* JADX WARN: Multi-variable type inference failed */
    public static final JSH A00(Object obj, String str, List list, Map map) {
        C39345InS c39345InS;
        C24750yX.A0G(obj, 0);
        C18Q.A0W(map, str, list);
        if (obj instanceof String) {
            String strA0w = AbstractC22356AkH.A0w(obj);
            C39344InR c39344InR = new C39344InR(str, list, map);
            c39344InR.A00 = strA0w;
            c39345InS = c39344InR;
        } else {
            if (!(obj instanceof Number)) {
                throw AnonymousClass002.A05(obj, "Unknown template ID type: ", AnonymousClass001.A0k());
            }
            Number number = (Number) obj;
            C24750yX.A0G(number, 1);
            C39345InS c39345InS2 = new C39345InS(str, list, map);
            c39345InS2.A00 = number;
            c39345InS = c39345InS2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39345InS;
    }
}

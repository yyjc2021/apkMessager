package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.user.model.UserEmailAddress;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;
import java.lang.reflect.Executable;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.8rs */
/* loaded from: classes5.dex */
public final class C187488rs implements Function {

    /* renamed from: $t */
    public final int f504$t;

    public C187488rs(int i) {
        this.f504$t = i;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.f504$t) {
            case 0:
                return obj;
            case 1:
                return new UserEmailAddress((String) obj);
            case 2:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null) {
                    return abstractC1519679d.A03;
                }
                return null;
            case 3:
                return Boolean.valueOf(((TreeJNI) obj).getBooleanValue(-1096448315));
            case 4:
            case 5:
            case 6:
                return ((MarketplaceThreadData) obj).A05;
            case 7:
                return ((HT4) obj).A0L(-1258487138, C58462jc.class, 144090422);
            case 8:
                return ((HT4) obj).A0L(950363116, C58462jc.class, 1127411613);
            case 9:
                return ((UserKey) obj).f3830id;
            case 10:
                C8RR c8rr = (C8RR) obj;
                String str = c8rr.A0P;
                if (str != null) {
                    return c8rr.A0J.Awr(str);
                }
                return null;
            case 11:
            case 12:
                return C0Es.A00;
            case 13:
                return ((Iterable) obj).iterator();
            case 14:
                AbstractC40221pF abstractC40221pF = AbstractC100424mS.A01;
                return Boolean.valueOf(((List) obj).contains(String.class));
            case 15:
                AbstractC40221pF abstractC40221pF2 = AbstractC100424mS.A01;
                return Boolean.valueOf(((List) obj).contains(Throwable.class));
            case 16:
                AbstractC40221pF abstractC40221pF3 = AbstractC100424mS.A01;
                return Arrays.asList(((Executable) obj).getParameterTypes());
            default:
                return null;
        }
    }
}

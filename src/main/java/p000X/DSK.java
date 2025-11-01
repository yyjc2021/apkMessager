package p000X;

import com.facebook.user.model.UserKey;
import java.util.HashSet;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DSK implements E8P {

    /* renamed from: $t */
    public final int f1311$t;
    public final Object A00;
    public final Object A01;

    public DSK(Object obj, Object obj2, int i) {
        this.f1311$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.E8P
    public final void BuG(boolean z) {
        C2JG c2jg;
        Object obj;
        switch (this.f1311$t) {
            case 0:
                ((C24168BbR) this.A01).A01.A00((BQY) this.A00);
                return;
            case 1:
                AbstractC22354AkF.A1Y(this.A00, (Function2) this.A01, z);
                return;
            case 2:
                C2JG c2jg2 = (C2JG) this.A00;
                HashSet hashSetA0h = AbstractC12100Xa.A0h((Iterable) c2jg2.A00());
                UserKey userKey = (UserKey) this.A01;
                boolean zContains = hashSetA0h.contains(userKey.f3830id);
                String str = userKey.f3830id;
                if (!zContains) {
                    hashSetA0h.add(str);
                    obj = hashSetA0h;
                    c2jg = c2jg2;
                    break;
                } else {
                    hashSetA0h.remove(str);
                    obj = hashSetA0h;
                    c2jg = c2jg2;
                    break;
                }
            default:
                C2JG c2jg3 = (C2JG) this.A01;
                obj = ((BR4) this.A00).A02;
                c2jg = c2jg3;
                break;
        }
        c2jg.A03(obj);
    }
}

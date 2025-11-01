package p000X;

import android.util.Pair;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.JlQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41667JlQ {
    public final C273418w A00 = AbstractC165607oQ.A0P();
    public final Map A01 = AnonymousClass001.A0w();

    static {
        TimeUnit.MILLISECONDS.convert(3L, TimeUnit.SECONDS);
    }

    public final synchronized void A00(C6I3 c6i3, Integer num, Integer num2, String str) {
        C24750yX.A0J(num, num2);
        Pair pairCreate = Pair.create(str, c6i3);
        Map map = this.A01;
        if (((J0X) map.get(pairCreate)) == null) {
            ((C0Js) C273418w.A0D(this.A00)).now();
            map.put(pairCreate, new J0X());
        } else {
            ((C0Js) C273418w.A0D(this.A00)).now();
        }
    }
}

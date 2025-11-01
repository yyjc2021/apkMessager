package p000X;

import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class TC0 {
    public final List A00;
    public final List A01;

    public TC0() {
        List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0u(50));
        C24750yX.A0C(listSynchronizedList);
        this.A01 = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(AnonymousClass001.A0u(50));
        C24750yX.A0C(listSynchronizedList2);
        this.A00 = listSynchronizedList2;
    }
}

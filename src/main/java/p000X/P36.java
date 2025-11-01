package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class P36 extends AbstractC54466R6z {
    public final AbstractC52332Pkn A01 = new P3G(this);
    public final List A00 = Collections.synchronizedList(AnonymousClass001.A0t());

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC55995Rtw) it.next()).init();
        }
    }
}

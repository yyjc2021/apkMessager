package p000X;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.TjJ */
/* loaded from: classes11.dex */
public final class C59155TjJ implements C14H {
    public final Map A01 = AbstractC50863Ofy.A15();
    public final Map A02 = AbstractC50863Ofy.A15();
    public final Map A00 = AbstractC50863Ofy.A15();

    public static final C59155TjJ A00() {
        return new C59155TjJ();
    }

    @Override // p000X.C14H
    public void BjW(String str) {
        Map map = this.A00;
        map.get(str);
        map.size();
    }

    @Override // p000X.C14H
    public void Bjm(int i) {
        this.A01.remove(Integer.valueOf(i));
    }

    @Override // p000X.C14H
    public void Bjn(int i) {
        this.A02.remove(Integer.valueOf(i));
    }

    @Override // p000X.C14H
    public void CG7() {
        Iterator itA0u = C18O.A0u(this.A01);
        while (itA0u.hasNext()) {
            itA0u.next();
        }
        Iterator itA0u2 = C18O.A0u(this.A02);
        while (itA0u2.hasNext()) {
            itA0u2.next();
        }
    }

    @Override // p000X.C14H
    public void CaO(List list, int i) {
        C18N.A1M(list, this.A01, i);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SubscribeTopic subscribeTopic = (SubscribeTopic) it.next();
            this.A00.put(subscribeTopic.A01, subscribeTopic);
        }
    }

    @Override // p000X.C14H
    public void CaP(List list, int i) {
        C18N.A1M(list, this.A02, i);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.A00.remove(((SubscribeTopic) it.next()).A01);
        }
    }

    @Override // p000X.C14H
    public void Cru() {
        this.A01.clear();
        this.A02.clear();
        this.A00.clear();
    }
}

package p000X;

import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.8Vn */
/* loaded from: classes5.dex */
public final class C177548Vn implements InterfaceC22243AiN {
    public final C4G6 A00;

    public C177548Vn(C4G6 c4g6) {
        this.A00 = c4g6;
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean AOI(InterfaceC12750aj interfaceC12750aj) {
        C4G6 c4g6 = this.A00;
        return c4g6 != null && c4g6.containsValue(interfaceC12750aj.get());
    }

    @Override // p000X.InterfaceC22243AiN
    public int Ago(String str) {
        return 0;
    }

    @Override // p000X.InterfaceC22243AiN
    public Set B8h() {
        Set setKeySet;
        C4G6 c4g6 = this.A00;
        return (c4g6 == null || (setKeySet = c4g6.keySet()) == null) ? C18170lm.A00 : setKeySet;
    }

    @Override // p000X.InterfaceC22243AiN
    public ArrayList B8i() {
        C4G6 c4g6 = this.A00;
        if (c4g6 == null) {
            return AnonymousClass001.A0t();
        }
        ArrayList arrayList = new ArrayList(B8h());
        ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C24750yX.A0F(str);
            arrayList2.add(new Reaction(str, C0RG.A00));
        }
        Collections.sort(arrayList2, new C170787yB(AbstractC184558m9.A00(c4g6)));
        ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Reaction) it2.next()).A01);
        }
        ArrayList arrayList4 = new ArrayList();
        AbstractC12100Xa.A14(arrayList3, arrayList4);
        return arrayList4;
    }

    @Override // p000X.InterfaceC22243AiN
    public ReactionsSet BOB(InterfaceC12750aj interfaceC12750aj) {
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
        C4G6 c4g6 = this.A00;
        if (c4g6 != null) {
            Iterator it = c4g6.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (c4g6.AWR(next).contains(interfaceC12750aj != null ? interfaceC12750aj.get() : null)) {
                    if (next != null) {
                        linkedHashSetA1B.add(next);
                        linkedHashSetA1B2.add(next);
                    }
                }
            }
        }
        return new ReactionsSet(linkedHashSetA1B, linkedHashSetA1B2);
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BRK() {
        return Bms() == 1 && Bmt() == 1;
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BaM() {
        C4G6 c4g6 = this.A00;
        boolean z = false;
        if (c4g6 != null && !c4g6.isEmpty()) {
            z = true;
        }
        return !z;
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BaN() {
        return this.A00 == null;
    }

    @Override // p000X.InterfaceC22243AiN
    public int Bms() {
        Set setKeySet;
        C4G6 c4g6 = this.A00;
        if (c4g6 == null || (setKeySet = c4g6.keySet()) == null) {
            return 0;
        }
        return setKeySet.size();
    }

    @Override // p000X.InterfaceC22243AiN
    public int Bmt() {
        C4G6 c4g6 = this.A00;
        if (c4g6 != null) {
            return c4g6.size();
        }
        return 0;
    }

    public C177548Vn() {
        this(null);
    }
}

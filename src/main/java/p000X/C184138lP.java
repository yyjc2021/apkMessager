package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Set;

/* renamed from: X.8lP */
/* loaded from: classes5.dex */
public final class C184138lP {
    public final C273418w A00;
    public final C1Ae A01;
    public final InterfaceC22120Ag2 A02;
    public final ImmutableMap A03;

    public C184138lP(C1Ae c1Ae) {
        this.A01 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = (InterfaceC22120Ag2) AbstractC272018e.A09(interfaceC76673fl, 66559);
        this.A00 = C273318u.A03(interfaceC76673fl, 66738);
        Set<C94D> setA0C = AbstractC272018e.A0C(interfaceC76673fl, 232);
        C24750yX.A0C(setA0C);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        for (C94D c94d : setA0C) {
            if (!c94d.A03) {
                C0M4 c0m4 = c94d.A01;
                Object obj = c0m4.get();
                C184168lS c184168lS = C184168lS.A00;
                if (c184168lS == null) {
                    c184168lS = new C184168lS();
                    C184168lS.A00 = c184168lS;
                }
                if (obj != c184168lS) {
                    builder.put(c94d.A00, c0m4);
                }
            }
        }
        this.A03 = builder.build();
    }

    public final InterfaceC22120Ag2 A00(InterfaceC22304AjR interfaceC22304AjR, boolean z) {
        Object obj;
        C24750yX.A0G(interfaceC22304AjR, 0);
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 != null) {
            if (z) {
                obj = (AER) C273418w.A0D(this.A00);
            } else {
                ImmutableList immutableListBGY = c118265hNBG0.BGY();
                if (immutableListBGY != null) {
                    C4GG it = immutableListBGY.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        Object next = it.next();
                        ImmutableMap immutableMap = this.A03;
                        if (immutableMap.containsKey(next)) {
                            C0M4 c0m4 = (C0M4) immutableMap.get(next);
                            if (c0m4 == null) {
                                return null;
                            }
                            obj = c0m4.get();
                        }
                    }
                }
            }
            return (InterfaceC22120Ag2) obj;
        }
        C18960nH.A0F("SnippetGenerator", "null storyAttachment");
        return this.A02;
    }

    public final String A01(C184128lO c184128lO) {
        InterfaceC22120Ag2 interfaceC22120Ag2A00 = A00(c184128lO.A01, c184128lO.A00 != 0);
        if (interfaceC22120Ag2A00 != null) {
            return interfaceC22120Ag2A00.ALs(c184128lO);
        }
        return null;
    }
}

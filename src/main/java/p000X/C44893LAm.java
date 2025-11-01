package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.LAm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44893LAm implements InterfaceC163457kU {
    public final Map A00 = ECF.A0E(0);

    @Override // p000X.InterfaceC163457kU
    public void Ck1(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A00.put(str, str2);
    }

    @Override // p000X.InterfaceC163457kU
    public void CqP(String str, String str2, Throwable th) {
        C24750yX.A0I(str, str2);
        Map map = this.A00;
        if (map.size() <= 0) {
            AbstractC36971HgL.A00(null, str, str2, th);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("message:");
        sbA0k.append(str2);
        sbA0k.append("\n");
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String strA0i = AnonymousClass001.A0i(entryA13);
            sbA0k.append(strA0j);
            AnonymousClass001.A1F(":", strA0i, "\n", sbA0k);
        }
        AbstractC36971HgL.A00(null, str, sbA0k.toString(), th);
        map.clear();
    }
}

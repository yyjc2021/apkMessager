package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.SnK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57440SnK {
    public static final C59159TjN A00(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        List listA0M = AbstractC18130li.A0M(new String(bArr, AnonymousClass062.A05), new char[]{':'}, 0);
        if (listA0M.size() != 2) {
            return null;
        }
        String str = (String) listA0M.get(1);
        C24750yX.A0G(str, 1);
        C59159TjN c59159TjN = new C59159TjN();
        c59159TjN.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59159TjN;
    }
}

package p000X;

import android.content.Context;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.1YD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YD extends C4BN {
    public final String[] A00;

    public C1YD(C4H2 c4h2) {
        String str;
        super(c4h2);
        try {
            Context context = AppContext.A01;
            str = C16320gt.A01(context == null ? AppContext.A01() : context).A2S;
            if (str == null) {
                C16390h0.A00(str);
                throw C0RU.createAndThrow();
            }
        } catch (IllegalStateException unused) {
            str = "";
        }
        this.A00 = str.length() == 0 ? new String[0] : C18N.A1b(new C03L(":").A04(str, 0), 0);
    }

    @Override // p000X.C4H2
    public Boolean BZU(String str) {
        String[] strArr = this.A00;
        int length = strArr.length;
        if (length != 0) {
            int i = 0;
            while (!C24750yX.areEqual(str, strArr[i])) {
                i++;
                if (i < length) {
                }
            }
            return false;
        }
        C4H2 c4h2 = super.A00;
        if (c4h2 != null) {
            return c4h2.BZU(str);
        }
        return null;
    }

    public C1YD() {
        this(null);
    }
}

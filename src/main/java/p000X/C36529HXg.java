package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HXg */
/* loaded from: classes8.dex */
public final class C36529HXg {
    public final C36529HXg A02;
    public final List A03 = new ArrayList();
    public String A01 = null;
    public String A00 = null;

    @NeverInline
    public C36529HXg(C36529HXg c36529HXg) {
        this.A02 = c36529HXg;
    }

    public final C40185J3z A00() {
        String str;
        String str2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (C36529HXg c36529HXg = this; c36529HXg != null; c36529HXg = c36529HXg.A02) {
            arrayListA0t.addAll(0, c36529HXg.A03);
        }
        C36529HXg c36529HXg2 = this;
        while (true) {
            if (c36529HXg2 == null) {
                str = null;
                break;
            }
            str = c36529HXg2.A01;
            if (str != null) {
                break;
            }
            c36529HXg2 = c36529HXg2.A02;
        }
        C36529HXg c36529HXg3 = this;
        while (true) {
            if (c36529HXg3 == null) {
                str2 = null;
                break;
            }
            str2 = c36529HXg3.A00;
            if (str2 != null) {
                break;
            }
            c36529HXg3 = c36529HXg3.A02;
        }
        C40185J3z c40185J3z = new C40185J3z();
        c40185J3z.A02 = arrayListA0t;
        c40185J3z.A01 = str;
        c40185J3z.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40185J3z;
    }
}

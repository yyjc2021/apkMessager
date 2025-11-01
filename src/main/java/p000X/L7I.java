package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class L7I extends AbstractC89914Hj {
    @Deprecated
    public InterfaceC880048b A01(Context context, Looper looper, C4H9 c4h9, InterfaceC881648u interfaceC881648u, C34951f2 c34951f2, Object obj) {
        return A02(context, looper, c4h9, interfaceC881648u, c34951f2, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InterfaceC880048b A02(Context context, Looper looper, C44r c44r, C4F5 c4f5, C34951f2 c34951f2, Object obj) {
        C46497M8m c46497M8m;
        if (this instanceof C46473M7l) {
            C44977LFo c44977LFo = new C44977LFo(context, looper, c44r, c4f5, c34951f2, 270);
            c44977LFo.A00 = (C44981LFv) obj;
            c46497M8m = c44977LFo;
        } else if (this instanceof C46477M7p) {
            M8r m8r = new M8r(context, looper, c44r, c4f5, c34951f2, 219);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("session_id", null);
            m8r.A00 = bundleA0G;
            c46497M8m = m8r;
        } else if (this instanceof C46476M7o) {
            C46501M8q c46501M8q = new C46501M8q(context, looper, c44r, c4f5, c34951f2, 212);
            c46501M8q.A00 = C18N.A0G();
            c46497M8m = c46501M8q;
        } else if (this instanceof C46475M7n) {
            M8s m8s = new M8s(context, looper, c44r, c4f5, c34951f2, 223);
            m8s.A00 = C18N.A0G();
            c46497M8m = m8s;
        } else {
            if (this instanceof C46471M7j) {
                return new C46494M8j(context, looper, c44r, c4f5, c34951f2, 126);
            }
            if (this instanceof C46479M7r) {
                M8t m8t = new M8t(context, looper, c44r, c4f5, c34951f2, 23);
                m8t.A00 = new C0SJ(0);
                m8t.A01 = new C0SJ(0);
                m8t.A02 = new C0SJ(0);
                m8t.A03 = new C0SJ(0);
                c46497M8m = m8t;
            } else {
                if (this instanceof C46478M7q) {
                    return new C46500M8p(context, looper, c44r, c4f5, c34951f2, 224);
                }
                if (this instanceof C46474M7m) {
                    return new C46498M8n(context, looper, c44r, c4f5, c34951f2, 308);
                }
                if (!(this instanceof C46472M7k)) {
                    throw AnonymousClass001.A0q("buildClient must be implemented");
                }
                C46497M8m c46497M8m2 = new C46497M8m(context, looper, c44r, c4f5, c34951f2, 16);
                c46497M8m2.A00 = C18N.A0G();
                c46497M8m = c46497M8m2;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46497M8m;
    }
}

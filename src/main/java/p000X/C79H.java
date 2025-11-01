package p000X;

import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.lang.ref.WeakReference;

/* renamed from: X.79H */
/* loaded from: classes4.dex */
public abstract class C79H {
    public InterfaceC162637j3 A00;
    public final AbstractC89004Da A01 = new AbstractC89004Da(this) { // from class: X.6Zq
        public final WeakReference A00;

        public C136106Zq(C79H this) {
            this.A00 = new WeakReference(this);
        }

        @Override // p000X.AbstractC89004Da
        public boolean A00(C56K c56k, UserKey userKey) {
            boolean zA0Q = C24750yX.A0Q(0, userKey, c56k);
            C79H c79h = (C79H) this.A00.get();
            if (c79h == null) {
                return false;
            }
            c79h.A03(c56k, userKey);
            return zA0Q;
        }
    };

    public void A03(C56K c56k, UserKey userKey) {
        InterfaceC162637j3 interfaceC162637j3;
        if (!(this instanceof C136096Zp)) {
            C136126Zs c136126Zs = (C136126Zs) this;
            if (c136126Zs.A01 == null || (interfaceC162637j3 = ((C79H) c136126Zs).A00) == null) {
                return;
            }
            interfaceC162637j3.CWI(c56k, userKey);
            return;
        }
        C136096Zp c136096Zp = (C136096Zp) this;
        if (c136096Zp.A04 != null) {
            c136096Zp.A02 = c56k;
            InterfaceC162637j3 interfaceC162637j32 = ((C79H) c136096Zp).A00;
            if (interfaceC162637j32 != null) {
                interfaceC162637j32.CWI(c56k, userKey);
            }
            User user = c136096Zp.A03;
            if (user != null && user.A0D() && c56k.A06 == C0RG.A00) {
                C136096Zp.A02(c136096Zp, "displayed_page_presence_online_values");
            }
        }
    }
}

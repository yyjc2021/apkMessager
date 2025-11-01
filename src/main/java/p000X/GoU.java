package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.List;

/* loaded from: classes7.dex */
public final class GoU implements InterfaceC30117E9d {

    /* renamed from: $t */
    public final int f1891$t;
    public final Object A00;

    public GoU(Object obj, int i) {
        this.f1891$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC30117E9d
    public void C8A(ThreadSummary threadSummary) {
        if (this.f1891$t == 0) {
            C30604EVu c30604EVu = (C30604EVu) this.A00;
            int i = C30604EVu.A0e;
            C34558GbV c34558GbV = c30604EVu.A05;
            if (c34558GbV == null) {
                C24750yX.A0O("viewDataModel");
                throw C0RU.createAndThrow();
            }
            c34558GbV.A0C(threadSummary);
            C30604EVu.A0C(c30604EVu);
        }
    }

    @Override // p000X.InterfaceC30117E9d
    public void Ccu(User user) {
        BVG bvg;
        switch (this.f1891$t) {
            case 0:
                C30604EVu.A0F((C30604EVu) this.A00, null, user, -1, -1);
                break;
            case 1:
                C23142Axt c23142Axt = (C23142Axt) ((C23344B4p) this.A00).A0A.getValue();
                Object value = c23142Axt.A09.getValue();
                if ((value instanceof BVG) && (bvg = (BVG) value) != null) {
                    List list = c23142Axt.A05;
                    list.remove(user);
                    c23142Axt.A07.DG3(new BVG(bvg.A00, C18N.A0d(list)));
                    break;
                }
                break;
            case 2:
                C30600EVo.A03((C30600EVo) this.A00, user);
                break;
            case 3:
                F2j f2j = (F2j) this.A00;
                f2j.A05.A0A(ECF.A0t(user), null, user.A17, -1, -1);
                F2j.A08(f2j, user);
                F2j.A0B(f2j, f2j.A0C, true);
                f2j.A06.A05();
                break;
            default:
                F2m f2m = (F2m) this.A00;
                C2BJ c2bj = f2m.A0F;
                String str = user.A17;
                c2bj.A0A(ECF.A0t(user), null, str, -1, -1);
                F2m.A0Q(f2m, str);
                F2m.A0N(f2m, f2m.A0P, true);
                F2m.A0I(f2m);
                break;
        }
    }
}

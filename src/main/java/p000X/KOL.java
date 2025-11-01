package p000X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import java.util.List;

/* loaded from: classes8.dex */
public final class KOL implements InterfaceC44492KxZ {

    /* renamed from: $t */
    public final int f2458$t;
    public final Object A00;

    public KOL(Object obj, int i) {
        this.f2458$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
        C39646Isa c39646IsaA00;
        C39645IsZ c39645IsZA00;
        switch (this.f2458$t) {
            case 2:
                c39646IsaA00 = AbstractC40489JGi.A00((Fragment) this.A00);
                c39646IsaA00.A0K(new C39594Irk(th));
                break;
            case 3:
                c39646IsaA00 = (C39646Isa) this.A00;
                c39646IsaA00.A0K(new C39594Irk(th));
                break;
            case 5:
                c39645IsZA00 = AbstractC40491JGk.A00((Fragment) this.A00);
                c39645IsZA00.A0K(new C39594Irk(th));
                break;
            case 6:
                c39645IsZA00 = (C39645IsZ) this.A00;
                c39645IsZA00.A0K(new C39594Irk(th));
                break;
        }
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C39646Isa c39646IsaA00;
        C39645IsZ c39645IsZA00;
        switch (this.f2458$t) {
            case 0:
                JYZ jyz = (JYZ) obj;
                C24750yX.A0G(jyz, 0);
                List list = jyz.A00;
                if (!list.isEmpty()) {
                    C40969JZy c40969JZy = (C40969JZy) AbstractC12100Xa.A0U(list);
                    Uri uriA0F = AbstractC93734aB.A0F(c40969JZy.A07);
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A0G = uriA0F;
                    c5vsA00.A02();
                    c5vsA00.A0i = c40969JZy.A08;
                    c5vsA00.A0j = c40969JZy.A05;
                    AbstractC22352AkD.A1V(this.A00, AbstractC93734aB.A0p(c5vsA00));
                    break;
                }
                break;
            case 1:
                C40141J2f c40141J2f = (C40141J2f) obj;
                C24750yX.A0G(c40141J2f, 0);
                D9q d9q = (D9q) this.A00;
                d9q.A09 = c40141J2f.A00;
                d9q.A04();
                break;
            case 2:
                C24750yX.A0G(obj, 0);
                c39646IsaA00 = AbstractC40489JGi.A00((Fragment) this.A00);
                c39646IsaA00.A0K(new C25875CHv(obj));
                break;
            case 3:
                C24750yX.A0G(obj, 0);
                c39646IsaA00 = (C39646Isa) this.A00;
                c39646IsaA00.A0K(new C25875CHv(obj));
                break;
            case 4:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1V(this.A00, obj);
                break;
            case 5:
                C24750yX.A0G(obj, 0);
                c39645IsZA00 = AbstractC40491JGk.A00((Fragment) this.A00);
                c39645IsZA00.A0K(new C25875CHv(obj));
                break;
            case 6:
                C24750yX.A0G(obj, 0);
                c39645IsZA00 = (C39645IsZ) this.A00;
                c39645IsZA00.A0K(new C25875CHv(obj));
                break;
            default:
                C40141J2f c40141J2f2 = (C40141J2f) obj;
                C24750yX.A0G(c40141J2f2, 0);
                AbstractC22355AkG.A0l((C25859CHf) this.A00).A09(c40141J2f2.A00);
                break;
        }
    }
}

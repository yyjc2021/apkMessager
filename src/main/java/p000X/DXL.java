package p000X;

import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DXL implements InterfaceC163917lH {
    public FrameLayout A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C41681s6 A03;
    public EB6 A04;
    public C1510271a A05;
    public InterfaceC30156EAq A06;
    public C146366sS A07;
    public C71Z A08;
    public List A09;
    public C0K4 A0A;
    public C0K4 A0B;

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        Object next;
        C24750yX.A0G(c137236bs, 0);
        C18P.A1I(interfaceC1518978u, capabilities);
        interfaceC1518978u.AW9(C72X.class);
        Iterator it = this.A09.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((InterfaceC164367m2) next).BV2(interfaceC1518978u)) {
                    break;
                }
            }
        }
        InterfaceC164367m2 interfaceC164367m2 = (InterfaceC164367m2) next;
        if (interfaceC164367m2 == null) {
            ((C1513172d) this.A0A.getValue()).A03(this.A00, interfaceC1518978u);
            return;
        }
        InterfaceC30156EAq interfaceC30156EAq = this.A06;
        interfaceC30156EAq.DI3(interfaceC1518978u);
        C0K4 c0k4 = this.A0A;
        ((C1513172d) c0k4.getValue()).A05(new C22612AoW(interfaceC30156EAq.Aqt(), interfaceC30156EAq.Aap()));
        DXX dxx = new DXX(c137236bs);
        C41681s6 c41681s6 = this.A03;
        C1GB c1gbAKY = interfaceC164367m2.AKY(c41681s6, interfaceC1518978u, dxx);
        C1513172d c1513172d = (C1513172d) c0k4.getValue();
        if (c1gbAKY != null) {
            c1513172d.A03.A01 = C18P.A0A(this.A0B);
            ((C1513172d) c0k4.getValue()).A06(c1gbAKY);
        } else {
            c1513172d.A03.A01 = 0;
            ((C1513172d) c0k4.getValue()).A06(AbstractC22352AkD.A0P());
        }
        ((C1513172d) c0k4.getValue()).A04(interfaceC164367m2.AJq(this.A05, c41681s6, capabilities, interfaceC1518978u, dxx));
        C146366sS c146366sS = this.A07;
        if (c146366sS != null) {
            c146366sS.A00 = (C1513172d) c0k4.getValue();
        }
        ((C1513172d) c0k4.getValue()).A03.A07 = new DZS(this, dxx);
        ((C1513172d) c0k4.getValue()).A02(this.A00, interfaceC1518978u);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}

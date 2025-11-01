package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.59T */
/* loaded from: classes4.dex */
public final class C59T implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) throws Resources.NotFoundException {
        C183958l7 c183958l7;
        C41731sB c41731sB;
        int iA01;
        C52P c52p = (C52P) interfaceC163557ke;
        C18P.A1I(c41681s6, c52p);
        C183968l8 c183968l8 = new C183968l8(c41681s6, new C183958l7());
        int i = c52p.A00;
        if (i == -1) {
            c183958l7 = c183968l8.A01;
            c41731sB = ((AbstractC88894Cm) c183968l8).A02;
            iA01 = c41731sB.A05(C01882._name_removed__res_0x7f190015);
        } else {
            c183958l7 = c183968l8.A01;
            c41731sB = ((AbstractC88894Cm) c183968l8).A02;
            iA01 = c41731sB.A01(i);
        }
        c183958l7.A00 = iA01;
        BitSet bitSet = c183968l8.A02;
        bitSet.set(0);
        int i2 = c52p.A01;
        c183958l7.A01 = i2 == -1 ? c41731sB.A04(R.attr._name_removed__res_0x7f04027e) : c41731sB.A01(i2);
        bitSet.set(1);
        return c183968l8.A2N();
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C52P.class;
    }
}

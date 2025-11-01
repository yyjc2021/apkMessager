package p000X;

import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Gic, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34984Gic implements InterfaceC36370HPv {
    public final /* synthetic */ C34425GQr A00;

    public C34984Gic(C34425GQr c34425GQr) {
        this.A00 = c34425GQr;
    }

    @Override // p000X.InterfaceC36370HPv
    public void C8f(C33704FuB c33704FuB) {
        C8g(ECG.A15(c33704FuB));
    }

    @Override // p000X.InterfaceC36370HPv
    public void C8g(List list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = ((C33704FuB) it.next()).A00;
            if (linkedFbUserFromIgSessionInfo != null) {
                arrayListA0t.add(linkedFbUserFromIgSessionInfo);
                C34425GQr c34425GQr = this.A00;
                InterfaceC36412HRm interfaceC36412HRm = (InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O);
                String str = linkedFbUserFromIgSessionInfo.A02;
                C24750yX.A0C(str);
                if (interfaceC36412HRm.AX5(str) == null && !((InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O)).BRl()) {
                    ((NPK) C273418w.A0D(c34425GQr.A07)).A0A(EnumC46611MHt.A0j);
                    ((InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O)).Ctb(AbstractC85433yQ.A00(linkedFbUserFromIgSessionInfo));
                }
            }
        }
        this.A00.A0i.addAll(arrayListA0t);
    }

    @Override // p000X.InterfaceC36370HPv
    public void CVe(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) it.next();
            C34425GQr c34425GQr = this.A00;
            InterfaceC36412HRm interfaceC36412HRm = (InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O);
            String str = firstPartySsoSessionInfo.A08;
            C24750yX.A0B(str);
            if (interfaceC36412HRm.AX5(str) == null && !((InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O)).BRl()) {
                ((InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O)).Ctb(AbstractC85433yQ.A01(firstPartySsoSessionInfo));
            }
        }
    }
}

package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class F3M extends AbstractC35348GqV {

    /* renamed from: $t */
    public final int f1732$t;
    public final Object A00;

    public F3M(Object obj, int i) {
        this.f1732$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00af  */
    @Override // p000X.HQD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cq4(G65 g65, ImmutableList immutableList) throws Resources.NotFoundException {
        boolean z;
        EVh eVh;
        boolean z2;
        C34111G5x c34111G5x;
        boolean z3;
        C32947Ffn c32947Ffn;
        EVV evv;
        FbUserSession fbUserSession;
        switch (this.f1732$t) {
            case 0:
                z = false;
                C24750yX.A0G(immutableList, 0);
                eVh = (EVh) this.A00;
                if (eVh.A03) {
                    return;
                }
                C27537Cwt c27537Cwt = (C27537Cwt) C273418w.A0D(eVh.A09);
                fbUserSession = eVh.A00;
                if (fbUserSession != null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                c27537Cwt.A00(eVh.A06, fbUserSession, immutableList, z);
                return;
            case 1:
                z = false;
                C24750yX.A0G(immutableList, 0);
                eVh = (EVh) this.A00;
                eVh.A02 = immutableList;
                C27537Cwt c27537Cwt2 = (C27537Cwt) C273418w.A0D(eVh.A09);
                fbUserSession = eVh.A00;
                if (fbUserSession != null) {
                }
                break;
            case 2:
                C24750yX.A0G(immutableList, 0);
                C34418GQk c34418GQk = (C34418GQk) this.A00;
                c34418GQk.A07.CHO(((GRa) C273418w.A0D(c34418GQk.A05)).A03(immutableList), true);
                return;
            case 3:
                C24750yX.A0G(immutableList, 0);
                C32950Ffs c32950Ffs = (C32950Ffs) this.A00;
                c32950Ffs.A0D = immutableList;
                if (immutableList.isEmpty()) {
                    return;
                }
                C34446GSu.A03(c32950Ffs.A03, immutableList.size());
                c32950Ffs.A04.CHO(immutableList, false);
                return;
            case 4:
                C24750yX.A0G(immutableList, 0);
                C27356CtK c27356CtK = (C27356CtK) this.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC22358AkJ.A1V(((User) next).A17, ((FbUserSessionImpl) c27356CtK.A01).A00, next, arrayListA0t);
                }
                c27356CtK.A07.D60(new C4U(arrayListA0t));
                return;
            case 5:
                C30230EEb c30230EEb = ((C30599EVn) this.A00).A0C;
                if (c30230EEb != null) {
                    c30230EEb.A1Z(null, immutableList, null);
                    return;
                }
                return;
            case 6:
                z2 = false;
                C24750yX.A0G(immutableList, 0);
                c34111G5x = (C34111G5x) this.A00;
                c34111G5x.A0B = immutableList;
                if (!c34111G5x.A0D) {
                    return;
                }
                EVb eVb = c34111G5x.A0A;
                InterfaceC82763se interfaceC82763se = c34111G5x.A02;
                C24750yX.A0G(interfaceC82763se, 1);
                EVb.A01(interfaceC82763se, eVb, immutableList, z2);
                return;
            case 7:
                z2 = false;
                C24750yX.A0G(immutableList, 0);
                c34111G5x = (C34111G5x) this.A00;
                if (c34111G5x.A0D) {
                    return;
                }
                EVb eVb2 = c34111G5x.A0A;
                InterfaceC82763se interfaceC82763se2 = c34111G5x.A02;
                C24750yX.A0G(interfaceC82763se2, 1);
                EVb.A01(interfaceC82763se2, eVb2, immutableList, z2);
                return;
            case 8:
                z3 = false;
                C24750yX.A0G(immutableList, 0);
                c32947Ffn = (C32947Ffn) this.A00;
                if (c32947Ffn.A0A) {
                    return;
                }
                evv = c32947Ffn.A07;
                if (evv == null) {
                    ((GAw) evv.A07.getValue()).A00(immutableList, z3);
                    return;
                }
                return;
            case 9:
                z3 = false;
                C24750yX.A0G(immutableList, 0);
                c32947Ffn = (C32947Ffn) this.A00;
                c32947Ffn.A09 = immutableList;
                if (!c32947Ffn.A0A) {
                    return;
                }
                evv = c32947Ffn.A07;
                if (evv == null) {
                }
                break;
            default:
                EWC.A04((EWC) this.A00, immutableList);
                return;
        }
    }
}

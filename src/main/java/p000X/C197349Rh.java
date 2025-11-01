package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.state.gen.State;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197349Rh extends AbstractC191338zW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public String A08;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C197349Rh c197349Rh) {
        int i;
        boolean z;
        if (C8r3.A0S(c197349Rh)) {
            FbUserSession fbUserSession = c197349Rh.A01;
            Context context = c197349Rh.A00;
            InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A04(context, fbUserSession, 68165);
            C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 81992);
            if (AbstractC165627oS.A0j(c197349Rh.A07).A0I()) {
                C273418w.A0G(c197349Rh.A03);
                i = 2132021845;
            } else {
                C273418w.A0G(c197349Rh.A05);
                i = 2132032153;
            }
            String strA0t = C18N.A0t(((InterfaceC22318Ajf) C8r3.A0N(c197349Rh)).getContext(), i);
            if (interfaceC22289Aj9.AXR() == 24) {
                z = ((CX6) C273418w.A0D(c273418wA00)).A03.size() > 1;
            }
            State stateA0j = AbstractC165637oT.A0j(((AbstractC191338zW) c197349Rh).A00);
            boolean z2 = false;
            if (stateA0j != null && stateA0j.callState == 2) {
                String str = c197349Rh.A08;
                if (!"ROSTER_TYPE_HALO_CALL_CONTROLS".equals(str) && !"ROSTER_TYPE_HALO_CALL_CONTROLS_DRAWER".equals(str)) {
                    if (!AbstractC165627oS.A0j(c197349Rh.A07).A0I()) {
                        C273418w.A0G(c197349Rh.A05);
                        C8BV c8bv = (C8BV) C273418w.A0D(c197349Rh.A04);
                        Integer num = C0RG.A04;
                        FbUserSession fbUserSession2 = c197349Rh.A01;
                        if (c8bv.A01(fbUserSession2, num) && !((C125315v5) C273418w.A0D(c197349Rh.A02)).A01(fbUserSession2, AbstractC165637oT.A0m(c197349Rh.A06).A05)) {
                            z2 = true;
                        }
                    } else if (AbstractC165627oS.A0j(c197349Rh.A07).A0E()) {
                        C273418w.A0G(c197349Rh.A05);
                        z2 = true;
                    }
                }
            }
            ADV adv = new ADV();
            adv.A01 = z;
            adv.A02 = z2;
            adv.A00 = strA0t;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c197349Rh.A0a(adv);
        }
    }
}

package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8GQ */
/* loaded from: classes5.dex */
public final class C8GQ {
    public final C273418w A00;
    public final C273418w A01;
    public final List A02;

    public C8GQ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = C273518x.A00(66450);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A02 = new ArrayList();
    }

    private final void A00() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((C201089gN) it.next()).A00);
        }
        C78343kV.A03.A05("CameraStateCoordinator", "Blocking requests on toggle attempt: %s", AbstractC12100Xa.A0b(", ", "", "", arrayListA0t, null, -1));
        AbstractC78323kT.A02("blocking_camera_pause_request_on_toggle_attempt", C17700kr.A00, C18O.A0x("blocking_requests", AbstractC12100Xa.A0b(", ", "", "", arrayListA0t, null, -1)));
    }

    public final C201089gN A01(FbUserSession fbUserSession, Exception exc, String str) {
        C24750yX.A0G(fbUserSession, 0);
        AXH axh = new AXH(this);
        C201089gN c201089gN = new C201089gN();
        c201089gN.A01 = axh;
        c201089gN.A00 = str;
        c201089gN.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List list = this.A02;
        list.add(c201089gN);
        HashMap mapA03 = C05A.A03(AbstractC93754aD.A1b(FalcoACSProvider.TAG, str));
        if (exc != null) {
            mapA03.put("error", AbstractC22810u3.A00(exc));
        }
        AbstractC78323kT.A02("create_camera_pause_request", C17700kr.A00, mapA03);
        if (list.size() == 1) {
            AbstractC165627oS.A0v(this.A00).A0j(C0RG.A0C, str);
        }
        return c201089gN;
    }

    public final C1FJ A02(String str) {
        C24750yX.A0G(str, 0);
        AbstractC165627oS.A0v(this.A00).A0j(C0RG.A01, str);
        return AbstractC76803hP.A0E(true);
    }

    public final ListenableFuture A03(Activity activity, C4LW c4lw, String str, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        if (z) {
            List list = this.A02;
            if (AbstractC165607oQ.A1b(list)) {
                C78343kV.A03.A05("CameraStateCoordinator", "allowVideoOnScreenLock: Clearing pause requests and enabling video", new Object[0]);
                list.clear();
            }
        }
        if (!this.A02.isEmpty()) {
            if (z2) {
                C174278Bu.A00(this.A01).markerEnd(887568194, (short) 4);
                A00();
            }
            return AbstractC76803hP.A0E(false);
        }
        C8BY c8by = (C8BY) this.A00.A00.get();
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 0);
        return C2AA.A02(new C187318rZ((Function1) C8FI.A00, 14), C8BY.A07(activity, c8by, c4lw, num, str, z), C1E5.A01);
    }

    public final void A04(String str, boolean z) {
        C24750yX.A0G(str, 0);
        if (this.A02.isEmpty()) {
            AbstractC165627oS.A0v(this.A00).A0j(C0RG.A00, str);
        } else if (z) {
            C174278Bu.A00(this.A01).markerEnd(887568194, (short) 4);
            A00();
        }
    }
}

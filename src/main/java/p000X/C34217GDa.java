package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.upsellafterblock.UpsellAfterBlockBottomSheetFragment;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.GDa */
/* loaded from: classes7.dex */
public final class C34217GDa {
    public Context A00;
    public C0X0 A01;
    public C135286Vy A02;
    public UpsellAfterBlockBottomSheetFragment A03;
    public ThreadSummary A04;
    public HPU A05;

    private final ThreadSummary A00() {
        ThreadSummary threadSummary = this.A04;
        if (threadSummary != null) {
            return threadSummary;
        }
        C24750yX.A0O("threadSummary");
        throw C0RU.createAndThrow();
    }

    public final void A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A00();
        C0X0 c0x0 = this.A01;
        if (c0x0 != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1893));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.Beo();
            }
            DeleteThreadDialogFragment deleteThreadDialogFragmentA00 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(AbstractC93734aB.A0y(A00().A0i), null, null, null, null, null, "UpsellAfterBlockHandler", null, null, null, null));
            deleteThreadDialogFragmentA00.A05 = new GnV(this, 2);
            deleteThreadDialogFragmentA00.A0x(c0x0, "delete_thread_request_dialog");
            UpsellAfterBlockBottomSheetFragment upsellAfterBlockBottomSheetFragment = this.A03;
            if (upsellAfterBlockBottomSheetFragment != null) {
                upsellAfterBlockBottomSheetFragment.A10();
            }
        }
    }

    public final void A02(FbUserSession fbUserSession) {
        C0X0 c0x0;
        C24750yX.A0G(fbUserSession, 0);
        Context context = this.A00;
        if (context == null || (c0x0 = this.A01) == null) {
            return;
        }
        A00();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1894));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.Beo();
        }
        ((C32958Fg0) C273318u.A05(context, 100072)).A01(c0x0, fbUserSession, AbstractC22352AkD.A0b(A00()), A00(), EnumC113315Th.A0U);
        UpsellAfterBlockBottomSheetFragment upsellAfterBlockBottomSheetFragment = this.A03;
        if (upsellAfterBlockBottomSheetFragment != null) {
            upsellAfterBlockBottomSheetFragment.A10();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0030 A[PHI: r8
      0x0030: PHI (r8v3 boolean) = (r8v0 boolean), (r8v4 boolean) binds: [B:50:0x002e, B:48:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101 A[PHI: r8
      0x0101: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean), (r8v3 boolean) binds: [B:50:0x002e, B:52:0x0044, B:56:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(FbUserSession fbUserSession, E9X e9x, String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        C24750yX.A0G(fbUserSession, 0);
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 67131);
        User userA02 = ((C1072752b) AbstractC29061Hl.A04(context, fbUserSession, 49244)).A02(A00().A0i);
        if (userA02 != null) {
            z = true;
            if (!userA02.A0D()) {
                z = false;
                if (userA02 != null) {
                    z2 = ((C30403ELm) C273418w.A0D(((C1282462c) c271918dA0J.get()).A00)).A00(fbUserSession, AbstractC33508Fqn.A00) && (userA02.A24 || userA02.A23);
                }
            }
        }
        Capabilities capabilities = A00().A13;
        C24750yX.A0K(capabilities, "null cannot be cast to non-null type com.facebook.xapp.messaging.capability.vector.Capabilities");
        boolean zA00 = capabilities.A00(30);
        C271818c c271818cA00 = C271818c.A00(67132);
        if (z || z2) {
            c271818cA00.get();
            if (!C18N.A1X(C1CO.A08(), 36317616389763778L)) {
                return;
            }
        }
        if (AnonymousClass001.A1U(C273318u.A05(context, 98344)) || zA00) {
            return;
        }
        c271818cA00.get();
        if (C18N.A1X(C1CO.A08(), 36314876201739183L)) {
            UpsellAfterBlockBottomSheetFragment upsellAfterBlockBottomSheetFragment = this.A03;
            if (upsellAfterBlockBottomSheetFragment != null) {
                upsellAfterBlockBottomSheetFragment.A10();
            }
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1895));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.Beo();
            }
            CHG chg = MigBottomSheetDialogFragment.A00;
            C0X0 c0x0 = this.A01;
            if (!A00().A0i.A1O()) {
                z3 = str2 != null;
            }
            C24750yX.A0G(c0x0, 0);
            UpsellAfterBlockBottomSheetFragment upsellAfterBlockBottomSheetFragment2 = new UpsellAfterBlockBottomSheetFragment();
            upsellAfterBlockBottomSheetFragment2.A00 = e9x;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("user_name", str);
            bundleA0G.putBoolean(AbstractC22351AkC.A00(578), z3);
            bundleA0G.putString(AbstractC22351AkC.A00(759), str2);
            upsellAfterBlockBottomSheetFragment2.setArguments(bundleA0G);
            upsellAfterBlockBottomSheetFragment2.A1H(c0x0, "UpsellAfterBlockBottomSheetFragment", true);
            this.A03 = upsellAfterBlockBottomSheetFragment2;
        }
    }
}

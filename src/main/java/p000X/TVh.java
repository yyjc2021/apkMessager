package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class TVh {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public static final C462721s A00(TVh tVh) {
        return (C462721s) C273418w.A0D(tVh.A05);
    }

    @NeverInline
    public static C48c A01(TVh tVh) {
        return A02(tVh).edit();
    }

    public static final FbSharedPreferences A02(TVh tVh) {
        return (FbSharedPreferences) C273418w.A0D(tVh.A02);
    }

    public static C28061Ce A03(TVh tVh, C28061Ce c28061Ce) {
        return AbstractC462821t.A01(A00(tVh), c28061Ce);
    }

    public static final void A04(BT0 bt0, TVh tVh) {
        C48c c48cPutBoolean = A01(tVh).putBoolean(A03(tVh, C1DM.A75), bt0 != null ? bt0.A01 : false);
        c48cPutBoolean.CkF(A03(tVh, C1DM.A76), bt0 != null ? bt0.A00 : null);
        c48cPutBoolean.commitImmediately();
    }

    public static final void A05(BT0 bt0, TVh tVh) {
        C48c c48cPutBoolean = A01(tVh).putBoolean(A03(tVh, C1DM.A78), bt0 != null ? bt0.A01 : false);
        c48cPutBoolean.CkF(A03(tVh, C1DM.A79), bt0 != null ? bt0.A00 : null);
        c48cPutBoolean.commitImmediately();
    }

    @NeverInline
    public static void A06(TVh tVh, C48c c48c, C28061Ce c28061Ce, boolean z) {
        c48c.putBoolean(AbstractC462821t.A01(A00(tVh), c28061Ce), z).commitImmediately();
    }

    public static final void A07(TVh tVh, String str, String str2) {
        ((D9I) C273418w.A0D(tVh.A03)).A08("lock_box_source", str);
        ((D9I) C273418w.A0D(tVh.A03)).A08("lock_box_flag_result", str2);
        ((D9I) C273418w.A0D(tVh.A03)).A03();
    }

    public BT0 A08() {
        return new BT0(A02(this).Ac7(A03(this, C1DM.A75), false), A02(this).BGH(A03(this, C1DM.A76)), 2);
    }

    public void A09(boolean z) {
        ((D9I) C273418w.A0D(this.A03)).A04(C0RG.A02, C0RG.A09);
        C22I c22iA00 = C22I.A00();
        String str = ((FbUserSessionImpl) this.A00).A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(z);
        sbA0k.append(':');
        String strA0u = AbstractC50863Ofy.A0u(sbA0k, C273418w.A00(this.A01));
        LockBoxStorageManager.lockBoxSaveSecretAsync(str, AbstractC68933Dq.A00(C0RG.A01), strA0u).A04(new C58825TdJ(c22iA00, this, strA0u, 0, z));
    }

    public void A0A(boolean z) {
        ((D9I) C273418w.A0D(this.A03)).A04(C0RG.A02, C0RG.A0A);
        C22I c22iA00 = C22I.A00();
        String str = ((FbUserSessionImpl) this.A00).A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(z);
        sbA0k.append(':');
        String strA0u = AbstractC50863Ofy.A0u(sbA0k, C273418w.A00(this.A01));
        LockBoxStorageManager.lockBoxSaveSecretAsync(str, AbstractC68933Dq.A00(C0RG.A0C), strA0u).A04(new C58825TdJ(c22iA00, this, strA0u, 1, z));
    }
}

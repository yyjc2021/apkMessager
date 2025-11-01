package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.statusbar.C0126xfeb50d82;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3sB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82493sB implements AnonymousClass475 {
    public C33881cw A00;
    public InterfaceC880948m A01;
    public final LifecycleOwner A02;
    public final C273418w A03 = C273518x.A00(148438);
    public final C273418w A04 = C273518x.A00(68502);
    public final Context A05;

    @NeverInline
    public C82493sB(Context context, LifecycleOwner lifecycleOwner) {
        this.A05 = context;
        this.A02 = lifecycleOwner;
    }

    @Override // p000X.AnonymousClass475
    public void A6O(C33881cw c33881cw) {
        C24750yX.A0G(c33881cw, 0);
        C02M.A05("AudioMessageStatusBarFragmentController.addListener", 233382125);
        try {
            this.A00 = c33881cw;
            this.A01 = AbstractC42681u7.A02(null, null, new C0126xfeb50d82(this, null), AbstractC43061un.A00(this.A02, AbstractC43031uk.A01()), 3);
            C02M.A00(-951370775);
        } catch (Throwable th) {
            C02M.A00(-1599216302);
            throw th;
        }
    }

    @Override // p000X.AnonymousClass475
    public C62082rd ALw() {
        C02M.A05("AudioMessageStatusBarFragmentController.createStatusBarFragment", -119077719);
        try {
            C23329B3y c23329B3y = new C23329B3y();
            C02M.A00(-1596247040);
            return c23329B3y;
        } catch (Throwable th) {
            C02M.A00(-1414689882);
            throw th;
        }
    }

    @Override // p000X.AnonymousClass475
    public void Cop() {
        this.A00 = null;
        InterfaceC880948m interfaceC880948m = this.A01;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A01 = null;
    }

    @Override // p000X.AnonymousClass475
    public boolean D8n(FbUserSession fbUserSession) {
        if (((C82503sC) this.A03.A00.get()).A09.getValue() == null) {
            return false;
        }
        C273418w.A0G(this.A04);
        return C40701qF.A00(this.A05, fbUserSession);
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1hX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36301hX implements InterfaceC90424Jx {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C4KW A04;
    public final Context A05;

    public C36301hX(Context context, FbUserSession fbUserSession, C4KW c4kw) {
        C24750yX.A0G(c4kw, 2);
        this.A05 = context;
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(67668);
        this.A03 = C273318u.A01(context, 67046);
        this.A02 = C273518x.A00(68038);
        this.A04 = c4kw;
    }

    public final void A00(String str, boolean z) {
        if ("on_resume".equals(str)) {
            return;
        }
        C4KW c4kw = this.A04;
        this.A02.A00.get();
        c4kw.DCN(new C476327u(this.A00, EnumC476227t.A04, z, true));
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(45);
        c476527w.A00(44);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) throws Throwable {
        int i;
        int i2;
        C24750yX.A0G(c4gi, 0);
        int iAVp = c4gi.AVp();
        if (iAVp == 44) {
            C02M.A05("MontageRefreshOrchestrator.onRefreshMontageBusEvent", 714061061);
            try {
                A00("initialize_omnistore", true);
                i2 = -219537513;
                C02M.A00(i2);
            } catch (Throwable th) {
                th = th;
                i = 258364142;
                C02M.A00(i);
                throw th;
            }
        }
        if (iAVp == 45) {
            C02M.A05("MontageRefreshOrchestrator.onMontageThreadListUpdate", -98594094);
            try {
                A00("montage_thread_list_update", true);
                i2 = -847073849;
                C02M.A00(i2);
            } catch (Throwable th2) {
                th = th2;
                i = 1353204789;
                C02M.A00(i);
                throw th;
            }
        }
    }
}

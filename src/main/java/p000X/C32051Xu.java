package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1Xu */
/* loaded from: classes2.dex */
public final class C32051Xu {
    public InterfaceC76523fT A00;
    public InterfaceC76523fT A01;
    public boolean A02;
    public final C49Y A03;
    public final C1GO A04;
    public final C31201Rs A05;
    public final InterfaceC76523fT A06;
    public final C4GU A07;
    public final FbSharedPreferences A08 = (FbSharedPreferences) C272118f.A01(65663);
    public final C32061Xv A09;

    public C32051Xu() {
        this.A03 = (C49Y) C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65619);
        C1GO c1go = (C1GO) C272118f.A01(65725);
        this.A04 = c1go;
        C31201Rs c31201Rs = (C31201Rs) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16617);
        this.A05 = c31201Rs;
        this.A09 = (C32061Xv) C272118f.A01(65987);
        this.A02 = false;
        this.A06 = new C1Xx(c1go, new C32071Xw(new String[]{"facebook.com"}), c31201Rs.A01());
        this.A07 = new C63152tP(this, 0);
    }

    public synchronized InterfaceC76523fT A00() {
        InterfaceC76523fT interfaceC76523fTA01;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        interfaceC76523fTA01 = this.A00;
        if (interfaceC76523fTA01 == null) {
            if (!this.A02) {
                this.A02 = true;
                this.A08.CmZ(this.A07, C1E9.A0V);
            }
            if (((Boolean) AbstractC272018e.A05(65779)).booleanValue()) {
                final C32061Xv c32061Xv = this.A09;
                interfaceC76523fTA01 = new C1Xx(this.A04, new InterfaceC76523fT(c32061Xv) { // from class: X.3zk
                    public final C32061Xv A00;

                    {
                        this.A00 = c32061Xv;
                    }

                    @Override // p000X.InterfaceC76523fT
                    public Uri.Builder AZK() {
                        return C0C4.A04(AbstractC10760Rg.A0Z("https://b-api.", "facebook.com")).buildUpon();
                    }

                    @Override // p000X.InterfaceC76523fT
                    public String AZL() {
                        return null;
                    }

                    @Override // p000X.InterfaceC76523fT
                    public String[] AkH() {
                        return new String[]{"facebook.com"};
                    }

                    @Override // p000X.InterfaceC76523fT
                    public Uri.Builder AqX() {
                        return C0C4.A04(AbstractC10760Rg.A0Z("https://b-graph.", "facebook.com")).buildUpon();
                    }

                    @Override // p000X.InterfaceC76523fT
                    public Uri.Builder AqY() {
                        throw AnonymousClass001.A0q("BootstrapHttpConfig should be used only for graph and api requests");
                    }

                    @Override // p000X.InterfaceC76523fT
                    public Uri.Builder Aqn() {
                        throw AnonymousClass001.A0q("BootstrapHttpConfig should be used only for graph and api requests");
                    }

                    @Override // p000X.InterfaceC76523fT
                    public Uri.Builder B0i() {
                        throw AnonymousClass001.A0q("BootstrapHttpConfig should be used only for graph and api requests");
                    }

                    @Override // p000X.InterfaceC76523fT
                    public Uri.Builder BCX() {
                        return C0C4.A04(AbstractC10760Rg.A0Z("https://b-graph.secure.", "facebook.com")).buildUpon();
                    }

                    @Override // p000X.InterfaceC76523fT
                    public Uri.Builder BCY() {
                        throw AnonymousClass001.A0q("BootstrapHttpConfig should be used only for graph and api requests");
                    }
                }, this.A05.A01());
            } else {
                interfaceC76523fTA01 = A01();
            }
            this.A00 = interfaceC76523fTA01;
        }
        return interfaceC76523fTA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005c A[Catch: all -> 0x00c3, TryCatch #1 {, blocks: (B:47:0x0001, B:49:0x0005, B:51:0x0009, B:52:0x0015, B:54:0x0024, B:56:0x0047, B:57:0x004d, B:58:0x0056, B:60:0x005c, B:62:0x0062, B:67:0x0088, B:69:0x0090, B:70:0x0097, B:72:0x00a0, B:76:0x00b4, B:63:0x007a, B:65:0x007e, B:66:0x0082, B:74:0x00af), top: B:86:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0062 A[Catch: all -> 0x00c3, TryCatch #1 {, blocks: (B:47:0x0001, B:49:0x0005, B:51:0x0009, B:52:0x0015, B:54:0x0024, B:56:0x0047, B:57:0x004d, B:58:0x0056, B:60:0x005c, B:62:0x0062, B:67:0x0088, B:69:0x0090, B:70:0x0097, B:72:0x00a0, B:76:0x00b4, B:63:0x007a, B:65:0x007e, B:66:0x0082, B:74:0x00af), top: B:86:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized InterfaceC76523fT A01() {
        String strBGH;
        StringBuilder sbA0k;
        String str;
        InterfaceC76523fT interfaceC76523fT = this.A01;
        if (interfaceC76523fT != null) {
            interfaceC76523fT.AqX();
        } else {
            if (!this.A02) {
                this.A02 = true;
                this.A08.CmZ(this.A07, C1E9.A0V);
            }
            if (((Boolean) AbstractC272018e.A05(98448)).booleanValue()) {
                FbSharedPreferences fbSharedPreferences = this.A08;
                C28051Cd c28051Cd = C1E9.A0f;
                C19F c19f = (C19F) fbSharedPreferences;
                C24750yX.A0G(c28051Cd, 1);
                String strA3Y = c19f.A3Y(c28051Cd, "default");
                C28051Cd c28051Cd2 = C1E9.A0b;
                C24750yX.A0G(c28051Cd2, 1);
                String strA3Y2 = c19f.A3Y(c28051Cd2, "");
                if ("intern".equals(strA3Y)) {
                    sbA0k = AnonymousClass001.A0k();
                    str = "intern.";
                } else if ("dev".equals(strA3Y)) {
                    sbA0k = AnonymousClass001.A0k();
                    str = "dev.";
                } else if ("production".equals(strA3Y)) {
                    strBGH = null;
                    if (!AbstractC29281Ij.A0A(strBGH)) {
                        this.A01 = new C1Xx(this.A04, new C32071Xw(new String[]{strBGH}), this.A05.A01());
                    }
                } else {
                    C28051Cd c28051Cd3 = C1E9.A0e;
                    C24750yX.A0G(c28051Cd3, 1);
                    strBGH = c19f.BGH(c28051Cd3);
                    if (AbstractC29281Ij.A0A(strBGH)) {
                        strBGH = "facebook.com";
                    } else {
                        try {
                            C0C4.A04(strBGH);
                        } catch (Throwable th) {
                            C18960nH.A0I("DefaultServerConfig", "Failed to parse web sandbox URL", th);
                        }
                    }
                    if (!AbstractC29281Ij.A0A(strBGH) || !AbstractC29281Ij.A0A(strA3Y2)) {
                        this.A01 = new C1Xx(this.A04, new C32071Xw(new String[]{strBGH}), this.A05.A01());
                    }
                }
                sbA0k.append(str);
                strBGH = AnonymousClass001.A0e("facebook.com", sbA0k);
                if (!AbstractC29281Ij.A0A(strBGH)) {
                }
            }
            interfaceC76523fT = this.A01;
            if (interfaceC76523fT == null) {
                interfaceC76523fT = this.A06;
                this.A01 = interfaceC76523fT;
            }
            interfaceC76523fT.AqX();
        }
        return this.A01;
    }
}

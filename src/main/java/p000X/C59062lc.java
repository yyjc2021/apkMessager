package p000X;

import android.content.Context;
import android.preference.PreferenceManager;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.http.HttpHost;

/* renamed from: X.2lc */
/* loaded from: classes2.dex */
public final class C59062lc {
    public static final C28051Cd A09;
    public static final Set A0A;
    public final FbSharedPreferences A06;
    public final CopyOnWriteArrayList A07;
    public final C4GU A08;
    public final C0M4 A05 = new C271818c(65727);
    public final Context A03 = FbInjector.A00();
    public boolean A02 = true;
    public boolean A00 = false;
    public HttpHost A01 = null;
    public final C0M4 A04 = new C271818c(65987);

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A05.A06("react_native/").A06("developer_mode_enabled");
        A09 = c28051Cd;
        A0A = ImmutableSet.A06(C1E9.A0Q, C1E9.A0S, C1E9.A0e, C1E9.A0b, c28051Cd);
    }

    public C59062lc() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        this.A06 = fbSharedPreferences;
        this.A07 = new CopyOnWriteArrayList();
        C63732ub c63732ub = new C63732ub(this, 0);
        this.A08 = c63732ub;
        fbSharedPreferences.CmY(c63732ub, A0A);
        fbSharedPreferences.CmV(new Runnable() { // from class: X.2ld
            public static final String __redex_internal_original_name = "DefaultNetworkConfig$2";

            public RunnableC59072ld() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C59062lc.A00(this.A00);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C59062lc c59062lc) {
        boolean z;
        boolean z2;
        FbSharedPreferences fbSharedPreferences = c59062lc.A06;
        if (!fbSharedPreferences.Ac7(C1E9.A0Q, true)) {
            z = fbSharedPreferences.Ac7(A09, false);
        }
        Context context = c59062lc.A03;
        C18960nH.A0O("DefaultNetworkConfig", "%s: getShouldCheckCertsInternal: %s", context.getPackageName(), Boolean.valueOf(z));
        boolean z3 = false;
        if (z != c59062lc.A02) {
            c59062lc.A02 = z;
            C18960nH.A0O("DefaultNetworkConfig", "%s: Should check certs changed to: %s", context.getPackageName(), Boolean.valueOf(c59062lc.A02));
            z3 = true;
        }
        C0M4 c0m4 = c59062lc.A04;
        c0m4.get();
        C28051Cd c28051Cd = C1E9.A0e;
        c0m4.get();
        C19F c19f = (C19F) fbSharedPreferences;
        C24750yX.A0G(c28051Cd, 1);
        if (!"facebook.com".equals(c19f.A3Y(c28051Cd, "facebook.com"))) {
            z2 = "facebook.com".equals(c19f.A3Y(c28051Cd, "facebook.com")) ? false : true;
        }
        if (!z2) {
            C28051Cd c28051Cd2 = C1E9.A0b;
            C24750yX.A0G(c28051Cd2, 1);
            if (AbstractC29281Ij.A0A(c19f.A3Y(c28051Cd2, ""))) {
                if (!(!AbstractC29281Ij.A0A(PreferenceManager.getDefaultSharedPreferences(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getString("sandbox_subdomain", ""))) && !fbSharedPreferences.Ac7(A09, false)) {
                    C28051Cd c28051Cd3 = C1E9.A0B;
                    C24750yX.A0G(c28051Cd3, 1);
                    z2 = !AbstractC29281Ij.A0A(c19f.A3Y(c28051Cd3, ""));
                }
            } else {
                z2 = true;
            }
        }
        if (z2 != c59062lc.A00) {
            c59062lc.A00 = z2;
            z3 = true;
        }
        C28051Cd c28051Cd4 = C1E9.A0S;
        HttpHost httpHost = null;
        C24750yX.A0G(c28051Cd4, 1);
        String strBGH = c19f.BGH(c28051Cd4);
        if (!AbstractC29281Ij.A0A(strBGH)) {
            try {
                C83803uq c83803uqA00 = C83803uq.A00(strBGH);
                int i = c83803uqA00.port;
                if (i >= 0) {
                    httpHost = new HttpHost(c83803uqA00.host, i);
                } else {
                    C18N.A0I(c59062lc.A05).DBI("DefaultNetworkConfig.getHttpProxyInternal", AbstractC10760Rg.A0k("The proxy preference string lacks a port number \"", strBGH, "\""));
                }
            } catch (IllegalArgumentException e) {
                C18N.A0I(c59062lc.A05).softReport("DefaultNetworkConfig.getHttpProxyInternal", AbstractC10760Rg.A0k("Failed to parse proxy preference string \"", strBGH, "\""), e);
            }
        }
        if (!Objects.equal(c59062lc.A01, httpHost)) {
            c59062lc.A01 = httpHost;
        } else if (!z3) {
            return;
        }
        C18960nH.A0O("DefaultNetworkConfig", "%s: Notifying listeners", context.getPackageName());
        Iterator it = c59062lc.A07.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onChanged");
        }
    }

    public HttpHost A01() {
        return this.A01;
    }
}

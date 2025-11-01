package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.build.BuildConstants;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import redex.C$StoreFenceHelper;

/* renamed from: X.5YK */
/* loaded from: classes4.dex */
public final class C5YK {
    public static final String A06 = C5YK.class.getName();
    public final Context A04 = C18N.A0D();
    public final C273418w A00 = C273518x.A00(65933);
    public final C273418w A01 = C273518x.A00(16469);
    public final C273418w A02 = C273518x.A00(131360);
    public final C273418w A03 = C273518x.A00(131359);
    public final InterfaceC056402f A05 = ((C056302e) C271818c.A00(66309).get()).A00("qt_manual_downloader_prefs");

    public final boolean A00(FbUserSession fbUserSession) {
        C0Pl c0Pl;
        boolean z = false;
        C24750yX.A0G(fbUserSession, 0);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (fbUserSessionImpl.A04) {
            C18960nH.A0F(A06, C18M.A00(735));
            return false;
        }
        String str = fbUserSessionImpl.A00;
        InterfaceC056402f interfaceC056402f = this.A05;
        String string = interfaceC056402f.getString("app_locale", ((C1D3) C273418w.A0D(this.A01)).A03().toString());
        C273418w.A0G(this.A00);
        int i = interfaceC056402f.getInt("app_version_code", BuildConstants.A01());
        Optional optionalM407of = Absent.INSTANCE;
        Context context = this.A04;
        synchronized (C0Pl.class) {
            c0Pl = C0Pl.A03;
            if (c0Pl == null) {
                c0Pl = new C0Pl(context);
                c0Pl.A00 = context.getApplicationContext();
                C0Pl.A03 = c0Pl;
            }
        }
        int i2 = c0Pl.A02.getInt("activated", 0);
        Optional optionalM407of2 = i2 != 0 ? Optional.m407of(Integer.valueOf(i2)) : optionalM407of;
        try {
            C5JO c5jo = (C5JO) C273418w.A0D(this.A03);
            C24750yX.A0F(string);
            optionalM407of = Optional.m407of(interfaceC056402f.getString("current_qt_checksum", c5jo.A01(fbUserSession, string, str, i).A03));
        } catch (Exception e) {
            C18960nH.A0R(A06, e, "Failed to get checksum of current QT language pack on device");
        }
        try {
            C5YN c5yn = (C5YN) C273418w.A0D(this.A02);
            C24750yX.A0F(optionalM407of2);
            C24750yX.A0F(string);
            C24750yX.A0F(optionalM407of);
            C24750yX.A0G(string, 4);
            C5YO c5yo = new C5YO();
            c5yo.A01 = context;
            c5yo.A00 = i;
            c5yo.A03 = optionalM407of2;
            c5yo.A04 = string;
            c5yo.A05 = str;
            c5yo.A02 = optionalM407of;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C273418w.A07(c5yn.A00).A09("QT language pack should be downloaded from a non-UI thread");
            try {
                C0M4 c0m4 = c5yn.A02.A00;
                C5JN.A02((C5JN) c0m4.get(), C5YP.A00(c5yo), 4456455);
                C1UK c1uk = (C1UK) C273418w.A0D(c5yn.A03);
                C5YQ c5yq = (C5YQ) C273418w.A0D(c5yn.A01);
                C5YR c5yr = new C5YR();
                c5yr.A00 = c5yo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1uk.A06(AbstractC93744aC.A0C(c5yn), c5yq, c5yr);
                C5JN c5jn = (C5JN) c0m4.get();
                C1BN.A09();
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c5jn.A00)).markerEnd(4456455, (short) 2);
                z = true;
                return true;
            } catch (Exception e2) {
                C5JN c5jn2 = (C5JN) C273418w.A0D(c5yn.A02);
                C1BN.A09();
                C5JN.A01(c5jn2, e2, 4456455);
                throw e2;
            }
        } catch (Exception e3) {
            C18960nH.A0R(A06, e3, "Failed to download QT language pack");
            return z;
        }
    }
}

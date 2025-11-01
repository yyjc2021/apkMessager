package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.ephemeralsecurityalerts.EphemeralSecurityAlertsRow;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34739GeW implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public C1YE A06;
    public InterfaceC36308HNj A07;
    public EphemeralSecurityAlertsRow A08;
    public Object A09;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092 A[Catch: Exception -> 0x0097, all -> 0x009d, TryCatch #0 {Exception -> 0x0097, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:17:0x0039, B:19:0x0050, B:21:0x0058, B:23:0x0094, B:22:0x0092, B:10:0x0024, B:12:0x002a, B:14:0x002e, B:15:0x0033), top: B:35:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = AbstractC93724aA.A00(4);
            c1ye.A02("messaging.advancedcrypto.core.privacysettings.ephemeralsecurityalerts.EphemeralSecurityAlertsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC124295tE.A00 != i || (bool = AbstractC124295tE.A01) == null) ? AbstractC124295tE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A00;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 1);
                        AbstractC272018e.A05(68005);
                        C34331dm c34331dmA0L = ECI.A0L();
                        if (C1XP.A01() && c34331dmA0L.A03(fbUserSession, 86)) {
                            InterfaceC36308HNj interfaceC36308HNj = this.A07;
                            C24750yX.A0H(context, 1, interfaceC36308HNj);
                            EphemeralSecurityAlertsRow ephemeralSecurityAlertsRow = new EphemeralSecurityAlertsRow();
                            ephemeralSecurityAlertsRow.A00 = context;
                            ephemeralSecurityAlertsRow.A03 = interfaceC36308HNj;
                            ephemeralSecurityAlertsRow.A01 = fbUserSession;
                            Class<?> cls = ephemeralSecurityAlertsRow.getClass();
                            Map map = C08O.A03;
                            C24750yX.A0G(cls, 1);
                            AbstractC069208n.A01(cls);
                            C35429Grt c35429Grt = new C35429Grt(ephemeralSecurityAlertsRow, 0);
                            ephemeralSecurityAlertsRow.A04 = c35429Grt;
                            ephemeralSecurityAlertsRow.A05 = AbstractC93724aA.A00(1583);
                            ephemeralSecurityAlertsRow.A02 = C124255t9.A00(context, fbUserSession, c35429Grt);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = ephemeralSecurityAlertsRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A09 = obj;
                    }
                } catch (Exception e) {
                    this.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A09 != C1Y5.A03;
    }

    @Override // p000X.HQR
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        String strA1F = ECF.A1F(c1ye);
        try {
            if (!str.equals("EphemeralSecurityAlert") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.advancedcrypto.core.privacysettings.ephemeralsecurityalerts.EphemeralSecurityAlertsRow", strA1F);
            try {
                try {
                    EphemeralSecurityAlertsRow ephemeralSecurityAlertsRow = this.A08;
                    Context context = ephemeralSecurityAlertsRow.A00;
                    MigColorScheme migColorScheme2 = (MigColorScheme) C273318u.A05(context, 66203);
                    C273418w c273418wA09 = AbstractC22354AkF.A09();
                    String strA0t = C18N.A0t(context, 2132030718);
                    Intent intentA0E = C18N.A0E(context, SecurityAlertsActivity.class);
                    int iA02 = ephemeralSecurityAlertsRow.A02.A02(ephemeralSecurityAlertsRow.A05);
                    String strA0i = C18P.A0i();
                    GRY gryA00 = GRY.A00();
                    gryA00.A02(strA0t);
                    gryA00.A00 = EnumC34131dQ.A4P;
                    gryA00.A02 = new C35577Gue(intentA0E, c273418wA09, strA0i, iA02);
                    gryA00.A04 = Boolean.valueOf(AnonymousClass001.A1O(iA02));
                    if (iA02 > 0) {
                        gryA00.A03 = AbstractC157487a7.A01(migColorScheme2, "", iA02);
                        C66D.A00(SecurityAlertsActivity.A02, C18N.A0l(iA02), strA0i, 6L);
                    }
                    return new GLA(gryA00);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        return ECJ.A0X(this.A06);
    }

    @Override // p000X.HQR
    public void dispose() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "dispose");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.advancedcrypto.core.privacysettings.ephemeralsecurityalerts.EphemeralSecurityAlertsRow", "dispose");
                try {
                    try {
                        EphemeralSecurityAlertsRow ephemeralSecurityAlertsRow = this.A08;
                        ephemeralSecurityAlertsRow.A02.A04(ephemeralSecurityAlertsRow.A05);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public void init() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "init");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.advancedcrypto.core.privacysettings.ephemeralsecurityalerts.EphemeralSecurityAlertsRow", "init");
                try {
                    try {
                        EphemeralSecurityAlertsRow ephemeralSecurityAlertsRow = this.A08;
                        ephemeralSecurityAlertsRow.A02.A03(ephemeralSecurityAlertsRow.A05);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}

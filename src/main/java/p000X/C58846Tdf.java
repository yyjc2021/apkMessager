package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.activesessions.PrivacySettingsActiveSessionsRow;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.securityalerts.PrivacySettingsSecurityAlertsRow;
import com.facebook.messaging.encryptedbackups.plugins.privacysettings.PrivacySettingEncryptedBackups;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58846Tdf implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public PrivacySettingsActiveSessionsRow A07;
    public PrivacySettingsSecurityAlertsRow A08;
    public PrivacySettingEncryptedBackups A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC93724aA.A00(4);
            c1ye.A02("messaging.advancedcrypto.core.privacysettings.activesessions.PrivacySettingsActiveSessionsRow");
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
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C18P.A1I(context, fbUserSession);
                        PrivacySettingsActiveSessionsRow privacySettingsActiveSessionsRow = new PrivacySettingsActiveSessionsRow();
                        privacySettingsActiveSessionsRow.A00 = context;
                        privacySettingsActiveSessionsRow.A01 = fbUserSession;
                        privacySettingsActiveSessionsRow.A02 = C273318u.A00(99787);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A07 = privacySettingsActiveSessionsRow;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0A = obj;
                } catch (Exception e) {
                    this.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC93724aA.A00(4);
            c1ye.A02("messaging.advancedcrypto.core.privacysettings.securityalerts.PrivacySettingsSecurityAlertsRow");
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
                        this.A08 = new PrivacySettingsSecurityAlertsRow(this.A03, this.A01);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0B = obj;
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.encryptedbackups.privacysettings.PrivacySettingEncryptedBackups");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.encryptedbackups.plugins.EncryptedBackupsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC464822s.A00 != i || (bool = AbstractC464822s.A01) == null) ? AbstractC464822s.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        InterfaceC36308HNj interfaceC36308HNj = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        C18Q.A0W(context, interfaceC36308HNj, fbUserSession);
                        PrivacySettingEncryptedBackups privacySettingEncryptedBackups = new PrivacySettingEncryptedBackups();
                        privacySettingEncryptedBackups.A00 = context;
                        privacySettingEncryptedBackups.A02 = interfaceC36308HNj;
                        privacySettingEncryptedBackups.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A09 = privacySettingEncryptedBackups;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0C = obj;
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    @Override // p000X.EAS
    public List ALS(C0Kf c0Kf) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        String strA0h = AbstractC56224RyX.A0h(c1ye);
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                int i3 = A1N;
                if (A01()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A02()) {
                    i4 = i3 + 1;
                }
                this.A00 = i4;
                i2 = i4;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.advancedcrypto.core.privacysettings.activesessions.PrivacySettingsActiveSessionsRow", strA0h);
                try {
                    try {
                        ECI.A1E(c0Kf, this.A07.A00(), arrayListA0u);
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.advancedcrypto.core.privacysettings.securityalerts.PrivacySettingsSecurityAlertsRow", strA0h);
                ECI.A1E(c0Kf, this.A08.A00(), arrayListA0u);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.encryptedbackups.privacysettings.PrivacySettingEncryptedBackups", strA0h);
                ECI.A1E(c0Kf, this.A09.A00(), arrayListA0u);
                C18P.A18(c1ye);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.EAS
    public void Bh9() {
        C18N.A19();
        AbstractC56225RyY.A1E(this.A05);
    }

    @Override // p000X.EAS
    public void DDt() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "subscribe");
        try {
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.encryptedbackups.privacysettings.PrivacySettingEncryptedBackups", "subscribe");
                try {
                    try {
                        this.A09.A02.DJE();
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

    @Override // p000X.EAS
    public void DHE() {
        C18N.A19();
        AbstractC56224RyX.A0w(this.A05);
    }
}

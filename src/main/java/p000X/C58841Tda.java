package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.protectipaddress.plugins.core.privacysettings.PrivacySettingsIpAddressProtectionRow;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tda, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58841Tda implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public String A07;
    public PrivacySettingsIpAddressProtectionRow A08;
    public Object A09;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: Exception -> 0x0082, all -> 0x0088, TryCatch #3 {Exception -> 0x0082, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:25:0x0055, B:27:0x005f, B:28:0x0078, B:24:0x0052, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:32:0x007e, B:33:0x0081), top: B:47:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.protectipaddress.core.privacysettings.PrivacySettingsIpAddressProtectionRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.protectipaddress.plugins.core.ProtectipaddressCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57080SdX.A00;
                        if (i2 != i || (bool = AbstractC57080SdX.A01) == null) {
                            if (AbstractC57080SdX.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.protectipaddress.core.ProtectipaddressCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC57080SdX.A01 = true;
                                        AbstractC57080SdX.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC57080SdX.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        if (!AbstractC93764aE.A1G()) {
                            Context context = this.A01;
                            String str = this.A07;
                            AbstractC93764aE.A0j(1, fbUserSession, context, str);
                            PrivacySettingsIpAddressProtectionRow privacySettingsIpAddressProtectionRow = new PrivacySettingsIpAddressProtectionRow();
                            privacySettingsIpAddressProtectionRow.A01 = fbUserSession;
                            privacySettingsIpAddressProtectionRow.A00 = context;
                            privacySettingsIpAddressProtectionRow.A02 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = privacySettingsIpAddressProtectionRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A09 = obj;
                    }
                } catch (Exception e2) {
                    this.A09 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A09 != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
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
                this.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.protectipaddress.core.privacysettings.PrivacySettingsIpAddressProtectionRow", strA0h);
                try {
                    try {
                        PrivacySettingsIpAddressProtectionRow privacySettingsIpAddressProtectionRow = this.A08;
                        AbstractC272018e.A05(99787);
                        Context context = privacySettingsIpAddressProtectionRow.A00;
                        ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context), new DRS(privacySettingsIpAddressProtectionRow, 151), C18N.A0t(context, 2132030723), C18N.A0t(context, 2132030722), "ip_address_protection"), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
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
        C18N.A19();
        AbstractC56224RyX.A0v(this.A05);
    }

    @Override // p000X.EAS
    public void DHE() {
        C18N.A19();
        AbstractC56224RyX.A0w(this.A05);
    }
}

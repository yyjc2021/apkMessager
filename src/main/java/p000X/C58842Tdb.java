package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.privacycheckup.plugins.privacysection.impl.PrivacyCheckupSettingRow;
import com.facebook.orca.R$drawable.C01903;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58842Tdb implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public String A07;
    public PrivacyCheckupSettingRow A08;
    public Object A09;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0093, all -> 0x0099, TryCatch #1 {Exception -> 0x0093, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0055, B:22:0x0090, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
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
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.privacycheckup.privacysection.impl.PrivacyCheckupSettingRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.privacycheckup.plugins.privacysection.PrivacycheckupPrivacysectionKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58308T8v.A00 != i || (bool = AbstractC58308T8v.A01) == null) ? AbstractC58308T8v.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(68005);
                        if (C18N.A1X(C1CO.A08(), 36324428207969839L)) {
                            Context context = this.A01;
                            String str = this.A07;
                            InterfaceC36308HNj interfaceC36308HNj = this.A06;
                            LifecycleOwner lifecycleOwner = this.A02;
                            AbstractC165637oT.A11(1, context, str, interfaceC36308HNj);
                            C24750yX.A0G(lifecycleOwner, 5);
                            PrivacyCheckupSettingRow privacyCheckupSettingRow = new PrivacyCheckupSettingRow();
                            privacyCheckupSettingRow.A00 = context;
                            privacyCheckupSettingRow.A07 = str;
                            privacyCheckupSettingRow.A02 = fbUserSession;
                            privacyCheckupSettingRow.A06 = interfaceC36308HNj;
                            privacyCheckupSettingRow.A01 = lifecycleOwner;
                            privacyCheckupSettingRow.A05 = new C27637Cz4(fbUserSession, context);
                            privacyCheckupSettingRow.A04 = C273318u.A00(68005);
                            privacyCheckupSettingRow.A03 = C273318u.A00(82447);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = privacyCheckupSettingRow;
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

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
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
                c1ye.A04("messaging.privacycheckup.privacysection.impl.PrivacyCheckupSettingRow", strA0h);
                try {
                    try {
                        PrivacyCheckupSettingRow privacyCheckupSettingRow = this.A08;
                        C271918d c271918dA00 = C271918d.A00(99787);
                        Context context = privacyCheckupSettingRow.A00;
                        String strA0t = C18N.A0t(context, 2132027450);
                        String strA0t2 = C18N.A0t(context, 2132027448);
                        String strA0t3 = C18N.A0t(context, 2132027446);
                        int i3 = C01903.pb_j_qps_msgr_ac_shield_check_qp;
                        C273418w.A0G(privacyCheckupSettingRow.A04);
                        FbUserSession fbUserSession = privacyCheckupSettingRow.A02;
                        C27602CyP c27602CyP = null;
                        if (!C18N.A1X(C1CO.A0A(fbUserSession), 36324428208494131L) || !privacyCheckupSettingRow.A05.A02()) {
                            C273418w.A0G(privacyCheckupSettingRow.A04);
                            if (!C18N.A1X(C1CO.A08(), 36324428208756279L) || !((C27798D4t) C273418w.A0D(privacyCheckupSettingRow.A03)).A01(((FbUserSessionImpl) fbUserSession).A00)) {
                                c271918dA00.get();
                                C2N6.A07(strA0t3, "accessoryText");
                                CY7 cy7 = new CY7();
                                C2N6.A07(strA0t3, "accessoryText");
                                cy7.A01 = strA0t3;
                                cy7.A00 = i3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                SkO skOA00 = TRw.A00(context);
                                C58984TgD c58984TgD = new C58984TgD(privacyCheckupSettingRow, 3);
                                C24750yX.A0G(strA0t, 1);
                                c27602CyP = new C27602CyP(skOA00, cy7, new C58984TgD(c58984TgD, 2), strA0t2, strA0t, "privacy_checkups");
                            } else if (!privacyCheckupSettingRow.A05.A02()) {
                                strA0t = context.getString(2132027451);
                                strA0t2 = context.getString(2132027449);
                                strA0t3 = context.getString(2132027447);
                                i3 = C01903.pb_j_qps_msgr_ac_progress_ring_qp;
                                c271918dA00.get();
                                C2N6.A07(strA0t3, "accessoryText");
                                CY7 cy72 = new CY7();
                                C2N6.A07(strA0t3, "accessoryText");
                                cy72.A01 = strA0t3;
                                cy72.A00 = i3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                SkO skOA002 = TRw.A00(context);
                                C58984TgD c58984TgD2 = new C58984TgD(privacyCheckupSettingRow, 3);
                                C24750yX.A0G(strA0t, 1);
                                c27602CyP = new C27602CyP(skOA002, cy72, new C58984TgD(c58984TgD2, 2), strA0t2, strA0t, "privacy_checkups");
                            }
                        }
                        ECI.A1E(c0Kf, c27602CyP, arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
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
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "subscribe");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.privacycheckup.privacysection.impl.PrivacyCheckupSettingRow", "subscribe");
                try {
                    try {
                        PrivacyCheckupSettingRow privacyCheckupSettingRow = this.A08;
                        AbstractC42681u7.A02(null, null, new C22589Ao8(privacyCheckupSettingRow, null, 35), AbstractC43061un.A00(privacyCheckupSettingRow.A01, AbstractC43031uk.A00()), 3);
                        privacyCheckupSettingRow.A05.A01();
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.EAS
    public void DHE() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "unsubscribe");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.privacycheckup.privacysection.impl.PrivacyCheckupSettingRow", "unsubscribe");
                try {
                    try {
                        this.A08.A05.A00();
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

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.expression.effect.flm.plugins.privacysettings.PrivacySettingFlmConsent;
import com.facebook.expression.effect.flm.setting.activity.FlmConsentSettingActivity;
import com.facebook.messaging.dma.p041ui.DmaFacebookConsentSettingActivity;
import com.facebook.messaging.dma.p041ui.DmaGamingConsentSettingActivity;
import com.facebook.messaging.dma.p041ui.MsplitConsentSettingsActivity;
import com.facebook.messaging.dma.plugins.dmafacebookconsent.impl.DmaFacebookConsentPrivacyControlSettingsRow;
import com.facebook.messaging.dma.plugins.dmagamingconsent.impl.DmaGamingConsentPrivacyControlSettingsRow;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58849Tdi implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public PrivacySettingFlmConsent A07;
    public DmaFacebookConsentPrivacyControlSettingsRow A08;
    public DmaGamingConsentPrivacyControlSettingsRow A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;

    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("expression.effect.flm.privacysettings.PrivacySettingFlmConsent");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.expression.effect.flm.plugins.FlmPrivacySettingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57062SdF.A00;
                        if (i2 != i || (bool = AbstractC57062SdF.A01) == null) {
                            if (AbstractC57062SdF.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("expression.effect.flm.FlmPrivacySettingKillSwitch");
                                try {
                                    try {
                                        AbstractC57062SdF.A01 = Boolean.valueOf(C18N.A1V(C1DO.A0A, C1CO.A08(), 36318187620415023L));
                                        AbstractC57062SdF.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57062SdF.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        LifecycleOwner lifecycleOwner = this.A02;
                        InterfaceC36308HNj interfaceC36308HNj = this.A06;
                        C18Q.A0J(1, fbUserSession, context, lifecycleOwner, interfaceC36308HNj);
                        PrivacySettingFlmConsent privacySettingFlmConsent = new PrivacySettingFlmConsent();
                        privacySettingFlmConsent.A02 = fbUserSession;
                        privacySettingFlmConsent.A00 = context;
                        privacySettingFlmConsent.A01 = lifecycleOwner;
                        privacySettingFlmConsent.A03 = interfaceC36308HNj;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A07 = privacySettingFlmConsent;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0A = obj;
                } catch (Exception e2) {
                    this.A0A = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.dma.dmafacebookconsent.impl.DmaFacebookConsentPrivacyControlSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.dma.plugins.dmafacebookconsent.DmaDmafacebookconsentKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57066SdJ.A00;
                        if (i2 != i || (bool = AbstractC57066SdJ.A01) == null) {
                            if (AbstractC57066SdJ.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.dma.dmafacebookconsent.DmaDmafacebookconsentKillSwitch");
                                try {
                                    try {
                                        AbstractC57066SdJ.A01 = true;
                                        AbstractC57066SdJ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57066SdJ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        InterfaceC36308HNj interfaceC36308HNj = this.A06;
                        AbstractC93764aE.A0j(1, fbUserSession, context, interfaceC36308HNj);
                        DmaFacebookConsentPrivacyControlSettingsRow dmaFacebookConsentPrivacyControlSettingsRow = new DmaFacebookConsentPrivacyControlSettingsRow();
                        dmaFacebookConsentPrivacyControlSettingsRow.A01 = fbUserSession;
                        dmaFacebookConsentPrivacyControlSettingsRow.A00 = context;
                        dmaFacebookConsentPrivacyControlSettingsRow.A04 = interfaceC36308HNj;
                        dmaFacebookConsentPrivacyControlSettingsRow.A03 = C273318u.A00(99787);
                        dmaFacebookConsentPrivacyControlSettingsRow.A02 = C273518x.A00(16424);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A08 = dmaFacebookConsentPrivacyControlSettingsRow;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0B = obj;
                } catch (Exception e2) {
                    this.A0B = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[Catch: Exception -> 0x008e, all -> 0x0094, TryCatch #0 {Exception -> 0x008e, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x0064, B:27:0x007d, B:29:0x0084, B:28:0x0082, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:33:0x008a, B:34:0x008d), top: B:46:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.dma.dmagamingconsent.impl.DmaGamingConsentPrivacyControlSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.dma.plugins.dmagamingconsent.DmaDmagamingconsentKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57067SdK.A00;
                        if (i2 != i || (bool = AbstractC57067SdK.A01) == null) {
                            if (AbstractC57067SdK.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.dma.dmagamingconsent.DmaDmagamingconsentKillSwitch");
                                try {
                                    try {
                                        AbstractC57067SdK.A01 = true;
                                        AbstractC57067SdK.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57067SdK.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        if (C18N.A1X(C1CO.A0B(fbUserSession, 1), 36313544765742400L)) {
                            C24750yX.A0G(context, 2);
                            DmaGamingConsentPrivacyControlSettingsRow dmaGamingConsentPrivacyControlSettingsRow = new DmaGamingConsentPrivacyControlSettingsRow();
                            dmaGamingConsentPrivacyControlSettingsRow.A01 = fbUserSession;
                            dmaGamingConsentPrivacyControlSettingsRow.A00 = context;
                            dmaGamingConsentPrivacyControlSettingsRow.A02 = C273318u.A00(99787);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A09 = dmaGamingConsentPrivacyControlSettingsRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0C = obj;
                    }
                } catch (Exception e2) {
                    this.A0C = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    @Override // p000X.EAS
    public List ALS(C0Kf c0Kf) {
        C27602CyP c27602CyPA00;
        Resources resources;
        int i;
        String string;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        String strA0h = AbstractC56224RyX.A0h(c1ye);
        try {
            int i2 = this.A00;
            int i3 = i2;
            if (i2 == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                int i4 = A1N;
                if (A01()) {
                    i4 = A1N + 1;
                }
                int i5 = i4;
                if (A02()) {
                    i5 = i4 + 1;
                }
                this.A00 = i5;
                i3 = i5;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i3);
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("expression.effect.flm.privacysettings.PrivacySettingFlmConsent", strA0h);
                    try {
                        PrivacySettingFlmConsent privacySettingFlmConsent = this.A07;
                        TriState triState = (TriState) ((LiveData) ((C41753Jmy) AbstractC272018e.A05(114839)).A00.getValue()).getValue();
                        int iOrdinal = triState != null ? triState.ordinal() : -1;
                        if (iOrdinal == 0) {
                            resources = privacySettingFlmConsent.A00.getResources();
                            i = 2132022811;
                        } else if (iOrdinal != 1) {
                            string = "";
                            C24750yX.A0F(string);
                            Context context = privacySettingFlmConsent.A00;
                            String string2 = context.getResources().getString(2132022809, string);
                            C24750yX.A0C(string2);
                            C273418w c273418wA00 = C273518x.A00(3);
                            Intent intent = new Intent(context, (Class<?>) FlmConsentSettingActivity.class);
                            String string3 = context.getResources().getString(2132022810);
                            C2N6.A07(string3, "title");
                            ECI.A1E(c0Kf, new C27602CyP(TRw.A00(context), null, new DRI(0, intent, triState, privacySettingFlmConsent, c273418wA00), string2, string3, "face_hand_effects"), arrayListA0u);
                            C18P.A18(c1ye);
                        } else {
                            resources = privacySettingFlmConsent.A00.getResources();
                            i = 2132022812;
                        }
                        string = resources.getString(i);
                        C24750yX.A0F(string);
                        Context context2 = privacySettingFlmConsent.A00;
                        String string22 = context2.getResources().getString(2132022809, string);
                        C24750yX.A0C(string22);
                        C273418w c273418wA002 = C273518x.A00(3);
                        Intent intent2 = new Intent(context2, (Class<?>) FlmConsentSettingActivity.class);
                        String string32 = context2.getResources().getString(2132022810);
                        C2N6.A07(string32, "title");
                        ECI.A1E(c0Kf, new C27602CyP(TRw.A00(context2), null, new DRI(0, intent2, triState, privacySettingFlmConsent, c273418wA002), string22, string32, "face_hand_effects"), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.dma.dmafacebookconsent.impl.DmaFacebookConsentPrivacyControlSettingsRow", strA0h);
                    DmaFacebookConsentPrivacyControlSettingsRow dmaFacebookConsentPrivacyControlSettingsRow = this.A08;
                    Class cls = DmaFacebookConsentSettingActivity.class;
                    if (AbstractC93764aE.A1G()) {
                        cls = MsplitConsentSettingsActivity.class;
                    } else {
                        if (!dmaFacebookConsentPrivacyControlSettingsRow.A05) {
                            c27602CyPA00 = null;
                        }
                        ECI.A1E(c0Kf, c27602CyPA00, arrayListA0u);
                    }
                    C273418w c273418wA003 = C273518x.A00(3);
                    Context context3 = dmaFacebookConsentPrivacyControlSettingsRow.A00;
                    Intent intent3 = new Intent(context3, (Class<?>) cls);
                    C273418w.A0G(dmaFacebookConsentPrivacyControlSettingsRow.A03);
                    c27602CyPA00 = C34350GJk.A00(TRw.A00(context3), new DRR(intent3, c273418wA003, 13), C18N.A0t(context3, 2132021783), context3.getString(2132021782), "dma_facebook_consent");
                    ECI.A1E(c0Kf, c27602CyPA00, arrayListA0u);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.dma.dmagamingconsent.impl.DmaGamingConsentPrivacyControlSettingsRow", strA0h);
                    DmaGamingConsentPrivacyControlSettingsRow dmaGamingConsentPrivacyControlSettingsRow = this.A09;
                    C273418w c273418wA004 = C273518x.A00(3);
                    Context context4 = dmaGamingConsentPrivacyControlSettingsRow.A00;
                    Intent intent4 = new Intent(context4, (Class<?>) DmaGamingConsentSettingActivity.class);
                    C273418w.A0G(dmaGamingConsentPrivacyControlSettingsRow.A02);
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context4), new DRR(intent4, c273418wA004, 14), C18N.A0t(context4, 2132021790), context4.getString(2132021789), "dma_gaming_consent"), arrayListA0u);
                    C18P.A18(c1ye);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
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
                c1ye.A04("expression.effect.flm.privacysettings.PrivacySettingFlmConsent", "subscribe");
                try {
                    try {
                        PrivacySettingFlmConsent privacySettingFlmConsent = this.A07;
                        LiveData liveData = (LiveData) ((C41753Jmy) AbstractC272018e.A05(114839)).A00.getValue();
                        LifecycleOwner lifecycleOwner = privacySettingFlmConsent.A01;
                        liveData.observe(lifecycleOwner, new HUD(new C43769Kkr(privacySettingFlmConsent, 41), 4));
                        lifecycleOwner.getLifecycle().addObserver(new LE5(privacySettingFlmConsent, 2));
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.dma.dmafacebookconsent.impl.DmaFacebookConsentPrivacyControlSettingsRow", "subscribe");
                DmaFacebookConsentPrivacyControlSettingsRow dmaFacebookConsentPrivacyControlSettingsRow = this.A08;
                C19p c19p = (C19p) C272118f.A01(66011);
                Object obj = dmaFacebookConsentPrivacyControlSettingsRow.A00;
                C24750yX.A0K(obj, C18M.A00(2));
                FbUserSession fbUserSessionA03 = c19p.A03((Activity) obj);
                C24750yX.A0K(obj, AbstractC165597oP.A00(101));
                AbstractC42681u7.A02(null, null, new C29046Dm8(fbUserSessionA03, dmaFacebookConsentPrivacyControlSettingsRow, null, 31), AbstractC43061un.A00((LifecycleOwner) obj, AbstractC43031uk.A01()), 3);
                C18P.A18(c1ye);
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

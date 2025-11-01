package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow;
import com.facebook.messaging.integrity.supportinbox.p051ui.list.MessengerSupportInboxListActivity;
import com.facebook.messaging.integrity.supportinbox.plugins.mesettings.privacysetting.PrivacySettingSupportInbox;
import com.facebook.messaging.wellbeing.ondevicenudity.plugins.settings.ondevicenudityprivacysettings.OnDeviceNudityPrivacySettings;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58850Tdj implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public HideContactPrivacyControlSettingsRow A07;
    public PrivacySettingSupportInbox A08;
    public OnDeviceNudityPrivacySettings A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0051, all -> 0x0057, TryCatch #1 {Exception -> 0x0051, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0042, B:22:0x004e, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.graph.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.usercontrols.hidecontact.GraphUsercontrolsHidecontactKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58304T8r.A00 != i || (bool = AbstractC58304T8r.A01) == null) ? AbstractC58304T8r.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (SpZ.A00(fbUserSession)) {
                            this.A07 = AbstractC33094Fjq.A00(this.A01, this.A02, fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0A = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.integrity.supportinbox.mesettings.privacysetting.PrivacySettingSupportInbox");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.integrity.supportinbox.plugins.mesettings.SupportInboxSettingsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57076SdT.A00;
                        if (i2 != i || (bool = AbstractC57076SdT.A01) == null) {
                            if (AbstractC57076SdT.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.integrity.supportinbox.mesettings.SupportInboxSettingsKillSwitch");
                                try {
                                    try {
                                        FbUserSession fbUserSessionA02 = C1BN.A02();
                                        C33793Fvo c33793Fvo = (C33793Fvo) AbstractC272018e.A05(100079);
                                        C24750yX.A0G(fbUserSessionA02, 0);
                                        if (((C34331dm) C273418w.A0D(c33793Fvo.A00)).A03(fbUserSessionA02, 10)) {
                                            boolean z = C18N.A1X(C1CO.A08(), 36313372962200684L);
                                            AbstractC57076SdT.A01 = Boolean.valueOf(z);
                                            AbstractC57076SdT.A00 = i;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57076SdT.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue && (!C18P.A1O())) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0H(context, 1, fbUserSession);
                        PrivacySettingSupportInbox privacySettingSupportInbox = new PrivacySettingSupportInbox();
                        privacySettingSupportInbox.A00 = context;
                        privacySettingSupportInbox.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A08 = privacySettingSupportInbox;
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

    private boolean A02() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.wellbeing.ondevicenudity.settings.ondevicenudityprivacysettings.OnDeviceNudityPrivacySettings");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.ondevicenudity.plugins.settings.OnDeviceNudityKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57085Sdc.A00;
                        if (i2 != i || (bool = AbstractC57085Sdc.A01) == null) {
                            if (AbstractC57085Sdc.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.ondevicenudity.settings.OnDeviceNudityKillSwitch");
                                try {
                                    try {
                                        AbstractC272018e.A05(68356);
                                        AbstractC57085Sdc.A01 = C18P.A0b(C1CO.A05(C18P.A0K()), 72342809931228328L);
                                        AbstractC57085Sdc.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC57085Sdc.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A01;
                        C24750yX.A0G(context, 1);
                        OnDeviceNudityPrivacySettings onDeviceNudityPrivacySettings = new OnDeviceNudityPrivacySettings();
                        onDeviceNudityPrivacySettings.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A09 = onDeviceNudityPrivacySettings;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0C = obj;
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

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // p000X.EAS
    public List ALS(C0Kf c0Kf) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        String strA0h = AbstractC56224RyX.A0h(c1ye);
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                int i3 = A1N;
                if (A00()) {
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
            try {
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.integrity.supportinbox.mesettings.privacysetting.PrivacySettingSupportInbox", strA0h);
                    try {
                        PrivacySettingSupportInbox privacySettingSupportInbox = this.A08;
                        AbstractC272018e.A05(100078);
                        C34350GJk c34350GJk = (C34350GJk) AbstractC272018e.A05(99787);
                        C272118f.A01(67132);
                        FbUserSession fbUserSession = privacySettingSupportInbox.A01;
                        Context context = privacySettingSupportInbox.A00;
                        String strA0t = C18N.A0t(context, 2132030738);
                        String string = context.getResources().getString(C18N.A1X(C1CO.A0A(fbUserSession), 36314876202132404L) ? 2132030983 : 2132030982);
                        SkO skOA00 = TRw.A00(context);
                        Intent intent = new Intent(context, (Class<?>) MessengerSupportInboxListActivity.class);
                        intent.putExtra(C18M.A00(115), "PrivacySettings");
                        ECI.A1E(c0Kf, c34350GJk.A01(intent, skOA00, null, strA0t, string, "reported_chats"), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow", strA0h);
                    ECI.A1E(c0Kf, this.A07.A00(), arrayListA0u);
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.ondevicenudity.settings.ondevicenudityprivacysettings.OnDeviceNudityPrivacySettings", strA0h);
                    OnDeviceNudityPrivacySettings onDeviceNudityPrivacySettings = this.A09;
                    AbstractC272018e.A05(99787);
                    Context context2 = onDeviceNudityPrivacySettings.A00;
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context2), DRQ.A00, C18N.A0t(context2, 2132032943), C18N.A0t(context2, 2132032941), "nudity_protection"), arrayListA0u);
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
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "logRowImpression");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow", "logRowImpression");
                try {
                    try {
                        this.A07.A01();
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

package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.plugins.settings.mesetting.uprankenabled.UprankEnabledAccountSwitchSetting;
import com.facebook.messaging.nativepagereply.plugins.mesettings.accountrow.AccountsSectionAccountRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gea, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34743Gea implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public C1YE A06;
    public InterfaceC36308HNj A07;
    public UprankEnabledAccountSwitchSetting A08;
    public AccountsSectionAccountRow A09;
    public Object A0A;
    public Object A0B;

    /* JADX WARN: Removed duplicated region for block: B:30:0x007d A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #0 {Exception -> 0x0087, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:20:0x0046, B:24:0x0054, B:26:0x005a, B:31:0x0080, B:32:0x0084, B:29:0x007c, B:30:0x007d, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:44:0x0012, outer: #2 }] */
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
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.accountswitch.settings.mesetting.uprankenabled.UprankEnabledAccountSwitchSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.accountswitch.plugins.settings.AccountswitchSettingsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33561Frf.A00 != i || (bool = AbstractC33561Frf.A01) == null) ? AbstractC33561Frf.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && C18P.A1P(82118)) {
                        Object objA01 = C272118f.A01(66068);
                        if (((C2AO) objA01).A09()) {
                            if (objA01 == null) {
                                C272118f.A01(66068);
                            }
                            if (!C2AO.A03()) {
                                InterfaceC36308HNj interfaceC36308HNj = this.A07;
                                FbUserSession fbUserSession = this.A03;
                                C24750yX.A0H(interfaceC36308HNj, 1, fbUserSession);
                                UprankEnabledAccountSwitchSetting uprankEnabledAccountSwitchSetting = new UprankEnabledAccountSwitchSetting();
                                uprankEnabledAccountSwitchSetting.A02 = interfaceC36308HNj;
                                uprankEnabledAccountSwitchSetting.A00 = fbUserSession;
                                ECG.A19(147636);
                                uprankEnabledAccountSwitchSetting.A01 = new GKJ(fbUserSession, interfaceC36308HNj);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A08 = uprankEnabledAccountSwitchSetting;
                                obj = C1Y5.A02;
                            }
                            this.A0A = obj;
                        }
                    } else {
                        obj = C1Y5.A03;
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

    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.nativepagereply.mesettings.accountrow.AccountsSectionAccountRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.mesettings.MeSettingsAccountsSectionKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32603FRb.A00;
                        if (i2 != i || (bool = AbstractC32603FRb.A01) == null) {
                            if (AbstractC32603FRb.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.nativepagereply.mesettings.MeSettingsAccountsSectionKillSwitch");
                                try {
                                    try {
                                        C272118f.A01(66068);
                                        AbstractC32603FRb.A01 = Boolean.valueOf(C2AO.A03());
                                        AbstractC32603FRb.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC32603FRb.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A00;
                        C24750yX.A0H(fbUserSession, 1, context);
                        AccountsSectionAccountRow accountsSectionAccountRow = new AccountsSectionAccountRow();
                        accountsSectionAccountRow.A00 = fbUserSession;
                        accountsSectionAccountRow.A09 = C273318u.A00(100693);
                        accountsSectionAccountRow.A06 = C273518x.A00(98432);
                        accountsSectionAccountRow.A08 = C273518x.A00(66068);
                        accountsSectionAccountRow.A05 = C273318u.A00(100085);
                        accountsSectionAccountRow.A03 = C18N.A0L();
                        accountsSectionAccountRow.A02 = C273518x.A00(101384);
                        accountsSectionAccountRow.A04 = C273318u.A01(context, 98801);
                        accountsSectionAccountRow.A0A = C273318u.A00(101291);
                        accountsSectionAccountRow.A01 = C273318u.A00(101232);
                        accountsSectionAccountRow.A07 = C273318u.A00(66038);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A09 = accountsSectionAccountRow;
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

    @Override // p000X.HQR
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        String strA1F = ECF.A1F(c1ye);
        try {
            if (!str.equals("AccountSwitchSetting") || !A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.accountswitch.settings.mesetting.uprankenabled.UprankEnabledAccountSwitchSetting", strA1F);
            try {
                try {
                    UprankEnabledAccountSwitchSetting uprankEnabledAccountSwitchSetting = this.A08;
                    Context context = this.A00;
                    C24750yX.A0I(migColorScheme, context);
                    return uprankEnabledAccountSwitchSetting.A01.A00(context, uprankEnabledAccountSwitchSetting.A00, migColorScheme);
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
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "createSettingsRowItems");
        try {
            if (!str.equals("AccountRows") || !A01()) {
                return null;
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.mesettings.accountrow.AccountsSectionAccountRow", "createSettingsRowItems");
                try {
                    AccountsSectionAccountRow accountsSectionAccountRow = this.A09;
                    Context context = this.A00;
                    InterfaceC36308HNj interfaceC36308HNj = this.A07;
                    C0X0 c0x0 = this.A01;
                    FbUserSession fbUserSession = this.A03;
                    C24750yX.A0G(context, 0);
                    AbstractC22363AkO.A1U(migColorScheme, interfaceC36308HNj, c0x0, fbUserSession);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    long jB2j = ((InterfaceC36412HRm) C273418w.A0D(accountsSectionAccountRow.A06)).B2j();
                    C273418w.A0G(accountsSectionAccountRow.A08);
                    C1BN.A09();
                    if (jB2j <= C18N.A0A(C1DO.A07, C1CO.A08(), 36592262374818450L)) {
                        if (accountsSectionAccountRow.A0B == null) {
                            C273418w.A0G(accountsSectionAccountRow.A0A);
                            accountsSectionAccountRow.A0B = GEO.A00(context, c0x0, fbUserSession);
                            C48c c48cA0A = C273418w.A0A(accountsSectionAccountRow.A03);
                            c48cA0A.CkF(C30721Ph.A02, EEG.A0Q.sourceName);
                            c48cA0A.commit();
                            C34425GQr c34425GQr = accountsSectionAccountRow.A0B;
                            C24750yX.A0F(c34425GQr);
                            c34425GQr.A06(fbUserSession);
                            ((InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O)).D0g(new C34977GiV(interfaceC36308HNj));
                            C273418w.A0G(c34425GQr.A0Y);
                            C34681GdZ c34681GdZA00 = GEP.A00(c34425GQr.A00, fbUserSession, c34425GQr.A0g);
                            if (!c34425GQr.A0l) {
                                c34425GQr.A0l = true;
                                c34681GdZA00.A02(fbUserSession);
                            }
                            if (!c34425GQr.A0j) {
                                c34425GQr.A0j = true;
                                C24750yX.A0G(fbUserSession, 0);
                                C273418w.A0E(c34681GdZA00.A04).execute(new RunnableC36058HDa(fbUserSession, c34681GdZA00, ED8.A00(c34681GdZA00, fbUserSession, 5)));
                            }
                            C4GU c35696Gyu = c34425GQr.A0h;
                            if (c35696Gyu == null) {
                                c35696Gyu = new C35696Gyu(interfaceC36308HNj, c34425GQr, 1);
                                c34425GQr.A0h = c35696Gyu;
                            }
                            c34425GQr.A0C(c35696Gyu);
                        }
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        List listAX6 = ((InterfaceC36412HRm) C273418w.A0D(accountsSectionAccountRow.A06)).AX6();
                        HashMap mapA04 = ((C34414GQf) C273418w.A0D(accountsSectionAccountRow.A09)).A04(listAX6);
                        C273418w.A0G(accountsSectionAccountRow.A09);
                        ArrayList arrayListA0v = AnonymousClass001.A0v(listAX6);
                        C0VB.A02(arrayListA0v, new C22903Atb(mapA04, fbUserSession, 2));
                        Iterator it = arrayListA0v.iterator();
                        while (it.hasNext()) {
                            MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) it.next();
                            GRY gryA00 = GRY.A00();
                            AbstractC22360AkL.A1B(accountsSectionAccountRow.A09, messengerAccountInfo);
                            String str2 = messengerAccountInfo.A0A;
                            if (str2 == null) {
                                throw AnonymousClass001.A0P("User id can not be null");
                            }
                            String str3 = messengerAccountInfo.A05;
                            if (str3 != null && str3.length() != 0) {
                                str2 = str3;
                            }
                            gryA00.A02(str2);
                            gryA00.A07 = ((C34414GQf) C273418w.A0D(accountsSectionAccountRow.A09)).A03(context, fbUserSession, messengerAccountInfo, mapA04);
                            gryA00.A03 = ((C34414GQf) C273418w.A0D(accountsSectionAccountRow.A09)).A02(context, fbUserSession, messengerAccountInfo, migColorScheme, mapA04);
                            C273418w.A0G(accountsSectionAccountRow.A09);
                            AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                            anonymousClass572.A03(C34414GQf.A00(fbUserSession, messengerAccountInfo));
                            anonymousClass572.A02(migColorScheme);
                            C2N6.A06(AbstractC53282Ze.A06);
                            anonymousClass572.A01(new C53292Zf(3.0f, 3.0f, 6.0f, 28.0f, 2.0f, 9, 32, 12, 16, 32));
                            gryA00.A01 = anonymousClass572.A00();
                            builderA0x2.add((Object) GLA.A00(gryA00, new Gv3(11, messengerAccountInfo, fbUserSession, accountsSectionAccountRow)));
                        }
                        C273418w.A0G(accountsSectionAccountRow.A01);
                        if (C18P.A1P(82118)) {
                            builderA0x2.add((Object) ((GKQ) C273418w.A0D(accountsSectionAccountRow.A01)).A01(context, fbUserSession, migColorScheme));
                        }
                        builderA0x.addAll(C1C4.A01(builderA0x2));
                    } else {
                        C273418w.A0G(accountsSectionAccountRow.A01);
                        if (C18P.A1P(82118)) {
                            GKQ gkq = (GKQ) C273418w.A0D(accountsSectionAccountRow.A01);
                            if (gkq.A00 == null) {
                                C35695Gyt c35695Gyt = new C35695Gyt(interfaceC36308HNj, 2);
                                gkq.A00 = c35695Gyt;
                                C0M4 c0m4 = gkq.A01.A00;
                                C18N.A0R(c0m4).CmZ(c35695Gyt, C30721Ph.A0H);
                                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                                C28051Cd c28051Cd = C23A.A0R;
                                C24750yX.A0D(c28051Cd);
                                fbSharedPreferencesA0R.CmZ(c35695Gyt, c28051Cd);
                            }
                            builderA0x.add((Object) ((GKQ) C273418w.A0D(accountsSectionAccountRow.A01)).A01(context, fbUserSession, migColorScheme));
                        }
                    }
                    if (((FgK) C273418w.A0D(accountsSectionAccountRow.A04)).A01(context, fbUserSession)) {
                        builderA0x.add((Object) ((FgK) C273418w.A0D(accountsSectionAccountRow.A04)).A00(context, fbUserSession));
                    }
                    return C1C4.A01(builderA0x);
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
    public void dispose() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "dispose");
        try {
            try {
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.mesettings.accountrow.AccountsSectionAccountRow", "dispose");
                    try {
                        AccountsSectionAccountRow accountsSectionAccountRow = this.A09;
                        GKQ gkq = (GKQ) C273418w.A0D(accountsSectionAccountRow.A01);
                        C4GU c4gu = gkq.A00;
                        if (c4gu != null) {
                            C0M4 c0m4 = gkq.A01.A00;
                            C18N.A0R(c0m4).DH3(c4gu, C30721Ph.A0H);
                            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                            C28051Cd c28051Cd = C23A.A0R;
                            C24750yX.A0D(c28051Cd);
                            fbSharedPreferencesA0R.DH3(c4gu, c28051Cd);
                            gkq.A00 = null;
                        }
                        C34425GQr c34425GQr = accountsSectionAccountRow.A0B;
                        if (c34425GQr != null) {
                            c34425GQr.A0B(c34425GQr.A0h);
                            ((InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O)).D0g(null);
                        }
                        accountsSectionAccountRow.A0B = null;
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.accountswitch.settings.mesetting.uprankenabled.UprankEnabledAccountSwitchSetting", "dispose");
                    GKJ gkj = this.A08.A01;
                    ((C32149Ezp) C273418w.A0D(gkj.A01)).A03(gkj.A00, gkj.A04);
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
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
                c1ye.A04("messaging.accountswitch.settings.mesetting.uprankenabled.UprankEnabledAccountSwitchSetting", "init");
                try {
                    try {
                        GKJ gkj = this.A08.A01;
                        ((C32149Ezp) C273418w.A0D(gkj.A01)).A04(gkj.A00, gkj.A04);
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

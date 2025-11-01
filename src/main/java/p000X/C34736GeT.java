package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.familycenter.plugins.settings.impl.FamilyCenterSetting;
import com.facebook.messaging.wellbeing.nido.plugins.settings.mesettings.TeenSafetySettingsSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34736GeT implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public FamilyCenterSetting A06;
    public C1YE A07;
    public InterfaceC36308HNj A08;
    public TeenSafetySettingsSetting A09;
    public Object A0A;
    public Object A0B;

    /* JADX WARN: Removed duplicated region for block: B:89:0x0199 A[Catch: Exception -> 0x01aa, all -> 0x01b0, TRY_ENTER, TryCatch #4 {Exception -> 0x01aa, blocks: (B:67:0x012d, B:69:0x0131, B:71:0x0137, B:85:0x016c, B:87:0x018a, B:90:0x019c, B:91:0x01a0, B:89:0x0199, B:72:0x013c, B:74:0x0142, B:76:0x0146, B:77:0x014b, B:83:0x0164, B:80:0x0151, B:82:0x0161, B:95:0x01a6, B:96:0x01a9), top: B:127:0x012d, outer: #0 }] */
    @Override // p000X.HQR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        boolean zA0F;
        int i;
        GLA glaA00;
        long j2;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA1F = ECF.A1F(c1ye);
        try {
            try {
                try {
                    if (str.equals("FamilyCenter")) {
                        if (this.A0A == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = this.A07;
                            c1ye.A02("messaging.familycenter.settings.impl.FamilyCenterSetting");
                            try {
                                try {
                                    C4H2 c4h2 = this.A04;
                                    if (c4h2 == null || (boolBZU2 = c4h2.BZU("com.facebook.messaging.familycenter.plugins.settings.FamilycenterSettingsKillSwitch")) == null) {
                                        int i2 = C1Y5.A00;
                                        int i3 = FRN.A00;
                                        if (i3 != i2 || (bool2 = FRN.A01) == null) {
                                            if (FRN.A01 == null || i3 != i2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A03("messaging.familycenter.settings.FamilycenterSettingsKillSwitch");
                                                try {
                                                    try {
                                                        FRN.A01 = true;
                                                        FRN.A00 = i2;
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                            zBooleanValue2 = FRN.A01.booleanValue();
                                        } else {
                                            zBooleanValue2 = bool2.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU2.booleanValue();
                                    }
                                    if (zBooleanValue2) {
                                        FbUserSession fbUserSession = this.A03;
                                        C24750yX.A0G(fbUserSession, 0);
                                        C28061Ce c28061CeA0N = AbstractC93744aC.A0N(C28061Ce.A01, AbstractC28041Cc.A0A, "is_nido_user", ((FbUserSessionImpl) fbUserSession).A02);
                                        if (ECI.A0L().A03(fbUserSession, 82)) {
                                            try {
                                                if (!((FbSharedPreferences) C272118f.A01(65663)).Ac7(c28061CeA0N, false) && (!AbstractC93764aE.A1G() || C18N.A1X(C1CO.A03(), 72342986024822149L))) {
                                                    Context context = this.A00;
                                                    C24750yX.A0G(context, 1);
                                                    FamilyCenterSetting familyCenterSetting = new FamilyCenterSetting();
                                                    familyCenterSetting.A00 = context;
                                                    familyCenterSetting.A01 = fbUserSession;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A06 = familyCenterSetting;
                                                    obj2 = C1Y5.A02;
                                                }
                                                this.A0A = obj2;
                                                C18P.A17(c1ye);
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    }
                                    obj2 = C1Y5.A03;
                                    this.A0A = obj2;
                                    C18P.A17(c1ye);
                                } catch (Exception e2) {
                                    this.A0A = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (this.A0A != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.familycenter.settings.impl.FamilyCenterSetting", strA1F);
                            FamilyCenterSetting familyCenterSetting2 = this.A06;
                            String strA0t = C18N.A0t(familyCenterSetting2.A00, 2132022520);
                            GRY gryA00 = GRY.A00();
                            gryA00.A02(strA0t);
                            gryA00.A00 = EnumC34131dQ.A3H;
                            glaA00 = Gv5.A02(gryA00, familyCenterSetting2, 25);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA00;
                    }
                    if (str.equals("TeenSafetySettings")) {
                        if (this.A0B == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = this.A07;
                            c1ye.A02("messaging.wellbeing.nido.settings.mesettings.TeenSafetySettingsSetting");
                            try {
                                try {
                                    C4H2 c4h22 = this.A04;
                                    if (c4h22 == null || (boolBZU = c4h22.BZU("com.facebook.messaging.wellbeing.nido.plugins.settings.WellbeingNidoSettingsKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        int i5 = FS2.A00;
                                        if (i5 != i4 || (bool = FS2.A01) == null) {
                                            if (FS2.A01 == null || i5 != i4) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A03("messaging.wellbeing.nido.settings.WellbeingNidoSettingsKillSwitch");
                                                try {
                                                    try {
                                                        FS2.A01 = true;
                                                        FS2.A00 = i4;
                                                    } catch (Exception e3) {
                                                        throw e3;
                                                    }
                                                } finally {
                                                    c1ye.A01();
                                                }
                                            }
                                            zBooleanValue = FS2.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        FbUserSession fbUserSession2 = this.A03;
                                        C24750yX.A0G(fbUserSession2, 0);
                                        if (C18P.A0W().Ac7(AbstractC93744aC.A0N(C28061Ce.A01, AbstractC28041Cc.A0A, "is_nido_user", ((FbUserSessionImpl) fbUserSession2).A02), false)) {
                                            Context context2 = this.A00;
                                            C24750yX.A0G(context2, 1);
                                            TeenSafetySettingsSetting teenSafetySettingsSetting = new TeenSafetySettingsSetting();
                                            teenSafetySettingsSetting.A00 = context2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A09 = teenSafetySettingsSetting;
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0B = obj;
                                        C18P.A17(c1ye);
                                    }
                                    return glaA00;
                                } catch (Exception e4) {
                                    this.A0B = C1Y5.A03;
                                    throw e4;
                                }
                            } finally {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (this.A0B != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.nido.settings.mesettings.TeenSafetySettingsSetting", strA1F);
                            TeenSafetySettingsSetting teenSafetySettingsSetting2 = this.A09;
                            Context context3 = teenSafetySettingsSetting2.A00;
                            HXU.A00(context3);
                            HYA hyaA00 = AbstractC40364JBh.A00(context3, null, true);
                            GRY gryA002 = GRY.A00();
                            GRY.A01(context3, gryA002, 2132033902);
                            gryA002.A00 = EnumC34131dQ.A02;
                            glaA00 = GLA.A00(gryA002, new Gv2(hyaA00, teenSafetySettingsSetting2, 28));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            return glaA00;
                        }
                    }
                    return null;
                } catch (Exception e5) {
                    throw e5;
                }
            } catch (Throwable th4) {
                th = th4;
                if (!zA0F) {
                    throw th;
                }
                i = 820237276;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        return ECJ.A0X(this.A07);
    }

    @Override // p000X.HQR
    public void dispose() {
        C18N.A19();
        ECI.A1R(this.A07);
    }

    @Override // p000X.HQR
    public void init() {
        C18N.A19();
        ECI.A1Q(this.A07);
    }
}

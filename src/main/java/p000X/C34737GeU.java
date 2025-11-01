package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.internalsetting.plugins.mesettings.internalsetting.InternalSettingImplementation;
import com.facebook.messaging.whitehat.plugins.core.mesetting.WhitehatSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34737GeU implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public InternalSettingImplementation A06;
    public C1YE A07;
    public InterfaceC36308HNj A08;
    public WhitehatSetting A09;
    public Object A0A;
    public Object A0B;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.4Io, java.lang.Object] */
    @Override // p000X.HQR
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        int i;
        C1YE c1yeA08;
        boolean zA0F;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        GLA glaA02;
        long j2;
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
                    if (str.equals("WhitehatSetting")) {
                        if (this.A0B == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1yeA08 = this.A07;
                            c1yeA08.A02("messaging.whitehat.core.mesetting.WhitehatSetting");
                            try {
                                try {
                                    C4H2 c4h2 = this.A04;
                                    if (c4h2 == null || (boolBZU2 = c4h2.BZU("com.facebook.messaging.whitehat.plugins.core.WhitehatKillSwitch")) == null) {
                                        int i2 = C1Y5.A00;
                                        int i3 = FS7.A00;
                                        if (i3 != i2 || (bool2 = FS7.A01) == null) {
                                            if (FS7.A01 == null || i3 != i2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA08.A03("messaging.whitehat.core.WhitehatKillSwitch");
                                                try {
                                                    try {
                                                        c1yeA08 = C1CO.A08();
                                                        FS7.A01 = C18P.A0b(c1yeA08, 36313982847557632L);
                                                        FS7.A00 = i2;
                                                    } finally {
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            zBooleanValue2 = FS7.A01.booleanValue();
                                        } else {
                                            zBooleanValue2 = bool2.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU2.booleanValue();
                                    }
                                    if (zBooleanValue2) {
                                        this.A09 = new WhitehatSetting();
                                        obj2 = C1Y5.A02;
                                    } else {
                                        obj2 = C1Y5.A03;
                                    }
                                    this.A0B = obj2;
                                    C18P.A17(c1yeA08);
                                } catch (Exception e2) {
                                    this.A0B = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1yeA08.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (this.A0B != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.whitehat.core.mesetting.WhitehatSetting", strA1F);
                            WhitehatSetting whitehatSetting = this.A09;
                            Context context = this.A00;
                            whitehatSetting.A00.get();
                            glaA02 = GPK.A00(AbstractC47203MeC.A00(context, "com.facebook.messaging.internalprefs.MessengerWhitehatPreferenceActivity"), EnumC34131dQ.A6h, null, "Whitehat");
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA02;
                    }
                    if (str.equals("Internal")) {
                        if (this.A0A == null) {
                            try {
                                atomicIntegerA15.getAndIncrement();
                                c1yeA08 = this.A07;
                                c1yeA08.A02("messaging.internalsetting.mesettings.internalsetting.InternalSettingImplementation");
                                try {
                                    C4H2 c4h22 = this.A04;
                                    if (c4h22 == null || (boolBZU = c4h22.BZU("com.facebook.messaging.internalsetting.plugins.mesettings.InternalSettingKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        int i5 = FRR.A00;
                                        if (i5 != i4 || (bool = FRR.A01) == null) {
                                            if (FRR.A01 == null || i5 != i4) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA08.A03("messaging.internalsetting.mesettings.InternalSettingKillSwitch");
                                                try {
                                                    try {
                                                        FRR.A01 = (Boolean) C272118f.A01(98454);
                                                        FRR.A00 = i4;
                                                    } finally {
                                                    }
                                                } catch (Exception e3) {
                                                    throw e3;
                                                }
                                            }
                                            zBooleanValue = FRR.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        Context context2 = this.A00;
                                        FbUserSession fbUserSession = this.A03;
                                        C24750yX.A0H(context2, 1, fbUserSession);
                                        InternalSettingImplementation internalSettingImplementation = new InternalSettingImplementation();
                                        internalSettingImplementation.A00 = context2;
                                        internalSettingImplementation.A01 = fbUserSession;
                                        internalSettingImplementation.A02 = C273318u.A01(context2, 98828);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A06 = internalSettingImplementation;
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    this.A0A = obj;
                                    C18P.A17(c1yeA08);
                                } catch (Exception e4) {
                                    this.A0A = C1Y5.A03;
                                    throw e4;
                                }
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (this.A0A != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.internalsetting.mesettings.internalsetting.InternalSettingImplementation", strA1F);
                            InternalSettingImplementation internalSettingImplementation2 = this.A06;
                            Context context3 = this.A00;
                            C24750yX.A0G(context3, 0);
                            GRY gryA00 = GRY.A00();
                            GRY.A01(context3, gryA00, 2132030894);
                            gryA00.A00 = EnumC34131dQ.A6h;
                            glaA02 = Gv5.A02(gryA00, internalSettingImplementation2, 28);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            return glaA02;
                        }
                    }
                    return null;
                } catch (Exception e5) {
                    throw e5;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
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

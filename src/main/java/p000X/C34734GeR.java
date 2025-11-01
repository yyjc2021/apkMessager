package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.questhub.plugins.entrypoint.questsetting.nonowner.QuestHubNonOwnerSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34734GeR implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public C1YE A06;
    public QuestHubNonOwnerSetting A07;
    public InterfaceC36308HNj A08;
    public Object A09;

    @Override // p000X.HQR
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        int i;
        GRY gryA00;
        Gv5 gv5A03;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        String strA1F = ECF.A1F(c1ye);
        try {
            if (str.equals("QuestHubSetting")) {
                if (this.A09 == null) {
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = this.A06;
                    c1ye2.A02("messaging.questhub.entrypoint.questsetting.nonowner.QuestHubNonOwnerSetting");
                    try {
                        try {
                            C4H2 c4h2 = this.A04;
                            if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.questhub.plugins.entrypoint.QuestHubEntryPointKillSwitch")) == null) {
                                int i2 = C1Y5.A00;
                                int i3 = AbstractC32620FRs.A00;
                                if (i3 != i2 || (bool = AbstractC32620FRs.A01) == null) {
                                    if (AbstractC32620FRs.A01 == null || i3 != i2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye2.A03("messaging.questhub.entrypoint.QuestHubEntryPointKillSwitch");
                                        try {
                                            try {
                                                AbstractC272018e.A05(147943);
                                                AbstractC32620FRs.A01 = C18P.A0b(C1CO.A0A(C1BN.A02()), 36317208367935642L);
                                                AbstractC32620FRs.A00 = i2;
                                            } finally {
                                                c1ye2.A01();
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    zBooleanValue = AbstractC32620FRs.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            } else {
                                zBooleanValue = boolBZU.booleanValue();
                            }
                            if (zBooleanValue) {
                                FbUserSession fbUserSession = this.A03;
                                C24750yX.A0G(fbUserSession, 0);
                                C271918d c271918dA00 = C271918d.A00(147943);
                                if (ECI.A0L().A03(fbUserSession, 81) && C18N.A1X(ECG.A0e(c271918dA00), 36317208367935642L) && (C18N.A1X(ECG.A0e(c271918dA00), 36317208368001179L) || C18N.A1X(ECG.A0e(c271918dA00), 36317208368066716L))) {
                                    Context context = this.A00;
                                    C24750yX.A0G(context, 1);
                                    QuestHubNonOwnerSetting questHubNonOwnerSetting = new QuestHubNonOwnerSetting();
                                    questHubNonOwnerSetting.A00 = context;
                                    questHubNonOwnerSetting.A01 = fbUserSession;
                                    questHubNonOwnerSetting.A02 = AbstractC22354AkF.A0T();
                                    questHubNonOwnerSetting.A04 = C273318u.A00(147944);
                                    questHubNonOwnerSetting.A03 = C273318u.A00(147943);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A07 = questHubNonOwnerSetting;
                                    obj = C1Y5.A02;
                                }
                                this.A09 = obj;
                                C18P.A17(c1ye2);
                            }
                            obj = C1Y5.A03;
                            this.A09 = obj;
                            C18P.A17(c1ye2);
                        } catch (Exception e2) {
                            this.A09 = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (this.A09 != C1Y5.A03) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.questhub.entrypoint.questsetting.nonowner.QuestHubNonOwnerSetting", strA1F);
                    try {
                        try {
                            QuestHubNonOwnerSetting questHubNonOwnerSetting2 = this.A07;
                            C273418w.A0G(questHubNonOwnerSetting2.A03);
                            if (C18N.A1X(C1CO.A0B(questHubNonOwnerSetting2.A01, 0), 36317208368066716L)) {
                                C273418w.A0G(questHubNonOwnerSetting2.A04);
                                Context context2 = questHubNonOwnerSetting2.A00;
                                C24750yX.A0G(context2, 0);
                                gryA00 = GRY.A00();
                                GRY.A01(context2, gryA00, 2132031269);
                                gryA00.A00 = EnumC34131dQ.A0W;
                                gv5A03 = Gv5.A03(questHubNonOwnerSetting2, 91);
                            } else {
                                boolean zA1X = C18N.A1X(C273418w.A09(questHubNonOwnerSetting2.A03), 36317208368459936L);
                                C273418w.A0G(questHubNonOwnerSetting2.A04);
                                Context context3 = questHubNonOwnerSetting2.A00;
                                C24750yX.A0G(context3, 0);
                                gryA00 = GRY.A00();
                                GRY.A01(context3, gryA00, 2132031269);
                                gryA00.A00 = EnumC34131dQ.A0W;
                                gv5A03 = zA1X ? Gv5.A03(questHubNonOwnerSetting2, 92) : Gv5.A03(questHubNonOwnerSetting2, 93);
                            }
                            GLA glaA00 = GLA.A00(gryA00, gv5A03);
                            C18P.A18(c1ye);
                            return glaA00;
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
            }
            return null;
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
        C18N.A19();
        ECI.A1R(this.A06);
    }

    @Override // p000X.HQR
    public void init() {
        C18N.A19();
        ECI.A1Q(this.A06);
    }
}

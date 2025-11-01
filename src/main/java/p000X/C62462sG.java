package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messenger.platform_logger.mplsyncmonitor.MPLSyncMonitor;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.2sG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62462sG implements C49m {

    /* renamed from: $t */
    public final int f166$t;
    public final Object A00;

    public C62462sG(Object obj, int i) {
        this.f166$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    @Override // p000X.C49m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C02(Integer num) {
        AbstractC63092tJ abstractC63092tJ;
        Object objA06;
        long j;
        Object objA062;
        long j2;
        Object objA063;
        long j3;
        Object objA064;
        long j4;
        C48v c48v;
        int i;
        String str;
        switch (this.f166$t) {
            case 0:
                if (num == C0RG.A15 && C1CO.A06().Ac4(2324153949445314845L)) {
                    C1BN.A09();
                    ((MessagingPerformanceLogger) this.A00).A0j("account_login");
                    break;
                }
                break;
            case 1:
                abstractC63092tJ = (AbstractC63092tJ) this.A00;
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 7) {
                        C18P.A0v();
                        objA06 = C1CO.A08();
                        j = 36322993690267309L;
                    } else {
                        objA06 = C1CO.A06();
                        j = 2324153949445183772L;
                    }
                    if (!C18N.A1X(objA06, j)) {
                    }
                    abstractC63092tJ.A0F(AbstractC10760Rg.A0Z("Destination=", AbstractC40971qh.A00(num)));
                    break;
                }
                break;
            case 2:
                if (num == C0RG.A00) {
                }
                abstractC63092tJ = (AbstractC63092tJ) this.A00;
                abstractC63092tJ.A0F(AbstractC10760Rg.A0Z("Destination=", AbstractC40971qh.A00(num)));
                break;
            case 3:
                int iA02 = C18P.A02(num);
                if (iA02 != 1) {
                    if (iA02 != 7) {
                        C18P.A0v();
                        objA062 = C1CO.A08();
                        j2 = 2342166711573566025L;
                    } else {
                        objA062 = C1CO.A06();
                        j2 = 2324153949445773601L;
                    }
                    if (!C18N.A1X(objA062, j2)) {
                    }
                    abstractC63092tJ = (AbstractC63092tJ) this.A00;
                    abstractC63092tJ.A0F(AbstractC10760Rg.A0Z("Destination=", AbstractC40971qh.A00(num)));
                    break;
                }
                break;
            case 4:
                int iA022 = C18P.A02(num);
                if (iA022 != 1) {
                    if (iA022 != 7) {
                        C1BN.A0A();
                        objA063 = C1CO.A08();
                        j3 = 2342166711573566025L;
                    } else {
                        objA063 = C1CO.A06();
                        j3 = 2324153949445773601L;
                    }
                    if (!C18N.A1X(objA063, j3)) {
                    }
                    abstractC63092tJ = (AbstractC63092tJ) this.A00;
                    abstractC63092tJ.A0F(AbstractC10760Rg.A0Z("Destination=", AbstractC40971qh.A00(num)));
                    break;
                }
                break;
            case 5:
                int iA023 = C18P.A02(num);
                if (iA023 != 1) {
                    if (iA023 != 7) {
                        C1BN.A0A();
                        objA064 = C1CO.A08();
                        j4 = 2342166711573566025L;
                    } else {
                        objA064 = C1CO.A06();
                        j4 = 2324153949445773601L;
                    }
                    if (!C18N.A1X(objA064, j4)) {
                    }
                    abstractC63092tJ = (AbstractC63092tJ) this.A00;
                    abstractC63092tJ.A0F(AbstractC10760Rg.A0Z("Destination=", AbstractC40971qh.A00(num)));
                    break;
                }
                break;
            default:
                C1Oq c1Oq = (C1Oq) this.A00;
                C1BN.A0G(C273318u.A05(c1Oq.A02, 65552));
                C30651Ow c30651Ow = (C30651Ow) c1Oq.A0G.get();
                if (c30651Ow != null) {
                    c1Oq.A00 = num;
                    boolean z = !FbNetworkManager.A07(c1Oq.A07.A00);
                    MarkerEditor markerEditorA07 = c1Oq.A07(c30651Ow);
                    markerEditorA07.point("destination_resolved");
                    markerEditorA07.annotate("destination", AbstractC40971qh.A00(num));
                    markerEditorA07.annotate("offline", z);
                    markerEditorA07.markerEditingCompleted();
                    int iIntValue2 = num.intValue();
                    if (iIntValue2 != 0) {
                        if (iIntValue2 != 1) {
                            if (iIntValue2 == 3) {
                                AbstractC63122tM.A04(c30651Ow, C3RL.A00, c1Oq, false);
                                break;
                            } else if (iIntValue2 == 2 && C18N.A1X(C1CO.A08(), 36323702359937610L)) {
                                c48v = C3RM.A00;
                            }
                        } else if (!z) {
                            final long j5 = c30651Ow.A02;
                            C48v c48v2 = new C48v(j5) { // from class: X.2v8
                                public final long A00;

                                {
                                    this.A00 = j5;
                                }

                                @Override // p000X.C48v
                                public /* synthetic */ Set B6U() {
                                    return C18170lm.A00;
                                }

                                @Override // p000X.C48v
                                public Set B8N() {
                                    return C18N.A13(new C55362dh("thread", 1, this.A00, "orca_temp_message_list"));
                                }

                                @Override // p000X.C48v
                                public /* synthetic */ Set BKn() {
                                    return C18170lm.A00;
                                }

                                @Override // p000X.C48v
                                public /* synthetic */ Set BKo() {
                                    return C18170lm.A00;
                                }

                                @Override // p000X.C48v
                                public String getTag() {
                                    return "ThreadViewOpenMessagingTTRC";
                                }
                            };
                            i = c30651Ow.A01;
                            if (i != 1034955466) {
                                boolean z2 = i == 1034947034;
                                AbstractC63122tM.A04(c30651Ow, c48v2, c1Oq, z2);
                                if (C18N.A1X(C1CO.A08(), 36323702359085634L)) {
                                    AbstractC63122tM.A04(c30651Ow, new C48v(j5) { // from class: X.2v9
                                        public final long A00;

                                        {
                                            this.A00 = j5;
                                        }

                                        @Override // p000X.C48v
                                        public /* synthetic */ Set B6U() {
                                            return C18170lm.A00;
                                        }

                                        @Override // p000X.C48v
                                        public Set B8N() {
                                            return C18N.A13(new C55362dh("thread", HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, this.A00, null));
                                        }

                                        @Override // p000X.C48v
                                        public /* synthetic */ Set BKn() {
                                            return C18170lm.A00;
                                        }

                                        @Override // p000X.C48v
                                        public /* synthetic */ Set BKo() {
                                            return C18170lm.A00;
                                        }

                                        @Override // p000X.C48v
                                        public String getTag() {
                                            return "ThreadViewE2EETTRC";
                                        }
                                    }, c1Oq, z2);
                                }
                                if (z2) {
                                    str = "orca_temp_message_list";
                                    AbstractC63122tM.A05(c30651Ow, c1Oq, "thread", "orca_temp_message_list");
                                }
                            }
                            int i2 = c30651Ow.A00;
                            MPLSyncMonitor.waiSyncMonitorStartForegroundTTRC(i, i2, str);
                            C273418w.A0C(((AbstractC63122tM) c1Oq).A01).markerAnnotate(i, i2, "wai_sync_monitor_sproc", str);
                            break;
                        } else {
                            c48v = C3RN.A00;
                        }
                        AbstractC63122tM.A04(c30651Ow, c48v, c1Oq, false);
                        break;
                    } else if (z) {
                        c48v = C77163i8.A00;
                        AbstractC63122tM.A04(c30651Ow, c48v, c1Oq, false);
                    } else {
                        final long j6 = c30651Ow.A02;
                        C48v c48v3 = new C48v(j6) { // from class: X.2dg
                            public final long A00;

                            {
                                this.A00 = j6;
                            }

                            @Override // p000X.C48v
                            public /* synthetic */ Set B6U() {
                                return C18170lm.A00;
                            }

                            @Override // p000X.C48v
                            public Set B8N() {
                                Set setSingleton = Collections.singleton(new C55362dh("thread_list_inbox", 1, this.A00, "orca_thread_list"));
                                C24750yX.A0C(setSingleton);
                                return setSingleton;
                            }

                            @Override // p000X.C48v
                            public /* synthetic */ Set BKn() {
                                return C18170lm.A00;
                            }

                            @Override // p000X.C48v
                            public /* synthetic */ Set BKo() {
                                return C18170lm.A00;
                            }

                            @Override // p000X.C48v
                            public String getTag() {
                                return "InboxOpenMessagingTTRC";
                            }
                        };
                        i = c30651Ow.A01;
                        if (i != 1034955466) {
                            boolean z3 = i == 1034947034;
                            AbstractC63122tM.A04(c30651Ow, c48v3, c1Oq, z3);
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                            if (mobileConfigUnsafeContext.Ac4(36323702359085634L)) {
                                AbstractC63122tM.A04(c30651Ow, new C48v(j6) { // from class: X.2di
                                    public final long A00;

                                    {
                                        this.A00 = j6;
                                    }

                                    @Override // p000X.C48v
                                    public /* synthetic */ Set B6U() {
                                        return C18170lm.A00;
                                    }

                                    @Override // p000X.C48v
                                    public Set B8N() {
                                        Set setSingleton = Collections.singleton(new C55362dh("thread_list_inbox", HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, this.A00, null));
                                        C24750yX.A0C(setSingleton);
                                        return setSingleton;
                                    }

                                    @Override // p000X.C48v
                                    public /* synthetic */ Set BKn() {
                                        return C18170lm.A00;
                                    }

                                    @Override // p000X.C48v
                                    public /* synthetic */ Set BKo() {
                                        return C18170lm.A00;
                                    }

                                    @Override // p000X.C48v
                                    public String getTag() {
                                        return "InboxE2EETTRC";
                                    }
                                }, c1Oq, z3);
                            }
                            if (z3) {
                                if (mobileConfigUnsafeContext.Ac4(36323702359216707L)) {
                                    AbstractC63122tM.A05(c30651Ow, c1Oq, "thread_list_inbox", "orca_thread_list");
                                }
                                str = "orca_thread_list";
                            }
                        }
                        int i22 = c30651Ow.A00;
                        MPLSyncMonitor.waiSyncMonitorStartForegroundTTRC(i, i22, str);
                        C273418w.A0C(((AbstractC63122tM) c1Oq).A01).markerAnnotate(i, i22, "wai_sync_monitor_sproc", str);
                    }
                }
                break;
        }
    }
}

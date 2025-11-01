package p000X;

import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedReliabilityLogger;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gip, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34997Gip implements HRB {
    public Map A00;
    public final /* synthetic */ CreateGroupAggregatedReliabilityLogger A01;

    public C34997Gip(CreateGroupAggregatedReliabilityLogger createGroupAggregatedReliabilityLogger) {
        this.A01 = createGroupAggregatedReliabilityLogger;
    }

    @Override // p000X.HRB
    public void A6W(Serializable serializable, String str, StringBuilder sb) {
        String str2;
        C24750yX.A0I(str, serializable);
        CreateGroupAggregatedReliabilityLogger.ReliabilityInfo reliabilityInfo = (CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) serializable;
        if (sb.length() > 0) {
            sb.append(',');
        }
        sb.append(str);
        sb.append('=');
        sb.append(reliabilityInfo.creationType);
        sb.append(':');
        sb.append(reliabilityInfo.mqttRequests);
        sb.append(':');
        sb.append(reliabilityInfo.graphRequests);
        sb.append(':');
        CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome outcome = reliabilityInfo.outcome;
        sb.append((outcome == CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A03 || outcome == CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A02 || outcome == CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A06) ? reliabilityInfo.firstAttemptTimestamp : reliabilityInfo.timeSinceFirstAttempt);
        sb.append(':');
        if (outcome == null || (str2 = outcome.rawValue) == null) {
            str2 = CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A06.rawValue;
        }
        sb.append(str2);
        sb.append(':');
        sb.append(reliabilityInfo.errorCode);
    }

    @Override // p000X.HRB
    public String Amv() {
        return "create_group_reliability";
    }

    @Override // p000X.HRB
    public Map AxH() {
        return this.A00;
    }

    @Override // p000X.HRB
    public int Ay0() {
        return 50;
    }

    @Override // p000X.HRB
    public C28051Cd B6p() {
        return C18O.A0K(C1DM.A2X, "create_group_reliability_serialized");
    }

    @Override // p000X.HRB
    public long BJn(Serializable serializable) {
        C24750yX.A0G(serializable, 0);
        return ((CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) serializable).firstAttemptTimestamp;
    }

    @Override // p000X.HRB
    public boolean BXb(Serializable serializable) {
        C24750yX.A0G(serializable, 0);
        CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome outcome = CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A06;
        CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome outcome2 = ((CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) serializable).outcome;
        return (outcome == outcome2 || CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A03 == outcome2) ? false : true;
    }

    @Override // p000X.HRB
    public void BzJ() {
        C273418w.A06(this.A01.A01).DBI("create_group_reliability_data_changed_failed", "Failed to updated aggregated reliability data");
    }

    @Override // p000X.HRB
    public void C00(Exception exc) {
        C273418w.A06(this.A01.A01).softReport("create_group_reliability_deserialization_failed", exc);
    }

    @Override // p000X.HRB
    public void CJi() {
        C273418w.A06(this.A01.A01).DBI("create_group_reliability_periodic_check_failed", "Failed to check for stale data");
    }

    @Override // p000X.HRB
    public void CTX(IOException iOException) {
        C273418w.A06(this.A01.A01).softReport("create_group_reliability_serialization_failed", iOException);
    }

    @Override // p000X.HRB
    public boolean Cqf(Object obj, Object obj2) {
        Map map;
        C0NH c0nhA06;
        String strA0Z;
        String str;
        CreateGroupAggregatedReliabilityLogger.ReliabilityInfo reliabilityInfo;
        CreateGroupAggregatedReliabilityLogger.ReliabilityInfo reliabilityInfo2;
        CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome outcome;
        CreateGroupAggregatedReliabilityLogger.ReliabilityInfo reliabilityInfo3;
        C34082G3u c34082G3u = (C34082G3u) obj2;
        int iOrdinal = ((EnumC32457FKz) obj).ordinal();
        if (iOrdinal == 0) {
            String str2 = c34082G3u.A02;
            boolean z = c34082G3u.A04;
            Map map2 = this.A00;
            if (map2 == null || map2.containsKey(str2) || (map = this.A00) == null) {
                return false;
            }
            long jA00 = C273418w.A00(this.A01.A00);
            String str3 = z ? MDq.__redex_internal_original_name : "n";
            CreateGroupAggregatedReliabilityLogger.ReliabilityInfo reliabilityInfo4 = new CreateGroupAggregatedReliabilityLogger.ReliabilityInfo();
            reliabilityInfo4.firstAttemptTimestamp = jA00;
            reliabilityInfo4.creationType = str3;
            reliabilityInfo4.timeSinceFirstAttempt = -1L;
            reliabilityInfo4.outcome = CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A06;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(str2, reliabilityInfo4);
            return false;
        }
        if (iOrdinal == 1) {
            String str4 = c34082G3u.A02;
            Integer num = c34082G3u.A01;
            Serializable serializableA18 = ECK.A18(str4, this.A00);
            if ((serializableA18 instanceof CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) && (reliabilityInfo = (CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) serializableA18) != null) {
                if (num == C0RG.A00) {
                    reliabilityInfo.mqttRequests++;
                } else {
                    reliabilityInfo.graphRequests++;
                }
                return true;
            }
            c0nhA06 = C273418w.A06(this.A01.A01);
            strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str4);
            str = "create_group_no_log_on_attempt";
            c0nhA06.DBI(str, strA0Z);
            return false;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                String str5 = c34082G3u.A02;
                int i = c34082G3u.A00;
                Serializable serializableA182 = ECK.A18(str5, this.A00);
                if (!(serializableA182 instanceof CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) || (reliabilityInfo3 = (CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) serializableA182) == null) {
                    c0nhA06 = C273418w.A06(this.A01.A01);
                    strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str5);
                    str = "create_group_no_log_on_attempt_failure";
                } else {
                    reliabilityInfo3.timeSinceFirstAttempt = C273418w.A00(this.A01.A00) - reliabilityInfo3.firstAttemptTimestamp;
                    if (i != -1) {
                        reliabilityInfo3.errorCode = i;
                    }
                }
            } else {
                if (iOrdinal != 4) {
                    return false;
                }
                String str6 = c34082G3u.A02;
                boolean z2 = c34082G3u.A03;
                Serializable serializableA183 = ECK.A18(str6, this.A00);
                if (!(serializableA183 instanceof CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) || (reliabilityInfo2 = (CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) serializableA183) == null) {
                    c0nhA06 = C273418w.A06(this.A01.A01);
                    strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str6);
                    str = "create_group_no_log_on_failure";
                } else {
                    reliabilityInfo2.timeSinceFirstAttempt = C273418w.A00(this.A01.A00) - reliabilityInfo2.firstAttemptTimestamp;
                    outcome = z2 ? CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A02 : CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A03;
                    reliabilityInfo2.outcome = outcome;
                }
            }
            c0nhA06.DBI(str, strA0Z);
            return false;
        }
        String str7 = c34082G3u.A02;
        Integer num2 = c34082G3u.A01;
        Serializable serializableA184 = ECK.A18(str7, this.A00);
        if (!(serializableA184 instanceof CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) || (reliabilityInfo2 = (CreateGroupAggregatedReliabilityLogger.ReliabilityInfo) serializableA184) == null) {
            c0nhA06 = C273418w.A06(this.A01.A01);
            strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str7);
            str = "create_group_no_log_on_success";
            c0nhA06.DBI(str, strA0Z);
            return false;
        }
        reliabilityInfo2.timeSinceFirstAttempt = C273418w.A00(this.A01.A00) - reliabilityInfo2.firstAttemptTimestamp;
        outcome = num2 == C0RG.A00 ? CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A05 : CreateGroupAggregatedReliabilityLogger.ReliabilityInfo.Outcome.A04;
        reliabilityInfo2.outcome = outcome;
        return true;
    }

    @Override // p000X.HRB
    public void D14(Map map) {
        this.A00 = map;
    }
}

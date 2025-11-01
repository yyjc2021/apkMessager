package p000X;

import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H05 implements InterfaceC36361HPm {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ CallerContext A03;
    public final /* synthetic */ GE1 A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ AtomicInteger A07;

    public H05(FbUserSession fbUserSession, CallerContext callerContext, GE1 ge1, String str, String str2, AtomicInteger atomicInteger, int i, long j) {
        this.A04 = ge1;
        this.A02 = fbUserSession;
        this.A07 = atomicInteger;
        this.A05 = str;
        this.A01 = j;
        this.A03 = callerContext;
        this.A00 = i;
        this.A06 = str2;
    }

    @Override // p000X.InterfaceC36361HPm
    public C34038G1g ASe() throws NumberFormatException {
        boolean zA09;
        boolean zValueOf;
        boolean z;
        Long lA0c;
        GE1 ge1 = this.A04;
        boolean z2 = false;
        if (ge1.A06.A00.A03()) {
            C5R6 c5r6 = ge1.A04;
            FLP flpA03 = ge1.A08.A03();
            AtomicInteger atomicInteger = this.A07;
            int i = atomicInteger.get();
            C2R7 c2r7A0H = ECF.A0H("sync_resume_queue_connection_attempt");
            c2r7A0H.A0C("attempt", i);
            c5r6.A00(c2r7A0H, flpA03);
            C1XE c1xe = ge1.A01;
            C28R c28r = AbstractC71243Pk.A02;
            String str = flpA03.apiString;
            String str2 = this.A05;
            long j = this.A01;
            Long lValueOf = Long.valueOf(j);
            Integer numValueOf = Integer.valueOf(atomicInteger.get());
            String str3 = ge1.A0B;
            c1xe.A04(c28r, StringFormatUtil.formatStrLocaleSafe("get_diffs. queueType = %s, syncToken = %s, seqId = %d, attempt %d, entity %s.", str, str2, lValueOf, numValueOf, str3));
            GED ged = ge1.A08;
            int i2 = this.A00;
            String str4 = this.A06;
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            ged.A07(c2l6A0v);
            c2l6A0v.A0r("sync_token", str2);
            c2l6A0v.A0o("last_seq_id", j);
            if (str4 != null && !str4.isEmpty()) {
                c2l6A0v.A0r("trace_id", str4);
            }
            if (!ged.A07.contains(ged.A03())) {
                C2L6 c2l6A01 = ged.A06.A01();
                int iHashCode = c2l6A01.hashCode();
                FbSharedPreferences fbSharedPreferences = ged.A03;
                C28051Cd c28051Cd = GPS.A00;
                String str5 = (String) ged.A08.get();
                if (str5 == null) {
                    str5 = StrictModeDI.empty;
                }
                int iAtr = fbSharedPreferences.Atr(C18N.A0S(c28051Cd.A06(str5).A06("/"), ged.A03().apiString), Integer.MIN_VALUE);
                if (iAtr == Integer.MIN_VALUE || iAtr != iHashCode) {
                    c2l6A0v.A0i(c2l6A01, "device_params");
                    ged.A00 = iHashCode;
                }
            }
            ged.A08(c2l6A0v, str3);
            if (i2 <= 0) {
                ged.A01.DBH(C09D.A00("Sync", AbstractC10760Rg.A0V("api_version: ", i2)));
            }
            c2l6A0v.A0n("sync_api_version", i2);
            ged.A06(c2l6A0v);
            C81243pv c81243pvCfH = ged.A04.CfH();
            try {
                try {
                    HashSet hashSet = AbstractC33545FrP.A00;
                    Iterator itA0P = c2l6A0v.A0P();
                    while (true) {
                        if (!itA0P.hasNext()) {
                            C58962lG c58962lGA0e = ECI.A0e();
                            Iterator itA0P2 = c2l6A0v.A0P();
                            while (true) {
                                if (!itA0P2.hasNext()) {
                                    z = true;
                                    break;
                                }
                                if (!AbstractC33545FrP.A00.contains(itA0P2.next())) {
                                    z = false;
                                    break;
                                }
                            }
                            Preconditions.checkArgument(z);
                            String strA11 = c2l6A0v.A0G("sync_token") == null ? null : ECG.A11(c2l6A0v, "sync_token");
                            Long lValueOf2 = c2l6A0v.A0G("last_seq_id") == null ? null : Long.valueOf(c2l6A0v.A0G("last_seq_id").A0A());
                            Integer numA0r = c2l6A0v.A0G("delta_batch_size") == null ? null : ECI.A0r(c2l6A0v, "delta_batch_size");
                            String strA112 = c2l6A0v.A0G("encoding") == null ? null : ECG.A11(c2l6A0v, "encoding");
                            String strA113 = c2l6A0v.A0G("queue_type") == null ? null : ECG.A11(c2l6A0v, "queue_type");
                            Integer numA0r2 = c2l6A0v.A0G("sync_api_version") == null ? null : ECI.A0r(c2l6A0v, "sync_api_version");
                            String strA114 = c2l6A0v.A0G("sync_device_id") == null ? null : ECG.A11(c2l6A0v, "sync_device_id");
                            String string = c2l6A0v.A0G("device_params") == null ? null : c2l6A0v.A0G("device_params").toString();
                            String string2 = c2l6A0v.A0G("queue_params") == null ? null : c2l6A0v.A0G("queue_params").toString();
                            Long lValueOf3 = c2l6A0v.A0G("entity_fbid") == null ? null : Long.valueOf(c2l6A0v.A0G("entity_fbid").A0A());
                            String strA115 = c2l6A0v.A0G("trace_id") != null ? ECG.A11(c2l6A0v, "trace_id") : null;
                            Preconditions.checkNotNull(strA11);
                            Preconditions.checkNotNull(lValueOf2);
                            try {
                                lA0c = C18O.A0c(strA11);
                            } catch (NumberFormatException e) {
                                C18960nH.A0M("GetIrisDiffsBuilder", "Failed to convert sync token %s into a Long.", e, strA11);
                                lA0c = null;
                            }
                            String str6 = lA0c == null ? strA11 : null;
                            H3Y h3y = new H3Y();
                            h3y.syncToken = str6;
                            h3y.lastSeqId = lValueOf2;
                            h3y.maxDeltasAbleToProcess = null;
                            h3y.deltaBatchSize = numA0r;
                            h3y.encoding = strA112;
                            h3y.queueType = strA113;
                            h3y.syncApiVersion = numA0r2;
                            h3y.deviceId = strA114;
                            h3y.deviceParams = string;
                            h3y.queueParams = string2;
                            h3y.entityFbid = lValueOf3;
                            h3y.syncTokenLong = lA0c;
                            h3y.traceId = strA115;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            byte[] bArrA00 = c58962lGA0e.A00(h3y);
                            int length = bArrA00.length;
                            byte[] bArr = new byte[length + 1];
                            System.arraycopy(bArrA00, 0, bArr, 1, length);
                            zA09 = c81243pvCfH.A09("/t_ms_gd", bArr, 15000L);
                        } else if (!AbstractC33545FrP.A00.contains(itA0P.next())) {
                            C18960nH.A0G("SyncMqttPublisher", "Sync get_diffs called with json payload, should never happen in prod.");
                            zA09 = c81243pvCfH.A09("/messenger_sync_get_diffs", AbstractC29281Ij.A0E(c2l6A0v.toString()), 15000L);
                            break;
                        }
                    }
                    if (zA09) {
                        ged.A08.get();
                        GED.A01(ged);
                    }
                } catch (RemoteException e2) {
                    if (str4 != null) {
                        ged.A02.A02(str4, Collections.singletonList(C18N.A0l(C14V.A00(e2).ordinal() + 11000)), 0, 27, 10);
                    }
                    c81243pvCfH.A07();
                    zA09 = false;
                }
                z2 = !zA09;
                zValueOf = Boolean.valueOf(zA09);
            } finally {
                c81243pvCfH.A07();
            }
        } else {
            zValueOf = false;
        }
        return new C34038G1g(z2, zValueOf);
    }

    @Override // p000X.InterfaceC36361HPm
    public void C4N(long j) {
        GE1 ge1 = this.A04;
        C1XE c1xe = ge1.A01;
        C28R c28r = AbstractC71243Pk.A02;
        String str = ge1.A08.A03().apiString;
        String str2 = this.A05;
        Long lValueOf = Long.valueOf(this.A01);
        AtomicInteger atomicInteger = this.A07;
        c1xe.A04(c28r, StringFormatUtil.formatStrLocaleSafe("get_diffs failed. queueType = %s, syncToken = %s, seqId = %d, attempt %d, entity %s.", str, str2, lValueOf, Integer.valueOf(atomicInteger.get()), ge1.A0B));
        atomicInteger.incrementAndGet();
    }
}

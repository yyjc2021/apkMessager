package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbtrace.FbTraceNode;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ffo */
/* loaded from: classes7.dex */
public final class C32948Ffo {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C101084nm A06;
    public C5R6 A07;
    public C5RB A08;
    public GGP A09;
    public C33481FqK A0A;

    public FWC A00(FbTraceNode fbTraceNode, HRA hra, HOQ hoq, InterfaceC36358HPj interfaceC36358HPj, InterfaceC36359HPk interfaceC36359HPk, InterfaceC36360HPl interfaceC36360HPl, FLP flp, List list, long j) throws FQJ {
        Exception e;
        boolean z;
        long jA0D = C18P.A0D(this.A01);
        ImmutableList immutableListA00 = GGP.A00(fbTraceNode, interfaceC36359HPk, list, j);
        Object objARj = hoq.ARj(immutableListA00);
        ImmutableMap.Builder builderA15 = ECF.A15();
        immutableListA00.size();
        Iterator<E> it = immutableListA00.iterator();
        Exception exc = null;
        String str = null;
        while (it.hasNext()) {
            C34199GCc c34199GCc = (C34199GCc) it.next();
            long jAvZ = hra.AvZ();
            long j2 = c34199GCc.A00;
            long j3 = jAvZ + 1;
            Integer num = j2 == j3 ? C0RG.A00 : j2 < j3 ? C0RG.A0C : C0RG.A01;
            Object obj = c34199GCc.A02;
            String strAjW = interfaceC36358HPj.AjW(obj);
            synchronized (this.A05.get()) {
            }
            synchronized (this.A04.get()) {
                C24750yX.A0G(strAjW, 1);
            }
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                C101084nm c101084nm = this.A06;
                String strA0W = AbstractC10760Rg.A0W("lastSequenceId: ", jAvZ);
                if (iIntValue == 1) {
                    c101084nm.A0G(strAjW, "handleAllDeltasOneAtATime_ahead", strA0W, j2);
                    FQJ fqj = new FQJ(AbstractC10760Rg.A0j("New delta with sequenceId ", " is ahead of expected. lastSequenceId = ", j2, jAvZ));
                    fqj.mReceivedSequenceId = j2;
                    throw fqj;
                }
                c101084nm.A0G(strAjW, "handleAllDeltasOneAtATime_already_processed", strA0W, j2);
            } else {
                long jA0D2 = C18P.A0D(this.A01);
                C101084nm c101084nm2 = this.A06;
                c101084nm2.A0G(strAjW, "handleAllDeltasOneAtATime", AbstractC10760Rg.A0V("batchSize: ", immutableListA00.size()), j2);
                boolean zD8O = hra.D8O(c34199GCc);
                if (zD8O) {
                    CallerContext.A0D("SyncPayloadHandler", strAjW);
                    ((InterfaceC36387HQm) this.A02.get()).Bei("handleAllDeltasOneAtATime");
                    hra.Cla(c34199GCc);
                }
                try {
                    Bundle bundleBQ9 = hra.BQ9(c34199GCc, objARj);
                    if (bundleBQ9 != null) {
                        builderA15.put(Long.valueOf(j2), bundleBQ9);
                        Object parcelable = bundleBQ9.getParcelable("updatedPrefetchData");
                        if (parcelable != null) {
                            bundleBQ9.remove("updatedPrefetchData");
                        } else {
                            parcelable = objARj;
                        }
                        try {
                            InterfaceC36357HPi interfaceC36357HPiAqx = interfaceC36358HPj.Aqx(obj);
                            interfaceC36357HPiAqx.BQA(bundleBQ9, c34199GCc);
                            interfaceC36357HPiAqx.BQB(bundleBQ9, c34199GCc, parcelable);
                            e = exc;
                            z = true;
                        } catch (Exception e2) {
                            e = e2;
                            if (exc == null) {
                                str = strAjW;
                            } else {
                                e = exc;
                            }
                            z = false;
                        }
                        objARj = parcelable;
                    } else {
                        C18960nH.A0P("SyncPayloadHandler", "dbResult is null for seqId %d , delta: %s", Long.valueOf(j2), obj.toString());
                        c101084nm2.A0G(strAjW, "handleAllDeltasOneAtATime_null_dbResult", null, j2);
                        e = exc;
                        z = false;
                    }
                    if (zD8O) {
                        ((InterfaceC36387HQm) this.A02.get()).DGb();
                    }
                    C5R6 c5r6 = this.A07;
                    C2R7 c2r7A0H = ECF.A0H("handle_single_delta_perf");
                    c2r7A0H.A0G("is_success", z);
                    c2r7A0H.A0E("delta_type", strAjW);
                    c2r7A0H.A0D("sequence_id", j2);
                    c2r7A0H.A0E("total_time", Long.toString(C18P.A0D(c5r6.A01) - jA0D2));
                    c5r6.A00(c2r7A0H, flp);
                    exc = e;
                } finally {
                }
            }
            if (exc != null) {
                C5RB c5rb = this.A08;
                c5rb.A00.A04(AbstractC71243Pk.A01, StringFormatUtil.formatStrLocaleSafe("Sync exception in cache on %s queue - %s", flp.apiString, exc));
                C18N.A0I(c5rb.A01).softReport("sync_delta_handling_cache", AbstractC10760Rg.A0t("Sync exception in cache. queue_type = ", flp.apiString, ", sequence_id = ", j2), exc);
                ((GC5) this.A03.get()).A00(CallerContext.A0D("SyncPayloadHandler", str), exc, j2, j2, true);
                interfaceC36360HPl.BsR();
            }
        }
        ImmutableMap immutableMapBuild = builderA15.build();
        immutableMapBuild.size();
        hra.AvZ();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        FWC fwc = new FWC();
        fwc.A01 = immutableMapBuild;
        fwc.A00 = immutableListM410of;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC36360HPl.C8F();
        C5R6 c5r62 = this.A07;
        int size = immutableListA00.size();
        C2R7 c2r7A0H2 = ECF.A0H("handle_deltas_perf");
        c2r7A0H2.A0G("is_success", true);
        c2r7A0H2.A0E("deltas_count", Integer.toString(size));
        c2r7A0H2.A0E("total_time", Long.toString(C18P.A0D(c5r62.A01) - jA0D));
        c5r62.A00(c2r7A0H2, flp);
        return fwc;
    }
}

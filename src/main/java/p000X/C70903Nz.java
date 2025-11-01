package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.collect.ImmutableMap;
import com.google.common.p123io.Files;
import java.io.File;
import java.util.Map;

/* renamed from: X.3Nz */
/* loaded from: classes2.dex */
public final class C70903Nz implements OXZ, OXY {
    public long A00;
    public final long A01;
    public final Context A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final boolean A05;
    public volatile C24710yT A06;

    public C70903Nz() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A02 = FbInjector.A00();
        this.A04 = C271918d.A00(67162);
        this.A03 = C271918d.A00(65856);
        C0M4 c0m4 = c273418wA00.A00;
        this.A01 = C18N.A0B((InterfaceC88924Cq) c0m4.get(), 36593855801395071L) * 1000;
        this.A05 = C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36312380824949898L);
    }

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        String str;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("black_box_is_tracing", String.valueOf(AbstractC055901z.A09(0)));
        C24710yT c24710yT = this.A06;
        long j = this.A01;
        if (j == 0 || c24710yT == null || SystemClock.uptimeMillis() - this.A00 >= j) {
            C24710yT c24710yTA00 = AbstractC055901z.A00("bugreport", new String[0], 30539777, true);
            this.A06 = c24710yTA00;
            ((AbstractC24970zY) this.A03.get()).A04(c24710yTA00 == null ? "none" : c24710yTA00.A02, "BlackboxBugReport", "Trace capture on Bug Report init. Trace id = %s");
            if (c24710yTA00 != null) {
                str = c24710yTA00.A02;
                this.A00 = SystemClock.uptimeMillis();
            }
            return builderA0O.build();
        }
        AbstractC24970zY abstractC24970zY = (AbstractC24970zY) this.A03.get();
        str = c24710yT.A02;
        abstractC24970zY.A04(str, "BlackboxBugReport", "Re-using last trace. Trace id = %s");
        builderA0O.put("blackbox_reuse_last_trace", "true");
        builderA0O.put("black_box_trace_id", str);
        return builderA0O.build();
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) {
        C24710yT c24710yT = this.A06;
        if (c24710yT != null && !this.A05) {
            ((AbstractC24970zY) this.A03.get()).A04(c24710yT.A02, "BlackboxBugReport", "Bug Report complete (attachments allowed). Triggering upload. Trace id = %s");
            c24710yT.A01();
        }
        ImmutableMap.Builder builderA0O = C18O.A0O();
        File fileA0F = AnonymousClass001.A0F(new C01X(this.A02).A01, "ProfiloInitFileConfig.json");
        if (fileA0F.exists()) {
            File fileA0F2 = AnonymousClass001.A0F(file, fileA0F.getName());
            Files.A03(fileA0F, fileA0F2);
            builderA0O.put(fileA0F.getName(), Uri.fromFile(fileA0F2).toString());
        }
        String strA01 = ((AbstractC24970zY) this.A04.get()).A01();
        if (strA01 != null && !strA01.isEmpty()) {
            File fileA0F3 = AnonymousClass001.A0F(file, "profilo_internal_log.txt");
            Files.A04(fileA0F3, strA01.getBytes("ascii"));
            builderA0O.put("profilo_internal_log.txt", Uri.fromFile(fileA0F3).toString());
        }
        C24710yT c24710yT2 = this.A06;
        if (this.A05 && c24710yT2 != null) {
            try {
                c24710yT2.A02(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                File fileA00 = c24710yT2.A00();
                if (fileA00 == null || !fileA00.exists()) {
                    C18960nH.A0F("Profilo/BugReportDataSupplier", "Failed to send blackbox trace as attachment");
                } else {
                    File fileA0F4 = AnonymousClass001.A0F(file, "blackbox_trace");
                    Files.A03(fileA00, fileA0F4);
                    builderA0O.put("blackbox_trace", Uri.fromFile(fileA0F4).toString());
                }
            } catch (InterruptedException unused) {
                c24710yT2.A01();
            }
        }
        return builderA0O.build();
    }

    @Override // p000X.OXZ
    public String getName() {
        return "ProfiloBlackbox";
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return !this.A05;
    }
}

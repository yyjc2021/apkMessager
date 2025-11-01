package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.facebook.proxygen.TraceFieldType;
import com.google.android.gms.internal.gtm.zzce;
import com.google.android.gms.internal.gtm.zzcj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.SRo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56685SRo extends AbstractC56687SRq {
    public long A00;
    public C56682SRl A01;
    public C56686SRp A02;
    public TME A03;
    public TME A04;
    public zzcj A05;
    public C56684SRn A06;
    public C58422TEq A07;
    public boolean A08;
    public boolean A09;

    private final long A00() {
        long jA07 = AnonymousClass001.A07(AbstractC58317T9i.A0G.A00);
        C56677SRg c56677SRg = ((TVA) this).A00.A0E;
        TRs.A01(c56677SRg);
        c56677SRg.A0N();
        if (!c56677SRg.A03) {
            return jA07;
        }
        C56677SRg c56677SRg2 = ((TVA) this).A00.A0E;
        TRs.A01(c56677SRg2);
        c56677SRg2.A0N();
        return c56677SRg2.A00 * 1000;
    }

    private final void A01() {
        C56680SRj c56680SRj = ((TVA) this).A00.A0B;
        TRs.A01(c56680SRj);
        if (!c56680SRj.A01 || c56680SRj.A02) {
            return;
        }
        C58400TDc.A00();
        A0N();
        try {
            C56686SRp c56686SRp = this.A02;
            C58400TDc.A00();
            c56686SRp.A0N();
            long jA01 = C56686SRp.A01(c56686SRp, C56686SRp.A04, null);
            if (jA01 == 0 || Math.abs(System.currentTimeMillis() - jA01) > AnonymousClass001.A07(AbstractC58317T9i.A0J.A00)) {
                return;
            }
            Object obj = AbstractC58317T9i.A0I.A00;
            A0H("Dispatch alarm scheduled (ms)", obj);
            c56680SRj.A0N();
            C1ZW.A09(c56680SRj.A01, "Receiver not registered");
            long jA07 = AnonymousClass001.A07(obj);
            if (jA07 > 0) {
                c56680SRj.A0O();
                SystemClock.elapsedRealtime();
                c56680SRj.A02 = true;
                TVA.A0F(c56680SRj, "Scheduling upload with JobScheduler", 2);
                Context context = ((TVA) c56680SRj).A00.A00;
                ComponentName componentName = new ComponentName(context, "com.google.android.gms.analytics.AnalyticsJobService");
                int iA00 = C56680SRj.A00(c56680SRj);
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("action", "com.google.android.gms.analytics.ANALYTICS_DISPATCH");
                JobInfo jobInfoBuild = new JobInfo.Builder(iA00, componentName).setMinimumLatency(jA07).setOverrideDeadline(jA07 << 1).setExtras(persistableBundle).build();
                c56680SRj.A0H("Scheduling job. JobID", Integer.valueOf(iA00));
                ((JobScheduler) context.getSystemService("jobscheduler")).schedule(jobInfoBuild);
            }
        } catch (SQLiteException e) {
            A0K("Failed to get min/max hit times from local store", e);
        }
    }

    private final void A02() {
        TME tme = this.A03;
        if (tme.A02 != 0) {
            TVA.A0F(this, "All hits dispatched or no network/service. Going to power save mode", 2);
        }
        tme.A02 = 0L;
        TME.A00(tme).removeCallbacks(tme.A01);
        C56680SRj c56680SRj = ((TVA) this).A00.A0B;
        TRs.A01(c56680SRj);
        if (c56680SRj.A02) {
            c56680SRj.A0O();
        }
    }

    public static final void A03(C57173Shv c57173Shv, C56685SRo c56685SRo, SRU sru) {
        C1ZW.A02(c57173Shv);
        C1ZW.A02(sru);
        SRW srw = new SRW(((TVA) c56685SRo).A00);
        String str = c57173Shv.A02;
        C1ZW.A04(str);
        C1ZW.A04(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(TraceFieldType.Uri);
        builder.authority("google-analytics.com");
        builder.path(str);
        Uri uriBuild = builder.build();
        List list = ((AbstractC57151Sh4) srw).A00.A07;
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (uriBuild.equals(((InterfaceC60134U9y) listIterator.next()).DNg())) {
                listIterator.remove();
            }
        }
        TRs tRs = srw.A01;
        C56673SRc c56673SRc = new C56673SRc();
        C1ZW.A02(tRs);
        ((TVA) c56673SRc).A00 = tRs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1ZW.A04(str);
        c56673SRc.A01 = tRs;
        c56673SRc.A02 = str;
        C1ZW.A04(str);
        Uri.Builder builder2 = new Uri.Builder();
        builder2.scheme(TraceFieldType.Uri);
        builder2.authority("google-analytics.com");
        builder2.path(str);
        c56673SRc.A00 = builder2.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c56673SRc);
        srw.A00 = c57173Shv.A04;
        C58539TMk c58539TMk = new C58539TMk(((AbstractC57151Sh4) srw).A00);
        C56676SRf c56676SRf = tRs.A07;
        TRs.A01(c56676SRf);
        c56676SRf.A0N();
        c58539TMk.A02(c56676SRf.A00);
        C56674SRd c56674SRd = tRs.A0A;
        c56674SRd.A0N();
        DisplayMetrics displayMetricsA08 = C18O.A08(TVA.A0A(c56674SRd).A00);
        SRR srr = new SRR();
        srr.A05 = TNw.A01(Locale.getDefault());
        srr.A01 = displayMetricsA08.widthPixels;
        srr.A02 = displayMetricsA08.heightPixels;
        c58539TMk.A02(srr);
        Iterator it = srw.A02.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("zza");
        }
        SRT srt = (SRT) c58539TMk.A01(SRT.class);
        srt.A01 = "data";
        srt.A07 = true;
        c58539TMk.A02(sru);
        SRL srl = (SRL) c58539TMk.A01(SRL.class);
        SRV srv = (SRV) c58539TMk.A01(SRV.class);
        Iterator itA12 = AnonymousClass001.A12(c57173Shv.A03);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String strA0i = AnonymousClass001.A0i(entryA13);
            if ("an".equals(strA0j)) {
                srv.A00 = strA0i;
            } else if ("av".equals(strA0j)) {
                srv.A01 = strA0i;
            } else if ("aid".equals(strA0j)) {
                srv.A02 = strA0i;
            } else if ("aiid".equals(strA0j)) {
                srv.A03 = strA0i;
            } else if ("uid".equals(strA0j)) {
                srt.A03 = strA0i;
            } else {
                C1ZW.A04(strA0j);
                if (strA0j != null && strA0j.startsWith("&")) {
                    strA0j = strA0j.substring(1);
                }
                C1ZW.A06(strA0j, "Name can not be empty or \"&\"");
                srl.A00.put(strA0j, strA0i);
            }
        }
        TVA.A0E(c56685SRo, str, sru, null, "Sending installation campaign to", 3);
        C56678SRh c56678SRh = ((TVA) c56685SRo).A00.A0D;
        TRs.A01(c56678SRh);
        c58539TMk.A01 = c56678SRh.A0O();
        C58400TDc c58400TDc = c58539TMk.A05.A01;
        if (c58539TMk.A0A) {
            throw AnonymousClass001.A0P("Measurement prototype can't be submitted");
        }
        if (c58539TMk.A09) {
            throw AnonymousClass001.A0P("Measurement can only be submitted once");
        }
        C58539TMk c58539TMk2 = new C58539TMk(c58539TMk);
        c58539TMk2.A02 = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = c58539TMk2.A01;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        c58539TMk2.A00 = jCurrentTimeMillis;
        c58539TMk2.A09 = true;
        c58400TDc.A02.execute(new RunnableC59678TvK(c58539TMk2, c58400TDc));
    }

    public static final void A04(C56685SRo c56685SRo) {
        if (c56685SRo.A09 || !AnonymousClass001.A1U(AbstractC58317T9i.A0C.A00)) {
            return;
        }
        C56682SRl c56682SRl = c56685SRo.A01;
        C58400TDc.A00();
        c56682SRl.A0N();
        if (c56682SRl.A02 == null) {
            long jA07 = AnonymousClass001.A07(AbstractC58317T9i.A08.A00);
            C58422TEq c58422TEq = c56685SRo.A07;
            if (c58422TEq.A00(jA07)) {
                c58422TEq.A00 = SystemClock.elapsedRealtime();
                TVA.A0F(c56685SRo, "Connecting to service", 2);
                C58400TDc.A00();
                c56682SRl.A0N();
                if (c56682SRl.A02 == null) {
                    TWY twy = c56682SRl.A00;
                    C58400TDc.A00();
                    Intent intentA08 = AnonymousClass001.A08("com.google.android.gms.analytics.service.START");
                    intentA08.setComponent(new ComponentName(AnonymousClass000.A00(121), "com.google.android.gms.analytics.service.AnalyticsService"));
                    C56682SRl c56682SRl2 = twy.A02;
                    Context context = ((TVA) c56682SRl2).A00.A00;
                    intentA08.putExtra("app_package_name", context.getPackageName());
                    C35021fC c35021fCA00 = C35021fC.A00();
                    synchronized (twy) {
                        twy.A00 = null;
                        twy.A01 = true;
                        boolean zA03 = c35021fCA00.A03(context, intentA08, c56682SRl2.A00, 129);
                        c56682SRl2.A0H("Bind to service requested", Boolean.valueOf(zA03));
                        if (!zA03) {
                            twy.A01 = false;
                            return;
                        }
                        try {
                            twy.wait(((Long) AbstractC58317T9i.A07.A00).longValue());
                        } catch (InterruptedException unused) {
                            TVA.A0F(c56682SRl2, "Wait for service connect was interrupted", 5);
                        }
                        twy.A01 = false;
                        zzce zzceVar = twy.A00;
                        twy.A00 = null;
                        if (zzceVar == null) {
                            TVA.A0F(c56682SRl2, "Successfully bound to service but never got onServiceConnected callback", 6);
                        }
                        if (zzceVar == null) {
                            return;
                        }
                        c56682SRl.A02 = zzceVar;
                        C56682SRl.A00(c56682SRl);
                    }
                }
                TVA.A0F(c56685SRo, "Connected to service", 2);
                c58422TEq.A00 = 0L;
                c56685SRo.A0O();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02d1, code lost:
    
        r3 = "\n".concat(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02d5, code lost:
    
        r7.A0H("Post payload", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02d8, code lost:
    
        r5 = p000X.C56684SRn.A02(r7, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02dd, code lost:
    
        r3 = new java.lang.String("\n");
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02e4, code lost:
    
        r5.setDoOutput(true);
        r5.addRequestProperty(p000X.AbstractC76793hO.A00(2), "gzip");
        r5.setFixedLengthStreamingMode(r8);
        p000X.C0F9.A02(r5, 2141710880);
        r3 = p000X.C0F9.A01(r5, -1917917470);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0301, code lost:
    
        r3.write(r9);
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0307, code lost:
    
        p000X.C56684SRn.A03(r7, r5);
        r8 = r5.getResponseCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x030e, code lost:
    
        if (r8 != 200) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0310, code lost:
    
        p000X.AbstractC56687SRq.A07(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0313, code lost:
    
        r7.A0I("POST status", java.lang.Integer.valueOf(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x031c, code lost:
    
        r5.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0320, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0321, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0324, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0326, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0327, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0329, code lost:
    
        r7.A0J("Network compressed POST connection error", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x032e, code lost:
    
        if (r17 != null) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0081, code lost:
    
        p000X.TVA.A0F(r34, "Store is empty, nothing to dispatch", 2);
        r34.A02();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0330, code lost:
    
        r17.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0334, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0335, code lost:
    
        r7.A0K("Error closing http compressed post connection output stream", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0338, code lost:
    
        if (r5 != null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x033a, code lost:
    
        r5.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x033e, code lost:
    
        r8 = p000X.C56684SRn.A00(r7, r11, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0343, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0344, code lost:
    
        if (200 == r8) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0346, code lost:
    
        r7.A0H("Batched upload completed. Hits batched", java.lang.Integer.valueOf(r18));
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0351, code lost:
    
        r4 = java.lang.Integer.valueOf(r8);
        r7.A0H("Network error uploading hits. status code", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0362, code lost:
    
        if (r3.A00().contains(r4) != false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0364, code lost:
    
        p000X.TVA.A0F(r7, "Server instructed the client to stop batching", 5);
        r7.A00.A00 = android.os.SystemClock.elapsedRealtime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0374, code lost:
    
        r12 = p000X.AbstractC56224RyX.A0m(r4);
        r13 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0380, code lost:
    
        if (r13.hasNext() == false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0382, code lost:
    
        r5 = (p000X.TMI) r13.next();
        p000X.C1ZW.A02(r5);
        r10 = r5.A05;
        r11 = p000X.C56684SRn.A01(r5, r7, !r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0393, code lost:
    
        if (r11 != null) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0395, code lost:
    
        r4 = p000X.TVA.A0B(r7);
        r3 = "Error formatting hit for upload";
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x039b, code lost:
    
        r4.A0O(r5, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x039e, code lost:
    
        r12.add(java.lang.Long.valueOf(r5.A01));
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x03af, code lost:
    
        if (r12.size() < r0.intValue()) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03bf, code lost:
    
        if (r11.length() > p000X.AnonymousClass001.A02(p000X.AbstractC58317T9i.A0Q.A00)) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03c3, code lost:
    
        if (r10 == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03c5, code lost:
    
        r3 = p000X.AbstractC58317T9i.A0N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03c7, code lost:
    
        r10 = (java.lang.String) r3.A00;
        r8 = (java.lang.String) p000X.AbstractC58317T9i.A0O.A00;
        r3 = p000X.AnonymousClass001.A0l(((p000X.C18O.A04(r10) + 1) + p000X.C18O.A04(r8)) + p000X.C18O.A04(r11));
        r3.append(r10);
        r3.append(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x03f0, code lost:
    
        r3 = p000X.AbstractC58317T9i.A0M;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03f3, code lost:
    
        r4 = new java.net.URL(p000X.C18P.A0n("?", r11, r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03f8, code lost:
    
        r7.A0I("GET request", r4);
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03fe, code lost:
    
        r9 = p000X.C56684SRn.A02(r7, r4);
        p000X.C0F9.A02(r9, -1830811795);
        p000X.C56684SRn.A03(r7, r9);
        r8 = r9.getResponseCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x040f, code lost:
    
        if (r8 != 200) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0411, code lost:
    
        p000X.AbstractC56687SRq.A07(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0414, code lost:
    
        r7.A0I("GET status", java.lang.Integer.valueOf(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x041d, code lost:
    
        r9.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0421, code lost:
    
        r3 = p000X.C56684SRn.A01(r5, r7, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0427, code lost:
    
        if (r3 != null) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0429, code lost:
    
        r4 = p000X.TVA.A0B(r7);
        r3 = "Error formatting hit for POST upload";
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0431, code lost:
    
        r8 = r3.getBytes();
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x043e, code lost:
    
        if (r8.length <= p000X.AnonymousClass001.A02(p000X.AbstractC58317T9i.A0U.A00)) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0440, code lost:
    
        r4 = p000X.TVA.A0B(r7);
        r3 = "Hit payload exceeds size limit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0448, code lost:
    
        if (r10 == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x044a, code lost:
    
        r3 = p000X.AbstractC58317T9i.A0N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x044d, code lost:
    
        r3 = p000X.AbstractC58317T9i.A0M;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0466, code lost:
    
        r8 = p000X.C56684SRn.A00(r7, new java.net.URL(p000X.AbstractC56687SRq.A06(java.lang.String.valueOf((java.lang.String) r3.A00), (java.lang.String) p000X.AbstractC58317T9i.A0O.A00)), r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x046a, code lost:
    
        if (r8 != 200) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x046e, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x046f, code lost:
    
        r7.A0J("Network GET connection error", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0474, code lost:
    
        if (r9 != null) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0476, code lost:
    
        r9.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x047a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x047b, code lost:
    
        r7.A0K("Error trying to parse the hardcoded host url", r4);
        r4 = "Failed to build collect POST endpoint url";
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0483, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0484, code lost:
    
        r7.A0K("Error trying to parse the hardcoded host url", r4);
        r4 = "Failed to build collect GET endpoint url";
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x048b, code lost:
    
        p000X.TVA.A0F(r7, r4, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0490, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0491, code lost:
    
        r7.A0K("Error trying to parse the hardcoded host url", r4);
        p000X.TVA.A0F(r7, "Failed to build batching endpoint url", 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x049c, code lost:
    
        r12 = java.util.Collections.emptyList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x04a0, code lost:
    
        r5 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x04aa, code lost:
    
        r0 = java.lang.Math.max(r0, ((java.lang.Long) r5.next()).longValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x04b9, code lost:
    
        r3.A0R(r12);
        r20.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x04c7, code lost:
    
        if (r20.isEmpty() == false) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04d8, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x04d9, code lost:
    
        r34.A0K("Failed to remove hit that was send for delivery", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04df, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04e0, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04e3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x04e5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x04e6, code lost:
    
        if (r17 != null) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x04e8, code lost:
    
        r17.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x04ec, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bc, code lost:
    
        p000X.C58400TDc.A00();
        r0.A0N();
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x04ed, code lost:
    
        r7.A0K("Error closing http compressed post connection output stream", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04f1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x04f2, code lost:
    
        if (r5 != null) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x04f5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x04f6, code lost:
    
        if (r9 != null) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04f8, code lost:
    
        r9.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x04fc, code lost:
    
        r5.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x04ff, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0500, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c6, code lost:
    
        if (r0.A02 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0501, code lost:
    
        r34.A0K("Failed to remove successfully uploaded hits", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x050d, code lost:
    
        r34.A02();
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x052f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c8, code lost:
    
        p000X.TVA.A0F(r34, "Service connected, sending hits to the service", 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0530, code lost:
    
        r34.A0K("Failed to commit local dispatch transaction", r1);
        r34.A02();
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0538, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d2, code lost:
    
        if (r4.isEmpty() != false) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d4, code lost:
    
        r8 = (p000X.TMI) r4.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e2, code lost:
    
        if (r0.A0P(r8) == false) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e4, code lost:
    
        r5 = r8.A01;
        r0 = java.lang.Math.max(r0, r5);
        r4.remove(r8);
        r34.A0I("Hit sent do device AnalyticsService for delivery", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f2, code lost:
    
        p000X.C58400TDc.A00();
        r3.A0N();
        r8 = p000X.AnonymousClass001.A0u(1);
        r6 = java.lang.Long.valueOf(r5);
        r8.add(r6);
        r3.A0H("Deleting hit, id", r6);
        r3.A0R(r8);
        r20.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0118, code lost:
    
        if (r7.A0O() == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x011a, code lost:
    
        p000X.C58400TDc.A00();
        r7.A0N();
        r3 = ((p000X.TVA) r7).A00.A09;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x012e, code lost:
    
        if (r3.A00().isEmpty() != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0142, code lost:
    
        if (r7.A00.A00(p000X.AnonymousClass001.A02(p000X.AbstractC58317T9i.A01.A00) * 1000) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0144, code lost:
    
        r5 = (java.lang.String) p000X.AbstractC58317T9i.A0R.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0150, code lost:
    
        if ("BATCH_BY_SESSION".equalsIgnoreCase(r5) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0152, code lost:
    
        r5 = p000X.EnumC56725STi.BATCH_BY_SESSION;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x015d, code lost:
    
        if ("BATCH_BY_TIME".equalsIgnoreCase(r5) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x015f, code lost:
    
        r5 = p000X.EnumC56725STi.BATCH_BY_TIME;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0168, code lost:
    
        if ("BATCH_BY_BRUTE_FORCE".equalsIgnoreCase(r5) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x016a, code lost:
    
        r5 = p000X.EnumC56725STi.BATCH_BY_BRUTE_FORCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0173, code lost:
    
        if ("BATCH_BY_COUNT".equalsIgnoreCase(r5) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0175, code lost:
    
        r5 = p000X.EnumC56725STi.BATCH_BY_COUNT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x017e, code lost:
    
        if ("BATCH_BY_SIZE".equalsIgnoreCase(r5) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0180, code lost:
    
        r5 = p000X.EnumC56725STi.BATCH_BY_SIZE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0183, code lost:
    
        r5 = p000X.EnumC56725STi.NONE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0186, code lost:
    
        r8 = p000X.AbstractC93744aC.A1X(r5, p000X.EnumC56725STi.NONE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0196, code lost:
    
        if ("GZIP".equalsIgnoreCase((java.lang.String) p000X.AbstractC58317T9i.A0S.A00) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0198, code lost:
    
        r5 = p000X.EnumC56724STh.GZIP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x019a, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x019d, code lost:
    
        if (r5 == p000X.EnumC56724STh.GZIP) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01a0, code lost:
    
        r5 = p000X.EnumC56724STh.NONE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01a3, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01a4, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01a7, code lost:
    
        if (r8 == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a9, code lost:
    
        p000X.C1ZW.A07(!r4.isEmpty());
        p000X.TVA.A0E(r7, java.lang.Boolean.valueOf(r13), p000X.ECH.A0s(r4), null, "Uploading batched hits. compression, count", 2);
        r18 = 0;
        r5 = new java.io.ByteArrayOutputStream();
        r12 = p000X.AnonymousClass001.A0t();
        r11 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01d4, code lost:
    
        if (r11.hasNext() == false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01d6, code lost:
    
        r8 = (p000X.TMI) r11.next();
        p000X.C1ZW.A02(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01e5, code lost:
    
        if ((r18 + 1) > r0.intValue()) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e7, code lost:
    
        r3 = p000X.C56684SRn.A01(r8, r7, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ed, code lost:
    
        if (r3 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ef, code lost:
    
        r4 = p000X.TVA.A0B(r7);
        r3 = "Error formatting hit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01f5, code lost:
    
        r4.A0O(r8, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0202, code lost:
    
        r9 = r3.getBytes();
        r10 = r9.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x020f, code lost:
    
        if (r10 <= p000X.AnonymousClass001.A02(p000X.AbstractC58317T9i.A0T.A00)) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0211, code lost:
    
        r4 = p000X.TVA.A0B(r7);
        r3 = "Hit size exceeds the maximum size limit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x021c, code lost:
    
        if (r5.size() <= 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x021e, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x022d, code lost:
    
        if ((r5.size() + r10) > p000X.AnonymousClass001.A02(p000X.AbstractC58317T9i.A0V.A00)) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0233, code lost:
    
        if (r5.size() <= 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0235, code lost:
    
        r5.write(p000X.C56684SRn.A02);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x023a, code lost:
    
        r5.write(r9);
        r18 = r18 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0240, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0241, code lost:
    
        r7.A0K("Failed to write payload when batching hits", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0247, code lost:
    
        if (r18 == 0) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x025b, code lost:
    
        r11 = new java.net.URL(p000X.AbstractC56687SRq.A06(java.lang.String.valueOf((java.lang.String) p000X.AbstractC58317T9i.A0N.A00), p000X.AbstractC58317T9i.A0P.A00));
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0260, code lost:
    
        r10 = r5.toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0264, code lost:
    
        if (r13 == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0266, code lost:
    
        p000X.C1ZW.A02(r10);
        r17 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x026d, code lost:
    
        ((p000X.TVA) r7).A00.A00.getPackageName();
        r4 = new java.io.ByteArrayOutputStream();
        r3 = new java.util.zip.GZIPOutputStream(r4);
        r3.write(r10);
        r3.close();
        r4.close();
        r9 = r4.toByteArray();
        r8 = r9.length;
        r16 = java.lang.Integer.valueOf(r8);
        r3 = r10.length;
        p000X.TVA.A0E(r7, r16, java.lang.Long.valueOf((r8 * 100) / r3), r11, "POST compressed size, ratio %, url", 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02a8, code lost:
    
        if (r8 <= r3) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02aa, code lost:
    
        r7.A0L("Compressed payload is larger then uncompressed. compressed, uncompressed", r16, java.lang.Integer.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02c0, code lost:
    
        if (android.util.Log.isLoggable((java.lang.String) p000X.AbstractC58317T9i.A0D.A00, 2) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02c2, code lost:
    
        r4 = new java.lang.String(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02cf, code lost:
    
        if (r4.length() == 0) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04aa A[Catch: all -> 0x051e, LOOP:4: B:183:0x04a4->B:185:0x04aa, LOOP_END, TRY_LEAVE, TryCatch #18 {all -> 0x051e, blocks: (B:8:0x005f, B:9:0x0073, B:11:0x0081, B:12:0x008c, B:13:0x0095, B:14:0x0099, B:16:0x009f, B:18:0x00ab, B:213:0x050d, B:19:0x00bc, B:21:0x00c8, B:22:0x00ce, B:24:0x00d4, B:26:0x00e4, B:27:0x00f2, B:191:0x04d9, B:28:0x0114, B:30:0x011a, B:32:0x0130, B:34:0x0144, B:36:0x0152, B:37:0x0154, B:52:0x018a, B:54:0x0198, B:55:0x019a, B:63:0x01a9, B:64:0x01d0, B:66:0x01d6, B:68:0x01e7, B:70:0x01ef, B:71:0x01f5, B:72:0x01f8, B:73:0x0202, B:75:0x0211, B:76:0x0218, B:78:0x021e, B:79:0x0220, B:81:0x022f, B:83:0x0235, B:84:0x023a, B:86:0x0241, B:88:0x0249, B:89:0x025b, B:90:0x0260, B:92:0x0266, B:111:0x031c, B:128:0x0346, B:129:0x0351, B:131:0x0364, B:181:0x049c, B:120:0x0330, B:124:0x033a, B:122:0x0335, B:198:0x04e8, B:208:0x04ff, B:207:0x04fc, B:200:0x04ed, B:125:0x033e, B:180:0x0491, B:182:0x04a0, B:183:0x04a4, B:185:0x04aa, B:186:0x04b9, B:210:0x0501, B:132:0x0374, B:133:0x037c, B:135:0x0382, B:137:0x0395, B:138:0x039b, B:139:0x039e, B:142:0x03b3, B:146:0x03c5, B:147:0x03c7, B:149:0x03f3, B:150:0x03f8, B:155:0x041d, B:173:0x0476, B:206:0x04f8, B:177:0x0484, B:178:0x048b, B:148:0x03f0, B:156:0x0421, B:158:0x0429, B:159:0x0431, B:161:0x0440, B:163:0x044a, B:165:0x044f, B:166:0x0461, B:167:0x0466, B:175:0x047b, B:164:0x044d, B:58:0x01a0, B:38:0x0157, B:40:0x015f, B:41:0x0162, B:43:0x016a, B:44:0x016d, B:46:0x0175, B:47:0x0178, B:49:0x0180, B:50:0x0183, B:187:0x04c3, B:212:0x0508, B:151:0x03fe, B:153:0x0411, B:154:0x0414, B:171:0x046f), top: B:245:0x005f, outer: #15, inners: #0, #3, #4, #5, #7, #9, #10, #11, #14, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04fc A[Catch: all -> 0x051e, TryCatch #18 {all -> 0x051e, blocks: (B:8:0x005f, B:9:0x0073, B:11:0x0081, B:12:0x008c, B:13:0x0095, B:14:0x0099, B:16:0x009f, B:18:0x00ab, B:213:0x050d, B:19:0x00bc, B:21:0x00c8, B:22:0x00ce, B:24:0x00d4, B:26:0x00e4, B:27:0x00f2, B:191:0x04d9, B:28:0x0114, B:30:0x011a, B:32:0x0130, B:34:0x0144, B:36:0x0152, B:37:0x0154, B:52:0x018a, B:54:0x0198, B:55:0x019a, B:63:0x01a9, B:64:0x01d0, B:66:0x01d6, B:68:0x01e7, B:70:0x01ef, B:71:0x01f5, B:72:0x01f8, B:73:0x0202, B:75:0x0211, B:76:0x0218, B:78:0x021e, B:79:0x0220, B:81:0x022f, B:83:0x0235, B:84:0x023a, B:86:0x0241, B:88:0x0249, B:89:0x025b, B:90:0x0260, B:92:0x0266, B:111:0x031c, B:128:0x0346, B:129:0x0351, B:131:0x0364, B:181:0x049c, B:120:0x0330, B:124:0x033a, B:122:0x0335, B:198:0x04e8, B:208:0x04ff, B:207:0x04fc, B:200:0x04ed, B:125:0x033e, B:180:0x0491, B:182:0x04a0, B:183:0x04a4, B:185:0x04aa, B:186:0x04b9, B:210:0x0501, B:132:0x0374, B:133:0x037c, B:135:0x0382, B:137:0x0395, B:138:0x039b, B:139:0x039e, B:142:0x03b3, B:146:0x03c5, B:147:0x03c7, B:149:0x03f3, B:150:0x03f8, B:155:0x041d, B:173:0x0476, B:206:0x04f8, B:177:0x0484, B:178:0x048b, B:148:0x03f0, B:156:0x0421, B:158:0x0429, B:159:0x0431, B:161:0x0440, B:163:0x044a, B:165:0x044f, B:166:0x0461, B:167:0x0466, B:175:0x047b, B:164:0x044d, B:58:0x01a0, B:38:0x0157, B:40:0x015f, B:41:0x0162, B:43:0x016a, B:44:0x016d, B:46:0x0175, B:47:0x0178, B:49:0x0180, B:50:0x0183, B:187:0x04c3, B:212:0x0508, B:151:0x03fe, B:153:0x0411, B:154:0x0414, B:171:0x046f), top: B:245:0x005f, outer: #15, inners: #0, #3, #4, #5, #7, #9, #10, #11, #14, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0510 A[EDGE_INSN: B:254:0x0510->B:214:0x0510 BREAK  A[LOOP:0: B:245:0x005f->B:189:0x04c9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r34v0, types: [X.SRo, X.SRq, X.TVA] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.SRp, X.SRq, X.TVA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C56685SRo c56685SRo) {
        ?? r3;
        ?? A0m;
        TMI tmi;
        C58400TDc.A00();
        c56685SRo.A0N();
        TVA.A0F(c56685SRo, "Dispatching a batch of local hits", 2);
        C56682SRl c56682SRl = c56685SRo.A01;
        C58400TDc.A00();
        c56682SRl.A0N();
        boolean zA1S = AnonymousClass001.A1S(c56682SRl.A02);
        C56684SRn c56684SRn = c56685SRo.A06;
        boolean zA0O = c56684SRn.A0O();
        if (!zA1S && !zA0O) {
            TVA.A0F(c56685SRo, "No network or service available. Will retry later", 2);
            return;
        }
        Number number = (Number) AbstractC58317T9i.A0K.A00;
        int iIntValue = number.intValue();
        Number number2 = (Number) AbstractC58317T9i.A0L.A00;
        long jMax = Math.max(iIntValue, number2.intValue());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        long jMax2 = 0;
        loop0: while (true) {
            try {
                r3 = c56685SRo.A02;
                r3.A0N();
                AbstractC058503g.A01(r3.A0O(), -1896096357);
                arrayListA0t.clear();
                try {
                    ArrayList arrayListA0P = r3.A0P(jMax);
                    if (!arrayListA0P.isEmpty()) {
                        c56685SRo.A0H("Hits loaded from store. count", ECH.A0s(arrayListA0P));
                        Iterator it = arrayListA0P.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (((TMI) it.next()).A01 == jMax2) {
                                TVA.A0E(c56685SRo, Long.valueOf(jMax2), ECH.A0s(arrayListA0P), null, "Database contains successfully uploaded hit", 6);
                                break loop0;
                            }
                        }
                    } else {
                        break;
                    }
                    r3.A0N();
                    r3.A0O().setTransactionSuccessful();
                    r3.A0Q();
                } catch (SQLiteException e) {
                    c56685SRo.A0J("Failed to read hits from persisted store", e);
                }
            } catch (Throwable th) {
                C56686SRp c56686SRp = c56685SRo.A02;
                c56686SRp.A0N();
                c56686SRp.A0O().setTransactionSuccessful();
                c56686SRp.A0Q();
                throw th;
            }
        }
        r3.A0N();
        r3.A0O().setTransactionSuccessful();
        r3.A0Q();
        return;
        A0m.add(Long.valueOf(tmi.A01));
    }

    public final void A0O() throws Throwable {
        String str;
        C58400TDc.A00();
        C58400TDc.A00();
        A0N();
        if (!AnonymousClass001.A1U(AbstractC58317T9i.A0C.A00)) {
            TVA.A0F(this, "Service client disabled. Can't dispatch local hits to device AnalyticsService", 5);
        }
        C56682SRl c56682SRl = this.A01;
        C58400TDc.A00();
        c56682SRl.A0N();
        if (c56682SRl.A02 == null) {
            TVA.A0F(this, "Service not connected", 2);
            return;
        }
        C56686SRp c56686SRp = this.A02;
        if (C56686SRp.A00(c56686SRp) == 0) {
            return;
        }
        TVA.A0F(this, "Dispatching local hits to device AnalyticsService", 2);
        while (true) {
            try {
                ArrayList arrayListA0P = c56686SRp.A0P(AnonymousClass001.A01(AbstractC58317T9i.A0K.A00));
                if (arrayListA0P.isEmpty()) {
                    A0P();
                    return;
                }
                while (!arrayListA0P.isEmpty()) {
                    TMI tmi = (TMI) arrayListA0P.get(0);
                    if (!c56682SRl.A0P(tmi)) {
                        A0P();
                        return;
                    }
                    arrayListA0P.remove(tmi);
                    try {
                        long j = tmi.A01;
                        C58400TDc.A00();
                        c56686SRp.A0N();
                        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
                        Long lValueOf = Long.valueOf(j);
                        arrayListA0u.add(lValueOf);
                        c56686SRp.A0H("Deleting hit, id", lValueOf);
                        c56686SRp.A0R(arrayListA0u);
                    } catch (SQLiteException e) {
                        e = e;
                        str = "Failed to remove hit that was send for delivery";
                        A0K(str, e);
                        A02();
                        return;
                    }
                }
            } catch (SQLiteException e2) {
                e = e2;
                str = "Failed to read hits from store";
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0P() {
        long jMin;
        NetworkInfo activeNetworkInfo;
        C58400TDc.A00();
        A0N();
        if (this.A09 || A00() <= 0 || C56686SRp.A00(this.A02) == 0) {
            zzcj zzcjVar = this.A05;
            if (zzcjVar.A01) {
                TRs tRs = zzcjVar.A00;
                C56681SRk c56681SRk = tRs.A0C;
                TRs.A01(c56681SRk);
                TVA.A0F(c56681SRk, "Unregistering connectivity change receiver", 2);
                zzcjVar.A01 = false;
                zzcjVar.A02 = false;
                try {
                    tRs.A00.unregisterReceiver(zzcjVar);
                } catch (IllegalArgumentException e) {
                    C56681SRk c56681SRk2 = tRs.A0C;
                    TRs.A01(c56681SRk2);
                    c56681SRk2.A0K("Failed to unregister the network broadcast receiver", e);
                }
            }
            A02();
            return;
        }
        if (!AnonymousClass001.A1U(AbstractC58317T9i.A05.A00)) {
            zzcj zzcjVar2 = this.A05;
            TRs tRs2 = zzcjVar2.A00;
            TRs.A01(tRs2.A0C);
            TRs.A01(tRs2.A06);
            if (!zzcjVar2.A01) {
                TRs tRs3 = zzcjVar2.A00;
                Context context = tRs3.A00;
                context.registerReceiver(zzcjVar2, new IntentFilter(AnonymousClass000.A00(24)));
                IntentFilter intentFilter = new IntentFilter("com.google.analytics.RADIO_POWERED");
                intentFilter.addCategory(context.getPackageName());
                context.registerReceiver(zzcjVar2, intentFilter);
                try {
                    activeNetworkInfo = ((ConnectivityManager) zzcjVar2.A00.A00.getSystemService("connectivity")).getActiveNetworkInfo();
                } catch (SecurityException unused) {
                }
                if (activeNetworkInfo != null) {
                    boolean z = activeNetworkInfo.isConnected();
                    zzcjVar2.A02 = z;
                    C56681SRk c56681SRk3 = tRs3.A0C;
                    TRs.A01(c56681SRk3);
                    c56681SRk3.A0H("Registering connectivity change receiver. Network connected", Boolean.valueOf(zzcjVar2.A02));
                    zzcjVar2.A01 = true;
                }
            }
            if (!zzcjVar2.A02) {
                A02();
                A01();
                return;
            }
        }
        A01();
        long jA00 = A00();
        C56678SRh c56678SRh = ((TVA) this).A00.A0D;
        TRs.A01(c56678SRh);
        long jA0P = c56678SRh.A0P();
        if (jA0P != 0) {
            jMin = jA00 - Math.abs(System.currentTimeMillis() - jA0P);
            if (jMin <= 0) {
                jMin = Math.min(AnonymousClass001.A07(AbstractC58317T9i.A0H.A00), jA00);
            }
        }
        A0H("Dispatch scheduled (ms)", Long.valueOf(jMin));
        TME tme = this.A03;
        if (tme.A02 == 0) {
            tme.A01(jMin);
            return;
        }
        long jMax = Math.max(1L, jMin + (tme.A02 != 0 ? Math.abs(System.currentTimeMillis() - tme.A02) : 0L));
        if (tme.A02 != 0) {
            if (jMax < 0) {
                tme.A02 = 0L;
                TME.A00(tme).removeCallbacks(tme.A01);
                return;
            }
            TRs tRs4 = tme.A00;
            long jAbs = jMax - Math.abs(System.currentTimeMillis() - tme.A02);
            long j = jAbs >= 0 ? jAbs : 0L;
            Handler handlerA00 = TME.A00(tme);
            Runnable runnable = tme.A01;
            handlerA00.removeCallbacks(runnable);
            if (TME.A00(tme).postDelayed(runnable, j)) {
                return;
            }
            C56681SRk c56681SRk4 = tRs4.A0C;
            TRs.A01(c56681SRk4);
            c56681SRk4.A0K("Failed to adjust delayed post. time", Long.valueOf(j));
        }
    }
}

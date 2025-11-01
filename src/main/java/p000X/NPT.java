package p000X;

import android.net.Uri;
import android.os.Parcel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.p123io.Files;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NPT {
    public static final C28051Cd A0A;
    public static final C28051Cd A0B;
    public static final C28051Cd A0C;
    public static final String A0D;
    public final C48013Ms5 A00;
    public final NNX A01;
    public final NNL A02;
    public final NMI A03;
    public final C0M4 A04;
    public final InterfaceC90164Io A05;
    public final FbSharedPreferences A06;
    public final C49195Nj8 A07;
    public final NKY A08;
    public final NF6 A09;

    static {
        String name = NPT.class.getName();
        C24750yX.A0C(name);
        A0D = name;
        C28051Cd c28051Cd = AbstractC28041Cc.A03;
        A0C = C18O.A0K(c28051Cd.A06(name), "reports");
        A0A = C18O.A0K(c28051Cd.A06(name), "attachments");
        A0B = C18O.A0K(c28051Cd.A06(name), "attachment_meta");
    }

    public NPT() {
        NNX nnx = (NNX) C272118f.A01(132447);
        C49195Nj8 c49195Nj8 = (C49195Nj8) C272118f.A01(132446);
        C48013Ms5 c48013Ms5 = (C48013Ms5) C272118f.A01(132445);
        NNL nnl = (NNL) AbstractC272018e.A05(132417);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        NF6 nf6 = (NF6) C272118f.A01(131586);
        NKY nky = (NKY) AbstractC272018e.A05(132416);
        NMI nmi = (NMI) C272118f.A01(132461);
        this.A01 = nnx;
        this.A07 = c49195Nj8;
        this.A00 = c48013Ms5;
        this.A02 = nnl;
        this.A06 = fbSharedPreferencesA0W;
        this.A09 = nf6;
        this.A05 = C1CO.A08();
        this.A08 = nky;
        this.A03 = nmi;
        this.A04 = C273518x.A00(132460);
    }

    public static long A00(ByteBuffer byteBuffer, int i, int i2) {
        int iA00 = NP5.A00(byteBuffer, i, i2);
        if (iA00 != 0) {
            return byteBuffer.getLong(iA00);
        }
        return 0L;
    }

    public static final void A01(NPT npt, BugReport bugReport, long j) {
        FbSharedPreferences fbSharedPreferences = npt.A06;
        C48c c48cEdit = fbSharedPreferences.edit();
        C28051Cd c28051Cd = A0C;
        c48cEdit.CkF(C18O.A0K(c28051Cd, String.valueOf(bugReport.A06)), bugReport.A09.getPath());
        c48cEdit.commit();
        npt.A09.A00(j, bugReport.A05);
        C1BN.A0G(AbstractC272018e.A05(65552));
        boolean zA1X = C18N.A1X(npt.A05, 36310581238563477L);
        TreeMap treeMapAmS = fbSharedPreferences.AmS(c28051Cd);
        int size = treeMapAmS.size();
        if (zA1X) {
            if (size > 20) {
                while (treeMapAmS.size() > 20) {
                    Map.Entry entryA13 = AnonymousClass001.A13(AnonymousClass001.A10(treeMapAmS));
                    long jA09 = AbstractC93734aB.A09(((C4JC) entryA13.getKey()).A02(c28051Cd));
                    long jLastModified = AnonymousClass001.A0G(AnonymousClass001.A0i(entryA13)).lastModified();
                    Iterator itA10 = AnonymousClass001.A10(treeMapAmS);
                    while (itA10.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                        long jA092 = AbstractC93734aB.A09(((C4JC) entryA132.getKey()).A02(c28051Cd));
                        long jLastModified2 = AnonymousClass001.A0G(AnonymousClass001.A0i(entryA132)).lastModified();
                        if (jLastModified > jLastModified2) {
                            entryA13 = entryA132;
                            jA09 = jA092;
                            jLastModified = jLastModified2;
                        }
                    }
                    A02(npt, entryA13, jA09);
                    C48c c48cEdit2 = fbSharedPreferences.edit();
                    c48cEdit2.Co4((C28051Cd) entryA13.getKey());
                    c48cEdit2.commit();
                    treeMapAmS = fbSharedPreferences.AmS(c28051Cd);
                }
            }
        } else if (size > 20) {
            while (treeMapAmS.size() > 20) {
                Map.Entry entryA133 = AnonymousClass001.A13(AnonymousClass001.A10(treeMapAmS));
                long jA093 = AbstractC93734aB.A09(((C4JC) entryA133.getKey()).A02(c28051Cd));
                Iterator itA102 = AnonymousClass001.A10(treeMapAmS);
                while (itA102.hasNext()) {
                    Map.Entry entryA134 = AnonymousClass001.A13(itA102);
                    long jA094 = AbstractC93734aB.A09(((C4JC) entryA134.getKey()).A02(c28051Cd));
                    if (jA093 > jA094) {
                        entryA133 = entryA134;
                        jA093 = jA094;
                    }
                }
                A02(npt, entryA133, jA093);
                C48c c48cEdit3 = fbSharedPreferences.edit();
                c48cEdit3.Co4((C28051Cd) entryA133.getKey());
                c48cEdit3.commit();
                treeMapAmS = fbSharedPreferences.AmS(c28051Cd);
            }
        }
        TreeMap treeMapAmS2 = fbSharedPreferences.AmS(c28051Cd);
        NNX nnx = npt.A01;
        File[] fileArrListFiles = NNX.A01(AbstractC44810L6p.A0A(AbstractC272018e.A05(65552)), nnx).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        C09U c09u = new C09U(fileArrListFiles);
        while (c09u.hasNext()) {
            File file = (File) c09u.next();
            C4JC c4jcA06 = c28051Cd.A06(file.getName());
            C24750yX.A0C(c4jcA06);
            if (!treeMapAmS2.containsKey(c4jcA06)) {
                nnx.A06(file);
                NMI nmi = npt.A03;
                String strA02 = c4jcA06.A02(c28051Cd);
                C24750yX.A0C(strA02);
                AbstractC44814L6t.A1I(C273418w.A0C(nmi.A00).markEventBuilder(30539800, "clean_up_untracked_files"), "bug_report_id", strA02);
                npt.A02.A03(EnumC46610MHs.A0J);
            }
        }
    }

    public static void A02(NPT npt, Map.Entry entry, long j) {
        NNL nnl = npt.A02;
        EnumC46610MHs enumC46610MHs = EnumC46610MHs.A0E;
        NNL.A01(enumC46610MHs, nnl, null);
        NNL.A00(enumC46610MHs, nnl);
        NNX nnx = npt.A01;
        nnx.A06(new File((String) entry.getValue()));
        NMI.A00(npt.A03).markEventBuilder(30539800, "exceeded_queue_size").annotate("bug_report_id", j).report();
        File fileA04 = nnx.A04(j);
        if (fileA04 != null) {
            nnx.A06(fileA04);
        }
    }

    private final void A03(C28051Cd c28051Cd, C28051Cd c28051Cd2, File file) {
        String[] list;
        File parentFile = file.getParentFile();
        file.delete();
        if (parentFile != null && (list = parentFile.list()) != null && list.length == 0) {
            parentFile.delete();
        }
        C48c c48cEdit = this.A06.edit();
        c48cEdit.Co4(c28051Cd);
        c48cEdit.Cph(c28051Cd2);
        c48cEdit.commit();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(76:222|224|(7:227|423|228|429|(3:428|230|432)(1:431)|430|225)|427|233|(6:236|421|237|436|435|234)|434|240|(2:243|241)|438|244|(2:247|245)|439|248|(1:250)|251|(1:253)|254|(2:425|256)(1:262)|263|(1:265)|266|(1:268)|269|(1:271)|272|(1:274)|275|(1:277)|278|(1:280)|281|(1:283)|284|(1:286)|287|(1:289)|290|(1:292)|293|(1:295)|296|(1:298)|299|(1:301)|302|(1:304)|305|(1:307)|308|(1:310)|311|(1:313)|314|(1:320)(1:318)|319|417|321|416|322|415|(2:324|(2:326|(8:328|(1:330)|331|332|381|(7:383|(1:385)|386|(4:389|(2:391|(2:393|441)(1:442))(0)|394|387)|440|395|396)|397|(5:407|413|408|411|412)(5:401|(2:404|402)|443|405|406)))(2:333|334))(1:335)|336|(2:338|(18:340|(1:342)|347|(1:349)|(1:353)|354|(1:358)|359|(1:363)|364|365|397|(1:399)|407|413|408|411|412)(2:343|344))(1:345)|346|347|(0)|(4:351|353|354|(4:356|358|359|(4:361|363|364|365)(0))(0))(0)|397|(0)|407|413|408|411|412|(3:(1:418)|(1:420)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x071a, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x071b, code lost:
    
        p000X.C18960nH.A08(p000X.NNX.class, "Failed to persist serialized bug report.", r3, new java.lang.Object[0]);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0481 A[Catch: all -> 0x0584, TryCatch #4 {all -> 0x0584, blocks: (B:322:0x0463, B:324:0x0481, B:326:0x0489, B:333:0x04f2, B:334:0x04f6), top: B:416:0x0463 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0502 A[Catch: all -> 0x0581, TryCatch #2 {all -> 0x0581, blocks: (B:328:0x0496, B:330:0x04af, B:331:0x04b1, B:336:0x04f8, B:338:0x0502, B:340:0x050a, B:347:0x0526, B:349:0x0537, B:351:0x053b, B:354:0x0543, B:356:0x055e, B:359:0x0566, B:361:0x0571, B:364:0x0579, B:343:0x051e, B:344:0x0522), top: B:415:0x047f }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0537 A[Catch: all -> 0x0581, TryCatch #2 {all -> 0x0581, blocks: (B:328:0x0496, B:330:0x04af, B:331:0x04b1, B:336:0x04f8, B:338:0x0502, B:340:0x050a, B:347:0x0526, B:349:0x0537, B:351:0x053b, B:354:0x0543, B:356:0x055e, B:359:0x0566, B:361:0x0571, B:364:0x0579, B:343:0x051e, B:344:0x0522), top: B:415:0x047f }] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x053b A[Catch: all -> 0x0581, TryCatch #2 {all -> 0x0581, blocks: (B:328:0x0496, B:330:0x04af, B:331:0x04b1, B:336:0x04f8, B:338:0x0502, B:340:0x050a, B:347:0x0526, B:349:0x0537, B:351:0x053b, B:354:0x0543, B:356:0x055e, B:359:0x0566, B:361:0x0571, B:364:0x0579, B:343:0x051e, B:344:0x0522), top: B:415:0x047f }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x06ba  */
    /* JADX WARN: Type inference failed for: r10v13, types: [X.1UK] */
    /* JADX WARN: Type inference failed for: r8v17, types: [X.4a3, X.Npo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(FbUserSession fbUserSession, NPT npt, BugReport bugReport, File file) throws JSONException {
        String str;
        String strA00;
        ImmutableList immutableList;
        String str2;
        ImmutableList immutableListA0c;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        FN1 fn1;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        ViewerContext viewerContextBO7;
        ViewerContext viewerContextA00;
        String str14;
        String str15;
        boolean z;
        InterfaceC90984Mo interfaceC90984MoCjs;
        ?? r8;
        MX8 mx8;
        int iA01;
        String strA002;
        FN1 fn12;
        String str16 = A0D;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA15 = ECH.A15(AbstractC44812L6r.A0u(bugReport.A0J));
        long length = 0;
        while (itA15.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA15);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String strA0i = AnonymousClass001.A0i(entryA13);
            try {
                jSONObjectA15.put(strA0j, 1);
                String path = C0C4.A04(strA0i).getPath();
                if (path != null) {
                    length += AnonymousClass001.A0G(path).length();
                }
            } catch (JSONException e) {
                C18960nH.A0K(str16, "Failed to add sync attachment to json: %s", e, strA0j);
            }
        }
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        ImmutableMap immutableMapA0u = AbstractC44812L6r.A0u(bugReport.A0I);
        Iterator itA152 = ECH.A15(immutableMapA0u);
        while (itA152.hasNext()) {
            String str17 = (String) AnonymousClass001.A13(itA152).getKey();
            try {
                jSONObjectA152.put(str17, 1);
            } catch (JSONException e2) {
                C18960nH.A0K(str16, "Failed to add async attachment to json: %s", e2, str17);
            }
        }
        Iterator itA153 = ECH.A15(AbstractC44812L6r.A0u(bugReport.A0L));
        long length2 = 0;
        while (itA153.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA153);
            length2 += AnonymousClass001.A0j(entryA132).length() + AnonymousClass001.A0i(entryA132).length();
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC93744aC.A1M(jSONObjectA15, "sync_attachments", mapA0w);
        AbstractC93744aC.A1M(jSONObjectA152, "async_attachments", mapA0w);
        AbstractC44810L6p.A1N("total_sync_attachment_size", mapA0w, length);
        AbstractC44810L6p.A1N("total_misc_info_size", mapA0w, length2);
        NMI nmi = npt.A03;
        String name = file.getName();
        C24750yX.A0C(name);
        int iA00 = AbstractC47097McF.A00(name);
        Iterator itA0t = C18O.A0t(mapA0w);
        while (itA0t.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0t);
            C273418w.A0C(nmi.A00).markerAnnotate(30539777, iA00, strA0h, AbstractC93734aB.A17(strA0h, mapA0w));
        }
        C49195Nj8 c49195Nj8 = npt.A07;
        String strValueOf = String.valueOf(bugReport.A06);
        Parcel parcelObtain = Parcel.obtain();
        C24750yX.A0C(parcelObtain);
        parcelObtain.writeParcelable(bugReport, 0);
        int iDataSize = parcelObtain.dataSize();
        parcelObtain.recycle();
        int i = bugReport.A03;
        NMI nmi2 = (NMI) C273418w.A0D(c49195Nj8.A00);
        String strA003 = AbstractC50862Ofx.A00(StringTreeSet.OFFSET_BASE_ENCODING);
        nmi2.A08(strValueOf, strA003);
        NMI nmi3 = (NMI) C273418w.A0D(c49195Nj8.A00);
        FN1 fn13 = bugReport.A0B;
        if (fn13 == null) {
            fn13 = FN1.A08;
        }
        C273418w.A0C(nmi3.A00).markEventBuilder(30539800, strA003).annotate("bug_report_id", strValueOf).annotate("client_server_join_key", bugReport.A0Y).annotate(Property.SYMBOL_Z_ORDER_SOURCE, fn13.description).annotate("file_size", iDataSize).annotate("is_retry", AnonymousClass001.A1N(i)).annotate("retry_index", i).report();
        ((NMI) C273418w.A0D(c49195Nj8.A00)).A09(strValueOf, "file_size", String.valueOf(iDataSize));
        ((NMI) C273418w.A0D(c49195Nj8.A00)).A09(strValueOf, "is_retry", String.valueOf(AnonymousClass001.A1N(i)));
        ((NMI) C273418w.A0D(c49195Nj8.A00)).A09(strValueOf, "retry_index", String.valueOf(i));
        C0M4 c0m4 = c49195Nj8.A02.A00;
        C48670NFy c48670NFy = (C48670NFy) c0m4.get();
        FN1 fn14 = bugReport.A0B;
        if (fn14 == null) {
            fn14 = FN1.A08;
        }
        String strA04 = C24750yX.A04(fn14.name());
        int i2 = bugReport.A03;
        int iA002 = C48670NFy.A00(strValueOf);
        C0M4 c0m42 = c48670NFy.A02.A00;
        C46218Lu3 c46218Lu3 = (C46218Lu3) c0m42.get();
        c46218Lu3.A05(AbstractC93744aC.A0O(c46218Lu3.A00), strA04, iA002);
        C46218Lu3 c46218Lu32 = (C46218Lu3) c0m42.get();
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c46218Lu32.A00);
        userFlowLoggerA0O.flowAnnotate(L7G.A00(c46218Lu32, userFlowLoggerA0O, iA002), "retries", i2);
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Uri uri = bugReport.A08;
        if (uri != null) {
            try {
                strA00 = Files.A00(AbstractC44814L6t.A0g(uri.toString()), Charset.defaultCharset());
            } catch (IOException e3) {
                e = e3;
                str = "Failed to load file";
                C18960nH.A0I(C49195Nj8.__redex_internal_original_name, str, e);
                strA00 = "";
                c2l6A0v.A0r("log", strA00);
                String strA03 = C24750yX.A03(c2l6A0v);
                ImmutableList immutableListA0S = AbstractC93764aE.A0S(bugReport.A0D);
                ImmutableList immutableListM410of = ImmutableList.m410of();
                immutableList = bugReport.A0H;
                if (immutableList != null) {
                }
                String str18 = bugReport.A0g;
                if (str18 != null) {
                }
                String str19 = bugReport.A0V;
                if (str19 != null) {
                }
                String strValueOf2 = String.valueOf(bugReport.A06);
                String str20 = bugReport.A0Y;
                str2 = bugReport.A0c;
                C24750yX.A0F(immutableListA0S);
                C24750yX.A0F(immutableListM410of);
                BugReportAttachment bugReportAttachment = bugReport.A0Q;
                ImmutableMap immutableMapA0u2 = AbstractC44812L6r.A0u(bugReport.A0J);
                ImmutableMap immutableMapA0u3 = AbstractC44812L6r.A0u(bugReport.A0I);
                immutableListA0c = bugReport.A0G;
                str3 = bugReport.A0Z;
                String str21 = str3;
                if (str3 == null) {
                }
                str4 = bugReport.A0W;
                String str22 = bugReport.A0d;
                str5 = bugReport.A0h;
                str6 = bugReport.A0U;
                str7 = bugReport.A0l;
                str8 = bugReport.A0k;
                fn1 = bugReport.A0B;
                if (fn1 == null) {
                }
                ImmutableMap immutableMapA0u4 = AbstractC44812L6r.A0u(bugReport.A0K);
                boolean zA1T = C18O.A1T(bugReport.A03);
                String str23 = bugReport.A0a;
                String str24 = bugReport.A10;
                String str25 = bugReport.A0T;
                String str26 = bugReport.A0i;
                str9 = bugReport.A0n;
                BugReportExtraData bugReportExtraData = bugReport.A0A;
                int i3 = bugReport.A02;
                int i4 = bugReport.A01;
                int i5 = bugReport.A00;
                str10 = bugReport.A0j;
                String str27 = str10;
                if (str10 == null) {
                }
                str11 = bugReport.A0f;
                String str28 = str11;
                if (str11 == null) {
                }
                str12 = bugReport.A0b;
                if (str12 == null) {
                }
                String str29 = bugReport.A0v;
                String str30 = bugReport.A0w;
                String str31 = bugReport.A0y;
                String str32 = bugReport.A0x;
                Boolean bool = bugReport.A0R;
                ImmutableMap immutableMapA0u5 = AbstractC44812L6r.A0u(bugReport.A0L);
                str13 = bugReport.A0e;
                if (str13 == null) {
                }
                boolean z2 = bugReport.A15;
                String str33 = bugReport.A11;
                String str34 = bugReport.A0X;
                boolean z3 = bugReport.A13;
                AttachmentCounter attachmentCounter = bugReport.A0M;
                AttachmentCounter attachmentCounter2 = bugReport.A0N;
                AttachmentCounter attachmentCounter3 = bugReport.A0O;
                AttachmentCounter attachmentCounter4 = bugReport.A0P;
                String str35 = bugReport.A0o;
                ImmutableList immutableListA0S2 = AbstractC93764aE.A0S(bugReport.A0E);
                C24750yX.A0F(immutableListA0S2);
                ImmutableList immutableListA0S3 = AbstractC93764aE.A0S(bugReport.A0C);
                C24750yX.A0F(immutableListA0S3);
                ImmutableList immutableListA0S4 = AbstractC93764aE.A0S(bugReport.A0F);
                C24750yX.A0F(immutableListA0S4);
                C18P.A1K(immutableListA0S, immutableListM410of);
                C24750yX.A0G(immutableListA0S2, 57);
                C24750yX.A0G(immutableListA0S3, 58);
                C24750yX.A0G(immutableListA0S4, 59);
                MWG mwg = new MWG();
                mwg.A0h = strValueOf2;
                mwg.A0Q = str20;
                mwg.A0J = bugReportAttachment;
                mwg.A0C = immutableMapA0u2;
                mwg.A0B = immutableMapA0u3;
                mwg.A0X = strA03;
                mwg.A0R = str21;
                mwg.A0V = str22;
                mwg.A08 = immutableListA0S2;
                mwg.A07 = immutableListA0S3;
                mwg.A09 = immutableListA0S4;
                if (str2 == null) {
                }
                mwg.A0U = str2;
                mwg.A05 = immutableListA0S;
                mwg.A06 = immutableListM410of;
                if (immutableListA0c == null) {
                }
                mwg.A0A = immutableListA0c;
                if (str4 == null) {
                }
                mwg.A0O = str4;
                if (str5 == null) {
                }
                mwg.A0a = str5;
                if (str6 == null) {
                }
                mwg.A0M = str6;
                mwg.A0N = str;
                mwg.A0Z = str;
                if (str7 == null) {
                }
                mwg.A0e = str7;
                if (str8 == null) {
                }
                mwg.A0d = str8;
                mwg.A04 = fn1;
                mwg.A0D = immutableMapA0u4;
                mwg.A0q = zA1T;
                mwg.A0S = str23;
                mwg.A0m = str24;
                mwg.A0L = str25;
                mwg.A0b = str26;
                if (str9 == null) {
                }
                mwg.A0f = str9;
                mwg.A03 = bugReportExtraData;
                mwg.A02 = i3;
                mwg.A01 = i4;
                mwg.A00 = i5;
                mwg.A0c = str27;
                mwg.A0Y = str28;
                mwg.A0T = str12;
                mwg.A0i = str29;
                mwg.A0j = str30;
                mwg.A0l = str31;
                mwg.A0k = str32;
                mwg.A0K = bool;
                mwg.A0E = immutableMapA0u5;
                mwg.A0W = str13;
                mwg.A0p = z2;
                mwg.A0n = str33;
                mwg.A0P = str34;
                mwg.A0o = z3;
                mwg.A0F = attachmentCounter;
                mwg.A0G = attachmentCounter2;
                mwg.A0H = attachmentCounter3;
                mwg.A0I = attachmentCounter4;
                mwg.A0g = str35;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C0M4 c0m43 = c49195Nj8.A07.A00;
                viewerContextBO7 = ((InterfaceC90234Iy) c0m43.get()).BO7();
                if (viewerContextBO7 == null) {
                    viewerContextA00 = null;
                }
                str14 = null;
                interfaceC90984MoCjs = ((InterfaceC90234Iy) c0m43.get()).Cjs(viewerContextA00);
                ?? r10 = (C1UK) C273418w.A0D(c49195Nj8.A05);
                r8 = (C49515Npo) C273418w.A0D(c49195Nj8.A06);
                mx8 = (MX8) r10.A05(CallerContext.A06(C49195Nj8.class), r8, null, mwg);
                try {
                    if (mx8 == null) {
                    }
                    InterfaceC50529OXa interfaceC50529OXa = (InterfaceC50529OXa) C273418w.A0D(c49195Nj8.A01);
                    if (mx8 != null) {
                    }
                    strA002 = "";
                    interfaceC50529OXa.ATG(bugReport, strA002, iA01);
                    NMI nmi4 = (NMI) C273418w.A0D(c49195Nj8.A00);
                    int i6 = bugReport.A03;
                    fn12 = bugReport.A0B;
                    if (fn12 == null) {
                    }
                    if (mx8 != null) {
                    }
                } catch (Exception e4) {
                    e = e4;
                    str14 = r8;
                    C18960nH.A0H(C49195Nj8.__redex_internal_original_name, "Unable to upload bug report.", e);
                    C273418w.A06(c49195Nj8.A03).softReport(C49195Nj8.__redex_internal_original_name, e);
                    ((InterfaceC50529OXa) C273418w.A0D(c49195Nj8.A01)).ATF(bugReport, e);
                    NMI nmi5 = (NMI) C273418w.A0D(c49195Nj8.A00);
                    int i7 = bugReport.A03;
                    FN1 fn15 = bugReport.A0B;
                    if (fn15 == null) {
                        fn15 = FN1.A08;
                    }
                    str15 = str14;
                    nmi5.A04(fn15, strValueOf, e.getMessage(), str14, iDataSize, i7, false);
                    ((NMI) C273418w.A0D(c49195Nj8.A00)).A0A(strValueOf, "upload_fail_exception", e.toString());
                    ((C48670NFy) c0m4.get()).A02(false, strValueOf, e.getMessage());
                    AbstractC44811L6q.A0z((C28291Dn) C273418w.A0D(c49195Nj8.A04), "com.facebook.bugreporter.BUG_REPORT_UPLOAD_FINISHED_ACTION");
                    if (str15 != null) {
                    }
                    if (C1XO.A00()) {
                    }
                    NNX nnx = npt.A01;
                    C48677NGu c48677NGu = new C48677NGu();
                    c48677NGu.A03(bugReport);
                    c48677NGu.A03 = bugReport.A03 + 1;
                    nnx.A05(new BugReport(c48677NGu));
                    C18960nH.A0O(str16, "Failed to upload bug report reportId=%s. Path: %s Retries:%d", Long.valueOf(bugReport.A06), file.toString(), Integer.valueOf(bugReport.A03));
                    return false;
                }
                if (C1XO.A00()) {
                }
                NNX nnx2 = npt.A01;
                C48677NGu c48677NGu2 = new C48677NGu();
                c48677NGu2.A03(bugReport);
                c48677NGu2.A03 = bugReport.A03 + 1;
                nnx2.A05(new BugReport(c48677NGu2));
                C18960nH.A0O(str16, "Failed to upload bug report reportId=%s. Path: %s Retries:%d", Long.valueOf(bugReport.A06), file.toString(), Integer.valueOf(bugReport.A03));
                return false;
            } catch (URISyntaxException e5) {
                e = e5;
                str = "Invalid file";
                C18960nH.A0I(C49195Nj8.__redex_internal_original_name, str, e);
                strA00 = "";
                c2l6A0v.A0r("log", strA00);
                String strA032 = C24750yX.A03(c2l6A0v);
                ImmutableList immutableListA0S5 = AbstractC93764aE.A0S(bugReport.A0D);
                ImmutableList immutableListM410of2 = ImmutableList.m410of();
                immutableList = bugReport.A0H;
                if (immutableList != null) {
                }
                String str182 = bugReport.A0g;
                if (str182 != null) {
                }
                String str192 = bugReport.A0V;
                if (str192 != null) {
                }
                String strValueOf22 = String.valueOf(bugReport.A06);
                String str202 = bugReport.A0Y;
                str2 = bugReport.A0c;
                C24750yX.A0F(immutableListA0S5);
                C24750yX.A0F(immutableListM410of2);
                BugReportAttachment bugReportAttachment2 = bugReport.A0Q;
                ImmutableMap immutableMapA0u22 = AbstractC44812L6r.A0u(bugReport.A0J);
                ImmutableMap immutableMapA0u32 = AbstractC44812L6r.A0u(bugReport.A0I);
                immutableListA0c = bugReport.A0G;
                str3 = bugReport.A0Z;
                String str212 = str3;
                if (str3 == null) {
                }
                str4 = bugReport.A0W;
                String str222 = bugReport.A0d;
                str5 = bugReport.A0h;
                str6 = bugReport.A0U;
                str7 = bugReport.A0l;
                str8 = bugReport.A0k;
                fn1 = bugReport.A0B;
                if (fn1 == null) {
                }
                ImmutableMap immutableMapA0u42 = AbstractC44812L6r.A0u(bugReport.A0K);
                boolean zA1T2 = C18O.A1T(bugReport.A03);
                String str232 = bugReport.A0a;
                String str242 = bugReport.A10;
                String str252 = bugReport.A0T;
                String str262 = bugReport.A0i;
                str9 = bugReport.A0n;
                BugReportExtraData bugReportExtraData2 = bugReport.A0A;
                int i32 = bugReport.A02;
                int i42 = bugReport.A01;
                int i52 = bugReport.A00;
                str10 = bugReport.A0j;
                String str272 = str10;
                if (str10 == null) {
                }
                str11 = bugReport.A0f;
                String str282 = str11;
                if (str11 == null) {
                }
                str12 = bugReport.A0b;
                if (str12 == null) {
                }
                String str292 = bugReport.A0v;
                String str302 = bugReport.A0w;
                String str312 = bugReport.A0y;
                String str322 = bugReport.A0x;
                Boolean bool2 = bugReport.A0R;
                ImmutableMap immutableMapA0u52 = AbstractC44812L6r.A0u(bugReport.A0L);
                str13 = bugReport.A0e;
                if (str13 == null) {
                }
                boolean z22 = bugReport.A15;
                String str332 = bugReport.A11;
                String str342 = bugReport.A0X;
                boolean z32 = bugReport.A13;
                AttachmentCounter attachmentCounter5 = bugReport.A0M;
                AttachmentCounter attachmentCounter22 = bugReport.A0N;
                AttachmentCounter attachmentCounter32 = bugReport.A0O;
                AttachmentCounter attachmentCounter42 = bugReport.A0P;
                String str352 = bugReport.A0o;
                ImmutableList immutableListA0S22 = AbstractC93764aE.A0S(bugReport.A0E);
                C24750yX.A0F(immutableListA0S22);
                ImmutableList immutableListA0S32 = AbstractC93764aE.A0S(bugReport.A0C);
                C24750yX.A0F(immutableListA0S32);
                ImmutableList immutableListA0S42 = AbstractC93764aE.A0S(bugReport.A0F);
                C24750yX.A0F(immutableListA0S42);
                C18P.A1K(immutableListA0S5, immutableListM410of2);
                C24750yX.A0G(immutableListA0S22, 57);
                C24750yX.A0G(immutableListA0S32, 58);
                C24750yX.A0G(immutableListA0S42, 59);
                MWG mwg2 = new MWG();
                mwg2.A0h = strValueOf22;
                mwg2.A0Q = str202;
                mwg2.A0J = bugReportAttachment2;
                mwg2.A0C = immutableMapA0u22;
                mwg2.A0B = immutableMapA0u32;
                mwg2.A0X = strA032;
                mwg2.A0R = str212;
                mwg2.A0V = str222;
                mwg2.A08 = immutableListA0S22;
                mwg2.A07 = immutableListA0S32;
                mwg2.A09 = immutableListA0S42;
                if (str2 == null) {
                }
                mwg2.A0U = str2;
                mwg2.A05 = immutableListA0S5;
                mwg2.A06 = immutableListM410of2;
                if (immutableListA0c == null) {
                }
                mwg2.A0A = immutableListA0c;
                if (str4 == null) {
                }
                mwg2.A0O = str4;
                if (str5 == null) {
                }
                mwg2.A0a = str5;
                if (str6 == null) {
                }
                mwg2.A0M = str6;
                mwg2.A0N = str;
                mwg2.A0Z = str;
                if (str7 == null) {
                }
                mwg2.A0e = str7;
                if (str8 == null) {
                }
                mwg2.A0d = str8;
                mwg2.A04 = fn1;
                mwg2.A0D = immutableMapA0u42;
                mwg2.A0q = zA1T2;
                mwg2.A0S = str232;
                mwg2.A0m = str242;
                mwg2.A0L = str252;
                mwg2.A0b = str262;
                if (str9 == null) {
                }
                mwg2.A0f = str9;
                mwg2.A03 = bugReportExtraData2;
                mwg2.A02 = i32;
                mwg2.A01 = i42;
                mwg2.A00 = i52;
                mwg2.A0c = str272;
                mwg2.A0Y = str282;
                mwg2.A0T = str12;
                mwg2.A0i = str292;
                mwg2.A0j = str302;
                mwg2.A0l = str312;
                mwg2.A0k = str322;
                mwg2.A0K = bool2;
                mwg2.A0E = immutableMapA0u52;
                mwg2.A0W = str13;
                mwg2.A0p = z22;
                mwg2.A0n = str332;
                mwg2.A0P = str342;
                mwg2.A0o = z32;
                mwg2.A0F = attachmentCounter5;
                mwg2.A0G = attachmentCounter22;
                mwg2.A0H = attachmentCounter32;
                mwg2.A0I = attachmentCounter42;
                mwg2.A0g = str352;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C0M4 c0m432 = c49195Nj8.A07.A00;
                viewerContextBO7 = ((InterfaceC90234Iy) c0m432.get()).BO7();
                if (viewerContextBO7 == null) {
                }
                str14 = null;
                interfaceC90984MoCjs = ((InterfaceC90234Iy) c0m432.get()).Cjs(viewerContextA00);
                ?? r102 = (C1UK) C273418w.A0D(c49195Nj8.A05);
                r8 = (C49515Npo) C273418w.A0D(c49195Nj8.A06);
                mx8 = (MX8) r102.A05(CallerContext.A06(C49195Nj8.class), r8, null, mwg2);
                if (mx8 == null) {
                }
                InterfaceC50529OXa interfaceC50529OXa2 = (InterfaceC50529OXa) C273418w.A0D(c49195Nj8.A01);
                if (mx8 != null) {
                }
                strA002 = "";
                interfaceC50529OXa2.ATG(bugReport, strA002, iA01);
                NMI nmi42 = (NMI) C273418w.A0D(c49195Nj8.A00);
                int i62 = bugReport.A03;
                fn12 = bugReport.A0B;
                if (fn12 == null) {
                }
                if (mx8 != null) {
                }
                if (C1XO.A00()) {
                }
                NNX nnx22 = npt.A01;
                C48677NGu c48677NGu22 = new C48677NGu();
                c48677NGu22.A03(bugReport);
                c48677NGu22.A03 = bugReport.A03 + 1;
                nnx22.A05(new BugReport(c48677NGu22));
                C18960nH.A0O(str16, "Failed to upload bug report reportId=%s. Path: %s Retries:%d", Long.valueOf(bugReport.A06), file.toString(), Integer.valueOf(bugReport.A03));
                return false;
            }
        } else {
            strA00 = "";
        }
        c2l6A0v.A0r("log", strA00);
        String strA0322 = C24750yX.A03(c2l6A0v);
        ImmutableList immutableListA0S52 = AbstractC93764aE.A0S(bugReport.A0D);
        ImmutableList immutableListM410of22 = ImmutableList.m410of();
        immutableList = bugReport.A0H;
        if (immutableList != null) {
            immutableListM410of22 = ImmutableList.copyOf((Collection) immutableList);
        }
        String str1822 = bugReport.A0g;
        String str36 = str1822 != null ? str1822 : "";
        String str1922 = bugReport.A0V;
        String str37 = str1922 != null ? str1922 : "";
        String strValueOf222 = String.valueOf(bugReport.A06);
        String str2022 = bugReport.A0Y;
        str2 = bugReport.A0c;
        C24750yX.A0F(immutableListA0S52);
        C24750yX.A0F(immutableListM410of22);
        BugReportAttachment bugReportAttachment22 = bugReport.A0Q;
        ImmutableMap immutableMapA0u222 = AbstractC44812L6r.A0u(bugReport.A0J);
        ImmutableMap immutableMapA0u322 = AbstractC44812L6r.A0u(bugReport.A0I);
        immutableListA0c = bugReport.A0G;
        str3 = bugReport.A0Z;
        String str2122 = str3;
        if (str3 == null) {
            str2122 = "";
        }
        str4 = bugReport.A0W;
        String str2222 = bugReport.A0d;
        str5 = bugReport.A0h;
        str6 = bugReport.A0U;
        str7 = bugReport.A0l;
        str8 = bugReport.A0k;
        fn1 = bugReport.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        ImmutableMap immutableMapA0u422 = AbstractC44812L6r.A0u(bugReport.A0K);
        boolean zA1T22 = C18O.A1T(bugReport.A03);
        String str2322 = bugReport.A0a;
        String str2422 = bugReport.A10;
        String str2522 = bugReport.A0T;
        String str2622 = bugReport.A0i;
        str9 = bugReport.A0n;
        BugReportExtraData bugReportExtraData22 = bugReport.A0A;
        int i322 = bugReport.A02;
        int i422 = bugReport.A01;
        int i522 = bugReport.A00;
        str10 = bugReport.A0j;
        String str2722 = str10;
        if (str10 == null) {
            str2722 = "";
        }
        str11 = bugReport.A0f;
        String str2822 = str11;
        if (str11 == null) {
            str2822 = "";
        }
        str12 = bugReport.A0b;
        if (str12 == null) {
            str12 = "";
        }
        String str2922 = bugReport.A0v;
        String str3022 = bugReport.A0w;
        String str3122 = bugReport.A0y;
        String str3222 = bugReport.A0x;
        Boolean bool22 = bugReport.A0R;
        ImmutableMap immutableMapA0u522 = AbstractC44812L6r.A0u(bugReport.A0L);
        str13 = bugReport.A0e;
        if (str13 == null) {
            str13 = "";
        }
        boolean z222 = bugReport.A15;
        String str3322 = bugReport.A11;
        String str3422 = bugReport.A0X;
        boolean z322 = bugReport.A13;
        AttachmentCounter attachmentCounter52 = bugReport.A0M;
        AttachmentCounter attachmentCounter222 = bugReport.A0N;
        AttachmentCounter attachmentCounter322 = bugReport.A0O;
        AttachmentCounter attachmentCounter422 = bugReport.A0P;
        String str3522 = bugReport.A0o;
        ImmutableList immutableListA0S222 = AbstractC93764aE.A0S(bugReport.A0E);
        C24750yX.A0F(immutableListA0S222);
        ImmutableList immutableListA0S322 = AbstractC93764aE.A0S(bugReport.A0C);
        C24750yX.A0F(immutableListA0S322);
        ImmutableList immutableListA0S422 = AbstractC93764aE.A0S(bugReport.A0F);
        C24750yX.A0F(immutableListA0S422);
        C18P.A1K(immutableListA0S52, immutableListM410of22);
        C24750yX.A0G(immutableListA0S222, 57);
        C24750yX.A0G(immutableListA0S322, 58);
        C24750yX.A0G(immutableListA0S422, 59);
        MWG mwg22 = new MWG();
        mwg22.A0h = strValueOf222;
        mwg22.A0Q = str2022;
        mwg22.A0J = bugReportAttachment22;
        mwg22.A0C = immutableMapA0u222;
        mwg22.A0B = immutableMapA0u322;
        mwg22.A0X = strA0322;
        mwg22.A0R = str2122;
        mwg22.A0V = str2222;
        mwg22.A08 = immutableListA0S222;
        mwg22.A07 = immutableListA0S322;
        mwg22.A09 = immutableListA0S422;
        if (str2 == null) {
            str2 = "";
        }
        mwg22.A0U = str2;
        mwg22.A05 = immutableListA0S52;
        mwg22.A06 = immutableListM410of22;
        if (immutableListA0c == null) {
            immutableListA0c = C18N.A0c();
        }
        mwg22.A0A = immutableListA0c;
        if (str4 == null) {
            str4 = "";
        }
        mwg22.A0O = str4;
        if (str5 == null) {
            str5 = "";
        }
        mwg22.A0a = str5;
        if (str6 == null) {
            str6 = "";
        }
        mwg22.A0M = str6;
        mwg22.A0N = str37;
        mwg22.A0Z = str36;
        if (str7 == null) {
            str7 = "";
        }
        mwg22.A0e = str7;
        if (str8 == null) {
            str8 = "";
        }
        mwg22.A0d = str8;
        mwg22.A04 = fn1;
        mwg22.A0D = immutableMapA0u422;
        mwg22.A0q = zA1T22;
        mwg22.A0S = str2322;
        mwg22.A0m = str2422;
        mwg22.A0L = str2522;
        mwg22.A0b = str2622;
        if (str9 == null) {
            str9 = "";
        }
        mwg22.A0f = str9;
        mwg22.A03 = bugReportExtraData22;
        mwg22.A02 = i322;
        mwg22.A01 = i422;
        mwg22.A00 = i522;
        mwg22.A0c = str2722;
        mwg22.A0Y = str2822;
        mwg22.A0T = str12;
        mwg22.A0i = str2922;
        mwg22.A0j = str3022;
        mwg22.A0l = str3122;
        mwg22.A0k = str3222;
        mwg22.A0K = bool22;
        mwg22.A0E = immutableMapA0u522;
        mwg22.A0W = str13;
        mwg22.A0p = z222;
        mwg22.A0n = str3322;
        mwg22.A0P = str3422;
        mwg22.A0o = z322;
        mwg22.A0F = attachmentCounter52;
        mwg22.A0G = attachmentCounter222;
        mwg22.A0H = attachmentCounter322;
        mwg22.A0I = attachmentCounter422;
        mwg22.A0g = str3522;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0M4 c0m4322 = c49195Nj8.A07.A00;
        viewerContextBO7 = ((InterfaceC90234Iy) c0m4322.get()).BO7();
        if (viewerContextBO7 == null || C24750yX.areEqual(viewerContextBO7.mUserId, bugReport.A11)) {
            viewerContextA00 = null;
        } else {
            C1B5 c1b5 = new C1B5();
            c1b5.A05 = bugReport.A11;
            c1b5.A01 = bugReport.A0S;
            viewerContextA00 = c1b5.A00();
        }
        str14 = null;
        try {
            interfaceC90984MoCjs = ((InterfaceC90234Iy) c0m4322.get()).Cjs(viewerContextA00);
            try {
                ?? r1022 = (C1UK) C273418w.A0D(c49195Nj8.A05);
                r8 = (C49515Npo) C273418w.A0D(c49195Nj8.A06);
                mx8 = (MX8) r1022.A05(CallerContext.A06(C49195Nj8.class), r8, null, mwg22);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e6) {
            e = e6;
        }
        try {
            if (mx8 == null) {
                str15 = null;
            } else {
                if (!mx8.A00.isPresent()) {
                    throw C18N.A0k();
                }
                Object obj = mx8.A00.get();
                C24750yX.A0C(obj);
                str15 = (String) obj;
                if (str15 != null) {
                    ((InterfaceC50529OXa) C273418w.A0D(c49195Nj8.A01)).DE4(bugReport);
                    NMI nmi6 = (NMI) C273418w.A0D(c49195Nj8.A00);
                    int i8 = bugReport.A03;
                    FN1 fn16 = bugReport.A0B;
                    if (fn16 == null) {
                        fn16 = FN1.A08;
                    }
                    nmi6.A04(fn16, strValueOf, null, str15, iDataSize, i8, true);
                    NMI nmi7 = (NMI) C273418w.A0D(c49195Nj8.A00);
                    int iA003 = AbstractC47097McF.A00(strValueOf);
                    C273418w.A0C(nmi7.A00).markerAnnotate(30539777, iA003, "server_bug_id", str15);
                    C273418w.A0C(nmi7.A00).markerEnd(30539777, iA003, (short) 2);
                    ((C48670NFy) c0m4.get()).A02(true, strValueOf, null);
                    interfaceC90984MoCjs.close();
                    AbstractC44811L6q.A0z((C28291Dn) C273418w.A0D(c49195Nj8.A04), "com.facebook.bugreporter.BUG_REPORT_UPLOAD_FINISHED_ACTION");
                    if (str15 != null) {
                        long j = bugReport.A06;
                        NKY nky = npt.A08;
                        AbstractC93744aC.A0O(nky.A00).flowMarkPoint(NKY.A00(nky, j), "UploadMainBugReport");
                        AbstractC93744aC.A0O(nky.A00).flowEndSuccess(NKY.A00(nky, j));
                        String str38 = bugReport.A0Z;
                        if (str38 == null) {
                            str38 = "";
                        }
                        ImmutableList immutableList2 = bugReport.A0G;
                        boolean z4 = bugReport.A15;
                        String str39 = bugReport.A0Y;
                        C24750yX.A0G(fbUserSession, 0);
                        C48c c48cEdit = npt.A06.edit();
                        Iterator itA154 = ECH.A15(immutableMapA0u);
                        while (itA154.hasNext()) {
                            Map.Entry entryA133 = AnonymousClass001.A13(itA154);
                            String str40 = (String) entryA133.getKey();
                            String str41 = (String) entryA133.getValue();
                            if (immutableList2 != null) {
                                z = true;
                                if (!immutableList2.contains(str40)) {
                                    z = false;
                                }
                            }
                            c48cEdit.CkF(C18O.A0K(A0A.A06(str15), str40), str41);
                            C4JC c4jcA06 = A0B.A06(str15).A06(str40);
                            C24750yX.A0C(c4jcA06);
                            c48cEdit.CkF(C18O.A0K(c4jcA06, FalcoACSProvider.CONFIG_ID), str38);
                            c48cEdit.CkF(C18O.A0K(c4jcA06, "report_id"), str15);
                            c48cEdit.CkF(C18O.A0K(c4jcA06, "filename"), str40);
                            c48cEdit.putBoolean(C18O.A0K(c4jcA06, "is_sessionless"), z4);
                            c48cEdit.putBoolean(C18O.A0K(c4jcA06, "is_user_generated"), z);
                            c48cEdit.CkF(C18O.A0K(c4jcA06, "client_server_join_key"), str39);
                        }
                        c48cEdit.commit();
                        npt.A01.A06(file);
                        return true;
                    }
                    if (!C1XO.A00() || bugReport.A03 < 5) {
                        NNX nnx222 = npt.A01;
                        C48677NGu c48677NGu222 = new C48677NGu();
                        c48677NGu222.A03(bugReport);
                        c48677NGu222.A03 = bugReport.A03 + 1;
                        nnx222.A05(new BugReport(c48677NGu222));
                        C18960nH.A0O(str16, "Failed to upload bug report reportId=%s. Path: %s Retries:%d", Long.valueOf(bugReport.A06), file.toString(), Integer.valueOf(bugReport.A03));
                        return false;
                    }
                    C4GG c4ggA0e = C18N.A0e((ImmutableCollection) AbstractC44812L6r.A0u(bugReport.A0I).values());
                    while (c4ggA0e.hasNext()) {
                        AbstractC44811L6q.A1O(AnonymousClass001.A0h(c4ggA0e));
                    }
                    npt.A01.A06(file);
                    NNL nnl = npt.A02;
                    EnumC46610MHs enumC46610MHs = EnumC46610MHs.A0F;
                    NNL.A01(enumC46610MHs, nnl, null);
                    NNL.A00(enumC46610MHs, nnl);
                    NKY nky2 = npt.A08;
                    AbstractC93744aC.A0O(nky2.A00).flowEndSuccess(NKY.A00(nky2, bugReport.A06));
                    return true;
                }
            }
            InterfaceC50529OXa interfaceC50529OXa22 = (InterfaceC50529OXa) C273418w.A0D(c49195Nj8.A01);
            if (mx8 != null) {
                if (mx8.A00.isPresent()) {
                    throw C18N.A0k();
                }
                Object obj2 = mx8.A01.get();
                C24750yX.A0C(obj2);
                iA01 = AnonymousClass001.A01(obj2);
                strA002 = mx8.A00();
                if (strA002 == null) {
                }
                interfaceC50529OXa22.ATG(bugReport, strA002, iA01);
                NMI nmi422 = (NMI) C273418w.A0D(c49195Nj8.A00);
                int i622 = bugReport.A03;
                fn12 = bugReport.A0B;
                if (fn12 == null) {
                    fn12 = FN1.A08;
                }
                if (mx8 != null || (strA00 = mx8.A00()) == null) {
                    String strA004 = "";
                }
                nmi422.A04(fn12, strValueOf, strA004, str15, iDataSize, i622, false);
                NMI nmi8 = (NMI) C273418w.A0D(c49195Nj8.A00);
                if (mx8 != null || (strA00 = mx8.A00()) == null) {
                    String strA005 = "";
                }
                nmi8.A0A(strValueOf, "upload_fail_network", strA005);
                C48670NFy c48670NFy2 = (C48670NFy) c0m4.get();
                if (mx8 != null || (strA00 = mx8.A00()) == null) {
                    String strA006 = "";
                }
                c48670NFy2.A02(false, strValueOf, strA006);
                interfaceC90984MoCjs.close();
                if (C1XO.A00()) {
                }
                NNX nnx2222 = npt.A01;
                C48677NGu c48677NGu2222 = new C48677NGu();
                c48677NGu2222.A03(bugReport);
                c48677NGu2222.A03 = bugReport.A03 + 1;
                nnx2222.A05(new BugReport(c48677NGu2222));
                C18960nH.A0O(str16, "Failed to upload bug report reportId=%s. Path: %s Retries:%d", Long.valueOf(bugReport.A06), file.toString(), Integer.valueOf(bugReport.A03));
                return false;
            }
            iA01 = 0;
            strA002 = "";
            interfaceC50529OXa22.ATG(bugReport, strA002, iA01);
            NMI nmi4222 = (NMI) C273418w.A0D(c49195Nj8.A00);
            int i6222 = bugReport.A03;
            fn12 = bugReport.A0B;
            if (fn12 == null) {
            }
            if (mx8 != null) {
                String strA0042 = "";
                nmi4222.A04(fn12, strValueOf, strA0042, str15, iDataSize, i6222, false);
                NMI nmi82 = (NMI) C273418w.A0D(c49195Nj8.A00);
                if (mx8 != null) {
                    String strA0052 = "";
                    nmi82.A0A(strValueOf, "upload_fail_network", strA0052);
                    C48670NFy c48670NFy22 = (C48670NFy) c0m4.get();
                    if (mx8 != null) {
                        String strA0062 = "";
                        c48670NFy22.A02(false, strValueOf, strA0062);
                        interfaceC90984MoCjs.close();
                    }
                }
            }
            if (C1XO.A00()) {
            }
            NNX nnx22222 = npt.A01;
            C48677NGu c48677NGu22222 = new C48677NGu();
            c48677NGu22222.A03(bugReport);
            c48677NGu22222.A03 = bugReport.A03 + 1;
            nnx22222.A05(new BugReport(c48677NGu22222));
            C18960nH.A0O(str16, "Failed to upload bug report reportId=%s. Path: %s Retries:%d", Long.valueOf(bugReport.A06), file.toString(), Integer.valueOf(bugReport.A03));
            return false;
        } catch (Throwable th2) {
            th = th2;
            str14 = r8;
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x040c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A05(NPT npt) {
        boolean z;
        File fileA0g;
        File fileA01;
        boolean z2;
        Boolean boolValueOf;
        String str;
        File file;
        C0M4 c0m4;
        FbSharedPreferences fbSharedPreferences = npt.A06;
        C28051Cd c28051Cd = A0A;
        TreeMap treeMapAmS = fbSharedPreferences.AmS(c28051Cd);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA10 = AnonymousClass001.A10(treeMapAmS);
        int i = 0;
        loop0: while (true) {
            z = true;
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                C28051Cd c28051Cd2 = (C28051Cd) entryA13.getKey();
                Object value = entryA13.getValue();
                String strA02 = c28051Cd2.A02(c28051Cd);
                C24750yX.A0C(strA02);
                C4JC c4jcA06 = A0B.A06(strA02);
                C24750yX.A0C(c4jcA06);
                C28051Cd c28051Cd3 = (C28051Cd) c4jcA06;
                String strBGH = fbSharedPreferences.BGH(C18O.A0K(c28051Cd3, FalcoACSProvider.CONFIG_ID));
                String strBGH2 = fbSharedPreferences.BGH(C18O.A0K(c28051Cd3, "report_id"));
                int iAtr = fbSharedPreferences.Atr(C18O.A0K(c28051Cd3, "retry_num"), 0);
                String strBGH3 = fbSharedPreferences.BGH(C18O.A0K(c28051Cd3, "filename"));
                boolean zAc7 = fbSharedPreferences.Ac7(C18O.A0K(c28051Cd3, "is_sessionless"), true);
                String strBGH4 = fbSharedPreferences.BGH(C18O.A0K(c28051Cd3, "client_server_join_key"));
                boolean zAc72 = fbSharedPreferences.Ac7(C18O.A0K(c28051Cd3, "is_user_generated"), false);
                String str2 = (String) value;
                if (strBGH2 == null || strBGH3 == null || str2 == null || strBGH == null) {
                    npt.A02.A03(EnumC46610MHs.A05);
                    C48c c48cEdit = fbSharedPreferences.edit();
                    c48cEdit.Co4(c28051Cd2);
                    c48cEdit.Cph(c28051Cd3);
                    c48cEdit.commit();
                } else {
                    NMI nmi = npt.A03;
                    int iHashCode = AbstractC10760Rg.A0Z(strBGH2, strBGH3).hashCode();
                    C273418w.A0C(nmi.A00).markerStart(30539778, iHashCode, false);
                    C273418w.A0C(nmi.A00).markerAnnotate(30539778, iHashCode, "bug_report_id", strBGH2);
                    C273418w.A0C(nmi.A00).markerAnnotate(30539778, iHashCode, "file_name", strBGH3);
                    C1BN.A0G(AbstractC272018e.A05(65552));
                    HashMap mapA0q = AbstractC44811L6q.A0q("report_id", strBGH2);
                    mapA0q.put("file_name", strBGH3);
                    mapA0q.put("file_path", str2);
                    mapA0q.put(FalcoACSProvider.CONFIG_ID, strBGH);
                    AbstractC44810L6p.A1O("is_sessionless", mapA0q, zAc7);
                    AbstractC44810L6p.A1M("retry_num", mapA0q, iAtr);
                    AbstractC44810L6p.A1O("is_user_generated", mapA0q, zAc72);
                    if (strBGH4 != null) {
                        mapA0q.put("client_server_join_key", strBGH4);
                    }
                    int iHashCode2 = AbstractC10760Rg.A0Z(strBGH2, strBGH3).hashCode();
                    Iterator itA0t = C18O.A0t(mapA0q);
                    while (itA0t.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(itA0t);
                        C273418w.A0C(nmi.A00).markerAnnotate(30539778, iHashCode2, strA0h, AbstractC93734aB.A17(strA0h, mapA0q));
                    }
                    try {
                        fileA0g = AbstractC44814L6t.A0g(str2);
                    } catch (Exception e) {
                        nmi.A0B(strBGH2, strBGH3, e);
                        C18960nH.A0K(A0D, "Ignoring invalid debug attachment: %s", e, strBGH3);
                        C48c c48cEdit2 = fbSharedPreferences.edit();
                        c48cEdit2.Co4(c28051Cd2);
                        c48cEdit2.Cph(c28051Cd3);
                        c48cEdit2.commit();
                    }
                    if (!fileA0g.exists()) {
                        nmi.A0B(strBGH2, strBGH3, AnonymousClass001.A0H("Attachment file does not exist"));
                    } else if (fileA0g.isDirectory()) {
                        nmi.A0B(strBGH2, strBGH3, AnonymousClass001.A0H("Attachment is a directory"));
                        npt.A03(c28051Cd2, c28051Cd3, fileA0g);
                    } else if (fileA0g.length() == 0) {
                        nmi.A0B(strBGH2, strBGH3, AnonymousClass001.A0H("Attachment is empty"));
                        npt.A03(c28051Cd2, c28051Cd3, fileA0g);
                    } else {
                        C273418w.A0C(nmi.A00).markerAnnotate(30539778, AbstractC10760Rg.A0Z(strBGH2, strBGH3).hashCode(), "file_size", String.valueOf(fileA0g.length()));
                        C0M4 c0m42 = npt.A04;
                        C48670NFy c48670NFy = (C48670NFy) c0m42.get();
                        int iHashCode3 = AbstractC10760Rg.A0Z(strBGH2, strBGH3).hashCode();
                        C0M4 c0m43 = c48670NFy.A01.A00;
                        C46217Lu2 c46217Lu2 = (C46217Lu2) c0m43.get();
                        c46217Lu2.A05(AbstractC93744aC.A0O(c46217Lu2.A00), "bug_report_retry_manager", iHashCode3);
                        C46217Lu2 c46217Lu22 = (C46217Lu2) c0m43.get();
                        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c46217Lu22.A00);
                        userFlowLoggerA0O.flowAnnotate(L7G.A00(c46217Lu22, userFlowLoggerA0O, iHashCode3), "retries", iAtr);
                        try {
                            String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(strBGH3);
                            fileA01 = (contentTypeFor == null || C24750yX.A0W("video/", 1, contentTypeFor) || C24750yX.A0W("image/", 1, contentTypeFor)) ? fileA0g : C18N.A1X(npt.A05, 36310581239546524L) ? AbstractC48463N6d.A01(fileA0g) : AbstractC48463N6d.A00(fileA0g);
                        } catch (IOException e2) {
                            npt.A02.A04(EnumC46610MHs.A02, strBGH3, strBGH2, fileA0g.length());
                            C18960nH.A0O(A0D, "Failed to compress attachment %s: %s", fileA0g.getName(), e2);
                            fileA01 = fileA0g;
                        }
                        if (C18N.A0B(npt.A05, 36592056215339373L) > 0) {
                            List<File> listA00 = AbstractC47096McE.A00(fileA01, new C22373AkZ(strBGH3, 4), false);
                            ArrayList arrayListA1R = AnonymousClass177.A1R(listA00);
                            for (File file2 : listA00) {
                                AbstractC22356AkH.A1V(file2.getName(), file2, arrayListA1R);
                            }
                            int size = arrayListA1R.size();
                            List listA07 = arrayListA1R;
                            if (size <= 1) {
                                listA07 = C24750yX.A07(C18N.A17(strBGH3, fileA01));
                            }
                            Iterator it = listA07.iterator();
                            while (true) {
                                z2 = true;
                                while (it.hasNext()) {
                                    C03R c03rA12 = AbstractC22353AkE.A12(it);
                                    str = (String) c03rA12.first;
                                    file = (File) c03rA12.second;
                                    if (z2) {
                                        C48013Ms5 c48013Ms5 = npt.A00;
                                        C24750yX.A0G(str, 1);
                                        C24750yX.A0G(file, 2);
                                        MUm mUm = new MUm();
                                        mUm.A02 = strBGH;
                                        mUm.A03 = strBGH2;
                                        mUm.A01 = str;
                                        mUm.A00 = file;
                                        mUm.A04 = zAc7;
                                        mUm.A05 = zAc72;
                                        AbstractC44810L6p.A1I(AbstractC272018e.A05(65552));
                                        try {
                                            c0m4 = c48013Ms5.A00.A00;
                                            AbstractC44814L6t.A1I(C273418w.A0C(AbstractC44813L6s.A0D(c0m4).A00).markEventBuilder(30539800, "upload_attachment_start").annotate("file_name", str).annotate("file_size", file.length()).annotate("server_bug_id", strBGH2), "client_server_join_key", strBGH4);
                                            Boolean bool = (Boolean) ((C1UK) C273418w.A0D(c48013Ms5.A01)).A05(null, (C49454Noa) C273418w.A0D(c48013Ms5.A02), null, mUm);
                                            if (bool == null || !bool.booleanValue()) {
                                                AbstractC44813L6s.A0D(c0m4).A07(strBGH2, file.length(), str, "server failure", false);
                                                NMI nmiA0D = AbstractC44813L6s.A0D(c0m4);
                                                MM0 mm0 = new MM0("server failure");
                                                mm0.message = "server failure";
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                nmiA0D.A0B(strBGH2, str, mm0);
                                            }
                                        } catch (Exception e3) {
                                            String simpleName = C48013Ms5.class.getSimpleName();
                                            C24750yX.A0C(simpleName);
                                            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Unable to upload attachment: %s", str);
                                            C24750yX.A0C(strLocaleSafe);
                                            NHJ.A02(simpleName, strLocaleSafe, e3);
                                            C0M4 c0m44 = c48013Ms5.A00.A00;
                                            AbstractC44813L6s.A0D(c0m44).A07(strBGH2, file.length(), str, e3.getMessage(), false);
                                            AbstractC44813L6s.A0D(c0m44).A0B(strBGH2, str, e3);
                                        }
                                    }
                                    z2 = false;
                                }
                                AbstractC44813L6s.A0D(c0m4).A07(strBGH2, file.length(), str, null, true);
                                C273418w.A0C(AbstractC44813L6s.A0D(c0m4).A00).markerEnd(30539778, AbstractC10760Rg.A0Z(strBGH2, str).hashCode(), (short) 2);
                            }
                            C48670NFy c48670NFy2 = (C48670NFy) c0m42.get();
                            int iHashCode4 = AbstractC10760Rg.A0Z(strBGH2, strBGH3).hashCode();
                            C46217Lu2 c46217Lu23 = (C46217Lu2) C273418w.A0D(c48670NFy2.A01);
                            if (z2) {
                                UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c46217Lu23.A00);
                                userFlowLoggerA0O2.flowEndSuccess(L7G.A00(c46217Lu23, userFlowLoggerA0O2, iHashCode4));
                                i++;
                                if (iAtr != 0) {
                                    npt.A02.A04(EnumC46610MHs.A06, strBGH3, strBGH2, fileA0g.length());
                                }
                                npt.A03(c28051Cd2, c28051Cd3, fileA0g);
                            } else {
                                UserFlowLogger userFlowLoggerA0O3 = AbstractC93744aC.A0O(c46217Lu23.A00);
                                userFlowLoggerA0O3.flowEndFail(L7G.A00(c46217Lu23, userFlowLoggerA0O3, iHashCode4), StrictModeDI.empty, null);
                                if (iAtr >= 7) {
                                    npt.A03(c28051Cd2, c28051Cd3, fileA0g);
                                    npt.A02.A04(EnumC46610MHs.A04, strBGH3, strBGH2, fileA0g.length());
                                } else {
                                    C18O.A1H(fbSharedPreferences.edit(), C18O.A0K(c28051Cd3, "retry_num"), iAtr);
                                    C18960nH.A0O(A0D, "Failed to upload bug report attachment. Path: %s", fileA0g.getPath());
                                }
                            }
                            Boolean bool2 = (Boolean) mapA0w.get(strBGH2);
                            if (bool2 == null) {
                                boolValueOf = Boolean.valueOf(z2);
                            } else if (bool2.booleanValue()) {
                                boolean z3 = z2;
                                boolValueOf = Boolean.valueOf(z3);
                            }
                            mapA0w.put(strBGH2, boolValueOf);
                            if (!z || !z2) {
                                z = false;
                            }
                        }
                    }
                    C48c c48cEdit3 = fbSharedPreferences.edit();
                    c48cEdit3.Co4(c28051Cd2);
                    c48cEdit3.Cph(c28051Cd3);
                    c48cEdit3.commit();
                }
            }
        }
        if (z) {
            C273418w.A0C(npt.A03.A00).markEventBuilder(30539800, "all_attachments_uploaded").annotate("num_attachments", i).report();
        }
        Iterator itA102 = AnonymousClass001.A10(mapA0w);
        while (itA102.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA102);
            String strA0j = AnonymousClass001.A0j(entryA132);
            if (AnonymousClass001.A1U(entryA132.getValue())) {
                NMI nmi2 = npt.A03;
                C24750yX.A0G(strA0j, 0);
                AbstractC44814L6t.A1I(C273418w.A0C(nmi2.A00).markEventBuilder(30539800, "bug_report_attachments_uploaded"), "bug_report_id", strA0j);
            }
        }
        return z;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:201|376|202|(1:204)(1:206)|205|374|207|(1:317)(31:210|b9|214|(1:216)(1:224)|217|(1:219)(1:223)|220|(3:222|368|225)(1:226)|227|(1:229)|230|(1:232)(1:238)|233|(2:237|239)|240|(1:244)|245|(1:247)|248|(1:250)|251|(1:253)|254|(1:256)(1:262)|257|(2:261|263)|264|(1:268)|269|(13:289|291|(1:293)(1:309)|294|(1:296)(1:308)|297|(1:299)(1:307)|300|(1:302)|303|(1:305)|306|310)(4:273|(18:275|378|276|(4:279|(2:281|387)(2:282|386)|283|277)|385|(2:285|290)(0)|291|(0)(0)|294|(0)(0)|297|(0)(0)|300|(0)|303|(0)|306|310)(1:288)|316|380)|(2:384|343))|372|318|(2:332|(1:334)(4:340|(1:336)|(1:384)(1:383)|343))(1:328)|335|336|(0)(0)|343|199) */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x044b, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x044c, code lost:
    
        p000X.C18960nH.A08(p000X.NNX.class, "Failed to release the file reader!", r3, new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:289:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x038a A[Catch: IOException -> 0x0414, all -> 0x0491, TryCatch #12 {IOException -> 0x0414, all -> 0x0491, blocks: (B:207:0x0091, B:210:0x00a1, B:211:0x00b9, B:214:0x00bf, B:216:0x00e7, B:217:0x00eb, B:219:0x00f4, B:220:0x00f8, B:225:0x014e, B:227:0x015b, B:229:0x016c, B:230:0x0170, B:232:0x017a, B:233:0x017e, B:235:0x01a1, B:240:0x01ab, B:242:0x01de, B:245:0x01e5, B:247:0x022c, B:248:0x0230, B:250:0x023b, B:251:0x023f, B:253:0x024a, B:254:0x024e, B:256:0x0258, B:257:0x025c, B:259:0x02b3, B:264:0x02bd, B:266:0x02d0, B:269:0x02d7, B:271:0x02f3, B:273:0x02fa, B:275:0x0300, B:276:0x0302, B:279:0x030d, B:281:0x0317, B:283:0x0324, B:282:0x031b, B:290:0x0340, B:291:0x0344, B:293:0x038a, B:294:0x038e, B:296:0x0398, B:297:0x039c, B:299:0x03b2, B:300:0x03b6, B:302:0x03c2, B:303:0x03c6, B:305:0x03d2, B:306:0x03d6, B:287:0x032b, B:316:0x03fd, B:315:0x03f7, B:288:0x0333, B:226:0x0151, B:317:0x03fe), top: B:374:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0398 A[Catch: IOException -> 0x0414, all -> 0x0491, TryCatch #12 {IOException -> 0x0414, all -> 0x0491, blocks: (B:207:0x0091, B:210:0x00a1, B:211:0x00b9, B:214:0x00bf, B:216:0x00e7, B:217:0x00eb, B:219:0x00f4, B:220:0x00f8, B:225:0x014e, B:227:0x015b, B:229:0x016c, B:230:0x0170, B:232:0x017a, B:233:0x017e, B:235:0x01a1, B:240:0x01ab, B:242:0x01de, B:245:0x01e5, B:247:0x022c, B:248:0x0230, B:250:0x023b, B:251:0x023f, B:253:0x024a, B:254:0x024e, B:256:0x0258, B:257:0x025c, B:259:0x02b3, B:264:0x02bd, B:266:0x02d0, B:269:0x02d7, B:271:0x02f3, B:273:0x02fa, B:275:0x0300, B:276:0x0302, B:279:0x030d, B:281:0x0317, B:283:0x0324, B:282:0x031b, B:290:0x0340, B:291:0x0344, B:293:0x038a, B:294:0x038e, B:296:0x0398, B:297:0x039c, B:299:0x03b2, B:300:0x03b6, B:302:0x03c2, B:303:0x03c6, B:305:0x03d2, B:306:0x03d6, B:287:0x032b, B:316:0x03fd, B:315:0x03f7, B:288:0x0333, B:226:0x0151, B:317:0x03fe), top: B:374:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03b2 A[Catch: IOException -> 0x0414, all -> 0x0491, TryCatch #12 {IOException -> 0x0414, all -> 0x0491, blocks: (B:207:0x0091, B:210:0x00a1, B:211:0x00b9, B:214:0x00bf, B:216:0x00e7, B:217:0x00eb, B:219:0x00f4, B:220:0x00f8, B:225:0x014e, B:227:0x015b, B:229:0x016c, B:230:0x0170, B:232:0x017a, B:233:0x017e, B:235:0x01a1, B:240:0x01ab, B:242:0x01de, B:245:0x01e5, B:247:0x022c, B:248:0x0230, B:250:0x023b, B:251:0x023f, B:253:0x024a, B:254:0x024e, B:256:0x0258, B:257:0x025c, B:259:0x02b3, B:264:0x02bd, B:266:0x02d0, B:269:0x02d7, B:271:0x02f3, B:273:0x02fa, B:275:0x0300, B:276:0x0302, B:279:0x030d, B:281:0x0317, B:283:0x0324, B:282:0x031b, B:290:0x0340, B:291:0x0344, B:293:0x038a, B:294:0x038e, B:296:0x0398, B:297:0x039c, B:299:0x03b2, B:300:0x03b6, B:302:0x03c2, B:303:0x03c6, B:305:0x03d2, B:306:0x03d6, B:287:0x032b, B:316:0x03fd, B:315:0x03f7, B:288:0x0333, B:226:0x0151, B:317:0x03fe), top: B:374:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03c2 A[Catch: IOException -> 0x0414, all -> 0x0491, TryCatch #12 {IOException -> 0x0414, all -> 0x0491, blocks: (B:207:0x0091, B:210:0x00a1, B:211:0x00b9, B:214:0x00bf, B:216:0x00e7, B:217:0x00eb, B:219:0x00f4, B:220:0x00f8, B:225:0x014e, B:227:0x015b, B:229:0x016c, B:230:0x0170, B:232:0x017a, B:233:0x017e, B:235:0x01a1, B:240:0x01ab, B:242:0x01de, B:245:0x01e5, B:247:0x022c, B:248:0x0230, B:250:0x023b, B:251:0x023f, B:253:0x024a, B:254:0x024e, B:256:0x0258, B:257:0x025c, B:259:0x02b3, B:264:0x02bd, B:266:0x02d0, B:269:0x02d7, B:271:0x02f3, B:273:0x02fa, B:275:0x0300, B:276:0x0302, B:279:0x030d, B:281:0x0317, B:283:0x0324, B:282:0x031b, B:290:0x0340, B:291:0x0344, B:293:0x038a, B:294:0x038e, B:296:0x0398, B:297:0x039c, B:299:0x03b2, B:300:0x03b6, B:302:0x03c2, B:303:0x03c6, B:305:0x03d2, B:306:0x03d6, B:287:0x032b, B:316:0x03fd, B:315:0x03f7, B:288:0x0333, B:226:0x0151, B:317:0x03fe), top: B:374:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03d2 A[Catch: IOException -> 0x0414, all -> 0x0491, TryCatch #12 {IOException -> 0x0414, all -> 0x0491, blocks: (B:207:0x0091, B:210:0x00a1, B:211:0x00b9, B:214:0x00bf, B:216:0x00e7, B:217:0x00eb, B:219:0x00f4, B:220:0x00f8, B:225:0x014e, B:227:0x015b, B:229:0x016c, B:230:0x0170, B:232:0x017a, B:233:0x017e, B:235:0x01a1, B:240:0x01ab, B:242:0x01de, B:245:0x01e5, B:247:0x022c, B:248:0x0230, B:250:0x023b, B:251:0x023f, B:253:0x024a, B:254:0x024e, B:256:0x0258, B:257:0x025c, B:259:0x02b3, B:264:0x02bd, B:266:0x02d0, B:269:0x02d7, B:271:0x02f3, B:273:0x02fa, B:275:0x0300, B:276:0x0302, B:279:0x030d, B:281:0x0317, B:283:0x0324, B:282:0x031b, B:290:0x0340, B:291:0x0344, B:293:0x038a, B:294:0x038e, B:296:0x0398, B:297:0x039c, B:299:0x03b2, B:300:0x03b6, B:302:0x03c2, B:303:0x03c6, B:305:0x03d2, B:306:0x03d6, B:287:0x032b, B:316:0x03fd, B:315:0x03f7, B:288:0x0333, B:226:0x0151, B:317:0x03fe), top: B:374:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0476 A[ADDED_TO_REGION, EDGE_INSN: B:338:0x0476->B:382:? BREAK  A[LOOP:1: B:199:0x0013->B:343:0x048d]] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x048d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A06() throws Throwable {
        boolean z;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        NNL nnl;
        EnumC46610MHs enumC46610MHs;
        File fileA0F;
        C0M4 c0m4;
        int length;
        byte[] bArr;
        int i;
        int iPosition;
        ImmutableList immutableListCopyOf;
        int i2;
        FbSharedPreferences fbSharedPreferences = this.A06;
        Iterator itA10 = AnonymousClass001.A10(fbSharedPreferences.AmS(A0C));
        while (true) {
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                C28051Cd c28051Cd = (C28051Cd) entryA13.getKey();
                File fileA0G = AnonymousClass001.A0G(AnonymousClass001.A0i(entryA13));
                FbUserSession fbUserSessionA03 = C1BN.A03();
                C24750yX.A0G(fbUserSessionA03, 0);
                boolean zA04 = true;
                String name = fileA0G.getName();
                NMI nmi = this.A03;
                C24750yX.A0F(name);
                C24750yX.A0G(name, 0);
                C273418w.A0C(nmi.A00).markerStart(30539777, AbstractC47097McF.A00(name), false);
                nmi.A08(name, "retrieve_report_start");
                NNX nnx = this.A01;
                String name2 = fileA0G.getName();
                BugReport bugReport = null;
                try {
                    fileA0F = AnonymousClass001.A0F(fileA0G, "SerializedBugReport");
                    c0m4 = nnx.A01.A00;
                    NMI nmiA0D = AbstractC44813L6s.A0D(c0m4);
                    C24750yX.A0F(name2);
                    nmiA0D.A08(name2, fileA0F.exists() ? "bug_report_file_exists" : "bug_report_file_missing");
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA0F));
                } catch (IOException e) {
                    e = e;
                    bufferedInputStream = null;
                } catch (Throwable th2) {
                    throw th2;
                }
                try {
                    length = (int) fileA0F.length();
                    bArr = new byte[length];
                    i = bufferedInputStream.read(bArr, 0, length);
                } catch (IOException e2) {
                    e = e2;
                    try {
                        C18960nH.A08(NNX.class, "Failed to retrieve the persisted bug report!", e, new Object[0]);
                        NMI nmi2 = (NMI) C273418w.A0D(nnx.A01);
                        C24750yX.A0F(name2);
                        nmi2.A0A(name2, "retrieve_report_failed", e.toString());
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e3) {
                                C18960nH.A08(NNX.class, "Failed to release the file reader!", e3, new Object[0]);
                            }
                        }
                        nnx.A06(fileA0G);
                        nnl = this.A02;
                        enumC46610MHs = EnumC46610MHs.A07;
                        nnl.A03(enumC46610MHs);
                        C48c c48cEdit = fbSharedPreferences.edit();
                        C24750yX.A0F(c28051Cd);
                        c48cEdit.Co4(c28051Cd);
                        c48cEdit.commit();
                        if (z) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (bufferedInputStream == null) {
                            throw th;
                        }
                        try {
                            bufferedInputStream.close();
                            throw th;
                        } catch (IOException e4) {
                            C18960nH.A08(NNX.class, "Failed to release the file reader!", e4, new Object[0]);
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream.close();
                    throw th;
                }
                if (i == -1 || i != length) {
                    C18960nH.A02(NNX.class, "Failed to read the entire bug report file!");
                    AbstractC44813L6s.A0D(c0m4).A0A(name2, "retrieve_report_failed", "incomplete_read");
                } else {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    C24750yX.A0C(byteBufferWrap);
                    BugReport bugReport2 = new BugReport();
                    Uri uri = Uri.EMPTY;
                    C24750yX.A0D(uri);
                    bugReport2.A09 = uri;
                    byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                    synchronized (byteBufferWrap) {
                        try {
                            iPosition = byteBufferWrap.position();
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                    int i3 = byteBufferWrap.getInt(iPosition) + iPosition;
                    C49351Nmb c49351Nmb = C49351Nmb.A00;
                    bugReport2.A09 = (Uri) NP5.A01(c49351Nmb, byteBufferWrap, i3, 1);
                    bugReport2.A0c = NP5.A03(byteBufferWrap, i3, 2);
                    bugReport2.A08 = (Uri) NP5.A01(c49351Nmb, byteBufferWrap, i3, 3);
                    Map mapA05 = NP5.A05(byteBufferWrap, i3, 5);
                    bugReport2.A0J = mapA05 != null ? ImmutableMap.copyOf(mapA05) : null;
                    Map mapA052 = NP5.A05(byteBufferWrap, i3, 6);
                    bugReport2.A0K = mapA052 != null ? ImmutableMap.copyOf(mapA052) : null;
                    bugReport2.A0m = NP5.A03(byteBufferWrap, i3, 7);
                    bugReport2.A0W = NP5.A03(byteBufferWrap, i3, 8);
                    bugReport2.A0d = NP5.A03(byteBufferWrap, i3, 9);
                    bugReport2.A0h = NP5.A03(byteBufferWrap, i3, 10);
                    bugReport2.A0U = NP5.A03(byteBufferWrap, i3, 11);
                    bugReport2.A0V = NP5.A03(byteBufferWrap, i3, 12);
                    bugReport2.A0g = NP5.A03(byteBufferWrap, i3, 13);
                    bugReport2.A0l = NP5.A03(byteBufferWrap, i3, 14);
                    bugReport2.A0k = NP5.A03(byteBufferWrap, i3, 15);
                    String strA03 = NP5.A03(byteBufferWrap, i3, 17);
                    if (strA03 == null) {
                        try {
                            bugReport2.A0B = null;
                        } catch (IllegalArgumentException unused) {
                        }
                    } else {
                        bugReport2.A0B = (FN1) Enum.valueOf(FN1.class, strA03);
                    }
                    bugReport2.A0a = NP5.A03(byteBufferWrap, i3, 18);
                    int iA00 = NP5.A00(byteBufferWrap, i3, 19);
                    bugReport2.A03 = iA00 != 0 ? byteBufferWrap.getInt(iA00) : 0;
                    Map mapA053 = NP5.A05(byteBufferWrap, i3, 20);
                    bugReport2.A0I = mapA053 != null ? ImmutableMap.copyOf(mapA053) : null;
                    bugReport2.A11 = NP5.A03(byteBufferWrap, i3, 21);
                    bugReport2.A0S = NP5.A03(byteBufferWrap, i3, 22);
                    bugReport2.A10 = NP5.A03(byteBufferWrap, i3, 23);
                    int iA002 = NP5.A00(byteBufferWrap, i3, 24);
                    boolean z2 = false;
                    if (iA002 != 0 && byteBufferWrap.get(iA002) == 1) {
                        z2 = true;
                    }
                    bugReport2.A14 = z2;
                    bugReport2.A0T = NP5.A03(byteBufferWrap, i3, 25);
                    bugReport2.A0Z = NP5.A03(byteBufferWrap, i3, 27);
                    bugReport2.A0i = NP5.A03(byteBufferWrap, i3, 28);
                    bugReport2.A0n = NP5.A03(byteBufferWrap, i3, 30);
                    bugReport2.A0z = NP5.A03(byteBufferWrap, i3, 36);
                    int iA003 = NP5.A00(byteBufferWrap, i3, 40);
                    boolean z3 = false;
                    if (iA003 != 0 && byteBufferWrap.get(iA003) == 1) {
                        z3 = true;
                    }
                    bugReport2.A12 = z3;
                    bugReport2.A0q = NP5.A03(byteBufferWrap, i3, 41);
                    bugReport2.A05 = A00(byteBufferWrap, i3, 43);
                    bugReport2.A0r = NP5.A03(byteBufferWrap, i3, 44);
                    bugReport2.A0u = NP5.A03(byteBufferWrap, i3, 45);
                    bugReport2.A0s = NP5.A03(byteBufferWrap, i3, 46);
                    bugReport2.A0t = NP5.A03(byteBufferWrap, i3, 47);
                    bugReport2.A0A = (BugReportExtraData) NP5.A01(C49349NmZ.A00, byteBufferWrap, i3, 49);
                    int iA004 = NP5.A00(byteBufferWrap, i3, 50);
                    bugReport2.A02 = iA004 != 0 ? byteBufferWrap.getInt(iA004) : 0;
                    int iA005 = NP5.A00(byteBufferWrap, i3, 51);
                    bugReport2.A01 = iA005 != 0 ? byteBufferWrap.getInt(iA005) : 0;
                    int iA006 = NP5.A00(byteBufferWrap, i3, 52);
                    bugReport2.A00 = iA006 != 0 ? byteBufferWrap.getInt(iA006) : 0;
                    Map mapA054 = NP5.A05(byteBufferWrap, i3, 53);
                    bugReport2.A0L = mapA054 != null ? ImmutableMap.copyOf(mapA054) : null;
                    bugReport2.A0e = NP5.A03(byteBufferWrap, i3, 54);
                    bugReport2.A0j = NP5.A03(byteBufferWrap, i3, 55);
                    bugReport2.A0f = NP5.A03(byteBufferWrap, i3, 56);
                    bugReport2.A0b = NP5.A03(byteBufferWrap, i3, 57);
                    bugReport2.A0v = NP5.A03(byteBufferWrap, i3, 58);
                    bugReport2.A0w = NP5.A03(byteBufferWrap, i3, 59);
                    bugReport2.A0y = NP5.A03(byteBufferWrap, i3, 60);
                    bugReport2.A0x = NP5.A03(byteBufferWrap, i3, 61);
                    bugReport2.A0R = (Boolean) NP5.A01(C49350Nma.A00, byteBufferWrap, i3, 64);
                    int iA007 = NP5.A00(byteBufferWrap, i3, 65);
                    boolean z4 = false;
                    if (iA007 != 0 && byteBufferWrap.get(iA007) == 1) {
                        z4 = true;
                    }
                    bugReport2.A15 = z4;
                    bugReport2.A0X = NP5.A03(byteBufferWrap, i3, 66);
                    int iA008 = NP5.A00(byteBufferWrap, i3, 67);
                    boolean z5 = false;
                    if (iA008 != 0 && byteBufferWrap.get(iA008) == 1) {
                        z5 = true;
                    }
                    bugReport2.A13 = z5;
                    bugReport2.A06 = A00(byteBufferWrap, i3, 68);
                    bugReport2.A0Y = NP5.A03(byteBufferWrap, i3, 69);
                    int iA009 = NP5.A00(byteBufferWrap, i3, 70);
                    if (iA009 != 0 && (i2 = iA009 + byteBufferWrap.getInt(iA009)) != 0) {
                        int i4 = byteBufferWrap.getInt(i2);
                        if (i4 >= 0) {
                            int i5 = i2 + 4;
                            try {
                                List list = (List) ArrayList.class.newInstance();
                                for (int i6 = 0; i6 < i4; i6++) {
                                    int i7 = (i6 * 4) + i5;
                                    int i8 = byteBufferWrap.getInt(i7);
                                    if (i8 == 0) {
                                        list.add(null);
                                    } else {
                                        list.add(NP5.A02(byteBufferWrap, i7 + i8));
                                    }
                                }
                                if (list != null) {
                                    immutableListCopyOf = ImmutableList.copyOf((Collection) list);
                                }
                                bugReport2.A0G = immutableListCopyOf;
                                bugReport2.A04 = A00(byteBufferWrap, i3, 71);
                                bugReport2.A07 = A00(byteBufferWrap, i3, 72);
                                C49353Nmd c49353Nmd = C49353Nmd.A01;
                                bugReport2.A0M = (AttachmentCounter) NP5.A01(c49353Nmd, byteBufferWrap, i3, 73);
                                bugReport2.A0N = (AttachmentCounter) NP5.A01(c49353Nmd, byteBufferWrap, i3, 74);
                                bugReport2.A0O = (AttachmentCounter) NP5.A01(c49353Nmd, byteBufferWrap, i3, 75);
                                bugReport2.A0P = (AttachmentCounter) NP5.A01(c49353Nmd, byteBufferWrap, i3, 76);
                                C49352Nmc c49352Nmc = C49352Nmc.A01;
                                List listA04 = NP5.A04(c49352Nmc, byteBufferWrap, i3, 77);
                                bugReport2.A0D = listA04 == null ? ImmutableList.copyOf((Collection) listA04) : null;
                                List listA042 = NP5.A04(c49352Nmc, byteBufferWrap, i3, 78);
                                bugReport2.A0H = listA042 == null ? ImmutableList.copyOf((Collection) listA042) : null;
                                bugReport2.A0Q = (BugReportAttachment) NP5.A01(c49352Nmc, byteBufferWrap, i3, 79);
                                List listA043 = NP5.A04(MEW.A00, byteBufferWrap, i3, 80);
                                bugReport2.A0E = listA043 == null ? ImmutableList.copyOf((Collection) listA043) : null;
                                List listA044 = NP5.A04(MEV.A00, byteBufferWrap, i3, 81);
                                bugReport2.A0C = listA044 != null ? ImmutableList.copyOf((Collection) listA044) : null;
                                List listA045 = NP5.A04(MEX.A00, byteBufferWrap, i3, 82);
                                bugReport2.A0F = listA045 != null ? ImmutableList.copyOf((Collection) listA045) : null;
                                bugReport2.A0p = NP5.A03(byteBufferWrap, i3, 83);
                                bugReport2.A0o = NP5.A03(byteBufferWrap, i3, 84);
                                bugReport = bugReport2;
                            } catch (IllegalAccessException e5) {
                                th = C18N.A0r("Access to constructor denied", e5);
                            } catch (InstantiationException e6) {
                                th = C18N.A0r("Not able to create object", e6);
                            }
                        } else {
                            th = new IndexOutOfBoundsException(Integer.toString(i4));
                        }
                        throw th;
                    }
                    immutableListCopyOf = null;
                    bugReport2.A0G = immutableListCopyOf;
                    bugReport2.A04 = A00(byteBufferWrap, i3, 71);
                    bugReport2.A07 = A00(byteBufferWrap, i3, 72);
                    C49353Nmd c49353Nmd2 = C49353Nmd.A01;
                    bugReport2.A0M = (AttachmentCounter) NP5.A01(c49353Nmd2, byteBufferWrap, i3, 73);
                    bugReport2.A0N = (AttachmentCounter) NP5.A01(c49353Nmd2, byteBufferWrap, i3, 74);
                    bugReport2.A0O = (AttachmentCounter) NP5.A01(c49353Nmd2, byteBufferWrap, i3, 75);
                    bugReport2.A0P = (AttachmentCounter) NP5.A01(c49353Nmd2, byteBufferWrap, i3, 76);
                    C49352Nmc c49352Nmc2 = C49352Nmc.A01;
                    List listA046 = NP5.A04(c49352Nmc2, byteBufferWrap, i3, 77);
                    bugReport2.A0D = listA046 == null ? ImmutableList.copyOf((Collection) listA046) : null;
                    List listA0422 = NP5.A04(c49352Nmc2, byteBufferWrap, i3, 78);
                    bugReport2.A0H = listA0422 == null ? ImmutableList.copyOf((Collection) listA0422) : null;
                    bugReport2.A0Q = (BugReportAttachment) NP5.A01(c49352Nmc2, byteBufferWrap, i3, 79);
                    List listA0432 = NP5.A04(MEW.A00, byteBufferWrap, i3, 80);
                    bugReport2.A0E = listA0432 == null ? ImmutableList.copyOf((Collection) listA0432) : null;
                    List listA0442 = NP5.A04(MEV.A00, byteBufferWrap, i3, 81);
                    bugReport2.A0C = listA0442 != null ? ImmutableList.copyOf((Collection) listA0442) : null;
                    List listA0452 = NP5.A04(MEX.A00, byteBufferWrap, i3, 82);
                    bugReport2.A0F = listA0452 != null ? ImmutableList.copyOf((Collection) listA0452) : null;
                    bugReport2.A0p = NP5.A03(byteBufferWrap, i3, 83);
                    bugReport2.A0o = NP5.A03(byteBufferWrap, i3, 84);
                    bugReport = bugReport2;
                    z = !z && zA04;
                }
                bufferedInputStream.close();
                if (bugReport != null) {
                    String str = bugReport.A0Y;
                    if (str == null) {
                        nnx.A06(fileA0G);
                        nnl = this.A02;
                        enumC46610MHs = EnumC46610MHs.A0I;
                    } else {
                        nmi.A09(name, "client_server_join_key", str);
                        nmi.A08(name, "retrieve_report_success");
                        zA04 = A04(fbUserSessionA03, this, bugReport, fileA0G);
                        if (zA04) {
                            C48c c48cEdit2 = fbSharedPreferences.edit();
                            C24750yX.A0F(c28051Cd);
                            c48cEdit2.Co4(c28051Cd);
                            c48cEdit2.commit();
                        }
                        if (z) {
                        }
                    }
                } else {
                    nnx.A06(fileA0G);
                    nnl = this.A02;
                    enumC46610MHs = EnumC46610MHs.A07;
                }
                nnl.A03(enumC46610MHs);
                C48c c48cEdit22 = fbSharedPreferences.edit();
                C24750yX.A0F(c28051Cd);
                c48cEdit22.Co4(c28051Cd);
                c48cEdit22.commit();
                if (z) {
                }
            }
            return A05(this) && z;
        }
    }
}

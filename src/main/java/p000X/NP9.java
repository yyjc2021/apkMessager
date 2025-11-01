package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.p123io.Closeables;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NP9 {
    public static final String A0P = AbstractC10760Rg.A0M("BugReporter", '.');
    public ImmutableMap.Builder A00;
    public final InterfaceC90234Iy A02;
    public final NKY A04;
    public final NMI A05;
    public final C3O3 A06;
    public final C1GO A08;
    public final L9S A09;
    public final C3M7 A0A;
    public final C1PD A0B;
    public final InterfaceC44429KwX A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final Set A0J;
    public final Set A0K;
    public final Set A0L;
    public final Set A0M;
    public final Set A0N;
    public final NNX A03 = (NNX) C272118f.A01(132447);
    public final Context A01 = (Context) AbstractC93754aD.A0l(66026);
    public final C273418w A0I = C273318u.A00(115478);
    public final OTO A07 = (OTO) C272118f.A01(99610);
    public final C48427N4p A0O = (C48427N4p) AbstractC272018e.A05(131781);

    public NP9() {
        Set setA02 = C272118f.A02(299);
        C24750yX.A0C(setA02);
        this.A0M = setA02;
        Set setA022 = C272118f.A02(301);
        C24750yX.A0C(setA022);
        this.A0N = setA022;
        Set setA023 = C272118f.A02(45);
        C24750yX.A0C(setA023);
        this.A0J = setA023;
        this.A09 = AbstractC44814L6t.A0F();
        this.A0A = (C3M7) AbstractC272018e.A05(115042);
        this.A0G = C273518x.A00(16960);
        this.A02 = (InterfaceC90234Iy) C272118f.A01(66267);
        this.A0C = (InterfaceC44429KwX) C272118f.A01(131291);
        this.A08 = (C1GO) C272118f.A01(65725);
        this.A06 = (C3O3) C272118f.A01(132425);
        this.A0B = (C1PD) C272118f.A01(67713);
        this.A0H = AbstractC165607oQ.A0P();
        this.A05 = (NMI) C272118f.A01(132461);
        this.A04 = (NKY) AbstractC272018e.A05(132416);
        this.A0D = C273518x.A00(132455);
        this.A0E = C273318u.A00(132417);
        this.A0F = C273518x.A00(131129);
        this.A0K = AbstractC165607oQ.A1B();
        this.A0L = AbstractC165607oQ.A1B();
    }

    public static final long A00(Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        long length = 0;
        while (itA12.hasNext()) {
            String path = Uri.parse((String) C18P.A0g(itA12)).getPath();
            if (path != null) {
                length += AnonymousClass001.A0G(path).length();
            }
        }
        return length;
    }

    private final BugReportAttachment A01(BugReportAttachment bugReportAttachment, File file, String str) throws IOException {
        String str2;
        try {
            File fileA0G = AnonymousClass001.A0G(bugReportAttachment.A03);
            if (file.equals(fileA0G.getParentFile())) {
                return bugReportAttachment;
            }
            MQA mqaA00 = NNX.A00(file, str);
            OutputStream outputStream = mqaA00.A01;
            new C101564oY(fileA0G).A01(outputStream);
            outputStream.flush();
            outputStream.close();
            File fileA0g = AbstractC44814L6t.A0g(mqaA00.A00.toString());
            String str3 = bugReportAttachment.A02;
            return new BugReportAttachment(bugReportAttachment.A00, BugReportAttachmentMediaType.A05, fileA0g, str3);
        } catch (FileNotFoundException e) {
            e = e;
            str2 = "File Not Found Exception";
            C18960nH.A0Q("BugReportWriter", e, str2);
            return null;
        } catch (IOException e2) {
            e = e2;
            str2 = "IO Exception";
            C18960nH.A0Q("BugReportWriter", e, str2);
            return null;
        } catch (URISyntaxException e3) {
            e = e3;
            str2 = "URI Syntax Exception";
            C18960nH.A0Q("BugReportWriter", e, str2);
            return null;
        }
    }

    public static final JSONObject A02(Map map) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            Iterator itA10 = AnonymousClass001.A10(C05A.A04(map));
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                String strA0j = AnonymousClass001.A0j(entryA13);
                String path = Uri.parse(AnonymousClass001.A0i(entryA13)).getPath();
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                if (path == null) {
                    map.remove(strA0j);
                    jSONObjectA152.put("error", "File path is null");
                } else {
                    File fileA0G = AnonymousClass001.A0G(path);
                    if (!fileA0G.exists()) {
                        map.remove(strA0j);
                        jSONObjectA152.put("error", "File does not exist");
                    } else if (!fileA0G.isFile()) {
                        map.remove(strA0j);
                        jSONObjectA152.put("error", "File is not a file");
                    } else if (fileA0G.canRead()) {
                        long length = fileA0G.length();
                        if (length == 0) {
                            map.remove(strA0j);
                            jSONObjectA152.put("error", "File is empty");
                        } else {
                            jSONObjectA152.put("file_size", length);
                        }
                    } else {
                        map.remove(strA0j);
                        jSONObjectA152.put("error", "File is not readable");
                    }
                }
                jSONObjectA15.put(strA0j, jSONObjectA152);
            }
            return jSONObjectA15;
        } catch (JSONException e) {
            C18960nH.A0H("BugReportWriter", "Failed to create attachment json", e);
            return null;
        }
    }

    public static final void A03(InterfaceC90164Io interfaceC90164Io, File file, String str, Map map, boolean z) throws InterruptedException {
        String str2;
        long j;
        try {
            File fileA0F = AnonymousClass001.A0F(file, str);
            if (z) {
                str2 = "*:W";
                j = 36592056216519026L;
            } else {
                str2 = "*.V";
                j = 36592056216387953L;
            }
            Runtime.getRuntime().exec(new String[]{"logcat", "-v", "threadtime,year,zone", "-t", String.valueOf(C18N.A0B(interfaceC90164Io, j)), "-f", fileA0F.getAbsolutePath(), str2}).waitFor();
            AbstractC93734aB.A1S(Uri.fromFile(fileA0F), str, map);
        } catch (Exception e) {
            C18960nH.A0H("BugReportWriter", "Failed to get most recent logcat entries.", e);
        }
    }

    public static final boolean A04(NP9 np9, InterfaceC90164Io interfaceC90164Io, String str) {
        if (str != null) {
            AbstractC272018e.A0F((C4MP) C273418w.A0D(np9.A0I));
            try {
                C24750yX.A0G(interfaceC90164Io, 1);
                Set setA07 = AbstractC23750vr.A07("NewsfeedCSR.txt", "VideoLatestDashManifests.txt", "VisibleComponents.txt", "aware_trace_json.json", "creation_audio_information.txt", "extra_data.txt", "fbShorts_viewer_info.txt", "fb_shorts_viewer_info.json", "fb_stories_viewer_info.json", "fb_tofu_debug_info.txt", "flytrap_composer_debugger_json.txt", "flytrap_fb_creation_actions.txt", "flytrap_ig_challenge_integrity_info.txt", "flytrap_ig_fncr_debug.txt", "flytrap_ig_messenger_integrity_info.txt", "flytrap_ig_repute_integrity_info.txt", "flytrap_navigation_json.txt", "flytrap_opes_json.txt", "flytrap_php_fatals_json.txt", "flytrap_video_player_errors_json.txt", "jslogger.txt", "logcat.txt", "post_failure_data.txt", "sake_integrity_info_json.txt", "snacks_tray_newsfeed.txt", "stories_optimistic_info.json", "view_hierarchy.txt");
                AbstractC272018e.A0D();
                String strA0k = C18O.A0k(interfaceC90164Io, 36873531193622619L);
                Set setA0x = AbstractC18130li.A0Q(strA0k) ? C18170lm.A00 : AbstractC12100Xa.A0x(C18O.A0w(strA0k, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
                if (setA07.contains(str) || setA0x.contains(str) || AbstractC22352AkD.A0y("^window-description-for-screenshot-\\d{2}\\.txt$").A08(str)) {
                    return false;
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        return C18N.A1X(interfaceC90164Io, 36310581240070815L);
    }

    /* JADX WARN: Removed duplicated region for block: B:277:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x022f A[PHI: r16
      0x022f: PHI (r16v4 boolean) = (r16v2 boolean), (r16v5 boolean) binds: [B:278:0x022d, B:276:0x0229] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C48677NGu A05(Context context, Bundle bundle, FN1 fn1, ImmutableMap immutableMap, ImmutableSet immutableSet, ImmutableSet immutableSet2, ImmutableSet immutableSet3, BugReportAttachment bugReportAttachment, String str, String str2, String str3, String str4, List list, List list2, long j) throws IOException {
        String string;
        boolean z;
        BugReportAttachment bugReportAttachmentA00;
        MQA mqaA00;
        InterfaceC44429KwX interfaceC44429KwX;
        OutputStream outputStream;
        BugReportAttachment bugReportAttachmentA01;
        C055401p c055401p;
        C18O.A1P(context, 4, immutableSet2);
        AbstractC93754aD.A13(context);
        NMI nmi = this.A05;
        int i = (int) (j % 1000000);
        boolean zIsMarkerOn = C273418w.A0C(nmi.A00).isMarkerOn(30545646, i);
        if (zIsMarkerOn) {
            nmi.A02(j, "setupReportBuilder_start");
        }
        C48207Mvw c48207MvwA00 = AbstractC47095McD.A00();
        NNX nnx = this.A03;
        File fileA00 = AbstractC47093McB.A00(NNX.A01(AbstractC44810L6p.A0A(AbstractC272018e.A05(65552)), nnx), String.valueOf(j));
        if (fileA00 == null) {
            throw AnonymousClass001.A0T("Could not create directory");
        }
        c48207MvwA00.A09 = fileA00;
        File fileA04 = nnx.A04(j);
        if (fileA04 == null) {
            throw AnonymousClass001.A0T("Could not create directory");
        }
        c48207MvwA00.A08 = fileA04;
        c48207MvwA00.A0F = list;
        c48207MvwA00.A01 = bundle;
        c48207MvwA00.A0E = AbstractC93734aB.A1C(context);
        c48207MvwA00.A03 = immutableMap;
        c48207MvwA00.A05 = immutableSet;
        c48207MvwA00.A06 = immutableSet2;
        c48207MvwA00.A04 = immutableSet3;
        c48207MvwA00.A0B = str;
        c48207MvwA00.A02 = fn1;
        c48207MvwA00.A0C = str2;
        c48207MvwA00.A07 = bugReportAttachment;
        c48207MvwA00.A0G = list2;
        c48207MvwA00.A00 = j;
        c48207MvwA00.A0A = str4;
        c48207MvwA00.A0D = str3;
        if (zIsMarkerOn) {
            nmi.A02(j, "setupReportBuilder_end");
        }
        boolean zIsMarkerOn2 = C273418w.A0C(nmi.A00).isMarkerOn(30545646, i);
        if (zIsMarkerOn2) {
            nmi.A02(j, "reportBuilderPartOne_init_builder_start");
        }
        C48207Mvw c48207MvwA002 = AbstractC47095McD.A00();
        C48677NGu c48677NGu = new C48677NGu();
        File file = c48207MvwA002.A09;
        if (file == null) {
            throw AnonymousClass001.A0O();
        }
        Uri uriFromFile = Uri.fromFile(file);
        C24750yX.A0C(uriFromFile);
        c48677NGu.A09 = uriFromFile;
        c48677NGu.A06 = c48207MvwA002.A00;
        c48677NGu.A0T = c48207MvwA002.A0A;
        c48677NGu.A0U = c48207MvwA002.A0B;
        c48677NGu.A0B = c48207MvwA002.A02;
        c48677NGu.A0X = c48207MvwA002.A0C;
        c48677NGu.A0j = c48207MvwA002.A0D;
        c48677NGu.A0O = this.A08.A01;
        if (zIsMarkerOn2) {
            nmi.A02(j, "reportBuilderPartOne_init_builder_end");
        }
        String[] strArrA0G = (!AbstractC055801y.A00 || (c055401p = C055401p.A0C) == null) ? null : c055401p.A0G();
        if (zIsMarkerOn2) {
            nmi.A02(j, "reportBuilderPartOne_loom_start");
        }
        if (strArrA0G == null) {
            string = "<none>";
        } else {
            int length = strArrA0G[0].length();
            int length2 = strArrA0G.length;
            StringBuilder sbA0l = AnonymousClass001.A0l(((length * length2) + length2) - 1);
            C09U c09u = new C09U(strArrA0G);
            while (c09u.hasNext()) {
                String str5 = (String) c09u.next();
                if (sbA0l.length() > 0) {
                    sbA0l.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                sbA0l.append(str5);
            }
            string = sbA0l.toString();
        }
        c48677NGu.A0d = string;
        if (zIsMarkerOn2) {
            nmi.A02(j, "reportBuilderPartOne_loom_end");
            nmi.A02(j, "reportBuilderPartOne_saveScreenShots_start");
        }
        List list3 = c48207MvwA002.A0F;
        File file2 = c48207MvwA002.A08;
        if (file2 == null) {
            NHJ.A02(AbstractC10760Rg.A0Z(A0P, "saveScreenShots"), "bug report directory is null", ECF.A1I("Bug report directory is null"));
            C18960nH.A0E("BugReportWriter", "Bug report directory is null, cannot save screenshots.");
            z = false;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int size = list3.size();
            z = true;
            for (int i2 = 0; i2 < size; i2++) {
                BugReportAttachmentMediaSource bugReportAttachmentMediaSource = BugReportAttachmentMediaSource.A04;
                c48677NGu.A0F.A00.add(bugReportAttachmentMediaSource);
                Bitmap bitmap = (Bitmap) list3.get(i2);
                C24750yX.A0G(bitmap, 0);
                try {
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("screenshot-%d.png", Integer.valueOf(i2));
                    C24750yX.A0F(strLocaleSafe);
                    mqaA00 = NNX.A00(file2, strLocaleSafe);
                    try {
                        interfaceC44429KwX = this.A0C;
                        outputStream = mqaA00.A01;
                    } catch (Throwable th) {
                        Closeables.A00(mqaA00.A01, false);
                        throw th;
                    }
                } catch (Exception e) {
                    NHJ.A02(AbstractC10760Rg.A0Z(A0P, "saveScreenShot"), "failed to save screenshot", e);
                    bugReportAttachmentA00 = null;
                }
                if (!interfaceC44429KwX.AHG(bitmap, outputStream)) {
                    throw AnonymousClass001.A0T("Failed to compress to PNG");
                }
                outputStream.flush();
                C47R[] c47rArr = BugReportAttachment.A05;
                bugReportAttachmentA00 = BugReportAttachment.Companion.A00(mqaA00.A00, bugReportAttachmentMediaSource, BugReportAttachmentMediaType.A04, "BugReportWriter");
                Closeables.A00(outputStream, false);
                if (z) {
                    z = true;
                    if (bugReportAttachmentA00 == null) {
                        z = false;
                        if (bugReportAttachmentA00 != null) {
                            arrayListA0t.add(bugReportAttachmentA00);
                        }
                    }
                }
            }
            c48677NGu.A0w = AnonymousClass001.A0v(ImmutableList.copyOf((Collection) arrayListA0t));
        }
        if (zIsMarkerOn2) {
            if (!z) {
                nmi.A02(j, "reportBuilderPartOne_saveScreenShots_failure");
            }
            nmi.A02(j, "reportBuilderPartOne_saveScreenShots_end");
            nmi.A02(j, "reportBuilderPartOne_saveScreenCast_start");
        }
        BugReportAttachment bugReportAttachment2 = c48207MvwA002.A07;
        File file3 = c48207MvwA002.A08;
        if (bugReportAttachment2 != null && file3 != null && (bugReportAttachmentA01 = A01(bugReportAttachment2, file3, "screencast.mp4")) != null) {
            BugReportAttachment bugReportAttachment3 = c48677NGu.A0J;
            if (bugReportAttachment3 != null) {
                AttachmentCounter attachmentCounter = c48677NGu.A0I;
                BugReportAttachmentMediaSource bugReportAttachmentMediaSource2 = bugReportAttachment3.A00;
                C24750yX.A0G(bugReportAttachmentMediaSource2, 0);
                attachmentCounter.A00.add(bugReportAttachmentMediaSource2);
            }
            c48677NGu.A0J = bugReportAttachmentA01;
            AttachmentCounter attachmentCounter2 = c48677NGu.A0H;
            BugReportAttachmentMediaSource bugReportAttachmentMediaSource3 = bugReportAttachmentA01.A00;
            C24750yX.A0G(bugReportAttachmentMediaSource3, 0);
            attachmentCounter2.A00.add(bugReportAttachmentMediaSource3);
        }
        if (zIsMarkerOn2) {
            nmi.A02(j, "reportBuilderPartOne_saveScreenCast_end");
            nmi.A02(j, "reportBuilderPartOne_saveVideos_start");
        }
        if (file3 != null) {
            List list4 = c48207MvwA002.A0G;
            if (list4 != null && !list4.isEmpty()) {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int size2 = list4.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("video-%d.mp4", Integer.valueOf(i3));
                    BugReportAttachment bugReportAttachment4 = (BugReportAttachment) list4.get(i3);
                    C24750yX.A0F(strLocaleSafe2);
                    BugReportAttachment bugReportAttachmentA012 = A01(bugReportAttachment4, file3, strLocaleSafe2);
                    if (bugReportAttachmentA012 != null) {
                        arrayListA0t2.add(bugReportAttachmentA012);
                    }
                }
                c48677NGu.A0z = AnonymousClass001.A0v(arrayListA0t2);
            }
        } else {
            NHJ.A02(AbstractC10760Rg.A0Z(A0P, "saveVideos"), "attachments directory is null", ECF.A1I("Attachments directory is null"));
            C18960nH.A0E("BugReportWriter", "Attachments directory is null, skipping video saving.");
        }
        if (zIsMarkerOn2) {
            nmi.A02(j, "reportBuilderPartOne_saveVideos_end");
        }
        if (AbstractC93754aD.A0l(66264) != null) {
            ViewerContext viewerContext = (ViewerContext) AbstractC93754aD.A0l(66264);
            String str6 = viewerContext.mUserId;
            if (str6 == null) {
                str6 = "";
            }
            c48677NGu.A0t = str6;
            c48677NGu.A0N = viewerContext.mAuthToken;
            c48677NGu.A13 = viewerContext.mIsPageContext;
        }
        if (zIsMarkerOn2) {
            nmi.A02(j, "reportBuilderPartOne_prepareBugReportFileProviderData_start");
        }
        boolean zIsMarkerOn3 = C273418w.A0C(nmi.A00).isMarkerOn(30545646, i);
        C1F6 c1f6 = new C1F6();
        for (Object obj : this.A0M) {
            if (obj != null) {
                c1f6.A08(obj);
            }
        }
        for (Object obj2 : this.A0K) {
            if (obj2 != null) {
                c1f6.A08(obj2);
            }
        }
        C4GG c4ggA0e = C18N.A0e(c48207MvwA002.A05);
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            if (next != null) {
                c1f6.A08(next);
            }
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        FbUserSession fbUserSessionA06 = C1BN.A06(this.A02);
        C4GG c4ggA0e2 = C18N.A0e(immutableSetBuild);
        while (c4ggA0e2.hasNext()) {
            OXZ oxz = (OXZ) c4ggA0e2.next();
            if (zIsMarkerOn3) {
                try {
                    nmi.A02(j, AbstractC10760Rg.A0k("reportBuilderPartOne_", oxz.getName(), "_start"));
                    nmi.A02(j, AbstractC10760Rg.A0k("reportBuilderPartOne_", oxz.getName(), "_end"));
                } catch (Throwable th2) {
                    NHJ.A02(AbstractC10760Rg.A0k(A0P, "prepareDataForWriting.", oxz.getName()), "failed to prepare data for provider", th2);
                }
            }
        }
        C48207Mvw c48207MvwA003 = AbstractC47095McD.A00();
        LinkedHashSet<InterfaceC876346d> linkedHashSetA1B = AbstractC165607oQ.A1B();
        linkedHashSetA1B.addAll(this.A0N);
        linkedHashSetA1B.addAll(this.A0L);
        linkedHashSetA1B.addAll(c48207MvwA003.A06);
        linkedHashSetA1B.addAll(AbstractC29061Hl.A07(fbUserSessionA06, 338));
        Set setA0A = AbstractC272018e.A0A(309);
        C24750yX.A0C(setA0A);
        linkedHashSetA1B.addAll(setA0A);
        for (InterfaceC876346d interfaceC876346d : linkedHashSetA1B) {
            if (zIsMarkerOn3) {
                try {
                    nmi.A02(j, AbstractC10760Rg.A0k("reportBuilderPartOne_", interfaceC876346d.getTag(), "_start"));
                } catch (Throwable th3) {
                    NHJ.A02(AbstractC10760Rg.A0k(A0P, "prepareDataForWriting.", interfaceC876346d.getTag()), "failed to prepare data for provider", th3);
                }
            }
            interfaceC876346d.prepareDataForWriting(fbUserSessionA06);
            if (zIsMarkerOn3) {
                nmi.A02(j, AbstractC10760Rg.A0k("reportBuilderPartOne_", interfaceC876346d.getTag(), "_end"));
            }
        }
        if (!zIsMarkerOn2) {
            return c48677NGu;
        }
        nmi.A02(j, "reportBuilderPartOne_prepareBugReportFileProviderData_end");
        return c48677NGu;
    }

    public final void A06(C48677NGu c48677NGu) {
        String name;
        NMI nmi;
        String str;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Boolean bool = c48677NGu.A0K;
        if (bool == null || bool.booleanValue()) {
            builderA0O.putAll(AbstractC44812L6r.A0u(AbstractC47095McD.A00().A03));
            C1BN.A0A();
            String strValueOf = String.valueOf(c48677NGu.A06);
            C46219Lu4 c46219Lu4 = (C46219Lu4) C273418w.A0D(this.A0D);
            c46219Lu4.A07(AbstractC93744aC.A0O(c46219Lu4.A00), "AddExtraData", null);
            NKY nky = this.A04;
            AbstractC93744aC.A0O(nky.A00).flowMarkPoint(NKY.A00(nky, Long.parseLong(strValueOf)), "AddExtraDataFromWorkerThread");
            ((C86093zc) C273418w.A0D(this.A0F)).A00();
            Set setA08 = C273318u.A08(C18N.A0D(), 307);
            C1F6 c1f6 = new C1F6();
            c1f6.A07(this.A0J);
            c1f6.A07(setA08);
            ImmutableSet immutableSetBuild = c1f6.build();
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            long jA01 = C273418w.A01(this.A0H);
            C4GG c4ggA0e = C18N.A0e(immutableSetBuild);
            while (true) {
                if (!c4ggA0e.hasNext()) {
                    break;
                }
                Object next = c4ggA0e.next();
                linkedHashMapA10.put(L7R.A00(ECH.A0p(this.A0G), this, next, 6), next);
            }
            long jA0B = C18N.A0B(C1CO.A08(), 36592056216584563L);
            try {
                C1E6.A04(linkedHashMapA10.keySet()).A01(OHK.A00, C1E5.A01).get(jA0B, TimeUnit.SECONDS);
            } catch (TimeoutException unused) {
                C18960nH.A0O("BugReportWriter", "Timeout adding extra data from worker thread after %d seconds", C18N.A1a(jA0B));
            }
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                Future future = (Future) entryA13.getKey();
                OXY oxy = (OXY) entryA13.getValue();
                try {
                    Map map = (Map) future.get(0L, TimeUnit.NANOSECONDS);
                    if (map != null) {
                        builderA0O.putAll(map);
                    }
                    nmi = this.A05;
                    name = oxy.getName();
                    str = "data";
                    th = null;
                } finally {
                    th = th;
                    try {
                        nmi.A0C(name, str, th, jA01);
                    } catch (Throwable th) {
                    }
                }
                nmi.A0C(name, str, th, jA01);
            }
            Iterator itA0t = C18O.A0t(linkedHashMapA10);
            while (itA0t.hasNext()) {
                ((Future) itA0t.next()).cancel(true);
            }
        }
        this.A00 = builderA0O;
    }
}

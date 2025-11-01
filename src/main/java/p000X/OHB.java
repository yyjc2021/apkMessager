package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Failed;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Skipped;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Success;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OHB implements Callable {

    /* renamed from: $t */
    public final int f3018$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public OHB(int i, Object obj, Object obj2, Object obj3) {
        this.f3018$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0238 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.MNG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.meta.flytrap.attachment.model.BugReportAttachmentResult$Success] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws Throwable {
        FbSharedPreferences fbSharedPreferencesA0Q;
        C29071Hm c29071Hm;
        String str;
        MQA mqaA00;
        BufferedWriter bufferedWriter;
        Throwable th;
        ArrayList arrayListA0t;
        C3MX c3mx;
        OutputStream outputStream;
        List<??> listA07;
        List listA0t;
        C5RA c5ra;
        LAF laf;
        Object obj;
        switch (this.f3018$t) {
            case 0:
                C24750yX.A0G(this.A01, 0);
                try {
                    Map mapA0A = C05A.A0A(AbstractC47493Mj2.A00);
                    if (mapA0A.isEmpty()) {
                        listA07 = C17700kr.A00;
                    } else {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        Iterator itA12 = AnonymousClass001.A12(mapA0A);
                        if (itA12.hasNext()) {
                            AnonymousClass001.A13(itA12).getValue();
                            throw AnonymousClass001.A0R("getBugReportFilename");
                        }
                        if (linkedHashMapA10.isEmpty()) {
                            listA07 = C17700kr.A00;
                        } else {
                            linkedHashMapA10.size();
                            listA07 = ECH.A11(linkedHashMapA10);
                            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                            if (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                entryA13.getKey();
                                entryA13.getValue();
                                throw AnonymousClass001.A0R("getBugReportFilename");
                            }
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (Object obj2 : listA07) {
                                if (obj2 instanceof BugReportAttachmentResult$Success) {
                                    arrayListA0t2.add(obj2);
                                }
                            }
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            for (Object obj3 : listA07) {
                                if (obj3 instanceof BugReportAttachmentResult$Skipped) {
                                    arrayListA0t3.add(obj3);
                                }
                            }
                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                            for (Object obj4 : listA07) {
                                if (obj4 instanceof BugReportAttachmentResult$Failed) {
                                    arrayListA0t4.add(obj4);
                                }
                            }
                            arrayListA0t2.size();
                            arrayListA0t3.size();
                            arrayListA0t4.size();
                        }
                    }
                } catch (Exception e) {
                    C18960nH.A0H("PLogBugReportWriter", "Failed to process PLog instances for bug report attachments", e);
                    C47R[] c47rArr = BugReportAttachmentResult$Failed.A05;
                    BugReportAttachmentMediaType bugReportAttachmentMediaType = BugReportAttachmentMediaType.A03;
                    BugReportAttachmentMediaSource bugReportAttachmentMediaSource = BugReportAttachmentMediaSource.A08;
                    Class<?> cls = e.getClass();
                    Map map = C08O.A03;
                    C24750yX.A0G(cls, 1);
                    String strA01 = AbstractC069208n.A01(cls);
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.toString();
                    }
                    listA07 = C24750yX.A07(new BugReportAttachmentResult$Failed(bugReportAttachmentMediaSource, bugReportAttachmentMediaType, null, "PLogBugReportWriter", AbstractC10760Rg.A0x("Exception processing PLog attachments: ", strA01, ": ", message)));
                }
                C48677NGu c48677NGu = (C48677NGu) this.A02;
                Map map2 = (Map) this.A00;
                for (?? r4 : listA07) {
                    if (r4 instanceof BugReportAttachmentResult$Success) {
                        r4 = (BugReportAttachmentResult$Success) r4;
                        BugReportAttachment bugReportAttachment = r4.A00;
                        String name = AnonymousClass001.A0G(bugReportAttachment.A03).getName();
                        C24750yX.A0F(map2);
                        AbstractC93734aB.A1S(bugReportAttachment.A00(), name, map2);
                        listA0t = c48677NGu.A0y;
                        if (listA0t == null) {
                            listA0t = AnonymousClass001.A0t();
                            c48677NGu.A0y = listA0t;
                        }
                    } else if (r4 instanceof BugReportAttachmentResult$Skipped) {
                        C24750yX.A0G(r4, 0);
                        listA0t = c48677NGu.A0x;
                        if (listA0t == null) {
                            listA0t = AnonymousClass001.A0t();
                            c48677NGu.A0x = listA0t;
                        }
                    } else {
                        if (!(r4 instanceof BugReportAttachmentResult$Failed)) {
                            throw C18N.A16();
                        }
                        C24750yX.A0G(r4, 0);
                        listA0t = c48677NGu.A0v;
                        if (listA0t == null) {
                            listA0t = AnonymousClass001.A0t();
                            c48677NGu.A0v = listA0t;
                        }
                    }
                    listA0t.add(r4);
                }
                return C0Es.A00;
            case 1:
                File file = (File) this.A01;
                try {
                    C3LT c3lt = (C3LT) C272118f.A01(131762);
                    C3LT c3lt2 = (C3LT) C272118f.A01(131763);
                    arrayListA0t = AnonymousClass001.A0t();
                    List list = c3lt.A03;
                    C24750yX.A0B(list);
                    arrayListA0t.addAll(list);
                    List list2 = c3lt2.A03;
                    C24750yX.A0B(list2);
                    arrayListA0t.addAll(list2);
                    c3mx = (C3MX) AbstractC272018e.A05(131568);
                    mqaA00 = NNX.A00(file, "mobileconfigs.txt");
                    try {
                        outputStream = mqaA00.A01;
                        bufferedWriter = new BufferedWriter(new PrintWriter(outputStream));
                    } catch (IOException e2) {
                        e = e2;
                        bufferedWriter = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (mqaA00 != null) {
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    mqaA00 = null;
                    bufferedWriter = null;
                }
                try {
                    try {
                        bufferedWriter.write(c3mx.A03(arrayListA0t));
                        bufferedWriter.newLine();
                        Uri uri = mqaA00.A00;
                        try {
                            bufferedWriter.close();
                        } catch (IOException e4) {
                            NHJ.A01("MobileConfig.Close", "failed to close MobileConfig writer", e4);
                        }
                        try {
                            outputStream.close();
                        } catch (IOException e5) {
                            NHJ.A01("MobileConfig.Close", "failed to close MobileConfig attachment", e5);
                        }
                        if (uri != null) {
                            Map map3 = (Map) this.A00;
                            C24750yX.A0F(map3);
                            AbstractC93734aB.A1S(uri, "mobileconfigs.txt", map3);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e6) {
                                NHJ.A01("MobileConfig.Close", "failed to close MobileConfig writer", e6);
                            }
                        }
                        if (mqaA00 != null) {
                            throw th;
                        }
                        try {
                            mqaA00.A01.close();
                            throw th;
                        } catch (IOException e7) {
                            NHJ.A01("MobileConfig.Close", "failed to close MobileConfig attachment", e7);
                            throw th;
                        }
                    }
                } catch (IOException e8) {
                    e = e8;
                    String str2 = NP9.A0P;
                    NHJ.A02(AbstractC10760Rg.A0Z(str2, "MobileConfig.Save"), "failed to save MobileConfig attachment", e);
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e9) {
                            NHJ.A00(str2, "MobileConfig.Close", "failed to close MobileConfig writer", e9);
                        }
                    }
                    if (mqaA00 != null) {
                        try {
                            mqaA00.A01.close();
                        } catch (IOException e10) {
                            NHJ.A00(str2, "MobileConfig.Close", "failed to close MobileConfig attachment", e10);
                        }
                    }
                    return C0Es.A00;
                }
                return C0Es.A00;
            case 2:
                N10 n10 = (N10) this.A02;
                return ((C5RA) C273418w.A0D(n10.A00)).A00((C49456Noc) C273418w.A0D(n10.A07), (C863740i) this.A00, Long.valueOf(((ThreadKey) this.A01).A0w()));
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                c5ra = (C5RA) ((NM9) this.A00).A03.get();
                laf = (LAF) this.A02;
                obj = this.A01;
                return c5ra.A00(laf, null, obj);
            case 7:
                c5ra = (C5RA) ((NM9) this.A00).A03.get();
                laf = (LAF) this.A01;
                obj = this.A02;
                return c5ra.A00(laf, null, obj);
            case 8:
                NxS nxS = (NxS) ((LFk) this.A00).A00;
                InterfaceC50841OfB interfaceC50841OfB = nxS.A02;
                interfaceC50841OfB.D12(nxS.A03);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = nxS.A05;
                MSh mSh = (MSh) this.A02;
                return interfaceC50841OfB.C6K(context, fbUserSession, mSh.A01, mSh.A02);
            case 9:
                fbSharedPreferencesA0Q = C18N.A0Q((C0M4) this.A01);
                c29071Hm = (C29071Hm) this.A02;
                str = "UIQR_SEMI_AUTOMATION_TEST_CASE_RUN_ID";
                return fbSharedPreferencesA0Q.BGI(c29071Hm.A00(str), "");
            case 10:
                fbSharedPreferencesA0Q = C18N.A0Q((C0M4) this.A01);
                c29071Hm = (C29071Hm) this.A02;
                str = "UIQR_SEMI_AUTOMATION_UNIXNAME";
                return fbSharedPreferencesA0Q.BGI(c29071Hm.A00(str), "");
        }
    }
}

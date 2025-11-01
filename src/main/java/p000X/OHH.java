package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.health.SystemHealthManager;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OHH implements Callable {

    /* renamed from: $t */
    public final int f3021$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public OHH(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f3021$t = i;
        this.A05 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
        this.A04 = obj;
        this.A00 = obj5;
        this.A02 = obj6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0184 A[PHI: r2 r3 r4 r5 r6 r9
      0x0184: PHI (r2v10 android.net.Uri) = (r2v9 android.net.Uri), (r2v17 android.net.Uri) binds: [B:60:0x0176, B:41:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0184: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v13 java.lang.String) binds: [B:60:0x0176, B:41:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0184: PHI (r4v7 ??) = (r4v6 ??), (r4v12 ??) binds: [B:60:0x0176, B:41:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0184: PHI (r5v9 ??) = (r5v8 ??), (r5v14 ??) binds: [B:60:0x0176, B:41:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0184: PHI (r6v4 ??) = (r6v3 ??), (r6v9 ??) binds: [B:60:0x0176, B:41:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0184: PHI (r9v10 java.lang.String) = (r9v1 java.lang.String), (r9v12 java.lang.String) binds: [B:60:0x0176, B:41:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v75, types: [X.3t2] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.LVM, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.LVN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16, types: [X.0NH] */
    /* JADX WARN: Type inference failed for: r3v11, types: [X.2L6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [X.3M7] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v10, types: [X.MQA] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.MQA] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.MQA] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.MQA] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws Throwable {
        boolean z;
        LVL lvl;
        C22I c22i;
        Collection collection;
        C0CN c0cn;
        NNI nni;
        SettableFuture settableFuture;
        FbUserSession fbUserSession;
        int i;
        String str;
        boolean z2;
        Object obj;
        String str2;
        ?? r4;
        ?? r6;
        ?? A00;
        BufferedWriter bufferedWriter;
        StringBuilder sbA0n;
        OutputStream outputStream;
        Uri uriFromFile;
        Object obj2;
        Uri uriFromFile2;
        switch (this.f3021$t) {
            case 0:
                NP9 np9 = (NP9) this.A05;
                C46219Lu4 c46219Lu4 = (C46219Lu4) C273418w.A0D(np9.A0D);
                InterfaceC876346d interfaceC876346d = (InterfaceC876346d) this.A04;
                String tag = interfaceC876346d.getTag();
                c46219Lu4.A09(tag);
                InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) this.A03;
                String filename = interfaceC876346d.getFilename();
                if (!NP9.A04(np9, interfaceC90164Io, filename)) {
                    z = interfaceC876346d.getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() ? false : true;
                }
                File fileA0F = AnonymousClass001.A0F((File) (z ? this.A00 : this.A01), filename);
                C55321RfK c55321RfK = new C55321RfK(fileA0F, 6);
                try {
                    try {
                        MMV extraFileFromWorkerThread = interfaceC876346d.getExtraFileFromWorkerThread((FbUserSession) this.A02, fileA0F);
                        if (extraFileFromWorkerThread instanceof LVP) {
                            String strA03 = C24750yX.A03(Uri.fromFile(fileA0F));
                            C24750yX.A0H(filename, 1, tag);
                            ?? lvn = new LVN();
                            lvn.A00 = filename;
                            lvn.A02 = tag;
                            lvn.A01 = strA03;
                            lvn.A03 = z;
                            lvl = lvn;
                        } else {
                            if (!(extraFileFromWorkerThread instanceof LVO)) {
                                throw C18N.A16();
                            }
                            c55321RfK.invoke();
                            String str3 = ((LVO) extraFileFromWorkerThread).A00;
                            AbstractC93764aE.A0j(1, filename, tag, str3);
                            ?? lvm = new LVM();
                            lvm.A00 = filename;
                            lvm.A01 = tag;
                            lvm.A02 = str3;
                            lvl = lvm;
                        }
                    } catch (Exception e) {
                        C18960nH.A0N("BugReportWriter", "Error processing provider %s", tag, e);
                        NHJ.A02(AbstractC10760Rg.A0k(NP9.A0P, "addExtraFileFromBugReportExtraFileProviders.", tag), "Failed to process BugReportExtraFileProvider", e);
                        c55321RfK.invoke();
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Unknown error";
                        }
                        C24750yX.A0G(filename, 1);
                        C24750yX.A0G(tag, 2);
                        LVL lvl2 = new LVL();
                        lvl2.A01 = filename;
                        lvl2.A02 = tag;
                        lvl2.A00 = message;
                        lvl = lvl2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return lvl;
                } finally {
                    ((C46219Lu4) C273418w.A0D(np9.A0D)).A08(tag);
                }
            case 1:
                NP9 np92 = (NP9) this.A05;
                InterfaceC90164Io interfaceC90164Io2 = (InterfaceC90164Io) this.A04;
                if (!NP9.A04(np92, interfaceC90164Io2, "dumpsys.txt")) {
                    boolean z3 = C18N.A1X(interfaceC90164Io2, 2342153590447276665L);
                    C0X0 c0x0 = (C0X0) this.A03;
                    File fileA06 = np92.A09.A06(L9S.A0C, C0RG.A00, "dumpsys.txt", null);
                    PrintWriter printWriter = null;
                    if (fileA06 == null) {
                        C18960nH.A0E("BugReportWriter", "Failed to create temp output file for sysdump");
                    } else {
                        try {
                            try {
                                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA06);
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStreamA0b);
                                FileDescriptor fd = fileOutputStreamA0b.getFD();
                                PrintWriter printWriter2 = new PrintWriter(bufferedOutputStream);
                                try {
                                    c0x0.A1Q("", fd, printWriter2, new String[0]);
                                    printWriter2.close();
                                } catch (IOException e2) {
                                    e = e2;
                                    printWriter = printWriter2;
                                    NHJ.A02(AbstractC10760Rg.A0Z(NP9.A0P, "DumpSys.Save"), "failed to save DumpSys attachment", e);
                                    if (printWriter != null) {
                                        printWriter.close();
                                    }
                                    uriFromFile2 = Uri.fromFile(fileA06);
                                    if (uriFromFile2 != null) {
                                    }
                                    return C0Es.A00;
                                } catch (Throwable th) {
                                    th = th;
                                    printWriter = printWriter2;
                                    printWriter.close();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (printWriter == null) {
                                    throw th;
                                }
                            }
                        } catch (IOException e3) {
                            e = e3;
                        }
                        uriFromFile2 = Uri.fromFile(fileA06);
                        if (uriFromFile2 != null) {
                            Map map = (Map) (z3 ? this.A00 : this.A01);
                            C24750yX.A0F(map);
                            AbstractC93734aB.A1S(uriFromFile2, "dumpsys.txt", map);
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                NP9 np93 = (NP9) this.A05;
                InterfaceC90164Io interfaceC90164Io3 = (InterfaceC90164Io) this.A03;
                str = "view_hierarchy.txt";
                if (!NP9.A04(np93, interfaceC90164Io3, "view_hierarchy.txt")) {
                    r6 = C18N.A1X(interfaceC90164Io3, 2342153590447866494L) ? 1 : 0;
                    File file = (File) this.A01;
                    Bundle bundle = (Bundle) this.A04;
                    A00 = AnonymousClass001.A0F(file, "view_hierarchy.txt");
                    r4 = np93.A0A;
                    C24750yX.A0G(C0RG.A01, 1);
                    ?? A01 = C3M7.A01(bundle, r4);
                    try {
                        C47P c47p = r4.A01;
                        new C82973t2(c47p, c47p._serializationConfig).A02().A04(A00, A01);
                        str2 = A01;
                    } catch (IOException e4) {
                        r4.A00.softReport(C3M7.class.getSimpleName(), "Error building view description JSON File", e4);
                        str2 = e4;
                    }
                    uriFromFile = Uri.fromFile(A00);
                    C24750yX.A0C(uriFromFile);
                    if (r6 == 0) {
                        obj2 = this.A02;
                        str2 = str2;
                        r4 = r4;
                        A00 = A00;
                        r6 = r6;
                    } else {
                        obj2 = this.A00;
                        str2 = str2;
                        r4 = r4;
                        A00 = A00;
                        r6 = r6;
                    }
                    Map map2 = (Map) obj2;
                    C24750yX.A0F(map2);
                    AbstractC93734aB.A1S(uriFromFile, str, map2);
                }
                return C0Es.A00;
            case 3:
                NP9 np94 = (NP9) this.A05;
                InterfaceC90164Io interfaceC90164Io4 = (InterfaceC90164Io) this.A04;
                str = "healthstats_json.txt";
                if (NP9.A04(np94, interfaceC90164Io4, "healthstats_json.txt") || C18N.A1X(interfaceC90164Io4, 2342153590449242767L)) {
                    z2 = true;
                    obj = this.A01;
                } else {
                    z2 = false;
                    obj = this.A02;
                }
                File file2 = (File) obj;
                str2 = "failed to close HealthStates attachment";
                r4 = "HealthStats.Attachment.Close";
                r6 = "HealthStats.Close";
                NN1 nn1 = (NN1) AbstractC272018e.A05(132424);
                try {
                    try {
                        A00 = NNX.A00(file2, "healthstats_json.txt");
                        try {
                            outputStream = A00.A01;
                            bufferedWriter = new BufferedWriter(new PrintWriter(outputStream));
                        } catch (IOException e5) {
                            e = e5;
                            bufferedWriter = null;
                        } catch (JSONException e6) {
                            e = e6;
                            bufferedWriter = null;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        A00 = 0;
                        bufferedWriter = null;
                    } catch (JSONException e8) {
                        e = e8;
                        A00 = 0;
                        bufferedWriter = null;
                    }
                    try {
                        SystemHealthManager systemHealthManager = nn1.A01;
                        Preconditions.checkNotNull(systemHealthManager);
                        ECJ.A1E(bufferedWriter, NN1.A01(systemHealthManager.takeMyUidSnapshot(), nn1));
                        uriFromFile = A00.A00;
                        try {
                            bufferedWriter.close();
                        } catch (IOException e9) {
                            NHJ.A01("HealthStats.Close", "failed to close HealthStates attachment writer", e9);
                        }
                        try {
                            outputStream.close();
                        } catch (IOException e10) {
                            NHJ.A01("HealthStats.Attachment.Close", "failed to close HealthStates attachment", e10);
                        }
                        if (uriFromFile != null) {
                            if (!z2) {
                                obj2 = this.A03;
                                str2 = str2;
                                r4 = r4;
                                A00 = A00;
                                r6 = r6;
                            }
                            Map map22 = (Map) obj2;
                            C24750yX.A0F(map22);
                            AbstractC93734aB.A1S(uriFromFile, str, map22);
                        }
                    } catch (IOException e11) {
                        e = e11;
                        String str4 = NP9.A0P;
                        NHJ.A02(AbstractC10760Rg.A0Z(str4, "HealthStats.Save"), "failed to save HealthStates attachment", e);
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e12) {
                                NHJ.A00(str4, "HealthStats.Close", "failed to close HealthStates attachment writer", e12);
                            }
                        }
                        if (A00 != 0) {
                            try {
                                A00.A01.close();
                            } catch (IOException e13) {
                                e = e13;
                                sbA0n = AnonymousClass001.A0n(str4);
                                NHJ.A02(AnonymousClass001.A0e("HealthStats.Attachment.Close", sbA0n), "failed to close HealthStates attachment", e);
                                return C0Es.A00;
                            }
                        }
                        return C0Es.A00;
                    } catch (JSONException e14) {
                        e = e14;
                        String str5 = NP9.A0P;
                        NHJ.A02(AbstractC10760Rg.A0Z(str5, "HealthStats.Generate"), "failed to generate HealthStates attachment", e);
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e15) {
                                NHJ.A00(str5, "HealthStats.Close", "failed to close HealthStates attachment writer", e15);
                            }
                        }
                        if (A00 != 0) {
                            try {
                                A00.A01.close();
                            } catch (IOException e16) {
                                e = e16;
                                sbA0n = AnonymousClass001.A0n(str5);
                                NHJ.A02(AnonymousClass001.A0e("HealthStats.Attachment.Close", sbA0n), "failed to close HealthStates attachment", e);
                                return C0Es.A00;
                            }
                        }
                        return C0Es.A00;
                    }
                    return C0Es.A00;
                } catch (Throwable th3) {
                    th = th3;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                            break;
                        } catch (IOException e17) {
                            NHJ.A01(r6, "failed to close HealthStates attachment writer", e17);
                            break;
                        }
                    }
                }
                break;
            case 4:
                c22i = (C22I) this.A03;
                collection = (Collection) this.A00;
                c0cn = (C0CN) this.A01;
                nni = (NNI) this.A05;
                settableFuture = (SettableFuture) this.A04;
                fbUserSession = (FbUserSession) this.A02;
                i = 0;
                c22i.A04(new NjR(fbUserSession, nni, settableFuture, collection, c0cn, i));
                return C0Es.A00;
            default:
                c22i = (C22I) this.A03;
                collection = (Collection) this.A00;
                c0cn = (C0CN) this.A01;
                nni = (NNI) this.A05;
                settableFuture = (SettableFuture) this.A04;
                fbUserSession = (FbUserSession) this.A02;
                i = 2;
                c22i.A04(new NjR(fbUserSession, nni, settableFuture, collection, c0cn, i));
                return C0Es.A00;
        }
        if (A00 != 0) {
            try {
                A00.A01.close();
                throw th;
            } catch (IOException e18) {
                NHJ.A01(r4, str2, e18);
                throw th;
            }
        }
    }
}

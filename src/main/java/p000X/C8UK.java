package p000X;

import android.content.Context;
import com.facebook.common.dextricks.Constants;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.filelogging.gen.LargeLogUploadProxy;
import com.facebook.rsys.filelogging.gen.LogFile;
import com.facebook.rsys.filelogging.gen.LogFileStats;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;

/* renamed from: X.8UK */
/* loaded from: classes5.dex */
public final class C8UK extends LargeLogUploadProxy {
    public final InterfaceC12540aG A00;
    public final Context A01;
    public final InterfaceC55860RrE A02;
    public final ExecutorService A03;

    public C8UK(Context context, InterfaceC12540aG interfaceC12540aG, InterfaceC55860RrE interfaceC55860RrE, ExecutorService executorService) {
        C24750yX.A0G(interfaceC55860RrE, 2);
        C24750yX.A0G(interfaceC12540aG, 3);
        this.A01 = context;
        this.A02 = interfaceC55860RrE;
        this.A00 = interfaceC12540aG;
        this.A03 = executorService;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0073: IGET (r1 I:X.0aG) = (r6 I:X.8UK) X.8UK.A00 X.0aG, block:B:60:0x0073 */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.8UK] */
    public static final void A00(final C8UK c8uk, File file, final String str, String str2, final String str3, final int i, int i2) throws IOException {
        ?? r6;
        try {
            C44926LCt c44926LCt = new C44926LCt(file, str2);
            LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("x-rp-rtc-logtype", String.valueOf(i2)));
            C51313OqE c51313OqE = new C51313OqE();
            c51313OqE.A0E = linkedHashMapA07;
            c51313OqE.A03(EnumC44931LCz.A1T);
            C51316OqH c51316OqH = new C51316OqH(c51313OqE);
            final LogFileStats logFileStats = null;
            if (i == 0) {
                try {
                    Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), AnonymousClass062.A05);
                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                    try {
                        String line = bufferedReader.readLine();
                        while (true) {
                            if (line == null) {
                                bufferedReader.close();
                                break;
                            }
                            LogFileStats logFileStatsCreateLogFileStats = LogFile.CProxy.createLogFileStats(line);
                            if (logFileStatsCreateLogFileStats != null) {
                                bufferedReader.close();
                                logFileStats = logFileStatsCreateLogFileStats;
                                break;
                            }
                            line = bufferedReader.readLine();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (FileNotFoundException | UnsatisfiedLinkError unused) {
                }
            }
            c8uk.A02.DBu(c51316OqH, c44926LCt, new InterfaceC55930Rsg() { // from class: X.98w
                @Override // p000X.InterfaceC55930Rsg
                public void BtI() {
                    C62112rg c62112rgA0A = C18O.A0A(c8uk.A00, "rtc_large_log_upload");
                    if (c62112rgA0A.isSampled()) {
                        C62112rg.A07(c62112rgA0A, "log_type", i);
                        c62112rgA0A.A0G("status");
                        c62112rgA0A.A0H("requestor");
                        c62112rgA0A.A7f("shared_call_id", str);
                        AbstractC165617oR.A14(c62112rgA0A, str3);
                    }
                }

                @Override // p000X.InterfaceC55930Rsg
                public void Bwf(C53928Qj7 c53928Qj7) {
                    C24750yX.A0G(c53928Qj7, 0);
                    String str4 = c53928Qj7.A03;
                    C24750yX.A0G(str4, 1);
                    String strOptString = new C21857AbW(str4).optString("manifoldPath");
                    C62112rg c62112rgA0A = C18O.A0A(c8uk.A00, "rtc_large_log_upload");
                    if (c62112rgA0A.isSampled()) {
                        C62112rg.A07(c62112rgA0A, "log_type", i);
                        C62112rg.A07(c62112rgA0A, "status", 6);
                        c62112rgA0A.A0H("requestor");
                        c62112rgA0A.A7f("manifold_path", strOptString);
                        c62112rgA0A.A7f("shared_call_id", str);
                        LogFileStats logFileStats2 = logFileStats;
                        c62112rgA0A.A6X("file_size_bytes", logFileStats2 != null ? C18N.A0l(logFileStats2.logBytes) : null);
                        c62112rgA0A.A6X("dropped_logs_count", logFileStats2 != null ? C18N.A0l(logFileStats2.droppedLogsCount) : null);
                        c62112rgA0A.A6X("dropped_log_bytes", logFileStats2 != null ? C18N.A0l(logFileStats2.droppedLogBytes) : null);
                        AbstractC165617oR.A14(c62112rgA0A, str3);
                    }
                }

                @Override // p000X.InterfaceC55930Rsg
                public void C4V(C52312PkR c52312PkR) {
                    C62112rg c62112rgA0A = C18O.A0A(c8uk.A00, "rtc_large_log_upload");
                    if (c62112rgA0A.isSampled()) {
                        C62112rg.A07(c62112rgA0A, "log_type", i);
                        c62112rgA0A.A0G("status");
                        c62112rgA0A.A0H("requestor");
                        c62112rgA0A.A7f("shared_call_id", str);
                        AbstractC165617oR.A14(c62112rgA0A, str3);
                    }
                }

                @Override // p000X.InterfaceC55930Rsg
                public void CMr(float f) {
                }

                @Override // p000X.InterfaceC55930Rsg
                public void onStart() {
                    C62112rg c62112rgA0A = C18O.A0A(c8uk.A00, "rtc_large_log_upload");
                    if (c62112rgA0A.isSampled()) {
                        C62112rg.A07(c62112rgA0A, "log_type", i);
                        C62112rg.A07(c62112rgA0A, "status", 4);
                        c62112rgA0A.A0H("requestor");
                        c62112rgA0A.A7f("shared_call_id", str);
                        LogFileStats logFileStats2 = logFileStats;
                        c62112rgA0A.A6X("file_size_bytes", logFileStats2 != null ? C18N.A0l(logFileStats2.logBytes) : null);
                        c62112rgA0A.A6X("dropped_logs_count", logFileStats2 != null ? C18N.A0l(logFileStats2.droppedLogsCount) : null);
                        c62112rgA0A.A6X("dropped_log_bytes", logFileStats2 != null ? C18N.A0l(logFileStats2.droppedLogBytes) : null);
                        AbstractC165617oR.A14(c62112rgA0A, str3);
                    }
                }
            });
        } catch (C52312PkR unused2) {
            C62112rg c62112rgA0A = C18O.A0A(r6.A00, "rtc_large_log_upload");
            if (c62112rgA0A.isSampled()) {
                C62112rg.A07(c62112rgA0A, "log_type", i);
                c62112rgA0A.A0G("status");
                c62112rgA0A.A0H("requestor");
                c62112rgA0A.A7f("shared_call_id", str);
                AbstractC165617oR.A14(c62112rgA0A, str3);
            }
        }
    }

    private final void A01(final String str, final String str2, String str3, final String str4, final int i, final int i2) throws IOException {
        String absolutePath = this.A01.getCacheDir().getAbsolutePath();
        StringBuilder sb = new StringBuilder();
        sb.append(absolutePath);
        sb.append("/RsysLogs/");
        sb.append(str2);
        sb.append('/');
        sb.append(str3);
        final File file = new File(sb.toString());
        boolean zExists = file.exists();
        C62112rg c62112rgA00 = C1NF.A00((C1NF) this.A00, C1OD.A02, "rtc_large_log_upload");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A69("log_type", Integer.valueOf(i));
            c62112rgA00.A69("status", Integer.valueOf(zExists ? 7 : 3));
            c62112rgA00.A69("requestor", 1);
            c62112rgA00.A7f("shared_call_id", str);
            c62112rgA00.A7f("local_call_id", str2);
            c62112rgA00.Beo();
        }
        if (zExists) {
            ExecutorService executorService = this.A03;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: X.98k
                    public static final String __redex_internal_original_name = "LargeLogUploadProxyImpl$uploadFile$1";

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        C8UK c8uk = this.A02;
                        String str5 = str;
                        File file2 = file;
                        int i3 = i;
                        C8UK.A00(c8uk, file2, str5, str4, str2, i3, i2);
                    }
                });
            } else {
                A00(this, file, str, str4, str2, i, i2);
            }
        }
    }

    @Override // com.facebook.rsys.filelogging.gen.LargeLogUploadProxy
    public void setStructuredLogger(McfReference mcfReference) {
    }

    @Override // com.facebook.rsys.filelogging.gen.LargeLogUploadProxy
    public void uploadAudioInput(String str, String str2) {
    }

    @Override // com.facebook.rsys.filelogging.gen.LargeLogUploadProxy
    public void uploadAudioOutput(String str, String str2) {
    }

    @Override // com.facebook.rsys.filelogging.gen.LargeLogUploadProxy
    public void uploadConsoleLog(String str, String str2) throws IOException {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        A01(str, str2, "ringbuffer.txt", "text/plain", 0, 1);
    }

    @Override // com.facebook.rsys.filelogging.gen.LargeLogUploadProxy
    public void uploadOnDemand(byte[] bArr) {
    }

    @Override // com.facebook.rsys.filelogging.gen.LargeLogUploadProxy
    public void uploadRtcEventLog(String str, String str2) throws IOException {
        A01(str, str2, "rtc-event-log.log", AnonymousClass000.A00(114), C24750yX.A0V(str, str2) ? 1 : 0, 2);
    }

    @Override // com.facebook.rsys.filelogging.gen.LargeLogUploadProxy
    public void uploadSdpLog(String str, String str2) throws IOException {
        C24750yX.A0I(str, str2);
        A01(str, str2, "sdp.txt", "text/plain", 2, 3);
    }

    @Override // com.facebook.rsys.filelogging.gen.LargeLogUploadProxy
    public void uploadZtConsoleLog(String str, String str2) throws IOException {
        A01(str, str2, "ringbuffer.zt.txt", "text/plain", 3, C24750yX.A0V(str, str2) ? 1 : 0);
    }
}

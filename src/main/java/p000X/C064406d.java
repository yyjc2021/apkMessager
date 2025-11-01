package p000X;

import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.writer.NativeTraceWriter;
import com.facebook.profilo.writer.NativeTraceWriterCallbacks;

/* renamed from: X.06d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C064406d extends Thread {
    public static final String __redex_internal_original_name = "LoggerWorkerThread";
    public final long A00;
    public final NativeTraceWriter A01;
    public final String A02;
    public final String A03;
    public final Buffer[] A04;
    public final C064506e A05;

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            try {
                AbstractC13400bm.A00(5, 1605780122);
                this.A01.loop();
                Buffer[] bufferArr = this.A04;
                int length = bufferArr.length;
                if (length > 1) {
                    String str = this.A03;
                    StringBuilder sbA0l = AnonymousClass001.A0l(str.length() + 2);
                    int i = 1;
                    do {
                        sbA0l.setLength(0);
                        sbA0l.append(str);
                        sbA0l.append('-');
                        sbA0l.append(i);
                        Buffer buffer = bufferArr[i];
                        String str2 = this.A02;
                        String string = sbA0l.toString();
                        NativeTraceWriter nativeTraceWriter = new NativeTraceWriter();
                        nativeTraceWriter.mHybridData = NativeTraceWriter.initHybrid(buffer, str2, string, null);
                        nativeTraceWriter.dump(this.A00);
                        i++;
                    } while (i < length);
                }
            } catch (RuntimeException e) {
                this.A05.onTraceWriteException(this.A00, e);
            }
        } finally {
            this.A05.A00();
        }
    }

    public C064406d(NativeTraceWriterCallbacks nativeTraceWriterCallbacks, String str, String str2, Buffer[] bufferArr, long j) {
        super("Prflo:Logger");
        this.A00 = j;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = bufferArr;
        C064506e c064506e = new C064506e(nativeTraceWriterCallbacks, bufferArr.length > 1);
        this.A05 = c064506e;
        NativeTraceWriter nativeTraceWriter = NativeTraceWriter.$redex_init_class;
        Buffer buffer = bufferArr[0];
        String strA0Z = AbstractC10760Rg.A0Z(str2, "-0");
        NativeTraceWriter nativeTraceWriter2 = new NativeTraceWriter();
        nativeTraceWriter2.mHybridData = NativeTraceWriter.initHybrid(buffer, str, strA0Z, c064506e);
        this.A01 = nativeTraceWriter2;
    }
}

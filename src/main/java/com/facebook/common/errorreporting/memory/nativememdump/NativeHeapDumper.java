package com.facebook.common.errorreporting.memory.nativememdump;

import android.os.Build;
import android.os.Debug;
import android.os.SystemClock;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.File;
import java.nio.ByteBuffer;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.C05E;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18Q;
import p000X.C19510oB;
import p000X.C20050pB;
import p000X.C4ZW;
import p000X.C80483oQ;
import p000X.C80553oX;
import p000X.C80563oY;
import p000X.InterfaceC93424Zc;

/* loaded from: classes3.dex */
public class NativeHeapDumper implements C4ZW {
    public static final boolean sIsArt;
    public final String mAslSessionId;
    public C80553oX mDumpSupporter;
    public boolean mInitialized;
    public final File mLogDir;
    public String mNextHprofFilename;
    public String mNextHprofId;
    public final LightweightQuickPerformanceLogger mQpl;
    public boolean mInitAttempted = false;
    public final ByteBuffer mDetailsBuffer = ByteBuffer.allocateDirect(512);
    public final ByteBuffer mSpaceStatsFilenameBuffer = ByteBuffer.allocateDirect(256);
    public final ByteBuffer mMapsFilenameBuffer = ByteBuffer.allocateDirect(256);

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    static {
        boolean z;
        C20050pB.loadLibrary("native_memdump");
        String property = System.getProperty("java.vm.version");
        if (property == null || property.startsWith("1.")) {
            z = false;
        } else {
            z = true;
            if (property.startsWith("0.")) {
            }
        }
        sIsArt = z;
    }

    public NativeHeapDumper(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, String str, File file) {
        this.mAslSessionId = str;
        this.mQpl = lightweightQuickPerformanceLogger;
        this.mLogDir = file;
    }

    public static void A00() {
        Debug.getRuntimeStats();
    }

    private void copyCharSequenceToBuffer(ByteBuffer byteBuffer, CharSequence charSequence) {
        byteBuffer.position(0);
        for (int i = 0; i < charSequence.length() && i < byteBuffer.capacity() - 1; i++) {
            byteBuffer.put((byte) charSequence.charAt(i));
        }
        byteBuffer.put((byte) 0);
    }

    public static native int forkAndDumpJavaHeap(String str, ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3);

    public static native int nativeInitialize(boolean z, int i, boolean z2, boolean z3, int i2, ByteBuffer byteBuffer);

    public static native int nativeWaitForDump(ByteBuffer byteBuffer);

    public static native void prepareForDump(Object obj, String str, ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, String str2, String str3);

    public boolean canDump(String str) {
        synchronized (this) {
            if (!this.mInitialized) {
                return false;
            }
            C80553oX c80553oX = this.mDumpSupporter;
            if (c80553oX != null && this.mNextHprofId != null && this.mNextHprofFilename != null) {
                InterfaceC93424Zc interfaceC93424Zc = c80553oX.A07;
                Runtime runtime = Runtime.getRuntime();
                String str2 = c80553oX.A0D;
                interfaceC93424Zc.Cqy(str2, System.currentTimeMillis(), runtime.freeMemory(), runtime.totalMemory(), runtime.maxMemory());
                interfaceC93424Zc.Cql("OOM", str, str2);
                synchronized (C80553oX.class) {
                    if (C80553oX.A0N) {
                        c80553oX.A07.Cqi("OOM", str, str2, "not_dumping_because_already_dumping");
                        return false;
                    }
                    if (!C80553oX.A03(c80553oX, "OOM", str)) {
                        if (C05E.A01().A07(C0RG.A00) <= 3 * Runtime.getRuntime().maxMemory()) {
                            c80553oX.A07.Cqi("OOM", str, str2, "not_dumping_because_no_space");
                            return false;
                        }
                        StringBuilder sb = c80553oX.A0I;
                        interfaceC93424Zc.Cqm(sb, "OOM", str, str2);
                        c80553oX.A03 = sb;
                        c80553oX.A04 = "OOM";
                        C80553oX c80553oX2 = this.mDumpSupporter;
                        String str3 = this.mNextHprofId;
                        String str4 = this.mNextHprofFilename;
                        C80563oY c80563oY = c80553oX2.A08;
                        c80563oY.A0A = c80553oX2.A0D;
                        c80563oY.A0G = c80553oX2.A0E;
                        c80563oY.A07 = str3;
                        c80563oY.A0C = "OOM";
                        c80563oY.A05 = Runtime.getRuntime().maxMemory();
                        c80563oY.A09 = str4;
                        c80563oY.A0B = str;
                        c80563oY.A00 = 0;
                        C80483oQ c80483oQ = c80553oX2.A0A;
                        StringBuilder sb2 = c80553oX2.A0F;
                        c80483oQ.A00(sb2);
                        c80563oY.A0H = !C19510oB.A09();
                        c80563oY.A0I = c80483oQ.A01();
                        c80563oY.A0E = C19510oB.A04 == null ? "" : C19510oB.A04.A04;
                        c80563oY.A0D = C19510oB.A01();
                        c80563oY.A08 = sb2;
                        c80563oY.A02 = C18N.A08(AbstractC76803hP.A0B(C18Q.A09()), 36595350452767480L);
                        c80563oY.A01 = 0;
                        c80563oY.A04 = SystemClock.uptimeMillis();
                        c80563oY.A03 = System.currentTimeMillis();
                        c80553oX2.A09.DDY(c80563oY);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    @Override // p000X.C4ZW
    public int dumpJavaHeap(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, StringBuilder sb) {
        synchronized (this) {
            if (!this.mInitialized) {
                sb.append("error on initialization");
                return 7;
            }
            if (charSequence2 == null || charSequence2.length() >= this.mSpaceStatsFilenameBuffer.capacity()) {
                charSequence2 = null;
            } else {
                copyCharSequenceToBuffer(this.mSpaceStatsFilenameBuffer, charSequence2);
            }
            if (charSequence3 == null || charSequence3.length() >= this.mMapsFilenameBuffer.capacity()) {
                charSequence3 = null;
            } else {
                copyCharSequenceToBuffer(this.mMapsFilenameBuffer, charSequence3);
            }
            int iForkAndDumpJavaHeap = forkAndDumpJavaHeap(charSequence.toString(), this.mSpaceStatsFilenameBuffer, charSequence2 != null ? charSequence2.length() : 0, this.mMapsFilenameBuffer, charSequence3 != null ? charSequence3.length() : 0, this.mDetailsBuffer, 0);
            this.mDetailsBuffer.position(0);
            ByteBuffer byteBuffer = this.mDetailsBuffer;
            while (true) {
                byte b = byteBuffer.get();
                if (b == 0) {
                    return iForkAndDumpJavaHeap;
                }
                sb.append((char) b);
            }
        }
    }

    @Override // p000X.C4ZW
    public int dumpJavaHeapAsync(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, StringBuilder sb, boolean z) {
        synchronized (this) {
            if (!this.mInitialized) {
                sb.append("error on initialization");
                return 7;
            }
            if (charSequence2 == null || charSequence2.length() >= this.mSpaceStatsFilenameBuffer.capacity()) {
                charSequence2 = null;
            } else {
                copyCharSequenceToBuffer(this.mSpaceStatsFilenameBuffer, charSequence2);
            }
            if (charSequence3 == null || charSequence3.length() >= this.mMapsFilenameBuffer.capacity()) {
                charSequence3 = null;
            } else {
                copyCharSequenceToBuffer(this.mMapsFilenameBuffer, charSequence3);
            }
            int iForkAndDumpJavaHeap = forkAndDumpJavaHeap(charSequence.toString(), this.mSpaceStatsFilenameBuffer, charSequence2 != null ? charSequence2.length() : 0, this.mMapsFilenameBuffer, charSequence3 != null ? charSequence3.length() : 0, this.mDetailsBuffer, z ? 1 : 2);
            if ((iForkAndDumpJavaHeap & 15) != 6) {
                return iForkAndDumpJavaHeap;
            }
            this.mDetailsBuffer.position(0);
            ByteBuffer byteBuffer = this.mDetailsBuffer;
            while (true) {
                byte b = byteBuffer.get();
                if (b == 0) {
                    return iForkAndDumpJavaHeap;
                }
                sb.append((char) b);
            }
        }
    }

    @Override // p000X.C4ZW
    public synchronized void initialize(boolean z, boolean z2, int i) {
        if (!this.mInitAttempted) {
            this.mInitAttempted = true;
            int iNativeInitialize = nativeInitialize(sIsArt, Build.VERSION.SDK_INT, z, z2, i, this.mDetailsBuffer);
            this.mInitialized = iNativeInitialize == 0;
            if (z && this.mLogDir != null) {
                EventBuilder eventBuilderMarkEventBuilder = this.mQpl.markEventBuilder(21372992, "init");
                if (eventBuilderMarkEventBuilder.isSampled()) {
                    eventBuilderMarkEventBuilder.annotate("asl_session_id", this.mAslSessionId);
                    eventBuilderMarkEventBuilder.annotate("result", this.mInitialized);
                    eventBuilderMarkEventBuilder.annotate("result_code", iNativeInitialize);
                    if (!this.mInitialized) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        ByteBuffer byteBuffer = this.mDetailsBuffer;
                        while (true) {
                            byte b = byteBuffer.get();
                            if (b == 0) {
                                break;
                            } else {
                                sbA0k.append((char) b);
                            }
                        }
                        eventBuilderMarkEventBuilder.annotate("error_msg", sbA0k.toString());
                    }
                    eventBuilderMarkEventBuilder.report();
                }
            }
            if (this.mInitialized) {
                A00();
            }
        }
    }

    @Override // p000X.C4ZW
    public void prepareForDump(C80553oX c80553oX, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
        CharSequence charSequence5 = charSequence3;
        CharSequence charSequence6 = charSequence4;
        synchronized (this) {
            if (this.mInitialized) {
                if (charSequence3 == null || charSequence5.length() >= this.mSpaceStatsFilenameBuffer.capacity()) {
                    charSequence5 = null;
                } else {
                    copyCharSequenceToBuffer(this.mSpaceStatsFilenameBuffer, charSequence5);
                }
                if (charSequence4 == null || charSequence6.length() >= this.mMapsFilenameBuffer.capacity()) {
                    charSequence6 = null;
                } else {
                    copyCharSequenceToBuffer(this.mMapsFilenameBuffer, charSequence6);
                }
                this.mNextHprofId = charSequence.toString();
                String string = charSequence2.toString();
                this.mNextHprofFilename = string;
                this.mDumpSupporter = c80553oX;
                ByteBuffer byteBuffer = this.mSpaceStatsFilenameBuffer;
                int length = charSequence5 == null ? 0 : charSequence5.length();
                ByteBuffer byteBuffer2 = this.mMapsFilenameBuffer;
                int length2 = charSequence6 == null ? 0 : charSequence6.length();
                File file = this.mLogDir;
                prepareForDump(this, string, byteBuffer, length, byteBuffer2, length2, file == null ? "" : new File(file, "oomthrow.bin").getPath(), this.mNextHprofId);
                if (this.mLogDir != null) {
                    EventBuilder eventBuilderMarkEventBuilder = this.mQpl.markEventBuilder(21372992, "prepare");
                    if (eventBuilderMarkEventBuilder.isSampled()) {
                        eventBuilderMarkEventBuilder.annotate("asl_session_id", this.mAslSessionId);
                        eventBuilderMarkEventBuilder.annotate("hprof_id", this.mNextHprofId);
                        eventBuilderMarkEventBuilder.report();
                    }
                }
            }
        }
    }

    @Override // p000X.C4ZW
    public int waitForDump(StringBuilder sb) {
        synchronized (this) {
            if (!this.mInitialized) {
                return 7;
            }
            this.mDetailsBuffer.position(0);
            int iNativeWaitForDump = nativeWaitForDump(this.mDetailsBuffer);
            this.mDetailsBuffer.position(0);
            ByteBuffer byteBuffer = this.mDetailsBuffer;
            while (true) {
                byte b = byteBuffer.get();
                if (b == 0) {
                    return iNativeWaitForDump;
                }
                sb.append((char) b);
            }
        }
    }
}

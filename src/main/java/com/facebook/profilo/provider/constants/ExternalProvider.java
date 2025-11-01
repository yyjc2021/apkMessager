package com.facebook.profilo.provider.constants;

import android.os.Process;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.logger.MultiBufferLogger;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC24870yj;
import p000X.C0DX;

/* loaded from: classes.dex */
public class ExternalProvider extends AbstractC24870yj {
    public MultiBufferLoggerLike A00;
    public final int A01;
    public final String A02;
    public volatile int A03;
    public volatile boolean A04;
    public volatile int A05;

    public final class MultiBufferLoggerLike {
        public int A00;
        public MultiBufferLogger A01;
        public boolean A02;

        public int A01(int i, int i2, int i3, int i4, long j) {
            return A00(0, i, i2, i3, i4, j);
        }

        public int A00(int i, int i2, int i3, int i4, int i5, long j) {
            boolean z;
            String line;
            int iIndexOf;
            String[] strArrSplit;
            String str = null;
            String str2 = null;
            String str3 = null;
            MultiBufferLogger multiBufferLogger = this.A01;
            if (multiBufferLogger == null) {
                return 0;
            }
            if (!this.A02 || (this.A00 & i) == 0) {
                z = false;
            } else {
                try {
                    line = new BufferedReader(new FileReader(AbstractC10760Rg.A0i("/proc/self/task/", "/stat", Process.myTid()))).readLine();
                } catch (IOException unused) {
                }
                if (line == null || (iIndexOf = line.indexOf(41)) < 0 || (strArrSplit = line.substring(iIndexOf + 2).split(" ")) == null || strArrSplit.length < 17) {
                    z = false;
                } else {
                    String str4 = strArrSplit[11];
                    String str5 = strArrSplit[12];
                    str = strArrSplit[16];
                    str3 = str4;
                    str2 = str5;
                    z = true;
                }
            }
            int iWriteStandardEntry = multiBufferLogger.writeStandardEntry(i2, i3, 0L, 0, i4, i5, j);
            if (z) {
                int iA02 = A02(0, 56, iWriteStandardEntry, "utm");
                if (iA02 != 0) {
                    A02(0, 57, iA02, str3);
                }
                int iA022 = A02(0, 56, iWriteStandardEntry, "stm");
                if (iA022 != 0) {
                    A02(0, 57, iA022, str2);
                }
                int iA023 = A02(0, 56, iWriteStandardEntry, "nice");
                if (iA023 != 0) {
                    A02(0, 57, iA023, str);
                }
            }
            return iWriteStandardEntry;
        }

        @NeverInline
        public int A02(int i, int i2, int i3, String str) {
            MultiBufferLogger multiBufferLogger = this.A01;
            if (multiBufferLogger == null) {
                return 0;
            }
            return multiBufferLogger.writeBytesEntry(i, i2, i3, str);
        }
    }

    public ExternalProvider(String str) {
        super(null, null);
        this.A01 = ProvidersRegistry.A00.A02(str);
        this.A02 = str;
        this.A04 = false;
        this.A03 = 0;
    }

    public MultiBufferLoggerLike A00() {
        if (this.A05 != 2) {
            if (this.mLoggerInitialized) {
                MultiBufferLogger logger = getLogger();
                boolean z = this.A04;
                int i = this.A03;
                MultiBufferLoggerLike multiBufferLoggerLike = new MultiBufferLoggerLike();
                multiBufferLoggerLike.A01 = logger;
                multiBufferLoggerLike.A02 = z;
                multiBufferLoggerLike.A00 = i;
                this.A00 = multiBufferLoggerLike;
                this.A05 = 2;
            } else if (this.A05 == 0) {
                MultiBufferLoggerLike multiBufferLoggerLike2 = new MultiBufferLoggerLike();
                multiBufferLoggerLike2.A01 = null;
                multiBufferLoggerLike2.A02 = false;
                multiBufferLoggerLike2.A00 = 0;
                this.A00 = multiBufferLoggerLike2;
                this.A05 = 1;
            }
        }
        return this.A00;
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return this.A01;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        return this.A01 & TraceEvents.sProviders;
    }

    @Override // p000X.AbstractC24870yj
    public boolean requiresSynchronousCallbacks() {
        return true;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        C0DX.A09(1916978890, C0DX.A03(1185053069));
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        C0DX.A09(863822343, C0DX.A03(-1882151981));
    }
}

package com.facebook.rsys.perf.holders.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class PerfLoggerHolder {
    public static InterfaceC881448s CONVERTER = S1J.A00(82);
    public static long sMcfTypeId;
    public final McfReference perfLogger;

    public PerfLoggerHolder(McfReference mcfReference) {
        if (mcfReference != null) {
            this.perfLogger = mcfReference;
        } else {
            C1RM.A00(mcfReference);
            throw C0RU.createAndThrow();
        }
    }

    public static native PerfLoggerHolder createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PerfLoggerHolder) {
            return this.perfLogger.equals(((PerfLoggerHolder) obj).perfLogger);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.perfLogger, 527);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PerfLoggerHolder{perfLogger=");
        return AbstractC165637oT.A0v(this.perfLogger, sbA0k);
    }
}

package com.facebook.profilo.provider.aslsession;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import p000X.C0KB;
import p000X.C19510oB;

/* loaded from: classes.dex */
public final class AslSessionIdProvider extends C0KB {
    public AslSessionIdProvider() {
        super(null, null);
    }

    static {
        ProvidersRegistry.A00.A02("asl_session");
    }

    @Override // p000X.C0KB
    public void A02(TraceContext traceContext) {
        Buffer buffer = traceContext.A09;
        BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8134124, 0, 0L), "Asl Session Id"), C19510oB.A02());
    }
}

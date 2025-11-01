package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextLifecycleCallbacks;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.01V */
/* loaded from: classes.dex */
public final class C01V extends AbstractC24870yj implements ReqContextLifecycleCallbacks, C0Jt {
    public static final int A00 = ProvidersRegistry.A00.A02("frameworks");
    public static final C01V A01 = new C01V(null, null);

    public C01V() {
        super(null, null);
    }

    @Override // p000X.C0Jt
    public C0w0 BKm() {
        return TraceEvents.isEnabled(A00) ? C0w0.FINE : C0w0.NONE;
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return A00;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        return A00 & TraceEvents.sProviders;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        C0DX.A09(1367702729, C0DX.A03(490300291));
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        C0DX.A09(-121883827, C0DX.A03(-369493429));
    }

    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
    public void onActivate(ReqContext reqContext) {
        String strValueOf;
        MultiBufferLogger logger = getLogger();
        int iWriteStandardEntry = logger.writeStandardEntry(7, 21, 0L, 0, 0, 0, 0L);
        String tag = reqContext.getTag();
        String strResolveType = ReqContextTypeResolver.resolveType(reqContext.getType());
        if (strResolveType != null && strResolveType.length() > 0) {
            tag = AbstractC10760Rg.A0k(strResolveType, "_", tag);
        }
        logger.writeBytesEntry(1, 83, iWriteStandardEntry, tag);
        int iWriteBytesEntry = logger.writeBytesEntry(1, 56, iWriteStandardEntry, "runnable_parent");
        if (!reqContext.hasParent() || (strValueOf = String.valueOf(reqContext.getParentSeqId())) == null) {
            strValueOf = StrictModeDI.empty;
        }
        logger.writeBytesEntry(1, 57, iWriteBytesEntry, strValueOf);
        logger.writeBytesEntry(1, 57, logger.writeBytesEntry(1, 56, iWriteStandardEntry, "runnable_identifier"), String.valueOf(reqContext.getCurrentSeqId()));
        logger.writeBytesEntry(1, 57, logger.writeBytesEntry(1, 56, iWriteStandardEntry, "app_custom_type"), String.valueOf(reqContext.getType()));
        if (!reqContext.isFlagOn(1)) {
            logger.writeBytesEntry(1, 57, logger.writeBytesEntry(1, 56, iWriteStandardEntry, "indirect_edge"), Boolean.TRUE.toString());
        }
        if (reqContext.isFlagOn(2)) {
            logger.writeBytesEntry(1, 57, logger.writeBytesEntry(1, 56, iWriteStandardEntry, "manual_point"), Boolean.TRUE.toString());
        }
    }

    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
    public void onDeactivate(ReqContext reqContext) {
        getLogger().writeStandardEntry(7, 22, 0L, 0, 0, 0, 0L);
    }
}

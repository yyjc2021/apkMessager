package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;

/* renamed from: X.JEd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40434JEd {
    public static final CallerContext A00(CallerContext callerContext, String str) {
        ContextChain contextChain = new ContextChain(callerContext.A01, MDo.__redex_internal_original_name, callerContext.A0G());
        contextChain.A01(AbstractC93724aA.A00(30), str);
        CallerContext callerContextA01 = CallerContext.A01(callerContext, contextChain);
        if (callerContextA01 != null) {
            return callerContextA01;
        }
        throw AnonymousClass001.A0O();
    }
}

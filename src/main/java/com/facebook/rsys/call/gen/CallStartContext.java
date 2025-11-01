package com.facebook.rsys.call.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C1RM;

/* loaded from: classes5.dex */
public class CallStartContext {
    public final Map contexts;

    public CallStartContext(Map map) {
        C1RM.A00(map);
        this.contexts = map;
    }

    public static native CallStartContext createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CallStartContext) {
            return this.contexts.equals(((CallStartContext) obj).contexts);
        }
        return false;
    }

    public int hashCode() {
        return 527 + this.contexts.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallStartContext{contexts=");
        return AbstractC165637oT.A0v(this.contexts, sbA0k);
    }
}

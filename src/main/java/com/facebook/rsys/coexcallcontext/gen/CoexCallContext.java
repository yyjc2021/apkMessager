package com.facebook.rsys.coexcallcontext.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CoexCallContext {
    public static InterfaceC881448s CONVERTER = S1J.A00(8);
    public static long sMcfTypeId;
    public final CowatchContext cowatchContext;

    public CoexCallContext(CowatchContext cowatchContext) {
        this.cowatchContext = cowatchContext;
    }

    public static native CoexCallContext createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoexCallContext) {
                CowatchContext cowatchContext = this.cowatchContext;
                CowatchContext cowatchContext2 = ((CoexCallContext) obj).cowatchContext;
                if (cowatchContext != null ? !cowatchContext.equals(cowatchContext2) : cowatchContext2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + AnonymousClass001.A00(this.cowatchContext);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoexCallContext{cowatchContext=");
        return AbstractC165637oT.A0v(this.cowatchContext, sbA0k);
    }
}

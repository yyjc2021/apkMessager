package com.facebook.rsys.view.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;

/* loaded from: classes5.dex */
public class ViewFeatureContext {
    public final ViewProxy proxy;

    public ViewFeatureContext(ViewProxy viewProxy) {
        C1RM.A00(viewProxy);
        this.proxy = viewProxy;
    }

    public static native ViewFeatureContext createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ViewFeatureContext) {
            return this.proxy.equals(((ViewFeatureContext) obj).proxy);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.proxy, 527);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ViewFeatureContext{proxy=");
        return AbstractC165637oT.A0v(this.proxy, sbA0k);
    }
}

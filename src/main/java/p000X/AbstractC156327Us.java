package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156327Us {
    @NeverInline
    public static final void A00() {
        if (!C24750yX.areEqual(AbstractC29461Jl.A01.getThread(), Thread.currentThread())) {
            throw AnonymousClass001.A0P("This method must be called on the receive thread!");
        }
    }
}

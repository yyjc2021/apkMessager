package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC10180Op implements Runnable {
    public static final String __redex_internal_original_name = "AppModuleSplitStateCache$ListenerSender$loadStateChanged$1";
    public final /* synthetic */ C08250Eh A00;
    public final /* synthetic */ String A01;

    @NeverInline
    public RunnableC10180Op(C08250Eh c08250Eh, String str) {
        this.A00 = c08250Eh;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.CCy(this.A01);
    }
}

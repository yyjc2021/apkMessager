package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0OY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0OY implements Runnable {
    public static final String __redex_internal_original_name = "AppModuleSplitStateCache$ListenerSender$downloadStateChanged$1";
    public final /* synthetic */ C08250Eh A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ String A02;

    @NeverInline
    public C0OY(C08250Eh c08250Eh, Integer num, String str) {
        this.A00 = c08250Eh;
        this.A02 = str;
        this.A01 = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.C1j(this.A02, this.A01);
    }
}

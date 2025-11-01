package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.0zL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0zL extends C0RQ implements Function0 {
    public static final C0zL A00 = new C0zL();

    public C0zL() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        try {
            return Class.forName("com.facebook.appperf.loopermessages.LooperMonitor");
        } catch (Exception unused) {
            return null;
        }
    }
}

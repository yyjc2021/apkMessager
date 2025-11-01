package p000X;

import java.util.Iterator;

/* renamed from: X.3XN, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3XN implements Runnable {
    public static final String __redex_internal_original_name = "AutomatedLoggingStateLogger$$ExternalSyntheticLambda1";
    public final /* synthetic */ C55872ea A00;
    public final /* synthetic */ C672332t A01;

    public /* synthetic */ C3XN(C55872ea c55872ea, C672332t c672332t) {
        this.A00 = c55872ea;
        this.A01 = c672332t;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C55872ea c55872ea = this.A00;
        C672332t c672332t = this.A01;
        Iterator it = c55872ea.A0F.iterator();
        while (it.hasNext()) {
            ((InterfaceC76113eW) it.next()).CEM(c672332t);
        }
    }
}

package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.RQc */
/* loaded from: classes10.dex */
public final class RunnableC54851RQc implements Runnable {
    public static final String __redex_internal_original_name = "ExoPlayerImpl$setUri$1";
    public final /* synthetic */ C6N0 A00;
    public final /* synthetic */ R5H A01;

    public RunnableC54851RQc(C6N0 c6n0, R5H r5h) {
        this.A01 = r5h;
        this.A00 = c6n0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC165147nR interfaceC165147nR = this.A01.A00;
        C6N0 c6n0 = this.A00;
        C132586Ll c132586Ll = (C132586Ll) interfaceC165147nR;
        C132586Ll.A0E(c132586Ll);
        List listSingletonList = Collections.singletonList(c6n0);
        C132586Ll.A0E(c132586Ll);
        C132586Ll.A0K(c132586Ll, listSingletonList, true);
    }
}

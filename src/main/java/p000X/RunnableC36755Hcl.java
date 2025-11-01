package p000X;

import com.facebook.rsys.netobject.gen.NetObjectSession;

/* renamed from: X.Hcl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36755Hcl implements Runnable {
    public static final String __redex_internal_original_name = "LmsRtssController$destroySession$1";
    public final /* synthetic */ C36556HYj A00;

    public RunnableC36755Hcl(C36556HYj c36556HYj) {
        this.A00 = c36556HYj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36556HYj c36556HYj = this.A00;
        NetObjectSession netObjectSession = c36556HYj.A00;
        if (netObjectSession != null) {
            netObjectSession.destroy();
        }
        c36556HYj.A00 = null;
    }
}

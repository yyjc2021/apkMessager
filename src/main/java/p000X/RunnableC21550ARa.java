package p000X;

import android.content.Context;
import java.util.Map;

/* renamed from: X.ARa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21550ARa implements Runnable {
    public static final String __redex_internal_original_name = "InspirationMsqrdCapabilityHelper$getMediaEffectServiceHostCapabilitiesMap$buildCapabilitiesRunnable$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C21075A1l A01;

    public RunnableC21550ARa(Context context, C21075A1l c21075A1l) {
        this.A01 = c21075A1l;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C21075A1l c21075A1l = this.A01;
        if (c21075A1l.A02 == null) {
            Context context = this.A00;
            Map mapA01 = AbstractC175188Fq.A01(context, (C21266AEv) C273418w.A0D(c21075A1l.A01), C21075A1l.A00(context, c21075A1l));
            if (mapA01 == null) {
                throw AnonymousClass001.A0O();
            }
            c21075A1l.A02 = mapA01;
        }
    }
}

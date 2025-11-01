package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RSC implements Runnable {
    public static final String __redex_internal_original_name = "UploadSettingsAsyncListener$onComplete$1";
    public final /* synthetic */ RCJ A00;
    public final /* synthetic */ List A01;

    public RSC(RCJ rcj, List list) {
        this.A00 = rcj;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.BwS(this.A01);
    }
}

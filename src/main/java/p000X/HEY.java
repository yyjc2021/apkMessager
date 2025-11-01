package p000X;

import android.content.Context;

/* loaded from: classes7.dex */
public final class HEY implements Runnable {
    public static final String __redex_internal_original_name = "InboxPymkRepository$fetchInitialSuggestionsForStories$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ InterfaceC88664Bi A02;
    public final /* synthetic */ C21D A03;

    public HEY(Context context, InterfaceC88664Bi interfaceC88664Bi, C21D c21d, int i) {
        this.A03 = c21d;
        this.A01 = context;
        this.A00 = i;
        this.A02 = interfaceC88664Bi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A03(this.A01, this.A02, null, AbstractC22351AkC.A00(115), this.A00, true, false, true);
    }
}

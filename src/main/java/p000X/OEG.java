package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class OEG implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchFb4aMarkerStateHelper$enqueueStatesTask$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC50486OUy A01;
    public final /* synthetic */ C139446fu A02;

    public OEG(InterfaceC50486OUy interfaceC50486OUy, C139446fu c139446fu, int i) {
        this.A02 = c139446fu;
        this.A00 = i;
        this.A01 = interfaceC50486OUy;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object objA0x;
        C139446fu c139446fu = this.A02;
        int i = this.A00;
        if (i != -1) {
            Map map = c139446fu.A03;
            Integer numValueOf = Integer.valueOf(i);
            if (!map.containsKey(numValueOf) || (objA0x = map.get(numValueOf)) == null) {
                objA0x = AnonymousClass001.A0x();
            }
        }
        this.A01.accept(objA0x);
    }
}

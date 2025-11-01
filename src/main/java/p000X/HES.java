package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class HES implements Runnable {
    public static final String __redex_internal_original_name = "PlayIntegrityAttestationRunner$scheduleTokenRetrieval$2$1";
    public final /* synthetic */ InterfaceC36332HOh A00;
    public final /* synthetic */ GKK A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ List A03;

    public HES(InterfaceC36332HOh interfaceC36332HOh, GKK gkk, String str, List list) {
        this.A01 = gkk;
        this.A02 = str;
        this.A00 = interfaceC36332HOh;
        this.A03 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GKK.A00(this.A00, this.A01, this.A02, this.A03);
    }
}

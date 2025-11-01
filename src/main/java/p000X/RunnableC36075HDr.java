package p000X;

import com.facebook.messaging.montage.model.art.ArtItem;

/* renamed from: X.HDr */
/* loaded from: classes7.dex */
public final class RunnableC36075HDr implements Runnable {
    public static final String __redex_internal_original_name = "MontageStickerArtPickerLoader$QueryListener$onSuccessfulResult$1";
    public final /* synthetic */ C30615EWh A00;
    public final /* synthetic */ C42360K4o A01;
    public final /* synthetic */ ArtItem A02;

    public RunnableC36075HDr(C30615EWh c30615EWh, C42360K4o c42360K4o, ArtItem artItem) {
        this.A01 = c42360K4o;
        this.A02 = artItem;
        this.A00 = c30615EWh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArtItem artItem;
        C4G2 c4g2 = this.A01.A00;
        if (c4g2 == null || (artItem = this.A02) == null) {
            return;
        }
        c4g2.CCl(this.A00.A00, artItem);
    }
}

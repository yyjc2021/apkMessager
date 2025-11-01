package p000X;

import com.facebook.messaging.montage.model.art.ArtItem;
import java.util.List;

/* renamed from: X.HDo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36072HDo implements Runnable {
    public static final String __redex_internal_original_name = "ArtItemLoader$onArtItemFetchSuccess$1";
    public final /* synthetic */ C92154So A00;
    public final /* synthetic */ C34700Gds A01;
    public final /* synthetic */ ArtItem A02;

    public RunnableC36072HDo(C92154So c92154So, C34700Gds c34700Gds, ArtItem artItem) {
        this.A01 = c34700Gds;
        this.A00 = c92154So;
        this.A02 = artItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34700Gds c34700Gds = this.A01;
        List list = C34700Gds.A08;
        C4G2 c4g2 = c34700Gds.A01;
        if (c4g2 != null) {
            c4g2.CCl(this.A00, this.A02);
        }
    }
}

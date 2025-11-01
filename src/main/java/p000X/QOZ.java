package p000X;

import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyStickerInfo;
import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyTextInfo;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QOZ {
    public float A00;
    public int A01;
    public MediaAccuracyStickerInfo A02;
    public MediaAccuracyTextInfo A03;
    public MGI A04;
    public PersistableRect A05;
    public String A06;
    public String A07;
    public Set A08 = AnonymousClass001.A0x();

    public void A00(MGI mgi) {
        this.A04 = mgi;
        C2N6.A07(mgi, "overlayParamType");
        if (this.A08.contains("overlayParamType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A08);
        this.A08 = hashSetA0y;
        hashSetA0y.add("overlayParamType");
    }
}

package p000X;

import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyAspectRatioDetail;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QPg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53579QPg {
    public MediaAccuracyAspectRatioDetail A00;
    public MediaAccuracyAspectRatioDetail A01;
    public MediaAccuracyAspectRatioDetail A02;
    public Set A03 = AnonymousClass001.A0x();

    public C53579QPg A00(MediaAccuracyAspectRatioDetail mediaAccuracyAspectRatioDetail) {
        this.A01 = mediaAccuracyAspectRatioDetail;
        C2N6.A07(mediaAccuracyAspectRatioDetail, "aspectRatioDetailCompare");
        if (!this.A03.contains("aspectRatioDetailCompare")) {
            HashSet hashSetA0y = C18N.A0y(this.A03);
            this.A03 = hashSetA0y;
            hashSetA0y.add("aspectRatioDetailCompare");
        }
        return this;
    }

    public void A01(MediaAccuracyAspectRatioDetail mediaAccuracyAspectRatioDetail) {
        this.A00 = mediaAccuracyAspectRatioDetail;
        C2N6.A07(mediaAccuracyAspectRatioDetail, "aspectRatioDetailBase");
        if (this.A03.contains("aspectRatioDetailBase")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A03);
        this.A03 = hashSetA0y;
        hashSetA0y.add("aspectRatioDetailBase");
    }
}

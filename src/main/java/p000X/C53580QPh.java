package p000X;

import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyOverlayParamsListDetail;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QPh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53580QPh {
    public MediaAccuracyOverlayParamsListDetail A00;
    public MediaAccuracyOverlayParamsListDetail A01;
    public ImmutableList A02;
    public Set A03 = AnonymousClass001.A0x();

    public C53580QPh A00(MediaAccuracyOverlayParamsListDetail mediaAccuracyOverlayParamsListDetail) {
        this.A01 = mediaAccuracyOverlayParamsListDetail;
        C2N6.A07(mediaAccuracyOverlayParamsListDetail, "overlayParamsListDetailCompare");
        if (!this.A03.contains("overlayParamsListDetailCompare")) {
            HashSet hashSetA0y = C18N.A0y(this.A03);
            this.A03 = hashSetA0y;
            hashSetA0y.add("overlayParamsListDetailCompare");
        }
        return this;
    }

    public void A01(MediaAccuracyOverlayParamsListDetail mediaAccuracyOverlayParamsListDetail) {
        this.A00 = mediaAccuracyOverlayParamsListDetail;
        C2N6.A07(mediaAccuracyOverlayParamsListDetail, "overlayParamsListDetailBase");
        if (this.A03.contains("overlayParamsListDetailBase")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A03);
        this.A03 = hashSetA0y;
        hashSetA0y.add("overlayParamsListDetailBase");
    }
}

package p000X;

import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.inspiration.model.InspirationEffectsModel;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleParams;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QOa */
/* loaded from: classes10.dex */
public final class C53559QOa {
    public InspirationEffectWithSource A00;
    public InspirationEffectsModel A01;
    public InspirationVideoEditingData A02;
    public InspirationDoodleParams A03;
    public InspirationZoomCropParams A04;
    public Boolean A06;
    public String A07;
    public Set A08 = AnonymousClass001.A0x();
    public ImmutableList A05 = ImmutableList.m410of();

    public void A00(InspirationDoodleParams inspirationDoodleParams) {
        this.A03 = inspirationDoodleParams;
        C2N6.A07(inspirationDoodleParams, "inspirationDoodleParams");
        if (this.A08.contains("inspirationDoodleParams")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A08);
        this.A08 = hashSetA0y;
        hashSetA0y.add("inspirationDoodleParams");
    }
}

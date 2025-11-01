package p000X;

import com.facebook.messaging.photos.editing.TextStylesLayout;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import java.util.List;

/* loaded from: classes8.dex */
public final class K9C implements InterfaceC44509Kxr {
    public final /* synthetic */ TextStylesLayout A00;

    public K9C(TextStylesLayout textStylesLayout) {
        this.A00 = textStylesLayout;
    }

    @Override // p000X.InterfaceC44509Kxr
    public void C2x() {
    }

    @Override // p000X.InterfaceC44509Kxr
    public void CW5() {
    }

    @Override // p000X.InterfaceC44509Kxr
    public void CdF(float f) {
        TextStylesLayout textStylesLayout = this.A00;
        List list = TextStylesLayout.A0F;
        C40619JLn c40619JLn = textStylesLayout.A03;
        if (c40619JLn == null || C42041JuR.A04(c40619JLn.A00) == null) {
            return;
        }
        TextLayer textLayerA04 = C42041JuR.A04(textStylesLayout.A03.A00);
        C40619JLn c40619JLn2 = textStylesLayout.A03;
        float f2 = textLayerA04.A00;
        float f3 = textLayerA04.A02;
        float f4 = (((f - 0.0f) / (1.0f - 0.0f)) * (48.0f - 12.0f)) + 12.0f;
        TextLayer textLayerA042 = C42041JuR.A04(c40619JLn2.A00);
        if (textLayerA042 != null) {
            textLayerA042.A0B(f2, f3, f4);
        }
    }
}

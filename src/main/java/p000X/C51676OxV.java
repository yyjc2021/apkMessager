package p000X;

import android.opengl.Matrix;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.ColorFilter;
import redex.C$StoreFenceHelper;

/* renamed from: X.OxV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51676OxV extends AbstractC54361R2l {
    public final float[] A00;

    public C51676OxV(ColorFilter colorFilter, InterfaceC55630Rls interfaceC55630Rls) {
        C18P.A1I(colorFilter, interfaceC55630Rls);
        this.A01 = interfaceC55630Rls;
        super.A00 = colorFilter;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = AbstractC50863Ofy.A1Y();
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9J(FilterManagerImpl filterManagerImpl, float[] fArr, float[] fArr2) {
        C24750yX.A0G(filterManagerImpl, 0);
        C18P.A1I(fArr, fArr2);
        float[] fArr3 = this.A00;
        ColorFilter colorFilter = (ColorFilter) super.A00;
        Matrix.multiplyMM(fArr3, 0, fArr, 0, colorFilter.A09, 0);
        filterManagerImpl.setFloatArrayParameter("texture_transform", fArr3);
        if (!colorFilter.A07) {
            fArr2 = colorFilter.A08;
        }
        filterManagerImpl.setFloatArrayParameter("content_transform", fArr2);
    }

    @Override // p000X.InterfaceC55982Rti
    public void A9L(FilterManagerImpl filterManagerImpl) {
        C24750yX.A0G(filterManagerImpl, 0);
        ColorFilter colorFilter = (ColorFilter) super.A00;
        boolean z = colorFilter.A04;
        if (z && !C24750yX.areEqual(colorFilter.A02, "normal")) {
            throw AnonymousClass001.A0P("Alpha blending is only supported in the normal color filter");
        }
        filterManagerImpl.setFloatParameter("strength", colorFilter.A00);
        if (C24750yX.areEqual(colorFilter.A02, "normal")) {
            filterManagerImpl.setBoolParameter("is_blend_enabled", z);
        }
        String str = colorFilter.A03;
        if (str != null) {
            filterManagerImpl.setStringParameter("lut_path", str);
        }
    }
}

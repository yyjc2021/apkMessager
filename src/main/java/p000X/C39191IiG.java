package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;
import com.facebook.messaging.photos.editing.ColorAdjustmentControlsLayout;
import com.facebook.widget.CustomFrameLayout;
import java.util.EnumMap;
import java.util.Iterator;

/* renamed from: X.IiG */
/* loaded from: classes8.dex */
public final class C39191IiG extends CustomFrameLayout {
    public C40620JLo A00;
    public ColorAdjustmentControlsLayout A01;
    public EnumMap A02;

    public static void A00(C39191IiG c39191IiG) {
        if (c39191IiG.A01 != null) {
            boolean zA0W = c39191IiG.A0W();
            C38783IZd c38783IZd = c39191IiG.A01.A01;
            if (zA0W) {
                if (c38783IZd != null) {
                    c38783IZd.A01();
                }
            } else if (c38783IZd != null) {
                c38783IZd.A00();
            }
        }
    }

    public void A0U() {
        JYV jyv;
        ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView;
        for (EnumC39885IwU enumC39885IwU : EnumC39885IwU.values()) {
            this.A02.put((EnumMap) enumC39885IwU, (EnumC39885IwU) 0);
        }
        ColorAdjustmentControlsLayout colorAdjustmentControlsLayout = this.A01;
        if (colorAdjustmentControlsLayout != null) {
            C38783IZd c38783IZd = colorAdjustmentControlsLayout.A01;
            if (c38783IZd != null) {
                c38783IZd.A00();
            }
            ColorAdjustmentControlsLayout colorAdjustmentControlsLayout2 = this.A01;
            colorAdjustmentControlsLayout2.A04.setProgress(100);
            colorAdjustmentControlsLayout2.A0U(0);
        }
        C40620JLo c40620JLo = this.A00;
        if (c40620JLo == null || (jyv = c40620JLo.A00.A0T) == null) {
            return;
        }
        C42349K4c c42349K4c = jyv.A00;
        CallerContext callerContext = C42349K4c.A1j;
        J7F j7f = c42349K4c.A15;
        if (j7f == null || (colorAdjustmentGLSurfaceView = j7f.A01) == null) {
            return;
        }
        C42117Jvk c42117Jvk = colorAdjustmentGLSurfaceView.A00;
        float f = 0.0f / 100.0f;
        c42117Jvk.A00 = f;
        c42117Jvk.A01 = f;
        c42117Jvk.A02 = f;
        c42117Jvk.A03 = f;
        colorAdjustmentGLSurfaceView.requestRender();
    }

    public void A0V(EnumC39885IwU enumC39885IwU) {
        ColorAdjustmentControlsLayout colorAdjustmentControlsLayout = this.A01;
        if (colorAdjustmentControlsLayout != null) {
            colorAdjustmentControlsLayout.A0V(enumC39885IwU);
            EnumMap enumMap = this.A02;
            Object obj = enumMap.get(enumC39885IwU);
            Integer numA10 = AbstractC93734aB.A10();
            if (obj == null) {
                obj = numA10;
            }
            Number number = (Number) obj;
            int iIntValue = number.intValue();
            enumMap.put((EnumMap) enumC39885IwU, (EnumC39885IwU) number);
            ColorAdjustmentControlsLayout colorAdjustmentControlsLayout2 = this.A01;
            colorAdjustmentControlsLayout2.A04.setProgress(iIntValue + 100);
            colorAdjustmentControlsLayout2.A0U(iIntValue);
        }
    }

    public boolean A0W() {
        Iterator itA11 = AnonymousClass001.A11(this.A02);
        while (itA11.hasNext()) {
            if (C18P.A08(itA11) != 0) {
                return true;
            }
        }
        return false;
    }
}

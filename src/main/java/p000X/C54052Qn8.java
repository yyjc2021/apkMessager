package p000X;

import android.graphics.RectF;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;

/* renamed from: X.Qn8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54052Qn8 {
    public static final float A00(int i, int i2, int i3, int i4) {
        if (i / i2 >= i3 / i4) {
            return (float) Math.sqrt(r2 / r1);
        }
        return 1.0f;
    }

    public static final RectF A01(InterfaceC55659RmM interfaceC55659RmM) {
        PersistableRect persistableRectAyP;
        C24750yX.A0G(interfaceC55659RmM, 0);
        if (interfaceC55659RmM.Atf().A04 == Integer.MIN_VALUE) {
            throw C18N.A0k();
        }
        InspirationEditingData inspirationEditingDataA09 = C54099Qoy.A09(interfaceC55659RmM);
        return (inspirationEditingDataA09 == null || (persistableRectAyP = inspirationEditingDataA09.AyP()) == null) ? AbstractC50864Ofz.A0R() : AbstractC53947Qjd.A01(persistableRectAyP);
    }

    public static final C174378Ce A02(ComposerMedia composerMedia) {
        PersistableRect persistableRectAyP;
        int i;
        int i2;
        if (!AbstractC54084QoI.A01(composerMedia)) {
            throw AnonymousClass001.A0P("We do not support crop or rotate video at the moment.");
        }
        InspirationEditingData inspirationEditingData = composerMedia.A0H;
        if (inspirationEditingData == null || (persistableRectAyP = inspirationEditingData.AyP()) == null) {
            persistableRectAyP = C53939QjM.A06;
        }
        MediaData mediaDataA01 = composerMedia.A01();
        C24750yX.A0C(mediaDataA01);
        int i3 = inspirationEditingData != null ? inspirationEditingData.A04 : 0;
        float f = persistableRectAyP.A02 - persistableRectAyP.A01;
        float f2 = persistableRectAyP.A00 - persistableRectAyP.A03;
        if (i3 % 180 == 0) {
            i = mediaDataA01.width;
            i2 = mediaDataA01.height;
        } else {
            i = mediaDataA01.height;
            i2 = mediaDataA01.width;
        }
        return new C174378Ce((int) (i * f), (int) (i2 * f2));
    }

    public static final InspirationZoomCropParams A03(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationEditingData inspirationEditingDataA09 = C54099Qoy.A09(interfaceC55659RmM);
        if (inspirationEditingDataA09 != null) {
            return inspirationEditingDataA09.A0N;
        }
        return null;
    }

    public static final boolean A04(InspirationZoomCropParams inspirationZoomCropParams, boolean z) {
        if (inspirationZoomCropParams == null) {
            return false;
        }
        if (AbstractC18580mU.A00(0.0f, inspirationZoomCropParams.A02) && AbstractC18580mU.A00(0.0f, inspirationZoomCropParams.A05) && inspirationZoomCropParams.A03 == 0.0f) {
            if (AbstractC18580mU.A00(inspirationZoomCropParams.A04, z ? 1.0f : inspirationZoomCropParams.A00)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A05(PersistableRect persistableRect) {
        float f = persistableRect.A01;
        PersistableRect persistableRect2 = C53939QjM.A06;
        return (f == persistableRect2.A01 && persistableRect.A03 == persistableRect2.A03 && persistableRect.A02 == persistableRect2.A02 && persistableRect.A00 == persistableRect2.A00) ? false : true;
    }

    public final InspirationZoomCropParams A06(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationZoomCropParams inspirationZoomCropParamsA03 = A03(interfaceC55659RmM);
        return inspirationZoomCropParamsA03 == null ? new InspirationZoomCropParams(1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0, 0, false, false, false) : inspirationZoomCropParamsA03;
    }

    public final boolean A07(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfiguration = interfaceC56063RvD.Afo().A11;
        if (inspirationConfiguration == null) {
            throw AnonymousClass001.A0O();
        }
        if (!inspirationConfiguration.Al4().A05) {
            return false;
        }
        InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC56063RvD;
        return AbstractC54096Qov.A0O((InterfaceC55644Rm7) interfaceC55659RmM) || AbstractC54100Qp2.A0f(interfaceC55659RmM);
    }

    public final boolean A08(InspirationEditingData inspirationEditingData) {
        return inspirationEditingData != null && A04(inspirationEditingData.A0N, true);
    }

    public final boolean A09(InspirationEditingData inspirationEditingData) {
        return inspirationEditingData != null && A04(inspirationEditingData.A0N, false);
    }
}

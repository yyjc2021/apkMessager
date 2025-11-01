package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* renamed from: X.R5x, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54439R5x implements InterfaceC55909RsB {
    public static final void A00(C53912QiU c53912QiU, P6K p6k, String str, String str2) {
        C54356R2d c54356R2dA03;
        Integer num;
        String str3;
        R71 r71A04 = c53912QiU.A04(str2);
        if (r71A04 == null || (c54356R2dA03 = c53912QiU.A03(str2)) == null) {
            return;
        }
        c54356R2dA03.A01(str);
        String str4 = p6k != null ? p6k.A08 : null;
        Integer[] numArrA00 = C0RG.A00(5);
        int length = numArrA00.length;
        int i = 0;
        while (true) {
            if (i < length) {
                num = numArrA00[i];
                switch (num.intValue()) {
                    case 1:
                        str3 = "ellipse";
                        break;
                    case 2:
                        str3 = "split";
                        break;
                    case 3:
                        str3 = "shutter";
                        break;
                    case 4:
                        str3 = XplatRemoteAsset.UNKNOWN;
                        break;
                    default:
                        str3 = "rectangle";
                        break;
                }
                if (!str3.equalsIgnoreCase(str4)) {
                    i++;
                }
            } else {
                num = null;
            }
        }
        if (p6k == null || num == null) {
            r71A04.A00 = null;
        } else {
            C03G c03g = new C03G();
            ValueMapFilterModel valueMapFilterModel = r71A04.A00;
            c03g.element = valueMapFilterModel;
            if (valueMapFilterModel == null) {
                float[] fArr = {p6k.A06, p6k.A04};
                float[] fArr2 = {p6k.A00, p6k.A01};
                float f = p6k.A05;
                float f2 = p6k.A02;
                float f3 = p6k.A03;
                boolean z = p6k.A09;
                ValueMapFilterModel valueMapFilterModelA01 = QSg.A01(null, "mask", null, null, 118, AbstractC93744aC.A1X(num, C0RG.A0Y));
                valueMapFilterModelA01.A05("shapeType", Integer.valueOf(num.intValue()));
                valueMapFilterModelA01.A07("shapeSize", fArr);
                valueMapFilterModelA01.A07("center", fArr2);
                AbstractC50863Ofy.A1L(valueMapFilterModelA01, "rotationDegrees", f);
                AbstractC50863Ofy.A1L(valueMapFilterModelA01, "cornerRadius", f2);
                AbstractC50863Ofy.A1L(valueMapFilterModelA01, "featherAlpha", f3);
                valueMapFilterModelA01.A03("inverted", Boolean.valueOf(z));
                AbstractC50863Ofy.A1L(valueMapFilterModelA01, "premultiplyAlpha", 1.0f);
                valueMapFilterModelA01.A03("is_blend_enabled", true);
                c03g.element = valueMapFilterModelA01;
            } else {
                valueMapFilterModel.setEnabled(AbstractC93744aC.A1X(num, C0RG.A0Y));
                valueMapFilterModel.A05("shapeType", num);
                ((ValueMapFilterModel) c03g.element).A07("shapeSize", new float[]{p6k.A06, p6k.A04});
                ((ValueMapFilterModel) c03g.element).A07("center", new float[]{p6k.A00, p6k.A01});
                ((ValueMapFilterModel) c03g.element).A04("rotationDegrees", Float.valueOf(p6k.A05));
                ((ValueMapFilterModel) c03g.element).A04("cornerRadius", Float.valueOf(p6k.A02));
                ((ValueMapFilterModel) c03g.element).A04("featherAlpha", Float.valueOf(p6k.A03));
                ((ValueMapFilterModel) c03g.element).A03("inverted", Boolean.valueOf(p6k.A09));
            }
            c54356R2dA03.A00(p6k, str, new C22377Akd(c03g, 37));
            r71A04.A00 = (ValueMapFilterModel) c03g.element;
        }
        c53912QiU.A05.A00();
    }

    @Override // p000X.InterfaceC55909RsB
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        AbstractC93764aE.A13(c53912QiU, mediaEffect, str);
        C24750yX.A0G(str2, 3);
        if (mediaEffect instanceof P6K) {
            A00(c53912QiU, (P6K) mediaEffect, str, str2);
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        AbstractC93764aE.A0j(0, c53912QiU, str, str2);
        A00(c53912QiU, null, str, str2);
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        return false;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return mediaEffect instanceof P6K;
    }
}

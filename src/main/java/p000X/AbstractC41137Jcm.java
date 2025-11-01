package p000X;

import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;

/* renamed from: X.Jcm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41137Jcm {
    public static final C40969JZy A00(ImagineCanvasImage imagineCanvasImage) {
        C24750yX.A0G(imagineCanvasImage, 0);
        String str = imagineCanvasImage.A04;
        String str2 = imagineCanvasImage.A06;
        String str3 = imagineCanvasImage.A05;
        if (str3 == null) {
            str3 = "";
        }
        String strValueOf = String.valueOf(imagineCanvasImage.A07);
        String str4 = imagineCanvasImage.A0A;
        String str5 = imagineCanvasImage.A0B;
        EnumC39826IvX enumC39826IvX = imagineCanvasImage.A02;
        int i = imagineCanvasImage.A01;
        int i2 = imagineCanvasImage.A00;
        return new C40969JZy(enumC39826IvX, imagineCanvasImage.A03, null, null, str, str2, str3, strValueOf, str4, str5, "", imagineCanvasImage.A08, imagineCanvasImage.A0C, null, null, i, i2, imagineCanvasImage.A0D, false);
    }

    public static final EnumC39811IvI A01(String str) {
        C24750yX.A0G(str, 0);
        try {
            return EnumC39811IvI.valueOf(AbstractC93754aD.A0t(str));
        } catch (IllegalArgumentException e) {
            C18960nH.A0Q("ImagineCanvasResponse", e, AbstractC10760Rg.A0Z("Invalid layout type: ", str));
            return EnumC39811IvI.A03;
        }
    }
}

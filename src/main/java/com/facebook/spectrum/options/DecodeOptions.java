package com.facebook.spectrum.options;

import android.graphics.Bitmap;
import com.facebook.spectrum.image.ImagePixelSpecification;
import p000X.C51819P4t;

/* loaded from: classes10.dex */
public class DecodeOptions extends Options {
    public static C51819P4t Builder() {
        ImagePixelSpecification imagePixelSpecificationFrom = ImagePixelSpecification.from(Bitmap.Config.ARGB_8888);
        C51819P4t c51819P4t = new C51819P4t();
        c51819P4t.A01 = imagePixelSpecificationFrom;
        return c51819P4t;
    }

    @Override // com.facebook.spectrum.options.Options
    public String toString() {
        return toString("DecodeOptions");
    }
}

package com.facebook.facedetection.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC90784Lo;
import p000X.C38291lC;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class TagDescriptorSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new TagDescriptorSerializer(), TagDescriptor.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        TagDescriptor tagDescriptor = (TagDescriptor) obj;
        if (tagDescriptor == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        float f = tagDescriptor._targetId;
        c4mk.A16("target_id");
        c4mk.A0p(f);
        float f2 = tagDescriptor.f3524_x;
        c4mk.A16("x");
        c4mk.A0p(f2);
        float f3 = tagDescriptor.f3525_y;
        c4mk.A16("y");
        c4mk.A0p(f3);
        float f4 = tagDescriptor._left;
        c4mk.A16("left");
        c4mk.A0p(f4);
        float f5 = tagDescriptor._top;
        c4mk.A16("top");
        c4mk.A0p(f5);
        float f6 = tagDescriptor._right;
        c4mk.A16("right");
        c4mk.A0p(f6);
        float f7 = tagDescriptor._bottom;
        c4mk.A16("bottom");
        c4mk.A0p(f7);
        int i = tagDescriptor._scale;
        c4mk.A16("scale");
        c4mk.A0q(i);
        int i2 = tagDescriptor._model;
        c4mk.A16("model");
        c4mk.A0q(i2);
        float f8 = tagDescriptor._confidence;
        c4mk.A16("confidence");
        c4mk.A0p(f8);
        int i3 = tagDescriptor._cropWidth;
        c4mk.A16("crop_width");
        c4mk.A0q(i3);
        int i4 = tagDescriptor._cropHeight;
        c4mk.A16("crop_height");
        c4mk.A0q(i4);
        byte[] crop = tagDescriptor.getCrop();
        if (crop != null) {
            c4mk.A16("crop");
            c4mk.A0w(C38291lC.A01, crop, 0, crop.length);
        }
        c4mk.A0j();
    }
}

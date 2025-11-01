package p000X;

import com.facebook.spectrum.Configuration;
import com.facebook.spectrum.image.ImagePixelSpecification;
import com.facebook.spectrum.image.ImageSize;
import com.facebook.spectrum.requirements.CropRequirement;
import com.facebook.spectrum.requirements.EncodeRequirement;
import com.facebook.spectrum.requirements.ResizeRequirement;
import com.facebook.spectrum.requirements.RotateRequirement;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QOK {
    public EncodeRequirement A03 = null;
    public ResizeRequirement A04 = null;
    public RotateRequirement A05 = null;
    public CropRequirement A02 = null;
    public Configuration A00 = null;
    public ImagePixelSpecification A01 = null;

    public void A00(ImageSize imageSize, ResizeRequirement.Mode mode) {
        ResizeRequirement resizeRequirement = new ResizeRequirement();
        if (mode == null) {
            throw new NullPointerException();
        }
        resizeRequirement.mode = mode;
        resizeRequirement.targetSize = imageSize;
        AbstractC53210Q7b.A00(C18O.A1T(imageSize.width));
        AbstractC53210Q7b.A00(imageSize.height > 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = resizeRequirement;
    }
}

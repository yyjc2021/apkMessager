package com.facebook.spectrum.options;

import com.facebook.spectrum.Configuration;
import com.facebook.spectrum.image.ImageMetadata;
import com.facebook.spectrum.image.ImagePixelSpecification;
import com.facebook.spectrum.requirements.CropRequirement;
import com.facebook.spectrum.requirements.EncodeRequirement;
import com.facebook.spectrum.requirements.ResizeRequirement;
import com.facebook.spectrum.requirements.RotateRequirement;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;
import p000X.QOK;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class Options {
    public Configuration configuration;
    public EncodeRequirement encodeRequirement;
    public ImageMetadata metadata;
    public ImagePixelSpecification outputPixelSpecification;
    public Transformations transformations;

    public Options(QOK qok) {
        this.encodeRequirement = qok.A03;
        ResizeRequirement resizeRequirement = qok.A04;
        CropRequirement cropRequirement = qok.A02;
        RotateRequirement rotateRequirement = qok.A05;
        Transformations transformations = new Transformations();
        transformations.resizeRequirement = resizeRequirement;
        transformations.cropRequirement = cropRequirement;
        transformations.rotateRequirement = rotateRequirement;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.transformations = transformations;
        this.metadata = null;
        this.configuration = qok.A00;
        this.outputPixelSpecification = qok.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Options) {
                Options options = (Options) obj;
                EncodeRequirement encodeRequirement = this.encodeRequirement;
                EncodeRequirement encodeRequirement2 = options.encodeRequirement;
                if (encodeRequirement != null) {
                    if (encodeRequirement.equals(encodeRequirement2)) {
                    }
                } else if (encodeRequirement2 != null) {
                    return false;
                }
                Transformations transformations = this.transformations;
                Transformations transformations2 = options.transformations;
                if (transformations != null) {
                    if (!transformations.equals(transformations2)) {
                        return false;
                    }
                } else if (transformations2 != null) {
                    return false;
                }
                ImageMetadata imageMetadata = this.metadata;
                ImageMetadata imageMetadata2 = options.metadata;
                if (imageMetadata != null) {
                    if (!imageMetadata.equals(imageMetadata2)) {
                        return false;
                    }
                } else if (imageMetadata2 != null) {
                    return false;
                }
                Configuration configuration = this.configuration;
                Configuration configuration2 = options.configuration;
                if (configuration != null) {
                    if (!configuration.equals(configuration2)) {
                        return false;
                    }
                } else if (configuration2 != null) {
                    return false;
                }
                if (this.outputPixelSpecification == options.outputPixelSpecification) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0;
    }

    public String toString(String str) {
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append("{encodeRequirement=");
        sbA0n.append(this.encodeRequirement);
        sbA0n.append(", transformations=");
        sbA0n.append(this.transformations);
        sbA0n.append(AbstractC36434HSp.A00(4));
        sbA0n.append(this.metadata);
        sbA0n.append(", configuration=");
        sbA0n.append(this.configuration);
        sbA0n.append(", outputPixelSpecification=");
        sbA0n.append(this.outputPixelSpecification);
        return AnonymousClass001.A0f(sbA0n);
    }

    public Options(EncodeRequirement encodeRequirement, Transformations transformations, ImageMetadata imageMetadata, Configuration configuration, ImagePixelSpecification imagePixelSpecification) {
        this.encodeRequirement = encodeRequirement;
        this.transformations = transformations;
        this.metadata = imageMetadata;
        this.configuration = configuration;
        this.outputPixelSpecification = imagePixelSpecification;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String toString() {
        return toString("Options");
    }
}

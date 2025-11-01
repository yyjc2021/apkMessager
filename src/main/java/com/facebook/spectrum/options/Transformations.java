package com.facebook.spectrum.options;

import com.facebook.spectrum.requirements.CropRequirement;
import com.facebook.spectrum.requirements.ResizeRequirement;
import com.facebook.spectrum.requirements.RotateRequirement;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class Transformations {
    public CropRequirement cropRequirement;
    public ResizeRequirement resizeRequirement;
    public RotateRequirement rotateRequirement;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                Transformations transformations = (Transformations) obj;
                ResizeRequirement resizeRequirement = this.resizeRequirement;
                ResizeRequirement resizeRequirement2 = transformations.resizeRequirement;
                if (resizeRequirement != null) {
                    if (resizeRequirement.equals(resizeRequirement2)) {
                    }
                } else if (resizeRequirement2 != null) {
                    return false;
                }
                CropRequirement cropRequirement = this.cropRequirement;
                CropRequirement cropRequirement2 = transformations.cropRequirement;
                if (cropRequirement != null) {
                    if (!cropRequirement.equals(cropRequirement2)) {
                        return false;
                    }
                } else if (cropRequirement2 != null) {
                    return false;
                }
                RotateRequirement rotateRequirement = this.rotateRequirement;
                RotateRequirement rotateRequirement2 = transformations.rotateRequirement;
                if (rotateRequirement != null) {
                    return rotateRequirement.equals(rotateRequirement2);
                }
                if (rotateRequirement2 == null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Transformations{resizeRequirement=");
        sbA0k.append(this.resizeRequirement);
        sbA0k.append(", cropRequirement=");
        sbA0k.append(this.cropRequirement);
        sbA0k.append(", rotateRequirement=");
        sbA0k.append(this.rotateRequirement);
        return AnonymousClass001.A0f(sbA0k);
    }
}

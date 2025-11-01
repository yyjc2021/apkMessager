package com.facebook.spectrum.requirements;

import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class RotateRequirement {
    public final int degrees;
    public final boolean flipHorizontally;
    public final boolean flipVertically;
    public final boolean forceUpOrientation;

    public RotateRequirement(int i) {
        this(i, false, false, false);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                RotateRequirement rotateRequirement = (RotateRequirement) obj;
                if (this.degrees != rotateRequirement.degrees || this.flipHorizontally != rotateRequirement.flipHorizontally || this.flipVertically != rotateRequirement.flipVertically || this.forceUpOrientation != rotateRequirement.forceUpOrientation) {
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
        sbA0k.append("RotateRequirement{degrees=");
        sbA0k.append(this.degrees);
        sbA0k.append(", flipHorizontally=");
        sbA0k.append(this.flipHorizontally);
        sbA0k.append(", flipVertically=");
        sbA0k.append(this.flipVertically);
        sbA0k.append(", forceUpOrientation=");
        sbA0k.append(this.forceUpOrientation);
        return AnonymousClass001.A0f(sbA0k);
    }

    public RotateRequirement(int i, boolean z, boolean z2, boolean z3) {
        this.degrees = i;
        this.flipHorizontally = z;
        this.flipVertically = z2;
        this.forceUpOrientation = z3;
    }

    public RotateRequirement(boolean z) {
        this(0, false, false, z);
    }
}

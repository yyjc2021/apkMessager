package com.facebook.spectrum.requirements;

import android.graphics.Rect;
import android.graphics.RectF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC53210Q7b;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class CropRequirement {
    public boolean mustBeExact;

    public final class CropAbsoluteToOriginRequirement extends CropRequirement {
        public final int bottom;
        public final int left;
        public final int right;
        public final int top;

        public CropAbsoluteToOriginRequirement(int i, int i2, int i3, int i4, boolean z) {
            this.mustBeExact = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC53210Q7b.A00(C18O.A1S(i));
            AbstractC53210Q7b.A00(C18O.A1S(i2));
            AbstractC53210Q7b.A00(C18O.A1S(i3));
            AbstractC53210Q7b.A00(C18O.A1S(i4));
            AbstractC53210Q7b.A00(AbstractC22357AkI.A1W(i, i3));
            AbstractC53210Q7b.A00(i2 < i4);
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
        }

        @Override // com.facebook.spectrum.requirements.CropRequirement
        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj != null && getClass() == obj.getClass()) {
                    CropAbsoluteToOriginRequirement cropAbsoluteToOriginRequirement = (CropAbsoluteToOriginRequirement) obj;
                    if (!super.equals(obj) || this.left != cropAbsoluteToOriginRequirement.left || this.top != cropAbsoluteToOriginRequirement.top || this.right == cropAbsoluteToOriginRequirement.right || this.bottom == cropAbsoluteToOriginRequirement.bottom) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 0;
        }

        @Override // com.facebook.spectrum.requirements.CropRequirement
        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CropAbsoluteToOriginRequirement{mustBeExact=");
            sbA0k.append(this.mustBeExact);
            sbA0k.append(", left=");
            sbA0k.append(this.left);
            sbA0k.append(", top=");
            sbA0k.append(this.top);
            sbA0k.append(", right=");
            sbA0k.append(this.right);
            sbA0k.append(", bottom=");
            sbA0k.append(this.bottom);
            return AnonymousClass001.A0f(sbA0k);
        }
    }

    public final class CropRelativeToOriginRequirement extends CropRequirement {
        public final float bottom;
        public final float left;
        public final float right;
        public final float top;

        /* JADX WARN: Removed duplicated region for block: B:33:0x0016  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0040  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public CropRelativeToOriginRequirement(float f, float f2, float f3, float f4, boolean z) {
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            this.mustBeExact = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (f >= 0.0f) {
                z2 = ((double) f) <= 1.0d;
            }
            AbstractC53210Q7b.A00(z2);
            if (f2 >= 0.0f) {
                z3 = ((double) f2) <= 1.0d;
            }
            AbstractC53210Q7b.A00(z3);
            if (f3 >= 0.0f) {
                z4 = ((double) f3) <= 1.0d;
            }
            AbstractC53210Q7b.A00(z4);
            if (f4 >= 0.0f) {
                z5 = ((double) f4) <= 1.0d;
            }
            AbstractC53210Q7b.A00(z5);
            AbstractC53210Q7b.A00(AbstractC93754aD.A1S((f > f3 ? 1 : (f == f3 ? 0 : -1))));
            AbstractC53210Q7b.A00(f2 < f4);
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
        }

        @Override // com.facebook.spectrum.requirements.CropRequirement
        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj != null && getClass() == obj.getClass()) {
                    CropRelativeToOriginRequirement cropRelativeToOriginRequirement = (CropRelativeToOriginRequirement) obj;
                    if (!super.equals(obj) || Float.compare(cropRelativeToOriginRequirement.left, this.left) != 0 || Float.compare(cropRelativeToOriginRequirement.top, this.top) != 0 || Float.compare(cropRelativeToOriginRequirement.right, this.right) != 0 || Float.compare(cropRelativeToOriginRequirement.bottom, this.bottom) != 0) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 0;
        }

        @Override // com.facebook.spectrum.requirements.CropRequirement
        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CropRelativeToOriginRequirement{mustBeExact=");
            sbA0k.append(this.mustBeExact);
            sbA0k.append(", left=");
            sbA0k.append(this.left);
            sbA0k.append(", top=");
            sbA0k.append(this.top);
            sbA0k.append(", right=");
            sbA0k.append(this.right);
            sbA0k.append(", bottom=");
            sbA0k.append(this.bottom);
            return AnonymousClass001.A0f(sbA0k);
        }
    }

    public static CropRequirement makeAbsoluteToOrigin(Rect rect, boolean z) {
        return makeAbsoluteToOrigin(rect.left, rect.top, rect.right, rect.bottom, z);
    }

    public static CropRequirement makeRelativeToOrigin(RectF rectF, boolean z) {
        return makeRelativeToOrigin(rectF.left, rectF.top, rectF.right, rectF.bottom, z);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && this.mustBeExact == ((CropRequirement) obj).mustBeExact);
    }

    public abstract String toString();

    public static CropRequirement makeAbsoluteToOrigin(int i, int i2, int i3, int i4, boolean z) {
        return new CropAbsoluteToOriginRequirement(i, i2, i3, i4, z);
    }

    public static CropRequirement makeRelativeToOrigin(float f, float f2, float f3, float f4, boolean z) {
        return new CropRelativeToOriginRequirement(f, f2, f3, f4, z);
    }
}

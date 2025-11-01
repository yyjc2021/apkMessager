package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import p000X.AnonymousClass001;
import p000X.ECH;

/* loaded from: classes10.dex */
public final class GeneralRange implements Serializable {
    public final Comparator comparator;
    public final boolean hasLowerBound;
    public final boolean hasUpperBound;
    public final BoundType lowerBoundType;
    public final Object lowerEndpoint;
    public final BoundType upperBoundType;
    public final Object upperEndpoint;

    public GeneralRange(BoundType comparator, BoundType hasLowerBound, Object lowerEndpoint, Object lowerBoundType, Comparator hasUpperBound, boolean upperEndpoint, boolean upperBoundType) {
        Preconditions.checkNotNull(hasUpperBound);
        this.comparator = hasUpperBound;
        this.hasLowerBound = upperEndpoint;
        this.hasUpperBound = upperBoundType;
        this.lowerEndpoint = lowerEndpoint;
        Preconditions.checkNotNull(comparator);
        this.lowerBoundType = comparator;
        this.upperEndpoint = lowerBoundType;
        Preconditions.checkNotNull(hasLowerBound);
        this.upperBoundType = hasLowerBound;
        if (upperEndpoint) {
            hasUpperBound.compare(lowerEndpoint, lowerEndpoint);
        }
        if (upperBoundType) {
            hasUpperBound.compare(lowerBoundType, lowerBoundType);
        }
        if (upperEndpoint && upperBoundType) {
            int iCompare = hasUpperBound.compare(lowerEndpoint, lowerBoundType);
            boolean z = true;
            Preconditions.checkArgument(ECH.A1Z(iCompare), "lowerEndpoint (%s) > upperEndpoint (%s)", lowerEndpoint, lowerBoundType);
            if (iCompare == 0) {
                BoundType boundType = BoundType.OPEN;
                if (comparator == boundType && hasLowerBound == boundType) {
                    z = false;
                }
                Preconditions.checkArgument(z);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0029 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GeneralRange A00(GeneralRange other) {
        int iCompare;
        boolean z;
        int iCompare2;
        int iCompare3;
        BoundType boundType;
        Preconditions.checkArgument(this.comparator.equals(other.comparator));
        boolean z2 = this.hasLowerBound;
        Object obj = this.lowerEndpoint;
        BoundType boundType2 = this.lowerBoundType;
        if (z2) {
            if (other.hasLowerBound && ((iCompare = this.comparator.compare(obj, other.lowerEndpoint)) < 0 || (iCompare == 0 && other.lowerBoundType == BoundType.OPEN))) {
            }
            z = this.hasUpperBound;
            Object obj2 = this.upperEndpoint;
            BoundType boundType3 = this.upperBoundType;
            if (!z) {
                if (other.hasUpperBound && ((iCompare2 = this.comparator.compare(obj2, other.upperEndpoint)) > 0 || (iCompare2 == 0 && other.upperBoundType == BoundType.OPEN))) {
                }
                if (z2 && z && ((iCompare3 = this.comparator.compare(obj, obj2)) > 0 || (iCompare3 == 0 && boundType2 == (boundType = BoundType.OPEN) && boundType3 == boundType))) {
                    boundType2 = BoundType.OPEN;
                    boundType3 = BoundType.CLOSED;
                    obj = obj2;
                }
                return new GeneralRange(boundType2, boundType3, obj, obj2, this.comparator, z2, z);
            }
            z = other.hasUpperBound;
            obj2 = other.upperEndpoint;
            boundType3 = other.upperBoundType;
            if (z2) {
                boundType2 = BoundType.OPEN;
                boundType3 = BoundType.CLOSED;
                obj = obj2;
            }
            return new GeneralRange(boundType2, boundType3, obj, obj2, this.comparator, z2, z);
        }
        z2 = other.hasLowerBound;
        obj = other.lowerEndpoint;
        boundType2 = other.lowerBoundType;
        z = this.hasUpperBound;
        Object obj22 = this.upperEndpoint;
        BoundType boundType32 = this.upperBoundType;
        if (!z) {
        }
        obj22 = other.upperEndpoint;
        boundType32 = other.upperBoundType;
        if (z2) {
        }
        return new GeneralRange(boundType2, boundType32, obj, obj22, this.comparator, z2, z);
    }

    public boolean A01(Object t) {
        return (A03(t) || A02(t)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0015 A[PHI: r3
      0x0015: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:21:0x000f, B:23:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(Object t) {
        boolean z;
        if (!this.hasUpperBound) {
            return false;
        }
        int iCompare = this.comparator.compare(t, this.upperEndpoint);
        boolean z2 = true;
        if (iCompare <= 0) {
            z2 = false;
            z = iCompare == 0;
        }
        return (z & (this.upperBoundType == BoundType.OPEN)) | z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0015 A[PHI: r3
      0x0015: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:21:0x000f, B:23:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(Object t) {
        boolean z;
        if (!this.hasLowerBound) {
            return false;
        }
        int iCompare = this.comparator.compare(t, this.lowerEndpoint);
        boolean z2 = true;
        if (iCompare >= 0) {
            z2 = false;
            z = iCompare == 0;
        }
        return (z & (this.lowerBoundType == BoundType.OPEN)) | z2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GeneralRange)) {
            return false;
        }
        GeneralRange generalRange = (GeneralRange) obj;
        return this.comparator.equals(generalRange.comparator) && this.hasLowerBound == generalRange.hasLowerBound && this.hasUpperBound == generalRange.hasUpperBound && this.lowerBoundType.equals(generalRange.lowerBoundType) && this.upperBoundType.equals(generalRange.upperBoundType) && Objects.equal(this.lowerEndpoint, generalRange.lowerEndpoint) && Objects.equal(this.upperEndpoint, generalRange.upperEndpoint);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.comparator, this.lowerEndpoint, this.lowerBoundType, this.upperEndpoint, this.upperBoundType});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.comparator);
        sbA0k.append(":");
        BoundType boundType = this.lowerBoundType;
        BoundType boundType2 = BoundType.CLOSED;
        sbA0k.append(boundType == boundType2 ? '[' : '(');
        sbA0k.append(this.hasLowerBound ? this.lowerEndpoint : "-\u221e");
        sbA0k.append(',');
        sbA0k.append(this.hasUpperBound ? this.upperEndpoint : "\u221e");
        return AnonymousClass001.A0g(sbA0k, this.upperBoundType == boundType2 ? ']' : ')');
    }
}

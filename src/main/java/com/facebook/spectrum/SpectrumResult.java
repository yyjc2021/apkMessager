package com.facebook.spectrum;

import com.facebook.spectrum.image.ImageSpecification;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class SpectrumResult {
    public final ImageSpecification inputImageSpecification;
    public final ImageSpecification outputImageSpecification;
    public final String ruleName;
    public final long totalBytesRead;
    public final long totalBytesWritten;

    public SpectrumResult(String str, ImageSpecification imageSpecification, ImageSpecification imageSpecification2, long j, long j2) {
        this.ruleName = str;
        this.inputImageSpecification = imageSpecification;
        this.outputImageSpecification = imageSpecification2;
        this.totalBytesRead = j;
        this.totalBytesWritten = j2;
    }

    public ImageSpecification getInputImageSpecification() {
        return this.inputImageSpecification;
    }

    public ImageSpecification getOutputImageSpecification() {
        return this.outputImageSpecification;
    }

    public String getRuleName() {
        return this.ruleName;
    }

    public long getTotalBytesRead() {
        return this.totalBytesRead;
    }

    public long getTotalBytesWritten() {
        return this.totalBytesWritten;
    }

    public boolean isSuccessful() {
        return this.ruleName != null;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpectrumResult{ruleName='");
        AbstractC50866Og1.A1T(sbA0k, this.ruleName);
        sbA0k.append(", inputImageSpecification=");
        sbA0k.append(this.inputImageSpecification);
        sbA0k.append(", outputImageSpecification=");
        sbA0k.append(this.outputImageSpecification);
        sbA0k.append(", totalBytesRead=");
        sbA0k.append(this.totalBytesRead);
        sbA0k.append(", totalBytesWritten=");
        sbA0k.append(this.totalBytesWritten);
        return AnonymousClass001.A0f(sbA0k);
    }
}

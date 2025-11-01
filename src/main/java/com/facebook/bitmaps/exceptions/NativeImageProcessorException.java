package com.facebook.bitmaps.exceptions;

import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class NativeImageProcessorException extends ImageResizingException {
    public NativeImageProcessorException(String str) {
        super(str);
        this.mRetryMightWork = false;
    }

    public NativeImageProcessorException(String str, Throwable th, boolean z) {
        super(str, th, z);
    }

    public NativeImageProcessorException(String str, boolean z) {
        super(str);
        this.mRetryMightWork = z;
    }

    public NativeImageProcessorException(Throwable th, boolean z) {
        super(AbstractC10760Rg.A0k(AnonymousClass001.A0X(th), ", ", th.getMessage()), th);
        this.mRetryMightWork = z;
    }
}

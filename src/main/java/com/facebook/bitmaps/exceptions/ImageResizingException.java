package com.facebook.bitmaps.exceptions;

import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class ImageResizingException extends Exception {
    public boolean mRetryMightWork;

    public ImageResizingException(String str, Throwable th, boolean z) {
        super(AbstractC10760Rg.A12(AnonymousClass001.A0X(th), ", ", th.getMessage(), ", ", str), th);
        this.mRetryMightWork = z;
    }
}

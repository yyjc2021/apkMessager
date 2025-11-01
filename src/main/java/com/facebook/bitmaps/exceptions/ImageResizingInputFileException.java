package com.facebook.bitmaps.exceptions;

/* loaded from: classes10.dex */
public class ImageResizingInputFileException extends ImageResizingException {
    public ImageResizingInputFileException(String str) {
        super(str);
        this.mRetryMightWork = false;
    }
}

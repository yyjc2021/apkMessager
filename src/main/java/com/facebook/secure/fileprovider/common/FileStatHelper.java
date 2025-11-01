package com.facebook.secure.fileprovider.common;

import android.os.ParcelFileDescriptor;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class FileStatHelper {
    public static native StatInfo statOpenFile(int i);

    static {
        C20050pB.loadLibrary("filestathelper");
    }

    public static int A00(ParcelFileDescriptor parcelFileDescriptor) {
        return parcelFileDescriptor.getFd();
    }

    public FileStatHelper(int i) {
    }

    public FileStatHelper() {
    }
}

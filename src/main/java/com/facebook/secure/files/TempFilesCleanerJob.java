package com.facebook.secure.files;

import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class TempFilesCleanerJob {
    public static boolean A01;
    public final Context A00;

    public TempFilesCleanerJob() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
    }
}

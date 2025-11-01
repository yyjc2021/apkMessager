package com.facebook.content.p011fb;

import android.content.ContentResolver;
import com.facebook.inject.FbInjector;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C35291fi;

/* loaded from: classes7.dex */
public final class UriChecker {
    public final ContentResolver A00;
    public final C35291fi A01;

    public UriChecker() {
        ContentResolver contentResolver = (ContentResolver) C28231Dh.A01(FbInjector.A00(), 131205);
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        this.A00 = contentResolver;
        this.A01 = c35291fi;
    }
}

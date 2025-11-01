package p000X;

import android.content.ContentResolver;
import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.Jk7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41591Jk7 {
    public final ContentResolver A00;
    public final L77 A01;

    public C41591Jk7() {
        Context contextA00 = FbInjector.A00();
        L77 l77 = (L77) C272118f.A01(65777);
        this.A00 = contextA00.getContentResolver();
        this.A01 = l77;
    }

    public static final C41591Jk7 A00() {
        return new C41591Jk7();
    }
}

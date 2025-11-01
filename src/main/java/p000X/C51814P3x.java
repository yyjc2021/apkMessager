package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.P3x, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51814P3x extends C47U {
    public C51814P3x() {
        Context contextA00 = FbInjector.A00();
        C51816P3z c51816P3z = new C51816P3z();
        c51816P3z.A03 = null;
        c51816P3z.A02 = null;
        c51816P3z.A01 = null;
        c51816P3z.A00 = contextA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super(c51816P3z);
    }
}

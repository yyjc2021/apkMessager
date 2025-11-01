package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;

/* renamed from: X.Cs4 */
/* loaded from: classes6.dex */
public final class C27290Cs4 {
    public final Resources A00;
    public final C0NH A01;
    public final C83343tv A02;
    public final C82883ss A03;

    public C27290Cs4() {
        C82883ss c82883ss = (C82883ss) C272118f.A01(32873);
        C83343tv c83343tv = (C83343tv) C272118f.A01(32879);
        C0NH c0nhA0O = C18P.A0O();
        Context contextA00 = FbInjector.A00();
        this.A03 = c82883ss;
        this.A02 = c83343tv;
        this.A01 = c0nhA0O;
        this.A00 = contextA00.getResources();
    }
}

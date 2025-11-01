package p000X;

import android.content.Context;
import android.net.Uri;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.File;

/* renamed from: X.LzF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46387LzF extends AbstractC27649CzK {
    private final Uri A00(boolean z) {
        File file = (File) ((C47828Mov) C272118f.A01(132572)).A00.A00(z ? AbstractC47593Mkx.A01 : AbstractC47593Mkx.A00, C4G4.A01, new C49337NmM()).A00();
        if (file != null) {
            return Uri.fromFile(file);
        }
        return null;
    }

    @Override // p000X.AbstractC27649CzK
    public AbstractC26053CPw A03() {
        C272118f.A01(69450);
        C33151bO c33151bO = (C33151bO) AbstractC29061Hl.A06(this.A00, 68393);
        Uri uriA00 = A00(c33151bO.A00());
        if (uriA00 == null) {
            throw AnonymousClass001.A0O();
        }
        CO9 co9 = CO9.A0U;
        boolean z = !c33151bO.A00();
        C33331bj c33331bjA00 = D9f.A00(co9);
        return new CAY(uriA00, null, AnonymousClass001.A01(z ? c33331bjA00.A01 : c33331bjA00.A00), MapboxConstants.ANIMATION_DURATION, true);
    }

    @Override // p000X.AbstractC27649CzK
    public String A04(Context context) {
        return C18N.A0t(context, 2132023240);
    }

    @Override // p000X.AbstractC27649CzK
    public String A05(Context context) {
        return C18N.A0t(context, 2132023241);
    }

    @Override // p000X.AbstractC27649CzK
    public boolean A06() {
        return false;
    }

    @Override // p000X.AbstractC27649CzK
    public boolean A07() {
        return (A00(true) == null || A00(false) == null) ? false : true;
    }
}

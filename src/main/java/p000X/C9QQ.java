package p000X;

import android.net.Uri;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.9QQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9QQ extends AbstractC64162vT {

    @Comparable(type = 13)
    public Uri A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Uri uri = (Uri) objArr[0];
            C24750yX.A0G(uri, 2);
            this.A01 = false;
            this.A00 = uri;
        }
    }
}

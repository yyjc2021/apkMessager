package p000X;

import android.net.Uri;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.9QP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9QP extends AbstractC64162vT {

    @Comparable(type = 13)
    public Uri A00;

    @Comparable(type = 13)
    public C9cU A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            this.A00 = (Uri) objArr[0];
        } else if (i == -2147483647) {
            this.A01 = (C9cU) objArr[0];
        }
    }
}

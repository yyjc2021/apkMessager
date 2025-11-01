package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.IWx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38734IWx extends AbstractC64162vT {

    @Comparable(type = 13)
    public Drawable A00;

    @Comparable(type = 13)
    public Uri A01;

    @Comparable(type = 3)
    public boolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (c52122Sr.A00 == 0) {
            this.A02 = !AnonymousClass001.A0K().equals(Boolean.valueOf(this.A02));
        }
    }
}

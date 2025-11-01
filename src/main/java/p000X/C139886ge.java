package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139886ge extends C0JW implements InterfaceC22064Af0 {
    public final Photo A00;
    public final Float A01;

    @NeverInline
    public C139886ge(Photo photo) {
        int i;
        this.A00 = photo;
        Float fValueOf = photo.A09;
        if (fValueOf == null) {
            int i2 = photo.A02;
            fValueOf = (i2 == 0 || (i = photo.A01) == 0) ? null : Float.valueOf(i2 / i);
        }
        this.A01 = fValueOf;
    }

    @Override // p000X.InterfaceC22064Af0
    public Float AZg() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C139886ge) && C24750yX.areEqual(this.A00, ((C139886ge) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}

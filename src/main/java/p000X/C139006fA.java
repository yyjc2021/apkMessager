package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.6fA */
/* loaded from: classes4.dex */
public final class C139006fA extends C0JW implements InterfaceC22064Af0 {
    public final Uri A00;
    public final Photo A01;
    public final Integer A02;
    public final boolean A03;
    public final Float A04;

    public C139006fA(Uri uri, Photo photo, Integer num, boolean z) {
        int i;
        C24750yX.A0G(num, 3);
        this.A01 = photo;
        this.A00 = uri;
        this.A02 = num;
        this.A03 = z;
        Float fValueOf = photo.A09;
        if (fValueOf == null) {
            int i2 = photo.A02;
            fValueOf = (i2 == 0 || (i = photo.A01) == 0) ? null : Float.valueOf(i2 / i);
        }
        this.A04 = fValueOf;
    }

    @Override // p000X.InterfaceC22064Af0
    public Float AZg() {
        return this.A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C139006fA) {
                C139006fA c139006fA = (C139006fA) obj;
                if (!C24750yX.areEqual(this.A01, c139006fA.A01) || !C24750yX.areEqual(this.A00, c139006fA.A00) || this.A02 != c139006fA.A02 || this.A03 != c139006fA.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA06 = (C18N.A06(this.A01) + AnonymousClass001.A00(this.A00)) * 31;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "REELS";
                break;
            case 3:
                str = "REELS_EXTERNAL_LINK";
                break;
            case 4:
                str = "WATCH";
                break;
            case 5:
                str = "WATCH_EXTERNAL_LINK";
                break;
            default:
                str = "LIVE";
                break;
        }
        return AbstractC93734aB.A00(AbstractC93754aD.A05(str, iIntValue, iA06), this.A03);
    }
}

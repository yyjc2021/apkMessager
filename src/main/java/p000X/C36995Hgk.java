package p000X;

import android.graphics.PointF;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.Hgk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36995Hgk extends C0JW {

    /* renamed from: $t */
    public final int f2192$t = 2;
    public final float A00;
    public final Object A01;

    public C36995Hgk(EnumC39927IxA enumC39927IxA, float f) {
        this.A01 = enumC39927IxA;
        this.A00 = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        C36995Hgk c36995Hgk;
        switch (this.f2192$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!(obj instanceof C36995Hgk)) {
                    return false;
                }
                c36995Hgk = (C36995Hgk) obj;
                if (c36995Hgk.f2192$t != i || !C24750yX.areEqual(this.A01, c36995Hgk.A01)) {
                    return false;
                }
                return Float.compare(this.A00, c36995Hgk.A00) != 0;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (!(obj instanceof C36995Hgk)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C36995Hgk)) {
                    return false;
                }
                c36995Hgk = (C36995Hgk) obj;
                if (c36995Hgk.f2192$t != 2 || this.A01 != c36995Hgk.A01) {
                    return false;
                }
                if (Float.compare(this.A00, c36995Hgk.A00) != 0) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (!(obj instanceof C36995Hgk)) {
                }
                break;
        }
    }

    public int hashCode() {
        Object obj;
        int iHashCode;
        if (this.f2192$t == 0) {
            obj = this.A01;
            if (obj == null) {
                iHashCode = 0;
            }
            return AbstractC36435HSq.A0B(iHashCode * 31, this.A00);
        }
        obj = this.A01;
        iHashCode = obj.hashCode();
        return AbstractC36435HSq.A0B(iHashCode * 31, this.A00);
    }

    public C36995Hgk(Object obj, float f) {
        this.A01 = obj;
        this.A00 = f;
    }

    public C36995Hgk(Sticker sticker, float f) {
        C24750yX.A0G(sticker, 1);
        this.A01 = sticker;
        this.A00 = f;
    }

    public C36995Hgk(PointF pointF, float f) {
        this.A01 = pointF;
        this.A00 = f;
    }
}

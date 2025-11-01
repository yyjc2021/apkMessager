package p000X;

import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.2qs */
/* loaded from: classes2.dex */
public final class C61632qs extends C0JW {

    /* renamed from: $t */
    public final int f94$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C61632qs(LifecycleOwner lifecycleOwner) {
        this.f94$t = 0;
        this.A01 = lifecycleOwner;
        this.A00 = null;
        this.A02 = false;
    }

    public boolean equals(Object obj) {
        switch (this.f94$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C61632qs)) {
                    return false;
                }
                C61632qs c61632qs = (C61632qs) obj;
                return c61632qs.f94$t == 0 && C24750yX.areEqual(this.A01, c61632qs.A01) && this.A02 == c61632qs.A02;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C61632qs)) {
                    return false;
                }
                C61632qs c61632qs2 = (C61632qs) obj;
                return c61632qs2.f94$t == 1 && this.A00 == c61632qs2.A00 && this.A02 == c61632qs2.A02 && C24750yX.areEqual(this.A01, c61632qs2.A01);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f94$t) {
            case 0:
                return (C18N.A06(this.A01) * 31) + AbstractC56782gY.A02(this.A02);
            case 1:
                int iA01 = AbstractC56782gY.A01(AnonymousClass001.A00(this.A00) * 31, this.A02);
                Object obj = this.A01;
                return iA01 + (obj != null ? obj.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C61632qs(int i) {
        this(null, null, false);
        this.f94$t = i;
        this.f94$t = 1;
    }

    public C61632qs(CKW ckw, Long l, boolean z) {
        this.f94$t = 1;
        this.A00 = ckw;
        this.A02 = z;
        this.A01 = l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C61632qs() {
        this(null, null, false);
        this.f94$t = 1;
    }
}

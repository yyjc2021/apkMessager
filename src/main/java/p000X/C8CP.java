package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8CP */
/* loaded from: classes5.dex */
public final class C8CP extends C9v0 {
    public int A00;
    public int A01;
    public int A02;
    public List A03;

    @NeverInline
    public C8CP(List list, int i, int i2, int i3) {
        this.A03 = list;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public static final C8CP A00(List list, int i, int i2, int i3) {
        C8CP c8cp = new C8CP();
        c8cp.A03 = list;
        c8cp.A00 = i;
        c8cp.A01 = i2;
        c8cp.A02 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c8cp;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8CP) {
                C8CP c8cp = (C8CP) obj;
                if (!C24750yX.areEqual(this.A03, c8cp.A03) || this.A00 != c8cp.A00 || this.A01 != c8cp.A01 || this.A02 != c8cp.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((C18N.A06(this.A03) + this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MirroringMedia(carouselItems=");
        sbA0k.append(this.A03);
        sbA0k.append(", currentPosition=");
        sbA0k.append(this.A00);
        sbA0k.append(", numItems=");
        sbA0k.append(this.A01);
        sbA0k.append(", sessionCount=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}

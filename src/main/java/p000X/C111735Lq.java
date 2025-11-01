package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.5Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111735Lq implements InterfaceC1077253z {
    public final Uri A00;
    public final AnonymousClass432 A01;
    public final Map A02;
    public final Uri A03;

    @NeverInline
    public C111735Lq(Uri uri, AnonymousClass432 anonymousClass432, Map map) {
        C24750yX.A0G(anonymousClass432, 2);
        this.A00 = uri;
        this.A01 = anonymousClass432;
        this.A02 = map;
        this.A03 = uri;
    }

    @Override // p000X.InterfaceC162197iL
    public String Aei() {
        return "SmartImageSource";
    }

    @Override // p000X.InterfaceC165267ne
    public Map Anh() {
        return this.A02;
    }

    @Override // p000X.InterfaceC165267ne
    public Uri AsZ() {
        return this.A00;
    }

    @Override // p000X.InterfaceC1077253z
    public Uri BME() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj)) || !(obj instanceof C111735Lq)) {
            return false;
        }
        C111735Lq c111735Lq = (C111735Lq) obj;
        if (C24750yX.areEqual(this.A00, c111735Lq.A00) && this.A01 == c111735Lq.A01) {
            return C24750yX.areEqual(this.A02, c111735Lq.A02);
        }
        return false;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, C18N.A06(this.A00)) + AnonymousClass001.A03(this.A02);
    }
}

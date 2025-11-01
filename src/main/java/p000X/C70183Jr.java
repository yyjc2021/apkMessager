package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70183Jr {
    public String A00;
    public String A01;

    @NeverInline
    public C70183Jr(String str) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70183Jr) {
                C70183Jr c70183Jr = (C70183Jr) obj;
                if (!C24750yX.areEqual(this.A01, c70183Jr.A01) || !C24750yX.areEqual(this.A00, c70183Jr.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + C18P.A05(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("PrefetcherKey(stringKey=", this.A01, ", imageType=", this.A00, ')');
    }
}

package p000X;

import java.util.Map;

/* renamed from: X.4Qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91734Qb extends AbstractC56250Ryz {
    public Map A00;

    @Override // p000X.AbstractC56250Ryz
    public String A04(String str) {
        return AnonymousClass001.A0c(str, this.A00);
    }

    @Override // p000X.AbstractC56250Ryz
    public void A05() {
        this.A00 = AnonymousClass001.A0w();
    }

    @Override // p000X.AbstractC56250Ryz
    public void A07(String str, String str2) {
        this.A00.put(str, str2);
    }
}

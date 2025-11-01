package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139916gh extends C0JW implements InterfaceC22064Af0 {
    public final EnumC78663l7 A00;
    public final String A01;

    @NeverInline
    public C139916gh(EnumC78663l7 enumC78663l7, String str) {
        this.A00 = enumC78663l7;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC22064Af0
    public /* synthetic */ Float AZg() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C139916gh) {
                C139916gh c139916gh = (C139916gh) obj;
                if (this.A00 != c139916gh.A00 || !C24750yX.areEqual(this.A01, c139916gh.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A06(this.A00));
    }
}

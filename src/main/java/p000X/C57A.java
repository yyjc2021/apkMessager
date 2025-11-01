package p000X;

import android.graphics.drawable.Drawable;
import com.google.common.base.MoreObjects;

/* renamed from: X.57A, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57A implements InterfaceC162267iS {
    public static final C57B A09 = new C57B();
    public final int A00;
    public final Drawable A01;
    public final UBW A02;
    public final InterfaceC22004Ae1 A03;
    public final CharSequence A04;
    public final CharSequence A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    public C57A(Drawable drawable, UBW ubw, InterfaceC22004Ae1 interfaceC22004Ae1, CharSequence charSequence, CharSequence charSequence2, String str, int i, boolean z, boolean z2) {
        if (ubw == null && interfaceC22004Ae1 == null) {
            throw C18N.A0k();
        }
        this.A02 = ubw;
        this.A03 = interfaceC22004Ae1;
        this.A06 = str;
        this.A07 = z;
        this.A08 = z2;
        this.A04 = charSequence;
        this.A05 = charSequence2;
        this.A01 = drawable;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC162267iS
    public boolean Bal(InterfaceC162267iS interfaceC162267iS) {
        C24750yX.A0G(interfaceC162267iS, 0);
        if (C24750yX.areEqual(getClass(), interfaceC162267iS.getClass())) {
            C57A c57a = (C57A) interfaceC162267iS;
            if (this.A00 == c57a.A00) {
                if (!((this.A02 == null) ^ (c57a.A02 == null))) {
                    if (!((this.A03 == null) ^ (c57a.A03 == null)) && C24750yX.areEqual(this.A06, c57a.A06) && this.A07 == c57a.A07 && this.A08 == c57a.A08) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(AbstractC22351AkC.A00(133), AnonymousClass001.A1S(this.A02));
        stringHelper.add("long-clickable", AnonymousClass001.A1S(this.A03));
        stringHelper.add("accessibilityRole", this.A06);
        stringHelper.add("accessibilityCheckable", this.A07);
        stringHelper.add("accessibilityChecked", this.A08);
        stringHelper.add("custom-background", this.A01 != null);
        return C24750yX.A03(stringHelper);
    }
}

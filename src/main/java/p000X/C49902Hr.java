package p000X;

import android.graphics.Rect;

/* renamed from: X.2Hr */
/* loaded from: classes2.dex */
public final class C49902Hr implements C4BZ {
    public static final C49912Hs A08 = new C49912Hs();
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Rect A04;
    public final C68653Ch A05;
    public final Object A06;
    public final boolean A07;

    public C49902Hr(Rect rect, C68653Ch c68653Ch, Object obj, int i, int i2, int i3, int i4, boolean z) {
        this.A03 = i;
        this.A01 = i2;
        this.A00 = i3;
        this.A02 = i4;
        this.A04 = rect;
        this.A06 = obj;
        this.A07 = z;
        this.A05 = c68653Ch;
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C49902Hr c49902Hr = (C49902Hr) obj;
        C24750yX.A0G(c49902Hr, 0);
        if (!this.A07 || !c49902Hr.A07 || (this.A03 == c49902Hr.A03 && this.A01 == c49902Hr.A01)) {
            Object obj2 = this.A06;
            Object obj3 = c49902Hr.A06;
            if (obj2 == obj3) {
                return true;
            }
            if (obj2 != null && obj3 != null) {
                return ((obj2 instanceof C4BZ) && (obj3 instanceof C4BZ)) ? C2HV.A01((C4BZ) obj2, (C4BZ) obj3) : C2HV.A03(obj2, obj3);
            }
        }
        return false;
    }
}

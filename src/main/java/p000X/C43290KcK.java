package p000X;

import java.util.HashSet;

/* renamed from: X.KcK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43290KcK extends HashSet {

    /* renamed from: $t */
    public final int f2491$t;

    public C43290KcK(int i) {
        EnumC36521HWy enumC36521HWy;
        this.f2491$t = i;
        EnumC36521HWy enumC36521HWy2 = EnumC36521HWy.A0B;
        if (i != 0) {
            add(enumC36521HWy2);
            add(EnumC36521HWy.A05);
            add(EnumC36521HWy.A09);
            add(EnumC36521HWy.A0D);
            add(EnumC36521HWy.A04);
            enumC36521HWy = EnumC36521HWy.A08;
        } else {
            add(enumC36521HWy2);
            add(EnumC36521HWy.A0A);
            add(EnumC36521HWy.A05);
            add(EnumC36521HWy.A03);
            add(EnumC36521HWy.A09);
            add(EnumC36521HWy.A07);
            add(EnumC36521HWy.A06);
            enumC36521HWy = EnumC36521HWy.A0C;
        }
        add(enumC36521HWy);
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        switch (this.f2491$t) {
            case 0:
                if (obj instanceof EnumC36521HWy) {
                    return super.contains(obj);
                }
                return false;
            case 1:
                if (obj instanceof EnumC36521HWy) {
                    return super.contains(obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        switch (this.f2491$t) {
            case 0:
                if (obj instanceof EnumC36521HWy) {
                    return super.remove(obj);
                }
                return false;
            case 1:
                if (obj instanceof EnumC36521HWy) {
                    return super.remove(obj);
                }
                return false;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        switch (this.f2491$t) {
            case 0:
                return super.size();
            case 1:
                return super.size();
            default:
                return super.size();
        }
    }
}

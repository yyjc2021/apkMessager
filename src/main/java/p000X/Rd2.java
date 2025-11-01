package p000X;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class Rd2 extends ArrayList {

    /* renamed from: $t */
    public final int f3239$t;

    public Rd2(int i) {
        this.f3239$t = i;
        if (i != 0) {
            addAll(AbstractC16250gj.A1H(AbstractC22354AkF.A0r(), -16777216, -13068304, -9387952, -144548, -160462, -1226410, -3078039, -6092870, -1245165, -1210994, -11565, -9292, -15486, -2977978, -6724551, -12377308, -14923223, -14277082, -13224394, -11184811, -9211021, -6710887, -5066062, -3684409, -2368549, -1052689));
            return;
        }
        add(AbstractC53363QDv.A0T);
        add(AbstractC53363QDv.A0S);
        add(AbstractC53363QDv.A0A);
        add(AbstractC53363QDv.A01);
        add(AbstractC53363QDv.A06);
        C28051Cd c28051Cd = AbstractC53363QDv.A04;
        add(c28051Cd);
        C28051Cd c28051Cd2 = AbstractC53363QDv.A0K;
        add(c28051Cd2);
        add(c28051Cd);
        add(c28051Cd2);
        add(AbstractC53363QDv.A00);
        add(AbstractC53363QDv.A0V);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        switch (this.f3239$t) {
            case 0:
                if (obj == null || (obj instanceof C28051Cd)) {
                    return super.contains(obj);
                }
                return false;
            case 1:
                if (obj instanceof Integer) {
                    return super.contains(obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        switch (this.f3239$t) {
            case 0:
                if (obj == null || (obj instanceof C28051Cd)) {
                    return super.indexOf(obj);
                }
                return -1;
            case 1:
                if (obj instanceof Integer) {
                    return super.indexOf(obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f3239$t) {
            case 0:
                if (obj == null || (obj instanceof C28051Cd)) {
                    return super.lastIndexOf(obj);
                }
                return -1;
            case 1:
                if (obj instanceof Integer) {
                    return super.lastIndexOf(obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        switch (this.f3239$t) {
            case 0:
                if (obj == null || (obj instanceof C28051Cd)) {
                    return super.remove(obj);
                }
                return false;
            case 1:
                if (obj == null || (obj instanceof Integer)) {
                    return super.remove(obj);
                }
                return false;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        switch (this.f3239$t) {
            case 0:
                return super.size();
            case 1:
                return super.size();
            default:
                return super.size();
        }
    }
}

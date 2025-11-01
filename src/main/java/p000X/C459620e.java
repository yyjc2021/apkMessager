package p000X;

import android.graphics.Rect;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import com.facebook.rendercore.RenderTreeNode;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.20e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C459620e extends C4BG implements InterfaceC875745u {
    public static final C459620e A00 = new C459620e();

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ Object A0A() {
        return new C459720f();
    }

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ void A0B(Rect rect, C459220a c459220a, Object obj) {
        C2HB c2hb = (C2HB) obj;
        C459720f c459720f = (C459720f) c459220a.A02;
        c459720f.A02 = c459720f.A00;
        c459720f.A00 = c2hb != null ? c2hb.A09.A0M : null;
    }

    @Override // p000X.C4BG
    public void A0C(C459220a c459220a) {
        C459720f c459720f = (C459720f) c459220a.A02;
        c459720f.A01 = c459720f.A02;
        c459720f.A02 = null;
    }

    @Override // p000X.C4BG
    public void A0E(C459220a c459220a) {
        c459220a.A00();
        C459720f c459720f = (C459720f) c459220a.A02;
        c459720f.A00 = null;
        c459720f.A02 = null;
        c459720f.A01 = null;
    }

    @Override // p000X.InterfaceC875745u
    public void ABC(RenderTreeNode renderTreeNode, C459220a c459220a) {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    @Override // p000X.InterfaceC875745u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Brm(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) throws Exception {
        C50152It c50152It;
        boolean z;
        int length;
        C459720f c459720f = (C459720f) c459220a.A02;
        Map map = c459720f.A00;
        if (map == null || (c50152It = (C50152It) map.get(Long.valueOf(abstractC89014Dc.A0M()))) == null) {
            return;
        }
        C459820g c459820g = c459720f.A03;
        C1GB c1gb = c50152It.A01;
        C41681s6 c41681s6 = c50152It.A02;
        SparseArray sparseArray = c50152It.A00;
        if (sparseArray.size() != 0) {
            z = true;
            if (!(obj instanceof View)) {
                z = false;
                if (!(c1gb instanceof AbstractC63432tz)) {
                    return;
                }
                C45441zC[] c45441zCArrA0j = ((AbstractC63432tz) c1gb).A0j();
                C24750yX.A0C(c45441zCArrA0j);
                if (c45441zCArrA0j.length == 0) {
                    return;
                }
            }
        }
        HashSet hashSet = new HashSet();
        if (!z) {
            if (!(c1gb instanceof AbstractC63432tz)) {
            }
            length = c45441zCArrA0j.length;
            while (i < length) {
            }
            c459820g.A00.put(c1gb, hashSet);
            c459820g.A01.put(c1gb, obj);
            return;
        }
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            C45441zC c45441zC = (C45441zC) sparseArray.valueAt(i);
            if (c45441zC == null) {
                C24750yX.A08();
            } else {
                C62C.A00((View) obj, c45441zC, iKeyAt);
                Pair pair = new Pair(c1gb, sparseArray);
                Map map2 = c459820g.A02;
                Set hashSet2 = (Set) map2.get(c45441zC);
                if (hashSet2 == null) {
                    hashSet2 = new HashSet();
                    map2.put(c45441zC, hashSet2);
                    c45441zC.A01.add(c459820g);
                }
                hashSet2.add(pair);
                hashSet.add(c45441zC);
            }
        }
        C45441zC[] c45441zCArrA0j2 = !(c1gb instanceof AbstractC63432tz) ? ((AbstractC63432tz) c1gb).A0j() : new C45441zC[0];
        length = c45441zCArrA0j2.length;
        for (int i2 = 0; i2 < length; i2++) {
            C45441zC c45441zC2 = c45441zCArrA0j2[i2];
            try {
                ((AbstractC63432tz) c1gb).A0Q(i2, obj);
                Pair pair2 = new Pair(c1gb, sparseArray);
                if (c45441zC2 != null) {
                    Map map3 = c459820g.A02;
                    Set hashSet3 = (Set) map3.get(c45441zC2);
                    if (hashSet3 == null) {
                        hashSet3 = new HashSet();
                        map3.put(c45441zC2, hashSet3);
                        c45441zC2.A01.add(c459820g);
                    }
                    hashSet3.add(pair2);
                }
                hashSet.add(c45441zC2);
            } catch (Exception e) {
                if (c41681s6 != null) {
                    C82753sd.A03(c41681s6, e);
                } else {
                    C82753sd.A04(e);
                }
            }
        }
        c459820g.A00.put(c1gb, hashSet);
        c459820g.A01.put(c1gb, obj);
        return;
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC875745u
    public void Bs8(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void CFz(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void Cbx(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
        Map map;
        Map map2;
        C50152It c50152It;
        C459720f c459720f = (C459720f) c459220a.A02;
        Map map3 = c459720f.A02;
        if ((map3 == null || (c50152It = (C50152It) map3.get(Long.valueOf(abstractC89014Dc.A0M()))) == null) && (((map = c459720f.A00) == null || (c50152It = (C50152It) map.get(Long.valueOf(abstractC89014Dc.A0M()))) == null) && ((map2 = c459720f.A01) == null || (c50152It = (C50152It) map2.get(Long.valueOf(abstractC89014Dc.A0M()))) == null))) {
            return;
        }
        C459820g c459820g = c459720f.A03;
        C1GB c1gb = c50152It.A01;
        SparseArray sparseArray = c50152It.A00;
        if (sparseArray.size() == 0 || !(obj instanceof View)) {
            if (!(c1gb instanceof AbstractC63432tz)) {
                return;
            }
            C45441zC[] c45441zCArrA0j = ((AbstractC63432tz) c1gb).A0j();
            C24750yX.A0C(c45441zCArrA0j);
            if (c45441zCArrA0j.length == 0) {
                return;
            }
        }
        c459820g.A01.remove(c1gb);
        Map map4 = c459820g.A00;
        Set<C45441zC> set = (Set) map4.get(c1gb);
        if (set != null) {
            for (C45441zC c45441zC : set) {
                Pair pair = new Pair(c1gb, sparseArray);
                if (c45441zC != null) {
                    Map map5 = c459820g.A02;
                    Set set2 = (Set) map5.get(c45441zC);
                    if (set2 != null) {
                        set2.remove(pair);
                        if (set2.isEmpty()) {
                            map5.remove(c45441zC);
                            c45441zC.A01.remove(c459820g);
                        }
                    }
                }
            }
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                if (obj instanceof View) {
                    switch (iKeyAt) {
                        case 1:
                            View view = (View) obj;
                            if (view.getAlpha() != 1.0f) {
                                view.setAlpha(1.0f);
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            View view2 = (View) obj;
                            if (view2.getTranslationX() != 0.0f) {
                                view2.setTranslationX(0.0f);
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            View view3 = (View) obj;
                            if (view3.getTranslationY() != 0.0f) {
                                view3.setTranslationY(0.0f);
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            View view4 = (View) obj;
                            if (view4.getTranslationZ() != 0.0f) {
                                view4.setTranslationZ(0.0f);
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            View view5 = (View) obj;
                            if (view5.getScaleX() != 1.0f) {
                                view5.setScaleX(1.0f);
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            View view6 = (View) obj;
                            if (view6.getScaleY() != 1.0f) {
                                view6.setScaleY(1.0f);
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            View view7 = (View) obj;
                            if (view7.getElevation() != 0.0f) {
                                view7.setElevation(0.0f);
                                break;
                            } else {
                                break;
                            }
                        case 8:
                        case 12:
                            View view8 = (View) obj;
                            if (view8.getBackground() != null) {
                                view8.setBackground(null);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            View view9 = (View) obj;
                            if (view9.getRotation() != 0.0f) {
                                view9.setRotation(0.0f);
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            View view10 = (View) obj;
                            if (view10.getRotationX() != 0.0f) {
                                view10.setRotationX(0.0f);
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            View view11 = (View) obj;
                            if (view11.getRotationY() != 0.0f) {
                                view11.setRotationY(0.0f);
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            View view12 = (View) obj;
                            if (view12.getForeground() != null) {
                                view12.setForeground(null);
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
            map4.remove(c1gb);
        }
    }

    @Override // p000X.InterfaceC875745u
    public void Cc4(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public boolean D97() {
        return true;
    }
}

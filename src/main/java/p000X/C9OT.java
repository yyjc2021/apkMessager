package p000X;

import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.AbstractCollection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OT */
/* loaded from: classes5.dex */
public final class C9OT extends C1H4 {
    public final int A01;
    public final AbstractC90674Kz A03;
    public final Message A04;
    public final ImmutableList A05;
    public final boolean A07;
    public final FbUserSession A08;
    public final InterfaceC187048r6 A09;
    public final Interpolator A02 = AbstractC179628cP.A00;
    public final int A00 = MapboxConstants.ANIMATION_DURATION;
    public final C2U0 A0A = (C2U0) C272118f.A01(67706);
    public final boolean A06 = !AnonymousClass001.A1N(C18N.A1X(C1CO.A08(), 36317165418917967L) ? 1 : 0);

    public C9OT(FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, Message message, ImmutableList immutableList, int i, boolean z) {
        this.A08 = fbUserSession;
        this.A03 = abstractC90674Kz;
        this.A04 = message;
        this.A05 = immutableList;
        this.A01 = i;
        this.A09 = interfaceC187048r6;
        this.A07 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:247:0x01e0, code lost:
    
        if (r9 == false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x01e2, code lost:
    
        r6.put(r7, r10);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x017b  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.google.common.collect.ImmutableList, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C194889Hd A05(C194889Hd c194889Hd, C9OT c9ot, ImmutableList immutableList, int i, boolean z) {
        ?? A0t;
        Map map;
        Object next;
        C9HR c9hr;
        AbstractCollection abstractCollection;
        Map map2;
        C9HR c9hr2;
        long time = new Date().getTime();
        float f = (i * 20) + 12;
        if (c194889Hd == null) {
            A0t = c9ot.A05.subList(0, i);
            C24750yX.A0C(A0t);
        } else {
            Map map3 = (Map) c194889Hd.A03;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(map3);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (!((C9HR) entryA13.getValue()).A03) {
                    AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                }
            }
            A0t = AnonymousClass001.A0t();
            ImmutableList immutableList2 = c9ot.A05;
            C4GG c4ggA0e = C18N.A0e(immutableList2);
            while (c4ggA0e.hasNext()) {
                C186298pl c186298pl = (C186298pl) c4ggA0e.next();
                if (linkedHashMapA10.containsKey(c186298pl.A01)) {
                    A0t.add(c186298pl);
                    if (A0t.size() == i || A0t.size() == linkedHashMapA10.size()) {
                        break;
                    }
                }
            }
            if (A0t.size() > 1) {
                C0VB.A02(A0t, new C36130HFu(linkedHashMapA10, 5));
            }
            if (A0t.size() < i) {
                C4GG c4ggA0e2 = C18N.A0e(immutableList2);
                while (c4ggA0e2.hasNext()) {
                    C186298pl c186298pl2 = (C186298pl) c4ggA0e2.next();
                    if (!linkedHashMapA10.containsKey(c186298pl2.A01)) {
                        A0t.add(c186298pl2);
                        if (A0t.size() == i) {
                            break;
                        }
                    }
                }
            }
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        int i2 = 0;
        for (Object obj : A0t) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C186298pl c186298pl3 = (C186298pl) obj;
            Object obj2 = c186298pl3.A01;
            if (c194889Hd != null && (map2 = (Map) c194889Hd.A03) != null && (c9hr2 = (C9HR) map2.get(obj2)) != null) {
                c9hr = new C9HR(c9hr2.A01, c9hr2.A00, i2, c9hr2.A03);
            } else if (c194889Hd == null || (abstractCollection = (AbstractCollection) c194889Hd.A04) == null) {
                next = null;
                float f2 = 1.0f;
                if (next == null) {
                    c9hr = new C9HR(1.0f, f, i2, false);
                } else {
                    if (!z && time - c186298pl3.A00 < 10000) {
                        f2 = 0.1f;
                    }
                    c9hr = new C9HR(f2, (i2 * 20) + 12, i2, false);
                }
            } else {
                Iterator it = abstractCollection.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (C24750yX.areEqual(((C186298pl) next).A01, obj2)) {
                        break;
                    }
                }
                next = null;
                float f22 = 1.0f;
                if (next == null) {
                }
            }
            mapA0w.put(obj2, c9hr);
            i2 = i3;
        }
        boolean z2 = c9ot.A06;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        if (z2) {
            if (c194889Hd != null) {
                Map map4 = (Map) c194889Hd.A02;
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA122 = AnonymousClass001.A12(map4);
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    if (((C9HR) entryA132.getValue()).A01 > 0.2f) {
                        AbstractC93754aD.A1Q(entryA132, linkedHashMapA102);
                    }
                }
                mapA0w2.putAll(linkedHashMapA102);
                map = (Map) c194889Hd.A03;
                if (map != null) {
                    LinkedHashMap linkedHashMapA103 = C18N.A10();
                    Iterator itA123 = AnonymousClass001.A12(map);
                    while (itA123.hasNext()) {
                        Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                        if (!mapA0w.containsKey(entryA133.getKey())) {
                            AbstractC93754aD.A1P(linkedHashMapA103, entryA133);
                        }
                    }
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA103);
                    while (itA10.hasNext()) {
                        Map.Entry entryA134 = AnonymousClass001.A13(itA10);
                        Object key = entryA134.getKey();
                        C9HR c9hr3 = (C9HR) entryA134.getValue();
                        Iterator it2 = immutableList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (C24750yX.areEqual(((C186298pl) next2).A01, key)) {
                                if (next2 != null) {
                                    float f3 = c9hr3.A00;
                                    if (f3 < f) {
                                        mapA0w.put(key, new C9HR(c9hr3.A01, f3, i, true));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (c194889Hd != null) {
            map = (Map) c194889Hd.A03;
            if (map != null) {
            }
        }
        return new C194889Hd(immutableList, mapA0w, mapA0w2, i, immutableList.size() - mapA0w.size());
    }

    private final C177568Vq A06(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C9HR c9hr, UserKey userKey, boolean z) {
        InterfaceC187048r6 interfaceC187048r6 = this.A09;
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA00 = C80U.A00(C61672qw.A00(AbstractC165637oT.A0O(AbstractC165637oT.A0V(num, c2gd, 1), num, c9hr.A00, 1), num, c9hr.A01, 2), C0RG.A1O, Double.doubleToRawLongBits(z ? 0.0d : c9hr.A02));
        long jA0F = AbstractC165627oS.A0F();
        Integer num2 = C0RG.A1G;
        return new C177568Vq(fbUserSession, C61692qy.A01(C80U.A00(c29xA00, num2, jA0F), num2, new ED7(24, interfaceC881248q, this), 2), interfaceC187048r6, userKey);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AYR.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, AYS.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22443Alj(this, 19));
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        C194889Hd c194889Hd = (C194889Hd) c2jgA002.A00();
        C2JI.A00(c479229a, new C22413AlD(2, this, c2jgA00, c194889Hd, c2jgA002, c1075453gA00, zBooleanValue), new Object[]{bool, this.A05, Integer.valueOf(this.A01)});
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0A, 0, AbstractC165627oS.A0F()), C0RG.A06, 0, AbstractC165627oS.A0G());
        long jA06 = AbstractC165617oR.A06();
        Integer num = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0X(c41681s6, c29xA002, EnumC51922Rv.GLOBAL, "seen_heads_container"), C0RG.A01, new C22439Ald(c1075453gA00, 30));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A06) {
            Iterator itA12 = AnonymousClass001.A12((Map) c194889Hd.A02);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c2h4A0V.A00(A06(this.A08, c2h4A0V, (C9HR) entryA13.getValue(), (UserKey) entryA13.getKey(), true));
            }
        }
        Iterator itA122 = AnonymousClass001.A12((Map) c194889Hd.A03);
        while (itA122.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
            UserKey userKey = (UserKey) entryA132.getKey();
            C9HR c9hr = (C9HR) entryA132.getValue();
            if (c9hr.A01 > 0.1f) {
                c2h4A0V.A00(A06(this.A08, c2h4A0V, c9hr, userKey, false));
            }
        }
        int i = c194889Hd.A01;
        if (i > 0) {
            int i2 = c194889Hd.A00;
            int i3 = (i2 * 20) + 12;
            int i4 = i2 + 1;
            FbUserSession fbUserSession = this.A08;
            InterfaceC187048r6 interfaceC187048r6 = this.A09;
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num2 = C0RG.A0Y;
            C29X c29xA003 = C80U.A00(C61682qx.A00(AbstractC165637oT.A0O(C61692qy.A01(null, num2, c2gd, 1), num2, i3, 1), num, 0, jA06), C0RG.A1O, Double.doubleToRawLongBits(i4));
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(interfaceC187048r6, 3);
            C9L1 c9l1 = new C9L1();
            c9l1.A01 = fbUserSession;
            c9l1.A00 = i;
            c9l1.A03 = interfaceC187048r6;
            c9l1.A02 = c29xA003;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c9l1);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0Y);
    }
}

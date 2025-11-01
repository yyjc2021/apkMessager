package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$color.C01872;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6X7 */
/* loaded from: classes4.dex */
public final class C6X7 {
    public final Context A00;
    public final Map A01 = new LinkedHashMap();
    public final CopyOnWriteArraySet A02 = new CopyOnWriteArraySet();

    public C6X7(Context context) {
        this.A00 = context;
    }

    public static final C186278pj A00(C186418px c186418px, C6X7 c6x7) {
        C186278pj c186278pj;
        Map map = c6x7.A01;
        synchronized (map) {
            c186278pj = null;
            if (A01(c186418px, c6x7)) {
                List<C6XB> list = (List) c186418px.A00;
                ArrayList arrayList = new ArrayList();
                for (C6XB c6xb : list) {
                    C55P c55p = (C55P) map.get(Integer.valueOf(c6xb.resourceId));
                    if (c55p != null) {
                        arrayList.add(new C03R(c6xb, new C56266RzI(c55p)));
                    }
                }
                c186278pj = new C186278pj(5, C05A.A08(arrayList));
            }
        }
        return c186278pj;
    }

    public static final boolean A01(C186418px c186418px, C6X7 c6x7) {
        List list = (List) c186418px.A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!c6x7.A01.containsKey(Integer.valueOf(((C6XB) it.next()).resourceId))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void A02(Function1 function1, C6XB[] c6xbArr) {
        C24750yX.A0G(c6xbArr, 0);
        C186418px c186418px = new C186418px(AbstractC061004r.A0D(c6xbArr), function1);
        C186278pj c186278pjA00 = A00(c186418px, this);
        if (c186278pjA00 != null) {
            ((Function1) c186418px.A01).invoke(c186278pjA00);
            return;
        }
        this.A02.add(c186418px);
        for (C6XB c6xb : (List) c186418px.A00) {
            Drawable drawableA01 = AbstractC125515vV.A01(this.A00.getDrawable(c6xb.resourceId));
            if (drawableA01 == null) {
                C24750yX.A0K(drawableA01, "null cannot be cast to non-null type com.facebook.keyframes.network.KeyframesNetworkDrawableBase<*, *, *>");
                throw C0RU.createAndThrow();
            }
            ((AbstractC57882iW) drawableA01).A0B(new InterfaceC878547h() { // from class: X.6Xd
                public final /* synthetic */ C6XB A01;

                public C6Xd(C6XB c6xb2) {
                    c6xb = c6xb2;
                }

                @Override // p000X.InterfaceC878547h
                public void Bp1(InterfaceC76573fZ interfaceC76573fZ) {
                }

                /* JADX WARN: Removed duplicated region for block: B:121:0x002d  */
                /* JADX WARN: Removed duplicated region for block: B:149:0x00a1  */
                /* JADX WARN: Removed duplicated region for block: B:158:0x00d4 A[LOOP:2: B:156:0x00ce->B:158:0x00d4, LOOP_END] */
                @Override // p000X.InterfaceC878547h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void CFZ(C55P c55p) {
                    Context context;
                    int i;
                    AbstractC56263RzF abstractC56263RzF;
                    AbstractC56263RzF[] abstractC56263RzFArr;
                    AbstractC56263RzF abstractC56263RzF2;
                    AbstractC56263RzF abstractC56263RzF3;
                    AbstractC56263RzF[] abstractC56263RzFArr2;
                    AbstractC56263RzF abstractC56263RzF4;
                    Iterator it;
                    C24750yX.A0G(c55p, 0);
                    C6X7 c6x7 = this.A00;
                    C6XB c6xb2 = c6xb;
                    switch (c6xb2.ordinal()) {
                        case 9:
                        case 11:
                        case 13:
                        case 15:
                            context = c6x7.A00;
                            i = C01872._name_removed__res_0x7f1802e7;
                            break;
                        case 10:
                        case 12:
                        case 14:
                        case 16:
                            context = c6x7.A00;
                            i = C01872._name_removed__res_0x7f1802e8;
                            break;
                        default:
                            c6x7.A01.put(Integer.valueOf(c6xb2.resourceId), c55p);
                            CopyOnWriteArraySet copyOnWriteArraySet = c6x7.A02;
                            ArrayList<C186418px> arrayList = new ArrayList();
                            it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                C186418px c186418px2 = (C186418px) next;
                                if (c186418px2 == null) {
                                    C24750yX.A0F(c186418px2);
                                }
                                if (C6X7.A01(c186418px2, c6x7)) {
                                    arrayList.add(next);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (C186418px c186418px3 : arrayList) {
                                if (c186418px3 == null) {
                                    C24750yX.A0F(c186418px3);
                                }
                                C186278pj c186278pjA002 = C6X7.A00(c186418px3, c6x7);
                                if (c186278pjA002 != null) {
                                    arrayList2.add(new C03R(c186418px3, c186278pjA002));
                                }
                            }
                            Map mapA08 = C05A.A08(arrayList2);
                            copyOnWriteArraySet.removeAll(mapA08.keySet());
                            for (Map.Entry entry : mapA08.entrySet()) {
                                ((Function1) ((C186418px) entry.getKey()).A01).invoke(entry.getValue());
                            }
                    }
                    int color = context.getColor(i);
                    C58929TfC c58929TfC = new C58929TfC();
                    c58929TfC.A03 = (color >> 16) & 255;
                    c58929TfC.A02 = (color >> 8) & 255;
                    c58929TfC.A01 = color & 255;
                    c58929TfC.A00 = 255;
                    AbstractC56263RzF[] abstractC56263RzFArr3 = c55p.A05[c55p.A00].A02.A0x;
                    if (abstractC56263RzFArr3 != null && (abstractC56263RzF3 = abstractC56263RzFArr3[0]) != null && (abstractC56263RzFArr2 = abstractC56263RzF3.A0x) != null && (abstractC56263RzF4 = abstractC56263RzFArr2[0]) != null) {
                        abstractC56263RzF4.A0S = c58929TfC;
                    }
                    if (abstractC56263RzFArr3 != null && (abstractC56263RzF = abstractC56263RzFArr3[1]) != null && (abstractC56263RzFArr = abstractC56263RzF.A0x) != null && (abstractC56263RzF2 = abstractC56263RzFArr[0]) != null) {
                        abstractC56263RzF2.A0S = c58929TfC;
                    }
                    c6x7.A01.put(Integer.valueOf(c6xb2.resourceId), c55p);
                    CopyOnWriteArraySet copyOnWriteArraySet2 = c6x7.A02;
                    ArrayList<C186418px> arrayList3 = new ArrayList();
                    it = copyOnWriteArraySet2.iterator();
                    while (it.hasNext()) {
                    }
                    ArrayList arrayList22 = new ArrayList();
                    while (r3.hasNext()) {
                    }
                    Map mapA082 = C05A.A08(arrayList22);
                    copyOnWriteArraySet2.removeAll(mapA082.keySet());
                    while (r2.hasNext()) {
                    }
                }

                @Override // p000X.InterfaceC878547h
                public void onFailure(Throwable th) {
                }
            });
        }
    }
}

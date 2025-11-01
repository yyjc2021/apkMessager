package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.facebook.rsys.state.gen.State;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.8sA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187608sA implements InterfaceC30132E9s {

    /* renamed from: $t */
    public final int f512$t;

    public C187608sA(int i) {
        this.f512$t = i;
    }

    public static Object A00(Object obj, Object obj2) {
        if (!(obj instanceof C8CP)) {
            return obj;
        }
        C8CP c8cp = (C8CP) obj;
        List<C38289IEz> list = c8cp.A03;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        for (C38289IEz c38289IEz : list) {
            int i = c38289IEz.A00;
            C185328nb c185328nb = (C185328nb) obj2;
            C23943BRu c23943BRu = c185328nb.A01;
            if (i == c23943BRu.A00 && C24750yX.areEqual(c38289IEz.A06, c23943BRu.A02)) {
                Uri uri = c38289IEz.A03;
                Bitmap bitmap = c185328nb.A00;
                if (bitmap == null) {
                    bitmap = c38289IEz.A02;
                }
                int i2 = c38289IEz.A00;
                long j = c38289IEz.A01;
                String str = c38289IEz.A06;
                Integer num = c38289IEz.A04;
                String str2 = c38289IEz.A05;
                String str3 = c38289IEz.A07;
                C24750yX.A0J(str, num);
                c38289IEz = new C38289IEz();
                c38289IEz.A00 = i2;
                c38289IEz.A01 = j;
                c38289IEz.A06 = str;
                c38289IEz.A04 = num;
                c38289IEz.A03 = uri;
                c38289IEz.A02 = bitmap;
                c38289IEz.A05 = str2;
                c38289IEz.A07 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            arrayListA1S.add(c38289IEz);
        }
        int i3 = c8cp.A00;
        int i4 = c8cp.A01;
        int i5 = c8cp.A02;
        C8CP c8cp2 = new C8CP();
        c8cp2.A03 = arrayListA1S;
        c8cp2.A00 = i3;
        c8cp2.A01 = i4;
        c8cp2.A02 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c8cp2;
    }

    @Override // p000X.InterfaceC30132E9s
    public Class BFS() {
        switch (this.f512$t) {
            case 0:
                return AbstractC191478zr.class;
            case 1:
                return C190338xn.class;
            case 2:
                return C8wJ.class;
            case 3:
                return C189508wH.class;
            case 4:
                return C189518wI.class;
            case 5:
                return C9v0.class;
            case 6:
                return AbstractC191518zv.class;
            case 7:
                return C189528wK.class;
            case 8:
                return C98P.class;
            case 9:
                return C8r5.class;
            case 10:
                return AbstractC191508zu.class;
            case 11:
                return C189438w9.class;
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x020f, code lost:
    
        if ((r13 instanceof p000X.C185278nW) != false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x04e3, code lost:
    
        if (r1.inCallState == 2) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0627, code lost:
    
        if (r3 == null) goto L461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x0646, code lost:
    
        if ((((p000X.C4M8) r13).A00 instanceof p000X.C185368ng) != false) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0657, code lost:
    
        if (p000X.C4M8.A00(0, r13) != false) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        if ((r13 instanceof p000X.C80043nf) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x010f, code lost:
    
        if ((r13 instanceof p000X.C80043nf) != false) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:404:0x05b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x066b A[PHI: r12
      0x066b: PHI (r12v25 ??) = 
      (r12v1 ??)
      (r12v1 ??)
      (r12v29 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
      (r12v2 ??)
      (r12v5 ??)
      (r12v15 ??)
      (r12v17 ??)
      (r12v17 ??)
      (r12v17 ??)
      (r12v30 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
      (r12v31 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
      (r12v32 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
      (r12v20 ??)
      (r12v21 ??)
      (r12v22 ??)
      (r12v23 ??)
      (r12v26 ??)
     binds: [B:429:0x060c, B:431:0x061c, B:416:0x05d8, B:436:0x0627, B:261:0x0392, B:212:0x02c0, B:129:0x01aa, B:153:0x01fb, B:142:0x01da, B:117:0x017e, B:159:0x020b, B:161:0x020f, B:121:0x018c, B:107:0x0155, B:77:0x00e9, B:35:0x006a, B:403:0x05b4] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fb  */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.8w9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v17, types: [X.9v0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [X.8wI] */
    /* JADX WARN: Type inference failed for: r12v22, types: [X.8wH] */
    /* JADX WARN: Type inference failed for: r12v23, types: [X.8wJ] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v5, types: [X.8wK] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [X.8r5] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23, types: [X.8wK] */
    /* JADX WARN: Type inference failed for: r3v26, types: [X.8zv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    @Override // p000X.InterfaceC30132E9s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Clm(Object obj, Object obj2) {
        ?? A00;
        ?? r12;
        int i;
        Object obj3;
        Object obj4;
        boolean zA00;
        boolean z;
        ArrayList arrayList;
        int i2;
        Map mapA10;
        Object next;
        C93O c93o;
        Set set;
        Object obj5;
        C189528wK c189528wK;
        C0SN c0sn;
        C189528wK c189528wK2;
        C189528wK c189528wK3;
        C189528wK c189528wK4;
        Object next2;
        boolean z2;
        int i3;
        int i4;
        Set set2;
        Set set3;
        AbstractC198759aF abstractC198759aF;
        char c;
        Object obj6;
        switch (this.f512$t) {
            case 0:
                A00 = obj;
                if (obj == null) {
                    A00 = 0;
                    if (!(obj2 instanceof C80043nf)) {
                        break;
                    }
                    return new C191258zO(null);
                }
                if (!(obj instanceof AbstractC191478zr)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                if (!(obj2 instanceof C80043nf)) {
                    if (C4M8.A00(0, obj2)) {
                        if (obj instanceof C185368ng) {
                            break;
                        }
                        return ((C4M8) obj2).A00;
                    }
                    return A00;
                }
                return new C191258zO(null);
            case 1:
                obj3 = null;
                if (obj == null) {
                    obj6 = null;
                } else {
                    boolean z3 = obj instanceof C190338xn;
                    obj6 = obj;
                    if (!z3) {
                        throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                    }
                }
                if (obj2 instanceof C9HZ) {
                    return new C190338xn(((C9HZ) obj2).A00);
                }
                zA00 = obj2.equals(C93L.A00);
                r12 = obj6;
                return zA00 ? obj3 : r12;
            case 2:
                A00 = 0;
                obj3 = null;
                A00 = 0;
                A00 = 0;
                if (obj == null) {
                    r12 = 0;
                    if (!(obj2 instanceof C80043nf)) {
                        if (!C23961BSy.A00(11, obj2)) {
                            zA00 = C23961BSy.A00(10, obj2);
                            if (zA00) {
                            }
                        }
                        return A00;
                    }
                    return new C8wJ(false, false);
                }
                if (!(obj instanceof C8wJ)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                r12 = (C8wJ) obj;
                if (!(obj2 instanceof C80043nf)) {
                    if (!C23961BSy.A00(11, obj2)) {
                        if (C23961BSy.A00(10, obj2)) {
                            if (r12 != 0) {
                                return new C8wJ(r12.A01, ((C23961BSy) obj2).A00);
                            }
                        }
                    }
                    if (r12 != 0) {
                        return new C8wJ(((C23961BSy) obj2).A00, r12.A00);
                    }
                    return A00;
                }
                return new C8wJ(false, false);
            case 3:
                A00 = 0;
                A00 = 0;
                A00 = 0;
                A00 = 0;
                A00 = 0;
                A00 = 0;
                if (obj != null) {
                    if (!(obj instanceof C189508wH)) {
                        throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                    }
                    r12 = (C189508wH) obj;
                    if (!(obj2 instanceof C80043nf)) {
                        if (obj2 instanceof C186238pf) {
                            C186238pf c186238pf = (C186238pf) obj2;
                            if (c186238pf.f403$t == 0) {
                                if (r12 != 0) {
                                    return new C189508wH(c186238pf.A00, r12.A01, r12.A02);
                                }
                            }
                            return A00;
                        }
                        if (obj2 instanceof C185378nh) {
                            if (r12 != 0) {
                                return new C189508wH(r12.A00, true, r12.A02);
                            }
                        } else if (!(obj2 instanceof C185218nQ) && !(obj2 instanceof C185388ni)) {
                            if (!(obj2 instanceof C185398nj)) {
                                if (obj2 instanceof C185408nk) {
                                    if (r12 != 0) {
                                        c = 3;
                                        return new C189508wH(r12.A00, (c & 2) != 0 ? r12.A01 : false, (c & 4) != 0 ? r12.A02 : false);
                                    }
                                }
                            }
                            if (r12 != 0) {
                                return new C189508wH(r12.A00, r12.A01, true);
                            }
                        } else if (r12 != 0) {
                            c = 5;
                            return new C189508wH(r12.A00, (c & 2) != 0 ? r12.A01 : false, (c & 4) != 0 ? r12.A02 : false);
                        }
                        return A00;
                    }
                    return new C189508wH(false, false, false);
                }
                break;
                break;
            case 4:
                A00 = 0;
                A00 = 0;
                A00 = 0;
                if (obj != null) {
                    if (!(obj instanceof C189518wI)) {
                        throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                    }
                    r12 = (C189518wI) obj;
                    if (!(obj2 instanceof C80043nf)) {
                        if (C186278pj.A00(4, obj2)) {
                            if (r12 != 0) {
                                abstractC198759aF = (AbstractC198759aF) ((C186278pj) obj2).A00;
                                z2 = r12.A05;
                                i3 = r12.A01;
                                i4 = r12.A00;
                                set2 = r12.A03;
                                set3 = r12.A04;
                                C24750yX.A0G(abstractC198759aF, 0);
                                C24750yX.A0G(set2, 4);
                                C24750yX.A0G(set3, 5);
                                return new C189518wI(abstractC198759aF, set2, set3, i3, i4, z2);
                            }
                            return A00;
                        }
                        if (obj2 instanceof C185418nl) {
                            if (r12 != 0) {
                                C185418nl c185418nl = (C185418nl) obj2;
                                z2 = c185418nl.A04;
                                i3 = c185418nl.A01;
                                i4 = c185418nl.A00;
                                set2 = c185418nl.A02;
                                set3 = c185418nl.A03;
                                abstractC198759aF = r12.A02;
                                C24750yX.A0G(abstractC198759aF, 0);
                                C24750yX.A0G(set2, 4);
                                C24750yX.A0G(set3, 5);
                                return new C189518wI(abstractC198759aF, set2, set3, i3, i4, z2);
                            }
                            return A00;
                        }
                    }
                    C93R c93r = C93R.A00;
                    C18170lm c18170lm = C18170lm.A00;
                    return new C189518wI(c93r, c18170lm, c18170lm, 0, 0, false);
                }
                break;
            case 5:
                if (obj == null) {
                    r12 = 0;
                    r12 = 0;
                    r12 = 0;
                    r12 = 0;
                    if (!obj2.equals(C80043nf.A00)) {
                        if (!(obj2 instanceof C185428nm)) {
                            if (obj2 instanceof C185438nn) {
                                C185438nn c185438nn = (C185438nn) obj2;
                                List list = c185438nn.A01;
                                if (!list.isEmpty()) {
                                    return new C8CP(list, c185438nn.A00, list.size(), 1);
                                }
                            } else if (!(obj2 instanceof C185328nb)) {
                                break;
                            }
                        }
                    }
                    return new C189538wL(0);
                }
                if (!(obj instanceof C9v0)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                r12 = (C9v0) obj;
                if (!obj2.equals(C80043nf.A00)) {
                    if (!(obj2 instanceof C185428nm)) {
                        if (obj2 instanceof C185438nn) {
                            if (r12 instanceof C8CP) {
                                C185438nn c185438nn2 = (C185438nn) obj2;
                                List list2 = c185438nn2.A01;
                                return C8CP.A00(list2, c185438nn2.A00, list2.size(), ((C8CP) r12).A02);
                            }
                            if (r12 != 0 && !(r12 instanceof C189538wL)) {
                                throw C18N.A16();
                            }
                            C185438nn c185438nn3 = (C185438nn) obj2;
                            List list3 = c185438nn3.A01;
                            if (!list3.isEmpty()) {
                                C189538wL c189538wL = (C189538wL) r12;
                                return new C8CP(list3, c185438nn3.A00, list3.size(), (c189538wL != null ? c189538wL.A00 : 0) + 1);
                            }
                        } else {
                            if (obj2 instanceof C185328nb) {
                                return A00(r12, obj2);
                            }
                            if (obj2 instanceof C185278nW) {
                                return new C189538wL(r12 != 0 ? r12.A01() : 0);
                            }
                        }
                    }
                }
                return new C189538wL(0);
            case 6:
                if (obj == null) {
                    A00 = 0;
                    if (!(obj2 instanceof C80043nf)) {
                        if (obj2 instanceof AbstractC191518zv) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        return A00;
                    }
                    return C93H.A00;
                }
                if (!(obj instanceof AbstractC191518zv)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                A00 = (AbstractC191518zv) obj;
                if (!(obj2 instanceof C80043nf)) {
                    if (obj2 instanceof AbstractC191518zv) {
                        if (A00 == 0) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (!A00.A00) {
                            return obj2;
                        }
                        if (!A00.equals(obj2)) {
                            C78333kU c78333kU = C78333kU.A00;
                            StringBuilder sbA0n = AnonymousClass001.A0n("MultiCallState update received while in terminal state. Update: ");
                            sbA0n.append(obj2);
                            c78333kU.A03("MultiCallReducer", AnonymousClass001.A0Z(A00, " | current: ", sbA0n));
                            return A00;
                        }
                    }
                    return A00;
                }
                return C93H.A00;
            case 7:
                if (obj == null) {
                    r12 = 0;
                    if (!(obj2 instanceof C80043nf)) {
                        if (!(obj2 instanceof AbstractC185448no)) {
                            if (obj2 instanceof AbstractC186988qx) {
                                A00 = C189528wK.A00();
                                CallModel callModelA01 = C8QN.A01((AbstractC186988qx) obj2);
                                if (callModelA01 != null) {
                                    Map map = A00.A01;
                                    Set setKeySet = map.keySet();
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    for (Object obj7 : setKeySet) {
                                        ArrayList arrayList2 = callModelA01.remoteParticipants;
                                        C24750yX.A0B(arrayList2);
                                        Iterator it = arrayList2.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next2 = it.next();
                                                if (C24750yX.areEqual(((CallParticipant) next2).userId, obj7)) {
                                                }
                                            } else {
                                                next2 = null;
                                            }
                                        }
                                        CallParticipant callParticipant = (CallParticipant) next2;
                                        if (callParticipant != null) {
                                            int i5 = callParticipant.state;
                                            if (Integer.valueOf(i5) == null || (i5 != 6 && i5 != 7)) {
                                            }
                                        }
                                        arrayListA0t.add(obj7);
                                    }
                                    if (!arrayListA0t.isEmpty()) {
                                        mapA10 = C18N.A10();
                                        Iterator itA12 = AnonymousClass001.A12(map);
                                        while (itA12.hasNext()) {
                                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                            if (!arrayListA0t.contains(entryA13.getKey())) {
                                                AbstractC93754aD.A1Q(entryA13, mapA10);
                                            }
                                        }
                                        c93o = A00.A00;
                                        set = A00.A02;
                                    }
                                }
                                return A00;
                            }
                        }
                        C189528wK c189528wKA00 = C189528wK.A00();
                        obj5 = obj2;
                        c189528wK = c189528wKA00;
                        if (!(obj2 instanceof C8UX)) {
                            c189528wK3 = c189528wKA00;
                            if (!(obj2 instanceof C8UY)) {
                                c189528wK4 = c189528wKA00;
                                if (!(obj2 instanceof C8J2)) {
                                    if (!(obj2 instanceof C197669Tx)) {
                                        throw C18N.A16();
                                    }
                                    mapA10 = new C06A(0);
                                    mapA10.putAll(c189528wKA00.A01);
                                    C197669Tx c197669Tx = (C197669Tx) obj2;
                                    mapA10.put(c197669Tx.A02, new IFC(c197669Tx.A01, c197669Tx.A00, 8));
                                    c93o = c189528wKA00.A00;
                                    set = c189528wKA00.A02;
                                }
                                C93O c93o2 = ((C8J2) obj5).A00;
                                Set set4 = c189528wK4.A02;
                                Map map2 = c189528wK4.A01;
                                C24750yX.A0G(c93o2, 0);
                                C24750yX.A0G(set4, 1);
                                C24750yX.A0G(map2, 2);
                                return new C189528wK(c93o2, map2, set4);
                            }
                            c0sn = new C0SN(c189528wK3.A02);
                            c0sn.remove(((C8UY) obj2).A00);
                            c189528wK2 = c189528wK3;
                        }
                        c0sn = new C0SN(c189528wK.A02);
                        c0sn.add(((C8UX) obj2).A00);
                        c189528wK2 = c189528wK;
                        AbstractC93754aD.A1N(c93o, set, 1);
                        return new C189528wK(c93o, mapA10, set);
                    }
                    return new C189528wK(C93O.A02, C05A.A0E(), C18170lm.A00);
                }
                if (!(obj instanceof C189528wK)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                r12 = (C189528wK) obj;
                if (!(obj2 instanceof C80043nf)) {
                    C189528wK c189528wKA002 = r12;
                    if (!(obj2 instanceof AbstractC185448no)) {
                        c189528wKA002 = r12;
                        if (obj2 instanceof AbstractC186988qx) {
                            if (r12 == 0) {
                                c189528wKA002 = C189528wK.A00();
                            }
                            A00 = c189528wKA002;
                            CallModel callModelA012 = C8QN.A01((AbstractC186988qx) obj2);
                            if (callModelA012 != null) {
                                Map map3 = c189528wKA002.A01;
                                Set setKeySet2 = map3.keySet();
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj8 : setKeySet2) {
                                    ArrayList arrayList4 = callModelA012.remoteParticipants;
                                    C24750yX.A0B(arrayList4);
                                    Iterator it2 = arrayList4.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            if (C24750yX.areEqual(((CallParticipant) next).userId, obj8)) {
                                            }
                                        } else {
                                            next = null;
                                        }
                                    }
                                    CallParticipant callParticipant2 = (CallParticipant) next;
                                    if (callParticipant2 != null) {
                                        int i6 = callParticipant2.state;
                                        if (Integer.valueOf(i6) == null || (i6 != 6 && i6 != 7)) {
                                        }
                                    }
                                    arrayList3.add(obj8);
                                }
                                if (!arrayList3.isEmpty()) {
                                    mapA10 = C18N.A10();
                                    Iterator itA122 = AnonymousClass001.A12(map3);
                                    while (itA122.hasNext()) {
                                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                        if (!arrayList3.contains(entryA132.getKey())) {
                                            AbstractC93754aD.A1Q(entryA132, mapA10);
                                        }
                                    }
                                }
                            }
                            return A00;
                        }
                    }
                    if (r12 == 0) {
                        c189528wKA002 = C189528wK.A00();
                    }
                    obj5 = obj2;
                    c189528wK = c189528wKA002;
                    if (!(obj2 instanceof C8UX)) {
                        c189528wK3 = c189528wKA002;
                        if (!(obj2 instanceof C8UY)) {
                            c189528wK4 = c189528wKA002;
                            if (!(obj2 instanceof C8J2)) {
                                if (!(obj2 instanceof C197669Tx)) {
                                    throw C18N.A16();
                                }
                                mapA10 = new C06A(0);
                                mapA10.putAll(c189528wKA002.A01);
                                C197669Tx c197669Tx2 = (C197669Tx) obj2;
                                mapA10.put(c197669Tx2.A02, new IFC(c197669Tx2.A01, c197669Tx2.A00, 8));
                            }
                            C93O c93o22 = ((C8J2) obj5).A00;
                            Set set42 = c189528wK4.A02;
                            Map map22 = c189528wK4.A01;
                            C24750yX.A0G(c93o22, 0);
                            C24750yX.A0G(set42, 1);
                            C24750yX.A0G(map22, 2);
                            return new C189528wK(c93o22, map22, set42);
                        }
                        c0sn = new C0SN(c189528wK3.A02);
                        c0sn.remove(((C8UY) obj2).A00);
                        c189528wK2 = c189528wK3;
                    }
                    c0sn = new C0SN(c189528wK.A02);
                    c0sn.add(((C8UX) obj2).A00);
                    c189528wK2 = c189528wK;
                    c93o = c189528wKA002.A00;
                    set = c189528wKA002.A02;
                    AbstractC93754aD.A1N(c93o, set, 1);
                    return new C189528wK(c93o, mapA10, set);
                }
                return new C189528wK(C93O.A02, C05A.A0E(), C18170lm.A00);
                C93O c93o3 = c189528wK2.A00;
                Map map4 = c189528wK2.A01;
                C24750yX.A0G(c93o3, 0);
                C24750yX.A0H(c0sn, 1, map4);
                return new C189528wK(c93o3, map4, c0sn);
            case 8:
                A00 = obj;
                if (obj == null) {
                    A00 = 0;
                } else if (!(obj instanceof C98P)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                if (obj2 instanceof AbstractC186988qx) {
                    AbstractC186988qx abstractC186988qx = (AbstractC186988qx) obj2;
                    InterfaceC881448s interfaceC881448s = EndedModel.CONVERTER;
                    C24750yX.A0D(interfaceC881448s);
                    EndedModel endedModel = (EndedModel) abstractC186988qx.A05(interfaceC881448s);
                    if (endedModel != null) {
                        InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
                        C24750yX.A0D(interfaceC881448s2);
                        return new C98P((CallModel) abstractC186988qx.A05(interfaceC881448s2), endedModel);
                    }
                }
                return A00;
            case 9:
                if (obj == null) {
                    A00 = 0;
                    if (!(obj2 instanceof C80043nf)) {
                        if (obj2 instanceof AbstractC186988qx) {
                            AbstractC186988qx abstractC186988qx2 = (AbstractC186988qx) obj2;
                            CallModel callModelA013 = AbstractC186988qx.A01(abstractC186988qx2);
                            if (callModelA013 == null || callModelA013.inviteRequestedVideo) {
                                InterfaceC881448s interfaceC881448s3 = State.CONVERTER;
                                C24750yX.A0D(interfaceC881448s3);
                                abstractC186988qx2.A05(interfaceC881448s3);
                                InterfaceC881448s interfaceC881448s4 = EndedModel.CONVERTER;
                                C24750yX.A0D(interfaceC881448s4);
                                abstractC186988qx2.A05(interfaceC881448s4);
                                if (callModelA013 != null) {
                                    break;
                                }
                            }
                        }
                        return A00;
                    }
                    return C91Q.A00;
                }
                if (!(obj instanceof C8r5)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                A00 = (C8r5) obj;
                if (!(obj2 instanceof C80043nf)) {
                    if (obj2 instanceof AbstractC186988qx) {
                        AbstractC186988qx abstractC186988qx3 = (AbstractC186988qx) obj2;
                        InterfaceC881448s interfaceC881448s5 = CallModel.CONVERTER;
                        C24750yX.A0D(interfaceC881448s5);
                        CallModel callModel = (CallModel) abstractC186988qx3.A05(interfaceC881448s5);
                        if (callModel == null || callModel.inviteRequestedVideo) {
                            InterfaceC881448s interfaceC881448s6 = State.CONVERTER;
                            C24750yX.A0D(interfaceC881448s6);
                            State state = (State) abstractC186988qx3.A05(interfaceC881448s6);
                            InterfaceC881448s interfaceC881448s7 = EndedModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s7);
                            EndedModel endedModel2 = (EndedModel) abstractC186988qx3.A05(interfaceC881448s7);
                            if (endedModel2 != null) {
                                int i7 = endedModel2.reason;
                                if (Integer.valueOf(i7) != null && (i7 == 0 || i7 == 4)) {
                                    z = true;
                                }
                                if (callModel != null || callModel.inCallState != 2) {
                                    if (A00 != 0 && A00.A01() && z && callModel != null && (arrayList = callModel.remoteParticipants) != null && arrayList.size() == 1 && state != null && ((i2 = state.callState) == 4 || i2 == 3 || i2 == 0)) {
                                        return C197679Ty.A00;
                                    }
                                }
                                return C1930298v.A00;
                            }
                            z = false;
                            if (callModel != null) {
                            }
                            if (A00 != 0) {
                                return C197679Ty.A00;
                            }
                        }
                    }
                    return A00;
                }
                return C91Q.A00;
            case 10:
                obj3 = null;
                A00 = 0;
                if (obj == null) {
                    obj4 = null;
                    if (!(obj2 instanceof C80043nf)) {
                        if (!BT1.A00(18, obj2)) {
                            if (C4M8.A00(1, obj2)) {
                                C78333kU.A00.A04("PreCallReducerProvider", "Ignoring PreCallState update: rsys call is active.", null);
                                return null;
                            }
                            zA00 = obj2 instanceof AbstractC186988qx;
                            r12 = obj4;
                        }
                        return A00;
                    }
                    return C93T.A00;
                }
                if (!(obj instanceof AbstractC191508zu)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                if (!(obj2 instanceof C80043nf)) {
                    if (BT1.A00(18, obj2)) {
                        return new C8BR(10, "local call ID changed");
                    }
                    obj4 = obj;
                    if (C4M8.A00(1, obj2)) {
                        if (obj instanceof C8BS) {
                            C78333kU.A00.A04("PreCallReducerProvider", "Ignoring PreCallState update: rsys call is pending.", null);
                            return obj;
                        }
                        return ((C4M8) obj2).A00;
                    }
                    zA00 = obj2 instanceof AbstractC186988qx;
                    r12 = obj4;
                }
                return C93T.A00;
                if (zA00) {
                }
                break;
            case 11:
                A00 = 0;
                screenShareModel = null;
                ScreenShareModel screenShareModel = null;
                A00 = 0;
                boolean z4 = false;
                if (obj == null) {
                    r12 = 0;
                    r12 = 0;
                    if (!obj2.equals(C80043nf.A00)) {
                        if (!C23961BSy.A00(12, obj2)) {
                            if (obj2 instanceof AbstractC186988qx) {
                                try {
                                    screenShareModel = (ScreenShareModel) AbstractC186988qx.A04(ScreenShareModel.CONVERTER, (AbstractC186988qx) obj2);
                                    break;
                                } catch (UnsatisfiedLinkError unused) {
                                    break;
                                }
                            }
                        }
                        return A00;
                    }
                    return new C189438w9(false, 0);
                }
                if (!(obj instanceof C189438w9)) {
                    throw AnonymousClass001.A0P("Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode");
                }
                r12 = (C189438w9) obj;
                if (!obj2.equals(C80043nf.A00)) {
                    if (C23961BSy.A00(12, obj2)) {
                        if (r12 != 0) {
                            z4 = ((C23961BSy) obj2).A00;
                            i = r12.A00;
                        }
                        return A00;
                    }
                    if (obj2 instanceof AbstractC186988qx) {
                        try {
                            InterfaceC881448s interfaceC881448s8 = ScreenShareModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s8);
                            screenShareModel = (ScreenShareModel) ((AbstractC186988qx) obj2).A05(interfaceC881448s8);
                        } catch (UnsatisfiedLinkError unused2) {
                        }
                        if (screenShareModel != null) {
                            if (r12 != 0 && screenShareModel.screenShareState == r12.A00) {
                                return r12;
                            }
                            i = screenShareModel.screenShareState;
                        }
                    }
                }
                return new C189438w9(false, 0);
                return new C189438w9(z4, i);
            default:
                return null;
        }
    }
}

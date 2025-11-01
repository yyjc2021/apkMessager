package p000X;

import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.NKs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48691NKs {
    public static final ReentrantLock A06 = new ReentrantLock();
    public static final AtomicReference A05 = new AtomicReference(null);
    public final C273418w A02 = C273518x.A00(131765);
    public final C273418w A01 = C273518x.A00(131764);
    public final C273418w A04 = C273318u.A00(131571);
    public final C273418w A00 = C273518x.A00(69093);
    public final C273418w A03 = C273518x.A00(131088);

    public static final HashMap A00(C48691NKs c48691NKs) {
        C3LT c3ltA00;
        C3LT c3lt = (C3LT) C273418w.A0D(c48691NKs.A01);
        Object objA0D = C273418w.A0D(c48691NKs.A02);
        C0M4 c0m4 = c48691NKs.A03.A00;
        boolean zAreEqual = C24750yX.areEqual(objA0D, ((C49Q) c0m4.get()).BBv());
        MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00 = C1Ao.A00(((C49Q) c0m4.get()).Axm());
        if (mobileConfigManagerHolderImplA00 == null || (c3ltA00 = C3ML.A00(c3lt, mobileConfigManagerHolderImplA00.mDataDirPath)) == null) {
            c3ltA00 = c3lt;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        List list = c3ltA00.A03;
        C24750yX.A0B(list);
        ArrayList<C78023jr> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            C78023jr c78023jr = (C78023jr) obj;
            if (c78023jr.A08 == 1 && (zAreEqual || !c78023jr.A09)) {
                arrayListA0t.add(obj);
            }
        }
        for (C78023jr c78023jr2 : arrayListA0t) {
            String strA08 = c78023jr2.A00;
            if (strA08 == null || strA08.equals("")) {
                strA08 = AbstractC10760Rg.A08('_', c78023jr2.A03);
            }
            if (!mapA0w.containsKey(strA08)) {
                mapA0w.put(strA08, AnonymousClass001.A0w());
            }
            String strA082 = c78023jr2.A01;
            if (strA082 == null || strA082.equals("")) {
                strA082 = AbstractC10760Rg.A08('_', c78023jr2.A04);
            }
            AbstractMap abstractMap = (AbstractMap) mapA0w.get(strA08);
            if (abstractMap != null) {
                abstractMap.put(strA082, c78023jr2);
            }
        }
        return mapA0w;
    }
}

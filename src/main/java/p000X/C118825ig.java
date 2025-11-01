package p000X;

import android.content.Context;
import android.util.SparseArray;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5ig */
/* loaded from: classes4.dex */
public final class C118825ig implements InterfaceC44388Kvr {
    public final Context A00;
    public final SparseArray A01;
    public final InterfaceC44480KxM A02;
    public final boolean A05;
    public final Map A03 = Collections.synchronizedMap(new HashMap(4));
    public final Map A04 = new HashMap(4);
    public volatile boolean A06 = false;

    public C118825ig(Context context, SparseArray sparseArray, InterfaceC44480KxM interfaceC44480KxM) {
        this.A00 = context;
        this.A02 = interfaceC44480KxM;
        this.A05 = interfaceC44480KxM.Abr().AD8(context);
        this.A01 = sparseArray;
    }

    public Object A00(int i) {
        Object obj = this.A01.get(i);
        if (obj != null) {
            return obj;
        }
        throw AnonymousClass001.A0R(AbstractC10760Rg.A0Z("Null value associated with key: ", this.A00.getResources().getResourceEntryName(i)));
    }

    public Object A01(L02 l02, InterfaceC163337kH interfaceC163337kH, int i) {
        Integer numValueOf;
        Object obj;
        Object objBlL;
        int iAeo = l02.Aeo();
        synchronized (this) {
            Map map = this.A04;
            numValueOf = Integer.valueOf(iAeo);
            obj = map.get(numValueOf);
            if (obj == null) {
                obj = new Object();
                map.put(numValueOf, obj);
            }
        }
        synchronized (obj) {
            Map map2 = this.A03;
            SparseArray sparseArray = (SparseArray) map2.get(numValueOf);
            if (sparseArray == null) {
                sparseArray = new SparseArray(2);
                map2.put(numValueOf, sparseArray);
            }
            objBlL = sparseArray.get(i);
            if (objBlL == null) {
                objBlL = interfaceC163337kH.BlL(l02, this);
            }
            sparseArray.put(i, objBlL);
        }
        return objBlL;
    }

    @Override // p000X.InterfaceC44388Kvr
    public boolean BWL() {
        return this.A05;
    }
}

package androidx.lifecycle;

import android.os.Bundle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC07270Ab;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C07290Ad;
import p000X.C0GK;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C53720QZb;
import p000X.QBH;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class SavedStateHandle {
    public static final Companion Companion = new Companion();
    public Map liveDatas = C18N.A10();
    public C53720QZb impl = new C53720QZb(C05A.A0E());

    public final class Companion {
        public final SavedStateHandle createHandle(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
                if (bundle2 == null) {
                    return new SavedStateHandle();
                }
            }
            ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
            C24750yX.A0F(classLoader);
            bundle.setClassLoader(classLoader);
            C0GK c0gk = new C0GK(bundle.size());
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                C24750yX.A0F(strA0h);
                c0gk.put(strA0h, bundle.get(strA0h));
            }
            C0GK c0gkA06 = c0gk.A06();
            SavedStateHandle savedStateHandle = new SavedStateHandle();
            savedStateHandle.liveDatas = C18N.A10();
            savedStateHandle.impl = new C53720QZb(c0gkA06);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return savedStateHandle;
        }
    }

    public SavedStateHandle() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final Object get(String str) {
        Object value;
        C53720QZb c53720QZb = this.impl;
        try {
            C0WC c0wc = (C0WC) c53720QZb.A02.get(str);
            return (c0wc == null || (value = c0wc.getValue()) == null) ? c53720QZb.A04.get(str) : value;
        } catch (ClassCastException unused) {
            c53720QZb.A04.remove(str);
            c53720QZb.A01.remove(str);
            return null;
        }
    }

    public final C0WC getMutableStateFlow(String str, Object obj) {
        if (this.liveDatas.containsKey(str)) {
            throw C18O.A0S("StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '", str, "', but not both.");
        }
        return this.impl.A00(str, obj);
    }

    public final C0WF getStateFlow(String str, Object obj) {
        C0WF c0wfA00;
        boolean zContainsKey = this.impl.A02.containsKey(str);
        C53720QZb c53720QZb = this.impl;
        if (zContainsKey) {
            c0wfA00 = c53720QZb.A00(str, obj);
        } else {
            Map map = c53720QZb.A01;
            Object objA00 = map.get(str);
            if (objA00 == null) {
                Map map2 = c53720QZb.A04;
                if (!map2.containsKey(str)) {
                    map2.put(str, obj);
                }
                objA00 = AbstractC07270Ab.A00(map2.get(str));
                map.put(str, objA00);
            }
            c0wfA00 = (C0WF) objA00;
        }
        return new C07290Ad(null, c0wfA00);
    }

    public final void set(String str, Object obj) {
        LiveData liveData;
        C24750yX.A0G(str, 0);
        if (obj != null) {
            List list = QBH.A00;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Class) it.next()).isInstance(obj)) {
                    }
                }
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(obj, "Can't put value with type ", sbA0k);
            throw AnonymousClass001.A0M(" into saved state", sbA0k);
        }
        Object obj2 = this.liveDatas.get(str);
        if ((obj2 instanceof MutableLiveData) && (liveData = (LiveData) obj2) != null) {
            liveData.setValue(obj);
        }
        this.impl.A01(str, obj);
    }
}

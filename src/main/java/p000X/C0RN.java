package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: X.0RN, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0RN {
    public final Map A04 = new LinkedHashMap();
    public final Map A02 = new LinkedHashMap();
    public final Map A05 = new LinkedHashMap();
    public final List A01 = AnonymousClass001.A0t();
    public final transient Map A06 = new LinkedHashMap();
    public final Map A03 = new LinkedHashMap();
    public final Bundle A00 = new Bundle();

    /* JADX WARN: Type inference failed for: r0v9, types: [X.09n] */
    public final C071309n A01(C0NP c0np, final AbstractC10790Rk abstractC10790Rk, LifecycleOwner lifecycleOwner, final String str) {
        C24750yX.A0G(str, 0);
        C24750yX.A0J(abstractC10790Rk, c0np);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("LifecycleOwner ");
            sbA0k.append(lifecycleOwner);
            sbA0k.append(" is attempting to register while current state is ");
            sbA0k.append(lifecycle.getCurrentState());
            throw AnonymousClass001.A0Q(". LifecycleOwners must call register before they are STARTED.", sbA0k);
        }
        A00(str);
        Map map = this.A05;
        C09m c09m = (C09m) map.get(str);
        if (c09m == null) {
            c09m = new C09m(lifecycle);
        }
        C22990uM c22990uM = new C22990uM(c0np, this, abstractC10790Rk, str, 0);
        c09m.A00.addObserver(c22990uM);
        c09m.A01.add(c22990uM);
        map.put(str, c09m);
        return new AbstractC10740Re() { // from class: X.09n
            @Override // p000X.AbstractC10740Re
            public void A00() {
                this.A00.A04(str);
            }

            @Override // p000X.AbstractC10740Re
            public void A02(Object obj) throws Exception {
                C0RN c0rn = this.A00;
                Map map2 = c0rn.A02;
                String str2 = str;
                Object obj2 = map2.get(str2);
                AbstractC10790Rk abstractC10790Rk2 = abstractC10790Rk;
                if (obj2 == null) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Attempting to launch an unregistered ActivityResultLauncher with contract ");
                    sbA0k2.append(abstractC10790Rk2);
                    sbA0k2.append(" and input ");
                    sbA0k2.append(obj);
                    throw AnonymousClass001.A0Q(". You must ensure the ActivityResultLauncher is registered before calling launch().", sbA0k2);
                }
                int iA01 = AnonymousClass001.A01(obj2);
                List list = c0rn.A01;
                list.add(str2);
                try {
                    c0rn.A03(abstractC10790Rk2, obj, iA01);
                } catch (Exception e) {
                    list.remove(str2);
                    throw e;
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.08y] */
    public final C070108y A02(C0NP c0np, final AbstractC10790Rk abstractC10790Rk, final String str) {
        C24750yX.A0G(str, 0);
        A00(str);
        this.A06.put(str, new C069808u(c0np, abstractC10790Rk));
        Map map = this.A03;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            c0np.Bnz(obj);
        }
        Bundle bundle = this.A00;
        ActivityResult activityResult = (ActivityResult) AbstractC069908w.A01(bundle, ActivityResult.class, str);
        if (activityResult != null) {
            bundle.remove(str);
            c0np.Bnz(abstractC10790Rk.A03(activityResult.A01, activityResult.A00));
        }
        return new AbstractC10740Re() { // from class: X.08y
            @Override // p000X.AbstractC10740Re
            public void A00() {
                this.A00.A04(str);
            }

            @Override // p000X.AbstractC10740Re
            public void A02(Object obj2) throws Exception {
                C0RN c0rn = this.A00;
                Map map2 = c0rn.A02;
                String str2 = str;
                Object obj3 = map2.get(str2);
                AbstractC10790Rk abstractC10790Rk2 = abstractC10790Rk;
                if (obj3 == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Attempting to launch an unregistered ActivityResultLauncher with contract ");
                    sbA0k.append(abstractC10790Rk2);
                    sbA0k.append(" and input ");
                    sbA0k.append(obj2);
                    throw AnonymousClass001.A0Q(". You must ensure the ActivityResultLauncher is registered before calling launch().", sbA0k);
                }
                int iA01 = AnonymousClass001.A01(obj3);
                List list = c0rn.A01;
                list.add(str2);
                try {
                    c0rn.A03(abstractC10790Rk2, obj2, iA01);
                } catch (Exception e) {
                    list.remove(str2);
                    throw e;
                }
            }
        };
    }

    public abstract void A03(AbstractC10790Rk abstractC10790Rk, Object obj, int i);

    private final void A00(String str) {
        Map map = this.A02;
        if (map.get(str) == null) {
            C07970Dc c07970Dc = C07970Dc.A00;
            C24750yX.A0G(c07970Dc, 0);
            Iterator it = new C07990De(new C07980Dd(c07970Dc, new C24940yw(c07970Dc, 5))).iterator();
            while (it.hasNext()) {
                Number number = (Number) it.next();
                int iIntValue = number.intValue();
                Map map2 = this.A04;
                if (!map2.containsKey(Integer.valueOf(iIntValue))) {
                    Integer numValueOf = Integer.valueOf(number.intValue());
                    map2.put(numValueOf, str);
                    map.put(str, numValueOf);
                    return;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
    }

    public final void A04(String str) {
        Object objRemove;
        if (!this.A01.contains(str) && (objRemove = this.A02.remove(str)) != null) {
            this.A04.remove(objRemove);
        }
        this.A06.remove(str);
        Map map = this.A03;
        if (map.containsKey(str)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1F("Dropping pending result for request ", str, ": ", sbA0k);
            Log.w("ActivityResultRegistry", AnonymousClass001.A0b(map.get(str), sbA0k));
            map.remove(str);
        }
        Bundle bundle = this.A00;
        if (bundle.containsKey(str)) {
            Object objA01 = AbstractC069908w.A01(bundle, ActivityResult.class, str);
            StringBuilder sbA0n = AnonymousClass001.A0n("Dropping pending result for request ");
            sbA0n.append(str);
            Log.w("ActivityResultRegistry", AnonymousClass001.A0Z(objA01, ": ", sbA0n));
            bundle.remove(str);
        }
        Map map2 = this.A05;
        C09m c09m = (C09m) map2.get(str);
        if (c09m != null) {
            List list = c09m.A01;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c09m.A00.removeObserver((LifecycleObserver) it.next());
            }
            list.clear();
            map2.remove(str);
        }
    }

    public final boolean A05(Intent intent, int i, int i2) {
        String strA0c = AnonymousClass001.A0c(Integer.valueOf(i), this.A04);
        if (strA0c == null) {
            return false;
        }
        C069808u c069808u = (C069808u) this.A06.get(strA0c);
        if (c069808u != null) {
            C0NP c0np = c069808u.A00;
            List list = this.A01;
            if (list.contains(strA0c)) {
                c0np.Bnz(c069808u.A01.A03(intent, i2));
                list.remove(strA0c);
                return true;
            }
        }
        this.A03.remove(strA0c);
        this.A00.putParcelable(strA0c, new ActivityResult(i2, intent));
        return true;
    }
}

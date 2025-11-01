package p000X;

import android.animation.Animator;
import android.content.Context;
import android.util.SparseArray;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class HYL {
    public static final InterfaceC163337kH A00 = new C36688Hbb();

    @NeverInline
    public static C36713Hc1 A00(C118825ig c118825ig, String str) {
        Map map = (Map) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0245);
        if (map == null) {
            return null;
        }
        return (C36713Hc1) map.get(str);
    }

    @NeverInline
    public static ViewOnAttachStateChangeListenerC54165QxU A01(C118825ig c118825ig, String str) {
        return (ViewOnAttachStateChangeListenerC54165QxU) ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0253)).get(str);
    }

    public static C118825ig A02(Context context, SparseArray sparseArray, HYP hyp, InterfaceC44480KxM interfaceC44480KxM, String str) {
        SparseArray sparseArrayClone = interfaceC44480KxM.ALG().clone();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArrayClone.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
        }
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b024f, AnonymousClass001.A0w());
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0252, hyp);
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b024d, new C36601HaC());
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0234, AnonymousClass001.A0w());
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0251, AnonymousClass001.A0w());
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0253, AnonymousClass001.A0w());
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0239, AnonymousClass001.A0x());
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0247, str);
        if (context.getApplicationContext() != null) {
            sparseArrayClone.put(R.id._name_removed__res_0x7f0b0238, new C36604HaF(context));
        }
        if (sparseArrayClone.get(R.id._name_removed__res_0x7f0b024a) == null) {
            sparseArrayClone.put(R.id._name_removed__res_0x7f0b024a, C42738KJl.A00);
        }
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b023d, Collections.synchronizedMap(AnonymousClass001.A0w()));
        sparseArrayClone.put(R.id._name_removed__res_0x7f0b0242, new C36602HaD());
        return new C118825ig(context, sparseArrayClone, interfaceC44480KxM);
    }

    public static LBM A03(C118825ig c118825ig) {
        SparseArray sparseArray = c118825ig.A01;
        C40248J6l c40248J6l = (C40248J6l) sparseArray.get(R.id._name_removed__res_0x7f0b0243);
        if (c40248J6l == null) {
            if (HY0.A0D == null) {
                HY0.A00();
            }
            c40248J6l = null;
        }
        sparseArray.get(R.id._name_removed__res_0x7f0b0248);
        if (HY0.A0D == null) {
            HY0.A00();
        }
        return new LBM(c40248J6l);
    }

    public static HYP A04(C118825ig c118825ig) {
        return (HYP) c118825ig.A00(R.id._name_removed__res_0x7f0b0252);
    }

    @NeverInline
    public static InterfaceC44485KxR A05(C118825ig c118825ig, String str) {
        Map mapEmptyMap = (Map) c118825ig.A01.get(R.id._name_removed__res_0x7f0b023e);
        if (mapEmptyMap == null) {
            mapEmptyMap = Collections.emptyMap();
        }
        return (InterfaceC44485KxR) mapEmptyMap.get(str);
    }

    public static Object A06(L02 l02, C118825ig c118825ig) {
        Object objA01 = c118825ig.A01(l02, A00, R.id._name_removed__res_0x7f0b023c);
        String id = l02.getId();
        if (id != null) {
            ((Map) c118825ig.A00(R.id._name_removed__res_0x7f0b023d)).put(id, objA01);
        }
        return objA01;
    }

    @NeverInline
    public static Object A07(L02 l02, C118825ig c118825ig) {
        Object objA06 = A06(l02, c118825ig);
        if (objA06 != null) {
            return objA06;
        }
        C06D.A02(objA06);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static void A08(Animator animator, C118825ig c118825ig) {
        ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0234)).values().remove(animator);
    }

    public static boolean A09(C118825ig c118825ig) {
        Boolean bool = (Boolean) c118825ig.A01.get(R.id._name_removed__res_0x7f0b023a);
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static boolean A0A(C118825ig c118825ig) {
        if (c118825ig == null) {
            return false;
        }
        return Boolean.TRUE.equals(c118825ig.A01.get(R.id._name_removed__res_0x7f0b0244));
    }
}

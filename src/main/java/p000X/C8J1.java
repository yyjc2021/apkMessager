package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.8J1 */
/* loaded from: classes5.dex */
public abstract class C8J1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final String A00(View view) throws Resources.NotFoundException {
        ?? arrayList;
        String strA03;
        C0X0 c0x0BH4;
        List listA0B;
        if (view instanceof C8G2) {
            return (String) ((C8G2) view).A11.getValue();
        }
        Object context = view.getContext();
        C8GE c8ge = context instanceof C8GE ? (C8GE) context : null;
        if (c8ge != null) {
            return c8ge.A01;
        }
        try {
            strA03 = A03(C0X0.A02(view));
        } catch (IllegalStateException e) {
            C78333kU.A00.A05("RpStores", "Exception thrown while findFragment.localCallIdOptional.", e);
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            if (fragmentActivity == null || (c0x0BH4 = fragmentActivity.BH4()) == null || (listA0B = c0x0BH4.A0U.A0B()) == null) {
                arrayList = C17700kr.A00;
            } else {
                arrayList = new ArrayList();
                for (Object obj : listA0B) {
                    if (obj instanceof C8G2) {
                        arrayList.add(obj);
                    }
                }
            }
            int size = arrayList.size();
            if (size == 0) {
                strA03 = null;
            } else if (size != 1) {
                C78333kU.A02("RpStores", "multiple RpCallUiRoots found");
                Object objA0U = AbstractC12100Xa.A0U(arrayList);
                C24750yX.A0C(objA0U);
                strA03 = A03((Fragment) objA0U);
            } else {
                Object objA0U2 = AbstractC12100Xa.A0U(arrayList);
                C24750yX.A0C(objA0U2);
                strA03 = A03((Fragment) objA0U2);
            }
        }
        if (strA03 == null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof C8G2) {
                    strA03 = A01(view);
                }
            }
        }
        if (context instanceof C8G2) {
            C24750yX.A0K(context, "null cannot be cast to non-null type com.facebook.rp.platform.statemanagement.RpCallUiRoot");
            strA03 = (String) ((C8G2) context).A11.getValue();
        }
        if (strA03 != null) {
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            resourceEntryName = c80113nmA00 != null ? c80113nmA00.A04 : null;
            if (resourceEntryName == null || strA03.equals(resourceEntryName)) {
                return strA03;
            }
            AbstractC78323kT.A01("local_call_id_ui_binding", resourceEntryName, null, AbstractC165617oR.A0y("view_extension_function", "local_call_id_mismatch"), C18O.A0x("ui_local_call_id", strA03), true);
            return strA03;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("view_class_name", AnonymousClass001.A0X(view));
        try {
            if (view.getId() > 0) {
                try {
                    resourceEntryName = view.getResources().getResourceEntryName(view.getId());
                } catch (Resources.NotFoundException e2) {
                    AbstractC19000nL.A04("RpStores", "Failed to get resource name for view", e2);
                }
            }
            if (resourceEntryName != null) {
                linkedHashMapA10.put("view_resource_name", resourceEntryName);
            }
        } catch (Exception e3) {
            AbstractC19000nL.A04("RpStores", "Failed to get resource name for view", e3);
        }
        AbstractC78323kT.A02("local_call_id_ui_binding", C24750yX.A07("view_extension_function"), linkedHashMapA10);
        return strA03;
    }

    public static final String A01(View view) {
        C24750yX.A0G(view, 0);
        String strA00 = A00(view);
        if (strA00 != null) {
            return strA00;
        }
        throw AnonymousClass001.A0P("Attempting to access localCallId from hierarchy without RpCallUiRoot.  Fragment or Activity must implement RpCallUiRoot to access localCallId/rpStore.");
    }

    public static final String A02(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        String strA03 = A03(fragment);
        if (strA03 != null) {
            return strA03;
        }
        throw AnonymousClass001.A0P("Attempting to access localCallId from hierarchy without RpCallUiRoot.  Fragment or Activity must implement RpCallUiRoot to access localCallId/rpStore.");
    }

    public static final String A03(Fragment fragment) {
        String str;
        C24750yX.A0G(fragment, 0);
        Context context = fragment.getContext();
        if (fragment instanceof C8G2) {
            String str2 = (String) ((C8G2) fragment).A11.getValue();
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 != null && (str = c80113nmA00.A04) != null && !C24750yX.areEqual(str2, str)) {
                AbstractC78323kT.A01("local_call_id_ui_binding", str, null, AbstractC16250gj.A1H("fragment_extension_function", "local_call_id_mismatch"), C03S.A01(new C03R("ui_local_call_id", str2)), true);
            }
            return str2;
        }
        if (context instanceof C8GE) {
            return ((C8GE) context).A01;
        }
        Fragment fragment2 = fragment.mParentFragment;
        if (fragment2 != null) {
            return A03(fragment2);
        }
        if (context == null) {
            return null;
        }
        String str3 = fragment.mTag;
        AbstractC78323kT.A02("local_call_id_ui_binding", C24750yX.A07("fragment_extension_function"), str3 != null ? C18O.A0x(AbstractC44809L6o.A00(427), str3) : null);
        return null;
    }
}

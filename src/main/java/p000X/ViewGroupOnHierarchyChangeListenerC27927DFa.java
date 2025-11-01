package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.DFa */
/* loaded from: classes6.dex */
public final class ViewGroupOnHierarchyChangeListenerC27927DFa implements ViewGroup.OnHierarchyChangeListener {
    public final /* synthetic */ CHT A00;

    public ViewGroupOnHierarchyChangeListenerC27927DFa(CHT cht) {
        this.A00 = cht;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        C24750yX.A0I(view, view2);
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount() - 1;
            CHT cht = this.A00;
            HTZ htz = (HTZ) cht.A05.A0J().get(childCount);
            if (htz != null) {
                view2.setTag(R.id._name_removed__res_0x7f0b007d, htz);
                HTZ htzB0l = htz.B0l(132);
                if (htzB0l != null && htzB0l.A05 == 16706) {
                    float fAp7 = htzB0l.Ap7(38, 1.0f);
                    view2.setScaleX(fAp7);
                    view2.setScaleY(fAp7);
                    view2.setRotation(htzB0l.Ap7(36, 0.0f));
                }
                C27832D8p c27832D8p = cht.A01;
                Integer numA00 = C27832D8p.A00(view2);
                if (numA00 != null) {
                    HashMap map = c27832D8p.A01;
                    CUw cUw = (CUw) map.get(numA00);
                    if (cUw != null) {
                        cUw.A04 = childCount;
                        cUw.A05 = false;
                        C27832D8p.A01(view2, c27832D8p);
                        return;
                    }
                    float translationX = view2.getTranslationX();
                    float translationY = view2.getTranslationY();
                    float scaleX = view2.getScaleX();
                    float rotation = view2.getRotation();
                    CUw cUw2 = new CUw();
                    cUw2.A04 = childCount;
                    cUw2.A02 = translationX;
                    cUw2.A03 = translationY;
                    cUw2.A01 = scaleX;
                    cUw2.A00 = rotation;
                    cUw2.A05 = false;
                    map.put(numA00, cUw2);
                }
            }
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        C24750yX.A0G(view2, 1);
        HashMap map = this.A00.A01.A01;
        CUw cUw = (CUw) map.get(C27832D8p.A00(view2));
        if (cUw != null) {
            cUw.A05 = true;
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                if (((CUw) entryA13.getValue()).A04 > cUw.A04) {
                    ((CUw) entryA13.getValue()).A04--;
                }
            }
        }
        view2.setTag(R.id._name_removed__res_0x7f0b007d, null);
    }
}

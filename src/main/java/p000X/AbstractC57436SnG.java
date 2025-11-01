package p000X;

import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.SnG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57436SnG {
    public static final InterfaceC09720Mh A00(View view) {
        InterfaceC09720Mh interfaceC09720Mh;
        C24750yX.A0G(view, 0);
        while (view != null) {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b1874);
            if ((tag instanceof InterfaceC09720Mh) && (interfaceC09720Mh = (InterfaceC09720Mh) tag) != null) {
                return interfaceC09720Mh;
            }
            Object objA00 = C0CK.A00(view);
            view = objA00 instanceof View ? (View) objA00 : null;
        }
        return null;
    }
}

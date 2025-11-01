package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.orca.R;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.MdB */
/* loaded from: classes9.dex */
public abstract class AbstractC47148MdB {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JSONObject A00(AbstractC48709NLw abstractC48709NLw) throws JSONException {
        String strA0Z;
        String str;
        List list;
        View view;
        int id;
        Integer numValueOf;
        C38658ITz c38658ITz;
        View view2;
        C24750yX.A0G(abstractC48709NLw, 0);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Object obj = abstractC48709NLw.A03;
        boolean z = obj instanceof View;
        Object canonicalName = null;
        if (z && (view2 = (View) obj) != null) {
            canonicalName = view2.getTag(R.id._name_removed__res_0x7f0b1870);
        }
        jSONObjectA15.put("node_class", abstractC48709NLw.getClass().getCanonicalName());
        if (canonicalName == null) {
            canonicalName = obj.getClass().getCanonicalName();
        }
        jSONObjectA15.put("class", canonicalName);
        if (!(abstractC48709NLw instanceof C45233LaL)) {
            if (abstractC48709NLw instanceof LaR) {
                View view3 = (View) abstractC48709NLw.A03;
                Object tag = view3.getTag(R.id._name_removed__res_0x7f0b0254);
                strA0Z = (!(tag instanceof Integer) || tag == null) ? (String) view3.getTag(R.id._name_removed__res_0x7f0b084a) : AnonymousClass001.A0Z(tag, "bk:", AnonymousClass001.A0k());
                if (strA0Z != null) {
                }
            }
            if (z && (view = (View) obj) != null && (numValueOf = Integer.valueOf((id = view.getId()))) != null && id != -1) {
                jSONObjectA15.put("view_id", C18N.A0x(Locale.US, "0x%08x", AbstractC44811L6q.A1a(numValueOf, 1)));
            }
            jSONObjectA15.put("ui_type", 1 - abstractC48709NLw.A02.intValue() == 0 ? "VIEW" : "LITHO");
            str = abstractC48709NLw.A00;
            if (str != null) {
                jSONObjectA15.put("ui_subtype", str);
            }
            if (abstractC48709NLw instanceof OZO) {
                BTN btnAvt = ((OZO) abstractC48709NLw).Avt();
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("is_visible", btnAvt.A01);
                jSONObjectA152.put("bounds_on_screen", ((Rect) btnAvt.A00).flattenToString());
                jSONObjectA15.put("leaf_data", jSONObjectA152);
            }
            list = abstractC48709NLw.A04;
            if (!list.isEmpty()) {
                JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArrayA12.put(A00((AbstractC48709NLw) it.next()));
                }
                jSONObjectA15.put("children", jSONArrayA12);
            }
            return jSONObjectA15;
        }
        Object obj2 = abstractC48709NLw.A03;
        if (!(obj2 instanceof C38658ITz) || (c38658ITz = (C38658ITz) obj2) == null) {
            strA0Z = ((C1GB) obj2).getSimpleName();
            C24750yX.A0C(strA0Z);
        } else {
            strA0Z = c38658ITz.A01;
            C24750yX.A0B(strA0Z);
        }
        jSONObjectA15.put("simple_name", strA0Z);
        if (z) {
            jSONObjectA15.put("view_id", C18N.A0x(Locale.US, "0x%08x", AbstractC44811L6q.A1a(numValueOf, 1)));
        }
        jSONObjectA15.put("ui_type", 1 - abstractC48709NLw.A02.intValue() == 0 ? "VIEW" : "LITHO");
        str = abstractC48709NLw.A00;
        if (str != null) {
        }
        if (abstractC48709NLw instanceof OZO) {
        }
        list = abstractC48709NLw.A04;
        if (!list.isEmpty()) {
        }
        return jSONObjectA15;
    }
}

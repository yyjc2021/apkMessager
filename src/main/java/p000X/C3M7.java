package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.3M7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3M7 {
    public final C0NH A00;
    public final C47P A01;
    public final Set A02;

    public C3M7() {
        C47P c47p = (C47P) C272118f.A01(98421);
        Set setA0A = AbstractC272018e.A0A(306);
        C24750yX.A0C(setA0A);
        C0NH c0nhA0O = C18P.A0O();
        this.A01 = c47p;
        this.A02 = setA0A;
        this.A00 = c0nhA0O;
    }

    public static final Bundle A00(View view, C3M7 c3m7, int i) {
        int i2;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("depth_level", i);
        for (InterfaceC76603fc interfaceC76603fc : c3m7.A02) {
            Class clsAYO = interfaceC76603fc.AYO();
            if (clsAYO.isInstance(view)) {
                Object objCast = clsAYO.cast(view);
                C24750yX.A0C(objCast);
                interfaceC76603fc.ANs(bundleA0G, objCast);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i3 = i + 1;
            int childCount = viewGroup.getChildCount();
            ArrayList<? extends Parcelable> arrayListA00 = AbstractC29301Ir.A00(childCount);
            int i4 = 0;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = viewGroup.getChildAt(i5);
                C24750yX.A0F(childAt);
                Bundle bundleA00 = A00(childAt, c3m7, i3);
                arrayListA00.add(bundleA00);
                if (bundleA00.containsKey("max_child_depth") && (i2 = bundleA00.getInt("max_child_depth")) > i4) {
                    i4 = i2;
                }
            }
            bundleA0G.putInt("max_child_depth", childCount != 0 ? i4 + 1 : 0);
            bundleA0G.putParcelableArrayList("children", arrayListA00);
        }
        return bundleA0G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.4xM] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.36t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.4Rn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.4Rn] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.2L6] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1kx] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.3i9] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.2L6, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2L6 A01(Bundle bundle, C3M7 c3m7) {
        String string;
        ?? A01;
        C110555Gj c110555Gj;
        C47P c47p = c3m7.A01;
        ?? A0H = c47p.A0H();
        Iterator<String> it = bundle.keySet().iterator();
        AbstractC38141kx abstractC38141kx = null;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Object obj = bundle.get(strA0h);
            if (obj == null) {
                string = StrictModeDI.empty;
            } else if (obj instanceof String) {
                string = (String) obj;
            } else if (obj instanceof Integer) {
                A0H.A0j((Integer) obj, strA0h);
            } else {
                if (obj instanceof Bundle) {
                    A01 = A01((Bundle) obj, c3m7);
                } else if (obj instanceof Long) {
                    A0H.A0k((Long) obj, strA0h);
                } else if (obj instanceof Boolean) {
                    A0H.A0p(strA0h, (Boolean) obj);
                } else if (obj instanceof Float) {
                    A0H.A0q(strA0h, (Float) obj);
                } else if (obj instanceof Double) {
                    Number number = (Number) obj;
                    c110555Gj = number != null ? new C110555Gj(number.doubleValue()) : C105504xM.A00;
                    A0H._children.put(strA0h, c110555Gj);
                } else if (obj instanceof Short) {
                    Number number2 = (Number) obj;
                    if (number2 != null) {
                        short sShortValue = number2.shortValue();
                        ?? c36t = new C36t();
                        c36t._value = sShortValue;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c110555Gj = c36t;
                    }
                    A0H._children.put(strA0h, c110555Gj);
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    if (bArr != null) {
                        if (bArr.length == 0) {
                            c110555Gj = C4Rn.A00;
                        } else {
                            ?? c4Rn = new C4Rn();
                            c4Rn._data = bArr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c110555Gj = c4Rn;
                        }
                    }
                    A0H._children.put(strA0h, c110555Gj);
                } else if (obj instanceof ArrayList) {
                    A01 = new C77173i9(c47p._deserializationConfig._nodeFactory);
                    Iterator itA0z = C18N.A0z((AbstractCollection) obj);
                    while (itA0z.hasNext()) {
                        Object next = itA0z.next();
                        if (next instanceof Bundle) {
                            A01.A0h(A01((Bundle) next, c3m7));
                        } else {
                            A01.A0i(next.toString());
                        }
                    }
                    if ("children".equals(strA0h)) {
                        abstractC38141kx = A01;
                    }
                } else {
                    string = obj.toString();
                }
                A0H.A0i(A01, strA0h);
            }
            A0H.A0r(strA0h, string);
        }
        if (abstractC38141kx != null) {
            A0H.A0i(abstractC38141kx, "children");
        }
        C24750yX.A0F(A0H);
        return A0H;
    }
}

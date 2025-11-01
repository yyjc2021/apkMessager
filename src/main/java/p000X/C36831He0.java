package p000X;

import android.content.Context;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.He0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36831He0 implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        C36585HZv c36585HZv = (C36585HZv) obj;
        List list = (List) obj2;
        C18P.A1I(c36585HZv, list);
        c36585HZv.post(new RunnableC36834He3(c36585HZv, list));
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        C24750yX.A0I(obj, obj2);
        return !obj.equals(obj2);
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        C36852HeN c36852HeN;
        Object parent = (C36585HZv) obj;
        C18P.A1I(parent, obj2);
        while ((parent instanceof ViewGroup) && !(parent instanceof C36783HdD)) {
            TouchDelegate touchDelegate = ((View) parent).getTouchDelegate();
            if ((touchDelegate instanceof C36852HeN) && (c36852HeN = (C36852HeN) touchDelegate) != null) {
                List list = c36852HeN.A00;
                if (AbstractC11850Vz.A08(list, new L9C(obj2, 16))) {
                    C0VB.A02(list, new C36851HeM((Function2) C36885Heu.A00, 0));
                }
                if (c36852HeN.A00.isEmpty()) {
                    ((View) parent).setTouchDelegate(null);
                }
            }
            parent = ((View) parent).getParent();
        }
    }
}

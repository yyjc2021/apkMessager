package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2YD */
/* loaded from: classes2.dex */
public final class C2YD implements InterfaceC90214Iw {
    public C0K4 A00;
    public final Map A01 = new C06A(0);

    @NeverInline
    public C2YD() {
    }

    @NeverInline
    public final void A00(Class cls, Function0 function0) {
        A01(cls, function0);
    }

    public final void A01(Class cls, Function0... function0Arr) {
        Map map = this.A01;
        if (map.get(cls) != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("renderer for ");
            sbA0k.append(cls);
            throw AnonymousClass001.A0Q(" was already registered previously", sbA0k);
        }
        ArrayList arrayList = new ArrayList(function0Arr.length);
        for (Function0 function0 : function0Arr) {
            arrayList.add(AnonymousClass016.A00(C0RG.A01, new C61762r5(function0, 18)));
        }
        map.put(cls, arrayList);
    }

    public final void A02(Function0 function0) {
        C0K4 c0k4 = this.A00;
        if (c0k4 == null) {
            this.A00 = AnonymousClass016.A00(C0RG.A01, new C61762r5(function0, 19));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("fallbackRenderer was already registered with ");
        sb.append(c0k4);
        throw new IllegalStateException(sb.toString());
    }

    @Override // p000X.InterfaceC90214Iw
    public /* bridge */ /* synthetic */ Object ACT() {
        return new InterfaceC90404Ju(this) { // from class: X.2YK
            public final List A00;
            public final Map A01;

            public C2YK(C2YD this) {
                C0K4 c0k4 = this.A00;
                if (c0k4 == null) {
                    throw new IllegalArgumentException("fallbackRenderer not set");
                }
                List listSingletonList = Collections.singletonList(c0k4);
                C24750yX.A0C(listSingletonList);
                this.A00 = listSingletonList;
                Map map = this.A01;
                LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), AbstractC12100Xa.A0e(this.A00, (Collection) entry.getValue()));
                }
                this.A01 = linkedHashMap;
            }

            @Override // p000X.InterfaceC90404Ju
            public Iterator AWS(Object obj) {
                Iterable iterable = (Iterable) this.A01.get(obj.getClass());
                if (iterable == null) {
                    iterable = this.A00;
                }
                if (iterable == null) {
                    C24750yX.A0K(iterable, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Lazy<com.facebook.xapp.messaging.renderer.interfaces.ModelRenderer<ConcreteModel of com.facebook.xapp.messaging.renderer.config.ModelClassRenderMap.get>?>>");
                    throw C0RU.createAndThrow();
                }
                return C09O.A08(C2YS.A00, AbstractC12100Xa.A0H(iterable)).iterator();
            }
        };
    }
}

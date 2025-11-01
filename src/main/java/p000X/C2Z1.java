package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2Z1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Z1 implements InterfaceC90214Iw {
    public C0K4 A00;
    public final Map A01 = new LinkedHashMap();

    @NeverInline
    public C2Z1() {
    }

    public final void A00(Class cls, Function0 function0) {
        C24750yX.A0G(cls, 0);
        Map map = this.A01;
        if (map.get(cls) == null) {
            map.put(cls, AnonymousClass016.A00(C0RG.A01, new C61762r5(function0, 20)));
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("renderer for ");
        sbA0k.append(cls);
        throw AnonymousClass001.A0Q(" was already registered previously", sbA0k);
    }

    @Override // p000X.InterfaceC90214Iw
    public /* bridge */ /* synthetic */ Object ACT() {
        return new InterfaceC90404Ju(this) { // from class: X.2ZC
            public final Map A00;
            public final C0K4 A01;

            {
                C0K4 c0k4 = this.A00;
                if (c0k4 == null) {
                    throw AnonymousClass001.A0L("fallbackRenderer not set");
                }
                this.A01 = c0k4;
                this.A00 = new LinkedHashMap(this.A01);
            }

            @Override // p000X.InterfaceC90404Ju
            public Iterator AWS(Object obj) {
                Object value;
                Map map = this.A00;
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    if (((Class) entry.getKey()).isInstance(obj) && (value = entry.getValue()) != null) {
                        arrayList.add(value);
                    }
                }
                return C09O.A08(C2ZD.A00, AbstractC12100Xa.A0H(AbstractC12100Xa.A0f(this.A01, arrayList))).iterator();
            }
        };
    }
}

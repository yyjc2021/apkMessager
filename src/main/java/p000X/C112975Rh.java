package p000X;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "Use either ModelClassRenderMap or ModelInstanceOfRenderMap instead")
/* renamed from: X.5Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112975Rh implements InterfaceC90404Ju {
    public final List A00;
    public final Map A01;

    public C112975Rh(C112955Rf c112955Rf) {
        C2YB c2yb = c112955Rf.A00;
        if (c2yb == null) {
            throw AnonymousClass001.A0L(C18M.A00(1278));
        }
        List listSingletonList = Collections.singletonList(c2yb);
        C24750yX.A0C(listSingletonList);
        this.A00 = listSingletonList;
        Map map = c112955Rf.A01;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), AbstractC12100Xa.A0e(this.A00, (Collection) entry.getValue()));
        }
        this.A01 = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // p000X.InterfaceC90404Ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Iterator AWS(Object obj) {
        Object next;
        List list;
        Iterator it = this.A01.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Class) ((Map.Entry) next).getKey()).isInstance(obj)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            list = this.A00;
        } else {
            Object value = entry.getValue();
            if (value == null) {
                C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.xapp.messaging.renderer.interfaces.ModelRenderer<ConcreteModel of com.facebook.xapp.messaging.renderer.config.ModelInstanceOfEagerRenderMap.get>>");
                throw C0RU.createAndThrow();
            }
            list = (List) value;
            if (list == null) {
            }
        }
        return list.iterator();
    }
}

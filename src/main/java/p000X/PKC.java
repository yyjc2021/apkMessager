package p000X;

import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PKC extends AbstractC38401lN {
    public HashMap A00;

    @Override // p000X.AbstractC38401lN
    public AbstractC38401lN A00(Annotation annotation) {
        this.A00.put(annotation.annotationType(), annotation);
        return this;
    }

    @Override // p000X.AbstractC38401lN
    public C57T A01() {
        C57T c57t = new C57T();
        Iterator itA11 = AnonymousClass001.A11(this.A00);
        while (itA11.hasNext()) {
            Annotation annotation = (Annotation) itA11.next();
            HashMap mapA0w = c57t.A00;
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
                c57t.A00 = mapA0w;
            }
            Annotation annotation2 = (Annotation) mapA0w.put(annotation.annotationType(), annotation);
            if (annotation2 != null) {
                annotation2.equals(annotation);
            }
        }
        return c57t;
    }

    @Override // p000X.AbstractC38401lN
    public C4EZ A02() {
        HashMap map = this.A00;
        if (map.size() != 2) {
            C57T c57t = new C57T();
            c57t.A00 = map;
            return c57t;
        }
        Iterator itA10 = AnonymousClass001.A10(map);
        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
        Map.Entry entryA132 = AnonymousClass001.A13(itA10);
        Class cls = (Class) entryA13.getKey();
        Annotation annotation = (Annotation) entryA13.getValue();
        Class cls2 = (Class) entryA132.getKey();
        Annotation annotation2 = (Annotation) entryA132.getValue();
        RDK rdk = new RDK();
        rdk._type1 = cls;
        rdk._value1 = annotation;
        rdk._type2 = cls2;
        rdk._value2 = annotation2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rdk;
    }

    @Override // p000X.AbstractC38401lN
    public boolean A03(Annotation annotation) {
        return this.A00.containsKey(annotation.annotationType());
    }
}

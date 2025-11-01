package p000X;

import java.lang.annotation.Annotation;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PKD extends AbstractC38401lN {
    public Class A00;
    public Annotation A01;

    @Override // p000X.AbstractC38401lN
    public AbstractC38401lN A00(Annotation annotation) {
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        Class<? extends Annotation> cls = this.A00;
        if (cls == clsAnnotationType) {
            this.A01 = annotation;
            return this;
        }
        Object obj = super.A00;
        Annotation annotation2 = this.A01;
        PKC pkc = new PKC(obj);
        HashMap mapA0w = AnonymousClass001.A0w();
        pkc.A00 = mapA0w;
        mapA0w.put(cls, annotation2);
        mapA0w.put(clsAnnotationType, annotation);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pkc;
    }

    @Override // p000X.AbstractC38401lN
    public C57T A01() {
        Class cls = this.A00;
        Annotation annotation = this.A01;
        HashMap map = new HashMap(4);
        map.put(cls, annotation);
        C57T c57t = new C57T();
        c57t.A00 = map;
        return c57t;
    }

    @Override // p000X.AbstractC38401lN
    public C4EZ A02() {
        Class cls = this.A00;
        Annotation annotation = this.A01;
        RDJ rdj = new RDJ();
        rdj._type = cls;
        rdj._value = annotation;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rdj;
    }

    @Override // p000X.AbstractC38401lN
    public boolean A03(Annotation annotation) {
        return annotation.annotationType() == this.A00;
    }
}

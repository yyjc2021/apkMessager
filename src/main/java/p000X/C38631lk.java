package p000X;

import com.fasterxml.jackson.annotation.JsonRootName;
import java.io.Serializable;

/* renamed from: X.1lk */
/* loaded from: classes2.dex */
public final class C38631lk implements Serializable {
    public static final long serialVersionUID = 1;
    public transient C38031km A00 = new C38031km(20, 200);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C38981mM A00(AbstractC63372to abstractC63372to, Class cls) {
        RKO rko = new RKO(cls);
        ConcurrentMapC38041kn concurrentMapC38041kn = this.A00.A00;
        C38981mM c38981mMA00 = (C38981mM) concurrentMapC38041kn.get(rko);
        if (c38981mMA00 == null) {
            C38421lP c38421lPA05 = abstractC63372to.A05(abstractC63372to._base._typeFactory.A0A(cls));
            AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
            C38381lL c38381lL = c38421lPA05.A07;
            if (abstractC72713VxA02 instanceof C38001kZ) {
                JsonRootName jsonRootName = (JsonRootName) c38381lL.A07(JsonRootName.class);
                if (jsonRootName == null) {
                    c38981mMA00 = C38981mM.A00(cls.getSimpleName());
                    concurrentMapC38041kn.put(rko, c38981mMA00);
                } else {
                    String strNamespace = jsonRootName.namespace();
                    c38981mMA00 = C38981mM.A01(jsonRootName.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
                    if (!(!c38981mMA00._simpleName.isEmpty())) {
                    }
                    concurrentMapC38041kn.put(rko, c38981mMA00);
                }
            }
        }
        return c38981mMA00;
    }

    public Object readResolve() {
        return new C38631lk();
    }
}

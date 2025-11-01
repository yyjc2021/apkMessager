package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E1E extends C0RQ implements Function1 {
    public static final E1E A00 = new E1E();

    public E1E() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[PHI: r6
      0x0023: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:9:0x0021, B:7:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f A[PHI: r6
      0x005f: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:9:0x0021, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA0t;
        ArrayList arrayListA0t;
        HT4 ht4A0J;
        HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C23740BJx.class, -148042565, 692110035)) == null || (strA0t = ht4A0J.A0t(1060506683)) == null) {
            strA0t = "";
            if (ht4 != null) {
                HT4 ht4A0J2 = C18N.A0J(ht4, C23740BJx.class, -148042565, 692110035);
                if (ht4A0J2 != null) {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J2, C23739BJw.class, 100526016, -762115105);
                    arrayListA0t = AnonymousClass177.A1R(immutableListA0x);
                    Iterator<E> it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        arrayListA0t.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(it), C23741BJy.class, 237144788, -974634807));
                    }
                } else {
                    arrayListA0t = AnonymousClass001.A0t();
                }
            }
        }
        return C18N.A17(strA0t, arrayListA0t);
    }
}

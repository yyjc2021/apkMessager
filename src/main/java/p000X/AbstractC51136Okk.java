package p000X;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Okk */
/* loaded from: classes10.dex */
public abstract class AbstractC51136Okk {
    public static final C51139Okn A00(String str, Function1 function1) {
        if (AbstractC18130li.A0Q(str)) {
            throw AnonymousClass001.A0L("Blank serial names are prohibited");
        }
        C51137Okl c51137Okl = new C51137Okl(str);
        function1.invoke(c51137Okl);
        return new C51139Okn(str, C17700kr.A00, c51137Okl, C5IL.A00, c51137Okl.A03.size());
    }

    public static final C51139Okn A01(String str, Function1 function1, AbstractC52807Ptj abstractC52807Ptj) {
        C24750yX.A0G(str, 0);
        if (AbstractC18130li.A0Q(str)) {
            throw AnonymousClass001.A0L("Blank serial names are prohibited");
        }
        if (abstractC52807Ptj.equals(C5IL.A00)) {
            throw AnonymousClass001.A0L("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C51137Okl c51137Okl = new C51137Okl(str);
        function1.invoke(c51137Okl);
        return new C51139Okn(str, C17700kr.A00, c51137Okl, abstractC52807Ptj, c51137Okl.A03.size());
    }

    public static final C5IX A02(String str, AbstractC55417RhX abstractC55417RhX) {
        if (AbstractC18130li.A0Q(str)) {
            throw AnonymousClass001.A0L("Blank serial names are prohibited");
        }
        Iterator itA0u = C18O.A0u(QCW.A00);
        while (itA0u.hasNext()) {
            C47R c47r = (C47R) itA0u.next();
            if (str.equals(c47r.getDescriptor().BD6())) {
                Class<?> cls = c47r.getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                throw AnonymousClass001.A0L(AbstractC18280lx.A0m(AbstractC10760Rg.A12("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ", AbstractC069208n.A01(cls), ".\n                Please refer to SerialDescriptor documentation for additional information.\n            ")));
            }
        }
        return new C5IX(str, abstractC55417RhX);
    }
}

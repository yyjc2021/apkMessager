package p000X;

import com.facebook.common.memory.leaklistener.core.KeyedWeakReference;
import java.lang.ref.Reference;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.5i7 */
/* loaded from: classes4.dex */
public final class C118545i7 implements C4Z8 {
    public static final Random A02 = new Random();
    public int A00;
    public String A01;

    public static void A00(C118545i7 c118545i7, String str, String str2, Map map, boolean z) {
        C205479ov c205479ov;
        if (C80473oP.A0a != null) {
            C80473oP c80473oPA00 = C80473oP.A00();
            synchronized (c80473oPA00) {
                InterfaceC12750aj interfaceC12750aj = c80473oPA00.A0L;
                if (c80473oPA00.A05 == null) {
                    AbstractC11170Te.A02("MemoryManager.getMemoryInstanceEventFactory", 1469400571);
                    c80473oPA00.A05 = (C205479ov) interfaceC12750aj.get();
                    AbstractC11170Te.A00(239582583);
                }
                c205479ov = c80473oPA00.A05;
            }
            if (c205479ov != null) {
                InterfaceC12540aG interfaceC12540aGA0J = AbstractC93734aB.A0J(c205479ov.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA0c = map.get("endpoint") != null ? AnonymousClass001.A0c("endpoint", map) : "";
                String str3 = c118545i7.A01;
                Boolean boolValueOf = Boolean.valueOf(z);
                C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0J, C18M.A00(932));
                if (c62112rgA0A.isSampled()) {
                    if (str == null) {
                        str = "";
                    }
                    c62112rgA0A.A7f("class_name", str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    c62112rgA0A.A7f("surface_type", str2);
                    if (str3 == null) {
                        str3 = "";
                    }
                    c62112rgA0A.A7f("asl_session_id", str3);
                    c62112rgA0A.A7f("endpoint", strA0c != null ? strA0c : "");
                    c62112rgA0A.A5N("is_leak", boolValueOf);
                    c62112rgA0A.Beo();
                }
            }
        }
    }

    @Override // p000X.C4Z8
    public void CBV(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            Object obj = reference.get();
            if (obj != null) {
                if (A02.nextInt(this.A00) == 0) {
                    Map mapEmptyMap = Collections.emptyMap();
                    String strA0Y = AnonymousClass001.A0Y(obj);
                    if (reference instanceof KeyedWeakReference) {
                        mapEmptyMap = Collections.unmodifiableMap(((KeyedWeakReference) reference).mMetadata);
                    }
                    A00(this, strA0Y, null, mapEmptyMap, true);
                }
            }
        }
    }

    @Override // p000X.C4Z8
    public boolean isEnabled() {
        C80473oP.A00().A06();
        return false;
    }
}

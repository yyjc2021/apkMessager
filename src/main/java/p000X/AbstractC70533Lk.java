package p000X;

import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70533Lk {
    public AbstractC70533Lk() {
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static C72443Uk A00(AbstractC38111ku abstractC38111ku, int i) {
        AbstractC38111ku abstractC38111kuA0K = abstractC38111ku.A0K(Map.class);
        C72443Uk c72443Uk = new C72443Uk();
        c72443Uk.A01 = abstractC38111kuA0K;
        c72443Uk.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72443Uk;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ce, code lost:
    
        if (r0.contains("List") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f0, code lost:
    
        if (r1.contains("Set") != false) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static StdDelegatingDeserializer A01(AbstractC38111ku abstractC38111ku) {
        String strSubstring;
        Class cls;
        String strSubstring2;
        String strSubstring3;
        String strSubstring4;
        String name = abstractC38111ku._class.getName();
        if (name.startsWith("java.util.")) {
            String strSubstring5 = name.startsWith("java.util.Collections$") ? name.substring(22) : null;
            int i = 4;
            if (strSubstring5 != null) {
                if (!strSubstring5.startsWith("Unmodifiable") || (strSubstring4 = strSubstring5.substring(12)) == null) {
                    if (!strSubstring5.startsWith("Singleton") || (strSubstring3 = strSubstring5.substring(9)) == null) {
                        if (strSubstring5.startsWith("Synchronized") && (strSubstring2 = strSubstring5.substring(12)) != null) {
                            if (strSubstring2.endsWith("Set")) {
                                i = 7;
                                cls = Set.class;
                            } else if (strSubstring2.endsWith("List")) {
                                i = 9;
                                cls = List.class;
                            } else if (strSubstring2.endsWith("Collection")) {
                                i = 8;
                                cls = Collection.class;
                            }
                        }
                    } else if (strSubstring3.endsWith("Set")) {
                        i = 1;
                        cls = Set.class;
                    } else if (strSubstring3.endsWith("List")) {
                        i = 2;
                        cls = List.class;
                    }
                } else if (strSubstring4.endsWith("Set")) {
                    cls = Set.class;
                } else if (strSubstring4.endsWith("List")) {
                    i = 5;
                    cls = List.class;
                }
            } else if (!name.startsWith("java.util.Arrays$") || (r0 = name.substring(17)) == null) {
                if (name.startsWith("java.util.ImmutableCollections$") && (strSubstring = name.substring(31)) != null) {
                    if (!strSubstring.contains("List")) {
                    }
                    cls = List.class;
                    i = 11;
                }
            }
            AbstractC38111ku abstractC38111kuA0K = abstractC38111ku.A0K(cls);
            C72443Uk c72443Uk = new C72443Uk();
            c72443Uk.A01 = abstractC38111kuA0K;
            c72443Uk.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            StdDelegatingDeserializer stdDelegatingDeserializer = new StdDelegatingDeserializer(Object.class);
            stdDelegatingDeserializer._converter = c72443Uk;
            stdDelegatingDeserializer._delegateType = null;
            stdDelegatingDeserializer._delegateDeserializer = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return stdDelegatingDeserializer;
        }
        return null;
    }
}

package p000X;

import com.facebook.nativeutil.NativeList;
import com.facebook.nativeutil.NativeMap;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;

/* renamed from: X.3y5 */
/* loaded from: classes3.dex */
public abstract class AbstractC85263y5 {
    public static Object A00(Object obj) {
        List listM411of;
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Float) || (obj instanceof Byte)) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof Map) {
            return new NativeMap((Map) obj);
        }
        if (obj.getClass().isArray()) {
            NativeList nativeList = NativeList.$redex_init_class;
            listM411of = ImmutableList.m411of(obj);
        } else {
            if (!(obj instanceof List)) {
                return obj;
            }
            listM411of = (List) obj;
        }
        return new NativeList(listM411of);
    }
}

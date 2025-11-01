package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.cachekey.JsonPathValue;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.base.Throwables;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: X.5lD */
/* loaded from: classes4.dex */
public final class C120005lD {
    public final C0M4 A00 = C271818c.A00(98421);

    public String A00(GraphQlQueryParamSet graphQlQueryParamSet, C84783ws c84783ws, Collection collection) {
        String string;
        try {
            C120135lR c120135lR = new C120135lR();
            for (Map.Entry entry : graphQlQueryParamSet.A00.A04().entrySet()) {
                if (collection.contains(entry.getKey())) {
                    collection.contains(entry.getKey());
                } else {
                    c120135lR.A00(entry.getKey());
                    Object value = entry.getValue();
                    if (!(value instanceof List)) {
                        if (value instanceof Array) {
                            c120135lR.A00 = (c120135lR.A00 * 31) + Arrays.deepHashCode((Object[]) value);
                        } else if (!(value instanceof String) && !(value instanceof Number)) {
                            if (value instanceof JsonPathValue) {
                                string = value.toString();
                            } else if (!(value instanceof Boolean) && !(value instanceof Enum) && ((value instanceof GraphQlCallInput) || (value instanceof C4L4))) {
                                string = ((C47P) this.A00.get()).A0T(value);
                            }
                            c120135lR.A00(string);
                        }
                    }
                    c120135lR.A00(value);
                }
            }
            String string2 = Integer.toString(c120135lR.hashCode());
            StringBuilder sb = new StringBuilder(110);
            sb.append(c84783ws.A08);
            sb.append(':');
            sb.append(c84783ws.A01());
            sb.append(':');
            sb.append(AbstractC272018e.A05(98392).toString());
            if (string2 != null) {
                sb.append(':');
                sb.append(string2);
            }
            return sb.toString();
        } catch (AbstractC79203mA e) {
            Throwables.propagate(e);
            throw C0RU.createAndThrow();
        }
    }
}

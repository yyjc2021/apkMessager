package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.FjL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33064FjL {
    public static final ImmutableList A00(List list) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builder.add((Object) Integer.valueOf(C0DG.A02(AbstractC22356AkH.A0v(it.next()))));
        }
        return C1C4.A01(builder);
    }
}

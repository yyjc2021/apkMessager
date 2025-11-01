package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.6S7, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6S7 {
    public static final ImmutableList A00(Iterable iterable) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str = ((C5W0) it.next()).A06;
            C24750yX.A0C(str);
            builder.add((Object) str);
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}

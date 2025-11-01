package p000X;

import com.facebook.fbtrace.FbTraceNode;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes7.dex */
public final class GGP {
    public static ImmutableList A00(FbTraceNode fbTraceNode, InterfaceC36359HPk interfaceC36359HPk, List list, long j) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int iIntValue = 0;
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            long j2 = i + j + iIntValue;
            if (interfaceC36359HPk.BWR(obj) && interfaceC36359HPk.B2g(obj) != null && interfaceC36359HPk.B2g(obj).intValue() >= 2) {
                iIntValue += interfaceC36359HPk.B2g(obj).intValue() - 1;
            }
            builder.add((Object) new C34199GCc(fbTraceNode, obj, j2));
        }
        return builder.build();
    }
}

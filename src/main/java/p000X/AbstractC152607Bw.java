package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.7Bw */
/* loaded from: classes4.dex */
public abstract class AbstractC152607Bw {
    public static boolean A00(ImmutableList immutableList, ImmutableList immutableList2) {
        if ((immutableList != null ? immutableList.size() : 0) != (immutableList2 != null ? immutableList2.size() : 0)) {
            return false;
        }
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            InterfaceC162277iT interfaceC162277iT = (InterfaceC162277iT) immutableList.get(i);
            InterfaceC162277iT interfaceC162277iT2 = (InterfaceC162277iT) immutableList2.get(i);
            if (interfaceC162277iT != interfaceC162277iT2 && (interfaceC162277iT == null || interfaceC162277iT2 == null || !interfaceC162277iT.Bam(interfaceC162277iT2))) {
                return false;
            }
        }
        return true;
    }
}

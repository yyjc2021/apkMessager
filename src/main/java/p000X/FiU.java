package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public abstract class FiU {
    public static final boolean A00(ImmutableList immutableList) {
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (C2NN.A03(ECH.A0O(it))) {
                    return true;
                }
            }
        }
        return false;
    }
}

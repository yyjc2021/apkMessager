package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Fps, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33453Fps {
    public static final boolean A00(C6GL c6gl, InterfaceC22304AjR interfaceC22304AjR) {
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        if ((interfaceC22304AjR != null ? interfaceC22304AjR.BG0() : null) != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (immutableListBGY = c118265hNBG0.BGY()) != null && (!(immutableListBGY instanceof Collection) || !immutableListBGY.isEmpty())) {
            Iterator<E> it = immutableListBGY.iterator();
            while (it.hasNext()) {
                if (c6gl == it.next()) {
                    return true;
                }
            }
        }
        return false;
    }
}

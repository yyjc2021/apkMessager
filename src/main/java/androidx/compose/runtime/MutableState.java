package androidx.compose.runtime;

import androidx.compose.foundation.lazy.LazyListState;
import p000X.C58709TbL;
import p000X.InterfaceC60054U5o;
import p000X.U7V;

/* loaded from: classes11.dex */
public interface MutableState extends U7V {
    static C58709TbL A00(LazyListState lazyListState) {
        return (C58709TbL) ((InterfaceC60054U5o) lazyListState.A0I.getValue());
    }

    static void A01(MutableState mutableState, boolean z) {
        mutableState.D60(Boolean.valueOf(z));
    }

    static boolean A02(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    void D60(Object obj);

    @Override // p000X.U7V
    Object getValue();
}

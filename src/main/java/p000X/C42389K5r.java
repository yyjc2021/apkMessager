package p000X;

import android.os.Bundle;
import android.view.ViewGroup;

/* renamed from: X.K5r, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42389K5r implements InterfaceC76603fc {
    @Override // p000X.InterfaceC76603fc
    public /* bridge */ /* synthetic */ void ANs(Bundle bundle, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C24750yX.A0I(viewGroup, bundle);
        bundle.putInt("immediate_child_count", viewGroup.getChildCount());
    }

    @Override // p000X.InterfaceC76603fc
    public Class AYO() {
        return ViewGroup.class;
    }
}

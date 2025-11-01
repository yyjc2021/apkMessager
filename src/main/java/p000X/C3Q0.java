package p000X;

import android.graphics.Rect;
import android.os.Bundle;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* renamed from: X.3Q0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Q0 implements InterfaceC76603fc {
    @Override // p000X.InterfaceC76603fc
    public /* bridge */ /* synthetic */ void ANs(Bundle bundle, Object obj) {
        LithoView lithoView = (LithoView) obj;
        Rect rect = ((BaseMountingView) lithoView).A0G;
        bundle.putString("previous_mount_bounds", StringFormatUtil.formatStrLocaleSafe("[l:%d t:%d, r:%d b:%d]", Integer.valueOf(rect.left), Integer.valueOf(rect.top), Integer.valueOf(rect.right), Integer.valueOf(rect.bottom)));
        ComponentTree componentTree = lithoView.A00;
        bundle.putBoolean("has_component_tree", AnonymousClass001.A1S(componentTree));
        if (componentTree != null) {
            C20H c20hBLf = componentTree.BLf();
            bundle.putBoolean("component_tree_has_mounted", c20hBLf == null ? false : c20hBLf.A05.A00);
            String strA0G = componentTree.A0G();
            if (strA0G != null) {
                bundle.putString("component_root_name", strA0G);
            }
        }
    }

    @Override // p000X.InterfaceC76603fc
    public Class AYO() {
        return LithoView.class;
    }
}

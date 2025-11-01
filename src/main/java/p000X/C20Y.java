package p000X;

import com.facebook.litho.BaseMountingView;
import com.facebook.rendercore.RenderTreeNode;
import java.util.ArrayList;

/* renamed from: X.20Y, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20Y extends C4BG implements InterfaceC875745u {
    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ Object A0A() {
        return null;
    }

    @Override // p000X.InterfaceC875745u
    public void ABC(RenderTreeNode renderTreeNode, C459220a c459220a) {
    }

    @Override // p000X.InterfaceC875745u
    public void Brm(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void Bs8(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void CFz(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void Cbx(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void Cc4(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
        if (!(obj instanceof InterfaceC75713dV)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ((InterfaceC75713dV) obj).Bmw(arrayList);
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            Object obj2 = arrayList.get(size);
            C24750yX.A0C(obj2);
            ((BaseMountingView) obj2).A0m();
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    @Override // p000X.InterfaceC875745u
    public boolean D97() {
        return false;
    }
}

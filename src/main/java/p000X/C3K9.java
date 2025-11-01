package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.3K9, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3K9 {
    public static final void A00(C41681s6 c41681s6, C57162hE c57162hE, InterfaceC75723dW interfaceC75723dW) {
        View viewB19;
        LithoView lithoView;
        ComponentTree componentTree;
        C2HB c2hb;
        String simpleName;
        C24750yX.A0H(c41681s6, 0, c57162hE);
        InterfaceC89364Et interfaceC89364Et = c57162hE.A00;
        if (interfaceC89364Et == null || (viewB19 = interfaceC89364Et.B19()) == null || !(viewB19 instanceof LithoView) || (componentTree = (lithoView = (LithoView) viewB19).A00) == null || (c2hb = componentTree.A06) == null) {
            return;
        }
        AbstractC42311tU.A00();
        Rect rect = (Rect) c2hb.A09.A0K.get(c57162hE);
        if (rect != null) {
            interfaceC75723dW.DAH(lithoView, 0, rect);
            return;
        }
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (simpleName = c1gb.getSimpleName()) == null) {
            simpleName = StrictModeDI.empty;
        }
        Integer num = C0RG.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cannot find a component with handle ");
        sbA0k.append(c57162hE);
        C2Nt.A01(num, "LithoTooltipController:InvalidHandle", C18P.A0n(" to use as anchor.\nComponent: ", simpleName, sbA0k));
    }

    @Deprecated(message = "@see [showTooltipOnHandle(ComponentContext, LithoTooltip, Handle, int, int)]")
    public static final void A01(C41681s6 c41681s6, InterfaceC75723dW interfaceC75723dW, String str) {
        View viewB19;
        LithoView lithoView;
        ComponentTree componentTree;
        C2HB c2hb;
        C20F c20f = c41681s6.A0D;
        if (c20f == null || (viewB19 = c20f.A02.B19()) == null || !(viewB19 instanceof LithoView) || (componentTree = (lithoView = (LithoView) viewB19).A00) == null || (c2hb = componentTree.A06) == null) {
            return;
        }
        if (c41681s6.A02 != null) {
            str = str == null ? c41681s6.A0O() : C29A.getKeyWithSeparator(c41681s6.A0O(), str);
            if (str == null) {
                throw C18N.A0j();
            }
        } else if (str == null) {
            return;
        }
        AbstractC42311tU.A00();
        Map map = c2hb.A09.A0L;
        Rect rect = (Rect) map.get(str);
        if (!map.containsKey(str) || rect == null) {
            C2Nt.A01(C0RG.A01, "LithoTooltipController:InvalidKey", AbstractC10760Rg.A0k("Cannot find a component with key ", str, " to use as anchor."));
        } else {
            interfaceC75723dW.DAH(lithoView, 0, rect);
        }
    }
}

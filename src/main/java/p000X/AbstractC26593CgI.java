package p000X;

import com.facebook.xapp.messaging.contextmenu.event.ContextMenuItemTapEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.CgI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26593CgI {
    public static final ContextMenuItemTapEvent A00(C9ZB c9zb, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        ContextMenuItemTapEvent contextMenuItemTapEvent = new ContextMenuItemTapEvent();
        contextMenuItemTapEvent.A01 = interfaceC164647mX;
        contextMenuItemTapEvent.A00 = c9zb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return contextMenuItemTapEvent;
    }
}

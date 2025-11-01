package p000X;

import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.contextmenu.event.ContextMenuItemTapEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZ4 implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final ThreadKey A02;

    public DZ4(C26801Cjm c26801Cjm) {
        ThreadKey threadKey = c26801Cjm.A00;
        Preconditions.checkNotNull(threadKey);
        this.A02 = threadKey;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(ContextMenuItemTapEvent.class);
        this.A00 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "CommunityMessagingComposerActionLoggerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        String strA00;
        String str;
        if (composerEvent instanceof ContextMenuItemTapEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            ContextMenuItemTapEvent contextMenuItemTapEvent = (ContextMenuItemTapEvent) composerEvent;
            ThreadKey threadKey = this.A02;
            AbstractC93764aE.A13(c137236bs, contextMenuItemTapEvent, threadKey);
            C271918d c271918dA00 = C271918d.A00(83048);
            InterfaceC164647mX interfaceC164647mX = contextMenuItemTapEvent.A01;
            C9IL c9il = (C9IL) interfaceC164647mX.B09(AM5.A00);
            String strValueOf = String.valueOf(c9il != null ? c9il.A01 : null);
            String strValueOf2 = String.valueOf(c9il != null ? c9il.A00 : null);
            String str2 = ((AbstractC187088rA) interfaceC164647mX).A05.A06;
            if (str2 == null) {
                str2 = "";
            }
            int iA03 = AbstractC22359AkK.A03(contextMenuItemTapEvent.A00);
            if (iA03 == 10) {
                strA00 = "pin_button";
                str = "pin_message";
            } else if (iA03 == 11) {
                strA00 = "unpin_button";
                str = "unpin_message";
            } else if (iA03 == 7) {
                strA00 = "reply_button";
                str = "reply_to_message";
            } else if (iA03 == 6) {
                strA00 = AbstractC76793hO.A00(38);
                str = "render_more_actions";
            } else {
                if (iA03 != 8) {
                    return;
                }
                strA00 = AbstractC76793hO.A00(215);
                str = "report_message_to_fb";
            }
            ((C22724AqU) c271918dA00.get()).A03(new CommunityMessagingLoggerModel(null, null, strValueOf, strValueOf2, AbstractC22353AkE.A0x(threadKey), str2, strA00, "long_press_options", str, "thread_view", null, null));
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}

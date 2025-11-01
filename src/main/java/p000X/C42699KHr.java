package p000X;

import android.content.ClipboardManager;
import android.view.Menu;
import android.view.View;
import android.widget.PopupMenu;
import com.facebook.orca.R$style.C01942;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.LongPressTextInputEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.KHr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42699KHr implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C146906tL A02;
    public final EBO A03;

    public C42699KHr(C26950CmE c26950CmE) {
        Boolean boolA0g = C18N.A0g();
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = boolA0g;
        this.A02 = c146906tL;
        EBO ebo = c26950CmE.A00;
        Preconditions.checkNotNull(ebo);
        this.A03 = ebo;
        this.A00 = null;
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 2132017886;
            case 1:
                return 2132017887;
            case 2:
                return 2132017889;
            default:
                return 2132017888;
        }
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{LongPressTextInputEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ChatHeadsTextActionMenuPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        ClipboardManager clipboardManager;
        if (composerEvent instanceof LongPressTextInputEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            LongPressTextInputEvent longPressTextInputEvent = (LongPressTextInputEvent) composerEvent;
            EBO ebo = this.A03;
            C146906tL c146906tL = this.A02;
            C24750yX.A0G(c137236bs, 0);
            AbstractC93764aE.A0j(1, longPressTextInputEvent, ebo, c146906tL);
            if (C24750yX.areEqual(c146906tL.A00, true)) {
                return;
            }
            View view = longPressTextInputEvent.A00;
            PopupMenu popupMenu = new PopupMenu(view.getContext(), view, 8388611, 0, C01942._name_removed__res_0x7f1f0287);
            Menu menu = popupMenu.getMenu();
            C24750yX.A0C(menu);
            if (ebo.getText().length() > 0) {
                Integer num = C0RG.A00;
                menu.add(0, JEM.A00(num), 0, A00(num));
                Integer num2 = C0RG.A01;
                menu.add(0, JEM.A00(num2), 0, A00(num2));
                Integer num3 = C0RG.A0C;
                menu.add(0, JEM.A00(num3), 0, A00(num3));
            }
            Object systemService = c137236bs.A00.getSystemService("clipboard");
            if ((systemService instanceof ClipboardManager) && (clipboardManager = (ClipboardManager) systemService) != null && clipboardManager.hasPrimaryClip()) {
                Integer num4 = C0RG.A0N;
                menu.add(0, JEM.A00(num4), 0, A00(num4));
            }
            popupMenu.setOnDismissListener(new K1U(c146906tL));
            popupMenu.setOnMenuItemClickListener(new K1W(c137236bs, ebo));
            if (popupMenu.getMenu().size() != 0) {
                c146906tL.A00 = true;
                popupMenu.show();
            }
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

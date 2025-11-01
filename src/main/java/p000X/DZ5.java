package p000X;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.TextTabSelectedEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZ5 implements InterfaceC164527mK {
    public C146906tL A00;
    public HashSet A01;
    public boolean A02;

    private void A00() {
        if (this.A02) {
            return;
        }
        C146906tL c146906tL = this.A00;
        C24750yX.A0G(c146906tL, 1);
        c146906tL.A00 = C18N.A0g();
        this.A02 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ActivateEvent.class, TextTabSelectedEvent.class, DeactivateAllEvent.class, ActivateRowSelectorPluginEvent.class, UpdateSoftInput.class});
        this.A01 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MontageViewerSoftInputPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        ComposerEvent updateSoftInput;
        if (composerEvent instanceof UpdateSoftInput) {
            A00();
            UpdateSoftInput updateSoftInput2 = (UpdateSoftInput) composerEvent;
            C70B c70b = (C70B) InterfaceC1518978u.A00(interfaceC1518978u, C70B.class);
            C146906tL c146906tL = this.A00;
            AbstractC93764aE.A0k(1, updateSoftInput2, c70b, c146906tL);
            c146906tL.A00 = C18N.A0g();
            boolean z = c70b.A03;
            boolean z2 = updateSoftInput2.A01;
            if (z != z2) {
                interfaceC1518978u.Cvj(new C70B(updateSoftInput2.A00, c70b.A01, c70b.A02, z2));
                return;
            }
            return;
        }
        if ((composerEvent instanceof DeactivateAllEvent) || (composerEvent instanceof ActivateRowSelectorPluginEvent)) {
            A00();
            return;
        }
        if (composerEvent instanceof ActivateEvent) {
            A00();
            ActivateEvent activateEvent = (ActivateEvent) composerEvent;
            C70B c70b2 = (C70B) InterfaceC1518978u.A00(interfaceC1518978u, C70B.class);
            C146906tL c146906tL2 = this.A00;
            C24750yX.A0G(c137236bs, 0);
            AbstractC93764aE.A0k(1, activateEvent, c70b2, c146906tL2);
            if (C24750yX.areEqual(c146906tL2.A00, true)) {
                return;
            }
            Context context = c137236bs.A00;
            C131596Hk c131596Hk = (C131596Hk) AbstractC93744aC.A0c(context, 1, 67679);
            if (activateEvent.BlA() == c131596Hk.A04) {
                return;
            }
            interfaceC1518978u.Cvj(new C70B(c70b2.A00, c70b2.A01, activateEvent.BlA(), c70b2.A03));
            c146906tL2.A00 = true;
            if (!(activateEvent instanceof ActivateText)) {
                ((InputMethodManager) AbstractC93744aC.A0c(context, 1, 131209)).toggleSoftInput(0, 0);
            }
            updateSoftInput = new UpdateSoftInput(activateEvent.BlA(), c131596Hk.A00);
        } else {
            if (!(composerEvent instanceof TextTabSelectedEvent)) {
                return;
            }
            A00();
            C70B c70b3 = (C70B) InterfaceC1518978u.A00(interfaceC1518978u, C70B.class);
            C24750yX.A0I(c137236bs, c70b3);
            if (c70b3.A02) {
                return;
            } else {
                updateSoftInput = ActivateText.A04;
            }
        }
        AbstractC167517se.A02(c137236bs, updateSoftInput);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}

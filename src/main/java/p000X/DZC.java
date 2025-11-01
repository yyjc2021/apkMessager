package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.SetMessageReplySummaryEvent;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import com.facebook.xapp.messaging.composer.topsheet.event.ClearTopSheetEvent;
import com.facebook.xapp.messaging.composer.topsheet.event.OpenTopSheetEvent;
import com.facebook.xapp.messaging.composer.topsheet.event.SendTopSheetAttachmentEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZC implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final FbUserSession A02;
    public final EBO A03;

    public DZC(C27200CqV c27200CqV) {
        EBO ebo = c27200CqV.A01;
        Preconditions.checkNotNull(ebo);
        this.A03 = ebo;
        FbUserSession fbUserSession = c27200CqV.A00;
        Preconditions.checkNotNull(fbUserSession);
        this.A02 = fbUserSession;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{OpenTopSheetEvent.class, SetMessageReplySummaryEvent.class, ClearTopSheetEvent.class, SendTopSheetAttachmentEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "TopSheetPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        BTM btm;
        String str;
        ComposerEvent composerEvent2;
        if (composerEvent instanceof OpenTopSheetEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            OpenTopSheetEvent openTopSheetEvent = (OpenTopSheetEvent) composerEvent;
            AbstractC93764aE.A13(c137236bs, interfaceC1518978u, openTopSheetEvent);
            BTM btm2 = openTopSheetEvent.A00;
            DX7 dx7 = new DX7();
            dx7.A00 = btm2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC1518978u.Cvj(dx7);
            composerEvent2 = ClearMessageReplySummaryEvent.A03;
        } else {
            if ((composerEvent instanceof ClearTopSheetEvent) || (composerEvent instanceof SetMessageReplySummaryEvent)) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C24750yX.A0G(interfaceC1518978u, 0);
                DX7 dx72 = new DX7();
                dx72.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC1518978u.Cvj(dx72);
                return;
            }
            if (!(composerEvent instanceof SendTopSheetAttachmentEvent)) {
                return;
            }
            if (!this.A01) {
                this.A01 = true;
            }
            DX7 dx73 = (DX7) interfaceC1518978u.AWb(DX7.class);
            FbUserSession fbUserSession = this.A02;
            EBO ebo = this.A03;
            C24750yX.A0G(c137236bs, 0);
            C18O.A1M(fbUserSession, 3, ebo);
            if (dx73 == null || (btm = dx73.A00) == null || (str = btm.A01) == null) {
                return;
            }
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 == null) {
                    return;
                }
                CharSequence text = ebo.getText();
                Integer num = (Integer) btm.A00;
                if (num == null) {
                    num = C0RG.A00;
                }
                AbstractC42681u7.A02(null, null, new C29050DmC(c137236bs, fbUserSession, text, uriA04, AbstractC147366u7.A00(num), null, 17), AbstractC93754aD.A10(), 3);
                AbstractC167517se.A02(c137236bs, ClearTextEvent.A00);
                composerEvent2 = ClearTopSheetEvent.A00;
            } catch (SecurityException | UnsupportedOperationException unused) {
                return;
            }
        }
        AbstractC167517se.A02(c137236bs, composerEvent2);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}

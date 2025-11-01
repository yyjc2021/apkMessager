package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.EditAttachmentEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GallerySelectLoggingEvent;
import com.facebook.xapp.messaging.composer.send.event.OptimisticMessageCreatedEvent;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadClosedEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZE implements InterfaceC164527mK {
    public FbUserSession A00;
    public ThreadKey A01;
    public C146906tL A02;
    public HashSet A03;
    public boolean A04;

    private void A00() {
        if (this.A04) {
            return;
        }
        C146906tL c146906tL = this.A02;
        C24750yX.A0G(c146906tL, 0);
        c146906tL.A00 = AbstractC165607oQ.A1B();
        this.A04 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{OptimisticMessageCreatedEvent.class, OnThreadClosedEvent.class, GallerySelectLoggingEvent.class, EditAttachmentEvent.class});
        this.A03 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotLoggerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws NumberFormatException {
        C2J8 c2j8A10;
        Boolean boolValueOf;
        EnumC77263iL enumC77263iLA00;
        String str;
        if (composerEvent instanceof OptimisticMessageCreatedEvent) {
            A00();
            OptimisticMessageCreatedEvent optimisticMessageCreatedEvent = (OptimisticMessageCreatedEvent) composerEvent;
            FbUserSession fbUserSession = this.A00;
            Object obj = this.A02.A00;
            C18Q.A0W(optimisticMessageCreatedEvent, fbUserSession, obj);
            Object objA01 = C272118f.A01(69237);
            C272118f.A01(68224);
            C32246F7x c32246F7x = (C32246F7x) C1C7.A05(fbUserSession, 66655);
            Iterator it = optimisticMessageCreatedEvent.A01.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                long j = Long.parseLong(strA0h);
                long j2 = j >> 22;
                String strValueOf = String.valueOf((((j & 4194303) + 1) & 4194303) | (j2 << 22));
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c32246F7x.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35650Gwz(new CBU(c32246F7x, interfaceExecutorC879147rARm), c32246F7x, mailboxFutureImplA04, strValueOf, 0), false);
                mailboxFutureImplA04.addResultCallback(new C35650Gwz(obj, objA01, fbUserSession, strA0h, 6));
            }
            return;
        }
        if (composerEvent instanceof OnThreadClosedEvent) {
            A00();
            Set set = (Set) this.A02.A00;
            C24750yX.A0G(set, 0);
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                ((AbstractC89134Dp) it2.next()).DGk();
            }
            set.clear();
            return;
        }
        if (composerEvent instanceof GallerySelectLoggingEvent) {
            A00();
            ThreadKey threadKey = this.A01;
            C24750yX.A0G(threadKey, 1);
            if (!AbstractC22359AkK.A0U().A1T(C18O.A0g(threadKey))) {
                return;
            }
            c2j8A10 = AbstractC165627oS.A10();
            boolValueOf = Boolean.valueOf(threadKey.A15());
            enumC77263iLA00 = C2J9.A00(threadKey);
            str = "select_image_from_gallery";
        } else {
            if (!(composerEvent instanceof EditAttachmentEvent)) {
                return;
            }
            A00();
            ThreadKey threadKey2 = this.A01;
            C24750yX.A0G(threadKey2, 1);
            if (!AbstractC22359AkK.A0U().A1T(C18O.A0g(threadKey2))) {
                return;
            }
            c2j8A10 = AbstractC165627oS.A10();
            boolValueOf = Boolean.valueOf(threadKey2.A15());
            enumC77263iLA00 = C2J9.A00(threadKey2);
            str = "tap_selected_image_to_edit";
        }
        C2J8.A0K(enumC77263iLA00, c2j8A10, boolValueOf, str);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}

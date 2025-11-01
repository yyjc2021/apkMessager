package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.languagedetector.event.ComposerLanguageDetectedEvent;
import com.facebook.messaging.msys.thread.languagedetector.event.ComposerLanguageUpdatedEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.AfterTextChangedEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZM implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C146906tL A03 = new C146906tL();
    public final EBO A04;

    public DZM(FbUserSession fbUserSession, EBO ebo) {
        Preconditions.checkNotNull(ebo);
        this.A04 = ebo;
        Preconditions.checkNotNull(fbUserSession);
        this.A02 = fbUserSession;
        this.A00 = null;
    }

    private void A00() {
        if (this.A01) {
            return;
        }
        FbUserSession fbUserSession = this.A02;
        C24750yX.A0G(fbUserSession, 0);
        CYC cyc = (CYC) C1C7.A02(null, fbUserSession, 83268);
        if (cyc.A00 == null) {
            C22589Ao8.A09(cyc, AbstractC93754aD.A10(), 22);
        }
        this.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{AfterTextChangedEvent.class, ComposerLanguageDetectedEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ComposerLanguageDetectorPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof AfterTextChangedEvent) {
            A00();
            FbUserSession fbUserSession = this.A02;
            EBO ebo = this.A04;
            C146906tL c146906tL = this.A03;
            AbstractC93764aE.A13(c137236bs, fbUserSession, ebo);
            C24750yX.A0G(c146906tL, 3);
            String strA01 = EBO.A01(ebo);
            AbstractC22357AkI.A1V((InterfaceC880948m) c146906tL.A00);
            C22660ApM c22660ApMA00 = C22660ApM.A00(c137236bs, fbUserSession, 43);
            C24750yX.A0G(strA01, 0);
            c146906tL.A00 = AbstractC42681u7.A02(null, null, C29053DmF.A01(c22660ApMA00, fbUserSession, strA01, null, 34), AbstractC93754aD.A10(), 3);
            return;
        }
        if (composerEvent instanceof ComposerLanguageDetectedEvent) {
            A00();
            ComposerLanguageDetectedEvent composerLanguageDetectedEvent = (ComposerLanguageDetectedEvent) composerEvent;
            AnonymousClass711 anonymousClass711 = (AnonymousClass711) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass711.class);
            C24750yX.A0I(composerLanguageDetectedEvent, c137236bs);
            C24750yX.A0G(anonymousClass711, 3);
            String str = anonymousClass711.A00;
            String str2 = composerLanguageDetectedEvent.A00;
            if (C24750yX.areEqual(str, str2)) {
                return;
            }
            interfaceC1518978u.Cvj(new AnonymousClass711(str2));
            AbstractC167517se.A02(c137236bs, ComposerLanguageUpdatedEvent.A00);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotPinThreadEvent;
import com.facebook.xapp.messaging.composer.event.AfterThreadViewInitialRenderEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28388DYz implements InterfaceC164527mK {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public HashSet A03;
    public boolean A04;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{AfterThreadViewInitialRenderEvent.class, AiBotPinThreadEvent.class});
        this.A03 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotPinThreadPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof AiBotPinThreadEvent) {
            if (!this.A04) {
                this.A04 = true;
            }
            Context context = this.A00;
            ThreadKey threadKey = this.A02;
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0W(context, threadKey, fbUserSession);
            C273418w c273418wA0H = AbstractC22354AkF.A0H();
            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66846);
            C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 99300);
            Activity activityA00 = C0A0.A00(context);
            if (activityA00 == null || AbstractC22357AkI.A0Q(c273418wA0H).A0K()) {
                return;
            }
            if (((C34781ei) C272118f.A01(67762)).A1T(AbstractC93744aC.A0n(threadKey))) {
                C273418w c273418w = AbstractC53212Yw.A04;
                if (C18N.A1V(C1DO.A09, C1CO.A08(), 36320193370931263L) && C18N.A1X(C1CO.A08(), 36320193370996800L)) {
                    AbstractC165637oT.A0Z(threadKey, c271918dA0J.get()).A03(new C21185ABp(activityA00, context, c273418wA02, c273418wA0H, threadKey));
                }
            }
        } else {
            if (!(composerEvent instanceof AfterThreadViewInitialRenderEvent)) {
                return;
            }
            if (!this.A04) {
                this.A04 = true;
            }
            FbUserSession fbUserSession2 = this.A01;
            ThreadKey threadKey2 = this.A02;
            AbstractC93764aE.A13(c137236bs, fbUserSession2, threadKey2);
            if (((C45401z8) C272118f.A01(67779)).A0K()) {
                return;
            }
            if (((C34781ei) C272118f.A01(67762)).A1T(AbstractC93744aC.A0n(threadKey2))) {
                C273418w c273418w2 = AbstractC53212Yw.A04;
                if (C18N.A1V(C1DO.A09, C1CO.A08(), 36320193370931263L) && C18N.A1X(C1CO.A08(), 36320193370996800L)) {
                    AbstractC167517se.A02(c137236bs, new AiBotPinThreadEvent());
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A04) {
            return;
        }
        this.A04 = true;
    }
}

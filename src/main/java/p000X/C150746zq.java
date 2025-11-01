package p000X;

import android.app.PendingIntent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150746zq implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final C143036mS A04;
    public final ThreadKey A05;

    /* JADX WARN: Multi-variable type inference failed */
    public C150746zq(C150736zp c150736zp) {
        ThreadKey threadKey = c150736zp.A03;
        ThreadKey threadKey2 = threadKey;
        if (threadKey != null) {
            this.A05 = threadKey;
            C0X0 c0x0 = c150736zp.A00;
            threadKey2 = c0x0;
            if (c0x0 != 0) {
                this.A02 = c0x0;
                C143036mS c143036mS = c150736zp.A02;
                threadKey2 = c143036mS;
                if (c143036mS != 0) {
                    this.A04 = c143036mS;
                    FbUserSession fbUserSession = c150736zp.A01;
                    threadKey2 = fbUserSession;
                    if (fbUserSession != 0) {
                        this.A03 = fbUserSession;
                        this.A00 = null;
                        return;
                    }
                }
            }
        }
        Preconditions.checkNotNull(threadKey2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(AddAiBotCommandsWithNux.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotCommandsPlugin";
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (r8.A01 > 0) goto L20;
     */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws PendingIntent.CanceledException {
        EnumC25928CKa enumC25928CKa;
        if (composerEvent instanceof AddAiBotCommandsWithNux) {
            if (!this.A01) {
                this.A01 = true;
            }
            FbUserSession fbUserSession = this.A03;
            AddAiBotCommandsWithNux addAiBotCommandsWithNux = (AddAiBotCommandsWithNux) composerEvent;
            C0X0 c0x0 = this.A02;
            ThreadKey threadKey = this.A05;
            C143036mS c143036mS = this.A04;
            C70L c70l = (C70L) interfaceC1518978u.AWb(C70L.class);
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0J(1, fbUserSession, addAiBotCommandsWithNux, c0x0, threadKey);
            C18O.A1P(c143036mS, 5, capabilities);
            if (threadKey.A13() || capabilities.A00(183)) {
                if (!threadKey.A16()) {
                    if (!((C1YA) C272118f.A01(67656)).A00() && c70l != null) {
                        C24750yX.A0G(C0RG.A01, 1);
                    }
                    AbstractC167517se.A02(c137236bs, ActivateText.A04);
                    AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                    return;
                }
                C187348rc c187348rc = new C187348rc(5, addAiBotCommandsWithNux, c137236bs, threadKey);
                C2ON c2on = threadKey.A1H() ? C2ON.A0I : C2ON.A0Q;
                C22552AnX c22552AnX = new C22552AnX(13, c0x0, c143036mS, c187348rc, threadKey, c137236bs, c2on);
                boolean zA1X = C18N.A1X(C1CO.A08(), 36324475452675688L);
                C22571Anq c22571Anq = (C22571Anq) AbstractC12100Xa.A0V(addAiBotCommandsWithNux.A01);
                if ((c22571Anq != null ? c22571Anq.A00 : null) == EnumC134246Ry.A04) {
                    if (!zA1X) {
                        enumC25928CKa = EnumC25928CKa.A08;
                        c187348rc.invoke();
                    }
                    c143036mS.A0K(c137236bs.A00, c0x0, c2on, fbUserSession, enumC25928CKa, threadKey, c22552AnX, new C22611AoV(C0Es.A00, 24));
                }
                if (!zA1X) {
                    c22552AnX.invoke();
                    return;
                }
                enumC25928CKa = EnumC25928CKa.A0E;
                c143036mS.A0L(c137236bs.A00, c0x0, c2on, fbUserSession, threadKey, EnumC170477xf.A02, C160487fa.A00, C160497fb.A00, new C22611AoV(c187348rc, 25), false);
                c143036mS.A0K(c137236bs.A00, c0x0, c2on, fbUserSession, enumC25928CKa, threadKey, c22552AnX, new C22611AoV(C0Es.A00, 24));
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

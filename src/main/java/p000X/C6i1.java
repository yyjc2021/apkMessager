package p000X;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.6i1 */
/* loaded from: classes4.dex */
public final class C6i1 extends C4s {
    public Context A00;
    public Bundle A01;
    public FrameLayout A02;
    public Fragment A03;
    public FbUserSession A04;
    public AbstractC90674Kz A05;
    public C273418w A06;
    public C41681s6 A07;
    public LithoView A08;
    public InterfaceC164227ln A09;
    public InterfaceC22212Ahp A0A;
    public C146726t2 A0B;
    public C146716t1 A0C;
    public C142436lS A0D;
    public C142436lS A0E;
    public C6BA A0F;
    public InterfaceC30163EAx A0G;
    public InterfaceC144396ol A0H;
    public InterfaceC30097E8j A0I;
    public InterfaceC30152EAm A0J;
    public EB6 A0K;
    public EBH A0L;
    public InterfaceC164527mK A0M;
    public HeterogeneousMap A0N;
    public MailboxThreadSourceKey A0O;
    public String A0P;
    public InterfaceC12750aj A0Q;
    public C0K4 A0R;
    public boolean A0S;

    @Override // p000X.AbstractC22421AlL
    public InterfaceC164227ln A0F() {
        return this.A09;
    }

    @Override // p000X.AbstractC22421AlL
    public C146726t2 A0G() {
        return this.A0B;
    }

    @Override // p000X.AbstractC22421AlL
    public C146716t1 A0H() {
        return this.A0C;
    }

    @Override // p000X.AbstractC22421AlL
    public C142436lS A0J() {
        return this.A0D;
    }

    @Override // p000X.AbstractC22421AlL
    public InterfaceC30106E8s A0W() {
        AbstractC272018e.A05(147868);
        if (C18N.A1X(C1CO.A05(this.A04), 72340048267317327L)) {
            return (InterfaceC30106E8s) AbstractC272018e.A05(68714);
        }
        return null;
    }

    @Override // p000X.AbstractC22421AlL
    public C147186tn A0Z() {
        return (C147186tn) this.A0R.getValue();
    }

    @Override // p000X.AbstractC22421AlL
    public InterfaceC12750aj A0g() {
        return this.A0Q;
    }

    @Override // p000X.C4s, p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        C24750yX.A0G(c146856tG, 0);
        super.A7H(c146856tG);
        C147226ts c147226tsA0L = A0L();
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0a;
        HeterogeneousMap heterogeneousMap = this.A0N;
        C113775Vj c113775VjA00 = C147226ts.A00(c147226tsA0L);
        InterfaceC164527mK interfaceC164527mK = (InterfaceC164527mK) new C29973E3o(this, 11).invoke(new C149706y9());
        InterfaceC164527mK interfaceC164527mK2 = (InterfaceC164527mK) new C22660ApM(29, c113775VjA00, this).invoke(new C150756zr());
        AbstractC272018e.A05(147868);
        AJt aJt = null;
        if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340048267317327L)) {
            interfaceC164527mK2 = null;
        }
        if (!this.A0S) {
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
            boolean z = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0T : false;
            boolean zA1J = A0D().A1J(fbUserSession, threadKey);
            String str = C7WK.A00;
            Preconditions.checkNotNull(threadKey);
            Boolean boolValueOf = Boolean.valueOf(z);
            Preconditions.checkNotNull(boolValueOf);
            boolean zBooleanValue = boolValueOf.booleanValue();
            Preconditions.checkNotNull(Boolean.valueOf(zA1J));
            aJt = new AJt(fbUserSession, threadKey, null, str, 0, zBooleanValue, zA1J, false);
        }
        Preconditions.checkNotNull(threadKey);
        DZE dze = new DZE();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = hashSetA0x;
        dze.A02 = c146906tL;
        Preconditions.checkNotNull(threadKey);
        dze.A01 = threadKey;
        dze.A00 = fbUserSession;
        dze.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Preconditions.checkNotNull(threadKey);
        String str2 = this.A0P;
        Preconditions.checkNotNull(str2);
        C28384DYv c28384DYv = new C28384DYv();
        Preconditions.checkNotNull(threadKey);
        c28384DYv.A01 = threadKey;
        c28384DYv.A00 = fbUserSession;
        Preconditions.checkNotNull(str2);
        c28384DYv.A02 = str2;
        c28384DYv.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c146856tG.A00(interfaceC164527mK, interfaceC164527mK2, aJt, dze, c28384DYv);
    }
}

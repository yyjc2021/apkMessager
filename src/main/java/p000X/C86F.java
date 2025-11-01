package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.86F */
/* loaded from: classes5.dex */
public final class C86F implements InterfaceC22070Af6 {
    public final Context A00;
    public final LifecycleOwner A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final ThreadKey A04;
    public final ThreadViewColorScheme A05;
    public final InterfaceC875945w A06;
    public final InterfaceC21904AcO A07;
    public final C2YN A08;
    public final MailboxThreadSourceKey A09;
    public final InterfaceC22278Aiy A0A;
    public final InterfaceC22348Ak9 A0B;
    public final C148046vF A0C;
    public final InterfaceC147926v3 A0D;
    public final C40691qE A0E;
    public final C0K4 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;
    public final boolean A0I;

    public C86F(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, ThreadViewColorScheme threadViewColorScheme, InterfaceC875945w interfaceC875945w, InterfaceC21904AcO interfaceC21904AcO, MailboxThreadSourceKey mailboxThreadSourceKey, InterfaceC22278Aiy interfaceC22278Aiy, InterfaceC22348Ak9 interfaceC22348Ak9, InterfaceC147926v3 interfaceC147926v3, C0K4 c0k4, boolean z) {
        C24750yX.A0G(context, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(mailboxThreadSourceKey, 4);
        C24750yX.A0G(fbUserSession, 5);
        C24750yX.A0G(interfaceC22348Ak9, 6);
        C24750yX.A0G(interfaceC22278Aiy, 7);
        C24750yX.A0G(interfaceC147926v3, 8);
        C24750yX.A0G(interfaceC875945w, 10);
        C24750yX.A0G(threadViewColorScheme, 11);
        C24750yX.A0G(c0k4, 12);
        C24750yX.A0G(interfaceC21904AcO, 13);
        this.A01 = lifecycleOwner;
        this.A00 = context;
        this.A04 = threadKey;
        this.A09 = mailboxThreadSourceKey;
        this.A02 = fbUserSession;
        this.A0B = interfaceC22348Ak9;
        this.A0A = interfaceC22278Aiy;
        this.A0D = interfaceC147926v3;
        this.A0I = z;
        this.A06 = interfaceC875945w;
        this.A05 = threadViewColorScheme;
        this.A0H = c0k4;
        this.A07 = interfaceC21904AcO;
        this.A0E = (C40691qE) C272118f.A01(16691);
        this.A0G = new C149536xs(C86G.A00);
        this.A0C = new C148046vF(C17700kr.A00);
        this.A03 = C273518x.A00(67762);
        C3Jk c3Jk = new C3Jk(new C2YD(), C2YE.A00);
        c3Jk.A01(new C186618qK(this, 12));
        this.A08 = c3Jk.A00();
        this.A0F = AnonymousClass016.A00(C0RG.A01, new C186648qN(this, 39));
    }

    @Override // p000X.InterfaceC22070Af6
    public C148046vF Afb() {
        return this.A0C;
    }
}

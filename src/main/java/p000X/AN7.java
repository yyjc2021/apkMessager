package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

@Deprecated(message = "DO NOT COPY THIS APPROACH! See class javadoc")
/* loaded from: classes5.dex */
public final class AN7 implements InterfaceC22152Agc {
    public final InterfaceC875945w A00;
    public final InterfaceC22078AfE A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final MigColorScheme A04;
    public final InterfaceC21903AcN A05;
    public final InterfaceC22290AjA A06;
    public final C1732887d A07;

    @NeverInline
    public AN7(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, InterfaceC875945w interfaceC875945w, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22078AfE interfaceC22078AfE) {
        C18Q.A0J(1, fbUserSession, migColorScheme, interfaceC22290AjA, threadKey);
        AbstractC93754aD.A1M(interfaceC875945w, interfaceC22078AfE);
        this.A02 = fbUserSession;
        this.A04 = migColorScheme;
        this.A06 = interfaceC22290AjA;
        this.A03 = threadKey;
        this.A00 = interfaceC875945w;
        this.A01 = interfaceC22078AfE;
        this.A07 = new C1732887d(threadKey);
        this.A05 = AnonymousClass709.A0h;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A05;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        ?? A0t;
        int i2;
        BTD btd;
        List list2;
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        C24750yX.A0G(list, 4);
        Uri uriA04 = null;
        if (!this.A07.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C113955Wf c113955Wf = (C113955Wf) ((C131016Ek) interfaceC21908AcS).A00;
        OnXmaRendered.A00(this.A00, c113955Wf);
        BTI bti = c113955Wf.A03;
        if (bti == null || (btd = (BTD) bti.A00) == null || (list2 = (List) btd.A01) == null) {
            A0t = C17700kr.A00;
        } else {
            A0t = AnonymousClass001.A0t();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str = ((BTH) it.next()).A02;
                if (str != null) {
                    A0t.add(str);
                }
            }
        }
        int iBIY = this.A06.BIY(C41681s6.A00(c44101wk), c113955Wf);
        String str2 = c113955Wf.A0E;
        C9IR c9ir = (C9IR) c113955Wf.B09(AM4.A00);
        if (c9ir != null) {
            i2 = c9ir.A00;
            String str3 = c9ir.A01;
            if (str3 != null) {
                try {
                    uriA04 = C0C4.A04(str3);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
        } else {
            i2 = 0;
        }
        C22829AsN c22829AsN = new C22829AsN(i, 16, new C130906Du(uriA04, null, null, null, null, "view_legacy_community_sidechat"), this, c113955Wf);
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A04;
        C18O.A1N(str2, 3, A0t);
        C9M6 c9m6 = new C9M6();
        c9m6.A02 = fbUserSession;
        c9m6.A03 = migColorScheme;
        c9m6.A04 = str2;
        c9m6.A01 = iBIY;
        c9m6.A05 = A0t;
        c9m6.A00 = i2;
        c9m6.A06 = c22829AsN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9m6;
    }
}

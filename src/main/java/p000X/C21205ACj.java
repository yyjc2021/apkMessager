package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.aibot.digest.event.LaunchDigestSettingsEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ACj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21205ACj implements InterfaceC30162EAw {
    public final C273418w A00 = C273518x.A00(67762);
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final InterfaceC875945w A03;

    public C21205ACj(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC875945w interfaceC875945w) {
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = interfaceC875945w;
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ Float AMW() {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132026404;
    }

    @Override // p000X.InterfaceC30162EAw
    public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 0);
        if (interfaceC164647mXA0f instanceof C113955Wf) {
            ThreadKey threadKey = this.A02;
            if (threadKey.A13()) {
                C0M4 c0m4 = this.A00.A00;
                if (((C34781ei) c0m4.get()).A1T(C18O.A0g(threadKey)) && C6EI.A09(interfaceC164647mXA0f)) {
                    List list = ((C113955Wf) interfaceC164647mXA0f).A0G;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) ((C186418px) it.next()).A00;
                            if ((interfaceC1519178w instanceof C130906Du) && C24750yX.areEqual(((C130906Du) interfaceC1519178w).A06, "xma_meta_ai_digest_see_summary")) {
                                if (C18N.A1X(C1CO.A09(c0m4), 36326326583450663L)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC30162EAw
    public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
        InterfaceC875945w interfaceC875945w = this.A03;
        ThreadKey threadKey = this.A02;
        LaunchDigestSettingsEvent launchDigestSettingsEvent = new LaunchDigestSettingsEvent();
        launchDigestSettingsEvent.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC875945w.Cjl(launchDigestSettingsEvent);
    }

    @Override // p000X.InterfaceC30162EAw
    public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ boolean D9B() {
        return true;
    }
}

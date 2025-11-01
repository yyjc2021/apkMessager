package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.Gjg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35049Gjg implements EA8 {
    public final /* synthetic */ C35230Gnp A00;
    public final /* synthetic */ InterfaceC883249o A01;

    public C35049Gjg(C35230Gnp c35230Gnp, InterfaceC883249o interfaceC883249o) {
        this.A00 = c35230Gnp;
        this.A01 = interfaceC883249o;
    }

    @Override // p000X.EA8
    public void CIL(ThreadKey threadKey, NavigationTrigger navigationTrigger, Boolean bool, String str, String str2) {
    }

    @Override // p000X.EA8
    public void CIR(ThreadKey threadKey, NavigationTrigger navigationTrigger) {
        C24750yX.A0G(threadKey, 0);
        this.A01.Cg8(C35230Gnp.A00(threadKey, navigationTrigger, null, null));
    }

    @Override // p000X.EA8
    public void CIS(ThreadKey threadKey, NavigationTrigger navigationTrigger, Boolean bool, String str) {
        C24750yX.A0G(str, 2);
        this.A01.Cg8(C35230Gnp.A00(threadKey, navigationTrigger, bool, str));
    }
}

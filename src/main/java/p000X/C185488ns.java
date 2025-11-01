package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.gen.AppModelListener;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.state.gen.State;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C185488ns implements InterfaceC186928qq {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C8NP A02;
    public final CopyOnWriteArraySet A03;
    public final C185498nt A04;
    public volatile AbstractC186988qx A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.8nt, com.facebook.rsys.callmanager.gen.AppModelListener] */
    public C185488ns(FbUserSession fbUserSession, C8NP c8np) {
        C24750yX.A0G(c8np, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = c8np;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(68176);
        this.A03 = new CopyOnWriteArraySet();
        ?? r1 = new AppModelListener() { // from class: X.8nt
            @Override // com.facebook.rsys.callmanager.gen.AppModelListener
            public void onModels(Map map) {
                C24750yX.A0G(map, 0);
                C185488ns c185488ns = this.A00;
                c185488ns.A01.A00.get();
                C176888Pk c176888Pk = new C176888Pk(map);
                c185488ns.A05 = c176888Pk;
                Iterator it = c185488ns.A03.iterator();
                while (it.hasNext()) {
                    ((Ag6) it.next()).CFe(c185488ns, c176888Pk);
                }
            }
        };
        this.A04 = r1;
        CallApi callApi = this.A02.A02;
        (callApi == null ? AZD() : callApi).setAppModelListener(r1);
    }

    @Override // p000X.InterfaceC186928qq
    public void A6P(Ag6 ag6) {
        AbstractC186988qx abstractC186988qx;
        if (!this.A03.add(ag6) || (abstractC186988qx = this.A05) == null) {
            return;
        }
        ag6.CFe(this, abstractC186988qx);
    }

    @Override // p000X.InterfaceC186928qq
    public CallApi AZD() {
        CallApi callApi = this.A02.A02;
        if (callApi != null) {
            return callApi;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC186928qq
    public Object AZE(InterfaceC881448s interfaceC881448s) {
        C8PV c8pv = this.A02.A03;
        if (c8pv != null) {
            return c8pv.A00.A01(interfaceC881448s);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC186928qq
    public AbstractC186988qx AZP() {
        return this.A05;
    }

    @Override // p000X.InterfaceC186928qq
    public C9U2 Aa7() {
        throw new C25040zi("T125813592");
    }

    @Override // p000X.InterfaceC186928qq
    public CallContext AdF() {
        return this.A02.A0J;
    }

    @Override // p000X.InterfaceC186928qq
    public C9U6 Ade() {
        throw new C25040zi("T125813592");
    }

    @Override // p000X.InterfaceC186928qq
    public String Awk() {
        return this.A02.A0M;
    }

    @Override // p000X.InterfaceC186928qq
    public boolean BYC() {
        State stateA00;
        AbstractC186988qx abstractC186988qx = this.A05;
        return (abstractC186988qx == null || (stateA00 = C8QV.A00(abstractC186988qx)) == null || stateA00.callState != 0) ? false : true;
    }

    @Override // p000X.InterfaceC186928qq
    public void Cox(Ag6 ag6) {
        C24750yX.A0G(ag6, 0);
        this.A03.remove(ag6);
    }

    @Override // p000X.InterfaceC186928qq
    public Object Crh(InterfaceC881448s interfaceC881448s) {
        C8PV c8pv = this.A02.A03;
        if (c8pv == null) {
            throw AnonymousClass001.A0O();
        }
        Object objA01 = c8pv.A00.A01(interfaceC881448s);
        if (objA01 != null) {
            return objA01;
        }
        throw AnonymousClass001.A0O();
    }
}

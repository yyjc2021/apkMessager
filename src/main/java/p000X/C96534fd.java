package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: X.4fd */
/* loaded from: classes4.dex */
public final class C96534fd implements C79a, CallerContextable {
    public static final String __redex_internal_original_name = "SingleEntityMessagesSyncInitializationHandler";
    public ListenableFuture A00;
    public C96554fg A01;
    public final BlueServiceOperationFactory A02;
    public final C96544ff A03;
    public final InterfaceC12750aj A04;
    public final InterfaceC12750aj A05;

    public C96534fd() {
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
        C63912uz c63912uz = new C63912uz(this, 2);
        C96544ff c96544ff = (C96544ff) C272118f.A01(49570);
        C63912uz c63912uz2 = new C63912uz(this, 3);
        C96554fg c96554fg = (C96554fg) C272118f.A01(49571);
        this.A02 = blueServiceOperationFactory;
        this.A04 = c63912uz;
        this.A03 = c96544ff;
        this.A01 = c96554fg;
        this.A05 = c63912uz2;
    }

    private C47g A00(Bundle bundle, FbUserSession fbUserSession, EnumC96604fl enumC96604fl, String str) {
        N2G n2g = (N2G) C1C7.A04(fbUserSession, 131905);
        BlueServiceOperationFactory blueServiceOperationFactory = this.A02;
        String strA0k = AbstractC10760Rg.A0k(enumC96604fl.toString(), "-", str);
        CallerContext.A0F(__redex_internal_original_name);
        C1ER c1erA00 = C1EO.A00(bundle, fbUserSession, new CallerContext((ContextChain) null, __redex_internal_original_name, strA0k, (String) null, (String) null), blueServiceOperationFactory, "ensure_sync", -1687796794);
        c1erA00.A0A = true;
        return n2g.A01(c1erA00);
    }

    @Override // p000X.C79a
    public void ARp(FbUserSession fbUserSession, EnumC96604fl enumC96604fl, String str) {
        boolean z;
        EnumC96604fl enumC96604fl2 = EnumC96604fl.NORMAL;
        Bundle bundleA00 = enumC96604fl != enumC96604fl2 ? this.A03.A00(C5RC.REFRESH_CONNECTION) : C18N.A0G();
        bundleA00.putString("trigger", enumC96604fl.toString());
        try {
            if (enumC96604fl != enumC96604fl2) {
                A00(bundleA00, fbUserSession, enumC96604fl, str);
                return;
            }
            C52449PnZ c52449PnZ = (C52449PnZ) C1C7.A04(fbUserSession, 148334);
            synchronized (c52449PnZ.A00) {
                synchronized (c52449PnZ.A00) {
                    try {
                        Iterator it = c52449PnZ.A01.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            if (!((C47g) it.next()).isDone()) {
                                i++;
                            }
                        }
                        z = i < 2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    C47g c47gA00 = A00(bundleA00, fbUserSession, enumC96604fl, str);
                    synchronized (c52449PnZ.A00) {
                        try {
                            c52449PnZ.A01.add(c47gA00);
                        } finally {
                        }
                    }
                    try {
                        c47gA00.addListener(new RTS(c47gA00, c52449PnZ, this), C1E5.A01);
                    } catch (RejectedExecutionException unused) {
                        synchronized (c52449PnZ.A00) {
                            try {
                                c52449PnZ.A01.remove(c47gA00);
                            } finally {
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            C18960nH.A0A(getClass(), "Failed to start BlueService { trigger: %s, bundle: %s }", e, enumC96604fl, bundleA00);
        }
    }

    @Override // p000X.C79a
    public void ARq(FbUserSession fbUserSession, EnumC96604fl enumC96604fl) {
        if (this.A01.A03(GDR.A00(FLP.MESSAGES_QUEUE_TYPE, ((ViewerContext) this.A05.get()).mUserId))) {
            return;
        }
        ARp(fbUserSession, enumC96604fl, "enter_app");
    }

    @Override // p000X.C79a
    public String B9A() {
        return C79a.A00;
    }

    @Override // p000X.C79a
    public ImmutableList BHV() {
        return ImmutableList.m410of();
    }

    @Override // p000X.C79a
    public void Cls(FbUserSession fbUserSession, String str) {
        if (this.A00 == null) {
            Bundle bundleA00 = this.A03.A00(C5RC.REFRESH_CONNECTION);
            N2G n2g = (N2G) C1C7.A04(fbUserSession, 131905);
            BlueServiceOperationFactory blueServiceOperationFactory = this.A02;
            CallerContext.A0F(__redex_internal_original_name);
            C1ER c1erA00 = C1EO.A00(bundleA00, fbUserSession, new CallerContext((ContextChain) null, __redex_internal_original_name, str, (String) null, (String) null), blueServiceOperationFactory, "ensure_sync", -848055754);
            c1erA00.A0A = true;
            C47g c47gA01 = n2g.A01(c1erA00);
            this.A00 = c47gA01;
            c47gA01.addListener(new RunnableC54764RMi(this), C1E5.A01);
        }
    }

    @Override // p000X.C79a
    public boolean isEnabled() {
        return ((Boolean) this.A04.get()).booleanValue();
    }
}

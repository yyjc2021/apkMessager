package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zact;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.2tk */
/* loaded from: classes2.dex */
public abstract class AbstractC63332tk {
    public final int A00;
    public final Context A01;
    public final Looper A02;
    public final InterfaceC33531cC A03;
    public final C33511cA A04;
    public final L7H A05;
    public final C33591cI A06;
    public final String A07;
    public final C46P A08;
    public final C33631cM A09;

    public AbstractC63332tk(Context context, InterfaceC33531cC interfaceC33531cC, C33511cA c33511cA, C33561cF c33561cF) {
        this(null, context, interfaceC33531cC, c33511cA, c33561cF);
    }

    public static final AnonymousClass416 A00(AbstractC63332tk abstractC63332tk, LGF lgf, int i) {
        C3Uq c3UqA00;
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        C46P c46p = abstractC63332tk.A08;
        C33631cM c33631cM = abstractC63332tk.A09;
        int i2 = lgf.A00;
        if (i2 != 0 && (c3UqA00 = C3Uq.A00(abstractC63332tk.A06, c33631cM, i2)) != null) {
            AnonymousClass416 anonymousClass416 = anonymousClass415.A00;
            final Handler handler = c33631cM.A06;
            handler.getClass();
            anonymousClass416.A09(c3UqA00, new Executor() { // from class: X.3ae
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            });
        }
        C18N.A1C(c33631cM.A06, new C65792yS(abstractC63332tk, new LGE(c46p, lgf, anonymousClass415, i), c33631cM.A0C.get()), 4);
        return anonymousClass415.A00;
    }

    public static final void A01(AbstractC63332tk abstractC63332tk, M8Q m8q, int i) {
        m8q.A08();
        C33631cM c33631cM = abstractC63332tk.A09;
        C46489M8d c46489M8d = new C46489M8d(i);
        c46489M8d.A00 = m8q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18N.A1C(c33631cM.A06, new C65792yS(abstractC63332tk, c46489M8d, c33631cM.A0C.get()), 4);
    }

    public final zact A03(Context context, Handler handler) {
        C34941f0 c34941f0 = C34941f0.A00;
        Set setEmptySet = Collections.emptySet();
        C0SN c0sn = new C0SN(0);
        c0sn.addAll(setEmptySet);
        Context context2 = this.A01;
        String strA0Y = AnonymousClass001.A0Y(context2);
        context2.getPackageName();
        C34951f2 c34951f2 = new C34951f2(c34941f0, strA0Y, null, c0sn);
        L7I l7i = zact.A07;
        zact zactVar = new zact();
        int iA03 = C0DX.A03(-184067704);
        zactVar.A00 = context;
        zactVar.A01 = handler;
        zactVar.A04 = c34951f2;
        zactVar.A06 = c34951f2.A04;
        zactVar.A02 = l7i;
        C0DX.A09(385056328, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return zactVar;
    }

    public AbstractC63332tk(Activity activity, Context context, InterfaceC33531cC interfaceC33531cC, C33511cA c33511cA, C33561cF c33561cF) {
        String attributionTag;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                this.A01 = applicationContext;
                if (Build.VERSION.SDK_INT >= 30) {
                    attributionTag = context.getAttributionTag();
                } else {
                    attributionTag = null;
                }
                this.A07 = attributionTag;
                this.A04 = c33511cA;
                this.A03 = interfaceC33531cC;
                this.A02 = c33561cF.A00;
                C33591cI c33591cI = new C33591cI(interfaceC33531cC, c33511cA, attributionTag);
                this.A06 = c33591cI;
                this.A05 = new L7H(this) { // from class: X.1cK
                    public final AbstractC63332tk A00;

                    public C33611cK(AbstractC63332tk this) {
                        this.A00 = this;
                    }

                    @Override // p000X.L7H
                    public final Context A02() {
                        return this.A00.A01;
                    }

                    @Override // p000X.L7H
                    public final Looper A03() {
                        return this.A00.A02;
                    }

                    @Override // p000X.L7H
                    public final MYS A05() {
                        throw AnonymousClass001.A0q("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
                    }

                    @Override // p000X.L7H
                    public final M8Q A06(M8Q m8q) {
                        AbstractC63332tk.A01(this.A00, m8q, 1);
                        return m8q;
                    }

                    @Override // p000X.L7H
                    public final void A07() {
                        throw AnonymousClass001.A0q("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
                    }

                    @Override // p000X.L7H
                    public final void A08() {
                        throw AnonymousClass001.A0q("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
                    }

                    @Override // p000X.L7H
                    public final void A09(C4H9 c4h9) {
                        throw AnonymousClass001.A0q("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
                    }

                    @Override // p000X.L7H
                    public final void A0A(InterfaceC881648u interfaceC881648u) {
                        throw AnonymousClass001.A0q("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
                    }

                    @Override // p000X.L7H
                    public final void A0B(M8Q m8q) {
                        AbstractC63332tk.A01(this.A00, m8q, 0);
                    }

                    @Override // p000X.L7H
                    public final void A0C(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
                        throw C0RU.createAndThrow();
                    }

                    @Override // p000X.L7H
                    public final boolean A0D() {
                        throw AnonymousClass001.A0q("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
                    }
                };
                C33631cM c33631cMA01 = C33631cM.A01(applicationContext);
                this.A09 = c33631cMA01;
                this.A00 = c33631cMA01.A0B.getAndIncrement();
                this.A08 = c33561cF.A01;
                if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
                    C78053ju.A00(activity, c33591cI, c33631cMA01);
                }
                C18N.A1C(c33631cMA01.A06, this, 7);
                return;
            }
            C1ZW.A03(applicationContext, "The provided context did not have an application context.");
        } else {
            C1ZW.A03(context, "Null context is not permitted.");
        }
        throw C0RU.createAndThrow();
    }
}

package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class JX5 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public static final Context A00(JX5 jx5) {
        return (Context) C273418w.A0D(jx5.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DialogInterfaceC37358Hog A01(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        long j;
        C62112rg c62112rgA0A;
        C24750yX.A0G(threadSummary, 0);
        C18Q.A0W(fbUserSession, capabilities, c0x0);
        Resources resources = A00(this).getResources();
        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
        if (threadSummary.A0S != null || threadSummary.A1v != null) {
            arrayListA0u.add(new IYZ(fbUserSession, this, threadSummary, resources.getString(2132030448), 0));
        }
        if (((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 37)) {
            arrayListA0u.add(new IYZ(fbUserSession, this, threadSummary, resources.getString(2132030449), 1));
        }
        arrayListA0u.add(new IYZ(fbUserSession, this, threadSummary, resources.getString(2132030445), 2));
        if (C18O.A0G() != null && capabilities.A00(247)) {
            C273418w.A0G(this.A01);
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            Context contextA00 = A00(this);
            C24750yX.A0G(contextA00, 2);
            if (!AbstractC31971Xk.A00(contextA00)) {
                C4A5 c4a5A03 = C1CO.A03();
                if (threadKey.A1S()) {
                    mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                    if (!mobileConfigUnsafeContext.Ac4(72340679627380444L)) {
                        j = 72340679627577054L;
                        if (mobileConfigUnsafeContext.Ac4(j)) {
                        }
                    }
                    C273418w.A0G(this.A02);
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1850));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC36435HSq.A1T(c62112rgA0A, null);
                        AbstractC165637oT.A19(c62112rgA0A, threadKey);
                        AbstractC36438HSt.A1I(c62112rgA0A, threadKey.A15());
                        c62112rgA0A.A5q(EnumC40039IzF.A01, "image_type");
                        c62112rgA0A.Beo();
                    }
                    arrayListA0u.add(new IYY(c0x0, fbUserSession, this, threadSummary, resources.getString(2132030446)));
                } else if (threadKey.A15()) {
                    mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                    if (!mobileConfigUnsafeContext.Ac4(72340679627511517L)) {
                        j = 72340679627642591L;
                        if (mobileConfigUnsafeContext.Ac4(j)) {
                        }
                    }
                    C273418w.A0G(this.A02);
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1850));
                    if (c62112rgA0A.isSampled()) {
                    }
                    arrayListA0u.add(new IYY(c0x0, fbUserSession, this, threadSummary, resources.getString(2132030446)));
                }
            }
        }
        CharSequence[] charSequenceArr = new CharSequence[arrayListA0u.size()];
        Iterator it = arrayListA0u.iterator();
        int i = 0;
        while (it.hasNext()) {
            charSequenceArr[i] = ((AbstractC40724JPt) it.next()).A00;
            i++;
        }
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C273318u.A06(interfaceC76673fl, 68401);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A09(interfaceC76673fl, 66203);
        Context contextA002 = A00(this);
        C24750yX.A0I(contextA002, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(contextA002, migColorScheme);
        C273418w.A0G(this.A05);
        c23061AwO.A0M(C51152Oc.A00(threadSummary) ? 2132032916 : 2132032917);
        c23061AwO.A0N(DialogInterfaceOnClickListenerC42096JvP.A00(arrayListA0u, 7), charSequenceArr);
        c23061AwO.A06(DialogInterfaceOnCancelListenerC42077Jv6.A00);
        return c23061AwO.A0L();
    }
}

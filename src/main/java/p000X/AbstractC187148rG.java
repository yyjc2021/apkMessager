package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC187148rG implements InterfaceC22036AeY {
    public final C0K4 A00;
    public final FbUserSession A01;
    public final C62082rd A02;
    public final ThreadKey A03;
    public final C4H5 A04;
    public final InterfaceC875945w A05;
    public final InterfaceC164637mW A06;

    public AbstractC187148rG(FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, C4H5 c4h5, InterfaceC875945w interfaceC875945w, InterfaceC164637mW interfaceC164637mW) {
        C18Q.A0J(1, c62082rd, threadKey, interfaceC164637mW, c4h5);
        C24750yX.A0G(fbUserSession, 5);
        this.A02 = c62082rd;
        this.A03 = threadKey;
        this.A06 = interfaceC164637mW;
        this.A04 = c4h5;
        this.A01 = fbUserSession;
        this.A05 = interfaceC875945w;
        this.A00 = AnonymousClass016.A00(C0RG.A0C, new C29675DwU(this, 8));
    }

    public static void A00(FbUserSession fbUserSession, C62082rd c62082rd, ImmutableList.Builder builder, Object obj) {
        builder.add(obj);
        DWO dwo = new DWO();
        dwo.A00 = fbUserSession;
        dwo.A01 = c62082rd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) dwo);
    }

    public void A01(ImmutableList.Builder builder) {
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A03;
        InterfaceC875945w interfaceC875945w = this.A05;
        C21348AIe c21348AIe = new C21348AIe();
        c21348AIe.A00 = fbUserSession;
        c21348AIe.A01 = threadKey;
        c21348AIe.A02 = interfaceC875945w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c21348AIe);
        AIW aiw = new AIW();
        aiw.A00 = fbUserSession;
        aiw.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) aiw);
        C62082rd c62082rd = this.A02;
        InterfaceC164637mW interfaceC164637mW = this.A06;
        C21354AIk c21354AIk = new C21354AIk();
        c21354AIk.A00 = fbUserSession;
        c21354AIk.A01 = c62082rd;
        c21354AIk.A02 = threadKey;
        c21354AIk.A03 = interfaceC164637mW;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c21354AIk);
        AIX aix = new AIX();
        aix.A00 = fbUserSession;
        aix.A01 = c62082rd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) aix);
        AIY aiy = new AIY();
        aiy.A00 = fbUserSession;
        aiy.A01 = c62082rd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) aiy);
        AIV aiv = new AIV();
        aiv.A00 = fbUserSession;
        aiv.A01 = c62082rd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(fbUserSession, c62082rd, builder, aiv);
        AIN ain = new AIN();
        ain.A00 = c62082rd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) ain);
        C4H5 c4h5 = this.A04;
        AIZ aiz = new AIZ();
        aiz.A00 = fbUserSession;
        aiz.A01 = c4h5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) aiz);
        C21344AIa c21344AIa = new C21344AIa();
        c21344AIa.A00 = fbUserSession;
        c21344AIa.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c21344AIa);
    }

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0I(context, interfaceC1519178w);
        Iterator it = ((List) C18N.A0q(this.A00)).iterator();
        while (it.hasNext()) {
            ((InterfaceC22036AeY) it.next()).BPl(context, interfaceC1519178w);
        }
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DWu implements InterfaceC164337lz {
    public FbUserSession A00;
    public C0M4 A01;
    public NavigationTrigger A02;
    public InterfaceC30103E8p A03;
    public InterfaceC30104E8q A04;
    public ImmutableList A05;

    public static DWu A00(Context context, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC30103E8p interfaceC30103E8p, ImmutableList immutableList) {
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        C148706wT c148706wT = new C148706wT(threadKey);
        DWu dWu = new DWu();
        dWu.A00 = fbUserSessionA0N;
        dWu.A01 = C271918d.A00(16442);
        dWu.A02 = navigationTrigger;
        dWu.A04 = c148706wT;
        dWu.A05 = ImmutableList.copyOf((Iterable) immutableList);
        dWu.A03 = interfaceC30103E8p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dWu;
    }

    public static DWu A01(Context context, NavigationTrigger navigationTrigger, InterfaceC30102E8o interfaceC30102E8o, InterfaceC30103E8p interfaceC30103E8p, InterfaceC30104E8q interfaceC30104E8q, InterfaceC30102E8o... interfaceC30102E8oArr) {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) interfaceC30102E8o);
        builder.addAll(Arrays.asList(interfaceC30102E8oArr));
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        ImmutableList immutableListBuild = builder.build();
        DWu dWu = new DWu();
        dWu.A00 = fbUserSessionA0N;
        dWu.A01 = C271918d.A00(16442);
        dWu.A02 = navigationTrigger;
        dWu.A04 = interfaceC30104E8q;
        dWu.A05 = ImmutableList.copyOf((Iterable) immutableListBuild);
        dWu.A03 = interfaceC30103E8p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dWu;
    }

    public static void A02(FbUserSession fbUserSession, DWu dWu, InterfaceC164647mX interfaceC164647mX, String str) {
        ThreadKey threadKeyBIw = dWu.A04.BIw();
        if (threadKeyBIw == null) {
            C18960nH.A0G("AdapterSender", ECE.A00(391));
        } else {
            ((Executor) dWu.A01.get()).execute(new RunnableC28892DiT(fbUserSession, threadKeyBIw, dWu, interfaceC164647mX, str));
        }
    }

    @Override // p000X.InterfaceC164337lz
    public String Azh() {
        return "AdapterSender";
    }

    @Override // p000X.InterfaceC164337lz
    public void Csk(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        A02(fbUserSession, this, interfaceC164647mX, AbstractC147366u7.A00(C0RG.A00));
    }

    @Override // p000X.InterfaceC164337lz
    public void CvF(FbUserSession fbUserSession, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2) {
        A02(fbUserSession, this, interfaceC164647mX, str);
    }
}

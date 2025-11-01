package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AOQ implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C0X0 A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C1722782t A04;
    public final /* synthetic */ C3J8 A05;
    public final /* synthetic */ ThreadSummary A06;

    public AOQ(Context context, C0X0 c0x0, FbUserSession fbUserSession, C1722782t c1722782t, C3J8 c3j8, ThreadSummary threadSummary, int i) {
        this.A04 = c1722782t;
        this.A03 = fbUserSession;
        this.A01 = context;
        this.A02 = c0x0;
        this.A06 = threadSummary;
        this.A05 = c3j8;
        this.A00 = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A05.A00();
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        int i;
        User user = (User) obj;
        if (user == null) {
            this.A05.A00();
            return;
        }
        C1722782t c1722782t = this.A04;
        FbUserSession fbUserSession = this.A03;
        Context context = this.A01;
        C0X0 c0x0 = this.A02;
        ThreadSummary threadSummary = this.A06;
        C3J8 c3j8 = this.A05;
        int i2 = this.A00;
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
        String strA00 = user.A0a.A00();
        boolean zA1W = C18O.A1W(user.A02(), C2MA.NOT_BLOCKED);
        C41681s6 c41681s6 = new C41681s6(context);
        C9P8 c9p8 = new C9P8();
        C195099Ii c195099Ii = new C195099Ii(c9p8, c41681s6, 0, 0);
        c195099Ii.A03 = new String[]{"closeBtnClickListener", "colorScheme", "fbUserSession", "primaryBtn", "text", "title", "titleContentDescription"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c195099Ii.A02 = bitSetA1D;
        c195099Ii.A01 = c9p8;
        c195099Ii.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9p8.A01 = fbUserSession;
        bitSetA1D.set(2);
        c9p8.A04 = migColorScheme;
        bitSetA1D.set(1);
        c9p8.A05 = user.A0n;
        if (i2 == 1) {
            i = 2132035402;
        } else {
            if (i2 != 2 && i2 != 3) {
                throw C18O.A0V("This dialog type does not have a title: ", i2);
            }
            i = 2132035405;
        }
        C41731sB c41731sB = ((AbstractC88894Cm) c195099Ii).A02;
        c9p8.A07 = c41731sB.A0C(i);
        c195099Ii.A02.set(5);
        c195099Ii.A01.A08 = c41731sB.A0D(i2 != 1 ? 2132035406 : 2132035403, strA00);
        c195099Ii.A02.set(6);
        int i3 = i2 != 1 ? 2132035404 : 2132035401;
        if (!zA1W) {
            i3 = 2132035393;
        }
        c195099Ii.A01.A06 = c41731sB.A0D(i3, strA00);
        BitSet bitSet = c195099Ii.A02;
        bitSet.set(4);
        c195099Ii.A01.A00 = A8B.A00(c1722782t, 14);
        bitSet.set(0);
        String strA0t = C18N.A0t(context, zA1W ? 2132035394 : 2132035399);
        String strA14 = AbstractC165627oS.A14(context, strA00, zA1W ? 2132035395 : 2132035400);
        ViewOnClickListenerC34486GaJ viewOnClickListenerC34486GaJ = new ViewOnClickListenerC34486GaJ(4, fbUserSession, user, c0x0, threadSummary, c1722782t);
        C200199dW c200199dW = new C200199dW();
        c200199dW.A02 = strA0t;
        c200199dW.A01 = strA14;
        c200199dW.A00 = viewOnClickListenerC34486GaJ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c195099Ii.A01.A02 = c200199dW;
        c195099Ii.A02.set(3);
        if (i2 != 3) {
            String strA0t2 = C18N.A0t(context, 2132035397);
            String strA0t3 = C18N.A0t(context, 2132035398);
            A7w a7w = new A7w(fbUserSession, c1722782t, c3j8, threadSummary, i2);
            C200199dW c200199dW2 = new C200199dW();
            c200199dW2.A02 = strA0t2;
            c200199dW2.A01 = strA0t3;
            c200199dW2.A00 = a7w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c195099Ii.A01.A03 = c200199dW2;
        }
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(context, 0);
        AbstractC88894Cm.A05(c195099Ii.A02, c195099Ii.A03, 7);
        c195099Ii.A0D();
        dialogC39082Ift.setContentView(LithoView.A01(context, c195099Ii.A01));
        dialogC39082Ift.setOnCancelListener(new GTJ(fbUserSession, c1722782t, 1));
        dialogC39082Ift.show();
        c1722782t.A00 = dialogC39082Ift;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        C273418w.A0G(c1722782t.A03);
        C207949tw c207949tw = new C207949tw();
        c207949tw.A03 = fbUserSession;
        c207949tw.A01 = threadKey.A05;
        c207949tw.A00 = threadKey.A02;
        c207949tw.A04 = C18O.A0g(threadKey);
        c207949tw.A05 = threadKey.A19();
        c207949tw.A02 = AbstractC77253iK.A00(threadKey);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1722782t.A01 = c207949tw;
        C207949tw.A00(i2 != 1 ? i2 != 2 ? FOV.A0J : FOV.A0L : FOV.A0K, c207949tw);
    }
}

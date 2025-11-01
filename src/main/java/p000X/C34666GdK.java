package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GdK */
/* loaded from: classes7.dex */
public final class C34666GdK implements CallerContextable {
    public static final C0M4 A07 = ECG.A0M();
    public static final String __redex_internal_original_name = "BusinessInboxPagesBanUserMutationHelper";
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public GDP A06;

    public void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, C135186Vo c135186Vo, User user) {
        String str = AbstractC33212Flo.A00(threadSummary, user) ? "UNDO_BAN" : "BAN";
        C23061AwO c23061AwOA0Y = ECI.A0Y(context, this.A02);
        Resources resources = context.getResources();
        boolean zEquals = str.equals("BAN");
        int i = zEquals ? 2132034315 : 2132034484;
        Name name = user.A0a;
        c23061AwOA0Y.A0P(AbstractC93744aC.A0l(resources, name.A00(), i));
        c23061AwOA0Y.A0J(AbstractC93744aC.A0l(context.getResources(), name.A00(), zEquals ? 2132034314 : 2132034483));
        c23061AwOA0Y.A0D(new DialogInterfaceOnClickListenerC34450GTe(fbUserSession, threadSummary, this, c135186Vo, user, str), zEquals ? 2132034313 : 2132034482);
        c23061AwOA0Y.A07(new GTZ(5, this, fbUserSession, c135186Vo));
        c23061AwOA0Y.A0K(true);
        c23061AwOA0Y.A06(new GTJ(this, fbUserSession, 2));
        AbstractC22355AkG.A17(c23061AwOA0Y);
    }

    public void A01(FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        C1CP c1cpA0j = ECH.A0j(user);
        boolean z = !AbstractC33212Flo.A00(threadSummary, user);
        c1cpA0j.A1p = z;
        if (threadSummary != null && C2P5.A0D(threadSummary)) {
            c1cpA0j.A2A = z;
        }
        User userA11 = ECF.A11(c1cpA0j);
        ((C48332Ba) C1C7.A03(this.A05, fbUserSession, 65744)).A04(ImmutableList.m411of((Object) userA11), true);
        ((C2NI) this.A01.get()).A00(userA11.A0n);
    }
}

package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.GuE */
/* loaded from: classes7.dex */
public final class C35551GuE implements InterfaceC22216Aht {
    public final C273418w A00 = C273318u.A00(66050);
    public final C273418w A02 = ECG.A0I();
    public final C273418w A01 = C273518x.A00(82986);

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        GSX gsxA01 = GSX.A01();
        GSX.A04(gsxA01, FN2.A0g);
        gsxA01.A03 = 2132025948;
        return GSX.A00(gsxA01, "retry");
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Retry";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0g;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        boolean zA0V = C24750yX.A0V(context, view);
        AbstractC22363AkO.A1V(c0x0, interfaceC165037nE, interfaceC141096ir, menuDialogItem, threadSummary);
        C18O.A1Q(message, 7, migColorScheme);
        FbUserSession fbUserSessionA0K = C18P.A0K();
        String str = message.A1q;
        if (str == null) {
            AbstractC40470JFp.A00(null, view, AbstractC93744aC.A0k(view.getResources(), 2132034523), -1).A01();
            return zA0V;
        }
        ECH.A0G(this.A02).A0l(str);
        ((C131646Hq) C273418w.A0D(this.A00)).A00(fbUserSessionA0K, message.A0V).ARr(message);
        ((C5QQ) AbstractC29061Hl.A04(context, fbUserSessionA0K, 49653)).A0R(message, AbstractC33405Fp5.A00(threadSummary));
        AbstractC93744aC.A0K(this.A01).A0H(message);
        return zA0V;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C24750yX.A0G(message, 1);
        return z && !message.A08().A02.shouldNotBeRetried;
    }
}

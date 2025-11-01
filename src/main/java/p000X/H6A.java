package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6A implements HOV {
    public final HRZ A00;
    public final C32819Fcg A01;
    public final String A02;

    public H6A(HRZ hrz, C32819Fcg c32819Fcg, String str) {
        this.A01 = c32819Fcg;
        this.A02 = str;
        this.A00 = hrz;
    }

    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        C209469xc c209469xcAX8;
        Object objA00;
        C31753Es0 c31753Es0 = (C31753Es0) obj;
        C24750yX.A0G(c31753Es0, 0);
        C31759Es8 c31759Es8 = c31753Es0.A05;
        Object objA002 = c31759Es8.A00();
        long j = -1;
        if ((objA002 != null ? C18N.A04((ECS) objA002) : 0) >= 1 && (objA00 = c31759Es8.A00()) != null) {
            j = ((ECS) objA00).mResultSet.getLong(0, 7);
        }
        String str = this.A02;
        C32819Fcg c32819Fcg = this.A01;
        Context context = c32819Fcg.A00;
        ThreadKey threadKey = c32819Fcg.A08.A01;
        C0X0 c0x0 = c32819Fcg.A02;
        User user = c31753Es0.A01;
        EnumC32500FMs enumC32500FMs = EnumC32500FMs.A08;
        Capabilities capabilities = c31753Es0.A03;
        ThreadSummary threadSummary = c31753Es0.A00;
        C33901cz c33901cz = c31753Es0.A04;
        InterfaceC30126E9m interfaceC30126E9m = c32819Fcg.A05;
        HRZ hrz = this.A00;
        InterfaceC30127E9n interfaceC30127E9n = c32819Fcg.A07;
        FbUserSession fbUserSession = c32819Fcg.A03;
        TAA taa = (TAA) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_actionbutton_ActionButtonInterfaceSpec", str, new Object[]{context, threadKey, c0x0, user, enumC32500FMs, capabilities, threadSummary, c33901cz, interfaceC30126E9m, hrz, interfaceC30127E9n, ((FbUserSessionImpl) fbUserSession).A00, fbUserSession, c32819Fcg.A06, Long.valueOf(j), c32819Fcg.A01});
        FTI fti = new FTI();
        fti.A00 = taa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String[] strArrB1f = taa.A00.B1f();
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(strArrB1f);
        for (String str2 : strArrB1f) {
            C31732ErX c31732ErXBPC = fti.A00.A00.BPC(str2);
            if (c31732ErXBPC != null) {
                C4F8 c4f8 = c31732ErXBPC.A02;
                if (!(c4f8 instanceof C2ZR)) {
                    throw AbstractC93744aC.A0V();
                }
                ViewOnClickListenerC34481GaB viewOnClickListenerC34481GaB = new ViewOnClickListenerC34481GaB(str2, fti, 6);
                EnumC34141dR enumC34141dR = ((C2ZR) c4f8).A00;
                C2N6.A07(enumC34141dR, "migButtonIconName");
                c209469xcAX8 = new C209469xc(null, viewOnClickListenerC34481GaB, enumC34141dR, c31732ErXBPC.A00, c31732ErXBPC.A01, true, false, false);
            } else {
                c209469xcAX8 = fti.A00.A00.AX8(str2);
                if (c209469xcAX8 != null) {
                }
            }
            arrayListA0y.add(c209469xcAX8);
        }
        if (arrayListA0y.isEmpty()) {
            return null;
        }
        C31782EtI c31782EtI = new C31782EtI();
        c31782EtI.A01 = arrayListA0y;
        c31782EtI.A00 = "ActionButtons";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31782EtI;
    }
}

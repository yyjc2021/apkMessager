package p000X;

import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.msys.thread.aibot.reminders.contextmenu.AiBotRemindersContextMenuFragment;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.Dck */
/* loaded from: classes6.dex */
public final class C28556Dck implements InterfaceC44492KxZ {

    /* renamed from: $t */
    public final int f1397$t;
    public final Object A00;

    @NeverInline
    public C28556Dck(Object obj, int i) {
        this.f1397$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
        String message;
        switch (this.f1397$t) {
            case 0:
                if (th == null || (message = th.getMessage()) == null) {
                    message = StrictModeDI.empty;
                }
                C18960nH.A0O("MemuSettingFragment", "launchMEmuOnboarding failed with error %s", message);
                break;
            case 1:
                if (th != null) {
                    th.getMessage();
                    break;
                }
                break;
            case 2:
                AbstractC22352AkD.A1Q(this.A00);
                break;
        }
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        C45401z8 c45401z8;
        C0K4 c0k4;
        switch (this.f1397$t) {
            case 0:
                C27624Cyp c27624Cyp = (C27624Cyp) obj;
                C24750yX.A0G(c27624Cyp, 0);
                MemuSettingFragment memuSettingFragment = (MemuSettingFragment) this.A00;
                C23098Ax4 c23098Ax4 = (C23098Ax4) memuSettingFragment.A09.getValue();
                InterfaceC60216UDy<J9R> interfaceC60216UDy = c27624Cyp.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(interfaceC60216UDy);
                for (J9R j9r : interfaceC60216UDy) {
                    arrayListA1R.add(new C23944BRv(j9r.A00, j9r.A01));
                }
                z = true;
                C23098Ax4.A00(c23098Ax4, true, TSj.A00(arrayListA1R), true, true);
                c45401z8 = (C45401z8) C272118f.A01(67779);
                c0k4 = memuSettingFragment.A07;
                break;
            case 1:
                C27624Cyp c27624Cyp2 = (C27624Cyp) obj;
                C24750yX.A0G(c27624Cyp2, 0);
                C25717C6o c25717C6o = (C25717C6o) this.A00;
                C23098Ax4 c23098Ax42 = (C23098Ax4) c25717C6o.A04.getValue();
                InterfaceC60216UDy<J9R> interfaceC60216UDy2 = c27624Cyp2.A00;
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(interfaceC60216UDy2);
                for (J9R j9r2 : interfaceC60216UDy2) {
                    arrayListA1R2.add(new C23944BRv(j9r2.A00, j9r2.A01));
                }
                z = true;
                C23098Ax4.A00(c23098Ax42, null, TSj.A00(arrayListA1R2), true, true);
                c45401z8 = (C45401z8) C272118f.A01(67779);
                c0k4 = c25717C6o.A02;
                break;
            case 2:
                C24750yX.A0G(obj, 0);
                AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment = (AiBotRemindersContextMenuFragment) this.A00;
                C26948CmC c26948CmC = aiBotRemindersContextMenuFragment.A02;
                if (c26948CmC != null) {
                    c26948CmC.A00.A03.invoke(obj);
                }
                aiBotRemindersContextMenuFragment.A0z();
                return;
            default:
                C24750yX.A0G(obj, 0);
                ((C166777qo) this.A00).A03.invoke(obj);
                return;
        }
        c0k4.getValue();
        c45401z8.A0H(z);
    }
}

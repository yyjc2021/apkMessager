package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.rsys.call.gen.CallModel;

/* loaded from: classes5.dex */
public final class A6b implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f707$t;
    public final Object A00;

    public A6b(Object obj, int i) {
        this.f707$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f707$t) {
            case 0:
                C8GI c8gi = (C8GI) ((ActiveCallControls) this.A00).A12.getValue();
                if (C8r3.A0S(c8gi)) {
                    ActiveCallControls activeCallControls = (ActiveCallControls) ((InterfaceC22315Ajc) C8r3.A0N(c8gi));
                    C273418w.A0G(activeCallControls.A0l);
                    if (C18N.A1X(C1CO.A0B(activeCallControls.A11.getValue(), 0), 2342155299845837523L)) {
                        try {
                            activeCallControls.performHapticFeedback(3);
                        } catch (IllegalArgumentException e) {
                            C78343kV.A03.A02("ActiveCallControls", "Unable to perform haptic feedback", e, new Object[0]);
                        }
                    }
                }
                C174278Bu c174278Bu = (C174278Bu) C273418w.A0D(c8gi.A0I);
                C80113nm c80113nm = ((AbstractC191338zW) c8gi).A00;
                c174278Bu.A03("call_controls", C8R2.A0B((CallModel) AbstractC165607oQ.A0u(c80113nm).A00(CallModel.class)), C8R2.A0K((CallModel) AbstractC165607oQ.A0u(c80113nm).A00(CallModel.class)));
                ((C200909g3) C273418w.A0D(c8gi.A0N)).A00(c8gi.A07, ((AbstractC191338zW) c8gi).A01, "User clicked end call from disabled audio dialog");
                break;
            case 1:
                C197389Rl.A04((C197389Rl) this.A00);
                break;
            case 2:
                ((C209479xd) this.A00).A01();
                break;
            default:
                ((C209479xd) this.A00).A00();
                break;
        }
    }
}

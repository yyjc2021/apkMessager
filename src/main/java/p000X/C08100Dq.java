package p000X;

import android.content.IntentFilter;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.0Dq */
/* loaded from: classes.dex */
public class C08100Dq extends C0L5 implements C0NL {
    public static final AnonymousClass154 A01 = new AnonymousClass154();
    public static final C070309c A00 = new C070309c();

    public C08100Dq(InterfaceC09600Lq... interfaceC09600LqArr) {
        int i;
        super((InterfaceC09600Lq[]) Arrays.copyOf(interfaceC09600LqArr, 1));
        Iterator it = interfaceC09600LqArr[0].Aty().iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0C(next);
            IntentFilter intentFilter = (IntentFilter) next;
            int iCountActions = intentFilter.countActions() - 1;
            if (iCountActions >= 0) {
                while (true) {
                    String action = intentFilter.getAction(i);
                    C24750yX.A0C(action);
                    if (!AbstractC08110Dr.A00(action) && !C0Ds.A01.contains(action)) {
                        throw AnonymousClass001.A0V(AbstractC10760Rg.A0k("Trying to register a broadcast action (", action, ") for a ProtectedActionDynamicBroadcastReceiver that is not declared in ProtectedBroadcastActions"));
                    }
                    i = i != iCountActions ? i + 1 : 0;
                }
            }
        }
        ((AbstractC09270Ju) this).A00 = new C07760Cd(A00, A01);
    }

    @Override // p000X.C0L5
    public Integer A05() {
        return C0RG.A00;
    }
}

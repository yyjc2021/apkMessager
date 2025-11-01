package p000X;

import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.77l, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77l implements InterfaceC30531Og {
    public final C273418w A01 = C273518x.A00(68999);
    public final C273418w A00 = C273518x.A00(67708);

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        String string;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            ((C111785Lv) this.A00.A00.get()).A00 = null;
            ((C126865yN) this.A01.A00.get()).A09.set(null);
            return;
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        ((C111785Lv) this.A00.A00.get()).A00 = String.valueOf(onThreadOpened.A01.A0x());
        AtomicReference atomicReference = ((C126865yN) this.A01.A00.get()).A09;
        Object objA02 = onThreadOpened.A02.A02(null, EnumC28021Bz.class);
        if (objA02 == null || (string = objA02.toString()) == null) {
            string = EnumC28021Bz.A1r.toString();
        }
        atomicReference.set(string);
    }
}

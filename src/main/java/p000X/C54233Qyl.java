package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qyl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54233Qyl implements InterfaceC55596RlJ {
    public Context A00;
    public InterfaceC55596RlJ A01;

    @Override // p000X.InterfaceC55596RlJ
    public /* bridge */ /* synthetic */ InterfaceC56106Rw6 AJw() {
        Context context = this.A00;
        InterfaceC56106Rw6 interfaceC56106Rw6AJw = this.A01.AJw();
        C54241Qyt c54241Qyt = new C54241Qyt();
        c54241Qyt.A00 = context.getApplicationContext();
        AbstractC116205dI.A01(interfaceC56106Rw6AJw);
        c54241Qyt.A02 = interfaceC56106Rw6AJw;
        c54241Qyt.A09 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54241Qyt;
    }
}

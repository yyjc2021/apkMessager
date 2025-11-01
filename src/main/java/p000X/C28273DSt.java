package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import redex.C$StoreFenceHelper;

/* renamed from: X.DSt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28273DSt implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ InterfaceC36417HRx A02;
    public final /* synthetic */ C28039DJk A03;

    public C28273DSt(InterfaceC36417HRx interfaceC36417HRx, C28039DJk c28039DJk, double d, double d2) {
        this.A03 = c28039DJk;
        this.A00 = d;
        this.A01 = d2;
        this.A02 = interfaceC36417HRx;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object obj2 = ((MailboxNullable) obj).value;
        if (obj2 != null) {
            C28039DJk c28039DJk = this.A03;
            long jA07 = AnonymousClass001.A07(obj2);
            double d = this.A00;
            double d2 = this.A01;
            InterfaceC36417HRx interfaceC36417HRx = this.A02;
            C24750yX.A0G(interfaceC36417HRx, 4);
            C23883BPk c23883BPk = new C23883BPk();
            c23883BPk.A02 = jA07;
            c23883BPk.A00 = d;
            c23883BPk.A01 = d2;
            c23883BPk.A03 = interfaceC36417HRx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c28039DJk.A02 = c23883BPk;
        }
    }
}

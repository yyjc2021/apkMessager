package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.8t1 */
/* loaded from: classes5.dex */
public final class C8t1 implements MailboxCallback {

    /* renamed from: $t */
    public final int f553$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C8t1(Object obj, Object obj2, String str, int i) {
        this.f553$t = i;
        this.A01 = obj;
        this.A02 = str;
        this.A00 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        if (2 - this.f553$t != 0) {
            ((C183378k1) this.A01).A00((MailboxCallback) this.A00, Long.parseLong(this.A02));
            return;
        }
        boolean zA1U = AnonymousClass001.A1U(obj);
        C167537sg c167537sg = (C167537sg) this.A01;
        String str = this.A02;
        if (str != null) {
            C105094wT c105094wT = (C105094wT) C273418w.A0D(c167537sg.A04);
            if (zA1U) {
                c105094wT.A04(319, str);
            } else {
                c105094wT.A03(319, str);
            }
        }
        Number number = (Number) this.A00;
        if (number != null) {
            AbstractC113835Vp.A00(c167537sg.A06, "SEND_MESSAGE_API_END", (int) number.longValue());
        }
    }
}

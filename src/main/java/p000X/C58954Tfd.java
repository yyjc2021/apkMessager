package p000X;

/* renamed from: X.Tfd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58954Tfd implements InterfaceC44271Kts {
    public final /* synthetic */ SIP A00;

    public C58954Tfd(SIP sip) {
        this.A00 = sip;
    }

    @Override // p000X.InterfaceC44271Kts
    public void C6R(boolean z) {
        SIP sip = this.A00;
        SIP.A08(sip, z);
        Integer num = (SIP.A09(sip) && !sip.A0O && sip.A0N) ? C0RG.A01 : C0RG.A0C;
        if (sip.A0K != num) {
            SIP.A05(sip, num);
        }
    }
}

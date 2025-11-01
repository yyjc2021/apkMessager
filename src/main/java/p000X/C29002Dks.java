package p000X;

import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.VerifyKeysActionDrawerListener;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;

/* renamed from: X.Dks */
/* loaded from: classes6.dex */
public final class C29002Dks extends C0M7 {

    /* renamed from: $t */
    public final int f1422$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29002Dks(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1422$t = i;
        this.A09 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C29002Dks) && ((C29002Dks) obj).f1422$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1422$t;
        this.A08 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return VerifyKeysActionDrawerListener.A00(null, (VerifyKeysActionDrawerListener) this.A09, null, this);
            case 1:
                return ((EbPasskeyRestoreApi) this.A09).A07(null, null, this);
            case 2:
                return ((EbPasskeySetupApi) this.A09).A07(null, null, this);
            default:
                return WriteWithAiService.A03(null, null, null, null, null, (WriteWithAiService) this.A09, this);
        }
    }
}

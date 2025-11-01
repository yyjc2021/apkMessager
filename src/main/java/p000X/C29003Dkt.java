package p000X;

import com.facebook.fbavatar.cdsavatareditor.richavatarretextureview.impl.AvatarRetextureSparkPreviewController;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;

/* renamed from: X.Dkt */
/* loaded from: classes6.dex */
public final class C29003Dkt extends C0M7 {

    /* renamed from: $t */
    public final int f1423$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public final Object A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29003Dkt(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1423$t = i;
        this.A0A = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C29003Dkt) && ((C29003Dkt) obj).f1423$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1423$t;
        this.A09 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((AvatarRetextureSparkPreviewController) this.A0A).A02(null, null, null, null, null, this, null);
            case 1:
                return ((EbPasskeyRestoreApi) this.A0A).A05(null, null, null, null, this);
            case 2:
                return EbPasskeySetupApi.A04(null, null, null, (EbPasskeySetupApi) this.A0A, null, null, this);
            case 3:
                return ((WriteWithAiService) this.A0A).A0C(null, null, null, null, null, this);
            case 4:
                return WriteWithAiService.A00(null, null, null, null, null, (WriteWithAiService) this.A0A, this);
            default:
                return WriteWithAiService.A01(null, null, null, null, null, (WriteWithAiService) this.A0A, this);
        }
    }
}

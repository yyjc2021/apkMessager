package p000X;

import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModGenerateImageService;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.profiledirectory.sender.ProfileDirectoryMessageSender;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;

/* renamed from: X.Dkr */
/* loaded from: classes6.dex */
public final class C29001Dkr extends C0M7 {

    /* renamed from: $t */
    public final int f1421$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29001Dkr(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1421$t = i;
        this.A08 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C29001Dkr) && ((C29001Dkr) obj).f1421$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1421$t;
        this.A07 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((EbPasskeyRestoreApi) this.A08).A04(null, null, null, this);
            case 1:
                return EbPasskeySetupApi.A00(null, null, null, (EbPasskeySetupApi) this.A08, null, this);
            case 2:
                return ((MagicModGenerateImageService) this.A08).A04(null, null, null, this);
            case 3:
                return WriteWithAiService.A02(null, null, null, null, null, (WriteWithAiService) this.A08, this);
            case 4:
                return NotesMentionsController.A00(null, (NotesMentionsController) this.A08, null, this);
            case 5:
                return ((MetaAiRsysSdk) this.A08).A01(null, null, this);
            case 6:
                return ((ProfileDirectoryMessageSender) this.A08).A00(null, null, null, null, null, this);
            default:
                return WriteSuggestionsRepository.A01((WriteSuggestionsRepository) this.A08, null, this);
        }
    }
}

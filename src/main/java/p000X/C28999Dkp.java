package p000X;

import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.avatar.avatardetail.usecases.FetchUserAvatarDetail;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.presence.note.settings.util.NotesCustomAudienceParser;
import com.facebook.wearable.mediastream.p118ul.voltron.loader.impl.MediaStreamLibraryLoaderImpl;

/* renamed from: X.Dkp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28999Dkp extends C0M7 {

    /* renamed from: $t */
    public final int f1419$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public boolean A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28999Dkp(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1419$t = i;
        this.A06 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C28999Dkp) && ((C28999Dkp) obj).f1419$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1419$t;
        this.A04 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((AiBotCreationService) this.A06).A04(null, null, null, null, null, null, null, null, this, false);
            case 1:
                return AiBotImmersivePreviewFetchService.A04(null, null, (AiBotImmersivePreviewFetchService) this.A06, null, this, false);
            case 2:
                return ((FetchUserAvatarDetail) this.A06).A00(null, null, this);
            case 3:
                return MagicModBackdropFragmentViewModel.A01(null, null, (MagicModBackdropFragmentViewModel) this.A06, null, this);
            case 4:
                return ((NotesCustomAudienceParser) this.A06).A00(null, null, null, this, false);
            default:
                return MediaStreamLibraryLoaderImpl.A01((MediaStreamLibraryLoaderImpl) this.A06, this, false);
        }
    }
}

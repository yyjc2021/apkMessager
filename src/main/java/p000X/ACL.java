package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.InsertAttachmentPreviewEvent;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes5.dex */
public final class ACL implements InterfaceC44588Kz8 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Fragment A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C113775Vj A03;
    public final /* synthetic */ C137236bs A04;
    public final /* synthetic */ C149666y5 A05;
    public final /* synthetic */ C8AO A06;
    public final /* synthetic */ C8AN A07;

    @NeverInline
    public ACL(Fragment fragment, FbUserSession fbUserSession, C113775Vj c113775Vj, C137236bs c137236bs, C149666y5 c149666y5, C8AO c8ao, C8AN c8an, int i) {
        this.A05 = c149666y5;
        this.A01 = fragment;
        this.A06 = c8ao;
        this.A02 = fbUserSession;
        this.A04 = c137236bs;
        this.A07 = c8an;
        this.A03 = c113775Vj;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC44588Kz8
    public void C1A() {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CFp(Bundle bundle, Message message, NavigationTrigger navigationTrigger) throws ExecutionException, InterruptedException, TimeoutException {
        C24750yX.A0G(message, 0);
        C18P.A1I(bundle, navigationTrigger);
        this.A05.A00();
        Fragment fragment = this.A01;
        MontageComposerFragment montageComposerFragment = (MontageComposerFragment) fragment;
        montageComposerFragment.A1T();
        montageComposerFragment.A0z();
        ImmutableList immutableListA01 = C4IA.A01(message);
        if (AbstractC165607oQ.A1a(immutableListA01)) {
            return;
        }
        ArrayList arrayListA00 = this.A06.A00(immutableListA01, false);
        A1J a1j = (A1J) C272118f.A01(69379);
        Map mapA0x = C18O.A0x(C1296468p.A00, new C143026mR(bundle.getBoolean("is_view_once_selected", false) ? C0RG.A01 : C0RG.A00, C0RG.A00, false));
        a1j.A01(this.A02, this.A03, this.A04, this.A07, C80L.A05, C5QV.A1M.toString(), arrayListA00, mapA0x, new C22554AnZ(fragment, 32), this.A00);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGI(List list) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGJ(List list) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CR9(Bundle bundle, Message message, MediaResource mediaResource) {
        C24750yX.A0G(message, 1);
        MontageComposerFragment montageComposerFragment = (MontageComposerFragment) this.A01;
        montageComposerFragment.A1T();
        montageComposerFragment.A0z();
        ImmutableList immutableListA01 = C4IA.A01(message);
        if (AbstractC165607oQ.A1a(immutableListA01)) {
            return;
        }
        AbstractC167517se.A02(this.A04, new InsertAttachmentPreviewEvent(mediaResource, immutableListA01));
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CWl(Sticker sticker) {
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaSelected;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.DQo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28216DQo implements InterfaceC36324HNz {
    public final /* synthetic */ C59Q A00;

    public C28216DQo(C59Q c59q) {
        this.A00 = c59q;
    }

    @Override // p000X.InterfaceC36324HNz
    public void Bv1(SharedMedia sharedMedia, List list) {
        C24750yX.A0I(list, sharedMedia);
        C27011CnN c27011CnN = this.A00.A04;
        if (c27011CnN != null) {
            C27008CnK c27008CnK = c27011CnN.A00;
            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
            MediaResource mediaResource = sharedMedia.A03;
            String strA02 = mediaResource.A02();
            SharedMediaTabContentImplementation sharedMediaTabContentImplementation = c27008CnK.A00;
            ThreadKey threadKey = sharedMediaTabContentImplementation.A0C;
            C2M9 c2m9 = threadKey.A06;
            C24750yX.A0B(c2m9);
            interfaceC875945wA00.Cjl(new OnMediaSelected(c2m9, mediaResource.A0R, strA02, "thread_settings"));
            FbUserSession fbUserSession = sharedMediaTabContentImplementation.A03;
            AbstractC165607oQ.A1O(sharedMediaTabContentImplementation.A09);
            C0X0 c0x0 = sharedMediaTabContentImplementation.A01;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) list);
            C24750yX.A0C(immutableListCopyOf);
            AbstractC26514Cen.A00(c0x0, fbUserSession, threadKey, sharedMediaTabContentImplementation.A0D, sharedMediaTabContentImplementation.A0I, sharedMedia, immutableListCopyOf, "SharedMediaTabContentImplementation", null, 0, sharedMediaTabContentImplementation.A0R, false, false);
            sharedMediaTabContentImplementation.A0K.A05(fbUserSession, SharedMediaTabContentImplementation.A0T);
        }
    }
}

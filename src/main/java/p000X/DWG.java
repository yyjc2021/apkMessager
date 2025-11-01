package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.Photos;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DWG implements InterfaceC22127AgD {
    public Fragment A00;
    public ThreadKey A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        String string;
        VideoAttachment videoAttachment;
        AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
        C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s6, 83162);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        Fragment fragment = this.A00;
        C0X0 childFragmentManager = fragment != null ? fragment.getChildFragmentManager() : null;
        if (childFragmentManager == null) {
            string = "Tried to add a photo/video message to album but fragmentManager is null";
        } else {
            if (interfaceC164647mX instanceof C5WZ) {
                ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                C24750yX.A0G(immutableList, 1);
                Photos photos = new Photos();
                photos.A00 = immutableList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                videoAttachment = photos;
            } else {
                if (interfaceC164647mX instanceof C113945We) {
                    videoAttachment = ((C113945We) interfaceC164647mX).A00;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(interfaceC164647mX, "Tried to add a photo/video message to album that wasn't a PhotoMessage or VideoMessage: ", sbA0k);
                string = sbA0k.toString();
            }
            VideoAttachment videoAttachment2 = videoAttachment;
            if (videoAttachment2 != null) {
                ((C26181CWp) c271918dA0Q.get()).A00(videoAttachment2, childFragmentManager, this.A01, ((AbstractC187088rA) interfaceC164647mX).A08, "MESSAGE_ACTION");
                return;
            }
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            AnonymousClass001.A1D(interfaceC164647mX, "Tried to add a photo/video message to album that wasn't a PhotoMessage or VideoMessage: ", sbA0k2);
            string = sbA0k2.toString();
        }
        C18960nH.A0G("SharedAlbumActionDrawerListener", string);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}

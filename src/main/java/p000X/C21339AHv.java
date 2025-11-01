package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;

/* renamed from: X.AHv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21339AHv implements InterfaceC22127AgD {
    public Fragment A00;
    public C201079gL A01;
    public C4H5 A02;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        Uri uriA04;
        String str;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(c6ba, interfaceC21908AcS, c209489xe);
        C4H5 c4h5 = this.A02;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        AbstractC165607oQ.A1U(C9ZB.A0n, c4h5, interfaceC164647mX);
        Context context = c41681s6.A0C;
        AbstractC165637oT.A12(context);
        if (!(interfaceC164647mX instanceof C113945We)) {
            if (!AbstractC204259mk.A00(interfaceC164647mX)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(interfaceC164647mX, "Tried to save a video from a invalid message class: ", sbA0k);
                C18960nH.A0G("SaveVideoActionDrawerListener", sbA0k.toString());
                return;
            }
            C24750yX.A0K(interfaceC164647mX, AbstractC93724aA.A00(188));
            Object objA0U = AbstractC12100Xa.A0U(((C5WZ) interfaceC164647mX).A01);
            C24750yX.A0C(objA0U);
            Photo photo = (Photo) objA0U;
            try {
                uriA04 = C0C4.A04(photo.A0G);
                if (uriA04 != null) {
                    str = photo.A0D;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C18960nH.A0G("SaveVideoActionDrawerListener", "invalid photo uri is provided.");
            return;
        }
        VideoAttachment videoAttachment = ((C113945We) interfaceC164647mX).A00;
        VideoDataSource videoDataSourceA00 = C188178tp.A00(c6ba, videoAttachment);
        if (videoDataSourceA00 == null || (uriA04 = videoDataSourceA00.A07) == null) {
            C18960nH.A0G("SaveVideoActionDrawerListener", "Unable to retrieve media resource URI");
            return;
        }
        str = videoAttachment.A0G;
        C24750yX.A0C(str);
        C201079gL c201079gL = this.A01;
        C24750yX.A0C(context);
        C34820Gfu c34820GfuA00 = c201079gL.A00(context);
        if (c34820GfuA00 != null) {
            c34820GfuA00.ABM();
        }
        ((C41996JtR) AbstractC272018e.A05(115537)).A04(context, uriA04, this.A00, str, new C22394Aku(11, c209489xe, this, c34820GfuA00), false);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}

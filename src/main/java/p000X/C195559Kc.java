package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195559Kc extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public MessengerExternalMediaResource A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 115010);
        MessengerExternalMediaResource messengerExternalMediaResource = this.A02;
        if (messengerExternalMediaResource != null) {
            ImmutableList immutableList = messengerExternalMediaResource.A03;
            if (immutableList.get(0) != 0) {
                MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
                C03R[] c03rArrA1R = AbstractC165647oU.A1R();
                C9JU c9juA05 = C9Q0.A05(c479229a.A06);
                c9juA05.A01.A02 = this.A00;
                c9juA05.A02.set(0);
                C24750yX.A0F(mediaResourceA0r);
                RectF rectF = new RectF(VideoDataSource.A0D);
                EnumC90224Ix enumC90224Ix = EnumC90224Ix.A03;
                Uri uri = mediaResourceA0r.A0G;
                VideoDataSource videoDataSource = new VideoDataSource(rectF, null, uri, C4DM.A05, enumC90224Ix, null);
                C6J1 c6j1 = new C6J1();
                c6j1.A0Z = videoDataSource;
                c6j1.A27 = true;
                c6j1.A0v = true;
                c6j1.A1D = true;
                c6j1.A03(String.valueOf(uri.hashCode() & Integer.MAX_VALUE));
                VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
                C9Q0 c9q0 = c9juA05.A01;
                c9q0.A09 = videoPlayerParams;
                BitSet bitSet = c9juA05.A02;
                bitSet.set(4);
                int i = mediaResourceA0r.A04;
                int i2 = mediaResourceA0r.A00;
                AH0 ah0 = new AH0();
                ah0.A01 = i;
                ah0.A00 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c9q0.A0A = ah0;
                bitSet.set(1);
                c9q0.A0F = new C21471ANz();
                c9q0.A00 = Uri.EMPTY;
                c9q0.A08 = PlayerOrigin.A0H;
                bitSet.set(2);
                InterfaceC44468KxA interfaceC44468KxA = (InterfaceC44468KxA) C273418w.A0D(c273418wA01);
                C9Q0 c9q02 = c9juA05.A01;
                c9q02.A0B = interfaceC44468KxA;
                c9juA05.A02.set(3);
                c9q02.A07 = C6I3.A0B;
                c9q02.A00 = messengerExternalMediaResource.A01;
                AbstractC49322Fi.A00(c9juA05, this.A01);
                AbstractC88894Cm.A04(c9juA05.A02, c9juA05.A03);
                c9juA05.A0D();
                C9Q0 c9q03 = c9juA05.A01;
                if (c9q03 != null) {
                    return new C2YA(c9q03, null, c03rArrA1R);
                }
            }
        }
        return null;
    }
}

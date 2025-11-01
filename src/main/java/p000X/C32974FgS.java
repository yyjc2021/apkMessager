package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;

/* renamed from: X.FgS */
/* loaded from: classes7.dex */
public final class C32974FgS {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Multi-variable type inference failed */
    public final SendTamXMAMessageParams A00(FbUserSession fbUserSession, MontageCard montageCard, String str, String str2, String str3, boolean z) {
        int i;
        ImageAttachmentData imageAttachmentData;
        ImageAttachmentData imageAttachmentData2;
        ImageAttachmentData imageAttachmentData3;
        ImageAttachmentUris imageAttachmentUris;
        Uri uri;
        ImageAttachmentUris imageAttachmentUris2;
        ImageAttachmentUris imageAttachmentUris3;
        UserKey userKey;
        String strA0n = str3;
        String str4 = str;
        String string = str2;
        C24750yX.A0G(fbUserSession, 0);
        int i2 = SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE;
        if (z) {
            i2 = SnAppManagerProtos.SNAPP_STOP_RESPONSE_MSGTYPE;
        }
        String str5 = null;
        if (!z) {
            MontageUser montageUser = montageCard.A08;
            str4 = montageUser != null ? montageUser.A02 : null;
        }
        MontageUser montageUser2 = montageCard.A08;
        if (montageUser2 != null && (userKey = montageUser2.A01) != null) {
            str5 = userKey.f3830id;
        }
        if (z) {
            i = 0;
        } else {
            i = 4;
            int iOrdinal = montageCard.A07.ordinal();
            string = null;
            string = null;
            string = null;
            string = null;
            string = null;
            string = null;
            if (iOrdinal == 0 || iOrdinal == 3) {
                ImmutableList immutableListA01 = ((C64M) C273418w.A0D(this.A02)).A01(fbUserSession, montageCard);
                if (!immutableListA01.isEmpty() && (((imageAttachmentData = (ImageAttachmentData) immutableListA01.get(0)) != null && (imageAttachmentUris3 = imageAttachmentData.A06) != null && (uri = imageAttachmentUris3.A04) != null) || (((imageAttachmentData2 = (ImageAttachmentData) immutableListA01.get(0)) != null && (imageAttachmentUris2 = imageAttachmentData2.A05) != null && (uri = imageAttachmentUris2.A04) != null) || (C18N.A1X(C1CO.A03(), 72340842838759400L) && (imageAttachmentData3 = (ImageAttachmentData) immutableListA01.get(0)) != null && (imageAttachmentUris = imageAttachmentData3.A05) != null && (uri = imageAttachmentUris.A01) != null)))) {
                    string = uri.toString();
                }
            } else if (iOrdinal == 2) {
                VideoAttachmentData videoAttachmentDataA00 = ((C64M) C273418w.A0D(this.A02)).A00(fbUserSession, montageCard);
                string = String.valueOf(videoAttachmentDataA00 != null ? videoAttachmentDataA00.A0F : null);
            }
            String str6 = montageCard.A0G;
            C24750yX.A0C(str6);
            strA0n = AbstractC10760Rg.A0n("https://www.facebook.com/stories/", String.valueOf(montageCard.A03), str6, '/');
        }
        return new SendTamXMAMessageParams(null, null, null, Long.valueOf(montageCard.A05 + 86400000), "montage_viewer", strA0n, str4, str5, montageCard.A0G, string, null, null, null, null, null, null, null, null, null, null, null, i, i2, false);
    }

    public final SettableFuture A01(FbUserSession fbUserSession, User user) {
        boolean zA0V = C24750yX.A0V(fbUserSession, user);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        Object objA09 = AbstractC272018e.A09(interfaceC76673fl, 66265);
        C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 68027);
        C112705Py c112705Py = (C112705Py) C1C7.A03(interfaceC76673fl, fbUserSession, 82990);
        C273318u.A06(interfaceC76673fl, 147644);
        SettableFuture settableFutureA0f = C18N.A0f();
        C4H6 c4h6A00 = c112705Py.A00(user, C18N.A1X(C1CO.A08(), 36315739492788386L));
        C273418w.A0J(this.A03, new C30430EMt(zA0V ? 1 : 0, c273418wA01, user, objA09, settableFutureA0f, this), c4h6A00);
        return settableFutureA0f;
    }
}

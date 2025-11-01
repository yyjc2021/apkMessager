package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.photoquality.PhotoQuality;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.5fT */
/* loaded from: classes4.dex */
public final class C117385fT {
    public final C273418w A03 = C273518x.A00(131876);
    public final C273418w A04 = C273318u.A00(68590);
    public final C273418w A00 = C273518x.A00(132610);
    public final C273418w A02 = C273518x.A00(99625);
    public final C273418w A01 = C273518x.A00(132668);

    /* JADX WARN: Code restructure failed: missing block: B:108:0x00f2, code lost:
    
        if (r0 > 0) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PhotoQuality A00(FbUserSession fbUserSession, MediaResource mediaResource) {
        int iA08;
        C48032MsR c48032MsR;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        C5VO c5vo = mediaResource.A0R;
        if (c5vo != C5VO.A0B) {
            ThreadKey threadKey = mediaResource.A0K;
            C0M4 c0m4 = this.A01.A00;
            if (!C18N.A1X(AbstractC93744aC.A0L(((C117465fb) c0m4.get()).A00), 36314124581675122L)) {
                if (!((C868442g) C273418w.A0D(this.A02)).A02(fbUserSession, threadKey)) {
                    iA08 = C18N.A08(AbstractC93744aC.A0L(((C117465fb) c0m4.get()).A00), 36595599558183757L);
                    C5VO c5vo2 = C5VO.A0G;
                    if (c5vo != c5vo2 || iA08 <= 0) {
                        boolean zA1X = C18N.A1X(C1CO.A08(), 36311139582282519L);
                        if (c5vo == c5vo2 && zA1X) {
                            C46235LuT c46235LuT = (C46235LuT) C273418w.A0D(this.A00);
                            N0T n0t = null;
                            if (c46235LuT.A01(((MobileConfigUnsafeContext) c46235LuT.A06).BGD(36873651448447148L).toLowerCase())) {
                                HashMap mapA00 = c46235LuT.A00();
                                mapA00.put("message_offline_id", mediaResource.A10);
                                Iterator it = c46235LuT.A00.iterator();
                                loop0: while (true) {
                                    N0T n0t2 = n0t;
                                    while (true) {
                                        if (it.hasNext()) {
                                            n0t = (N0T) it.next();
                                            if (n0t.A00(mapA00)) {
                                                if (n0t.A04) {
                                                    break loop0;
                                                }
                                                if (n0t2 != null) {
                                                    C48032MsR c48032MsR2 = n0t.A00;
                                                    C48032MsR c48032MsR3 = n0t2.A00;
                                                    if (c48032MsR2 == null || (c48032MsR3 != null && c48032MsR2.A01 <= c48032MsR3.A01)) {
                                                    }
                                                }
                                            }
                                        } else if (n0t2 != null && (c48032MsR = n0t2.A00) != null) {
                                            iA08 = c48032MsR.A01;
                                            i = c48032MsR.A00;
                                            if (iA08 > 0) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        int iMax = Math.max(mediaResource.A04, mediaResource.A00);
                        if (iMax < iA08) {
                            return new PhotoQuality(iMax);
                        }
                    }
                }
                return new PhotoQuality(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            }
            iA08 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
            i = 100;
            PhotoQuality photoQuality = new PhotoQuality();
            photoQuality.A01 = iA08;
            photoQuality.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return photoQuality;
        }
        iA08 = AppLinksTransportProvider.DATAX_OUTGOING_MTU;
        return new PhotoQuality(iA08);
    }
}

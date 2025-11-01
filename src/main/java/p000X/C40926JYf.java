package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.JYf */
/* loaded from: classes8.dex */
public final class C40926JYf {
    public final FbUserSession A00;
    public final /* synthetic */ C39195Iiq A01;

    public C40926JYf(FbUserSession fbUserSession, C39195Iiq c39195Iiq) {
        this.A01 = c39195Iiq;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00bd A[EDGE_INSN: B:106:0x00bd->B:82:0x00bd BREAK  A[LOOP:0: B:91:0x00f4->B:108:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        boolean z;
        Iterator it;
        C27647CzI c27647CzI;
        Context contextA0B;
        C22368AkU c22368AkU;
        int i;
        InterfaceC44523Ky5 interfaceC44523Ky5;
        C39195Iiq c39195Iiq = this.A01;
        MediaResourceList mediaResourceList = new MediaResourceList(C18N.A0d(c39195Iiq.A0a.A0K));
        ThreadKey threadKey = c39195Iiq.A0d;
        C0X0 c0x0 = c39195Iiq.A01;
        Long l = c39195Iiq.A0j;
        if (threadKey == null) {
            return;
        }
        if (c39195Iiq.A0i != C0RG.A01) {
            C22470AmA.A00(EnumC26024CNy.COMPOSER_MEDIA_PICKER_ADD_BUTTON, EnumC26018CNs.MEDIA_PICKER, threadKey, (C22470AmA) C273418w.A0D(c39195Iiq.A0L), "click", 0, 0L);
            List list = mediaResourceList.A00;
            boolean z2 = list instanceof Collection;
            if (!z2 || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (AbstractC93734aB.A0q(it2).A03()) {
                        z = false;
                        break;
                    }
                }
                if (z2 || !list.isEmpty()) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (AbstractC93734aB.A0q(it).A0R == C5VO.A0I) {
                            if (!C18N.A1X(C273418w.A09(c39195Iiq.A0M), 36320811846157167L)) {
                                z = true;
                            }
                        }
                    }
                    C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c39195Iiq.A0D)).A04(AbstractC93734aB.A0B(c39195Iiq));
                    c23061AwOA04.A0M(z ? 2132035203 : 2132023255);
                    c23061AwOA04.A05(z ? 2132035202 : 2132023254);
                    c23061AwOA04.A09(DialogInterfaceOnClickListenerC42089JvI.A00);
                    c23061AwOA04.A0K(false);
                    c23061AwOA04.A03();
                    return;
                }
                if (c0x0 == null) {
                    return;
                }
                c27647CzI = (C27647CzI) C273418w.A0D(c39195Iiq.A0I);
                contextA0B = AbstractC93734aB.A0B(c39195Iiq);
                c22368AkU = new C22368AkU(36, c0x0, threadKey, c39195Iiq, mediaResourceList);
                i = 11;
            } else if (z2) {
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
                C23061AwO c23061AwOA042 = ((C93784aG) C273418w.A0D(c39195Iiq.A0D)).A04(AbstractC93734aB.A0B(c39195Iiq));
                c23061AwOA042.A0M(z ? 2132035203 : 2132023255);
                c23061AwOA042.A05(z ? 2132035202 : 2132023254);
                c23061AwOA042.A09(DialogInterfaceOnClickListenerC42089JvI.A00);
                c23061AwOA042.A0K(false);
                c23061AwOA042.A03();
                return;
            }
            C39195Iiq.A01(c39195Iiq);
            interfaceC44523Ky5 = c39195Iiq.A0U;
            if (interfaceC44523Ky5 != null) {
            }
        } else {
            if (l == null) {
                return;
            }
            if (c39195Iiq.A0l || c0x0 == null) {
                C22470AmA c22470AmA = (C22470AmA) C273418w.A0D(c39195Iiq.A0L);
                FbUserSession fbUserSession = this.A00;
                long jLongValue = l.longValue();
                C22470AmA.A00(EnumC26024CNy.COMPOSER_MEDIA_PICKER_ADD_BUTTON, EnumC26018CNs.ALBUM_VIEWER, threadKey, c22470AmA, "click", mediaResourceList.A00.size(), jLongValue);
                ((C27647CzI) C273418w.A0D(c39195Iiq.A0I)).A04(fbUserSession, threadKey, mediaResourceList, new C29680DwZ(c39195Iiq, 10), jLongValue);
                C39195Iiq.A01(c39195Iiq);
                interfaceC44523Ky5 = c39195Iiq.A0U;
                if (interfaceC44523Ky5 != null) {
                    interfaceC44523Ky5.A8K();
                    return;
                }
                return;
            }
            JQ3 jq3 = c39195Iiq.A0V;
            SwipeableMediaTrayContainerView.A01(jq3.A00, jq3.A01);
            c27647CzI = (C27647CzI) C273418w.A0D(c39195Iiq.A0I);
            contextA0B = AbstractC93734aB.A0B(c39195Iiq);
            c22368AkU = new C22368AkU(35, c0x0, threadKey, c39195Iiq, mediaResourceList);
            i = 9;
        }
        c27647CzI.A01(contextA0B, mediaResourceList, c0x0, threadKey, "MEDIA_PICKER", c22368AkU, new C29680DwZ(c39195Iiq, i));
        C39195Iiq.A01(c39195Iiq);
        interfaceC44523Ky5 = c39195Iiq.A0U;
        if (interfaceC44523Ky5 != null) {
        }
    }

    public void A01() {
        ReqContext reqContextA04 = C03H.A04("SwipeableMediaTrayPhotoGalleryFragment", 0);
        C39195Iiq c39195Iiq = this.A01;
        try {
            C37524HsJ c37524HsJ = c39195Iiq.A0a;
            if (!C18N.A0d(c37524HsJ.A0K).isEmpty()) {
                C39195Iiq.A03(c39195Iiq, (MediaResource) AbstractC93744aC.A0g(C18N.A0d(c37524HsJ.A0K), 0));
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        C39195Iiq c39195Iiq = this.A01;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableListA0d = C18N.A0d(c39195Iiq.A0a.A0K);
        ReqContext reqContextA04 = C03H.A04("SwipeableMediaTrayPhotoGalleryFragment", 0);
        try {
            InterfaceC44607KzR interfaceC44607KzR = c39195Iiq.A0Z;
            if (interfaceC44607KzR != null && !immutableListA0d.isEmpty()) {
                C273418w.A0C(((C205739pR) C273418w.A0D(c39195Iiq.A0G)).A00).markerStart(5505172);
                C41706Jm9 c41706Jm9 = c39195Iiq.A0X;
                if (c41706Jm9.A0J) {
                    boolean z = c41706Jm9.A0L;
                    InterfaceC44523Ky5 interfaceC44523Ky5 = c39195Iiq.A0U;
                    if (interfaceC44523Ky5 == null || interfaceC44523Ky5.BVS()) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG c4ggA0e = C18N.A0e(immutableListA0d);
                        while (c4ggA0e.hasNext()) {
                            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(c4ggA0e);
                            C5VS c5vsA00 = C5VS.A00();
                            C24750yX.A0F(mediaResourceA0q);
                            c5vsA00.A08(mediaResourceA0q);
                            c5vsA00.A09(C39195Iiq.A0r);
                            c5vsA00.A0Q = z ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
                            builder.add((Object) AbstractC93734aB.A0p(c5vsA00));
                        }
                        immutableListA0d = C1C4.A01(builder);
                    }
                    if (((C131626Ho) C272118f.A01(69506)).A00(fbUserSession)) {
                        if (c41706Jm9.A0J) {
                            boolean z2 = c41706Jm9.A0L;
                            AbstractC131636Hp.A00(z2);
                        } else {
                            AbstractC131636Hp.A00(z2);
                        }
                    }
                    interfaceC44607KzR.CTK(immutableListA0d);
                    MediaResourceSendSource mediaResourceSendSource = AbstractC93734aB.A0r(immutableListA0d, 0).A0Z;
                    if (mediaResourceSendSource == null) {
                        mediaResourceSendSource = MediaResourceSendSource.A03;
                    }
                    int size = immutableListA0d.size();
                    ((C40371pX) C273418w.A0D(c39195Iiq.A0A)).A00("Send media", C0RG.A03);
                    if (c39195Iiq.A0k != null) {
                        C7ZY c7zy = (C7ZY) C273418w.A0D(c39195Iiq.A0B);
                        String str = c39195Iiq.A0k;
                        String string = mediaResourceSendSource.toString();
                        String strA0i = C18P.A0i();
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c7zy.A00), "ls_media_click_send");
                        C37709HvM c37709HvM = new C37709HvM();
                        C37708HvL c37708HvL = new C37708HvL();
                        c37708HvL.A07("composer_session_id", strA0i);
                        c37709HvM.A02(c37708HvL, "client_data");
                        C37712HvP c37712HvP = new C37712HvP();
                        C37711HvO c37711HvO = new C37711HvO();
                        c37711HvO.A06("total_media_count", Long.valueOf(size));
                        c37712HvP.A02(c37711HvO, "client_data");
                        C37707HvK c37707HvK = new C37707HvK();
                        c37707HvK.A07("entry_point", string);
                        c37707HvK.A07("mime_type", null);
                        C37710HvN c37710HvN = new C37710HvN();
                        if (AbstractC36436HSr.A1Y(c37710HvN, c62112rgA0A, "type", null)) {
                            c62112rgA0A.A7h(c37709HvM, "session_id");
                            c62112rgA0A.A7h(c37712HvP, "total_media_count");
                            c62112rgA0A.A7h(c37710HvN, "thread");
                            AbstractC36435HSq.A1T(c62112rgA0A, str);
                            c62112rgA0A.A7h(c37707HvK, "media");
                            c62112rgA0A.Beo();
                        }
                    }
                    C39195Iiq.A01(c39195Iiq);
                    InterfaceC44523Ky5 interfaceC44523Ky52 = c39195Iiq.A0U;
                    if (interfaceC44523Ky52 != null) {
                        interfaceC44523Ky52.A8K();
                    }
                }
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}

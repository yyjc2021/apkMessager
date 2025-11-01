package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.8bq */
/* loaded from: classes5.dex */
public final class C179318bq implements InterfaceC22171Agz {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C1Ae A04;

    public C179318bq(C1Ae c1Ae) {
        this.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A03 = C273318u.A03(interfaceC76673fl, 66735);
        this.A02 = C273318u.A03(interfaceC76673fl, 68195);
        this.A00 = C273318u.A03(interfaceC76673fl, 83162);
        this.A01 = C273318u.A03(interfaceC76673fl, 81979);
    }

    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c181488gO, interfaceC187048r6, c0x0);
        ThreadSummary threadSummary = c181488gO.A05;
        ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
        String str = c181488gO.A03.A1f;
        boolean zA1X = C18N.A1X(C273418w.A09(this.A02), 36320811846878072L);
        boolean z = c181488gO.A0a;
        DSC dsc = new DSC(c0x0, fbUserSession, c41681s6, threadKey, this, c181488gO, str);
        C22472AmC c22472AmC = new C22472AmC(21, c181488gO, this, fbUserSession);
        C24695Bjw c24695Bjw = new C24695Bjw();
        c24695Bjw.A00 = fbUserSession;
        c24695Bjw.A02 = threadKey;
        c24695Bjw.A01 = interfaceC187048r6;
        c24695Bjw.A06 = zA1X;
        c24695Bjw.A05 = z;
        c24695Bjw.A03 = dsc;
        c24695Bjw.A04 = c22472AmC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24695Bjw;
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
        ThreadKey threadKey;
        C24750yX.A0I(fbUserSession, c181488gO);
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
            return;
        }
        A28 a28 = (A28) C273418w.A0D(this.A03);
        long j = threadKey.A04;
        C28051Cd c28051CdA00 = ((C29071Hm) C273418w.A0D(a28.A06)).A00("shared_album_mustache_nux_impression_count");
        TreeMap treeMapAmS = C273418w.A0B(a28.A03).AmS(c28051CdA00);
        String strValueOf = String.valueOf(j);
        Object obj = treeMapAmS.get(c28051CdA00.A06(strValueOf));
        int iA01 = obj == null ? 0 : AnonymousClass001.A01(obj);
        C48c c48cA0A = C273418w.A0A(a28.A03);
        c48cA0A.Ck8(C18O.A0K(((C29071Hm) C273418w.A0D(a28.A06)).A00("shared_album_mustache_nux_impression_count"), strValueOf), iA01 + 1);
        c48cA0A.commit();
        C22470AmA.A04(EnumC26024CNy.MUSTACHE_NUX, threadKey, (C22470AmA) C273418w.A0D(a28.A04), "impression", "none", 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0030  */
    @Override // p000X.InterfaceC22171Agz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        ImageAttachmentData imageAttachmentData;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c181488gO, 1);
        List list = c181488gO.A0R;
        if (list.size() > 1 && (imageAttachmentData = (ImageAttachmentData) AbstractC12100Xa.A0V(list)) != null && imageAttachmentData.A09 != null) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    MediaResource mediaResource = ((ImageAttachmentData) it.next()).A09;
                    if (mediaResource != null && mediaResource.A03()) {
                        break;
                    }
                }
                if (c181488gO.A04.A02("shared_album_message_nux_eligibility")) {
                    A28 a28 = (A28) C273418w.A0D(this.A03);
                    if (C273418w.A0B(a28.A03).AmS(((C29071Hm) C273418w.A0D(a28.A06)).A00("shared_album_mustache_nux_impression_count")).size() <= C18N.A08(C273418w.A09(a28.A05), 36602286823184551L)) {
                        return true;
                    }
                }
            } else if (c181488gO.A04.A02("shared_album_message_nux_eligibility")) {
            }
        }
        return false;
    }
}

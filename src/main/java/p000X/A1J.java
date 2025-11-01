package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A1J {
    public static final void A00(C137236bs c137236bs, String str, String str2, String str3, int i, long j, boolean z, boolean z2, boolean z3) throws ExecutionException, InterruptedException, TimeoutException {
        AnonymousClass813 anonymousClass813 = new AnonymousClass813();
        anonymousClass813.A03(str);
        anonymousClass813.A04(str3);
        anonymousClass813.A01(C18P.A06(str2));
        anonymousClass813.A02(str2 != null ? AbstractC18180ln.A0g(str2) : null);
        AbstractC93744aC.A12(14, anonymousClass813, z);
        anonymousClass813.A00 = i;
        new C29698Dwr(j, 7).invoke(anonymousClass813);
        AbstractC93744aC.A12(13, anonymousClass813, z2);
        AbstractC93744aC.A12(15, anonymousClass813, z3);
        AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass813));
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(final FbUserSession fbUserSession, C113775Vj c113775Vj, final C137236bs c137236bs, C8AN c8an, final C80L c80l, final String str, List list, Map map, final Function1 function1, int i) throws ExecutionException, InterruptedException, TimeoutException {
        String str2;
        C5VO c5vo;
        C143026mR c143026mR;
        C18O.A1M(fbUserSession, 0, str);
        Object obj = map.get(C1296468p.A00);
        Integer num = null;
        if ((obj instanceof C143026mR) && (c143026mR = (C143026mR) obj) != null) {
            num = c143026mR.A00;
        }
        boolean zA1W = C18O.A1W(num, C0RG.A01);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BTL btl = (BTL) it.next();
            List list2 = (List) btl.A02;
            MediaResource mediaResource = (MediaResource) AbstractC12100Xa.A0V(list2);
            if (mediaResource == null || (c5vo = mediaResource.A0R) == null) {
                str2 = XplatRemoteAsset.UNKNOWN;
            } else {
                int iOrdinal = c5vo.ordinal();
                if (iOrdinal == 0 || iOrdinal == 10) {
                    str2 = "image";
                } else if (iOrdinal == 1) {
                    str2 = "video";
                }
            }
            int size = list2.size();
            Iterator it2 = list2.iterator();
            long j = 0;
            while (it2.hasNext()) {
                j += AbstractC93734aB.A0q(it2).A07;
            }
            String str3 = btl.A00;
            MediaResource mediaResource2 = (MediaResource) AbstractC12100Xa.A0V(list2);
            boolean zA1W2 = mediaResource2 != null ? C18O.A1W(mediaResource2.A0Q, EnumC113715Vc.A04) : false;
            if (str2.equals("video")) {
                A00(c137236bs, str2, str3, str, size, j, AnonymousClass001.A1S(((MediaResource) AbstractC12100Xa.A0U(list2)).A0F), zA1W2, zA1W);
            } else {
                A00(c137236bs, str2, str3, str, size, j, false, zA1W2, zA1W);
            }
        }
        C199619c7 c199619c7 = new C199619c7();
        c199619c7.A00 = c137236bs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            C02M.A05("MediaResourceToMessageAdapter.adaptV2", 1917866563);
            ArrayList arrayListA1S = AnonymousClass177.A1S(list);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                BTL btl2 = (BTL) it3.next();
                AnonymousClass469 anonymousClass469A00 = C8AN.A00(c8an);
                String str4 = btl2.A00;
                C137236bs c137236bs2 = c199619c7.A00;
                C24750yX.A0G(c137236bs2, 0);
                C9WJ c9wj = new C9WJ();
                c9wj.A01(str4 != null ? str4.hashCode() : 0);
                AbstractC167517se.A02(c137236bs2, new C1516673t(c9wj));
                HK8 hk8 = new HK8(anonymousClass469A00, c8an, str4, 27);
                AnonymousClass469 anonymousClass469A002 = C8AN.A00(c8an);
                C24750yX.A0G(anonymousClass469A002, 2);
                List list3 = (List) btl2.A02;
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(list3);
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    arrayListA1S2.add(hk8.invoke(it4.next()));
                }
                C2AH c2ahA02 = C2AA.A02(new C187268rU(btl2, 6), C1E6.A00(arrayListA1S2), anonymousClass469A002);
                C8t4 c8t4 = new C8t4();
                c8t4.A01 = fbUserSession;
                c8t4.A03 = c199619c7;
                c8t4.A02 = c113775Vj;
                c8t4.A00 = i;
                c8t4.A04 = map;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1S.add(C2AA.A02(c8t4, c2ahA02, C8AN.A00(c8an)));
            }
            C02M.A00(-312679684);
            Iterator it5 = arrayListA1S.iterator();
            while (it5.hasNext()) {
                C1E6.A0D(new C4LW(c137236bs, this, str, function1) { // from class: X.8t2
                    public final String A00;
                    public final WeakReference A01;
                    public final Function1 A02;
                    public final /* synthetic */ A1J A03;

                    {
                        this.A03 = this;
                        this.A00 = str;
                        this.A02 = function1;
                        this.A01 = AbstractC93734aB.A1C(c137236bs);
                    }

                    @Override // p000X.C4LW
                    public void onFailure(Throwable th) {
                        C24750yX.A0G(th, 0);
                        this.A02.invoke(th);
                        C18960nH.A0R("MediaMessageSendHelper", th, "Failed to adapt media resources to a message builder.");
                    }

                    @Override // p000X.C4LW
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj2) {
                        C137236bs c137236bs3;
                        AbstractC187598s8 abstractC187598s8 = (AbstractC187598s8) obj2;
                        if (abstractC187598s8 == null || (c137236bs3 = (C137236bs) this.A01.get()) == null) {
                            return;
                        }
                        AbstractC167517se.A02(c137236bs3, AbstractC1519979g.A00(abstractC187598s8, this.A00, null));
                    }
                }, (ListenableFuture) it5.next());
            }
            C1E6.A0D(new C4LW(fbUserSession, c137236bs, this, c80l, function1) { // from class: X.8t3
                public final FbUserSession A00;
                public final C80L A01;
                public final WeakReference A02;
                public final Function1 A03;
                public final /* synthetic */ A1J A04;

                {
                    this.A04 = this;
                    this.A00 = fbUserSession;
                    this.A01 = c80l;
                    this.A03 = function1;
                    this.A02 = AbstractC93734aB.A1C(c137236bs);
                }

                @Override // p000X.C4LW
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    WeakReference weakReference = this.A02;
                    C80L c80l2 = this.A01;
                    this.A03.invoke(th);
                    C18960nH.A0R("MediaMessageSendHelper", th, "Failed to adapt media resources to message builders.");
                    C137236bs c137236bs3 = (C137236bs) weakReference.get();
                    if (c137236bs3 != null) {
                        C24750yX.A0G(c80l2, 0);
                        AbstractC167517se.A02(c137236bs3, new ComposeMessageUserFlowEvent(c80l2, C0RG.A0N, C0RG.A00));
                    }
                }

                @Override // p000X.C4LW
                public /* bridge */ /* synthetic */ void onSuccess(Object obj2) {
                    List list4 = (List) obj2;
                    if (list4 != null && (!(list4 instanceof Collection) || !list4.isEmpty())) {
                        Iterator it6 = list4.iterator();
                        while (it6.hasNext()) {
                            if (it6.next() == null) {
                                return;
                            }
                        }
                    }
                    C137236bs c137236bs3 = (C137236bs) this.A02.get();
                    if (c137236bs3 != null) {
                        AbstractC167517se.A02(c137236bs3, AnonymousClass814.A00(this.A01));
                    }
                }
            }, C1E6.A00(arrayListA1S));
        } catch (Throwable th) {
            C02M.A00(-532109207);
            throw th;
        }
    }
}

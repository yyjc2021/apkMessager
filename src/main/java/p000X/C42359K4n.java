package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.stickers.model.Sticker;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.K4n, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42359K4n implements C4G2 {

    /* renamed from: $t */
    public final int f2363$t;
    public final Object A00;
    public final Object A01;

    public C42359K4n(Object obj, Object obj2, int i) {
        this.f2363$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        if (this.f2363$t == 0) {
            C46912MWa c46912MWa = (C46912MWa) obj2;
            C45148LTc c45148LTc = (C45148LTc) this.A00;
            c45148LTc.A01.removeFooterView(c45148LTc.A00);
            AbstractC17590kg.A00(c45148LTc.A04, 1100593971);
            C18N.A0I(c45148LTc.A0G).DBI(C45148LTc.class.getName(), c46912MWa.toString());
            C18960nH.A0C(C45148LTc.class, "Loading of messenger pay history items with params %s failed with %s", obj, c46912MWa.toString());
            AbstractC48732NOf.A04((FbUserSession) this.A01, c46912MWa.A00, c45148LTc.getContext());
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        InterfaceC44608KzS interfaceC44608KzS;
        int i;
        C39196Iiu c39196Iiu;
        switch (this.f2363$t) {
            case 0:
                return;
            case 1:
                interfaceC44608KzS = (InterfaceC44608KzS) this.A01;
                i = 3;
                interfaceC44608KzS.DJN(i);
                return;
            case 2:
                C40163J3c c40163J3c = (C40163J3c) obj;
                J2N j2n = (J2N) obj2;
                boolean zA0V = C24750yX.A0V(c40163J3c, j2n);
                C39196Iiu c39196Iiu2 = (C39196Iiu) this.A01;
                C41954JsP c41954JsP = (C41954JsP) C273418w.A0D(c39196Iiu2.A09);
                ImmutableList immutableList = j2n.A00;
                C24750yX.A0B(immutableList);
                String str = c40163J3c.A01;
                C24750yX.A0B(str);
                String str2 = c41954JsP.A00;
                if (str2 != null) {
                    C40593JKj c40593JKj = (C40593JKj) C273418w.A0D(c41954JsP.A02);
                    Integer num = C0RG.A01;
                    int size = immutableList.size();
                    int iA00 = C41954JsP.A00(immutableList);
                    C41954JsP.A02(c41954JsP);
                    int i2 = 0;
                    if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            Sticker sticker = (Sticker) it.next();
                            C273418w.A0G(c41954JsP.A04);
                            if (C174048Ar.A00(sticker) && (i2 = i2 + 1) < 0) {
                                AbstractC16250gj.A1K();
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                    C24750yX.A0G(num, zA0V ? 1 : 0);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40593JKj.A00), C18M.A00(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                    C37668Huh c37668Huh = new C37668Huh();
                    c37668Huh.A06("page_number", C18O.A0Z());
                    c37668Huh.A06("total_pages", 1L);
                    AbstractC36438HSt.A1G(c37668Huh, size);
                    c37668Huh.A06("total_avatar_stickers", C18N.A0l(iA00));
                    c37668Huh.A06("total_instant_avatar_stickers", C18N.A0l(i2));
                    if (AbstractC36436HSr.A1Y(c37668Huh, c62112rgA0A, "search_query", str)) {
                        AbstractC42029Ju9.A03(c37668Huh, c62112rgA0A, num, str2);
                        c62112rgA0A.Beo();
                    }
                }
                Iterator<E> it2 = immutableList.iterator();
                int i3 = 0;
                while (it2.hasNext()) {
                    Sticker sticker2 = (Sticker) it2.next();
                    String strA00 = sticker2.A00();
                    if (strA00 == null || strA00.length() <= 0) {
                        C273418w.A0G(c39196Iiu2.A0C);
                        C174048Ar.A00(sticker2);
                    } else {
                        i3++;
                    }
                }
                c39196Iiu2.A00 = i3;
                if (!j2n.A00.isEmpty()) {
                    c39196Iiu2.A0N.A0g(C5VY.A05);
                    return;
                }
                StickerGridView stickerGridView = c39196Iiu2.A0N;
                Context context = c39196Iiu2.getContext();
                stickerGridView.A0a(null, C18N.A0t(context, 2132032696), context.getString(2132032700));
                return;
            case 3:
                J2O j2o = (J2O) obj2;
                C24750yX.A0G(j2o, 1);
                c39196Iiu = (C39196Iiu) this.A01;
                c39196Iiu.A0R = j2o.A00;
                C39196Iiu.A02((FbUserSession) this.A00, c39196Iiu);
                return;
            case 4:
                FWB fwb = (FWB) obj2;
                C24750yX.A0G(fwb, 1);
                c39196Iiu = (C39196Iiu) this.A01;
                c39196Iiu.A0S = ImmutableList.copyOf((Collection) fwb.A01);
                c39196Iiu.A0W = fwb.A00;
                C39196Iiu.A02((FbUserSession) this.A00, c39196Iiu);
                return;
            case 5:
                interfaceC44608KzS = (InterfaceC44608KzS) this.A01;
                i = 1;
                interfaceC44608KzS.DJN(i);
                return;
            default:
                ((J8U) this.A01).A01(new JS7(JFR.A00(((FWB) obj2).A01), ImmutableList.m410of(), null));
                return;
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        if (this.f2363$t == 0) {
            C45148LTc c45148LTc = (C45148LTc) this.A00;
            if (c45148LTc.A01.getFooterViewsCount() == 0) {
                c45148LTc.A01.addFooterView(c45148LTc.A00, null, false);
                AbstractC17590kg.A00(c45148LTc.A04, 1245225188);
            }
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        switch (this.f2363$t) {
            case 0:
                C45148LTc c45148LTc = (C45148LTc) this.A00;
                c45148LTc.A06 = (MessengerPayHistoryLoaderResult) obj2;
                C45148LTc.A02(c45148LTc);
                return;
            case 1:
            default:
                return;
            case 2:
                C40163J3c c40163J3c = (C40163J3c) obj;
                J2N j2n = (J2N) obj2;
                C24750yX.A0I(c40163J3c, j2n);
                ImmutableList immutableList = j2n.A00;
                boolean zIsEmpty = immutableList.isEmpty();
                C39196Iiu c39196Iiu = (C39196Iiu) this.A01;
                if (zIsEmpty) {
                    StickerGridView stickerGridView = c39196Iiu.A0N;
                    Context context = c39196Iiu.getContext();
                    stickerGridView.A0a(null, C18N.A0t(context, 2132032698), context.getString(2132032700));
                    return;
                }
                StickerGridView stickerGridView2 = c39196Iiu.A0N;
                String string = c39196Iiu.getContext().getString(2132032700);
                String str = c40163J3c.A01;
                C37489Hrk c37489Hrk = stickerGridView2.A05;
                if (c37489Hrk == null) {
                    throw AnonymousClass001.A0O();
                }
                stickerGridView2.A0i(immutableList, string, str, c37489Hrk.A0K);
                stickerGridView2.A0g(C5VY.A05);
                return;
        }
    }
}

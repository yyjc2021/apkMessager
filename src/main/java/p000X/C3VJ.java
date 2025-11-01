package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.common.ZeroTrafficEnforcementConfig;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.3VJ */
/* loaded from: classes2.dex */
public final class C3VJ implements C4LW {

    /* renamed from: $t */
    public final int f328$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public C3VJ(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i) {
        this.f328$t = i;
        this.A00 = obj3;
        this.A03 = obj4;
        this.A05 = str;
        this.A02 = obj2;
        this.A04 = str2;
        this.A01 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f328$t) {
            case 0:
                C18960nH.A08(C32190F4p.class, ECE.A00(312), th, C18N.A1Z());
                ((AbstractC62992t9) this.A03).setException(th);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C70073Jb c70073Jb = (C70073Jb) this.A03;
                NOi nOi = c70073Jb.A04;
                NOi.A04(nOi, this.A05, nOi.A00);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("FetchQuickPromotions query failed for interstitial id: ");
                Object obj = this.A02;
                C18960nH.A0Q("InterstitialFetcher", th, AnonymousClass001.A0b(obj, sbA0k));
                if (!(th instanceof C123815sG) && !(th instanceof C32L) && !(th instanceof LGD)) {
                    NOi.A02(nOi, AnonymousClass001.A0Z(obj, "fetch_quick_promotions_for_controller_failed_for_", AnonymousClass001.A0k()), nOi.A00);
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c70073Jb.A03)).ACl(AnonymousClass001.A0Z(obj, "fetch_quick_promotions_for_controller_failed_for_", AnonymousClass001.A0k()), 533400802);
                    interfaceC09250JqACl.CxF(th);
                    interfaceC09250JqACl.report();
                    break;
                }
                break;
            default:
                C3I2 c3i2 = (C3I2) this.A02;
                U8U u8u = c3i2.A00;
                C56664SNv c56664SNv = new C56664SNv(c3i2.A01);
                c56664SNv.A00 = null;
                c56664SNv.A01 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                u8u.AOu(c56664SNv);
                C3IV c3iv = (C3IV) this.A00;
                c3iv.A04.get();
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (!C30451Nw.A01(fbUserSession)) {
                    ((C41791sH) c3iv.A01.get()).A03(fbUserSession, (C1O2) this.A03, null, this.A05, this.A04, th, false);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        AbstractC62992t9 abstractC62992t9;
        Throwable thA0T;
        FetchThreadResult fetchThreadResult;
        MessagesCollection messagesCollection;
        Class<C32190F4p> cls;
        String str;
        HT4 ht4A0J;
        ImmutableList immutableListA0c;
        String strA0t;
        switch (this.f328$t) {
            case 0:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult == null) {
                    abstractC62992t9 = (AbstractC62992t9) this.A03;
                    thA0T = AnonymousClass001.A0R("No result returned");
                } else {
                    if (operationResult.success && (fetchThreadResult = (FetchThreadResult) operationResult.A0A()) != null && (messagesCollection = fetchThreadResult.A03) != null) {
                        C4GG it = messagesCollection.A01.iterator();
                        while (it.hasNext()) {
                            Message message = (Message) it.next();
                            if (TextUtils.equals(this.A05, message.A1f)) {
                                ImmutableList immutableList = message.A10;
                                immutableList.size();
                                if (!immutableList.isEmpty()) {
                                    C32190F4p c32190F4p = (C32190F4p) this.A00;
                                    ImmutableList immutableListA0E = c32190F4p.A01.A0E(message);
                                    if (!immutableListA0E.isEmpty()) {
                                        ImageAttachmentData imageAttachmentData = (ImageAttachmentData) C18N.A0p(immutableListA0E);
                                        C69613Gn c69613Gn = new C69613Gn();
                                        Uri uri = imageAttachmentData.A06.A02;
                                        if (uri != null) {
                                            List list = c69613Gn.A00;
                                            C2F8 c2f8 = new C2F8();
                                            c2f8.A02 = uri;
                                            c2f8.A06 = C8AF.A01(720, AppLinksTransportProvider.DATAX_OUTGOING_MTU);
                                            list.add(c2f8.A04());
                                        }
                                        C2CD c2cd = (C2CD) AbstractC53412Zr.A09(c69613Gn.A00, null);
                                        String str2 = imageAttachmentData.A0C;
                                        if (str2 != null) {
                                            ListenableFuture listenableFutureA03 = c32190F4p.A02.A03((FbUserSession) this.A02, C32190F4p.A03, c2cd, str2);
                                            C31041Qx c31041Qx = new C31041Qx(ImmutableList.copyOf(new ListenableFuture[]{listenableFutureA03}), true);
                                            CallableC56303Rzv callableC56303Rzv = new CallableC56303Rzv(c69613Gn, listenableFutureA03, 1);
                                            C0M4 c0m4 = c32190F4p.A00;
                                            C1E6.A0C(c0m4, new C59394Tnb(imageAttachmentData, this, 6), c31041Qx.A01(callableC56303Rzv, C18N.A14(c0m4)));
                                            break;
                                        } else {
                                            cls = C32190F4p.class;
                                            str = "No fb id present in image attachment data";
                                        }
                                    } else {
                                        cls = C32190F4p.class;
                                        str = "Message returned empty image attachment list";
                                    }
                                    C18960nH.A02(cls, str);
                                    break;
                                } else {
                                    C18960nH.A02(C32190F4p.class, "Message attachment list is empty");
                                }
                            }
                        }
                    }
                    C18960nH.A02(C32190F4p.class, "Failed to find image for message");
                    abstractC62992t9 = (AbstractC62992t9) this.A03;
                    thA0T = AnonymousClass001.A0T("Failed to find image for message");
                }
                abstractC62992t9.setException(thA0T);
                break;
            case 1:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                C70073Jb c70073Jb = (C70073Jb) this.A03;
                NOi nOi = c70073Jb.A04;
                NOi.A04(nOi, this.A05, nOi.A00);
                N1k n1k = (N1k) this.A00;
                if (n1k != null) {
                    List<C49529Nq3> listA00 = C49529Nq3.A05.A00(graphQLResult);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    if (listA00 != null) {
                        for (C49529Nq3 c49529Nq3 : listA00) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            C45923LmV c45923LmV = c49529Nq3.A03;
                            if (c45923LmV != null && (ht4A0J = C18N.A0J(c45923LmV, C58462jc.class, 994220080, 783863446)) != null && (immutableListA0c = ht4A0J.A0c(96356950, C119115jC.class, 627135294)) != null) {
                                Iterator<E> it2 = immutableListA0c.iterator();
                                while (it2.hasNext()) {
                                    C58462jc c58462jcB28 = ((C119115jC) it2.next()).B28();
                                    if (c58462jcB28 != null && (strA0t = c58462jcB28.A0t(1962741303)) != null) {
                                        linkedHashSet.add(C18O.A0c(strA0t));
                                    }
                                }
                            }
                            String str3 = c49529Nq3.A04;
                            if (str3 != null) {
                                linkedHashMapA10.put(str3, linkedHashSet);
                            }
                        }
                    }
                    Iterator itA0t = C18O.A0t(linkedHashMapA10);
                    while (itA0t.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(itA0t);
                        n1k.A01("FETCH_COMPLETE", this.A04, C18O.A0x(Property.SYMBOL_Z_ORDER_SOURCE, "interstitial_fetcher"), (Set) linkedHashMapA10.get(strA0h), Long.parseLong(strA0h));
                    }
                }
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Object obj2 = this.A02;
                String str4 = this.A04;
                List listA002 = C49529Nq3.A05.A00(graphQLResult);
                if (listA002 == null) {
                    C18960nH.A0E("InterstitialFetcher", AnonymousClass001.A0Z(obj2, "Could not parse results FetchQuickPromotions query for interstitial id: ", AnonymousClass001.A0k()));
                } else {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA002);
                    for (Object obj3 : listA002) {
                        C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.interstitial.api.InterstitialResult");
                        arrayListA1R.add(obj3);
                    }
                    ((C58342jQ) C273418w.A0D(c70073Jb.A02)).A0b(fbUserSession, str4, arrayListA1R);
                }
                NOi.A00(nOi, nOi.A00);
                break;
            default:
                ZeroToken zeroToken = (ZeroToken) obj;
                C3I2 c3i2 = (C3I2) this.A02;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                String str5 = zeroToken.A09;
                String str6 = zeroToken.A0A;
                String str7 = zeroToken.A0B;
                String str8 = zeroToken.A0C;
                String str9 = zeroToken.A0E;
                ImmutableSet immutableSet = zeroToken.A08;
                C24750yX.A0G(immutableSet, 0);
                C59351Tmn c59351Tmn = new C59351Tmn();
                Iterator<E> it3 = immutableSet.iterator();
                C24750yX.A0C(it3);
                while (it3.hasNext()) {
                    c59351Tmn.A01(it3.next());
                }
                String str10 = zeroToken.A0F;
                String str11 = zeroToken.A0G;
                String str12 = zeroToken.A0H;
                String str13 = zeroToken.A0J;
                int i = zeroToken.A00;
                C30441Nv c30441NvA02 = AbstractC41861sQ.A02(zeroToken.A05);
                C30441Nv c30441NvA022 = AbstractC41861sQ.A02(zeroToken.A04);
                String str14 = zeroToken.A0M;
                String str15 = zeroToken.A0K;
                String str16 = zeroToken.A0L;
                int i2 = zeroToken.A01;
                C30441Nv c30441NvA00 = AbstractC69103Ei.A00(zeroToken.A06);
                ZeroTrafficEnforcementConfig zeroTrafficEnforcementConfig = zeroToken.A03;
                C30441Nv c30441NvA002 = AbstractC69103Ei.A00(zeroTrafficEnforcementConfig.mSubnetsWhiteList);
                long j = (long) (zeroTrafficEnforcementConfig.mPassRate * 100.0d);
                boolean z = zeroTrafficEnforcementConfig.mTorqueEnabled;
                C3LK c3lk = new C3LK();
                c3lk.A01 = c30441NvA002;
                c3lk.A00 = j;
                c3lk.A02 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C72403Ug c72403Ug = new C72403Ug();
                c72403Ug.A08 = str5;
                c72403Ug.A0H = str15;
                c72403Ug.A0G = str13;
                c72403Ug.A09 = str6;
                c72403Ug.A0B = str8;
                c72403Ug.A0A = str7;
                c72403Ug.A07 = c59351Tmn;
                c72403Ug.A05 = c30441NvA02;
                c72403Ug.A04 = c30441NvA022;
                c72403Ug.A0J = str14;
                c72403Ug.A0F = str12;
                c72403Ug.A0E = str11;
                c72403Ug.A01 = i;
                c72403Ug.A02 = i2;
                c72403Ug.A0I = str16;
                c72403Ug.A0D = str10;
                c72403Ug.A0C = str9;
                c72403Ug.A03 = c3lk;
                c72403Ug.A06 = c30441NvA00;
                c72403Ug.A00 = 84600;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                U8U u8u = c3i2.A00;
                C56664SNv c56664SNv = new C56664SNv(c3i2.A01);
                c56664SNv.A00 = c72403Ug;
                c56664SNv.A01 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                u8u.AOu(c56664SNv);
                C3IV c3iv = (C3IV) this.A00;
                c3iv.A04.get();
                if (!C30451Nw.A01(fbUserSession2)) {
                    ((C41791sH) c3iv.A01.get()).A02(fbUserSession2, zeroToken, (C1O2) this.A03, null, this.A05, null, false);
                    break;
                }
                break;
        }
    }
}

package p000X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.callinfo.gen.UserProfilesReadCallback;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerPack;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8yd */
/* loaded from: classes5.dex */
public final class C190818yd implements C4LW {

    /* renamed from: $t */
    public final int f588$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C190818yd(int i, Object obj, Object obj2, Object obj3) {
        this.f588$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws Throwable {
        switch (this.f588$t) {
            case 0:
                C24750yX.A0G(th, 0);
                throw th;
            case 1:
            default:
                return;
            case 2:
                AbstractC171517zU.A00 = null;
                ((Function0) this.A00).invoke();
                return;
            case 3:
                C24750yX.A0G(th, 0);
                ((C1738389u) this.A02).A06.ATZ(th);
                return;
            case 4:
                C24750yX.A0G(th, 0);
                EffectItem effectItem = (EffectItem) this.A01;
                if (effectItem != null) {
                    ((InterfaceC22103Afl) this.A00).C1d(effectItem, th);
                }
                C175698Hy c175698Hy = (C175698Hy) this.A02;
                LinkedBlockingQueue linkedBlockingQueue = c175698Hy.A07;
                linkedBlockingQueue.remove();
                if (linkedBlockingQueue.isEmpty()) {
                    return;
                }
                C175698Hy.A01(c175698Hy);
                return;
            case 5:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A03("OrcaCallInfoStore", AbstractC22351AkC.A00(306), th, new Object[0]);
                return;
            case 6:
                C24750yX.A0G(th, 0);
                C134906Um c134906Um = ((C134896Ul) this.A02).A0K;
                c134906Um.A00.A04((FbUserSession) this.A00, (User) this.A01, "view_people");
                C18960nH.A0R("MessengerContactRowMenuHelper", th, " shouldOpenAdvancedCryptOneToOneThreadAsync in openThreadView failed to fetch if the thread is ACT 1:1");
                return;
            case 7:
                C24750yX.A0G(th, 0);
                C78353kW c78353kW = C78343kV.A03;
                c78353kW.A05("RtcInitializer", "Async engine init exception", new Object[0]);
                ((InterfaceC22176Ah4) this.A01).C31(th);
                AbstractC78323kT.A00(EnumC78313kS.A0Z, null, null, null, C18O.A0x("exception", th.toString()));
                c78353kW.A06("RtcInitializer", "Async engine init failed", th);
                C17000jT.A04(Thread.currentThread(), th);
                return;
            case 8:
                AbstractC165617oR.A0W(th).A02(C176478Lv.__redex_internal_original_name, "Failed to fetch ThreadSummary for thread %s", th, (ThreadKey) this.A01);
                return;
            case 9:
                C18960nH.A0K("StickerDrawable", "Error loading sticker %s", th, ((C82W) this.A02).A06);
                return;
            case 10:
                ((AbstractC62992t9) this.A01).set(new C27201CqW(C18N.A0c(), null));
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:376:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws IOException {
        ThreadKey threadKey;
        List<C03R> list;
        Object obj2;
        SK6 sk6;
        ThreadKey threadKey2;
        LinkedBlockingQueue linkedBlockingQueue;
        switch (this.f588$t) {
            case 0:
                BTM btm = (BTM) obj;
                String strA0i = C18P.A0i();
                if (btm == null || (list = (List) btm.A00) == null) {
                    return;
                }
                Message message = (Message) this.A00;
                C273418w c273418w = (C273418w) this.A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (C03R c03r : list) {
                    C8Y3 c8y3 = new C8Y3();
                    c8y3.A0B = (String) c03r.first;
                    c8y3.A07 = (Double) c03r.second;
                    c8y3.A03 = C8Y4.DEFAULT_QUICK_REPLY;
                    c8y3.A02 = C8Y2.TEXT;
                    c8y3.A04 = message.A0V;
                    c8y3.A01 = QuickReplyLoggingType.A07;
                    c8y3.A08 = strA0i;
                    c8y3.A0C = ((C96Q) C273418w.A0D(c273418w)).A02;
                    arrayListA1R.add(new QuickReplyItem(c8y3));
                }
                C137466cK c137466cK = C137466cK.A02;
                ((Function1) this.A02).invoke(new C137466cK(message.A0V, ImmutableList.copyOf((Collection) arrayListA1R)));
                return;
            case 1:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                Context context = (Context) this.A01;
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(mediaResource.A0G, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        try {
                            if (assetFileDescriptorOpenAssetFileDescriptor.getLength() > 209715200) {
                                assetFileDescriptorOpenAssetFileDescriptor.close();
                                C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
                                c23061AwOA0b.A0M(2132022773);
                                c23061AwOA0b.A0J(C18O.A0f(context, 200L, 2132022772));
                                c23061AwOA0b.A09(null);
                                c23061AwOA0b.A0K(false);
                                c23061AwOA0b.A03();
                                return;
                            }
                            assetFileDescriptorOpenAssetFileDescriptor.close();
                        } finally {
                        }
                    }
                } catch (FileNotFoundException unused) {
                }
                ((EBB) this.A00).Cv7(C5QV.A0X, ImmutableList.m411of((Object) mediaResource), "file");
                return;
            case 2:
                HT4 ht4 = (HT4) obj;
                C24750yX.A0G(ht4, 0);
                HT4 ht4A0J = C18N.A0J(ht4, C9FL.class, 662236313, -284572443);
                if (ht4A0J == null) {
                    AbstractC171517zU.A00 = null;
                    ((Function0) this.A00).invoke();
                    return;
                }
                String strA0t = ht4A0J.A0t(-233172377);
                String strA0t2 = ht4A0J.A0t(480400555);
                int intValue = ht4A0J.getIntValue(-854983313);
                String strA0t3 = ht4A0J.A0t(-1551602195);
                String strA0t4 = ht4A0J.A0t(-350077723);
                int intValue2 = ht4A0J.getIntValue(-721769431);
                Integer numValueOf = Integer.valueOf(intValue);
                Integer numValueOf2 = Integer.valueOf(intValue2);
                Context context2 = (Context) this.A01;
                String strA00 = AbstractC171517zU.A00(context2, intValue);
                String strA002 = AbstractC171517zU.A00(context2, intValue2);
                C9HG c9hg = new C9HG();
                c9hg.A06 = strA0t;
                c9hg.A07 = strA0t2;
                c9hg.A01 = numValueOf;
                c9hg.A03 = strA0t3;
                c9hg.A04 = strA0t4;
                c9hg.A00 = numValueOf2;
                c9hg.A05 = strA00;
                c9hg.A02 = strA002;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC171517zU.A00 = c9hg;
                ((Function0) this.A00).invoke();
                C272118f.A01(66947);
                if (strA0t == null || !((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36323148307910616L, false)) {
                    return;
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("recommendedUserId", strA0t);
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9FN.class, "MSGUpdateRecommendedUser", null, null, "fbandroid", -1293430404, 0, 1348648870L, 1348648870L, false, true));
                FbUserSession fbUserSessionA0K = C18P.A0K();
                FbInjector.A00();
                C1E6.A0E(new H8A(3), AbstractC93744aC.A0T(fbUserSessionA0K, c99824lLA02), AbstractC93734aB.A1F(16437));
                return;
            case 3:
                List list2 = (List) obj;
                Long l = null;
                if (list2 != null) {
                    l = (Long) C18N.A0p(list2);
                    obj2 = list2.get(1);
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof SK6) || (sk6 = (SK6) obj2) == null || C18N.A04(sk6) <= 0 || (threadKey2 = (ThreadKey) this.A00) == null) {
                    return;
                }
                C1738389u c1738389u = (C1738389u) this.A02;
                if (threadKey2.equals(c1738389u.A07)) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator it = AbstractC26654ChO.A00.A02(c1738389u.A00, c1738389u.A07, null, sk6, c1738389u.A0A, l).iterator();
                    while (it.hasNext()) {
                        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) it.next();
                        boolean z = interfaceC164647mX instanceof C5WZ;
                        if (!z && !(interfaceC164647mX instanceof C113945We)) {
                            C18P.A0X().ACl(AbstractC10760Rg.A0Z("Unexpected media type: ", C03T.A00(interfaceC164647mX.getClass())), 817892050).report();
                        } else if (z) {
                            if (!((C5WZ) interfaceC164647mX).A01.isEmpty()) {
                                builder.add((Object) SharedMedia.A03(threadKey2, interfaceC164647mX, null, 0));
                            }
                        } else if (!(interfaceC164647mX instanceof C113945We) || ((C113945We) interfaceC164647mX).A00 != null) {
                            builder.add((Object) SharedMedia.A03(threadKey2, interfaceC164647mX, null, 0));
                        }
                    }
                    ((ExecutorService) this.A01).submit(new RunnableC21607ATf(c1738389u, threadKey2, builder.build().reverse()));
                    return;
                }
                return;
            case 4:
                EffectItem effectItem = (EffectItem) this.A01;
                if (!(obj instanceof C52788PtO)) {
                    if (effectItem != null) {
                    }
                    C175698Hy c175698Hy = (C175698Hy) this.A02;
                    linkedBlockingQueue = c175698Hy.A07;
                    linkedBlockingQueue.remove();
                    if (linkedBlockingQueue.isEmpty()) {
                        C175698Hy.A01(c175698Hy);
                        return;
                    }
                    return;
                }
                C44896LAu c44896LAu = new C44896LAu(effectItem);
                c44896LAu.A0F = (C52788PtO) obj;
                effectItem = new EffectItem(c44896LAu);
                ((InterfaceC22103Afl) this.A00).C1X(effectItem);
                C175698Hy c175698Hy2 = (C175698Hy) this.A02;
                linkedBlockingQueue = c175698Hy2.A07;
                linkedBlockingQueue.remove();
                if (linkedBlockingQueue.isEmpty()) {
                }
            case 5:
                AbstractCollection abstractCollection = (AbstractCollection) obj;
                if (abstractCollection == null) {
                    throw AnonymousClass001.A0O();
                }
                ArrayList arrayListA1S = AnonymousClass177.A1S(abstractCollection);
                Iterator it2 = abstractCollection.iterator();
                while (it2.hasNext()) {
                    arrayListA1S.add(C18N.A0Z(it2).A17);
                }
                C78343kV.A03.A05("OrcaCallInfoStore", AnonymousClass001.A0Z(arrayListA1S, "Server fetched User models for IDs: ", AnonymousClass001.A0k()), new Object[0]);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(abstractCollection);
                Iterator it3 = abstractCollection.iterator();
                while (it3.hasNext()) {
                    User userA0Z = C18N.A0Z(it3);
                    C24750yX.A0F(userA0Z);
                    arrayListA1S2.add(C8O7.A00(userA0Z));
                }
                List list3 = (List) this.A01;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj3 : list3) {
                    if (!arrayListA1S.contains(obj3)) {
                        arrayListA0t.add(obj3);
                    }
                }
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA0t);
                Iterator it4 = arrayListA0t.iterator();
                while (it4.hasNext()) {
                    arrayListA1S3.add(new UserProfile(4, C5Q9.A00(AnonymousClass001.A0h(it4)), null, null, null, null, null, null, 0L, false, 3, 0, null, false, false, 0, 0, 0L));
                }
                ((UserProfilesReadCallback) this.A00).complete(AnonymousClass001.A0v(AbstractC12100Xa.A0e(arrayListA1S3, arrayListA1S2)));
                return;
            case 6:
                if (AnonymousClass001.A1U(obj)) {
                    ((AdvancedCryptoThreadOpener) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 82943)).A04(((C134896Ul) this.A02).A06, EnumC28021Bz.A2M, (User) this.A01);
                    return;
                } else {
                    ((C134896Ul) this.A02).A0K.A00.A04((FbUserSession) this.A00, (User) this.A01, "view_people");
                    return;
                }
            case 7:
                boolean zA1U = AnonymousClass001.A1U(obj);
                AbstractC165607oQ.A1T(C78343kV.A03, "RtcInitializer", AbstractC10760Rg.A1D("Async engine init success: ", zA1U));
                ((InterfaceC22176Ah4) this.A01).C30((FbUserSession) this.A00, zA1U);
                AbstractC78323kT.A00(EnumC78313kS.A0Y, null, null, null, null);
                return;
            case 8:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                C176478Lv c176478Lv = (C176478Lv) this.A02;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                ThreadKey threadKey3 = (ThreadKey) this.A01;
                if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
                    C78343kV.A03.A08(C176478Lv.__redex_internal_original_name, "No result for thread %s", threadKey3);
                    return;
                }
                C40531pn c40531pn = (C40531pn) AbstractC165617oR.A0m(c176478Lv.A00, anonymousClass473, 65715);
                if (!threadKey.equals(c40531pn.A05)) {
                    C78343kV.A03.A08(C176478Lv.__redex_internal_original_name, "Not setting ThreadSummary, call state ThreadKey does not match", new Object[0]);
                    return;
                }
                if (!AbstractC54002ao.A01(c40531pn.A06, threadSummary)) {
                    if (!AbstractC54002ao.A01(threadKey, c40531pn.A05)) {
                        throw C18N.A0k();
                    }
                    c40531pn.A06 = threadSummary;
                    C40531pn.A00(C8MT.A00, c40531pn);
                }
                C78343kV.A03.A05(C176478Lv.__redex_internal_original_name, "RtcCallState updated with new thread: %s", threadKey.toString());
                return;
            case 9:
                Sticker sticker = (Sticker) obj;
                C82W c82w = (C82W) this.A02;
                String str = c82w.A06;
                C141146iw c141146iw = (C141146iw) this.A00;
                InterfaceC84623wX interfaceC84623wX = C141146iw.A0F;
                if (!Objects.equal(str, c141146iw.A08) || sticker == null) {
                    return;
                }
                C143076mW c143076mW = c141146iw.A06;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C141146iw.A00(fbUserSession, c141146iw, c82w, c143076mW.A07(fbUserSession, sticker, c82w));
                InterfaceC22026AeO interfaceC22026AeO = c141146iw.A0B;
                if (interfaceC22026AeO != null) {
                    interfaceC22026AeO.CCt(sticker, c82w);
                    return;
                }
                return;
            case 10:
                List list4 = (List) obj;
                if (list4 == null || list4.isEmpty()) {
                    ((AbstractC62992t9) this.A00).set(ImmutableList.m410of());
                    return;
                }
                StickerPack stickerPack = (StickerPack) AbstractC12100Xa.A0U(list4);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable(AbstractC93724aA.A00(1155), stickerPack);
                C71V c71v = (C71V) this.A02;
                C1E6.A0E(new C191138zB(this.A00, 15), c71v.A03.AWD(bundleA0G), c71v.A05);
                return;
            default:
                return;
        }
    }
}

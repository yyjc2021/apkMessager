package p000X;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeParams;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchEditWithAiEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import dalvik.annotation.optimization.NeverInline;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HTP extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2105$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HTP(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        super(1);
        this.f2105$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A05 = obj4;
        this.A04 = obj5;
        this.A02 = obj6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0275 A[Catch: all -> 0x04d0, PHI: r10
      0x0275: PHI (r10v9 boolean) = (r10v8 boolean), (r10v13 boolean) binds: [B:319:0x0219, B:330:0x0273] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x04d0, blocks: (B:236:0x0004, B:238:0x000a, B:239:0x000e, B:241:0x0012, B:243:0x0016, B:246:0x004d, B:248:0x0052, B:250:0x005a, B:252:0x006a, B:254:0x007a, B:256:0x0088, B:257:0x0090, B:259:0x0096, B:265:0x00d9, B:267:0x00f3, B:269:0x0103, B:271:0x010c, B:273:0x0119, B:274:0x011d, B:276:0x0126, B:278:0x012e, B:280:0x0138, B:282:0x0141, B:283:0x0149, B:418:0x04a4, B:421:0x04b2, B:306:0x01c8, B:308:0x01dc, B:310:0x01ec, B:312:0x01fc, B:314:0x0202, B:316:0x020a, B:320:0x021b, B:322:0x022b, B:325:0x0235, B:326:0x0249, B:328:0x024f, B:329:0x0267, B:332:0x0277, B:343:0x02c7, B:345:0x02d2, B:347:0x02d6, B:349:0x02ef, B:352:0x0300, B:354:0x030a, B:356:0x0317, B:358:0x0327, B:360:0x0337, B:363:0x0342, B:364:0x034e, B:366:0x0354, B:368:0x0367, B:370:0x0377, B:372:0x0387, B:382:0x039f, B:387:0x03bd, B:388:0x03d1, B:390:0x03d7, B:391:0x03ef, B:394:0x03ff, B:393:0x03fd, B:384:0x03af, B:386:0x03b5, B:396:0x041b, B:397:0x041f, B:399:0x0435, B:400:0x0437, B:401:0x043b, B:403:0x0441, B:405:0x044b, B:407:0x0453, B:409:0x0457, B:395:0x0414, B:331:0x0275, B:420:0x04ac, B:260:0x00ae, B:244:0x0043), top: B:432:0x0004, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0414 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:236:0x0004, B:238:0x000a, B:239:0x000e, B:241:0x0012, B:243:0x0016, B:246:0x004d, B:248:0x0052, B:250:0x005a, B:252:0x006a, B:254:0x007a, B:256:0x0088, B:257:0x0090, B:259:0x0096, B:265:0x00d9, B:267:0x00f3, B:269:0x0103, B:271:0x010c, B:273:0x0119, B:274:0x011d, B:276:0x0126, B:278:0x012e, B:280:0x0138, B:282:0x0141, B:283:0x0149, B:418:0x04a4, B:421:0x04b2, B:306:0x01c8, B:308:0x01dc, B:310:0x01ec, B:312:0x01fc, B:314:0x0202, B:316:0x020a, B:320:0x021b, B:322:0x022b, B:325:0x0235, B:326:0x0249, B:328:0x024f, B:329:0x0267, B:332:0x0277, B:343:0x02c7, B:345:0x02d2, B:347:0x02d6, B:349:0x02ef, B:352:0x0300, B:354:0x030a, B:356:0x0317, B:358:0x0327, B:360:0x0337, B:363:0x0342, B:364:0x034e, B:366:0x0354, B:368:0x0367, B:370:0x0377, B:372:0x0387, B:382:0x039f, B:387:0x03bd, B:388:0x03d1, B:390:0x03d7, B:391:0x03ef, B:394:0x03ff, B:393:0x03fd, B:384:0x03af, B:386:0x03b5, B:396:0x041b, B:397:0x041f, B:399:0x0435, B:400:0x0437, B:401:0x043b, B:403:0x0441, B:405:0x044b, B:407:0x0453, B:409:0x0457, B:395:0x0414, B:331:0x0275, B:420:0x04ac, B:260:0x00ae, B:244:0x0043), top: B:432:0x0004, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0464 A[PHI: r10 r13
      0x0464: PHI (r10v6 X.J9h) = (r10v4 X.J9h), (r10v12 X.J9h) binds: [B:412:0x0462, B:339:0x02c1] A[DONT_GENERATE, DONT_INLINE]
      0x0464: PHI (r13v6 boolean) = (r13v2 boolean), (r13v8 boolean) binds: [B:412:0x0462, B:339:0x02c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x04b3 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v136, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(InterfaceC50532OXf interfaceC50532OXf) throws NoSuchAlgorithmException {
        C36884Het c39365Inm;
        ?? A1R;
        I2Y i2y;
        String strA01;
        C40312J9h c40312J9h;
        boolean zA1U;
        List list;
        List list2;
        boolean zValueOf;
        C17700kr c17700kr;
        C40311J9g c40311J9g;
        List list3;
        I2V i2v;
        C03R c03rA17;
        List listA02;
        I2T i2t;
        String strA0t;
        I2T i2t2;
        C37956I2a c37956I2a;
        I2Z i2z;
        I2V i2v2;
        I2T i2t3;
        Object obj;
        Pair pairA0e;
        List listA022;
        Pair pair;
        String str;
        I2X i2x;
        String strA0t2;
        I2h i2h;
        String strA0t3;
        BloksComponentQueryResources bloksComponentQueryResourcesA00;
        C36923HfZ c36923HfZ;
        C36932Hfi c36932Hfi;
        C36933Hfj c36933Hfj;
        ImmutableList immutableListA0c;
        Summary summary;
        try {
            AbstractC36436HSr.A1W("ComponentQueryParserForNewACQWireProtocol", "parseComponentQueryResponseSummary");
            InterfaceC44249KtV interfaceC44249KtVBGv = interfaceC50532OXf != null ? interfaceC50532OXf.BGv() : null;
            if (!(interfaceC44249KtVBGv instanceof Summary) || (summary = (Summary) interfaceC44249KtVBGv) == null) {
                c39365Inm = new C39365Inm();
            } else {
                LDC ldcA00 = LDD.A00(summary);
                C36931Hfh c36931Hfh = new C36931Hfh("gql_fetcher");
                c36931Hfh.A05(ldcA00.A02());
                c36931Hfh.A04(ldcA00.A01());
                c39365Inm = new C39363Ink(C05A.A0A(c36931Hfh.A02), C05A.A0A(c36931Hfh.A01));
            }
            AbstractC40851qU.A00();
            AbstractC36436HSr.A1W("ComponentQueryParserForNewACQWireProtocol", "parseComponentQueryResponseFragments");
            if (interfaceC50532OXf == null || (c36923HfZ = (C36923HfZ) interfaceC50532OXf.BAr()) == null || (c36932Hfi = (C36932Hfi) c36923HfZ.A0L(1899520273, C36932Hfi.class, 1967750955)) == null || (c36933Hfj = (C36933Hfj) AbstractC165607oQ.A0H(c36932Hfi, C36933Hfj.class, 12682726, 1596456715)) == null || (immutableListA0c = c36933Hfj.A0c(-1386084775, I2S.class, 988828823)) == null) {
                A1R = C17700kr.A00;
            } else {
                A1R = AnonymousClass177.A1R(immutableListA0c);
                Iterator it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    A1R.add((C37960I2e) AbstractC165607oQ.A0H((I2S) it.next(), C37960I2e.class, 1869134893, 858501056));
                }
            }
            AbstractC40851qU.A00();
            Map map = (Map) this.A03;
            Map map2 = (Map) this.A04;
            C0BN c0bn = (C0BN) this.A02;
            C03G c03g = (C03G) this.A05;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : A1R) {
                AbstractC36436HSr.A1W("ComponentQueryParserForNewACQWireProtocol", "parseComponentQueryMetadataFragment");
                C37960I2e c37960I2e = (C37960I2e) obj2;
                C24750yX.A0G(c37960I2e, 0);
                C37959I2d c37959I2d = (C37959I2d) c37960I2e.A0L(-450004177, C37959I2d.class, -1578965189);
                JA6 ja6 = null;
                ja6 = null;
                ja6 = null;
                if (c37959I2d != null && (i2h = (I2h) AbstractC165607oQ.A0H(c37959I2d, I2h.class, 1451751255, 2094456481)) != null && (strA0t3 = i2h.A0t(-1411074055)) != null) {
                    Map mapA02 = HXj.A02(i2h.A0t(687455677));
                    if (mapA02 == null) {
                        mapA02 = C05A.A0E();
                    }
                    String strA0t4 = i2h.A0t(-64325778);
                    if (strA0t4 == null || strA0t4.equals(StrictModeDI.empty)) {
                        bloksComponentQueryResourcesA00 = null;
                    } else {
                        try {
                            bloksComponentQueryResourcesA00 = JGE.A00(AbstractC36439HSu.A0g(strA0t4));
                        } catch (Exception e) {
                            throw C18N.A0r("Failed to parse BloksComponentQueryResources", e);
                        }
                    }
                    HashMap mapA022 = i2h.A0t(1023714818) != null ? HXj.A02(i2h.A0t(1023714818)) : null;
                    C24750yX.A0G(mapA02, 2);
                    JA6 ja62 = new JA6();
                    ja62.A01 = strA0t3;
                    ja62.A02 = mapA02;
                    ja62.A00 = bloksComponentQueryResourcesA00;
                    ja62.A03 = mapA022;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ja6 = ja62;
                }
                if (ja6 != null) {
                    Map map3 = ja6.A03;
                    if (map3 != null) {
                        String str2 = ja6.A01;
                        i2y = null;
                        C24750yX.A0G(str2, 1);
                        strA01 = new LEE(null, str2, map3).A01();
                    } else {
                        i2y = null;
                        String str3 = ja6.A01;
                        Map map4 = ja6.A02;
                        C18Q.A0W(str3, map, map4);
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        Iterator itA12 = AnonymousClass001.A12(map4);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            Object key = entryA13.getKey();
                            Object value = entryA13.getValue();
                            linkedHashMapA10.put(key, map.containsKey(value) ? map.get(value) : null);
                        }
                        strA01 = new LEE(null, str3, linkedHashMapA10).A01();
                    }
                    C40311J9g c40311J9g2 = (C40311J9g) map2.get(strA01);
                    if (c40311J9g2 == null || !c40311J9g2.A02) {
                        if (c0bn.element) {
                            AbstractC36436HSr.A1W("ComponentQueryParserForNewACQWireProtocol", "parseInitialResponse");
                            C37958I2c c37958I2c = (C37958I2c) c37960I2e.A0L(1796135644, C37958I2c.class, 547477442);
                            if (c37958I2c == null || (i2y = (I2Y) AbstractC165607oQ.A0H(c37958I2c, I2Y.class, 1331980057, -1740473708)) == null || (i2x = (I2X) i2y.A0L(-786701938, I2X.class, 1459320406)) == null || (strA0t2 = i2x.A0t(-786701938)) == null || strA0t2.equals(StrictModeDI.empty)) {
                                pairA0e = null;
                            } else {
                                try {
                                    pairA0e = AbstractC36435HSq.A0e(strA0t2, AbstractC36936Hfm.A00(AbstractC36439HSu.A0g(strA0t2)));
                                } catch (Exception e2) {
                                    throw C18N.A0r("Failed to parse BloksComponentQueryPayload", e2);
                                }
                            }
                            boolean z = false;
                            if (i2y == null) {
                                listA022 = C17700kr.A00;
                                C40312J9h c40312J9h2 = new C40312J9h();
                                c40312J9h2.A01 = ja6;
                                c40312J9h2.A00 = pairA0e;
                                c40312J9h2.A02 = listA022;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C03R c03rA13 = AbstractC22357AkI.A13(c40312J9h2, z);
                                AbstractC40851qU.A00();
                                c40312J9h = (C40312J9h) c03rA13.first;
                                zA1U = AnonymousClass001.A1U(c03rA13.second);
                                pair = c40312J9h.A00;
                                if (pair != null && (str = (String) pair.first) != null) {
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    C40311J9g c40311J9g3 = new C40311J9g();
                                    c40311J9g3.A00 = str;
                                    c40311J9g3.A01 = arrayListA0t2;
                                    c40311J9g3.A02 = zA1U;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    map2.put(strA01, c40311J9g3);
                                }
                                c03g.element = Long.valueOf(JJH.A00.now());
                                if (!zA1U) {
                                    list = C17700kr.A00;
                                    obj = map2.get(strA01);
                                    if (obj != null) {
                                        throw AnonymousClass001.A0L("rawInitialResponseAndExtensions field of BloksComponentQueryNetworkResponse must be non-null");
                                    }
                                    C40311J9g c40311J9g4 = (C40311J9g) obj;
                                    C03R c03rA172 = C18N.A17(c40311J9g4.A00, c40311J9g4.A01);
                                    boolean z2 = c0bn.element;
                                    J9A j9a = new J9A();
                                    j9a.A00 = z2;
                                    j9a.A01 = zA1U;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    Long l = (Long) c03g.element;
                                    JAY jay = new JAY();
                                    jay.A00 = ja6;
                                    jay.A02 = c40312J9h;
                                    jay.A04 = list;
                                    jay.A05 = c03rA172;
                                    jay.A01 = j9a;
                                    jay.A03 = l;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0t.add(jay);
                                }
                            } else {
                                I2X i2x2 = (I2X) i2y.A0L(-786701938, I2X.class, 1459320406);
                                if (i2x2 != null && i2x2.getBooleanValue(112405025)) {
                                    z = true;
                                }
                                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(i2y, I2W.class, -822903238, -49904732);
                                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                                Iterator it2 = immutableListA0x.iterator();
                                while (it2.hasNext()) {
                                    arrayListA1R.add((L6H) AbstractC165607oQ.A0H((I2W) it2.next(), I8L.class, 747573145, 791027214));
                                }
                                listA022 = AbstractC36921HfV.A02(AbstractC36921HfV.A04(arrayListA1R, C43805Kld.A00, C43806Kle.A00));
                                if (listA022 == null) {
                                }
                                C40312J9h c40312J9h22 = new C40312J9h();
                                c40312J9h22.A01 = ja6;
                                c40312J9h22.A00 = pairA0e;
                                c40312J9h22.A02 = listA022;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C03R c03rA132 = AbstractC22357AkI.A13(c40312J9h22, z);
                                AbstractC40851qU.A00();
                                c40312J9h = (C40312J9h) c03rA132.first;
                                zA1U = AnonymousClass001.A1U(c03rA132.second);
                                pair = c40312J9h.A00;
                                if (pair != null) {
                                    ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                                    C40311J9g c40311J9g32 = new C40311J9g();
                                    c40311J9g32.A00 = str;
                                    c40311J9g32.A01 = arrayListA0t22;
                                    c40311J9g32.A02 = zA1U;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    map2.put(strA01, c40311J9g32);
                                }
                                c03g.element = Long.valueOf(JJH.A00.now());
                                if (!zA1U) {
                                }
                            }
                        } else {
                            c40312J9h = null;
                        }
                        AbstractC36436HSr.A1W("ComponentQueryParserForNewACQWireProtocol", "parseExtensions");
                        C40311J9g c40311J9g5 = (C40311J9g) map2.get(strA01);
                        if (c40311J9g5 == null || (list2 = c40311J9g5.A01) == null) {
                            zA1U = false;
                            list = null;
                        } else {
                            int size = list2.size();
                            boolean z3 = false;
                            C37957I2b c37957I2b = (C37957I2b) c37960I2e.A0L(-1809421292, C37957I2b.class, 1344815931);
                            if (c37957I2b != null) {
                                ImmutableList immutableListA0q = AbstractC22354AkF.A0q(c37957I2b, C37956I2a.class, -2008028317);
                                if (immutableListA0q.isEmpty()) {
                                    zValueOf = false;
                                    c17700kr = C17700kr.A00;
                                } else {
                                    if (size == 0 || ((c37956I2a = (C37956I2a) immutableListA0q.get(size - 1)) != null && (i2z = (I2Z) c37956I2a.A0T(I2Z.class, 1270557743)) != null && (i2v2 = (I2V) AbstractC165607oQ.A0H(i2z, I2V.class, -2100047693, -71940462)) != null && (i2t3 = (I2T) i2v2.A0L(-447446250, I2T.class, 91566050)) != null && i2t3.getBooleanValue(112405025))) {
                                        z3 = true;
                                    }
                                    List listA0o = AbstractC12100Xa.A0o(immutableListA0q, size);
                                    ?? A0t = AnonymousClass001.A0t();
                                    Iterator it3 = listA0o.iterator();
                                    while (it3.hasNext()) {
                                        I2Z i2z2 = (I2Z) ((C37956I2a) it3.next()).A0T(I2Z.class, 1270557743);
                                        if (i2z2 != null) {
                                            i2v = (I2V) AbstractC165607oQ.A0H(i2z2, I2V.class, -2100047693, -71940462);
                                            if (i2v != null && (i2t2 = (I2T) i2v.A0L(-447446250, I2T.class, 91566050)) != null) {
                                                z3 = true;
                                                if (!i2t2.getBooleanValue(112405025)) {
                                                }
                                                i2t = (I2T) i2v.A0L(-447446250, I2T.class, 91566050);
                                                if (i2t != null || (strA0t = i2t.A0t(-447446250)) == null) {
                                                    c03rA17 = null;
                                                    if (i2v != null) {
                                                    }
                                                    listA02 = C17700kr.A00;
                                                } else {
                                                    c03rA17 = C18N.A17(strA0t, C41609JkP.A00(strA0t));
                                                }
                                                ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(i2v, I2U.class, -822903238, -445990860);
                                                ArrayList arrayListA1R2 = AnonymousClass177.A1R(immutableListA0x2);
                                                Iterator it4 = immutableListA0x2.iterator();
                                                while (it4.hasNext()) {
                                                    arrayListA1R2.add((L6H) AbstractC165607oQ.A0H((I2U) it4.next(), I8L.class, 747573145, 791027214));
                                                }
                                                listA02 = AbstractC36921HfV.A02(AbstractC36921HfV.A04(arrayListA1R2, C43807Klf.A00, C43808Klg.A00));
                                                if (listA02 == null) {
                                                    listA02 = C17700kr.A00;
                                                }
                                            }
                                            C40313J9i c40313J9i = new C40313J9i();
                                            c40313J9i.A00 = ja6;
                                            c40313J9i.A02 = c03rA17;
                                            c40313J9i.A01 = listA02;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            A0t.add(c40313J9i);
                                        } else {
                                            i2v = null;
                                        }
                                        z3 = false;
                                        if (i2v != null) {
                                            i2t = (I2T) i2v.A0L(-447446250, I2T.class, 91566050);
                                            if (i2t != null) {
                                            }
                                            C40313J9i c40313J9i2 = new C40313J9i();
                                            c40313J9i2.A00 = ja6;
                                            c40313J9i2.A02 = c03rA17;
                                            c40313J9i2.A01 = listA02;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            A0t.add(c40313J9i2);
                                        }
                                        c03rA17 = null;
                                        if (i2v != null) {
                                        }
                                        listA02 = C17700kr.A00;
                                        C40313J9i c40313J9i22 = new C40313J9i();
                                        c40313J9i22.A00 = ja6;
                                        c40313J9i22.A02 = c03rA17;
                                        c40313J9i22.A01 = listA02;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        A0t.add(c40313J9i22);
                                    }
                                    zValueOf = Boolean.valueOf(z3);
                                    c17700kr = A0t;
                                }
                                C03R c03rA173 = C18N.A17(c17700kr, zValueOf);
                                list = (List) c03rA173.first;
                                zA1U = AnonymousClass001.A1U(c03rA173.second);
                                C40311J9g c40311J9g6 = (C40311J9g) map2.get(strA01);
                                if (c40311J9g6 != null) {
                                    c40311J9g6.A02 = zA1U;
                                }
                                Iterator it5 = list.iterator();
                                while (it5.hasNext()) {
                                    C03R c03r = ((C40313J9i) it5.next()).A02;
                                    if (c03r != null && (c40311J9g = (C40311J9g) map2.get(strA01)) != null && (list3 = c40311J9g.A01) != null) {
                                        list3.add(c03r.first);
                                    }
                                }
                            }
                        }
                        if (list == null) {
                        }
                        obj = map2.get(strA01);
                        if (obj != null) {
                        }
                    }
                }
            }
            if (c0bn.element) {
                c0bn.element = false;
            }
            ((C36934Hfk) this.A00).A01(c39365Inm, null, C17700kr.A00, arrayListA0t);
        } finally {
            AbstractC40851qU.A00();
        }
    }

    private final void A01(C2H4 c2h4) {
        C1GB c1gb;
        C41790Jnc c41790Jnc;
        AbstractC40115J1e abstractC40115J1e;
        C24750yX.A0G(c2h4, 0);
        J0S j0s = (J0S) this.A02;
        if (C24750yX.areEqual(j0s, C39052IfO.A00)) {
            c41790Jnc = (C41790Jnc) this.A00;
            abstractC40115J1e = C37880HzW.A00;
        } else {
            if (!C24750yX.areEqual(j0s, C39054IfQ.A00)) {
                if (C24750yX.areEqual(j0s, C39053IfP.A00)) {
                    C38466IMl c38466IMlA0A = AbstractC36441HSw.A0A(null, ((IR9) this.A05).A0A, 2132033651);
                    c38466IMlA0A.A04 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4.A00(c38466IMlA0A);
                    C1071951t c1071951tA05 = C1071851s.A05(c2h4.A00, 0);
                    c1071951tA05.A0G();
                    c1071951tA05.A0p(25.0f);
                    c1071951tA05.A0a(25.0f);
                    c1071951tA05.A2O();
                    c1071951tA05.A2P(-7829368);
                    c1071951tA05.A0D();
                    C1GB c1gb2 = c1071951tA05.A01;
                    C24750yX.A0C(c1gb2);
                    c1gb = c1gb2;
                } else {
                    if (!(j0s instanceof C39051IfN)) {
                        throw C18N.A16();
                    }
                    C39051IfN c39051IfN = (C39051IfN) j0s;
                    if (c39051IfN.A01.isEmpty()) {
                        return;
                    }
                    ((C41790Jnc) this.A00).A01(C37883HzZ.A00);
                    IR9 ir9 = (IR9) this.A05;
                    InterfaceC22548AnS interfaceC22548AnS = ir9.A0A;
                    C38466IMl c38466IMlA0A2 = AbstractC36441HSw.A0A(null, interfaceC22548AnS, 2132033651);
                    c38466IMlA0A2.A04 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4.A00(c38466IMlA0A2);
                    C41998JtT c41998JtT = (C41998JtT) this.A04;
                    C41792Jnf c41792Jnf = (C41792Jnf) this.A01;
                    D90 d90 = (D90) this.A03;
                    List list = c39051IfN.A01;
                    ThreadKey threadKey = ir9.A08;
                    String str = c41998JtT.A01;
                    C4H5 c4h5 = ir9.A0C;
                    InterfaceC30135E9v interfaceC30135E9v = ir9.A0D;
                    EnumC25882CIc enumC25882CIc = ir9.A07;
                    boolean z = ir9.A0H;
                    C146426sY c146426sY = ir9.A09;
                    View view = ir9.A02;
                    Fragment fragment = ir9.A03;
                    AbstractC22363AkO.A1V(c41792Jnf, d90, threadKey, str, list);
                    AbstractC22360AkL.A1Q(c4h5, interfaceC22548AnS);
                    C24847BmO c24847BmO = new C24847BmO();
                    c24847BmO.A06 = c41998JtT;
                    c24847BmO.A03 = c41792Jnf;
                    c24847BmO.A02 = d90;
                    c24847BmO.A05 = threadKey;
                    c24847BmO.A0B = str;
                    c24847BmO.A0C = list;
                    c24847BmO.A09 = c4h5;
                    c24847BmO.A08 = interfaceC22548AnS;
                    c24847BmO.A00 = view;
                    c24847BmO.A01 = fragment;
                    c24847BmO.A07 = c146426sY;
                    c24847BmO.A0A = interfaceC30135E9v;
                    c24847BmO.A04 = enumC25882CIc;
                    c24847BmO.A0D = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1gb = c24847BmO;
                }
                c2h4.A00(c1gb);
                return;
            }
            c41790Jnc = (C41790Jnc) this.A00;
            abstractC40115J1e = C37882HzY.A00;
        }
        c41790Jnc.A01(abstractC40115J1e);
    }

    private final void A02(C2H4 c2h4) {
        AbstractC40115J1e abstractC40115J1e;
        C24750yX.A0G(c2h4, 0);
        J0S j0s = (J0S) this.A02;
        C41790Jnc c41790Jnc = (C41790Jnc) this.A01;
        if (C24750yX.areEqual(j0s, C39052IfO.A00)) {
            abstractC40115J1e = C37880HzW.A00;
        } else {
            if (!C24750yX.areEqual(j0s, C39054IfQ.A00)) {
                if ((j0s instanceof C39051IfN) && !((C39051IfN) j0s).A01.isEmpty()) {
                    abstractC40115J1e = C37883HzZ.A00;
                }
                IR9 ir9 = (IR9) this.A05;
                C41998JtT c41998JtT = (C41998JtT) this.A04;
                C40988JaI c40988JaI = (C40988JaI) this.A00;
                D90 d90 = (D90) this.A03;
                FbUserSession fbUserSession = ir9.A06;
                boolean z = ir9.A0I;
                InterfaceC22548AnS interfaceC22548AnS = ir9.A0A;
                ColorStateList colorStateList = ir9.A00;
                ColorStateList colorStateList2 = ir9.A01;
                C4H5 c4h5 = ir9.A0C;
                InterfaceC30135E9v interfaceC30135E9v = ir9.A0D;
                List list = ir9.A0F;
                boolean z2 = ir9.A0G;
                ThreadKey threadKey = ir9.A08;
                View view = ir9.A02;
                Fragment fragment = ir9.A03;
                C146426sY c146426sY = ir9.A09;
                C24750yX.A0G(fbUserSession, 1);
                AbstractC22363AkO.A1V(c41998JtT, c40988JaI, d90, j0s, interfaceC22548AnS);
                C18O.A1Q(c4h5, 7, threadKey);
                C24750yX.A0G(list, 16);
                IO6 io6 = new IO6();
                io6.A04 = fbUserSession;
                io6.A09 = c41998JtT;
                io6.A06 = c40988JaI;
                io6.A05 = d90;
                io6.A08 = j0s;
                io6.A0B = interfaceC22548AnS;
                io6.A0C = c4h5;
                io6.A0F = z2;
                io6.A07 = threadKey;
                io6.A0G = z;
                io6.A03 = fragment;
                io6.A02 = view;
                io6.A0A = c146426sY;
                io6.A00 = colorStateList;
                io6.A01 = colorStateList2;
                io6.A0E = list;
                io6.A0D = interfaceC30135E9v;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4.A00(io6);
            }
            abstractC40115J1e = C37882HzY.A00;
        }
        c41790Jnc.A01(abstractC40115J1e);
        IR9 ir92 = (IR9) this.A05;
        C41998JtT c41998JtT2 = (C41998JtT) this.A04;
        C40988JaI c40988JaI2 = (C40988JaI) this.A00;
        D90 d902 = (D90) this.A03;
        FbUserSession fbUserSession2 = ir92.A06;
        boolean z3 = ir92.A0I;
        InterfaceC22548AnS interfaceC22548AnS2 = ir92.A0A;
        ColorStateList colorStateList3 = ir92.A00;
        ColorStateList colorStateList22 = ir92.A01;
        C4H5 c4h52 = ir92.A0C;
        InterfaceC30135E9v interfaceC30135E9v2 = ir92.A0D;
        List list2 = ir92.A0F;
        boolean z22 = ir92.A0G;
        ThreadKey threadKey2 = ir92.A08;
        View view2 = ir92.A02;
        Fragment fragment2 = ir92.A03;
        C146426sY c146426sY2 = ir92.A09;
        C24750yX.A0G(fbUserSession2, 1);
        AbstractC22363AkO.A1V(c41998JtT2, c40988JaI2, d902, j0s, interfaceC22548AnS2);
        C18O.A1Q(c4h52, 7, threadKey2);
        C24750yX.A0G(list2, 16);
        IO6 io62 = new IO6();
        io62.A04 = fbUserSession2;
        io62.A09 = c41998JtT2;
        io62.A06 = c40988JaI2;
        io62.A05 = d902;
        io62.A08 = j0s;
        io62.A0B = interfaceC22548AnS2;
        io62.A0C = c4h52;
        io62.A0F = z22;
        io62.A07 = threadKey2;
        io62.A0G = z3;
        io62.A03 = fragment2;
        io62.A02 = view2;
        io62.A0A = c146426sY2;
        io62.A00 = colorStateList3;
        io62.A01 = colorStateList22;
        io62.A0E = list2;
        io62.A0D = interfaceC30135E9v2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(io62);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C9GL c9glA0x;
        switch (this.f2105$t) {
            case 0:
                INJ inj = (INJ) this.A05;
                FbUserSession fbUserSession = inj.A01;
                AbstractC480329m.A00((C2H4) this.A04);
                String str = inj.A05;
                String str2 = inj.A03;
                String str3 = inj.A06;
                Object obj2 = this.A01;
                Object obj3 = this.A00;
                Object obj4 = this.A02;
                C2JG c2jg = (C2JG) this.A03;
                if (str != null && str2 != null && str3 != null) {
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, AbstractC22351AkC.A00(83));
                    C06T.A00(c06tA0Q, str2, AbstractC50862Ofx.A00(6));
                    C06T.A00(c06tA0Q, str3, "condition_name");
                    C1CI c1ciA0N = AbstractC165627oS.A0N();
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
                    ListenableFuture listenableFutureA04 = C1O9.A02(fbUserSession).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C37968I2n.class, "FBDogfoodingAssistantQuickExperimentOverrideMutation", null, null, "fbandroid", 1964839257, 0, 1394716843L, 1394716843L, false, true)));
                    c2jg.A01();
                    AbstractC165617oR.A19(inj.A02, fbUserSession, 0);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC22351AkC.A00(23));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f(AbstractC93724aA.A00(26), "override_quick_experiment");
                        c62112rgA0A.Beo();
                    }
                    c1ciA0N.A02(new C28528DcI(obj3, obj4, obj2, str2, str3, 0), listenableFutureA04);
                    break;
                }
                break;
            case 1:
                EditWithAiE2eeParams editWithAiE2eeParams = (EditWithAiE2eeParams) obj;
                C24750yX.A0G(editWithAiE2eeParams, 0);
                BSV bsv = (BSV) this.A04;
                String str4 = bsv.A03;
                String str5 = bsv.A04;
                String str6 = bsv.A05;
                boolean z = bsv.A06;
                Integer num = (Integer) bsv.A02;
                Integer num2 = (Integer) bsv.A01;
                C18O.A1K(str4, 0, str5);
                A0A.A00((FbUserSession) this.A03, new BSV(editWithAiE2eeParams, num, num2, str4, str5, str6, z), (ThreadKey) this.A05, (InterfaceC164227ln) this.A00, (LaunchEditWithAiEvent) this.A02, (C137236bs) this.A01);
                break;
            case 2:
                C45902Lm8 c45902Lm8 = (C45902Lm8) obj;
                String strA0m = null;
                if (c45902Lm8 != null) {
                    c9glA0x = c45902Lm8.A0x();
                    C9GJ c9gjA0w = c45902Lm8.A0w();
                    if (c9gjA0w != null) {
                        strA0m = c9gjA0w.A0m();
                    }
                } else {
                    c9glA0x = null;
                }
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                boolean zA00 = AbstractC202699jR.A00(fbUserSession2, c9glA0x);
                C34231GDt c34231GDt = (C34231GDt) this.A01;
                Object obj5 = this.A03;
                Object obj6 = this.A05;
                Object obj7 = this.A04;
                Object obj8 = this.A02;
                c34231GDt.A01(fbUserSession2, strA0m, new C22534AnD(19, fbUserSession2, obj8, obj7, obj6, obj5), new C22472AmC(29, c34231GDt, obj8, fbUserSession2), zA00);
                break;
            case 3:
                IRC irc = (IRC) this.A05;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A04;
                C41681s6 c41681s6 = (C41681s6) this.A01;
                C27295CsA c27295CsA = (C27295CsA) this.A02;
                Activity activity = (Activity) this.A00;
                ((MZH) this.A03).A00(Double.valueOf(0.0d), AbstractC10760Rg.A0Z(irc.A02.A03, "_view_details"), 0L);
                IF1 if1 = new IF1(null, null, C29W.A02, null, null, 0, 0, 516095, false, false);
                C28u c28u = C28u.SPACE_AROUND;
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                C29Y c29y = C29X.A02;
                C29X c29xA0N = AbstractC22362AkN.A0N(null, 20.0d, 0);
                Integer num3 = C0RG.A0F;
                C29X c29xA00 = C61672qw.A00(c29xA0N, num3, 15.0f, 0);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                String strA0V = AbstractC10760Rg.A0V("res:/", C01903.barcelona_assets_threads_icon);
                Drawable drawableA07 = AbstractC480029j.A07(c2h4A0V2, C01903.barcelona_assets_threads_icon);
                EnumC40083Izx enumC40083Izx = EnumC40083Izx.A0D;
                EnumC39734Iu3 enumC39734Iu3 = EnumC39734Iu3.A03;
                CallerContext callerContext = IRC.A03;
                C24750yX.A0D(callerContext);
                AbstractC22358AkJ.A1D(new IRB(drawableA07, callerContext, EnumC41571rt.A29, null, enumC40083Izx, enumC39734Iu3, null, null, strA0V, "Threads app", null, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
                C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(C0RG.A03, 0, AbstractC165617oR.A05()), num3, 15.0f, 0);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                EnumC39792Iuz enumC39792Iuz = EnumC39792Iuz.A04;
                String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132020702);
                Integer num4 = C0RG.A00;
                AbstractC22358AkJ.A1D(new C38564IQf(Layout.Alignment.ALIGN_CENTER, EnumC41571rt.A1X, null, EnumC41571rt.A20, HTO.A02(HTO.A00, null, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0B()), AbstractC22352AkD.A0f(AbstractC165627oS.A0F())), new JW1(AbstractC480029j.A08(c2h4A0V3, 2132020700), null), new JWT(strA08, null, num4), enumC39792Iuz, EnumC39824IvV.A07, if1, if1, if1, c27295CsA != null ? new BTQ(AbstractC22356AkH.A0t(c2h4A0V3, c27295CsA.A01, c27295CsA.A00, 2132020701), (Integer) null, 6) : new BTQ("", (Integer) null, 6), false), c41681s62, c2h4A0V3, c2h4A0V, c29xA0M);
                new C41892JrD(activity, null, null, null, null, C2H5.A0J(c41681s6AgU, c2h4A0V, null, c28u, null), c41681s6, num4, null, "", null, null, null, 0, false, false).A03();
                break;
            case 4:
                A01((C2H4) obj);
                break;
            case 5:
                A02((C2H4) obj);
                break;
            case 6:
                AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass706, 0);
                anonymousClass706.A00(C5W3.A0Z, C186848qi.A02(AnonymousClass709.A0q, new C168067tc(), new C22552AnX(14, this.A02, this.A03, this.A04, this.A05, this.A00, this.A01)), new InterfaceC22152Agc[0]);
                break;
            case 7:
                A00((InterfaceC50532OXf) obj);
                break;
            default:
                QR6 qr6 = (QR6) obj;
                C24750yX.A0G(qr6, 0);
                if (((AtomicBoolean) this.A02).compareAndSet(false, true)) {
                    C39705ItX c39705ItX = C39705ItX.A00;
                    LinkConnectionJob linkConnectionJob = (LinkConnectionJob) this.A05;
                    String str7 = linkConnectionJob.A0E;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("[session=");
                    Object obj9 = this.A03;
                    sbA0k.append(obj9);
                    AbstractC42362K4q.A03(c39705ItX, qr6, "] Link is fully set up, encrypted, and ready to use: ", str7, sbA0k);
                    C53999QlK c53999QlK = linkConnectionJob.A06;
                    c53999QlK.A03();
                    c53999QlK.A04();
                    linkConnectionJob.A07.reset();
                    AbstractC52734PsS abstractC52734PsS = (AbstractC52734PsS) this.A01;
                    UUID uuid = qr6.A05;
                    UUID uuid2 = qr6.A04;
                    InterfaceC55743Rnn interfaceC55743Rnn = qr6.A01;
                    InterfaceC55743Rnn interfaceC55743Rnn2 = qr6.A02;
                    C24750yX.A0G(abstractC52734PsS, 0);
                    C24750yX.A0H(uuid, 1, uuid2);
                    P71 p71 = new P71(abstractC52734PsS, interfaceC55743Rnn, interfaceC55743Rnn2, uuid, uuid2);
                    C54038Qmm c54038Qmm = linkConnectionJob.A00;
                    if (c54038Qmm != null) {
                        c54038Qmm.A05();
                    }
                    linkConnectionJob.A00 = null;
                    ConstellationAuthentication constellationAuthentication = linkConnectionJob.A01;
                    if (constellationAuthentication != null) {
                        constellationAuthentication.detach();
                    }
                    linkConnectionJob.A01 = null;
                    if (qr6.A03 == EnumC52261PjT.MAIN) {
                        try {
                            C53999QlK c53999QlK2 = linkConnectionJob.A05;
                            c53999QlK2.A08(p71, qr6.A00);
                            c53999QlK2.A07(p71);
                            c53999QlK2.A06();
                            c53999QlK2.A0E.compareAndSet(false, true);
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("The device is securely connected and authenticated over ");
                            EnumC39827IvY enumC39827IvY = linkConnectionJob.A0A;
                            sbA0k2.append(enumC39827IvY);
                            BT8 bt8 = new BT8(C0RG.A00, AnonymousClass001.A0e(" using airshield", sbA0k2), 1016);
                            linkConnectionJob.A0H.invoke(new BTI(bt8, enumC39827IvY));
                            linkConnectionJob.A0B.A01(bt8, enumC39827IvY, C0RG.A0N);
                            ((InterfaceC09350Kg) this.A00).resumeWith(AbstractC42006Jte.A02(new BTQ(p71, qr6, (InterfaceC44567Kyn) this.A04)));
                            break;
                        } catch (IllegalStateException e) {
                            AbstractC42362K4q.A07(c39705ItX, "] Failed to attach secure link to main pipeline", str7, AbstractC36438HSt.A0y(obj9, "[session="), e);
                            StringBuilder sbA0k3 = AnonymousClass001.A0k();
                            sbA0k3.append("Failed to attach secure ");
                            sbA0k3.append(linkConnectionJob.A0A);
                            AbstractC36438HSt.A1W(" link to main pipeline: ", sbA0k3, e);
                            LinkConnectionJob.A02(new BT8(C0RG.A01, sbA0k3.toString(), 1041), linkConnectionJob, (InterfaceC44567Kyn) this.A04, (InterfaceC09350Kg) this.A00);
                            break;
                        }
                    } else {
                        ((InterfaceC09350Kg) this.A00).resumeWith(AbstractC42006Jte.A02(new BTQ(p71, qr6, (InterfaceC44567Kyn) this.A04)));
                    }
                }
                break;
        }
        return C0Es.A00;
    }
}

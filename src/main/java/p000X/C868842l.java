package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.42l */
/* loaded from: classes3.dex */
public final class C868842l implements CallerContextable {
    public static final String __redex_internal_original_name = "MontagePrefetchAndWarmUpHelper";
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Map A05;

    public C868842l(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 69454);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 99702);
        this.A01 = C273518x.A00(147528);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        C27791Ba.A00(contextA002, 68048);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 100807);
        AbstractC29061Hl.A02(fbUserSession, 98407);
        this.A05 = new HashMap();
    }

    @NeverInline
    public final void A00(final EnumC476227t enumC476227t, final ImmutableList immutableList) {
        C24750yX.A0G(enumC476227t, 0);
        ((InterfaceC88614Az) this.A01.A00.get()).DDo(C0RG.A0N, C0RG.A01, new Runnable() { // from class: X.42m
            public static final String __redex_internal_original_name = "MontagePrefetchAndWarmUpHelper$prefetchAndWarmUpStories$1";

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                C868842l c868842l = this;
                synchronized (((C21C) c868842l.A04.A00.get()).A00) {
                }
                ImmutableList immutableList2 = immutableList;
                EnumC476227t enumC476227t2 = enumC476227t;
                Iterator<E> it = immutableList2.iterator();
                while (it.hasNext()) {
                    MontageBucketInfo montageBucketInfo = (MontageBucketInfo) it.next();
                    if (montageBucketInfo == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    ImmutableList immutableList3 = montageBucketInfo.A02;
                    C24750yX.A0C(immutableList3);
                    if (!immutableList3.isEmpty()) {
                        c868842l.A05.put(Long.valueOf(montageBucketInfo.A01), enumC476227t2);
                        int iA00 = AbstractC139246fZ.A00(immutableList3);
                        if (iA00 < 0 || iA00 >= immutableList3.size()) {
                            iA00 = 0;
                        }
                        int iMin = Math.min(iA00 + 3, immutableList3.size());
                        CallerContext callerContextA06 = CallerContext.A06(C868842l.class);
                        Integer num = C0RG.A0N;
                        C2N6.A07(callerContextA06, "callerContext");
                        C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
                        for (int i = iA00; i < iMin; i++) {
                            MontageCard montageCard = (MontageCard) immutableList3.get(i);
                            C123085qr.A05(c868842l.A00, callerContextA06, (C123085qr) c868842l.A02.A00.get(), montageCard, num, false);
                        }
                        if (EnumC476227t.A03 == enumC476227t2) {
                            C191088z6 c191088z6 = (C191088z6) c868842l.A03.A00.get();
                            E e = immutableList3.get(iA00);
                            C24750yX.A0C(e);
                            c191088z6.A00((MontageCard) e, false);
                        }
                    }
                }
            }
        }, "montage_prefetch_warmup");
    }
}

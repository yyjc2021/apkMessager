package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.stickers.service.models.FetchStickersParams;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6mV */
/* loaded from: classes4.dex */
public final class C143066mV {
    public boolean A00;
    public final BlueServiceOperationFactory A01;
    public final C4LH A02;
    public final Object A03 = new Object();
    public final ScheduledExecutorService A04;

    @NeverInline
    public C143066mV() {
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
        this.A01 = blueServiceOperationFactory;
        this.A04 = scheduledExecutorService;
        this.A02 = new ArrayListMultimap();
    }

    public static final void A00(C143066mV c143066mV, SettableFuture settableFuture, Runnable runnable, String str) {
        synchronized (c143066mV.A03) {
            c143066mV.A02.Cjv(str, settableFuture);
            if (c143066mV.A00) {
                return;
            }
            c143066mV.A00 = true;
            c143066mV.A04.schedule(runnable, 50L, TimeUnit.MILLISECONDS);
        }
    }

    public final SettableFuture A01(final FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 1);
        Runnable runnable = new Runnable() { // from class: X.89U
            public static final String __redex_internal_original_name = "FetchStickerCoordinator$fetchSticker$startFetchRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                ArrayListMultimap arrayListMultimap;
                C143066mV c143066mV = this;
                synchronized (c143066mV.A03) {
                    c143066mV.A00 = false;
                    C4LH c4lh = c143066mV.A02;
                    arrayListMultimap = new ArrayListMultimap(c4lh);
                    c4lh.clear();
                }
                FbUserSession fbUserSession2 = fbUserSession;
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListMultimap.keySet());
                C24750yX.A0C(immutableListCopyOf);
                Bundle bundle = new Bundle();
                bundle.putParcelable("fetchStickersParams", new FetchStickersParams(C0RG.A01, immutableListCopyOf));
                C1ER c1erA01 = C1EO.A01(bundle, fbUserSession2, CallerContext.A0B("FetchStickerCoordinator"), c143066mV.A01, "fetch_stickers", 1, -324788408);
                C24750yX.A0C(c1erA01);
                C1EZ c1ezA00 = C1ER.A00(c1erA01, true);
                C24750yX.A0C(c1ezA00);
                C1E6.A0E(new C30261EFo(arrayListMultimap), c1ezA00, c143066mV.A04);
            }
        };
        SettableFuture settableFuture = new SettableFuture();
        if (str != null) {
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311324262730770L)) {
                A00(this, settableFuture, runnable, str);
                return settableFuture;
            }
            C1IT c1it = (C1IT) C272118f.A01(67028);
            RunnableC36099HEp runnableC36099HEp = new RunnableC36099HEp(this, settableFuture, runnable, str);
            C1I7 c1i7A0M = C18P.A0M();
            c1i7A0M.A01 = runnableC36099HEp;
            c1i7A0M.A03("FetchStickerCoordinator");
            c1i7A0M.A02("Foreground");
            c1it.A03(c1i7A0M.A01(), "None");
        }
        return settableFuture;
    }
}

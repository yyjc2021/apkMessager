package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.HYb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36548HYb implements C4EX {
    public static final long A0A = TimeUnit.HOURS.toSeconds(2);
    public C4G2 A00;
    public final C125375vG A01;
    public final Map A02;
    public final ExecutorService A03;
    public final ExecutorService A04;
    public final Context A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C175518Hf A08;
    public final C175508He A09;

    public AbstractC36548HYb(Context context, Context context2, FbUserSession fbUserSession, C175518Hf c175518Hf, C175508He c175508He, C125375vG c125375vG, ExecutorService executorService, ExecutorService executorService2) {
        AbstractC165637oT.A1P(executorService, executorService2, c175508He);
        C24750yX.A0G(c175518Hf, 9);
        this.A03 = executorService;
        this.A04 = executorService2;
        this.A06 = context;
        this.A09 = c175508He;
        this.A01 = c125375vG;
        this.A07 = fbUserSession;
        this.A02 = Collections.synchronizedMap(new C06A(0));
        this.A05 = AbstractC22353AkE.A08(context2);
        this.A08 = c175518Hf;
    }

    public static final void A00(GraphQLResult graphQLResult, C201629hV c201629hV, AbstractC36548HYb abstractC36548HYb, Map map) {
        Object obj;
        if (graphQLResult == null || (obj = ((AbstractC1519679d) graphQLResult).A03) == null || c201629hV == null) {
            return;
        }
        C21065A0w c21065A0wA03 = abstractC36548HYb.A03(obj, map);
        c21065A0wA03.A00 = ((AbstractC1519679d) graphQLResult).A01;
        (c201629hV.A0K ? abstractC36548HYb.A03 : abstractC36548HYb.A04).execute(new RunnableC43054KWc(c201629hV, c21065A0wA03, abstractC36548HYb));
    }

    public static boolean A01(C31690Eqr c31690Eqr) {
        if (c31690Eqr == null || c31690Eqr.getTypeName() == null) {
            return false;
        }
        if (C24750yX.areEqual(c31690Eqr.getTypeName(), 1 - C0RG.A01.intValue() != 0 ? "Sticker" : "MontageSticker")) {
            return true;
        }
        return C24750yX.areEqual(c31690Eqr.getTypeName(), 1 - C0RG.A0C.intValue() != 0 ? "Sticker" : "MontageSticker");
    }

    public abstract C84793wt A02(C201629hV c201629hV);

    public abstract C21065A0w A03(Object obj, Map map);

    public abstract C156977Xi A04(Object obj);

    public abstract void A05();

    public abstract void A06();

    public abstract void A07();

    public abstract void A08();

    public void A09(C84783ws c84783ws, C201629hV c201629hV) {
        boolean z = c201629hV.A0J;
        c84783ws.A05(Boolean.valueOf(!z), "includeMask");
        if (z) {
            return;
        }
        C175518Hf c175518Hf = this.A08;
        Context context = this.A05;
        c84783ws.A05(c175518Hf.A00(context), "mask_supported_capabilities");
        c84783ws.A05(Boolean.valueOf(((InterfaceC22254Aia) C273418w.A0D(c175518Hf.A02)).Bci()), "includeDeviceConfig");
        c84783ws.A05(Build.MODEL, AnonymousClass000.A00(29));
        Object objValueOf = Integer.valueOf(c201629hV.A02 == -1 ? context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900b2) : 0);
        c84783ws.A05(objValueOf, "msqrd_instruction_image_width");
        c84783ws.A05(objValueOf, "msqrd_instruction_image_height");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add("ZIP");
        arrayListA0t.add("TAR_BROTLI");
        c84783ws.A05(arrayListA0t, "supported_compression_types");
    }

    public void A0A(C201629hV c201629hV) {
        C24750yX.A0G(c201629hV, 0);
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        Map map = this.A02;
        Future future = (Future) map.remove(c201629hV);
        if (future != null) {
            A07();
            future.cancel(true);
        }
        A0D(c201629hV);
        C84793wt c84793wtA02 = A02(c201629hV);
        A08();
        C85303yD c85303yDA0A = ECG.A0A(this.A07, c84793wtA02);
        C1E6.A0E(new C37813Hxv(c201629hV, this), c85303yDA0A, this.A03);
        map.put(c201629hV, c85303yDA0A);
    }

    public abstract void A0B(C201629hV c201629hV);

    public abstract void A0C(C201629hV c201629hV);

    public abstract void A0D(C201629hV c201629hV);

    @Override // p000X.C4EX
    public void AEA() {
        C125375vG c125375vG = this.A01;
        if (c125375vG != null) {
            c125375vG.A00 = null;
        }
        Map map = this.A02;
        if (map != null) {
            Set setKeySet = map.keySet();
            synchronized (map) {
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    Future future = (Future) map.remove((C201629hV) it.next());
                    if (future != null) {
                        A07();
                        future.cancel(true);
                    }
                }
            }
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        if (c4g2 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}

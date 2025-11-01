package com.facebook.messaging.banner.datafetch.quickpromotion.datasource;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000X.A82;
import p000X.AIG;
import p000X.AIJ;
import p000X.AbstractC165627oS;
import p000X.AbstractC171537zW;
import p000X.AbstractC18130li;
import p000X.AbstractC42681u7;
import p000X.AbstractC47224MeX;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.AnonymousClass794;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C113085Ry;
import p000X.C136386aP;
import p000X.C142566lf;
import p000X.C143726nf;
import p000X.C171527zV;
import p000X.C186318pn;
import p000X.C22429AlT;
import p000X.C22451Alr;
import p000X.C22613AoX;
import p000X.C273418w;
import p000X.C35811gf;
import p000X.C35821gg;
import p000X.C5L7;
import p000X.C5Rw;
import p000X.C6FS;
import p000X.C74D;
import p000X.HTL;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC161587hM;
import p000X.InterfaceC165477o2;
import p000X.InterfaceC880948m;
import p000X.MVj;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class GraphQLThreadViewQPDataSource extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0E = new AnonymousClass289(InterfaceC161587hM.class, "GraphQLThreadViewQPDataSource");
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public ThreadKey A08;
    public AnonymousClass289 A09;
    public AtomicBoolean A0A;
    public AtomicReference A0B;
    public AtomicReference A0C;
    public ThreadSummary A0D;

    /* JADX WARN: Removed duplicated region for block: B:50:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C186318pn c186318pn, GraphQLThreadViewQPDataSource graphQLThreadViewQPDataSource, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        if (C22613AoX.A03(42, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(graphQLThreadViewQPDataSource, interfaceC09350Kg, 42);
            }
        }
        Object objA01 = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        C143726nf c143726nf = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (c186318pn != null) {
                c22613AoX.A01 = graphQLThreadViewQPDataSource;
                c22613AoX.A02 = c186318pn;
                c22613AoX.A00 = 1;
                objA01 = A01(graphQLThreadViewQPDataSource, c22613AoX);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            }
            graphQLThreadViewQPDataSource.A09(c143726nf);
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        c186318pn = (C186318pn) c22613AoX.A02;
        graphQLThreadViewQPDataSource = (GraphQLThreadViewQPDataSource) c22613AoX.A01;
        C0AX.A01(objA01);
        ThreadSummary threadSummary = (ThreadSummary) objA01;
        if (threadSummary != null) {
            AtomicReference atomicReference = graphQLThreadViewQPDataSource.A0C;
            C171527zV c171527zV = (C171527zV) C273418w.A0D(graphQLThreadViewQPDataSource.A07);
            FbUserSession fbUserSession = graphQLThreadViewQPDataSource.A01;
            Context context = graphQLThreadViewQPDataSource.A00;
            atomicReference.set(c171527zV.A00(context, fbUserSession, (InterstitialTriggerContext) graphQLThreadViewQPDataSource.A0C.get(), graphQLThreadViewQPDataSource.A08, threadSummary, AbstractC171537zW.A00(context, fbUserSession, threadSummary, (Map) c186318pn.A01)));
            C136386aP c136386aP = (C136386aP) C273418w.A0D(graphQLThreadViewQPDataSource.A04);
            FbUserSession fbUserSession2 = graphQLThreadViewQPDataSource.A01;
            Context context2 = graphQLThreadViewQPDataSource.A00;
            InterstitialTrigger interstitialTrigger = (InterstitialTrigger) c186318pn.A00;
            QuickPromotionDefinition quickPromotionDefinitionA00 = c136386aP.A00(context2, fbUserSession2, new InterstitialTrigger(interstitialTrigger, (InterstitialTriggerContext) atomicReference.get()));
            if (quickPromotionDefinitionA00 != null) {
                MVj mVjA00 = AbstractC47224MeX.A00(A82.A00, (InterstitialTriggerContext) graphQLThreadViewQPDataSource.A0C.get(), quickPromotionDefinitionA00, ((HTL) C273418w.A0D(graphQLThreadViewQPDataSource.A05)).A1H(graphQLThreadViewQPDataSource.A00, graphQLThreadViewQPDataSource.A01, interstitialTrigger, quickPromotionDefinitionA00.A05(), quickPromotionDefinitionA00, "3545"));
                C74D c74d = new C74D();
                c74d.A01 = 10029;
                String str = quickPromotionDefinitionA00.title;
                if (str == null) {
                    str = "";
                }
                c74d.A02(str);
                String str2 = quickPromotionDefinitionA00.content;
                c74d.A0B = str2 != null ? str2 : "";
                QuickPromotionDefinition.Action action = quickPromotionDefinitionA00.dismissAction;
                c74d.A0Y = AnonymousClass001.A1S(action);
                QuickPromotionDefinition.ImageParameters imageParameters = quickPromotionDefinitionA00.imageParams;
                c74d.A0S = imageParameters != null ? imageParameters.uri : null;
                if (action != null) {
                    c74d.A07 = AIJ.A00;
                }
                QuickPromotionDefinition.Action action2 = quickPromotionDefinitionA00.primaryAction;
                if (action2 != null && !AbstractC18130li.A0Q(action2.title)) {
                    c74d.A0F = 2L;
                    c74d.A05(action2.title);
                    c74d.A06(C6FS.A1g.actionName);
                    c74d.A03 = quickPromotionDefinitionA00.template == QuickPromotionDefinition.TemplateType.A0g ? 2 : 1;
                }
                QuickPromotionDefinition.Action action3 = quickPromotionDefinitionA00.secondaryAction;
                if (action3 != null && !AbstractC18130li.A0Q(action3.title)) {
                    c74d.A0E = 1L;
                    c74d.A03(action3.title);
                    c74d.A04(C6FS.A1g.actionName);
                    c74d.A02 = 2;
                }
                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                C35821gg c35821ggA00 = C35811gf.A00();
                AnonymousClass289 anonymousClass289 = AIG.A01;
                AIG aig = new AIG();
                aig.A00 = mVjA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35821ggA00.A01(anonymousClass289, aig);
                c74d.A01(c35821ggA00.A00());
                c143726nf = new C143726nf(AbstractC165627oS.A0o(graphQLThreadViewQPDataSource.A02), new C142566lf(c74d));
            }
            graphQLThreadViewQPDataSource.A09(c143726nf);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(GraphQLThreadViewQPDataSource graphQLThreadViewQPDataSource, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        if (C22451Alr.A01(7, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(graphQLThreadViewQPDataSource, interfaceC09350Kg, 7);
            }
        }
        Object objA00 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ThreadSummary threadSummary = graphQLThreadViewQPDataSource.A0D;
            if (threadSummary != null) {
                return threadSummary;
            }
            C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(graphQLThreadViewQPDataSource.A03)).A02(graphQLThreadViewQPDataSource.A08);
            c113085RyA02.A02 = true;
            c22451Alr.A01 = graphQLThreadViewQPDataSource;
            c22451Alr.A00 = 1;
            objA00 = C5L7.A00(c113085RyA02.A00(), c22451Alr);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            graphQLThreadViewQPDataSource = (GraphQLThreadViewQPDataSource) c22451Alr.A01;
            C0AX.A01(objA00);
        }
        ThreadSummary threadSummary2 = (ThreadSummary) objA00;
        graphQLThreadViewQPDataSource.A0D = threadSummary2;
        return threadSummary2;
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        if (this.A0A.compareAndSet(false, true)) {
            this.A0B.set(AbstractC42681u7.A02(null, null, new C22429AlT(this, null, 44), AbstractC93754aD.A10(), 3));
        }
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        if (this.A0A.compareAndSet(true, false)) {
            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A0B.getAndSet(null);
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            this.A0C.set(null);
        }
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A09;
    }
}

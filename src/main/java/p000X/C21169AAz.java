package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.AAz */
/* loaded from: classes5.dex */
public final class C21169AAz implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f757$t;
    public final Object A00;

    public C21169AAz(Object obj, int i) {
        this.f757$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        C9GC c9gc;
        C194699Gj c194699Gj;
        C9GB c9gbA0w;
        C194689Gi c194689Gi;
        String strA0t;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        Activity activityA0D;
        Context applicationContext;
        HT4 ht4;
        HT4 ht4A0J5;
        HT4 ht4A0F;
        HT4 ht42;
        if (this.f757$t == 0) {
            if (interfaceC50532OXf == null || (c9gc = (C9GC) interfaceC50532OXf.BAr()) == null || (c194699Gj = (C194699Gj) c9gc.A0T(C194699Gj.class, -186776911)) == null || (c9gbA0w = c194699Gj.A0w()) == null || (c194689Gi = (C194689Gi) c9gbA0w.A0L(-2054301722, C194689Gi.class, -1114774483)) == null) {
                return;
            }
            C9WR c9wr = (C9WR) this.A00;
            AnonymousClass289 anonymousClass289 = C9WR.A08;
            Context context = c9wr.A00;
            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
            Uri.Builder builderAppendPath = new Uri.Builder().scheme("android.resource").authority(context.getResources().getResourcePackageName(C01892.mk_logo_circle)).appendPath(context.getResources().getResourceTypeName(C01892.mk_logo_circle));
            context.getResources();
            Uri uriBuild = builderAppendPath.appendPath("mk_logo_circle").build();
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            AnonymousClass289 anonymousClass2892 = C9I6.A01;
            String strA0t2 = c194689Gi.A0t(1583504483);
            if (strA0t2 == null) {
                strA0t2 = C33651cP.A0k;
            }
            C24750yX.A0G(strA0t2, 1);
            C9I6 c9i6 = new C9I6();
            c9i6.A00 = strA0t2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass2892, c9i6);
            HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ColorDrawable colorDrawable = new ColorDrawable(migColorScheme.BHB());
            C9GA c9gaA0w = c194689Gi.A0w();
            String strA0k = c9gaA0w != null ? c9gaA0w.A0k() : null;
            if (strA0k == null) {
                strA0k = "";
            }
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A03;
            C2N6.A07(heterogeneousMapA00, "metadata");
            C174088Ay c174088Ay = new C174088Ay(colorDrawable, null, null, null, c29v, c29t, migColorScheme, heterogeneousMapA00, null, null, null, null, null, null, null, null, null, "", "", "", "", "", strA0k, AbstractC93764aE.A0e("metadata", hashSetA0x, hashSetA0x), 10023, false);
            String strA0q = c194689Gi.A0q();
            c9wr.A09(new C197159Qj(null, null, c174088Ay, uriBuild.toString(), null, strA0q != null ? strA0q : "", null));
            return;
        }
        if (interfaceC50532OXf == null || (ht4 = (HT4) interfaceC50532OXf.BAr()) == null || (ht4A0J5 = C18N.A0J(ht4, C9FK.class, -708702006, -1077446282)) == null || (ht4A0F = AbstractC165607oQ.A0F(ht4A0J5, C9FJ.class, -296381580)) == null || (ht42 = (HT4) AbstractC12100Xa.A0V(AbstractC165607oQ.A0x(ht4A0F, C9FI.class, 1735260672, 910287395))) == null) {
            strA0t = null;
            if (interfaceC50532OXf != null) {
            }
            ((C95204d1) this.A00).A01(strA0t);
        }
        strA0t = ht42.A0t(339103435);
        HT4 ht43 = (HT4) interfaceC50532OXf.BAr();
        if (ht43 != null && (ht4A0J = C18N.A0J(ht43, C9FK.class, -708702006, -1077446282)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C9FH.class, -349370106, -1250974676)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C9FG.class, -566933834, -52601546)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, C9FF.class, -582638088, 2010439625)) != null) {
            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J4, C9FE.class, 952164063, -176659226);
            if (!immutableListA0x.isEmpty() && ((TreeJNI) immutableListA0x.get(0)).getBooleanValue(-109284052)) {
                C95204d1 c95204d1 = (C95204d1) this.A00;
                int intValue = ((TreeJNI) immutableListA0x.get(0)).getIntValue(-1573145462);
                int intValue2 = ((TreeJNI) immutableListA0x.get(0)).getIntValue(1725551537);
                ImmutableList immutableListA0d = AbstractC165607oQ.A0G(immutableListA0x, 0).A0d(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(249), 1752126900);
                C24750yX.A0C(immutableListA0d);
                ((C110365Fe) C273418w.A0D(c95204d1.A02)).A01(C0RG.A00, strA0t != null ? C18O.A0c(strA0t) : null);
                ((C110365Fe) C273418w.A0D(c95204d1.A02)).A01(C0RG.A01, C18N.A0l(intValue));
                ((C110365Fe) C273418w.A0D(c95204d1.A02)).A01(C0RG.A0C, C18N.A0l(intValue2));
                C110365Fe c110365Fe = (C110365Fe) C273418w.A0D(c95204d1.A02);
                Integer num = C0RG.A0N;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableListA0d.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C24750yX.A0G(next, 0);
                    C25D[] c25dArrValues = C25D.values();
                    int length = c25dArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            C25D c25d = c25dArrValues[i];
                            if (C24750yX.areEqual(c25d.capitalizedDay, next)) {
                                Integer numValueOf = Integer.valueOf(c25d.msysValue);
                                if (numValueOf != null) {
                                    arrayListA0t.add(numValueOf);
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                }
                c110365Fe.A01(num, C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t, null));
                c95204d1.A07 = false;
                if (c95204d1.A05 != null || (activityA0D = ((C1GO) C273418w.A0D(c95204d1.A01)).A0D()) == null || (applicationContext = activityA0D.getApplicationContext()) == null) {
                    return;
                }
                ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = ((ScheduledExecutorService) C272118f.A01(16431)).scheduleWithFixedDelay(new RunnableC21633AUf(applicationContext, AbstractC29061Hl.A02(c95204d1.A00, 67935), c95204d1, new C0BN()), 0L, 10L, TimeUnit.SECONDS);
                C24750yX.A0K(scheduledFutureScheduleWithFixedDelay, "null cannot be cast to non-null type java.util.concurrent.ScheduledFuture<*>");
                c95204d1.A05 = scheduledFutureScheduleWithFixedDelay;
                return;
            }
        }
        ((C95204d1) this.A00).A01(strA0t);
    }
}

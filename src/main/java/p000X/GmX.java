package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.forked.viewer.model.InlineActivityInfo;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.model.montagemetadata.MontageStoryLocationData;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public final class GmX implements HN1 {
    public static final String A07 = GmX.class.getName();
    public Context A00;
    public FbUserSession A01;
    public F7d A02;
    public C64N A03;
    public G2O A04;
    public C4GJ A05;
    public Function2 A06;

    public static MontageMetadata A00(MontageMetadata montageMetadata) {
        C30661EZw c30661EZw = montageMetadata.A00;
        Float f = montageMetadata.A0C;
        boolean z = montageMetadata.A0O;
        boolean z2 = montageMetadata.A0P;
        boolean z3 = montageMetadata.A0Q;
        boolean z4 = montageMetadata.A0R;
        String str = montageMetadata.A0H;
        String str2 = montageMetadata.A0I;
        boolean z5 = montageMetadata.A0S;
        boolean z6 = montageMetadata.A0T;
        InlineActivityInfo inlineActivityInfo = montageMetadata.A02;
        Float f2 = montageMetadata.A0D;
        boolean z7 = montageMetadata.A0U;
        boolean z8 = montageMetadata.A0V;
        Long l = montageMetadata.A0E;
        String str3 = montageMetadata.A0J;
        Boolean bool = montageMetadata.A0B;
        MontageActorInfo montageActorInfo = montageMetadata.A04;
        String str4 = montageMetadata.A0K;
        C31442Emh c31442Emh = montageMetadata.A06;
        String str5 = montageMetadata.A0L;
        MontageStoryLocationData montageStoryLocationData = montageMetadata.A05;
        String str6 = montageMetadata.A0M;
        ImmutableList immutableList = montageMetadata.A07;
        String str7 = montageMetadata.A0N;
        ImmutableList immutableList2 = montageMetadata.A08;
        ImmutableList immutableList3 = montageMetadata.A09;
        ImmutableList immutableList4 = montageMetadata.A0A;
        boolean z9 = montageMetadata.A0X;
        Long l2 = montageMetadata.A0F;
        return new MontageMetadata(c30661EZw, montageMetadata.A01, inlineActivityInfo, montageMetadata.A03, montageActorInfo, montageStoryLocationData, c31442Emh, immutableList, immutableList2, immutableList3, immutableList4, bool, f, f2, l, l2, montageMetadata.A0G, str, str2, str3, str4, str5, str6, str7, z, z2, z3, z4, z5, z6, z7, z8, false, z9);
    }

    @Override // p000X.HN1
    public void BiL(MontageCard montageCard) {
        String str;
        MontageBucketPreview montageBucketPreview;
        MontageMetadata montageMetadata;
        MontageMetadata montageMetadata2 = montageCard.A0A;
        if (montageMetadata2 == null || (str = montageMetadata2.A0I) == null) {
            C18960nH.A0E(A07, "Cannot mark story read, story feed encoded id is null");
            return;
        }
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "story_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        C1E6.A0E(new H8A(5), ECI.A0p(C1O9.A02(this.A01), AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C31206Eio.class, "MontageMarkSeenMutation", null, "input", "fbandroid", 916447490, 384, 522556248L, 522556248L, false, true)), 1567251216773138L), ECI.A18());
        G2O g2o = this.A04;
        C64N c64n = this.A03;
        Function2 function2 = this.A06;
        C24750yX.A0G(c64n, 1);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) montageCard);
        C4GG c4ggA0m = ECI.A0m(immutableListM411of);
        while (c4ggA0m.hasNext()) {
            MontageCard montageCard2 = (MontageCard) c4ggA0m.next();
            Set set = g2o.A02;
            String str2 = montageCard2.A0G;
            C24750yX.A0C(str2);
            set.add(str2);
        }
        H99 h99A01 = C64N.A01(c64n);
        try {
            C0SN c0sn = new C0SN(0);
            C0SN c0sn2 = new C0SN(0);
            C4GG c4ggA0e = C18N.A0e(immutableListM411of);
            while (c4ggA0e.hasNext()) {
                MontageCard montageCard3 = (MontageCard) c4ggA0e.next();
                c0sn.add(Long.valueOf(montageCard3.A03));
                String str3 = montageCard3.A0G;
                C24750yX.A0C(str3);
                c0sn2.add(str3);
            }
            Iterator it = c0sn.iterator();
            while (it.hasNext()) {
                long jA07 = ECI.A07(it);
                Map map = c64n.A07;
                Long lValueOf = Long.valueOf(jA07);
                C32746Faj c32746Faj = (C32746Faj) map.get(lValueOf);
                if (c32746Faj == null) {
                    break;
                }
                MontageBucketInfo montageBucketInfo = c32746Faj.A01;
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                ImmutableList immutableList = montageBucketInfo.A02;
                int size = immutableList.size();
                C4GG c4ggA0e2 = C18N.A0e(immutableList);
                boolean z = false;
                while (c4ggA0e2.hasNext()) {
                    MontageCard montageCard4 = (MontageCard) c4ggA0e2.next();
                    if (c0sn2.contains(montageCard4.A0G)) {
                        Message message = montageCard4.A06;
                        C56582g3 c56582g3 = new C56582g3(montageCard4);
                        MontageMetadata montageMetadata3 = montageCard4.A0A;
                        if (montageMetadata3 != null) {
                            c56582g3.A0A = A00(montageMetadata3);
                        }
                        if (message != null && (montageMetadata = message.A0X) != null) {
                            C5QF c5qfA0k = ECF.A0k(message);
                            c5qfA0k.A0X = A00(montageMetadata);
                            c56582g3.A06 = AbstractC93734aB.A0g(c5qfA0k);
                        }
                        c56582g3.A0T = false;
                        builderA0x.add((Object) c56582g3.A00());
                    } else {
                        builderA0x.add((Object) montageCard4);
                        MontageMetadata montageMetadata4 = montageCard4.A0A;
                        if (montageMetadata4 != null && montageMetadata4.A0W) {
                            z = true;
                        }
                    }
                }
                new HashSet();
                boolean z2 = montageBucketInfo.A05;
                long j = montageBucketInfo.A01;
                int i = montageBucketInfo.A00;
                ImmutableList immutableList2 = montageBucketInfo.A03;
                HashSet hashSetA0y = C18N.A0y(montageBucketInfo.A04);
                ImmutableList immutableListBuild = builderA0x.build();
                if (immutableListBuild == null) {
                    C2N6.A07(immutableListBuild, "cards");
                    throw C0RU.createAndThrow();
                }
                MontageBucketInfo montageBucketInfo2 = new MontageBucketInfo(immutableListBuild, immutableList2, hashSetA0y, i, j, z2);
                MontageBucketPreview montageBucketPreviewA0B = ((C6GH) c64n.A03.get()).A0B(c64n.A01, montageBucketInfo2, null, montageBucketInfo2.A00, c32746Faj.A04);
                if (montageBucketPreviewA0B == null && (montageBucketPreview = c32746Faj.A02) != null && montageBucketPreview.A04.A0N) {
                    montageBucketPreviewA0B = montageBucketPreview;
                    if (!z) {
                        montageBucketPreviewA0B = MontageBucketPreview.A0H.A01((MontageCard) AbstractC93744aC.A0g(immutableList, 0), montageBucketPreview.A08, 0, false, montageBucketPreview.A0D);
                    }
                }
                C34210GCq c34210GCq = new C34210GCq();
                c34210GCq.A01(c32746Faj);
                c34210GCq.A01 = montageBucketInfo2;
                c34210GCq.A02 = montageBucketPreviewA0B;
                c64n.A09(c34210GCq.A00());
                if (!z && function2 != null) {
                    long j2 = ECF.A0s(immutableList, size - 1).A05;
                    function2.invoke(lValueOf, j2 > 0 ? Long.valueOf(j2 + 86400000) : null);
                }
            }
            if (h99A01 != null) {
                h99A01.close();
            }
            ((C476427v) C273418w.A0D(g2o.A01)).A03(new C56Q());
        } finally {
        }
    }
}

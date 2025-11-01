package p000X;

import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureData;
import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureInfo;
import com.facebook.inspiration.contextualmetadata.model.InspirationIdScoreFeatureValue;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Qhr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53880Qhr {
    public static final C53880Qhr A00 = new C53880Qhr();

    public static final Set A00(String str) {
        List listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0w) {
            EnumC52210Pfz[] enumC52210PfzArrValues = EnumC52210Pfz.values();
            int length = enumC52210PfzArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    EnumC52210Pfz enumC52210Pfz = enumC52210PfzArrValues[i];
                    if (C24750yX.areEqual(enumC52210Pfz.shortName, obj)) {
                        arrayListA0t.add(enumC52210Pfz);
                        break;
                    }
                    i++;
                }
            }
        }
        return AbstractC12100Xa.A0x(arrayListA0t);
    }

    public final ImmutableList A01(ImmutableList immutableList, Set set) {
        String str;
        ArrayList<InspirationContextualFeatureInfo> arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (set.contains(((InspirationContextualFeatureInfo) next).A00())) {
                arrayListA0t.add(next);
            }
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        for (InspirationContextualFeatureInfo inspirationContextualFeatureInfo : arrayListA0t) {
            C24750yX.A0F(inspirationContextualFeatureInfo);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(5);
            c58472jeA0H.A0A("feature_name", inspirationContextualFeatureInfo.A00().toString());
            c58472jeA0H.A0A("feature_type", inspirationContextualFeatureInfo.A01().toString());
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(6);
            InspirationContextualFeatureData inspirationContextualFeatureDataA02 = inspirationContextualFeatureInfo.A02();
            Double d = inspirationContextualFeatureDataA02.A04;
            if (d != null) {
                c58472jeA0H2.A08("dense_feature_value", d);
            } else {
                ImmutableList immutableListA01 = inspirationContextualFeatureDataA02.A02;
                if (immutableListA01 != null) {
                    str = "id_list_feature_value";
                } else {
                    ImmutableList immutableList2 = inspirationContextualFeatureDataA02.A03;
                    if (immutableList2 != null) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG c4ggA0e = C18N.A0e(immutableList2);
                        while (c4ggA0e.hasNext()) {
                            InspirationIdScoreFeatureValue inspirationIdScoreFeatureValue = (InspirationIdScoreFeatureValue) c4ggA0e.next();
                            C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(7);
                            c58472jeA0H3.A09("id", Integer.valueOf(inspirationIdScoreFeatureValue.A01));
                            c58472jeA0H3.A08("value", Double.valueOf(inspirationIdScoreFeatureValue.A00));
                            builder.add((Object) c58472jeA0H3);
                        }
                        immutableListA01 = C1C4.A01(builder);
                        str = "id_score_list_feature_value";
                    } else {
                        immutableListA01 = inspirationContextualFeatureDataA02.A01;
                        if (immutableListA01 != null) {
                            str = "embedding_feature_value";
                        } else {
                            String str2 = inspirationContextualFeatureDataA02.A05;
                            if (str2 != null) {
                                c58472jeA0H2.A0A("string_feature_value", str2);
                            }
                        }
                    }
                }
                c58472jeA0H2.A0B(str, immutableListA01);
            }
            c58472jeA0H.A06(c58472jeA0H2, AbstractC44809L6o.A00(417));
            builderA0x.add((Object) c58472jeA0H);
        }
        return C1C4.A01(builderA0x);
    }
}

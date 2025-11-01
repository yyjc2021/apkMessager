package p000X;

import com.facebook.camerarollprocessor.model.MediaFeatureData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Oyg */
/* loaded from: classes10.dex */
public final class C51712Oyg extends AbstractC53594QQj {
    public final C273418w A02 = C273318u.A00(66216);
    public final C273418w A00 = C273318u.A00(98420);
    public final C273418w A01 = C273518x.A00(148521);

    public static final ImmutableMap A00(C51712Oyg c51712Oyg, String str, int i) {
        try {
            c51712Oyg.A01().A01("deserialize_media_feature_data_start", i);
            C0M4 c0m4 = c51712Oyg.A00.A00;
            Object objA0S = ((C47P) c0m4.get()).A0S(str, HashMap.class);
            C24750yX.A0K(objA0S, AbstractC44809L6o.A00(62));
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA10 = AnonymousClass001.A10((AbstractMap) objA0S);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                mapA0w.put(C18O.A0c(AnonymousClass001.A0j(entryA13)), ((C47P) c0m4.get()).A0S(AnonymousClass001.A0i(entryA13), MediaFeatureData.class));
            }
            c51712Oyg.A01().A01("deserialize_media_feature_data_end", i);
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
            C24750yX.A0F(immutableMapCopyOf);
            return immutableMapCopyOf;
        } catch (IOException e) {
            C18960nH.A0H("camera_roll_inspiration_disk_storage_convert_data", AbstractC10760Rg.A0Z("error converting data ", str), e);
            c51712Oyg.A01().A00(i, "error_deserialize_media_feature_data");
            ImmutableMap immutableMap = RegularImmutableMap.A03;
            C24750yX.A0F(immutableMap);
            return immutableMap;
        }
    }
}

package com.facebook.search.api.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes8.dex */
public class BatchGraphSearchJsonResponseDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public BatchGraphSearchJsonResponseDeserializer() {
        this.A00 = BatchGraphSearchJsonResponse.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (BatchGraphSearchJsonResponseDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode != -1857640538) {
                    if (iHashCode == 3076010 && str.equals("data")) {
                        fbJsonFieldA0B = FbJsonField.jsonField(BatchGraphSearchJsonResponse.class.getDeclaredField("data"), GraphSearchTypeaheadJsonResult.class, (AbstractC64452vz) null);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("summary")) {
                        fbJsonFieldA0B = C18Q.A0A(BatchGraphSearchJsonResponse.class, "numTopResultsToShow");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}

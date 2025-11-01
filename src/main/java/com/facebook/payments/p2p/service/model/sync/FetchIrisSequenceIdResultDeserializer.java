package com.facebook.payments.p2p.service.model.sync;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes8.dex */
public class FetchIrisSequenceIdResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FetchIrisSequenceIdResultDeserializer() {
        this.A00 = FetchIrisSequenceIdResult.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FetchIrisSequenceIdResultDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                if (str.hashCode() == -62217171 && str.equals("iris_sequence_id")) {
                    fbJsonFieldA0B = C18Q.A0A(FetchIrisSequenceIdResult.class, "mIrisSequenceId");
                    A00.put(str, fbJsonFieldA0B);
                } else {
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

package com.facebook.common.json;

import android.util.Base64;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.google.common.base.Throwables;
import java.io.IOException;
import java.nio.ByteBuffer;
import p000X.AbstractC47126Mcm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C4MV;
import p000X.C58482jf;

/* loaded from: classes9.dex */
public class TreeFragmentModelBase64Deserializer extends FbJsonDeserializer {
    public Class A00;

    @Override // com.facebook.common.json.FbJsonDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        try {
            String strA25 = abstractC78133k5.A25();
            if (strA25 == null) {
                return null;
            }
            int iA00 = AbstractC47126Mcm.A00(strA25);
            if (strA25.startsWith("type_tag:")) {
                strA25 = strA25.substring(18);
            }
            return C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).deserializeTreeFromByteBuffer(ByteBuffer.wrap(Base64.decode(strA25, 2)), this.A00, iA00);
        } catch (Exception e) {
            Throwables.propagateIfPossible(e, IOException.class);
            AbstractC53796QbS.A01(abstractC78133k5, this.A00, e);
            throw C0RU.createAndThrow();
        }
    }
}

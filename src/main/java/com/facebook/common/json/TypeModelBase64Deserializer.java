package com.facebook.common.json;

import android.util.Base64;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000X.AbstractC47126Mcm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C4MV;
import p000X.C50278OJw;
import p000X.C58482jf;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class TypeModelBase64Deserializer extends FbJsonDeserializer {
    @Override // com.facebook.common.json.FbJsonDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        int iPosition;
        try {
            String strA25 = abstractC78133k5.A25();
            if (strA25 == null) {
                return null;
            }
            if (!strA25.startsWith("fltb:")) {
                Preconditions.checkState(strA25.startsWith("tree:"));
                String strReplaceFirst = strA25.replaceFirst("tree:", "");
                int iA00 = AbstractC47126Mcm.A00(strReplaceFirst);
                if (strReplaceFirst != null && strReplaceFirst.startsWith("type_tag:")) {
                    strReplaceFirst = strReplaceFirst.substring(18);
                }
                return C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).deserializeTreeFromByteBuffer(ByteBuffer.wrap(Base64.decode(strReplaceFirst, 2)), this.A00, iA00);
            }
            String strReplaceFirst2 = strA25.replaceFirst("fltb:", "");
            int iA002 = AbstractC47126Mcm.A00(strReplaceFirst2);
            if (strReplaceFirst2 != null && strReplaceFirst2.startsWith("type_tag:")) {
                strReplaceFirst2 = strReplaceFirst2.substring(18);
            }
            try {
                this.A00.getDeclaredConstructor(Integer.TYPE, int[].class).newInstance(Integer.valueOf(iA002), null);
                ByteBuffer byteBufferDuplicate = ByteBuffer.wrap(Base64.decode(strReplaceFirst2, 2)).duplicate();
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                byteBufferDuplicate.order(byteOrder);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    byteBufferDuplicate.order(byteOrder);
                    synchronized (byteBufferDuplicate) {
                        iPosition = byteBufferDuplicate.position();
                    }
                    if (byteBufferDuplicate.getInt(iPosition) + iPosition > 0) {
                        throw AnonymousClass001.A0q("initFromMutableFlatBuffer is not supported");
                    }
                    return null;
                } catch (IndexOutOfBoundsException | Exception e) {
                    throw new C50278OJw("", e);
                }
            } catch (Exception e2) {
                throw C18N.A0r("Can't create model object", e2);
            }
        } catch (Exception e3) {
            Throwables.propagateIfPossible(e3, IOException.class);
            AbstractC53796QbS.A01(abstractC78133k5, this.A00, e3);
            throw C0RU.createAndThrow();
        }
    }
}

package com.facebook.interstitial.api;

import android.util.Base64;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.io.IOException;
import java.nio.ByteBuffer;
import p000X.AbstractC120575mF;
import p000X.AnonymousClass001;
import p000X.C119095j9;
import p000X.C58482jf;
import p000X.InterfaceC50833Of3;
import p000X.InterfaceC58382jU;
import p000X.InterfaceC61012pg;
import p000X.InterfaceC76453fL;

@AutoGenJsonSerializer
@JsonDeserialize(using = GraphQLInterstitialsResultDeserializer.class)
@JsonSerialize(using = GraphQLInterstitialsResultSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes4.dex */
public final class GraphQLInterstitialsResult implements InterfaceC76453fL {
    public C119095j9 A00;
    public String A01;

    @JsonProperty("fetchTimeMs")
    public final long clientTimeMs;

    @JsonProperty("valid")
    public final boolean isValid;

    @JsonProperty("maxViews")
    public final int maxViews;

    @JsonProperty("nuxId")
    public final String nuxID;

    @JsonProperty("rank")
    public final int rank;

    public GraphQLInterstitialsResult(C119095j9 c119095j9, String str, String str2, int i, int i2, long j, boolean z) {
        this.A00 = c119095j9;
        this.clientTimeMs = j;
        this.isValid = z;
        this.nuxID = str;
        this.rank = i;
        this.maxViews = i2;
        this.A01 = str2;
    }

    @JsonProperty("tree_model")
    private final void setModel(String str) {
        this.A01 = str;
    }

    public final C119095j9 A00() {
        String str;
        C119095j9 c119095j9 = this.A00;
        if (c119095j9 == null && (str = this.A01) != null) {
            try {
                c119095j9 = (C119095j9) C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).deserializeTreeFromByteBuffer(ByteBuffer.wrap(Base64.decode(str, 2)), C119095j9.class, -832065796);
                this.A00 = c119095j9;
            } catch (IOException unused) {
                throw AnonymousClass001.A0L("Exception during deserialization of TreeModel");
            }
        }
        return c119095j9;
    }

    @Override // p000X.InterfaceC76453fL
    public long AG8() {
        return this.clientTimeMs;
    }

    @Override // p000X.InterfaceC76453fL
    public int Ay6() {
        return this.maxViews;
    }

    @Override // p000X.InterfaceC76453fL
    public String B2s() {
        return this.nuxID;
    }

    @Override // p000X.InterfaceC76453fL
    public int B8S() {
        return this.rank;
    }

    @Override // p000X.InterfaceC76453fL
    public void Cie(InterfaceC58382jU interfaceC58382jU, String str) {
        AbstractC120575mF abstractC120575mF;
        InterfaceC61012pg interfaceC61012pg;
        if (interfaceC58382jU instanceof InterfaceC50833Of3) {
            InterfaceC50833Of3 interfaceC50833Of3 = (InterfaceC50833Of3) interfaceC58382jU;
            Class clsAqU = interfaceC50833Of3.AqU();
            boolean z = interfaceC58382jU instanceof AbstractC120575mF;
            if (!clsAqU.isInstance(A00())) {
                interfaceC61012pg = null;
                if (!z) {
                    interfaceC50833Of3.Cig(null);
                    return;
                }
                abstractC120575mF = (AbstractC120575mF) interfaceC58382jU;
            } else if (!z) {
                interfaceC50833Of3.Cig(clsAqU.cast(A00()));
                return;
            } else {
                abstractC120575mF = (AbstractC120575mF) interfaceC58382jU;
                interfaceC61012pg = (InterfaceC61012pg) clsAqU.cast(A00());
            }
            abstractC120575mF.A00.A07(interfaceC61012pg, str);
        }
    }

    @JsonProperty("tree_model")
    public final String getModelString() {
        String str = this.A01;
        if (str != null || this.A00 == null) {
            return str;
        }
        try {
            ByteBuffer byteBufferSerializeTreeToByteBuffer = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).serializeTreeToByteBuffer(this.A00);
            byte[] bArr = new byte[byteBufferSerializeTreeToByteBuffer.limit()];
            byteBufferSerializeTreeToByteBuffer.get(bArr);
            String strEncodeToString = Base64.encodeToString(bArr, 2);
            this.A01 = strEncodeToString;
            return strEncodeToString;
        } catch (IOException unused) {
            throw AnonymousClass001.A0L("Exception during serialization of TreeModel");
        }
    }

    @Override // p000X.InterfaceC76453fL
    public boolean isValid() {
        return this.isValid;
    }

    public GraphQLInterstitialsResult() {
        this(null, null, null, 0, 0, 0L, false);
    }
}

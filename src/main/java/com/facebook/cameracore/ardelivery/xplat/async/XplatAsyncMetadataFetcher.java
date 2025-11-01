package com.facebook.cameracore.ardelivery.xplat.async;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import p000X.AbstractC165597oP;
import p000X.AbstractC175198Fr;
import p000X.AbstractC36434HSp;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C1C4;
import p000X.C209679yO;
import p000X.C24750yX;
import p000X.C43769Kkr;
import p000X.C48244Mxn;
import p000X.C49374Nmy;
import p000X.C49380Nn4;
import p000X.C49393NnK;
import p000X.InterfaceC89604Fx;
import p000X.MH7;
import p000X.MTR;
import p000X.N5T;
import p000X.Ni4;
import p000X.ORX;

/* loaded from: classes9.dex */
public final class XplatAsyncMetadataFetcher {
    public ORX metadataDownloader;

    public XplatAsyncMetadataFetcher(ORX orx) {
        C24750yX.A0G(orx, 1);
        this.metadataDownloader = orx;
    }

    public final void clearMetadataCache() {
        ((Ni4) this.metadataDownloader).A03.clear();
    }

    public final void fetchAsyncAssetMetadata(String str, String str2, XplatAsyncMetadataCompletionCallback xplatAsyncMetadataCompletionCallback) {
        AbstractC93764aE.A13(str, str2, xplatAsyncMetadataCompletionCallback);
        ORX orx = this.metadataDownloader;
        C48244Mxn c48244Mxn = new C48244Mxn(xplatAsyncMetadataCompletionCallback);
        Ni4 ni4 = (Ni4) orx;
        synchronized (ni4) {
            MTR mtr = (MTR) ni4.A03.get(str);
            if (mtr != null) {
                c48244Mxn.A00(mtr);
            }
            try {
                Object objA0n = AbstractC93754aD.A0n(N5T.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.cameracore.ardelivery.blocksv5.FetchBlockV5MetadataQuery.BuilderForBlockIds");
                C49393NnK c49393NnK = (C49393NnK) objA0n;
                ImmutableList immutableListA0y = AbstractC93734aB.A0y(str);
                GraphQlQueryParamSet graphQlQueryParamSet = c49393NnK.A01;
                graphQlQueryParamSet.A07("block_ids", immutableListA0y);
                graphQlQueryParamSet.A01(C209679yO.A00(ni4.A00, ni4.A02), AbstractC165597oP.A00(53));
                ImmutableList immutableListM412of = ImmutableList.m412of((Object) "ZIP", (Object) "TAR_BROTLI");
                C24750yX.A0C(immutableListM412of);
                graphQlQueryParamSet.A07(AbstractC36434HSp.A00(411), immutableListM412of);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                Map mapA00 = AbstractC175198Fr.A00();
                C24750yX.A0C(mapA00);
                Boolean bool = true;
                if (bool.equals(mapA00.get(AbstractC165597oP.A00(524)))) {
                    builderA0x.add((Object) "ETC");
                }
                if (bool.equals(mapA00.get(AbstractC165597oP.A00(692)))) {
                    builderA0x.add((Object) "PVR");
                }
                if (bool.equals(mapA00.get("astc_compression"))) {
                    builderA0x.add((Object) "ASTC");
                }
                if (bool.equals(mapA00.get("none"))) {
                    builderA0x.add((Object) AbstractC165597oP.A00(391));
                }
                graphQlQueryParamSet.A07("supported_texture_formats", C1C4.A01(builderA0x));
                graphQlQueryParamSet.A06("effect_id", str2);
                InterfaceC89604Fx interfaceC89604FxACR = c49393NnK.ACR();
                if (interfaceC89604FxACR instanceof AbstractC91064Mx) {
                    ((AbstractC91064Mx) interfaceC89604FxACR).A04 = 604800000L;
                }
                C24750yX.A0F(interfaceC89604FxACR);
                C43769Kkr c43769Kkr = new C43769Kkr(c48244Mxn, 23);
                ni4.A01.ASb(new C49374Nmy(c43769Kkr, 1), new C49380Nn4(ni4, c48244Mxn, c43769Kkr, str, 0), interfaceC89604FxACR);
            } catch (Exception e) {
                if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                    throw e;
                }
                throw AnonymousClass001.A0U(e);
            }
        }
    }

    public final XplatAsyncMetadataResponse fetchMetadataFromCache(String str) {
        C24750yX.A0G(str, 0);
        MTR mtr = (MTR) ((Ni4) this.metadataDownloader).A03.get(str);
        if (mtr == null) {
            return null;
        }
        String str2 = mtr.A02;
        String str3 = mtr.A00;
        String str4 = mtr.A03;
        MH7 xplatCompressionType = ARRequestAsset.CompressionMethod.toXplatCompressionType(ARRequestAsset.CompressionMethod.fromString(mtr.A01));
        C24750yX.A0C(xplatCompressionType);
        return new XplatAsyncMetadataResponse(str2, str3, str4, xplatCompressionType);
    }

    public final ORX getMetadataDownloader() {
        return this.metadataDownloader;
    }

    public final void setMetadataDownloader(ORX orx) {
        C24750yX.A0G(orx, 0);
        this.metadataDownloader = orx;
    }
}

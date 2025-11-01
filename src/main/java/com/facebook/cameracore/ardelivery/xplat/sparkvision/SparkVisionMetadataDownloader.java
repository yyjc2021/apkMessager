package com.facebook.cameracore.ardelivery.xplat.sparkvision;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.sparkvision.SparkVisionMetadataResponse;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C43769Kkr;
import p000X.C48168MvA;
import p000X.C48338MzY;
import p000X.C48437N5c;
import p000X.C49374Nmy;
import p000X.C49397NnO;
import p000X.C4GG;
import p000X.C4JT;
import p000X.C58472je;
import p000X.EnumC46609MHr;
import p000X.InterfaceC50788OeI;
import p000X.InterfaceC50820Oeo;
import p000X.InterfaceC89604Fx;
import p000X.LF8;
import p000X.MMH;
import p000X.NG2;

/* loaded from: classes9.dex */
public final class SparkVisionMetadataDownloader {
    public final C4JT graphQLQueryExecutor;

    public SparkVisionMetadataDownloader(C4JT c4jt) {
        C24750yX.A0G(c4jt, 1);
        this.graphQLQueryExecutor = c4jt;
    }

    private final InterfaceC89604Fx makeQuery(ImmutableList immutableList) throws Exception {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(157);
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) "TAR_BROTLI", (Object) "None");
        c58472jeA0H.A0B("bytecodeVersion", AnonymousClass001.A0t());
        c58472jeA0H.A0B("supportedCompressions", immutableListM412of);
        try {
            Object objA0n = AbstractC93754aD.A0n(C48437N5c.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.cameracore.ardelivery.graphql.NativeMLModelBatchedQuery.BuilderForModelRequestMetadatas");
            C49397NnO c49397NnO = (C49397NnO) objA0n;
            C24750yX.A0G(immutableList, 0);
            GraphQlQueryParamSet graphQlQueryParamSet = c49397NnO.A01;
            graphQlQueryParamSet.A07("model_request_metadatas", immutableList);
            graphQlQueryParamSet.A01(c58472jeA0H, "client_capability_metadata");
            InterfaceC89604Fx interfaceC89604FxACR = c49397NnO.ACR();
            C24750yX.A0F(interfaceC89604FxACR);
            return interfaceC89604FxACR;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }

    private final ImmutableList makeRequest(List list) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(158);
            C24750yX.A0G(strA0h, 0);
            c58472jeA0H.A0A("name", strA0h);
            builder.add((Object) c58472jeA0H);
        }
        return C1C4.A01(builder);
    }

    public final SparkVisionMetadataResponse parseResults(ImmutableList immutableList) throws MMH {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            InterfaceC50788OeI interfaceC50788OeI = (InterfaceC50788OeI) c4ggA0e.next();
            String name = interfaceC50788OeI != null ? interfaceC50788OeI.getName() : null;
            ImmutableList immutableListAZh = interfaceC50788OeI.AZh();
            if (name == null || immutableListAZh.size() == 0 || immutableListAZh.size() > 1) {
                C48338MzY c48338MzY = new C48338MzY();
                c48338MzY.A00 = EnumC46609MHr.METADATA_FETCH_FAILED;
                throw c48338MzY.A00();
            }
            InterfaceC50820Oeo interfaceC50820Oeo = (InterfaceC50820Oeo) AbstractC12100Xa.A0U(immutableListAZh);
            String id = interfaceC50820Oeo.getId();
            if (id == null) {
                id = "";
            }
            linkedHashMapA10.put(name, new XplatRemoteAsset(ARRequestAsset.A00(ARRequestAsset.CompressionMethod.fromString(String.valueOf(interfaceC50820Oeo.Aff())), null, null, "", interfaceC50820Oeo.BMJ(), name, id, interfaceC50820Oeo.AyE(), null, interfaceC50820Oeo.BEr(), null, null, null, interfaceC50820Oeo.Aon(), 0L, false, false, false, false)));
        }
        return new SparkVisionMetadataResponse(linkedHashMapA10);
    }

    public final void downloadModelMetadata(List list, C48168MvA c48168MvA, SparkVisionMetadataCallback sparkVisionMetadataCallback) throws Exception {
        AbstractC93754aD.A1K(list, sparkVisionMetadataCallback);
        InterfaceC89604Fx interfaceC89604FxMakeQuery = makeQuery(makeRequest(list));
        C43769Kkr c43769Kkr = new C43769Kkr(sparkVisionMetadataCallback, 25);
        this.graphQLQueryExecutor.ASb(new C49374Nmy(c43769Kkr, 8), new LF8(3, sparkVisionMetadataCallback, c43769Kkr, this), interfaceC89604FxMakeQuery);
    }

    public final void xplatDownloadModelMetadata(List list, SparkVisionMetadataCallback sparkVisionMetadataCallback) throws Exception {
        C24750yX.A0I(list, sparkVisionMetadataCallback);
        downloadModelMetadata(list, new NG2().A01(), sparkVisionMetadataCallback);
    }
}

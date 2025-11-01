package com.facebook.cameracore.ardelivery.xplat.scripting;

import com.facebook.cameracore.ardelivery.scripting.ScriptingPackageMetadata;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C43769Kkr;
import p000X.C47679MmP;
import p000X.C48441N5g;
import p000X.C49374Nmy;
import p000X.C49380Nn4;
import p000X.C49398NnP;
import p000X.EnumC84823wx;
import p000X.InterfaceC89604Fx;
import p000X.NiT;
import p000X.ORZ;

/* loaded from: classes9.dex */
public final class XplatScriptingMetadataFetcher {
    public ORZ metadataDownloader;

    public XplatScriptingMetadataFetcher(ORZ orz) {
        C24750yX.A0G(orz, 1);
        this.metadataDownloader = orz;
    }

    public final void fetchMetadata(String str, XplatScriptingMetadataCompletionCallback xplatScriptingMetadataCompletionCallback) {
        AbstractC91064Mx abstractC91064Mx;
        boolean zA0V = C24750yX.A0V(str, xplatScriptingMetadataCompletionCallback);
        ORZ orz = this.metadataDownloader;
        C47679MmP c47679MmP = new C47679MmP(xplatScriptingMetadataCompletionCallback);
        NiT niT = (NiT) orz;
        synchronized (niT) {
            ScriptingPackageMetadata scriptingPackageMetadata = (ScriptingPackageMetadata) niT.A02.get(str);
            if (scriptingPackageMetadata != null) {
                c47679MmP.A00.onSuccess(scriptingPackageMetadata);
            } else {
                C43769Kkr c43769Kkr = new C43769Kkr(c47679MmP, 24);
                try {
                    Object objA0n = AbstractC93754aD.A0n(C48441N5g.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.cameracore.ardelivery.graphql.ScriptingPackagesLatestVersionQuery.BuilderForPackageHash");
                    C49398NnP c49398NnP = (C49398NnP) objA0n;
                    c49398NnP.A01.A06("package_hash", str);
                    InterfaceC89604Fx interfaceC89604FxACR = c49398NnP.ACR();
                    if ((interfaceC89604FxACR instanceof AbstractC91064Mx) && (abstractC91064Mx = (AbstractC91064Mx) interfaceC89604FxACR) != null) {
                        abstractC91064Mx.A04 = 604800000L;
                        abstractC91064Mx.A03 = 86400000L;
                        AbstractC93734aB.A1N(abstractC91064Mx, 1174473723077479L);
                        abstractC91064Mx.A08 = EnumC84823wx.A02;
                    }
                    C24750yX.A0F(interfaceC89604FxACR);
                    niT.A01.ASb(new C49374Nmy(c43769Kkr, 5), new C49380Nn4(niT, c47679MmP, c43769Kkr, str, zA0V ? 1 : 0), interfaceC89604FxACR);
                } catch (Exception e) {
                    if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                        throw e;
                    }
                    throw AnonymousClass001.A0U(e);
                }
            }
        }
    }

    public final ORZ getMetadataDownloader() {
        return this.metadataDownloader;
    }

    public final void setMetadataDownloader(ORZ orz) {
        C24750yX.A0G(orz, 0);
        this.metadataDownloader = orz;
    }
}

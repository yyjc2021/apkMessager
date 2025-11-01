package com.facebook.common.dextricks;

import com.facebook.common.dextricks.OdexScheme;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public final class OdexSchemeInvalid extends OdexScheme {
    public final long mStatus;

    @NeverInline
    public OdexSchemeInvalid(long j) {
        super(2, new String[0]);
        this.mStatus = j;
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public void configureClassLoader(File file, ClassLoaderConfiguration classLoaderConfiguration) {
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("invalid state: ", Long.toHexString(this.mStatus)));
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public String getSchemeName() {
        return "OdexSchemeInvalid";
    }

    @Override // com.facebook.common.dextricks.OdexScheme
    public OdexScheme.Compiler makeCompiler(DexStore dexStore, int i) {
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("invalid state: ", Long.toHexString(this.mStatus)));
    }
}

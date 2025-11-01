package com.facebook.common.dextricks;

import com.facebook.common.dextricks.DexManifest;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class DiscreteFileInputDexIterator extends InputDexIterator {
    public final ResProvider mResProvider;

    public DiscreteFileInputDexIterator(DexManifest dexManifest, ResProvider resProvider) {
        super(dexManifest, null);
        this.mResProvider = resProvider;
    }

    @Override // com.facebook.common.dextricks.InputDexIterator
    public InputDex nextImpl(DexManifest.Dex dex) throws IOException {
        InputStream inputStreamOpen = this.mResProvider.open(dex.assetName);
        try {
            return new InputDex(dex, inputStreamOpen);
        } catch (Throwable th) {
            C0096Fs.safeClose(inputStreamOpen);
            throw th;
        }
    }
}

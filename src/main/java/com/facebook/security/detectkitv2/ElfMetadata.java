package com.facebook.security.detectkitv2;

import java.util.ArrayList;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class ElfMetadata {
    public final boolean is64Bit;
    public final boolean loadedInMemory;
    public final ArrayList symbols;
    public final long textSectionHash;

    public ElfMetadata(boolean z, boolean z2, ArrayList arrayList, long j) {
        C24750yX.A0G(arrayList, 3);
        this.loadedInMemory = z;
        this.is64Bit = z2;
        this.symbols = arrayList;
        this.textSectionHash = j;
    }

    public final boolean getLoadedInMemory() {
        return this.loadedInMemory;
    }

    public final ArrayList getSymbols() {
        return this.symbols;
    }

    public final long getTextSectionHash() {
        return this.textSectionHash;
    }

    public final boolean is64Bit() {
        return this.is64Bit;
    }
}

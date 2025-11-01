package com.fasterxml.jackson.databind.ser.std;

import java.io.File;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

/* loaded from: classes2.dex */
public class FileSerializer extends StdScalarSerializer {
    public FileSerializer() {
        super(File.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A1A(((File) obj).getAbsolutePath());
    }
}

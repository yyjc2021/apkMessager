package com.facebook.msys.mcp.tamstoragedirectoryplugin;

import p000X.AbstractC10760Rg;
import p000X.C1S1;
import p000X.C272118f;

/* loaded from: classes4.dex */
public class MsysTamStorageDirectoryPluginSessionless extends Sessionless {
    public String storagePath;

    private String getAppStoragePath() {
        String strA01 = ((C1S1) C272118f.A01(68031)).A01();
        if (strA01 == null) {
            return null;
        }
        return AbstractC10760Rg.A0Z(strA01, "/");
    }

    @Override // com.facebook.msys.mcp.tamstoragedirectoryplugin.Sessionless
    public String MsysTamStorageDirectoryImpl_MsysTamStorageDirectoryGetPath() {
        if (this.storagePath == null) {
            synchronized (MsysTamStorageDirectoryPluginSessionless.class) {
                if (this.storagePath == null) {
                    this.storagePath = getAppStoragePath();
                }
            }
        }
        return this.storagePath;
    }
}

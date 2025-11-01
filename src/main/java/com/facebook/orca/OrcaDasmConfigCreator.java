package com.facebook.orca;

import com.facebook.msys.mcs.DasmConfigCreator;
import com.facebook.simplejni.NativeHolder;
import com.google.common.base.Preconditions;
import com.mcftypeholder.McfTypeHolder;
import p000X.C20050pB;
import p000X.C56697SSg;

/* loaded from: classes2.dex */
public class OrcaDasmConfigCreator extends DasmConfigCreator {
    public static OrcaDasmConfigCreator sInstance;

    static {
        C20050pB.loadLibrary("OrcaDasmConfigCreator-jni");
    }

    private native McfTypeHolder createDasmConfigMcfTypeHolder();

    public static OrcaDasmConfigCreator getInstance() {
        OrcaDasmConfigCreator orcaDasmConfigCreator = sInstance;
        if (orcaDasmConfigCreator != null) {
            return orcaDasmConfigCreator;
        }
        OrcaDasmConfigCreator orcaDasmConfigCreator2 = new OrcaDasmConfigCreator();
        sInstance = orcaDasmConfigCreator2;
        return orcaDasmConfigCreator2;
    }

    @Override // com.facebook.msys.mcs.DasmConfigCreator
    public C56697SSg createDasmConfig() {
        McfTypeHolder mcfTypeHolderCreateDasmConfigMcfTypeHolder = createDasmConfigMcfTypeHolder();
        McfTypeHolder mcfTypeHolder = McfTypeHolder.$redex_init_class;
        C56697SSg c56697SSg = mcfTypeHolderCreateDasmConfigMcfTypeHolder.eligibleToConvertToTargetClass("MCDDasmConfig") ? new C56697SSg(30166406, mcfTypeHolderCreateDasmConfigMcfTypeHolder) : null;
        Preconditions.checkNotNull(c56697SSg);
        return c56697SSg;
    }

    @Override // com.facebook.msys.mcs.DasmConfigCreator
    public native NativeHolder initNativeHolder();
}

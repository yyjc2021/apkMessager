package com.meta.metaai.imagine.memu.camera.facebook.impl;

import com.facebook.tigon.TigonErrorException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C27r;
import p000X.C39532IqZ;
import p000X.C39534Iqb;
import p000X.InterfaceC09530Lf;

/* renamed from: com.meta.metaai.imagine.memu.camera.facebook.impl.FbCameraControllerProvider$loadMEmuEffect$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes8.dex */
public final class C0508xa9310cfa extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ Function1 $onResult$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0508xa9310cfa(C27r c27r, Function1 function1) {
        super(c27r);
        this.$onResult$inlined = function1;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        this.$onResult$inlined.invoke(th instanceof TigonErrorException ? C39534Iqb.A00 : C39532IqZ.A00);
    }
}

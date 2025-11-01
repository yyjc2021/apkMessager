package com.facebook.pando;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC90474Kd;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C24750yX;
import p000X.InterfaceC50510OWb;
import p000X.L7K;

/* loaded from: classes3.dex */
public final class NativeCallbacks {
    public final InterfaceC50510OWb innerCallbacks;
    public final Function1 responseConstructor;

    public NativeCallbacks(InterfaceC50510OWb interfaceC50510OWb, Function1 function1) {
        C24750yX.A0G(interfaceC50510OWb, 1);
        this.innerCallbacks = interfaceC50510OWb;
        this.responseConstructor = function1;
    }

    public final void onError(PandoError pandoError) {
        C24750yX.A0G(pandoError, 0);
        this.innerCallbacks.onError(pandoError);
    }

    public final void onModelUpdate(TreeJNI treeJNI, Summary summary) {
        Object objInvoke;
        C18O.A1K(treeJNI, 0, summary);
        if (treeJNI instanceof TreeWithGraphQL) {
            AbstractC90474Kd abstractC90474Kd = (AbstractC90474Kd) treeJNI;
            if (!abstractC90474Kd.areAllSelectionsOptionalOrNonnullNative()) {
                String strA0b = AbstractC12100Xa.A0b("\n", "", "", abstractC90474Kd.A0D(C24750yX.A03(treeJNI.getClass())), null, -1);
                InterfaceC50510OWb interfaceC50510OWb = this.innerCallbacks;
                String strA0Z = AbstractC10760Rg.A0Z("A root field is required but null, or is required and has a recursively required but null child field:\n", strA0b);
                C17700kr c17700kr = C17700kr.A00;
                interfaceC50510OWb.onError(new PandoError(strA0Z, "", "", (short) 0, "", 0, "", "", false, false, false, false, 0, "", "", false, c17700kr, 0, c17700kr, null));
                return;
            }
        }
        Function1 function1 = this.responseConstructor;
        if (function1 == null || !(treeJNI instanceof L7K) || (objInvoke = function1.invoke(treeJNI)) == null) {
            objInvoke = treeJNI;
        }
        this.innerCallbacks.onUpdate(objInvoke, summary);
    }
}

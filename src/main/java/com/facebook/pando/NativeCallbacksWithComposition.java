package com.facebook.pando;

import kotlin.jvm.functions.Function1;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC50510OWb;

/* loaded from: classes9.dex */
public final class NativeCallbacksWithComposition implements InterfaceC50510OWb {
    public final InterfaceC50510OWb innerCallbacks;
    public final Function1 responseConstructor;

    public NativeCallbacksWithComposition(Function1 function1, InterfaceC50510OWb interfaceC50510OWb) {
        C18P.A1I(function1, interfaceC50510OWb);
        this.responseConstructor = function1;
        this.innerCallbacks = interfaceC50510OWb;
    }

    @Override // p000X.InterfaceC50510OWb
    public void onError(PandoError pandoError) {
        C24750yX.A0G(pandoError, 0);
        this.innerCallbacks.onError(pandoError);
    }

    @Override // p000X.InterfaceC50510OWb
    public void onUpdate(TreeWithGraphQL treeWithGraphQL, Summary summary) {
        C24750yX.A0I(treeWithGraphQL, summary);
        this.innerCallbacks.onUpdate(this.responseConstructor.invoke(treeWithGraphQL), summary);
    }
}

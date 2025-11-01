package com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import com.facebook.resources.p103ui.FbLinearLayout;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment$showLoadingStateView$2", m489f = "GeneratedThemeCreationFragment.kt", i = {}, m490l = {1238}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GeneratedThemeCreationFragment$showLoadingStateView$2 extends C0NU implements Function2 {
    public final /* synthetic */ RuntimeShader $loadingStateBackgroundShader;
    public final /* synthetic */ FbLinearLayout $loadingStateShaderView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneratedThemeCreationFragment$showLoadingStateView$2(RuntimeShader runtimeShader, FbLinearLayout fbLinearLayout, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$loadingStateBackgroundShader = runtimeShader;
        this.$loadingStateShaderView = fbLinearLayout;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new GeneratedThemeCreationFragment$showLoadingStateView$2(this.$loadingStateBackgroundShader, this.$loadingStateShaderView, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((GeneratedThemeCreationFragment$showLoadingStateView$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0 && i != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        do {
            this.$loadingStateBackgroundShader.setFloatUniform("iTime", (System.currentTimeMillis() % 100000) / 1000.0f);
            this.$loadingStateShaderView.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.$loadingStateBackgroundShader, "background"));
            this.label = 1;
        } while (AbstractC43451vZ.A01(this, 10L) != c0ay);
        return c0ay;
    }
}

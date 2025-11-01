package com.meta.metaai.contextual.screenshot;

import android.view.PixelCopy;
import android.view.View;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0PP;
import p000X.C24750yX;
import p000X.C40918JXv;
import p000X.C43221Kb8;
import p000X.ExecutorC36774Hd4;
import p000X.InterfaceC09350Kg;
import p000X.KLV;

@DebugMetadata(m488c = "com.meta.metaai.contextual.screenshot.ModernPixelCopyScreenshotProvider$takeScreenshot$2", m489f = "MetaAiScreenshotProvider.kt", i = {0}, m490l = {70}, m491m = "invokeSuspend", n = {"reusableBitmap"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class ModernPixelCopyScreenshotProvider$takeScreenshot$2 extends C0NU implements Function2 {
    public final /* synthetic */ View $rootView;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ KLV this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModernPixelCopyScreenshotProvider$takeScreenshot$2(View view, KLV klv, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$rootView = view;
        this.this$0 = klv;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        ModernPixelCopyScreenshotProvider$takeScreenshot$2 modernPixelCopyScreenshotProvider$takeScreenshot$2 = new ModernPixelCopyScreenshotProvider$takeScreenshot$2(this.$rootView, this.this$0, interfaceC09350Kg);
        modernPixelCopyScreenshotProvider$takeScreenshot$2.L$0 = obj;
        return modernPixelCopyScreenshotProvider$takeScreenshot$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ModernPixelCopyScreenshotProvider$takeScreenshot$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        C40918JXv c40918JXv = (C40918JXv) this.L$0;
        View view = this.$rootView;
        KLV klv = this.this$0;
        this.L$0 = c40918JXv;
        this.L$1 = view;
        this.L$2 = klv;
        this.label = 1;
        C0PP c0ppA15 = AbstractC22357AkI.A15(this);
        PixelCopy.Request requestBuild = PixelCopy.Request.Builder.ofWindow(view).setDestinationBitmap(c40918JXv.A00()).build();
        C24750yX.A0C(requestBuild);
        PixelCopy.request(requestBuild, new ExecutorC36774Hd4(klv, 1), new C43221Kb8(c0ppA15));
        Object objA00 = c0ppA15.A00();
        return objA00 == c0ay ? c0ay : objA00;
    }
}

package com.facebook.messaging.montage.composer.magicmod.viewmodel;

import android.graphics.Bitmap;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.BSY;
import p000X.BTS;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0WC;
import p000X.C22379Akf;
import p000X.C2D2;
import p000X.EnumC25901CIz;
import p000X.EnumC25921CJt;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$2", m489f = "MagicModBackdropFragmentViewModel.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MagicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$2 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $canRedo;
    public final /* synthetic */ boolean $canUndo;
    public final /* synthetic */ EnumC25921CJt $loadingState;
    public final /* synthetic */ EnumC25901CIz $segmentationMode;
    public final /* synthetic */ boolean $skipMaskSelection;
    public final /* synthetic */ Bitmap $updatedOutlineBitmap;
    public final /* synthetic */ C2D2 $updatedSelectedBitmap;
    public int label;
    public final /* synthetic */ MagicModBackdropFragmentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$2(Bitmap bitmap, C2D2 c2d2, EnumC25921CJt enumC25921CJt, EnumC25901CIz enumC25901CIz, MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2, boolean z3) {
        super(2, interfaceC09350Kg);
        this.this$0 = magicModBackdropFragmentViewModel;
        this.$updatedSelectedBitmap = c2d2;
        this.$updatedOutlineBitmap = bitmap;
        this.$segmentationMode = enumC25901CIz;
        this.$loadingState = enumC25921CJt;
        this.$canUndo = z;
        this.$canRedo = z2;
        this.$skipMaskSelection = z3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = this.this$0;
        C2D2 c2d2 = this.$updatedSelectedBitmap;
        return new MagicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$2(this.$updatedOutlineBitmap, c2d2, this.$loadingState, this.$segmentationMode, magicModBackdropFragmentViewModel, interfaceC09350Kg, this.$canUndo, this.$canRedo, this.$skipMaskSelection);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MagicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object value;
        C22379Akf c22379Akf;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        C0WC c0wc = this.this$0.A0L;
        C2D2 c2d2 = this.$updatedSelectedBitmap;
        Bitmap bitmap = this.$updatedOutlineBitmap;
        EnumC25901CIz enumC25901CIz = this.$segmentationMode;
        EnumC25921CJt enumC25921CJt = this.$loadingState;
        boolean z = this.$canUndo;
        boolean z2 = this.$canRedo;
        boolean z3 = this.$skipMaskSelection;
        do {
            value = c0wc.getValue();
            c22379Akf = (C22379Akf) value;
        } while (!c0wc.AH4(value, C22379Akf.A01(null, null, null, null, c22379Akf, new BSY(new BTS(bitmap, c2d2), enumC25921CJt, enumC25901CIz, AbstractC165607oQ.A1B(), false, c22379Akf.A05.A07, z, z2, z3), null, null, null, 2031, false, false)));
        return C0Es.A00;
    }
}

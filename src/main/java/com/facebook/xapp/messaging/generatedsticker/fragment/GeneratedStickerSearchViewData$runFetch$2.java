package com.facebook.xapp.messaging.generatedsticker.fragment;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.BSS;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0WC;
import p000X.C27201CqW;
import p000X.C27615Cyf;
import p000X.C5L7;
import p000X.C71L;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickerSearchViewData$runFetch$2", m489f = "GeneratedStickerSearchViewData.kt", i = {}, m490l = {149, 157}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GeneratedStickerSearchViewData$runFetch$2 extends C0NU implements Function2 {
    public final /* synthetic */ long $delayMs;
    public final /* synthetic */ boolean $isRegenerate;
    public final /* synthetic */ String $prompt;
    public final /* synthetic */ ImmutableList $stickerIdsToAnimate;
    public int label;
    public final /* synthetic */ C27615Cyf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneratedStickerSearchViewData$runFetch$2(C27615Cyf c27615Cyf, ImmutableList immutableList, String str, InterfaceC09350Kg interfaceC09350Kg, long j, boolean z) {
        super(2, interfaceC09350Kg);
        this.$delayMs = j;
        this.this$0 = c27615Cyf;
        this.$prompt = str;
        this.$isRegenerate = z;
        this.$stickerIdsToAnimate = immutableList;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        long j = this.$delayMs;
        return new GeneratedStickerSearchViewData$runFetch$2(this.this$0, this.$stickerIdsToAnimate, this.$prompt, interfaceC09350Kg, j, this.$isRegenerate);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((GeneratedStickerSearchViewData$runFetch$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        C27201CqW c27201CqW;
        C0WC c0wc;
        Object value;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            long j = this.$delayMs;
            this.label = 1;
            if (AbstractC43451vZ.A01(this, j) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                c27201CqW = (C27201CqW) obj;
                c0wc = this.this$0.A08;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, BSS.A00(null, c27201CqW.A00, false, false, ((BSS) value).A05, true)));
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        SettableFuture settableFutureA03 = C71L.A03(null, this.this$0.A06, this.$stickerIdsToAnimate, this.$prompt, this.$isRegenerate);
        this.label = 2;
        obj = C5L7.A00(settableFutureA03, this);
        if (obj == c0ay) {
            return c0ay;
        }
        c27201CqW = (C27201CqW) obj;
        c0wc = this.this$0.A08;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, BSS.A00(null, c27201CqW.A00, false, false, ((BSS) value).A05, true)));
        return C0Es.A00;
    }
}

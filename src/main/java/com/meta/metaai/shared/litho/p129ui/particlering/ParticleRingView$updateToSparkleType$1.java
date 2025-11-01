package com.meta.metaai.shared.litho.p129ui.particlering;

import android.graphics.PointF;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C37237Hl4;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.meta.metaai.shared.litho.ui.particlering.ParticleRingView$updateToSparkleType$1", m489f = "ParticleRingView.kt", i = {0, 0}, m490l = {215}, m491m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "index$iv"}, s = {"L$0", "I$2"})
/* loaded from: classes8.dex */
public final class ParticleRingView$updateToSparkleType$1 extends C0NU implements Function2 {
    public final /* synthetic */ int $activeEndPosition;
    public final /* synthetic */ int $activeStartPosition;
    public final /* synthetic */ long $duration;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C37237Hl4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticleRingView$updateToSparkleType$1(C37237Hl4 c37237Hl4, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, long j) {
        super(2, interfaceC09350Kg);
        this.this$0 = c37237Hl4;
        this.$activeStartPosition = i;
        this.$activeEndPosition = i2;
        this.$duration = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new ParticleRingView$updateToSparkleType$1(this.this$0, interfaceC09350Kg, this.$activeStartPosition, this.$activeEndPosition, this.$duration);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ParticleRingView$updateToSparkleType$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0050 -> B:22:0x0020). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C37237Hl4 c37237Hl4;
        PointF[] pointFArr;
        int i;
        int i2;
        long j;
        int length;
        int i3;
        int i4;
        C0AY c0ay = C0AY.A02;
        int i5 = this.label;
        if (i5 == 0) {
            C0AX.A01(obj);
            c37237Hl4 = this.this$0;
            pointFArr = c37237Hl4.A0G;
            i = this.$activeStartPosition;
            i2 = this.$activeEndPosition;
            j = this.$duration;
            length = pointFArr.length;
            i3 = 0;
            i4 = 0;
            if (i3 < length) {
            }
        } else {
            if (i5 != 1) {
                throw AnonymousClass001.A0N();
            }
            length = this.I$4;
            i3 = this.I$3;
            int i6 = this.I$2;
            j = this.J$0;
            i2 = this.I$1;
            i = this.I$0;
            c37237Hl4 = (C37237Hl4) this.L$1;
            pointFArr = (PointF[]) this.L$0;
            C0AX.A01(obj);
            i3++;
            i4 = i6;
            if (i3 < length) {
                i6 = i4 + 1;
                C37237Hl4.A01(pointFArr[i3], c37237Hl4, i, i2, AnonymousClass001.A1P(i4, c37237Hl4.A0G.length - 1));
                long length2 = j / c37237Hl4.A0G.length;
                this.L$0 = pointFArr;
                this.L$1 = c37237Hl4;
                this.I$0 = i;
                this.I$1 = i2;
                this.J$0 = j;
                this.I$2 = i6;
                this.I$3 = i3;
                this.I$4 = length;
                this.label = 1;
                if (AbstractC43451vZ.A01(this, length2) == c0ay) {
                    return c0ay;
                }
                i3++;
                i4 = i6;
                if (i3 < length) {
                    return C0Es.A00;
                }
            }
        }
    }
}

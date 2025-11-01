package androidx.compose.foundation;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC42901uW;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C29048DmA;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60160UBq;
import p000X.InterfaceC60173UCd;
import p000X.InterfaceC880948m;
import p000X.S77;
import p000X.TZ0;
import p000X.TZ1;
import p000X.TZ2;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", m489f = "Clickable.kt", i = {0, 1, 2}, m490l = {1725, 1727, 1734, 1735, 1745}, m491m = "invokeSuspend", n = {"delayJob", "success", "release"}, s = {"L$0", "Z$0", "L$0"})
/* loaded from: classes11.dex */
public final class AbstractClickableNode$handlePressInteraction$2$1 extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC60160UBq $interactionSource;
    public final /* synthetic */ long $offset;
    public final /* synthetic */ InterfaceC60173UCd $this_handlePressInteraction;
    public /* synthetic */ Object L$0;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ S77 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractClickableNode$handlePressInteraction$2$1(S77 s77, InterfaceC60173UCd interfaceC60173UCd, InterfaceC60160UBq interfaceC60160UBq, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.$this_handlePressInteraction = interfaceC60173UCd;
        this.$offset = j;
        this.$interactionSource = interfaceC60160UBq;
        this.this$0 = s77;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC60173UCd interfaceC60173UCd = this.$this_handlePressInteraction;
        long j = this.$offset;
        AbstractClickableNode$handlePressInteraction$2$1 abstractClickableNode$handlePressInteraction$2$1 = new AbstractClickableNode$handlePressInteraction$2$1(this.this$0, interfaceC60173UCd, this.$interactionSource, interfaceC09350Kg, j);
        abstractClickableNode$handlePressInteraction$2$1.L$0 = obj;
        return abstractClickableNode$handlePressInteraction$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AbstractClickableNode$handlePressInteraction$2$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC880948m interfaceC880948mA02;
        boolean zA1U;
        TZ1 tz1;
        TZ2 tz2;
        InterfaceC60160UBq interfaceC60160UBq;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            interfaceC880948mA02 = AbstractC42681u7.A02(null, null, new C29048DmA(this.this$0, this.$interactionSource, null, 0, this.$offset), (C4D0) this.L$0, 3);
            InterfaceC60173UCd interfaceC60173UCd = this.$this_handlePressInteraction;
            this.L$0 = interfaceC880948mA02;
            this.label = 1;
            obj = interfaceC60173UCd.DG1(this);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        this.this$0.A04 = null;
                        return C0Es.A00;
                    }
                    tz2 = (TZ2) this.L$0;
                    C0AX.A01(obj);
                    interfaceC60160UBq = this.$interactionSource;
                    this.L$0 = null;
                    this.label = 4;
                    if (interfaceC60160UBq.AQJ(tz2, this) == c0ay) {
                        return c0ay;
                    }
                    this.this$0.A04 = null;
                    return C0Es.A00;
                }
                zA1U = this.Z$0;
                C0AX.A01(obj);
                if (zA1U) {
                    long j = this.$offset;
                    TZ0 tz0 = new TZ0();
                    tz0.A00 = j;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    tz2 = new TZ2();
                    tz2.A00 = tz0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    InterfaceC60160UBq interfaceC60160UBq2 = this.$interactionSource;
                    this.L$0 = tz2;
                    this.label = 3;
                    if (interfaceC60160UBq2.AQJ(tz0, this) == c0ay) {
                        return c0ay;
                    }
                    interfaceC60160UBq = this.$interactionSource;
                    this.L$0 = null;
                    this.label = 4;
                    if (interfaceC60160UBq.AQJ(tz2, this) == c0ay) {
                    }
                }
                this.this$0.A04 = null;
                return C0Es.A00;
            }
            interfaceC880948mA02 = (InterfaceC880948m) this.L$0;
            C0AX.A01(obj);
        }
        zA1U = AnonymousClass001.A1U(obj);
        if (interfaceC880948mA02.BV1()) {
            this.L$0 = null;
            this.Z$0 = zA1U;
            this.label = 2;
            if (AbstractC42901uW.A00(this, interfaceC880948mA02) == c0ay) {
                return c0ay;
            }
            if (zA1U) {
            }
            this.this$0.A04 = null;
            return C0Es.A00;
        }
        TZ0 tz02 = this.this$0.A04;
        if (tz02 != null) {
            InterfaceC60160UBq interfaceC60160UBq3 = this.$interactionSource;
            if (zA1U) {
                TZ2 tz22 = new TZ2();
                tz22.A00 = tz02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tz1 = tz22;
            } else {
                TZ1 tz12 = new TZ1();
                tz12.A00 = tz02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tz1 = tz12;
            }
            this.L$0 = null;
            this.label = 5;
            if (interfaceC60160UBq3.AQJ(tz1, this) == c0ay) {
                return c0ay;
            }
        }
        this.this$0.A04 = null;
        return C0Es.A00;
    }
}

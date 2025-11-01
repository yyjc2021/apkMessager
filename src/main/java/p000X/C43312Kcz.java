package p000X;

import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollingLogic;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kcz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43312Kcz extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2503$t;
    public int A00;
    public final float A01;
    public final float A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43312Kcz(Object obj, InterfaceC09350Kg interfaceC09350Kg, float f, float f2, int i) {
        super(2, interfaceC09350Kg);
        this.f2503$t = i;
        this.A03 = obj;
        this.A01 = f;
        this.A02 = f2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C43312Kcz(this.A03, interfaceC09350Kg, this.A01, this.A02, AbstractC22358AkJ.A1Z(this.f2503$t) ? 1 : 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43312Kcz) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002e A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA00;
        int i = this.f2503$t;
        C0AY c0ay = C0AY.A02;
        int i2 = this.A00;
        if (i != 0) {
            if (i2 == 0) {
                C0AX.A01(obj);
                C23154Ay6 c23154Ay6 = (C23154Ay6) this.A03;
                long j = C23154Ay6.A0k;
                C0WC c0wc = c23154Ay6.A0U;
                float f = this.A01;
                float f2 = this.A02;
                J9K j9k = new J9K();
                j9k.A00 = f;
                j9k.A01 = f2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = 1;
                objA00 = c0wc.emit(j9k, this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            C0AX.A01(obj);
        } else {
            if (i2 == 0) {
                C0AX.A01(obj);
                ScrollingLogic scrollingLogic = ((S4A) this.A03).A07;
                float f3 = this.A01;
                float f4 = this.A02;
                long jFloatToRawIntBits = (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & KeyPairVersion.UINT32MAX);
                this.A00 = 1;
                objA00 = ScrollableKt.A00(scrollingLogic, this, jFloatToRawIntBits);
                if (objA00 == c0ay) {
                }
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}

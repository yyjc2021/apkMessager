package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", m489f = "SharingStarted.kt", i = {1, 2, 3}, m490l = {174, 176, 178, 179, 181}, m491m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
/* renamed from: X.0Av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07420Av extends C0NU implements Function3 {
    public /* synthetic */ int I$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C07410As this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07420Av(InterfaceC09350Kg interfaceC09350Kg, C07410As c07410As) {
        super(3, interfaceC09350Kg);
        this.this$0 = c07410As;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        C07420Av c07420Av = new C07420Av((InterfaceC09350Kg) obj3, this.this$0);
        c07420Av.L$0 = obj;
        c07420Av.I$0 = iIntValue;
        return c07420Av.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC17470kT interfaceC17470kT;
        EnumC07490Bc enumC07490Bc;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                    C0AX.A01(obj);
                } else {
                    if (i == 3) {
                        interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                        C0AX.A01(obj);
                        this.L$0 = interfaceC17470kT;
                        this.label = 4;
                        if (AbstractC43451vZ.A01(this, Long.MAX_VALUE) == c0ay) {
                            return c0ay;
                        }
                        enumC07490Bc = EnumC07490Bc.A04;
                        this.L$0 = null;
                        this.label = 5;
                        if (interfaceC17470kT.emit(enumC07490Bc, this) == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    if (i == 4) {
                        interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                        C0AX.A01(obj);
                        enumC07490Bc = EnumC07490Bc.A04;
                        this.L$0 = null;
                        this.label = 5;
                        if (interfaceC17470kT.emit(enumC07490Bc, this) == c0ay) {
                            return c0ay;
                        }
                        return C0Es.A00;
                    }
                    if (i != 5) {
                        throw AnonymousClass001.A0N();
                    }
                }
            }
            C0AX.A01(obj);
            return C0Es.A00;
        }
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        interfaceC17470kT = (InterfaceC17470kT) this.L$0;
        if (this.I$0 > 0) {
            enumC07490Bc = EnumC07490Bc.A02;
            this.label = 1;
            if (interfaceC17470kT.emit(enumC07490Bc, this) == c0ay) {
            }
            return C0Es.A00;
        }
        long j = this.this$0.A00;
        this.L$0 = interfaceC17470kT;
        this.label = 2;
        if (AbstractC43451vZ.A01(this, j) == c0ay) {
            return c0ay;
        }
        EnumC07490Bc enumC07490Bc2 = EnumC07490Bc.A03;
        this.L$0 = interfaceC17470kT;
        this.label = 3;
        if (interfaceC17470kT.emit(enumC07490Bc2, this) == c0ay) {
            return c0ay;
        }
        this.L$0 = interfaceC17470kT;
        this.label = 4;
        if (AbstractC43451vZ.A01(this, Long.MAX_VALUE) == c0ay) {
        }
        enumC07490Bc = EnumC07490Bc.A04;
        this.L$0 = null;
        this.label = 5;
        if (interfaceC17470kT.emit(enumC07490Bc, this) == c0ay) {
        }
        return C0Es.A00;
    }
}

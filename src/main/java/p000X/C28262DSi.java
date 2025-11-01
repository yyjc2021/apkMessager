package p000X;

import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DSi */
/* loaded from: classes6.dex */
public final class C28262DSi implements InterfaceC36401HRb, InterfaceC09210Jk {

    /* renamed from: $t */
    public final int f1323$t;
    public final Object A00;

    public C28262DSi(Function0 function0, int i) {
        this.f1323$t = i;
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                C24750yX.A0G(function0, 1);
                break;
        }
        this.A00 = function0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x004f, code lost:
    
        if (((p000X.C34801ek) p000X.C272118f.A01(66034)).A02(r3.A02) != false) goto L80;
     */
    @Override // p000X.InterfaceC36401HRb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CcD() {
        InterfaceC875145m interfaceC875145m;
        String str;
        switch (this.f1323$t) {
            case 0:
            case 1:
                C07 c07 = (C07) ((CZN) this.A00);
                AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c07.A05;
                C2ON c2on = aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null;
                if (c2on != C2ON.A0Y && c2on != C2ON.A0d) {
                    if (c2on == C2ON.A0B || c2on == C2ON.A0e || c2on == C2ON.A0Z) {
                        break;
                    }
                    interfaceC875145m = c07.A03;
                    if (interfaceC875145m.Baj()) {
                        str = c07.A09;
                        break;
                    } else {
                        return;
                    }
                }
                E9H e9h = c07.A06;
                if (e9h != null) {
                    e9h.onBackPressed();
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 8:
                B4C b4c = (B4C) this.A00;
                InterfaceC875145m interfaceC875145m2 = b4c.A01;
                if (interfaceC875145m2 != null) {
                    if (!interfaceC875145m2.Baj()) {
                        return;
                    }
                    interfaceC875145m = b4c.A01;
                    if (interfaceC875145m != null) {
                        str = "DISCOVERABLE_PUBLIC_BROADCAST_CHAT_CREATION_NUX_FRAGMENT";
                        break;
                    }
                }
                C24750yX.A0O("contentViewManager");
                throw C0RU.createAndThrow();
            default:
                return;
        }
        interfaceC875145m.Coh(str);
    }

    public final boolean equals(Object obj) {
        Object functionDelegate;
        switch (this.f1323$t) {
            case 0:
            case 1:
            case 8:
                if (!(obj instanceof InterfaceC36401HRb) || !(obj instanceof InterfaceC09210Jk)) {
                    return false;
                }
                functionDelegate = getFunctionDelegate();
                break;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                if (!(obj instanceof InterfaceC36401HRb) || !(obj instanceof InterfaceC09210Jk)) {
                    return false;
                }
                functionDelegate = this.A00;
                break;
            default:
                return super.equals(obj);
        }
        return AbstractC22358AkJ.A1b(obj, functionDelegate);
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        Object obj;
        Class cls;
        String str;
        int i;
        String str2;
        switch (this.f1323$t) {
            case 0:
            case 1:
                obj = this.A00;
                cls = CZN.class;
                str = "onBackPress()V";
                i = 0;
                str2 = "onBackPress";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return (C0RO) this.A00;
            case 8:
                obj = this.A00;
                cls = B4C.class;
                str = "closeFragment()V";
                i = 0;
                str2 = "closeFragment";
                break;
            default:
                return null;
        }
        return new C0L1(i, obj, cls, str2, str, i);
    }

    public final int hashCode() {
        Object functionDelegate;
        switch (this.f1323$t) {
            case 0:
            case 1:
            case 8:
                functionDelegate = getFunctionDelegate();
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                functionDelegate = this.A00;
                break;
            default:
                return super.hashCode();
        }
        return functionDelegate.hashCode();
    }

    public C28262DSi(Object obj, int i) {
        this.f1323$t = i;
        this.A00 = obj;
    }
}

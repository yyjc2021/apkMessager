package p000X;

import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2u8 */
/* loaded from: classes2.dex */
public final class C63492u8 implements InterfaceC90384Js {

    /* renamed from: $t */
    public final int f230$t;
    public final Object A00;

    public C63492u8(Object obj, int i) {
        this.f230$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        InterfaceC90164Io interfaceC90164Io;
        long j;
        switch (this.f230$t) {
            case 0:
                Context context = ((C2F0) this.A00).A04;
                C0CO.A02(context);
                return context.getApplicationContext().getCacheDir();
            case 1:
                return this.A00;
            case 2:
                interfaceC90164Io = (InterfaceC90164Io) this.A00;
                j = 36312836097054563L;
                break;
            case 3:
                interfaceC90164Io = (InterfaceC90164Io) this.A00;
                j = 36312836097120100L;
                break;
            case 4:
                interfaceC90164Io = (InterfaceC90164Io) this.A00;
                j = 36312836097251173L;
                break;
            case 5:
                interfaceC90164Io = (InterfaceC90164Io) this.A00;
                j = 2342153684944356541L;
                break;
            case 6:
                interfaceC90164Io = (InterfaceC90164Io) this.A00;
                j = 36310675730728126L;
                break;
            case 7:
                return AbstractC29061Hl.A06(((C19p) ((C2BC) this.A00).A0F.A00.get()).A02(), 32830);
            default:
                return ((C2F5) this.A00).A03();
        }
        return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(j));
    }
}

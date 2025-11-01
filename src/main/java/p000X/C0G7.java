package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.0G7 */
/* loaded from: classes.dex */
public final class C0G7 extends C17480kU {
    public final Function2 A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003b  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0G7, X.0kU] */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.4Fb] */
    @Override // p000X.C17480kU, p000X.AbstractC09230Jo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A05(C4KY c4ky, InterfaceC09350Kg interfaceC09350Kg) {
        C08960Hs c08960Hs;
        C4KY c4ky2;
        if (interfaceC09350Kg instanceof C08960Hs) {
            c08960Hs = (C08960Hs) interfaceC09350Kg;
            int i = c08960Hs.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c08960Hs.label = i - Integer.MIN_VALUE;
            } else {
                c08960Hs = new C08960Hs(interfaceC09350Kg, this);
            }
        }
        Object obj = c08960Hs.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c08960Hs.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c08960Hs.L$0 = c4ky;
            c08960Hs.label = 1;
            Object objA05 = super.A05(c4ky, c08960Hs);
            c4ky2 = c4ky;
            if (objA05 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ?? r6 = (InterfaceC89424Fb) c08960Hs.L$0;
            C0AX.A01(obj);
            c4ky2 = r6;
        }
        if (c4ky2.BVu()) {
            return C0Es.A00;
        }
        throw AnonymousClass001.A0P("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // p000X.C17480kU, p000X.AbstractC09230Jo
    public AbstractC09230Jo A09(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        return new C0G7(num, interfaceC09530Lf, this.A00, i);
    }

    public C0G7(Integer num, InterfaceC09530Lf interfaceC09530Lf, Function2 function2, int i) {
        super(num, interfaceC09530Lf, function2, i);
        this.A00 = function2;
    }
}

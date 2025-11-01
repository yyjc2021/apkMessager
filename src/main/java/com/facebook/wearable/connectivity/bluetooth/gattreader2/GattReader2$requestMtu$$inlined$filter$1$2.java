package com.facebook.wearable.connectivity.bluetooth.gattreader2;

import com.meta.common.monad.railway.Result;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C22691Apr;
import p000X.C24750yX;
import p000X.C28997Dkn;
import p000X.E2R;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;

/* loaded from: classes6.dex */
public final class GattReader2$requestMtu$$inlined$filter$1$2 implements InterfaceC17470kT {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC17470kT A01;

    public GattReader2$requestMtu$$inlined$filter$1$2(InterfaceC17470kT interfaceC17470kT, int i) {
        this.A01 = interfaceC17470kT;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        if (C28997Dkn.A00(18, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 18);
            }
        }
        Object obj2 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            InterfaceC17470kT interfaceC17470kT = this.A01;
            Result result = (Result) obj;
            int i3 = this.A00;
            C24750yX.A0G(result, 0);
            if (AnonymousClass001.A1U(result.A04(new C22691Apr(i3, 21, result), E2R.A00))) {
                c28997Dkn.A00 = 1;
                if (interfaceC17470kT.emit(obj, c28997Dkn) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj2);
        }
        return C0Es.A00;
    }
}

package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import redex.C$StoreFenceHelper;

/* renamed from: X.REu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54638REu implements InterfaceC55756Ro0 {

    /* renamed from: $t */
    public final int f3197$t;
    public final Object A00;

    public C54638REu(Object obj, int i) {
        this.f3197$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55756Ro0
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        int i = this.f3197$t;
        Class cls = typeToken.rawType;
        if (i == 0) {
            if (cls == Number.class) {
                return (TypeAdapter) this.A00;
            }
            return null;
        }
        if (cls != Object.class) {
            return null;
        }
        InterfaceC55755Rnz interfaceC55755Rnz = (InterfaceC55755Rnz) this.A00;
        PR9 pr9 = new PR9();
        pr9.A00 = gson;
        pr9.A01 = interfaceC55755Rnz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pr9;
    }
}

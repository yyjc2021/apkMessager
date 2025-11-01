package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.io.IOException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.3KT, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3KT {
    public static C30441Nv A00(JSONObjectImpl jSONObjectImpl, String str) {
        try {
            C30441Nv c30441NvA02 = jSONObjectImpl.A02(str);
            C30441Nv c30441Nv = new C30441Nv();
            Iterator it = c30441NvA02.iterator();
            while (it.hasNext()) {
                AbstractC38141kx abstractC38141kx = ((C3CX) it.next()).A00;
                if (!abstractC38141kx.A0c()) {
                    throw AnonymousClass001.A0H("Object is not of type String");
                }
                String strA0L = abstractC38141kx.A0L();
                C24750yX.A0C(strA0L);
                c30441Nv.A00(strA0L);
            }
            return c30441Nv;
        } catch (IOException unused) {
            return null;
        }
    }

    public static C30441Nv A01(InterfaceC90614Ks interfaceC90614Ks) throws IOException {
        C30441Nv c30441Nv = new C30441Nv();
        Iterator it = interfaceC90614Ks.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C24750yX.A0G(strA0h, 0);
            C3CX c3cx = new C3CX();
            C37991kY.A00();
            C2R9 c2r9A00 = C2R9.A00(strA0h);
            if (c2r9A00 == null) {
                throw AnonymousClass001.A0H("Couldn't create string node");
            }
            c3cx.A00 = c2r9A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c30441Nv.A00(c3cx);
        }
        return c30441Nv;
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFj */
/* loaded from: classes7.dex */
public final class C34265GFj {
    public static EMP A00(Context context, FbUserSession fbUserSession, C44811xz c44811xz, C44811xz c44811xz2, InterfaceC36377HQc interfaceC36377HQc, FN5 fn5, C2B8 c2b8, HRI hri, HashMap map) {
        EMP emp = new EMP();
        emp.A0B = (EME) C272118f.A01(99233);
        emp.A02 = fbUserSession;
        emp.A01 = context;
        AbstractC272018e.A07(context, 164116);
        emp.A0A = new C30417EMf(fbUserSession, context);
        emp.A0C = (HT1) ECG.A0p();
        AbstractC272018e.A07(context, 98602);
        emp.A03 = new C30245EEt(fbUserSession, context);
        emp.A09 = hri;
        emp.A0D = AbstractC93734aB.A1C(interfaceC36377HQc);
        emp.A04 = c44811xz;
        emp.A05 = c44811xz2;
        emp.A07 = c2b8;
        emp.A0E = map;
        emp.A06 = fn5;
        emp.A08 = (C41321rL) C272118f.A01(66086);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return emp;
    }
}

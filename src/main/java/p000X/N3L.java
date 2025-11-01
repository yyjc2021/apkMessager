package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N3L {
    public Context A00;
    public NND A01;
    public NND A02;
    public MXW A03;
    public InterfaceC50570OZf A04;
    public MPW A05;
    public C47992Mri A06;
    public N2K A07;
    public AbstractC46915MWd A08;
    public N0O A09;
    public NCU A0A;
    public C48900Ncw A0B;

    public static ViewModelProvider A00(ViewModelStoreOwner viewModelStoreOwner) {
        return new ViewModelProvider(viewModelStoreOwner, C95914eP.A09().A01());
    }

    public C48900Ncw A01() {
        C48900Ncw c48900Ncw = this.A0B;
        if (c48900Ncw != null) {
            return c48900Ncw;
        }
        Context context = this.A00;
        N2K n2k = this.A07;
        NND nnd = this.A02;
        NND nnd2 = this.A01;
        MXW mxw = this.A03;
        NCU ncu = this.A0A;
        N0O n0o = this.A09;
        C48900Ncw c48900Ncw2 = new C48900Ncw();
        c48900Ncw2.A00 = context;
        c48900Ncw2.A04 = n2k;
        c48900Ncw2.A02 = nnd;
        c48900Ncw2.A01 = nnd2;
        c48900Ncw2.A03 = mxw;
        c48900Ncw2.A06 = ncu;
        c48900Ncw2.A05 = n0o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c48900Ncw2;
        return c48900Ncw2;
    }

    public NNO A02(Fragment fragment) {
        return new NNO(NNO.A07, fragment, null, this, this.A0A);
    }

    public AbstractC49851O1d A03(Context context, Class cls) {
        Number number;
        int iIntValue;
        C47992Mri c47992Mri = this.A06;
        if (context == null) {
            context = this.A00;
        }
        if (cls.equals(M77.class)) {
            C49852O1e c49852O1e = new C49852O1e(context, C47992Mri.A00(c47992Mri, cls));
            M77 m77 = new M77();
            m77.A01 = c49852O1e;
            m77.A00 = C01932._name_removed__res_0x7f1e0205;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return m77;
        }
        if (cls.equals(M79.class)) {
            C49852O1e c49852O1e2 = new C49852O1e(context, C47992Mri.A00(c47992Mri, cls));
            M79 m79 = new M79();
            m79.A01 = c49852O1e2;
            m79.A00 = C01932._name_removed__res_0x7f1e0207;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return m79;
        }
        if (!cls.equals(M7A.class)) {
            if (!cls.equals(M78.class)) {
                throw AnonymousClass002.A05(cls, "Not aware about decorator Class :", AnonymousClass001.A0k());
            }
            C49852O1e c49852O1e3 = new C49852O1e(context, C47992Mri.A00(c47992Mri, cls));
            M78 m78 = new M78();
            m78.A01 = c49852O1e3;
            m78.A00 = C01932._name_removed__res_0x7f1e0091;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return m78;
        }
        int iA00 = C47992Mri.A00(c47992Mri, cls);
        C82663sU c82663sU = (C82663sU) c47992Mri.A01.get(cls);
        if (c82663sU == null || (number = (Number) c82663sU.A01) == null || (iIntValue = number.intValue()) == 0) {
            throw AnonymousClass002.A05(cls, "Layout is not provided for Fragment Decorator!", AnonymousClass001.A0k());
        }
        C49852O1e c49852O1e4 = new C49852O1e(context, iA00);
        M7A m7a = new M7A();
        m7a.A01 = c49852O1e4;
        m7a.A00 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m7a;
    }
}

package p000X;

import android.content.Context;
import com.facebook.pushlite.model.PushInfraMetaData;

/* renamed from: X.5Ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111035Ip implements InterfaceC164307lv {
    public static final C111035Ip A00 = new C111035Ip();

    @Override // p000X.InterfaceC164307lv
    public String B6R() {
        return "byte_to_string";
    }

    @Override // p000X.InterfaceC164307lv
    public Object Cj7(C110955Ih c110955Ih) {
        C24750yX.A0G(c110955Ih, 0);
        InterfaceC163817l6 interfaceC163817l6 = c110955Ih.A09;
        if (interfaceC163817l6 instanceof C110945Ig) {
            return C0AX.A00(AnonymousClass001.A0L("Byte to String conversion attempted on String input, plugin should only run when data was decompressed or decrypted into a byte array"));
        }
        C110945Ig c110945Ig = interfaceC163817l6 instanceof C111065Is ? new C110945Ig(new String(((C111065Is) interfaceC163817l6).A00, AnonymousClass062.A05)) : null;
        Context context = c110955Ih.A06;
        InterfaceC163817l6 interfaceC163817l62 = c110955Ih.A08;
        PushInfraMetaData pushInfraMetaData = c110955Ih.A07;
        String str = c110955Ih.A0D;
        Integer num = c110955Ih.A00;
        boolean z = c110955Ih.A03;
        boolean z2 = c110955Ih.A02;
        String str2 = c110955Ih.A0C;
        String str3 = c110955Ih.A0B;
        String str4 = c110955Ih.A0A;
        boolean z3 = c110955Ih.A01;
        int i = c110955Ih.A05;
        int i2 = c110955Ih.A04;
        AbstractC93764aE.A0k(0, context, pushInfraMetaData, str);
        return new C110955Ih(context, pushInfraMetaData, c110945Ig, interfaceC163817l62, num, str, str2, str3, str4, i, i2, z, z2, z3);
    }

    @Override // p000X.InterfaceC164307lv
    public boolean D8L(C110955Ih c110955Ih) {
        C24750yX.A0G(c110955Ih, 0);
        InterfaceC163817l6 interfaceC163817l6 = c110955Ih.A09;
        if ((interfaceC163817l6 instanceof C110945Ig) || !(interfaceC163817l6 instanceof C111065Is)) {
            return false;
        }
        return c110955Ih.A02 || c110955Ih.A03;
    }
}

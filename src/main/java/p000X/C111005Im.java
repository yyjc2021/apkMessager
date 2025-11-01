package p000X;

import android.content.Context;
import android.util.Base64;
import com.facebook.pushlite.model.PushInfraMetaData;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111005Im implements InterfaceC164307lv {
    public static final C111005Im A00 = new C111005Im();

    @Override // p000X.InterfaceC164307lv
    public String B6R() {
        return "base64_decoder";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // p000X.InterfaceC164307lv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Cj7(C110955Ih c110955Ih) {
        InterfaceC163817l6 interfaceC163817l6;
        InterfaceC163817l6 interfaceC163817l62;
        C24750yX.A0G(c110955Ih, 0);
        InterfaceC163817l6 interfaceC163817l63 = c110955Ih.A09;
        InterfaceC163817l6 interfaceC163817l64 = c110955Ih.A08;
        PushInfraMetaData pushInfraMetaData = c110955Ih.A07;
        String str = pushInfraMetaData.A05;
        if (!(str == null ? false : str.equalsIgnoreCase("zstd"))) {
            interfaceC163817l6 = interfaceC163817l63;
            if (pushInfraMetaData.A06 != null) {
                interfaceC163817l6 = interfaceC163817l63;
                if (pushInfraMetaData.A07 != null) {
                    interfaceC163817l6 = interfaceC163817l63;
                    if (pushInfraMetaData.A08 != null) {
                        if (interfaceC163817l63 instanceof C110945Ig) {
                            byte[] bArrDecode = Base64.decode(((C110945Ig) interfaceC163817l63).A00, 0);
                            C24750yX.A0C(bArrDecode);
                            C111065Is c111065Is = new C111065Is();
                            c111065Is.A00 = bArrDecode;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC163817l6 = c111065Is;
                        } else {
                            boolean z = interfaceC163817l63 instanceof C111065Is;
                            interfaceC163817l6 = interfaceC163817l63;
                            if (z) {
                                return C0AX.A00(AnonymousClass001.A0L("base64 decoding failed, plugin expects type \"String\" not \"ByteArray\""));
                            }
                        }
                    }
                }
            }
        }
        if (interfaceC163817l64 instanceof C110945Ig) {
            byte[] bArrDecode2 = Base64.decode(((C110945Ig) interfaceC163817l64).A00, 0);
            C24750yX.A0C(bArrDecode2);
            C111065Is c111065Is2 = new C111065Is();
            c111065Is2.A00 = bArrDecode2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC163817l62 = c111065Is2;
        } else {
            boolean z2 = interfaceC163817l64 instanceof C111065Is;
            interfaceC163817l62 = interfaceC163817l64;
            if (z2) {
                return C0AX.A00(AnonymousClass001.A0L("base64 decoding failed, plugin expects type \"String\" not \"ByteArray\""));
            }
        }
        Context context = c110955Ih.A06;
        String str2 = c110955Ih.A0D;
        Integer num = c110955Ih.A00;
        boolean z3 = c110955Ih.A03;
        boolean z4 = c110955Ih.A02;
        String str3 = c110955Ih.A0C;
        String str4 = c110955Ih.A0B;
        String str5 = c110955Ih.A0A;
        boolean z5 = c110955Ih.A01;
        int i = c110955Ih.A05;
        int i2 = c110955Ih.A04;
        AbstractC93764aE.A0k(0, context, pushInfraMetaData, str2);
        return new C110955Ih(context, pushInfraMetaData, interfaceC163817l6, interfaceC163817l62, num, str2, str3, str4, str5, i, i2, z3, z4, z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    @Override // p000X.InterfaceC164307lv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8L(C110955Ih c110955Ih) {
        boolean z;
        C24750yX.A0G(c110955Ih, 0);
        InterfaceC163817l6 interfaceC163817l6 = c110955Ih.A08;
        if (interfaceC163817l6 != null) {
            z = interfaceC163817l6 instanceof C110945Ig;
        }
        PushInfraMetaData pushInfraMetaData = c110955Ih.A07;
        String str = pushInfraMetaData.A05;
        return (str != null && str.equalsIgnoreCase("zstd")) || !(pushInfraMetaData.A06 == null || pushInfraMetaData.A07 == null || pushInfraMetaData.A08 == null) || z;
    }
}

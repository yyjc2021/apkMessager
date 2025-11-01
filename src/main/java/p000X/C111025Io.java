package p000X;

import android.content.Context;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.zstd.ZstdInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Io, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111025Io implements InterfaceC164307lv {
    public static final C111025Io A00 = new C111025Io();

    @Override // p000X.InterfaceC164307lv
    public String B6R() {
        return "zstd_notif_decompression";
    }

    @Override // p000X.InterfaceC164307lv
    public Object Cj7(C110955Ih c110955Ih) throws IOException {
        ZstdInputStream zstdInputStream;
        C24750yX.A0G(c110955Ih, 0);
        InterfaceC163817l6 interfaceC163817l6 = c110955Ih.A09;
        InterfaceC163817l6 interfaceC163817l62 = c110955Ih.A08;
        if (interfaceC163817l6 instanceof C110945Ig) {
            return C0AX.A00(AnonymousClass001.A0L("decompression failed, plugin expects type \"ByteArray\" not \"String\""));
        }
        boolean z = interfaceC163817l6 instanceof C111065Is;
        InterfaceC163817l6 interfaceC163817l63 = interfaceC163817l6;
        if (z) {
            C0X3 c0x3 = ZstdInputStream.Companion;
            zstdInputStream = new ZstdInputStream(new ByteArrayInputStream(((C111065Is) interfaceC163817l6).A00), 4096);
            try {
                byte[] bArrA01 = AbstractC267816n.A01(zstdInputStream);
                zstdInputStream.close();
                C111065Is c111065Is = new C111065Is();
                c111065Is.A00 = bArrA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC163817l63 = c111065Is;
            } finally {
            }
        }
        if (interfaceC163817l62 instanceof C110945Ig) {
            return C0AX.A00(AnonymousClass001.A0L("decompression failed, plugin expects type \"ByteArray\" not \"String\""));
        }
        boolean z2 = interfaceC163817l62 instanceof C111065Is;
        InterfaceC163817l6 interfaceC163817l64 = interfaceC163817l62;
        if (z2) {
            C0X3 c0x32 = ZstdInputStream.Companion;
            zstdInputStream = new ZstdInputStream(new ByteArrayInputStream(((C111065Is) interfaceC163817l62).A00), 4096);
            byte[] bArrA012 = AbstractC267816n.A01(zstdInputStream);
            zstdInputStream.close();
            C111065Is c111065Is2 = new C111065Is();
            c111065Is2.A00 = bArrA012;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC163817l64 = c111065Is2;
        }
        Context context = c110955Ih.A06;
        PushInfraMetaData pushInfraMetaData = c110955Ih.A07;
        String str = c110955Ih.A0D;
        Integer num = c110955Ih.A00;
        boolean z3 = c110955Ih.A03;
        String str2 = c110955Ih.A0C;
        String str3 = c110955Ih.A0B;
        String str4 = c110955Ih.A0A;
        boolean z4 = c110955Ih.A01;
        int i = c110955Ih.A05;
        int i2 = c110955Ih.A04;
        AbstractC93764aE.A0k(0, context, pushInfraMetaData, str);
        return new C110955Ih(context, pushInfraMetaData, interfaceC163817l63, interfaceC163817l64, num, str, str2, str3, str4, i, i2, z3, true, z4);
    }

    @Override // p000X.InterfaceC164307lv
    public boolean D8L(C110955Ih c110955Ih) {
        C24750yX.A0G(c110955Ih, 0);
        return C24750yX.areEqual(c110955Ih.A07.A05, "zstd");
    }
}

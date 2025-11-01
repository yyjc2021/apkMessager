package p000X;

import android.content.Context;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8F2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8F2 {
    public QYq A00;
    public QNV A01;
    public final Context A02;
    public final C8F1 A03;
    public final List A04 = new ArrayList();

    public C8F2(Context context, C8F1 c8f1) {
        this.A02 = context;
        this.A03 = c8f1;
    }

    public static void A00(C8F2 c8f2, Boolean bool, String str, String str2, String str3, String str4, String str5) {
        QYq qYq = c8f2.A00;
        EnumC52240Phk enumC52240Phk = EnumC52240Phk.A0y;
        C199749cK c199749cK = (C199749cK) qYq.A07.get(enumC52240Phk);
        QNV qnv = c199749cK == null ? new QNV() : c199749cK.A01;
        c8f2.A01 = qnv;
        if (c199749cK == null) {
            QYq qYq2 = c8f2.A00;
            C199749cK c199749cK2 = new C199749cK();
            c199749cK2.A01 = qnv;
            c199749cK2.A00 = enumC52240Phk;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qYq2.A07.put(enumC52240Phk, c199749cK2);
        }
        C8F1 c8f1 = c8f2.A03;
        C199589bz c199589bz = new C199589bz();
        c199589bz.A00 = c8f1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8f2.A01.A02 = c199589bz;
        C54041Qmp c54041Qmp = new C54041Qmp(C193539Bf.A00, 512);
        int iA05 = str == null ? 0 : c54041Qmp.A05(str);
        int iA052 = str2 == null ? 0 : c54041Qmp.A05(str2);
        int iA053 = str3 == null ? 0 : c54041Qmp.A05(str3);
        int iA054 = str4 == null ? 0 : c54041Qmp.A05(str4);
        int iA055 = str5 == null ? 0 : c54041Qmp.A05(str5);
        boolean zBooleanValue = bool.booleanValue();
        c54041Qmp.A07(6);
        c54041Qmp.A09(4, iA055);
        c54041Qmp.A09(3, iA054);
        c54041Qmp.A09(2, iA053);
        c54041Qmp.A09(1, iA052);
        c54041Qmp.A09(0, iA05);
        c54041Qmp.A0A(5, zBooleanValue);
        c54041Qmp.A06(c54041Qmp.A04());
        QNV qnv2 = c8f2.A01;
        C54041Qmp.A02(c54041Qmp);
        ByteBuffer byteBuffer = c54041Qmp.A07;
        int iHashCode = C51640Owk.class.hashCode();
        C199739cJ c199739cJ = new C199739cJ();
        c199739cJ.A00 = iHashCode;
        c199739cJ.A01 = byteBuffer;
        qnv2.A00(c199739cJ);
    }
}

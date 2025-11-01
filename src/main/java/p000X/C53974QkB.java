package p000X;

import java.io.File;
import java.io.FileDescriptor;

/* renamed from: X.QkB */
/* loaded from: classes10.dex */
public final class C53974QkB {
    public int A00;
    public InterfaceC55693Rmu A01;
    public InterfaceC55693Rmu A02;
    public C8F9 A03;
    public C8F9 A04;
    public InterfaceC55866RrK A05;
    public QN5 A06;
    public C53759QaS A07;
    public C54043Qmt A08;
    public C54043Qmt A09;
    public QMc A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public static void A00(QQJ qqj, QN5 qn5, C54043Qmt c54043Qmt) {
        File file = (File) qn5.A00(QN5.A02);
        String str = (String) qn5.A00(QN5.A04);
        FileDescriptor fileDescriptor = (FileDescriptor) qn5.A00(QN5.A03);
        if (file != null) {
            c54043Qmt.A0O.DCy(qqj, file);
        } else if (str != null) {
            c54043Qmt.A0O.DD0(qqj, str);
        } else if (fileDescriptor != null) {
            c54043Qmt.A0O.DCz(qqj, fileDescriptor);
        }
    }

    public static void A01(QQJ qqj, C53974QkB c53974QkB, String str) {
        AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Disconnecting camera");
        c53974QkB.A03.A00();
        if (c53974QkB.A09.A0E(new P3U(qqj, c53974QkB, str), AbstractC10760Rg.A0Z("disconnect_main_for_concurrent_front_back_mode_", str))) {
            return;
        }
        AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Main camera was already disconnected");
        A02(qqj, c53974QkB, str);
    }

    public static void A02(QQJ qqj, C53974QkB c53974QkB, String str) {
        String str2;
        String str3;
        C54043Qmt c54043Qmt = c53974QkB.A08;
        if (c54043Qmt != null) {
            if (c54043Qmt.A0E(new P3T(qqj, c53974QkB, 18), AbstractC10760Rg.A0Z("disconnect_auxiliary_for_concurrent_front_back_mode_", str))) {
                return;
            }
            str2 = "ConcurrentFrontBackController";
            str3 = "Auxiliary camera was already disconnected";
        } else {
            str2 = "ConcurrentFrontBackController";
            str3 = "No auxiliary instance to disconnect from";
        }
        AbstractC54007Qlg.A01(str2, str3);
        qqj.A04(null);
    }

    public static void A03(C53974QkB c53974QkB) {
        if (!c53974QkB.A03.A00.isEmpty() && c53974QkB.A0F && c53974QkB.A0C) {
            c53974QkB.A0F = false;
            c53974QkB.A0C = false;
            C53958Qju.A00(new RND(c53974QkB));
        }
    }
}

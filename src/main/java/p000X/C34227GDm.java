package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.GDm */
/* loaded from: classes7.dex */
public final class C34227GDm {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public InterfaceC76673fl A09;

    /* JADX WARN: Removed duplicated region for block: B:50:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C84783ws c84783ws, EnumC28011By enumC28011By) {
        ImmutableList immutableListM410of;
        String str;
        if (enumC28011By == null) {
            return;
        }
        if (enumC28011By == EnumC28011By.A0Q) {
            str = "MONTAGE";
        } else if (enumC28011By == EnumC28011By.A0V) {
            str = "PENDING";
        } else if (enumC28011By == EnumC28011By.A0T) {
            str = "OTHER";
        } else if (enumC28011By == EnumC28011By.A09) {
            str = "ARCHIVED";
        } else if (enumC28011By == EnumC28011By.A0b) {
            str = "SPAM";
        } else if (enumC28011By == EnumC28011By.A0f) {
            str = "UNREAD";
        } else if (enumC28011By == EnumC28011By.A0U) {
            str = "PAGE_FOLLOWUP";
        } else if (enumC28011By == EnumC28011By.A0Y) {
            str = "READ_BUT_UNRESPONDED";
        } else if (enumC28011By == EnumC28011By.A0C) {
            str = "BUSINESS_INBOX_FOLLOW_UP";
        } else {
            if (enumC28011By != EnumC28011By.A0K) {
                immutableListM410of = ImmutableList.m410of();
                if (immutableListM410of.isEmpty()) {
                    c84783ws.A05(immutableListM410of, "folder_tag");
                    return;
                }
                return;
            }
            str = "FROM_ADS";
        }
        immutableListM410of = ImmutableList.m411of((Object) str);
        if (immutableListM410of.isEmpty()) {
        }
    }

    public void A01(C84793wt c84793wt) {
        String strA01 = ((C54492bp) this.A05.get()).A01(ECI.A0F(this.A09));
        if (AbstractC29281Ij.A09(strA01)) {
            return;
        }
        c84793wt.A07("X-MSGR-Region", strA01);
    }

    public void A02(C84783ws c84783ws) {
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A09);
        C0M4 c0m4 = this.A03;
        C5R1 c5r1 = (C5R1) c0m4.get();
        C24750yX.A0G(fbUserSessionA0F, 0);
        c84783ws.A05(Integer.valueOf(C5R1.A00(c5r1)), AbstractC93724aA.A00(355));
        c84783ws.A05(Integer.valueOf(C5R1.A00((C5R1) c0m4.get())), AbstractC22351AkC.A00(MapboxConstants.ANIMATION_DURATION_SHORT));
        c84783ws.A05(((C84883x4) this.A04.get()).A00(), "nt_context");
        C0M4 c0m42 = this.A03;
        int iA09 = ((C5R1) c0m42.get()).A09();
        int iA08 = ((C5R1) c0m42.get()).A08();
        int iA07 = ((C5R1) c0m42.get()).A07();
        c84783ws.A05(Integer.valueOf(iA09 * 2), AbstractC93724aA.A00(466));
        ECG.A1F(c84783ws, AbstractC93724aA.A00(465), iA09);
        c84783ws.A05(Integer.valueOf(iA08 * 2), AbstractC22351AkC.A00(597));
        ECG.A1F(c84783ws, AbstractC22351AkC.A00(596), iA08);
        c84783ws.A05(Integer.valueOf(iA07 * 2), AbstractC93724aA.A00(382));
        ECG.A1F(c84783ws, AbstractC93724aA.A00(381), iA07);
        c84783ws.A05(Float.valueOf(((C2A6) this.A06.get()).A03(C0RG.A00) ? 50.0f : 0.0f), "blur");
    }

    public void A03(C84783ws c84783ws, EnumC28011By enumC28011By) {
        Object string;
        C0M4 c0m4 = this.A07;
        c0m4.get();
        String str = "include_message_info";
        if (C18O.A1W(enumC28011By, EnumC28011By.A0M)) {
            FbUserSession fbUserSessionA0F = ECI.A0F(this.A09);
            c84783ws.A05(Boolean.TRUE.toString(), "include_message_info");
            c0m4.get();
            string = Integer.valueOf(C1Vd.A00(AbstractC33537FrG.A00, C1CO.A0A(fbUserSessionA0F), 20));
            str = "msg_count";
        } else {
            string = Boolean.FALSE.toString();
        }
        c84783ws.A05(string, str);
    }
}

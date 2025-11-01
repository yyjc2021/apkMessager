package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5Xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114155Xi {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C4FL A08;
    public C124345tK A09;
    public C124255t9 A0A;
    public C4GU A0B;
    public InterfaceC12750aj A0C;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A00(FbUserSession fbUserSession) {
        int iA02;
        boolean z;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        this.A04.A00.get();
        C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
        int iA01 = ((C56Z) this.A05.A00.get()).A01();
        boolean zA00 = c41121qz.A00();
        C124255t9 c124255t9 = this.A0A;
        if (!zA00) {
            if (c124255t9 != null) {
                iA02 = c124255t9.A02("settings");
                int iMin = Math.min(1, iA02);
                int iA022 = ((C1080755n) this.A07.A00.get()).A02(fbUserSession);
                if (!c41121qz.A00()) {
                }
                Integer num = C1C7.A00;
                if (z) {
                }
                if (!((Boolean) this.A0C.get()).booleanValue()) {
                }
            }
            C24750yX.A0O("meSettingsUnseenCountProvider");
            throw C0RU.createAndThrow();
        }
        if (c124255t9 != null) {
            iA02 = c124255t9.A01("settings");
            int iMin2 = Math.min(1, iA02);
            int iA0222 = ((C1080755n) this.A07.A00.get()).A02(fbUserSession);
            if (!c41121qz.A00()) {
                z = c41121qz.A04();
            }
            Integer num2 = C1C7.A00;
            int i2 = z ? ((C4C0) new C29931Lm(fbUserSession, 99138).get()).A00.A00 : 0;
            if (!((Boolean) this.A0C.get()).booleanValue()) {
                return iA01 + iA0222;
            }
            AnonymousClass677 anonymousClass677 = (AnonymousClass677) this.A03.A00.get();
            anonymousClass677.A00 = iA01;
            anonymousClass677.A01 = i2;
            if (((C1tQ) AbstractC272018e.A05(67912)).A01(fbUserSession, true)) {
                AbstractC272018e.A05(147762);
                i = 0;
                if (((C3LW) AbstractC272018e.A05(67245)).A03(fbUserSession, EnumC25969CLp.A06)) {
                    i = 1;
                }
            } else {
                i = 0;
            }
            return i2 + iA01 + iMin2 + (((C2AO) this.A06.A00.get()).A09() ? iA0222 : 0) + i;
        }
        C24750yX.A0O("meSettingsUnseenCountProvider");
        throw C0RU.createAndThrow();
    }
}

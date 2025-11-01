package p000X;

import android.content.Context;
import android.media.AudioManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;

/* renamed from: X.8Gf */
/* loaded from: classes5.dex */
public final class C175318Gf implements InterfaceC22204Ahd {
    public long A00;
    public C186958qt A01;
    public InterfaceC22204Ahd A02;
    public String A03;
    public String A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final boolean A0A;
    public final Context A0B;
    public final FbUserSession A0C;
    public final C1Ae A0D;

    public C175318Gf(C1Ae c1Ae) {
        this.A0D = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A0C = fbUserSessionA06;
        this.A09 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA06, 65713);
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A0B = context;
        this.A05 = C27791Ba.A00(context, 131211);
        this.A06 = C273518x.A00(131091);
        this.A07 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA06, 68132);
        this.A08 = C273318u.A03(interfaceC76673fl, 67479);
        this.A0A = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A06.A00.get())).Ac4(36321679430404088L);
    }

    public static final void A00(C175318Gf c175318Gf) {
        C0M4 c0m4 = c175318Gf.A09.A00;
        c175318Gf.A03 = ((C40531pn) ((C49W) c0m4.get())).A0F;
        c175318Gf.A00 = ((C40531pn) ((C49W) c0m4.get())).A03;
    }

    @Override // p000X.InterfaceC22204Ahd
    public void BpS() {
        InterfaceC22204Ahd interfaceC22204Ahd = this.A02;
        if (interfaceC22204Ahd != null) {
            interfaceC22204Ahd.BpS();
        }
    }

    @Override // p000X.InterfaceC22204Ahd
    public void CNe(Context context, List list) {
        C206129q8 c206129q8 = (C206129q8) C273418w.A0D(this.A08);
        String str = this.A04;
        if (str == null) {
            C24750yX.A0O("localCallId");
            throw C0RU.createAndThrow();
        }
        String str2 = this.A03;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        ((C200939g6) C273418w.A0D(c206129q8.A00)).A00("Codec Avatar Survey", null, str, str2, list, this.A00);
        InterfaceC22204Ahd interfaceC22204Ahd = this.A02;
        if (interfaceC22204Ahd != null) {
            interfaceC22204Ahd.CNe(context, list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0062  */
    @Override // p000X.InterfaceC22204Ahd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CYu(Context context, String str, String str2, String str3, int i) throws NumberFormatException {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i2;
        String str4;
        C78343kV.A03.A05("SurveyHelperImpl", "rating: %d, reason: %s, details: %s, freeform: %s", Integer.valueOf(i), str, str2, str3);
        if (i > 0) {
            String strValueOf = String.valueOf(this.A00);
            if (i != 1) {
                if (i == 5) {
                    C186958qt c186958qt = this.A01;
                    if (c186958qt == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    quickPerformanceLoggerA0C = C273418w.A0C(c186958qt.A07);
                    i2 = 658910172;
                }
                C0M4 c0m4 = this.A08.A00;
                C206129q8 c206129q8 = (C206129q8) c0m4.get();
                C0M4 c0m42 = this.A05.A00;
                ((AudioManager) c0m42.get()).isSpeakerphoneOn();
                ((AudioManager) c0m42.get()).isMicrophoneMute();
                str4 = this.A04;
                if (str4 != null) {
                    String str5 = this.A03;
                    if (str5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C200939g6 c200939g6 = (C200939g6) C273418w.A0D(c206129q8.A00);
                    long j = Long.parseLong(strValueOf);
                    long j2 = i;
                    C62112rg c62112rgA0A = C18O.A0A(c200939g6.A00, C18M.A00(1512));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("local_call_id", str4);
                        c62112rgA0A.A6X("star_rating", Long.valueOf(j2));
                        c62112rgA0A.A6X("rating_style", 1L);
                        c62112rgA0A.A6X("peer_id", Long.valueOf(j));
                        c62112rgA0A.A7f("shared_call_id", str5);
                        c62112rgA0A.Beo();
                    }
                    C206129q8 c206129q82 = (C206129q8) c0m4.get();
                    String str6 = this.A04;
                    if (str6 != null) {
                        String str7 = this.A03;
                        if (str7 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        long j3 = this.A00;
                        if (str != null && str2 != null) {
                            ((C200939g6) C273418w.A0D(c206129q82.A00)).A00(str2, str3, str6, str7, C24750yX.A07(str), j3);
                        }
                    }
                }
                C24750yX.A0O("localCallId");
                throw C0RU.createAndThrow();
            }
            C186958qt c186958qt2 = this.A01;
            if (c186958qt2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            quickPerformanceLoggerA0C = C273418w.A0C(c186958qt2.A07);
            i2 = 658915213;
            quickPerformanceLoggerA0C.markerEnd(i2, (short) 2);
            C0M4 c0m43 = this.A08.A00;
            C206129q8 c206129q83 = (C206129q8) c0m43.get();
            C0M4 c0m422 = this.A05.A00;
            ((AudioManager) c0m422.get()).isSpeakerphoneOn();
            ((AudioManager) c0m422.get()).isMicrophoneMute();
            str4 = this.A04;
            if (str4 != null) {
            }
            C24750yX.A0O("localCallId");
            throw C0RU.createAndThrow();
        }
        InterfaceC22204Ahd interfaceC22204Ahd = this.A02;
        if (interfaceC22204Ahd != null) {
            interfaceC22204Ahd.CYu(context, str, str2, str3, i);
        }
    }

    @Override // p000X.InterfaceC22204Ahd
    public void Cd9(Integer num) {
        C24750yX.A0G(num, 0);
        InterfaceC22204Ahd interfaceC22204Ahd = this.A02;
        if (interfaceC22204Ahd != null) {
            interfaceC22204Ahd.Cd9(num);
        }
    }
}

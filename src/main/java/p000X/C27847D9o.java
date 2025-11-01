package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.D9o, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27847D9o {
    public final FbUserSession A00;
    public final InterfaceC875145m A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0K4 A04;
    public final Context A05;
    public final C0X0 A06;

    public C27847D9o(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m) {
        C24750yX.A0J(fbUserSession, interfaceC875145m);
        this.A05 = context;
        this.A00 = fbUserSession;
        this.A01 = interfaceC875145m;
        this.A06 = c0x0;
        this.A04 = C22424AlO.A00(C0RG.A0C, this, 12);
        this.A02 = AbstractC22354AkF.A0G();
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82613);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(C2ON c2on) {
        EnumC28021Bz enumC28021Bz;
        if (c2on == null) {
            enumC28021Bz = EnumC28021Bz.A2e;
        } else {
            int iOrdinal = c2on.ordinal();
            if (iOrdinal == 118) {
                enumC28021Bz = EnumC28021Bz.A2k;
            } else if (iOrdinal == 119) {
                enumC28021Bz = EnumC28021Bz.A2i;
            }
        }
        return enumC28021Bz.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(C2ON c2on) {
        EnumC28021Bz enumC28021Bz;
        if (c2on == null) {
            enumC28021Bz = EnumC28021Bz.A09;
        } else {
            int iOrdinal = c2on.ordinal();
            if (iOrdinal == 62) {
                enumC28021Bz = EnumC28021Bz.A2i;
            } else if (iOrdinal == 74) {
                enumC28021Bz = EnumC28021Bz.A2k;
            }
        }
        return enumC28021Bz.toString();
    }

    public static final void A02(C27847D9o c27847D9o, ThreadKey threadKey) {
        C34781ei c34781eiA0P = AbstractC22357AkI.A0P(c27847D9o.A02);
        FbUserSession fbUserSession = c27847D9o.A00;
        if (c34781eiA0P.A1M(fbUserSession, threadKey, false) && C18N.A1X(C1CO.A08(), 36325471885875729L)) {
            C22367AkT c22367AkTA0G = C18O.A0G();
            if (c22367AkTA0G != null) {
                c22367AkTA0G.A0I(c27847D9o.A05, C2ON.A02, fbUserSession, threadKey, null, EnumC28021Bz.A0A.toString(), false);
                return;
            }
            return;
        }
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(threadKey);
        c141006ie.A02(EnumC28021Bz.A0A);
        c141006ie.A0c = true;
        c141006ie.A09 = null;
        ((C41241rD) c27847D9o.A04.getValue()).A00(c27847D9o.A05, C2TA.A02, fbUserSession, new ThreadViewParams(c141006ie));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(C2ON c2on, ThreadKey threadKey, Long l, String str, String str2) {
        Integer num;
        boolean z;
        C2ON c2on2;
        String strA00;
        C2ON c2on3;
        String strA002;
        C2ON c2on4;
        String strA003;
        String strValueOf = String.valueOf(c2on);
        boolean zA1T = AnonymousClass001.A1T(str);
        C24750yX.A0G(strValueOf, 0);
        int i = zA1T ? 283778136 : 283774108;
        DAQ.A00(i);
        DAQ.A02("entry_point", strValueOf, i);
        DAQ.A01 = zA1T;
        String strValueOf2 = String.valueOf(c2on);
        boolean zA1T2 = AnonymousClass001.A1T(str);
        C24750yX.A0G(strValueOf2, 0);
        DAQ.A02 = false;
        DAQ.A03 = false;
        DAQ.A00(283775198);
        DAQ.A02("entry_point", strValueOf2, 283775198);
        DAQ.A02("is_new_thread", String.valueOf(zA1T2), 283775198);
        DAQ.A01 = zA1T2;
        if (c2on != null) {
            switch (c2on.ordinal()) {
                case 0:
                    num = C0RG.A0Q;
                    break;
                case 28:
                case 30:
                    num = C0RG.A0X;
                    break;
                case 32:
                    num = C0RG.A0d;
                    break;
                case 49:
                case 64:
                case 116:
                    num = C0RG.A0U;
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                case 65:
                case 117:
                    num = C0RG.A0T;
                    break;
                case 51:
                case 66:
                    num = C0RG.A0V;
                    break;
                case 52:
                case 67:
                    num = C0RG.A0W;
                    break;
                case 62:
                    num = C0RG.A0Z;
                    break;
                case 74:
                    num = C0RG.A0a;
                    break;
                case 95:
                    num = C0RG.A0R;
                    break;
                case 115:
                case 118:
                case 119:
                    num = C0RG.A0b;
                    break;
                default:
                    num = C0RG.A0P;
                    break;
            }
        }
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(C52N.A00(num));
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(threadKey);
        c141006ie.A02(EnumC28021Bz.A09);
        c141006ie.A0c = true;
        c141006ie.A09 = navigationTriggerA03;
        c141006ie.A03 = AbstractC93754aD.A0A(l);
        if (str2 != null) {
            if (str == null || str.length() == 0) {
                c141006ie.A0Q = str2;
            } else {
                c141006ie.A0P = str2;
            }
        }
        C0M4 c0m4 = this.A02.A00;
        C34781ei c34781eiA0R = AbstractC22355AkG.A0R(c0m4);
        FbUserSession fbUserSession = this.A00;
        if (c34781eiA0R.A10(c2on, fbUserSession) || c2on == C2ON.A0B || c2on == C2ON.A0e) {
            z = true;
        } else {
            z = false;
            if (c2on == C2ON.A0Z) {
            }
        }
        if (!AbstractC22355AkG.A0R(c0m4).A1M(fbUserSession, threadKey, l != null)) {
            ((C41241rD) this.A04.getValue()).A00(this.A05, C2TA.A02, fbUserSession, new ThreadViewParams(c141006ie));
            return;
        }
        if (threadKey.A13()) {
            AbstractC22357AkI.A0O(this.A03).A0I(String.valueOf(c2on), AbstractC93734aB.A15(threadKey), AbstractC22355AkG.A0R(c0m4).A1I(fbUserSession, threadKey), false);
        }
        if (Build.VERSION.SDK_INT <= 29) {
            C22367AkT c22367AkTA0G = C18O.A0G();
            if (c22367AkTA0G != null) {
                Context context = this.A05;
                if (z || c2on == null) {
                    c2on4 = C2ON.A03;
                    if (z) {
                        strA003 = A00(c2on);
                    }
                    c22367AkTA0G.A0I(context, c2on4, AbstractC93764aE.A08(context), threadKey, null, strA003, false);
                    return;
                }
                c2on4 = c2on;
                strA003 = A01(c2on);
                c22367AkTA0G.A0I(context, c2on4, AbstractC93764aE.A08(context), threadKey, null, strA003, false);
                return;
            }
            return;
        }
        c0m4.get();
        boolean zA0Y = C34781ei.A0Y(fbUserSession);
        C22367AkT c22367AkTA0G2 = C18O.A0G();
        if (zA0Y) {
            if (c22367AkTA0G2 != null) {
                Context context2 = this.A05;
                if (z || c2on == null) {
                    c2on3 = C2ON.A03;
                    if (z) {
                        strA002 = A00(c2on);
                    }
                    c22367AkTA0G2.A0K(context2, c2on3, threadKey, l, strA002, false);
                    return;
                }
                c2on3 = c2on;
                strA002 = A01(c2on);
                c22367AkTA0G2.A0K(context2, c2on3, threadKey, l, strA002, false);
                return;
            }
            return;
        }
        if (c22367AkTA0G2 != null) {
            InterfaceC875145m interfaceC875145m = this.A01;
            if (z || c2on == null) {
                c2on2 = C2ON.A03;
                if (z) {
                    strA00 = A00(c2on);
                }
                c22367AkTA0G2.A0Q(c2on2, interfaceC875145m, threadKey, l, strA00, false);
            }
            c2on2 = c2on;
            strA00 = A01(c2on);
            c22367AkTA0G2.A0Q(c2on2, interfaceC875145m, threadKey, l, strA00, false);
        }
    }
}

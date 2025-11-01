package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.JsM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41952JsM {
    public final Context A00;
    public final AnonymousClass473 A01;
    public final C41612JkS A02;

    public /* synthetic */ C41952JsM(Context context, AnonymousClass473 anonymousClass473) {
        C79W c79wA00 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A00);
        C18Q.A0W(context, anonymousClass473, c79wA00);
        C41612JkS c41612JkS = new C41612JkS();
        c41612JkS.A00 = context;
        c41612JkS.A02 = anonymousClass473;
        c41612JkS.A01 = c79wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = context;
        this.A01 = anonymousClass473;
        this.A02 = c41612JkS;
    }

    public static final EnumC40032Iyw A00(Integer num) {
        switch (num.intValue()) {
            case 11:
                return EnumC40032Iyw.A2M;
            case 12:
            case 17:
            default:
                return EnumC40032Iyw.A0P;
            case 13:
                return EnumC40032Iyw.A2Y;
            case 14:
                return EnumC40032Iyw.A0A;
            case 15:
                return EnumC40032Iyw.A1Y;
            case 16:
                return EnumC40032Iyw.A2L;
            case 18:
                return EnumC40032Iyw.A05;
        }
    }

    public static final EnumC40033Iyx A01(Integer num) {
        switch (num.intValue()) {
            case 8:
                return EnumC40033Iyx.A19;
            case 9:
            case 10:
            case 12:
            case 17:
            default:
                return EnumC40033Iyx.A2O;
            case 11:
                return EnumC40033Iyx.A17;
            case 13:
                return EnumC40033Iyx.A15;
            case 14:
                return EnumC40033Iyx.A1A;
            case 15:
                return EnumC40033Iyx.A1B;
            case 16:
                return EnumC40033Iyx.A1C;
            case 18:
                return EnumC40033Iyx.A18;
        }
    }

    public static final Integer A02(EnumC56817SWz enumC56817SWz) {
        switch (enumC56817SWz.ordinal()) {
            case 1:
                return C0RG.A15;
            case 2:
                return C0RG.A03;
            case 3:
                return C0RG.A04;
            case 4:
                return C0RG.A05;
            case 5:
                return C0RG.A06;
            case 6:
                return C0RG.A07;
            case 7:
                return C0RG.A1O;
            case 8:
                return C0RG.A1G;
            case 9:
                return C0RG.A0N;
            case 10:
                return C0RG.A0C;
            case 11:
                return C0RG.A08;
            case 12:
            default:
                return C0RG.A00;
            case 13:
                return C0RG.A0A;
            case 14:
                return C0RG.A09;
            case 15:
                return C0RG.A02;
        }
    }
}

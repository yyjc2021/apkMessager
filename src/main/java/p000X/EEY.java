package p000X;

import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;

/* loaded from: classes7.dex */
public abstract class EEY {
    public static EEZ A00(C51b c51b, String str) {
        if (c51b == null) {
            A06(456986943, "ResultType: null", null);
            return EEZ.A0H;
        }
        switch (c51b.ordinal()) {
            case 0:
                break;
            case 1:
                break;
            case 2:
            case 18:
            case 30:
                break;
            case 3:
                break;
            case 4:
            case 22:
                break;
            case 5:
            case 21:
                break;
            case 6:
            case 19:
                break;
            case 7:
            case 20:
                break;
            case 8:
                break;
            case 9:
            case 12:
            case 13:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                A06(456986943, AbstractC10760Rg.A0Z("ResultType: ", c51b.name()), str);
                break;
            case 10:
            case 11:
                break;
            case 14:
                break;
            case 15:
            case 26:
                break;
            case 16:
                break;
            case 17:
                break;
            case 23:
            case 24:
            case 28:
                break;
            case 25:
                break;
            case 27:
                break;
            case 29:
                break;
            case 31:
                break;
            case 32:
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                break;
            case 34:
                break;
            case 36:
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                break;
        }
        return EEZ.A0H;
    }

    public static FO0 A01(EnumC681038m enumC681038m) {
        if (enumC681038m == null) {
            return null;
        }
        int iOrdinal = enumC681038m.ordinal();
        if (iOrdinal == 1) {
            return FO0.SUMMARY_ACTIVITIES;
        }
        if (iOrdinal == 2) {
            return FO0.SUMMARY_PROFILE;
        }
        return null;
    }

    public static EnumC30390EKy A02(FN9 fn9) {
        switch (fn9.ordinal()) {
            case 1:
                return EnumC30390EKy.A09;
            case 2:
            case 25:
                return EnumC30390EKy.A0A;
            case 3:
                return EnumC30390EKy.A0D;
            case 4:
            case 5:
            case 19:
            case 24:
            case 28:
            default:
                A06(456993076, AbstractC10760Rg.A0Z("UiSection: ", fn9.name()), null);
                return EnumC30390EKy.A0C;
            case 6:
            case 7:
                return EnumC30390EKy.A0I;
            case 8:
                return EnumC30390EKy.A0E;
            case 9:
            case 12:
                return EnumC30390EKy.A0H;
            case 10:
                return EnumC30390EKy.A0F;
            case 11:
                return EnumC30390EKy.A0G;
            case 13:
                return EnumC30390EKy.A04;
            case 14:
                return EnumC30390EKy.A06;
            case 15:
            case 18:
                return EnumC30390EKy.A03;
            case 16:
            case 17:
            case 20:
                return EnumC30390EKy.A0K;
            case 21:
                return EnumC30390EKy.A0L;
            case 22:
                return EnumC30390EKy.A07;
            case 23:
                return EnumC30390EKy.A08;
            case 26:
                return EnumC30390EKy.A01;
            case 27:
                return EnumC30390EKy.A02;
            case 29:
                return EnumC30390EKy.A0B;
            case 30:
                return EnumC30390EKy.A0J;
            case 31:
                return EnumC30390EKy.A05;
        }
    }

    public static ImmutableList A03() {
        AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) C272118f.A01(114734);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (abstractC90794Lp.A0T()) {
            A07(builder, C0RG.A00);
        }
        String strA0F = abstractC90794Lp.A0F();
        if ("zero_balance_detected".equals(strA0F)) {
            A07(builder, C0RG.A01);
        }
        if ("fb_only_balance_detected".equals(strA0F)) {
            A07(builder, C0RG.A0C);
        }
        if ("data_balance_detected".equals(strA0F)) {
            A07(builder, C0RG.A0N);
        }
        if ("unknown_balance".equals(strA0F)) {
            A07(builder, C0RG.A0Y);
        }
        if ("detection_disabled".equals(strA0F)) {
            builder.add((Object) Long.valueOf(AbstractC33019Fhx.A00(C0RG.A0j)));
        }
        return builder.build();
    }

    public static ImmutableList A04(ImmutableList immutableList) {
        if (immutableList == null) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            Long lA05 = A05((String) it.next());
            if (lA05 != null) {
                builder.add((Object) lA05);
            }
        }
        return builder.build();
    }

    public static Long A05(String str) {
        if (str == null) {
            return null;
        }
        try {
            return C18O.A0c(str);
        } catch (NumberFormatException e) {
            C18960nH.A0J("UnifiedSearchLoggingUtil", "Failed to parse FbId", e);
            return C18O.A0Z();
        }
    }

    public static void A06(int i, String str, String str2) {
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl(str, i);
        if (str2 != null) {
            interfaceC09250JqACl.A8c("RAW_THREAD_TYPE", str2);
        }
        interfaceC09250JqACl.CxF(AnonymousClass001.A0L(str));
        interfaceC09250JqACl.report();
    }

    public static void A07(ImmutableList.Builder builder, Integer num) {
        builder.add((Object) Long.valueOf(AbstractC33019Fhx.A00(num)));
    }
}

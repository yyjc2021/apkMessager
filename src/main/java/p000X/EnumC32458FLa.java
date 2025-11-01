package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FLa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32458FLa {
    public static final C34113G6c A00;
    public static final Map A01;
    public static final /* synthetic */ EnumEntries A02;
    public static final /* synthetic */ EnumC32458FLa[] A03;
    public static final EnumC32458FLa A04;
    public static final EnumC32458FLa A05;
    public static final EnumC32458FLa A06;
    public static final EnumC32458FLa A07;
    public static final EnumC32458FLa A08;
    public static final EnumC32458FLa A09;
    public static final EnumC32458FLa A0A;
    public static final EnumC32458FLa A0B;
    public static final EnumC32458FLa A0C;
    public static final EnumC32458FLa A0D;
    public static final EnumC32458FLa A0E;
    public static final EnumC32458FLa A0F;
    public final String[] uriSchemes;

    static {
        EnumC32458FLa enumC32458FLa = new EnumC32458FLa(0, PaymentDetailChangeTypes$Companion.EMAIL, "mailto");
        A05 = enumC32458FLa;
        EnumC32458FLa enumC32458FLa2 = new EnumC32458FLa(1, "GEO", "geo");
        A08 = enumC32458FLa2;
        EnumC32458FLa enumC32458FLa3 = new EnumC32458FLa(2, "PHONE", "tel");
        A0C = enumC32458FLa3;
        EnumC32458FLa enumC32458FLa4 = new EnumC32458FLa(3, "WEB", "http", "https");
        A0F = enumC32458FLa4;
        EnumC32458FLa enumC32458FLa5 = new EnumC32458FLa(4, "OCULUS", "oculus");
        A0B = enumC32458FLa5;
        EnumC32458FLa enumC32458FLa6 = new EnumC32458FLa(5, "MDOTME", new String[0]);
        A09 = enumC32458FLa6;
        EnumC32458FLa enumC32458FLa7 = new EnumC32458FLa(6, "CM_THREAD_PERMALINK", new String[0]);
        A04 = enumC32458FLa7;
        EnumC32458FLa enumC32458FLa8 = new EnumC32458FLa(7, "GAMES_FBGG", new String[0]);
        A07 = enumC32458FLa8;
        EnumC32458FLa enumC32458FLa9 = new EnumC32458FLa(8, "MESSENGER_ASSISTANT", "fb-messenger-assistant");
        A0A = enumC32458FLa9;
        EnumC32458FLa enumC32458FLa10 = new EnumC32458FLa(9, "EXTBROWSER", "fb-messenger");
        A06 = enumC32458FLa10;
        EnumC32458FLa enumC32458FLa11 = new EnumC32458FLa(10, "STORIES", "stories");
        A0D = enumC32458FLa11;
        EnumC32458FLa enumC32458FLa12 = new EnumC32458FLa(11, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, new String[0]);
        A0E = enumC32458FLa12;
        EnumC32458FLa[] enumC32458FLaArr = {enumC32458FLa, enumC32458FLa2, enumC32458FLa3, enumC32458FLa4, enumC32458FLa5, enumC32458FLa6, enumC32458FLa7, enumC32458FLa8, enumC32458FLa9, enumC32458FLa10, enumC32458FLa11, enumC32458FLa12};
        A03 = enumC32458FLaArr;
        C268916y<EnumC32458FLa> c268916yA00 = AbstractC269016z.A00(enumC32458FLaArr);
        A02 = c268916yA00;
        A00 = new C34113G6c();
        A01 = AnonymousClass001.A0w();
        for (EnumC32458FLa enumC32458FLa13 : c268916yA00) {
            for (String str : enumC32458FLa13.uriSchemes) {
                A01.put(str, enumC32458FLa13);
            }
        }
    }

    public EnumC32458FLa(int i, String str, String... strArr) {
        this.uriSchemes = strArr;
    }

    public static EnumC32458FLa valueOf(String str) {
        return (EnumC32458FLa) Enum.valueOf(EnumC32458FLa.class, str);
    }

    public static EnumC32458FLa[] values() {
        return (EnumC32458FLa[]) A03.clone();
    }
}

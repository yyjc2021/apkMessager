package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.4kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99544kt {
    public EnumC99524kr A00;
    public MHW A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public List A08;
    public List A09;
    public Map A0A;
    public Map A0B;
    public Map A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final String A0H;
    public final Map A0I;

    public C99544kt(Integer num, Integer num2, Integer num3, Integer num4, String str) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(num2, 2);
        C24750yX.A0G(num3, 3);
        C24750yX.A0G(num4, 4);
        C24750yX.A0G(str, 5);
        this.A0D = num;
        this.A0G = num2;
        this.A0E = num3;
        this.A0F = num4;
        this.A0H = str;
        C17700kr c17700kr = C17700kr.A00;
        this.A09 = c17700kr;
        this.A07 = c17700kr;
        C08540Fu c08540FuA0E = C05A.A0E();
        this.A0A = c08540FuA0E;
        this.A0I = new LinkedHashMap();
        this.A0C = c08540FuA0E;
        this.A08 = c17700kr;
        this.A03 = XplatRemoteAsset.UNKNOWN;
        this.A0B = c08540FuA0E;
    }

    public final C99554ku A00() {
        String str;
        String str2;
        String str3;
        switch (this.A0D.intValue()) {
            case 0:
                str = "prompt";
                break;
            case 1:
                str = "click";
                break;
            case 2:
                str = "scroll";
                break;
            case 3:
                str = "accept";
                break;
            case 4:
                str = "decline";
                break;
            case 5:
                str = "autofill";
                break;
            case 6:
                str = "request";
                break;
            case 7:
                str = "complete";
                break;
            case 8:
                str = "fetch";
                break;
            case 9:
                str = "render";
                break;
            default:
                str = "load";
                break;
        }
        switch (this.A0G.intValue()) {
            case 0:
                str2 = "autofill_usage";
                break;
            case 1:
                str2 = "empty_field";
                break;
            case 2:
                str2 = "navigate_away_iab_form";
                break;
            case 3:
                str2 = "autofill_save";
                break;
            case 4:
                str2 = "credential_verification";
                break;
            case 5:
                str2 = "submit_iab_form";
                break;
            case 6:
                str2 = "iab_form";
                break;
            case 7:
                str2 = "autofill_save_details";
                break;
            case 8:
                str2 = "autofill_data";
                break;
            case 9:
                str2 = "autosave_toast";
                break;
            case 10:
                str2 = "proactive_scroll";
                break;
            case 11:
                str2 = "save_toast";
                break;
            case 12:
                str2 = "pfr";
                break;
            case 13:
                str2 = "apply";
                break;
            case 14:
                str2 = "bottomsheet_clicked_component";
                break;
            case 15:
                str2 = "autofill_upsert";
                break;
            default:
                str2 = "autofill_data_deletion";
                break;
        }
        String str4 = this.A0E.intValue() != 0 ? "user" : "client";
        switch (this.A0F.intValue()) {
            case 0:
                str3 = "init";
                break;
            case 1:
                str3 = "success";
                break;
            case 2:
                str3 = "fail";
                break;
            default:
                str3 = "atomic";
                break;
        }
        String str5 = this.A0H;
        String str6 = this.A02;
        EnumC99524kr enumC99524kr = this.A00;
        String str7 = enumC99524kr != null ? enumC99524kr.value : null;
        Map map = this.A0C;
        String str8 = this.A04;
        List list = this.A09;
        MHW mhw = this.A01;
        String str9 = mhw != null ? mhw.value : null;
        List list2 = this.A08;
        return new C99554ku(str, str2, str4, str3, str5, str6, str7, str8, str9, this.A06, this.A03, this.A05, list, list2, this.A07, map, this.A0I, this.A0A, this.A0B);
    }

    public final void A01(String str, String str2) {
        if (str2 != null) {
            this.A0I.put(str, str2);
        }
    }

    public final void A02(Map map) {
        this.A0I.putAll(map);
    }
}

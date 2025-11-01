package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.FLf */
/* loaded from: classes7.dex */
public final class EnumC32463FLf extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32463FLf[] A01;
    public static final EnumC32463FLf A02;
    public static final EnumC32463FLf A03;
    public static final EnumC32463FLf A04;
    public static final EnumC32463FLf A05;
    public static final EnumC32463FLf A06;
    public static final EnumC32463FLf A07;
    public static final EnumC32463FLf A08;
    public static final EnumC32463FLf A09;
    public static final EnumC32463FLf A0A;
    public static final EnumC32463FLf A0B;
    public static final EnumC32463FLf A0C;
    public static final EnumC32463FLf A0D;
    public static final EnumC32463FLf A0E;
    public final String analyticsName;
    public final boolean isExternalShareSource;

    static {
        EnumC32463FLf enumC32463FLf = new EnumC32463FLf(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 0, false);
        A0E = enumC32463FLf;
        EnumC32463FLf enumC32463FLf2 = new EnumC32463FLf("FB_SHARE", "fb_share", 1, false);
        A06 = enumC32463FLf2;
        EnumC32463FLf enumC32463FLf3 = new EnumC32463FLf("MESSENGER_SHARE", "messenger_share", 2, false);
        A0A = enumC32463FLf3;
        EnumC32463FLf enumC32463FLf4 = new EnumC32463FLf("EXTERNAL_SHARE", "external_share", 3, true);
        A04 = enumC32463FLf4;
        EnumC32463FLf enumC32463FLf5 = new EnumC32463FLf("EXTERNAL_APP_SHARE", "external_app_share", 4, true);
        A03 = enumC32463FLf5;
        EnumC32463FLf enumC32463FLf6 = new EnumC32463FLf("EXTERNAL_SHARE_SHORTCUTS", "external_share_shortcuts", 5, false);
        A05 = enumC32463FLf6;
        EnumC32463FLf enumC32463FLf7 = new EnumC32463FLf("MESSENGER_ROOMS", "messenger_rooms", 6, false);
        A09 = enumC32463FLf7;
        EnumC32463FLf enumC32463FLf8 = new EnumC32463FLf("CALLS_TAB", "calls_tab", 7, false);
        A02 = enumC32463FLf8;
        EnumC32463FLf enumC32463FLf9 = new EnumC32463FLf("MEMORIES", "memories", 8, false);
        A08 = enumC32463FLf9;
        EnumC32463FLf enumC32463FLf10 = new EnumC32463FLf("HIGHLIGHTS_TAB", "highlights_tab", 9, false);
        A07 = enumC32463FLf10;
        EnumC32463FLf enumC32463FLf11 = new EnumC32463FLf("THREAD_MEDIA_VIEWER", "thread_media_viewer", 10, false);
        A0D = enumC32463FLf11;
        EnumC32463FLf enumC32463FLf12 = new EnumC32463FLf("SEARCH_SNIPPET", "search_snippet", 11, false);
        A0B = enumC32463FLf12;
        EnumC32463FLf enumC32463FLf13 = new EnumC32463FLf("STELLA_SHARE", "external_share", 12, true);
        A0C = enumC32463FLf13;
        EnumC32463FLf[] enumC32463FLfArr = {enumC32463FLf, enumC32463FLf2, enumC32463FLf3, enumC32463FLf4, enumC32463FLf5, enumC32463FLf6, enumC32463FLf7, enumC32463FLf8, enumC32463FLf9, enumC32463FLf10, enumC32463FLf11, enumC32463FLf12, enumC32463FLf13};
        A01 = enumC32463FLfArr;
        A00 = AbstractC269016z.A00(enumC32463FLfArr);
    }

    public EnumC32463FLf(String str, String str2, int i, boolean z) {
        super(str, i);
        this.analyticsName = str2;
        this.isExternalShareSource = z;
    }

    public static EnumC32463FLf valueOf(String str) {
        return (EnumC32463FLf) Enum.valueOf(EnumC32463FLf.class, str);
    }

    public static EnumC32463FLf[] values() {
        return (EnumC32463FLf[]) A01.clone();
    }
}

package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CL9[] A01;
    public static final CL9 A02;
    public static final CL9 A03;
    public static final CL9 A04;
    public static final CL9 A05;
    public final String parentSurface;

    static {
        CL9 cl9 = new CL9("SUBTHREAD_LIST_HEADER_MESSAGE", 0, "subthread_list_header_message");
        A03 = cl9;
        CL9 cl92 = new CL9("SUBTHREAD_LIST_NULL_STATE_VIEW", 1, "subthread_list_null_state_view");
        A04 = cl92;
        CL9 cl93 = new CL9("SIDECHAT_QP", 2, "sidechat_qp");
        A02 = cl93;
        CL9 cl94 = new CL9(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3, XplatRemoteAsset.UNKNOWN);
        A05 = cl94;
        CL9[] cl9Arr = {cl9, cl92, cl93, cl94};
        A01 = cl9Arr;
        A00 = AbstractC269016z.A00(cl9Arr);
    }

    public CL9(String str, int i, String str2) {
        this.parentSurface = str2;
    }

    public static CL9 valueOf(String str) {
        return (CL9) Enum.valueOf(CL9.class, str);
    }

    public static CL9[] values() {
        return (CL9[]) A01.clone();
    }
}

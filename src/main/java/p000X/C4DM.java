package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4DM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4DM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C4DM[] A01;
    public static final C4DM A02;
    public static final C4DM A03;
    public static final C4DM A04;
    public static final C4DM A05;
    public static final C4DM A06;
    public final String value;

    static {
        C4DM c4dm = new C4DM("FROM_STREAM", 0, "stream");
        A05 = c4dm;
        C4DM c4dm2 = new C4DM("FROM_CACHE", 1, "from_cache");
        A02 = c4dm2;
        C4DM c4dm3 = new C4DM("FROM_LOCAL_STORAGE", 2, "local_storage");
        A03 = c4dm3;
        C4DM c4dm4 = new C4DM("FROM_SAVED_OFFLINE_LOCAL_FILE", 3, "saved_offline_local_storage");
        A04 = c4dm4;
        C4DM c4dm5 = new C4DM(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 4, XplatRemoteAsset.UNKNOWN);
        A06 = c4dm5;
        C4DM[] c4dmArr = {c4dm, c4dm2, c4dm3, c4dm4, c4dm5};
        A01 = c4dmArr;
        A00 = AbstractC269016z.A00(c4dmArr);
    }

    public C4DM(String str, int i, String str2) {
        this.value = str2;
    }

    public static C4DM valueOf(String str) {
        return (C4DM) Enum.valueOf(C4DM.class, str);
    }

    public static C4DM[] values() {
        return (C4DM[]) A01.clone();
    }
}

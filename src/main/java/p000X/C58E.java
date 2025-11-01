package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.58E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58E {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C58E[] A01;
    public static final C58E A02;
    public static final C58E A03;
    public static final C58E A04;
    public final String value;

    static {
        C58E c58e = new C58E("FXAccountItemHoldoutStatusNoData", 0, ConstantsKt.CAMERA_ID_FRONT);
        A03 = c58e;
        C58E c58e2 = new C58E("FXAccountItemHoldoutStatusNotInHoldout", 1, ConstantsKt.CAMERA_ID_BACK);
        A04 = c58e2;
        C58E c58e3 = new C58E("FXAccountItemHoldoutStatusInHoldout", 2, "2");
        A02 = c58e3;
        C58E[] c58eArr = {c58e, c58e2, c58e3};
        A01 = c58eArr;
        A00 = AbstractC269016z.A00(c58eArr);
    }

    public C58E(String str, int i, String str2) {
        this.value = str2;
    }

    public static C58E valueOf(String str) {
        return (C58E) Enum.valueOf(C58E.class, str);
    }

    public static C58E[] values() {
        return (C58E[]) A01.clone();
    }
}

package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Jme */
/* loaded from: classes8.dex */
public final class C41733Jme {
    public static final ImmutableList A01 = ImmutableList.m416of((Object) "BASIC", (Object) "MASK", (Object) "MONTAGE_STICKER", (Object) "TIMESTAMP", (Object) "USER_PROMPT", (Object) "ART_CATEGORY");
    public static final ImmutableList A00 = ImmutableList.m415of((Object) "BASIC", (Object) "MASK", (Object) "MONTAGE_STICKER", (Object) "TIMESTAMP", (Object) "USER_PROMPT");

    public C201629hV A00() {
        return AbstractC209839ye.A00(null, 0, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, false, false, false, false, false, false);
    }

    public C201629hV A01(String str, boolean z) {
        EnumC39767Iua enumC39767Iua = EnumC39767Iua.A02;
        ImmutableList immutableList = A01;
        return AbstractC209839ye.A01(enumC39767Iua, "MONTAGE", null, str, ConstantsKt.CAMERA_ID_FRONT, ImmutableList.m411of((Object) "CAMERA"), A00, immutableList, null, 0, false, z);
    }

    public C201629hV A02(List list) {
        return AbstractC209839ye.A00(EnumC39767Iua.A04, null, null, null, null, null, null, null, list, null, A00, A01, null, 0, 0, 0, 0, false, false, false, false, false, false);
    }
}

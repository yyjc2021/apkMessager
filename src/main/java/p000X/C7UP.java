package p000X;

import com.facebook.push.constants.PushProperty;

/* renamed from: X.7UP, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UP {
    public static final C5QH A00(PushProperty pushProperty) {
        int iOrdinal = pushProperty.A04.ordinal();
        return iOrdinal != 2 ? iOrdinal != 6 ? iOrdinal != 8 ? C5QH.PUSH : C5QH.FBNS_LITE : C5QH.FBNS : C5QH.C2DM;
    }
}

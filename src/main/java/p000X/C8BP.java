package p000X;

/* renamed from: X.8BP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8BP {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(C8BP c8bp, String[] strArr, String[] strArr2, boolean z) {
        boolean z2;
        if (strArr2.length == 0) {
            z2 = strArr.length == 0;
        }
        C06A c06aA01 = c8bp.A01(z);
        for (String str : strArr) {
            Boolean bool = (Boolean) c06aA01.get(str);
            if (bool != null && bool.booleanValue()) {
                z2 = true;
            }
        }
        for (String str2 : strArr2) {
            Boolean bool2 = (Boolean) c06aA01.get(str2);
            if (bool2 != null && bool2.booleanValue()) {
                z2 = true;
            }
        }
        return z2;
    }

    public final C06A A01(boolean z) {
        C06A c06a = new C06A(0);
        c06a.put("android.permission.RECORD_AUDIO", true);
        if (z) {
            c06a.put("android.permission.CAMERA", false);
        }
        return c06a;
    }
}

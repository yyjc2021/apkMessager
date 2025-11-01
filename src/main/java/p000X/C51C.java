package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;

/* renamed from: X.51C, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C51C {
    public static final C28051Cd A00;
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A00.A06("sessionless_gk/");
        A03 = c28051Cd;
        A02 = (C28051Cd) c28051Cd.A06("last_fetch_time_ms");
        A01 = (C28051Cd) c28051Cd.A06("last_fetch_keys_hash");
        A00 = (C28051Cd) c28051Cd.A06("values/");
        A04 = (C28051Cd) c28051Cd.A06(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
    }
}

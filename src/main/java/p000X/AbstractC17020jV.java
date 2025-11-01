package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.0jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17020jV {
    public static final C11160Td A00() {
        C0UJ c0uj = (C0UJ) C273318u.A06(null, 295);
        C0U0 c0u0 = (C0U0) C273318u.A06(null, 276);
        C0TZ c0tz = (C0TZ) C273318u.A06(null, 296);
        C11160Td c11160Td = new C11160Td();
        c11160Td.A02 = c0uj;
        c11160Td.A00 = c0u0;
        c11160Td.A01 = c0tz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c11160Td;
    }
}

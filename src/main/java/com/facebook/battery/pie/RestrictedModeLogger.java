package com.facebook.battery.pie;

import p000X.AbstractC28041Cc;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C28061Ce;

/* loaded from: classes4.dex */
public final class RestrictedModeLogger {
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public final C0M4 A03 = C271818c.A00(49677);
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C0M4 A00 = C271818c.A00(65933);
    public final C0M4 A02 = C271818c.A00(16518);

    static {
        C28061Ce c28061CeA06 = AbstractC28041Cc.A08.A06("battery");
        A06 = c28061CeA06;
        A05 = c28061CeA06.A06("restricted_mode");
        A04 = c28061CeA06.A06("restricted_app_version");
    }
}

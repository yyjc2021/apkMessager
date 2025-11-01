package com.facebook.config.background.impl;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AnonymousClass501;
import p000X.C0RG;
import p000X.C106094yj;
import p000X.C106134yn;
import p000X.C1CO;
import p000X.C44825L7h;
import p000X.C53582a8;
import p000X.EnumC106204yu;
import p000X.EnumC106214yv;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC93454Zf;

/* loaded from: classes4.dex */
public final class ConfigurationConditionalWorkerInfo implements InterfaceC93454Zf {
    public final InterfaceC12750aj A01 = new C44825L7h(this, 1);
    public final AtomicInteger A00 = new AtomicInteger(1);

    @NeverInline
    public ConfigurationConditionalWorkerInfo() {
    }

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        return this.A01;
    }

    @Override // p000X.InterfaceC93454Zf
    public long AuI(FbUserSession fbUserSession) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(2342153349929107722L)) {
            return Math.min(mobileConfigUnsafeContext.AxI(36591815691993248L), this.A00.get() * 7200000);
        }
        return 7200000L;
    }

    @Override // p000X.InterfaceC93454Zf
    public C53582a8 B7b() {
        return null;
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        c106094yj.A01.A00 = C0RG.A00;
        return c106094yj.A01();
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        return AnonymousClass501.INTERVAL;
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        return true;
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return "ConfigurationConditionalWorkerInfo";
    }
}

package com.facebook.fresco.animation.factory;

import android.graphics.Rect;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import p000X.AbstractC33501c9;
import p000X.C24750yX;
import p000X.C46K;
import p000X.C4HZ;
import p000X.C4Jy;
import p000X.C4KU;
import p000X.C54D;
import p000X.C54E;
import p000X.C54G;
import p000X.C54I;
import p000X.C54J;
import p000X.C54L;
import p000X.C63492u8;
import p000X.InterfaceC163537kc;
import p000X.InterfaceC88984Cy;
import p000X.InterfaceC90384Js;
import p000X.InterfaceC90694Lb;

/* loaded from: classes4.dex */
public final class AnimatedFactoryV2Impl implements C46K {
    public int A00;
    public int A01;
    public C4Jy A02;
    public InterfaceC90694Lb A03;
    public C54L A04;
    public InterfaceC163537kc A05;
    public final C4KU A06;
    public final InterfaceC88984Cy A07;
    public final C4HZ A08;
    public final boolean A09;
    public final boolean A0A;

    public AnimatedFactoryV2Impl(C4KU c4ku, C4HZ c4hz, InterfaceC88984Cy interfaceC88984Cy, boolean z, boolean z2, int i, int i2, C4Jy c4Jy) {
        C24750yX.A0G(c4ku, 1);
        C24750yX.A0G(c4hz, 2);
        C24750yX.A0G(interfaceC88984Cy, 3);
        this.A06 = c4ku;
        this.A08 = c4hz;
        this.A07 = interfaceC88984Cy;
        this.A09 = z;
        this.A0A = z2;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = c4Jy;
    }

    @Override // p000X.C46K
    public InterfaceC163537kc AZ6() {
        InterfaceC163537kc interfaceC163537kc = this.A05;
        if (interfaceC163537kc != null) {
            return interfaceC163537kc;
        }
        C54D c54d = C54D.A00;
        ExecutorService c54e = this.A02;
        if (c54e == null) {
            c54e = new C54E("SerialExecutor", new LinkedBlockingQueue(), this.A08.AVE());
        }
        C54G c54g = C54G.A00;
        InterfaceC90384Js interfaceC90384Js = AbstractC33501c9.A00;
        InterfaceC90694Lb interfaceC90694Lb = this.A03;
        if (interfaceC90694Lb == null) {
            interfaceC90694Lb = new InterfaceC90694Lb() { // from class: X.54H
                @Override // p000X.InterfaceC90694Lb
                public AnonymousClass667 AWY(Rect rect, C110695Gz c110695Gz) {
                    AnimatedFactoryV2Impl animatedFactoryV2Impl = this.A00;
                    C54L c54l = animatedFactoryV2Impl.A04;
                    if (c54l == null) {
                        c54l = new C54L();
                        animatedFactoryV2Impl.A04 = c54l;
                    }
                    return new AnonymousClass667(rect, c110695Gz, c54l, animatedFactoryV2Impl.A09);
                }
            };
            this.A03 = interfaceC90694Lb;
        }
        C54I c54iA00 = C54I.A00();
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        C54J c54j = new C54J(c54d, c54g, interfaceC90384Js, new C63492u8(Boolean.valueOf(this.A0A), 1), new C63492u8(Boolean.valueOf(this.A09), 1), new C63492u8(Integer.valueOf(this.A00), 1), new C63492u8(Integer.valueOf(this.A01), 1), realtimeSinceBootClock, interfaceC90694Lb, this.A06, this.A07, null, c54e, c54iA00);
        this.A05 = c54j;
        return c54j;
    }
}

package p000X;

import android.content.Context;

/* renamed from: X.1Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32101Ya {
    public final Context A00;
    public final InterfaceC12540aG A01;
    public final C4JT A02;
    public final C4DV A03;
    public final InterfaceC12750aj A04;
    public final InterfaceC12750aj A05;
    public final InterfaceC12750aj A06;
    public final InterfaceC12750aj A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;

    public C32101Ya(C61642qt c61642qt) {
        InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) c61642qt.A02;
        if (interfaceC12750aj == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        InterfaceC12750aj interfaceC12750aj2 = (InterfaceC12750aj) c61642qt.A05;
        if (interfaceC12750aj2 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        InterfaceC12750aj interfaceC12750aj3 = (InterfaceC12750aj) c61642qt.A07;
        if (interfaceC12750aj3 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) c61642qt.A04;
        C4DV c4dv = (C4DV) c61642qt.A00;
        InterfaceC12750aj interfaceC12750aj4 = (InterfaceC12750aj) c61642qt.A06;
        Context context = (Context) c61642qt.A01;
        C4JT c4jt = (C4JT) c61642qt.A03;
        C24750yX.A0G(context, 7);
        this.A04 = interfaceC12750aj;
        this.A05 = interfaceC12750aj2;
        this.A07 = interfaceC12750aj3;
        this.A01 = interfaceC12540aG;
        this.A03 = c4dv;
        this.A06 = interfaceC12750aj4;
        this.A00 = context;
        this.A02 = c4jt;
        Integer num = C0RG.A00;
        this.A08 = AnonymousClass016.A00(num, new C61762r5(this, 0));
        this.A09 = AnonymousClass016.A00(num, new C61762r5(this, 1));
        this.A0A = AnonymousClass016.A00(num, new C61762r5(this, 2));
    }
}

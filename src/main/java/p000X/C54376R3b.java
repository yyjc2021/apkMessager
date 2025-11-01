package p000X;

import com.facebook.common.callercontext.CallerContextable;

/* renamed from: X.R3b, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54376R3b implements CallerContextable {
    public static final String __redex_internal_original_name = "ForegroundLocationFrameworkSignalReader";
    public long A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C1Ae A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C51718Oyn A0E;

    public final void A00() {
        C51718Oyn c51718Oyn = this.A0E;
        if (c51718Oyn != null && !c51718Oyn.isCancelled() && !c51718Oyn.isDone()) {
            c51718Oyn.cancel(false);
            C54046Qn1 c54046Qn1 = (C54046Qn1) C273418w.A0D(this.A05);
            c54046Qn1.A08 = Long.MIN_VALUE;
            c54046Qn1.A07 = Long.MIN_VALUE;
        }
        ((MYM) C273418w.A0D(this.A09)).A00();
        ((Qml) this.A03.get()).A07(true);
    }
}

package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.806, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass806 extends L8G {
    public final C273418w A00;
    public final C273418w A01;
    public final C1Ae A02;

    public AnonymousClass806(C1Ae c1Ae) {
        super(new C187288rW(8), new C187288rW(9), new C187288rW(10));
        this.A02 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 67050);
        this.A01 = C273318u.A03(interfaceC76673fl, 16430);
    }

    @NeverInline
    public final void A0B(final InterfaceC22144AgU interfaceC22144AgU) {
        ((Executor) this.A01.A00.get()).execute(new Runnable() { // from class: X.808
            public static final String __redex_internal_original_name = "SoundUtil$playSound$1";

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass806 anonymousClass806 = this;
                if (((AnonymousClass809) anonymousClass806.A00.A00.get()).A00()) {
                    InterfaceC22144AgU interfaceC22144AgU2 = interfaceC22144AgU;
                    anonymousClass806.A07(interfaceC22144AgU2.BEn(), interfaceC22144AgU2.BOO());
                }
            }
        });
    }
}

package p000X;

import android.os.Handler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187498rt extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f505$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187498rt(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, boolean z, boolean z2, boolean z3) {
        super(0);
        this.f505$t = i;
        this.A01 = obj;
        this.A04 = obj2;
        this.A00 = obj3;
        this.A02 = obj4;
        this.A05 = obj5;
        this.A06 = z;
        this.A03 = obj6;
        this.A08 = z2;
        this.A07 = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Handler handlerA09;
        Runnable arc;
        switch (this.f505$t) {
            case 0:
                if (this.A08 && !AbstractC165627oS.A1Y((C2JG) this.A02)) {
                    handlerA09 = AnonymousClass001.A09();
                    arc = new ARB((C2H4) this.A04, (C57162hE) this.A03);
                } else {
                    if (!this.A07 || AbstractC165627oS.A1Y((C2JG) this.A01)) {
                        if (this.A06) {
                            ((C46143Lrx) this.A05).A0B.invoke();
                        }
                        return C0Es.A00;
                    }
                    handlerA09 = AnonymousClass001.A09();
                    arc = new ARC((C2H4) this.A04, (C57162hE) this.A00);
                }
                handlerA09.post(arc);
                return C0Es.A00;
            case 1:
                if (this.A07) {
                    return new C21427AMh(AnonymousClass709.A02);
                }
                C140626hx c140626hx = (C140626hx) this.A05;
                C0K4 c0k4 = (C0K4) this.A00;
                C0K4 c0k42 = (C0K4) this.A01;
                boolean z = this.A08;
                boolean z2 = this.A06;
                C29W c29w = (C29W) this.A03;
                AbstractC187958sr abstractC187958sr = (AbstractC187958sr) this.A04;
                InterfaceC875945w interfaceC875945w = (InterfaceC875945w) this.A02;
                AbstractC93764aE.A13(c140626hx, c0k4, c0k42);
                C24750yX.A0G(c29w, 5);
                return new C166057pI(c29w, (InterfaceC22270Aiq) c0k4.getValue(), (InterfaceC22036AeY) c0k42.getValue(), interfaceC875945w, c140626hx.Af7(), abstractC187958sr, z, z2);
            case 2:
                MigColorScheme migColorScheme = (MigColorScheme) this.A01;
                C140626hx c140626hx2 = (C140626hx) this.A04;
                InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx2.Ar1();
                C0K4 c0k43 = (C0K4) this.A00;
                InterfaceC22258Aie interfaceC22258Aie = c0k43 != null ? (InterfaceC22258Aie) c0k43.getValue() : null;
                ThreadKey threadKeyBIw = c140626hx2.BIw();
                C137926d9 c137926d9 = new C137926d9(threadKeyBIw.A15());
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx2.Af7();
                InterfaceC875945w interfaceC875945wAmx = c140626hx2.Amx();
                C4H5 c4h5Adn = c140626hx2.Adn();
                C0K4 c0k4AzG = c140626hx2.AzG();
                return new C8t8(threadKeyBIw, migColorScheme, interfaceC22258Aie, (GBm) AbstractC165607oQ.A14(this.A05), c137926d9, c4h5Adn, interfaceC875945wAmx, (C207499t2) this.A03, c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, (AnonymousClass713) AbstractC165607oQ.A14(this.A02), interfaceC22348Ak9Af7, interfaceC90084IgAr1, this.A06, this.A08, this.A07);
            default:
                return C186848qi.A02(AnonymousClass709.A04, C149366xb.A00, new C187498rt(this.A01, this.A04, this.A00, this.A02, this.A05, this.A03, 2, this.A06, this.A08, this.A07));
        }
    }
}

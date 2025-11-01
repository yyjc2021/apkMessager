package p000X;

import android.text.InputFilter;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BZt */
/* loaded from: classes6.dex */
public final class C24072BZt extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25503Bxf A01;
    public BitSet A02;
    public String[] A03;

    public static C25503Bxf A06(C24072BZt c24072BZt) {
        C25503Bxf c25503BxfA2N = c24072BZt.A2N();
        C24750yX.A0C(c25503BxfA2N);
        return c25503BxfA2N;
    }

    public static void A07(C24072BZt c24072BZt, C49D c49d, int i) {
        c24072BZt.A2T(AbstractC480029j.A08(c49d, i));
    }

    public static void A08(C24072BZt c24072BZt, Function1 function1) {
        c24072BZt.A2R(new C49332Fj(function1));
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25503Bxf A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C25503Bxf c25503Bxf = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25503Bxf.A0C;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25503Bxf, -33316469);
        }
        C25503Bxf c25503Bxf2 = this.A01;
        c25503Bxf2.A0C = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c25503Bxf2.A0E;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c25503Bxf2, -1805052673);
        }
        C25503Bxf c25503Bxf3 = this.A01;
        c25503Bxf3.A0E = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c25503Bxf3.A0D;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c25503Bxf3, 485775545);
        }
        this.A01.A0D = c52052SjNewEventTrigger3;
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A0N = AbstractC22352AkD.A0p(this, i);
        this.A02.set(1);
    }

    public void A2Q(InputFilter inputFilter) {
        C25503Bxf c25503Bxf = this.A01;
        List listA0t = c25503Bxf.A0P;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c25503Bxf.A0P = listA0t;
        }
        listA0t.add(inputFilter);
    }

    public void A2R(C89744Gn c89744Gn) {
        this.A01.A0B = c89744Gn;
    }

    public void A2S(MigColorScheme migColorScheme) {
        this.A01.A0K = migColorScheme;
        this.A02.set(0);
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A0N = charSequence;
        this.A02.set(1);
    }
}

package p000X;

import android.text.InputFilter;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BZu */
/* loaded from: classes6.dex */
public final class C24073BZu extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25502Bxe A01;
    public BitSet A02;
    public String[] A03;

    public static C24073BZu A06(FbUserSession fbUserSession, C41681s6 c41681s6) {
        C24073BZu c24073BZuA05 = C25502Bxe.A05(c41681s6);
        c24073BZuA05.A2U(fbUserSession);
        return c24073BZuA05;
    }

    public static void A07(C2H4 c2h4, C24073BZu c24073BZu) {
        C25502Bxe c25502BxeA2N = c24073BZu.A2N();
        C24750yX.A0C(c25502BxeA2N);
        c2h4.A00(c25502BxeA2N);
    }

    public static void A08(C24073BZu c24073BZu) {
        c24073BZu.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24073BZu.A2W(EnumC25925CJx.A02);
        c24073BZu.A2b(true);
    }

    public static void A09(C24073BZu c24073BZu, int i) {
        c24073BZu.A2P(i);
        c24073BZu.A2S(new InputFilter.LengthFilter(i));
    }

    public static void A0A(C24073BZu c24073BZu, C49D c49d, int i) {
        c24073BZu.A2Z(AbstractC480029j.A08(c49d, i));
        c24073BZu.A2B(AbstractC480029j.A08(c49d, i));
    }

    public static void A0B(C24073BZu c24073BZu, Function1 function1) {
        c24073BZu.A2V(new C49332Fj(function1));
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25502Bxe A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C25502Bxe c25502Bxe = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25502Bxe.A0D;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25502Bxe, -727841488);
        }
        C25502Bxe c25502Bxe2 = this.A01;
        c25502Bxe2.A0D = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c25502Bxe2.A0F;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c25502Bxe2, 1795389604);
        }
        C25502Bxe c25502Bxe3 = this.A01;
        c25502Bxe3.A0F = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c25502Bxe3.A0E;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c25502Bxe3, 1609528372);
        }
        this.A01.A0E = c52052SjNewEventTrigger3;
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A03 = i;
    }

    public void A2Q(int i) {
        this.A01.A04 = i;
    }

    public void A2R(int i) {
        this.A01.A05 = i;
    }

    public void A2S(InputFilter inputFilter) {
        C25502Bxe c25502Bxe = this.A01;
        List listA0t = c25502Bxe.A0N;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c25502Bxe.A0N = listA0t;
        }
        listA0t.add(inputFilter);
    }

    public void A2T(TextWatcher textWatcher) {
        if (textWatcher != null) {
            C25502Bxe c25502Bxe = this.A01;
            List listA0t = c25502Bxe.A0O;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c25502Bxe.A0O = listA0t;
            }
            listA0t.add(textWatcher);
        }
    }

    public void A2U(FbUserSession fbUserSession) {
        this.A01.A06 = fbUserSession;
        this.A02.set(1);
    }

    public void A2V(C89744Gn c89744Gn) {
        this.A01.A0C = c89744Gn;
    }

    public void A2W(EnumC25925CJx enumC25925CJx) {
        this.A01.A0H = enumC25925CJx;
    }

    public void A2X(MigColorScheme migColorScheme) {
        this.A01.A0J = migColorScheme;
        this.A02.set(0);
    }

    public void A2Y(CharSequence charSequence) {
        this.A01.A0L = charSequence;
    }

    public void A2Z(CharSequence charSequence) {
        this.A01.A0M = charSequence;
        this.A02.set(2);
    }

    public void A2a(List list) {
        if (list != null) {
            C25502Bxe c25502Bxe = this.A01;
            if (c25502Bxe.A0N.isEmpty()) {
                c25502Bxe.A0N = list;
            } else {
                c25502Bxe.A0N.addAll(list);
            }
        }
    }

    public void A2b(boolean z) {
        this.A01.A0Q = z;
    }
}

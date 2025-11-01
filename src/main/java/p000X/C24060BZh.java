package p000X;

import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.BZh */
/* loaded from: classes6.dex */
public final class C24060BZh extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25508Bxk A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2L(CharSequence charSequence) {
        this.A01.A0Q = charSequence;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25508Bxk A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C25508Bxk c25508Bxk = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25508Bxk.A0H;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25508Bxk, -1340733004);
        }
        C25508Bxk c25508Bxk2 = this.A01;
        c25508Bxk2.A0H = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c25508Bxk2.A0K;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c25508Bxk2, 1182498088);
        }
        C25508Bxk c25508Bxk3 = this.A01;
        c25508Bxk3.A0K = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c25508Bxk3.A0I;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c25508Bxk3, -1541823952);
        }
        C25508Bxk c25508Bxk4 = this.A01;
        c25508Bxk4.A0I = c52052SjNewEventTrigger3;
        C52052Sj c52052SjNewEventTrigger4 = c25508Bxk4.A0G;
        if (c52052SjNewEventTrigger4 == null) {
            c52052SjNewEventTrigger4 = C1GB.newEventTrigger(this.A00, c25508Bxk4, 334167924);
        }
        C25508Bxk c25508Bxk5 = this.A01;
        c25508Bxk5.A0G = c52052SjNewEventTrigger4;
        C52052Sj c52052SjNewEventTrigger5 = c25508Bxk5.A0J;
        if (c52052SjNewEventTrigger5 == null) {
            c52052SjNewEventTrigger5 = C1GB.newEventTrigger(this.A00, c25508Bxk5, 1207150415);
        }
        this.A01.A0J = c52052SjNewEventTrigger5;
        A0D();
        return this.A01;
    }

    public void A2P(TextWatcher textWatcher) {
        C25508Bxk c25508Bxk = this.A01;
        List listA0t = c25508Bxk.A0V;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c25508Bxk.A0V = listA0t;
        }
        listA0t.add(textWatcher);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A07 = fbUserSession;
        this.A02.set(1);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A0P = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(List list) {
        if (list != null) {
            C25508Bxk c25508Bxk = this.A01;
            if (c25508Bxk.A0U.isEmpty()) {
                c25508Bxk.A0U = list;
            } else {
                c25508Bxk.A0U.addAll(list);
            }
        }
    }

    public void A2T(List list) {
        if (list != null) {
            C25508Bxk c25508Bxk = this.A01;
            if (c25508Bxk.A0V.isEmpty()) {
                c25508Bxk.A0V = list;
            } else {
                c25508Bxk.A0V.addAll(list);
            }
        }
    }
}

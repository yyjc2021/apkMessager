package p000X;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.magicwords.composer.events.MagicWordsTextChangedEvent;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;

/* renamed from: X.71t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1512171t implements TextWatcher {
    public Map A00;
    public List A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final C140356hT A04 = new C140356hT();
    public final C1512571x A05;
    public final C137236bs A06;
    public final C1512471w A07;
    public final InterfaceC22271Air A08;

    /* JADX WARN: Type inference failed for: r1v1, types: [X.71w, X.7lO] */
    public C1512171t(ThreadKey threadKey, C137236bs c137236bs) {
        this.A06 = c137236bs;
        this.A03 = threadKey;
        this.A02 = C273318u.A01(c137236bs.A00, 65552);
        InterfaceC22271Air interfaceC22271Air = C1512271u.A00;
        this.A08 = interfaceC22271Air;
        ?? r1 = new InterfaceC163987lO() { // from class: X.71w
            @Override // p000X.InterfaceC163987lO
            public /* bridge */ /* synthetic */ Object Axg(int i, int i2, Object obj) {
                C186438pz c186438pz = (C186438pz) obj;
                C24750yX.A0G(c186438pz, 2);
                return new C7JL(i2, i, c186438pz.A00);
            }

            @Override // p000X.InterfaceC163987lO
            public /* bridge */ /* synthetic */ Object Axh(ImmutableList immutableList) {
                return immutableList;
            }
        };
        this.A07 = r1;
        this.A05 = new C1512571x(r1, interfaceC22271Air);
        this.A01 = C17700kr.A00;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        C02M.A05("MagicWordsTextWatcher.afterTextChanged", -1213557623);
        try {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            C1512571x c1512571x = this.A05;
            ThreadKey threadKey = this.A03;
            C140356hT c140356hT = this.A04;
            c1512571x.A03(editable, fbUserSessionA06, threadKey, c140356hT);
            List list = (List) c140356hT.A01.get(threadKey);
            if (list == null) {
                list = C17700kr.A00;
            }
            if (!C24750yX.areEqual(this.A01, list)) {
                AbstractC167517se.A02(this.A06, new MagicWordsTextChangedEvent(list));
                this.A01 = list;
            }
            C02M.A00(-1759326353);
        } catch (Throwable th) {
            C02M.A00(-1864735513);
            throw th;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        this.A05.A05(this.A03, this.A04, charSequence, this.A00);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        FbUserSession fbUserSession = C19p.A07;
        this.A05.A04(C1BN.A06((InterfaceC90234Iy) this.A02.A00.get()), charSequence, i, i2, i3);
    }
}

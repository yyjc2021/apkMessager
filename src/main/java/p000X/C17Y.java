package p000X;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.17Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C17Y implements C0VE {

    /* renamed from: $t */
    public final int f38$t;
    public final Object A00;

    private void A00(C0TK c0tk) {
        C24750yX.A0G(c0tk, 0);
        Collections.unmodifiableSet(c0tk.A00).size();
        Collections.unmodifiableSet(c0tk.A02).size();
        ((AbstractC62992t9) this.A00).set(AnonymousClass001.A0K());
    }

    public C17Y(Object obj, int i) {
        this.f38$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0VE
    public void onFailure(Throwable th) {
        if (this.f38$t == 0) {
            ((C11230Tl) this.A00).A01.onFailure(th);
        } else {
            C24750yX.A0G(th, 0);
            ((AbstractC62992t9) this.A00).setException(th);
        }
    }

    @Override // p000X.C0VE
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.f38$t != 0) {
            A00((C0TK) obj);
            return;
        }
        Set<C11310Tu> set = (Set) obj;
        HashSet hashSet = new HashSet(set.size());
        try {
            for (C11310Tu c11310Tu : set) {
                hashSet.add(c11310Tu.A00);
                ((C11230Tl) this.A00).A02.A02.D0T(c11310Tu);
            }
            C11230Tl c11230Tl = (C11230Tl) this.A00;
            C11160Td c11160Td = c11230Tl.A02;
            C0UJ c0uj = c11160Td.A02;
            c0uj.D0Y(System.currentTimeMillis());
            Set setBdn = c0uj.Bdn();
            Set set2 = c11230Tl.A04;
            C0TK c0tk = new C0TK();
            c0tk.A02 = set2;
            c0tk.A00 = hashSet;
            c0tk.A01 = setBdn;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c11160Td.A01.Bg0(c0tk, System.currentTimeMillis() - c11230Tl.A00);
            c11230Tl.A01.onSuccess(c0tk);
        } catch (IOException e) {
            ((C11230Tl) this.A00).A01.onFailure(e);
        }
    }
}

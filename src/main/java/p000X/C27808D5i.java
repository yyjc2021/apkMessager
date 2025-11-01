package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.D5i, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27808D5i {
    public E89 A00;
    public Object A01;
    public final List A02 = AnonymousClass001.A0t();

    public static void A00(C27808D5i c27808D5i, Object obj, int i) {
        c27808D5i.A00 = new DQG(obj, i);
    }

    public final C26116CSn A01() {
        E89 e89 = this.A00;
        if (e89 == null) {
            throw AnonymousClass001.A0R("Must provide optionSelectedListener argument");
        }
        List<C27312CsS> list = this.A02;
        for (C27312CsS c27312CsS : list) {
            c27312CsS.A03 = Objects.equal(this.A01, c27312CsS.A02);
        }
        ImmutableList immutableListA0d = C18N.A0d(list);
        C26116CSn c26116CSn = new C26116CSn();
        c26116CSn.A01 = immutableListA0d;
        c26116CSn.A00 = e89;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26116CSn;
    }

    public final void A02(C27312CsS c27312CsS) {
        if (c27312CsS.A02 == null) {
            throw AnonymousClass001.A0P("Tag for radio button group option cannot be null");
        }
        this.A02.add(c27312CsS);
    }

    public final void A03(E89 e89) {
        C24750yX.A0G(e89, 0);
        this.A00 = e89;
    }

    public final void A04(CharSequence charSequence, CharSequence charSequence2, Object obj) {
        A02(C27312CsS.A00(charSequence, charSequence2, obj, true));
    }

    public final void A05(CharSequence charSequence, CharSequence charSequence2, Object obj, boolean z) {
        A02(C27312CsS.A00(charSequence, charSequence2, obj, z));
    }

    public final void A06(CharSequence charSequence, Object obj) {
        A02(C27312CsS.A00(charSequence, "", obj, C24750yX.A0V(charSequence, obj)));
    }
}

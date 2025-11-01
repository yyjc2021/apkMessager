package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Euy */
/* loaded from: classes7.dex */
public final class C31881Euy extends AbstractC88894Cm {
    public C41681s6 A00;
    public C32014Exa A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C32014Exa A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A00 = super.A02.A01(f);
    }

    public void A2Q(float f) {
        this.A01.A01 = super.A02.A01(f);
    }

    public void A2R(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(0);
    }

    public void A2S(ImmutableList immutableList) {
        if (immutableList != null) {
            C32014Exa c32014Exa = this.A01;
            List listA0t = c32014Exa.A05;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c32014Exa.A05 = listA0t;
            }
            listA0t.add(immutableList);
        }
    }
}

package p000X;

import android.view.View;
import android.view.ViewStub;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EzP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32125EzP extends C52082Sn {
    public F0B A00;
    public F0B A01;
    public boolean A02;

    @Override // p000X.C52082Sn
    public void A06(AnonymousClass476 anonymousClass476) {
        boolean zA1Z;
        F0B f0b;
        ImmutableList immutableListBuild;
        C24750yX.A0G(anonymousClass476, 0);
        super.A06(anonymousClass476);
        int iAUJ = anonymousClass476.AUJ();
        if (this.A01 != null) {
            int iAUO = anonymousClass476.AUO();
            if (iAUJ != -1 && iAUO != -1 && (f0b = this.A01) != null && f0b.A0F == null && iAUJ == 0 && iAUO > 0) {
                C32841Fd8 c32841Fd8 = f0b.A0D;
                if (c32841Fd8 != null) {
                    c32841Fd8.A00();
                }
                if (iAUO < f0b.A0I.size()) {
                    View view = f0b.A00;
                    if (view == null) {
                        C24750yX.A0O("rootView");
                        throw C0RU.createAndThrow();
                    }
                    ViewStub viewStub = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b0a67);
                    f0b.A0F = viewStub != null ? C43961wV.A00(viewStub) : null;
                    C273418w.A0G(f0b.A0U);
                    if (C0DB.A00(C50272Jh.A02)) {
                        immutableListBuild = C50272Jh.A02;
                    } else {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        char c = 'A';
                        do {
                            builderA0x.add((Object) Character.toString(c));
                            c = (char) (c + 1);
                        } while (c <= 'Z');
                        if (!AbstractC29281Ij.A0A("#")) {
                            builderA0x.add((Object) "#");
                        }
                        immutableListBuild = builderA0x.build();
                        C50272Jh.A02 = immutableListBuild;
                    }
                    f0b.A0N = immutableListBuild;
                    f0b.A0B = new C34116G7o(f0b);
                    F0B.A01(f0b);
                } else {
                    f0b.A0b.A01 = null;
                }
            }
        }
        F0B f0b2 = this.A00;
        if (f0b2 == null || (zA1Z = ECH.A1Z(iAUJ)) == this.A02) {
            return;
        }
        this.A02 = zA1Z;
        InterfaceC36282HMi interfaceC36282HMi = f0b2.A09;
        if (interfaceC36282HMi != null) {
            interfaceC36282HMi.CS4();
        }
    }
}

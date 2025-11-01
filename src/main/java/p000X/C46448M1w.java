package p000X;

import android.view.View;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.M1w */
/* loaded from: classes9.dex */
public final class C46448M1w extends C46449M1x {
    public static final InterfaceC50541OXp A01 = new C49824O0c(2);
    public final LithoView A00;

    public C46448M1w(LithoView lithoView, NMM nmm) {
        super(lithoView, nmm);
        this.A00 = lithoView;
    }

    @Override // p000X.NMM
    public boolean A0m() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View] */
    @Override // p000X.C46449M1x, p000X.SMV, p000X.NMM
    public List A0q() {
        ArrayList arrayListA0v = AnonymousClass001.A0v(super.A0q());
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = 0;
        while (true) {
            LithoView lithoView = this.A00;
            C24750yX.A0G(lithoView, 0);
            if (i >= lithoView.A0R()) {
                return arrayListA0v;
            }
            Object obj = lithoView.A0S(i).A04;
            C68653Ch c68653Ch = C49912Hs.A00(lithoView.A0S(i).A01.A08).A05;
            if (c68653Ch != null) {
                hashSetA0x.add(c68653Ch);
                LithoView lithoView2 = lithoView;
                if (obj instanceof View) {
                    lithoView2 = (View) obj;
                }
                C46878MUc c46878MUc = new C46878MUc();
                c46878MUc.A02 = obj;
                c46878MUc.A00 = lithoView2;
                c46878MUc.A01 = c68653Ch;
                c46878MUc.A03 = hashSetA0x;
                c46878MUc.A04 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0v.add(c46878MUc);
            }
            i++;
        }
    }
}

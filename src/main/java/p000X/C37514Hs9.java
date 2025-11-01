package p000X;

import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import java.util.List;

/* renamed from: X.Hs9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37514Hs9 extends C4K7 {
    public C40666JNi A00;
    public List A01 = AnonymousClass001.A0t();

    public C37514Hs9() {
        for (EnumC39924Ix7 enumC39924Ix7 : EnumC39924Ix7.values()) {
            this.A01.add(enumC39924Ix7);
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C37601Hta c37601Hta = (C37601Hta) c44c;
        EnumC39924Ix7 enumC39924Ix7 = (EnumC39924Ix7) this.A01.get(i);
        BetterTextView betterTextView = c37601Hta.A01;
        AbstractC36436HSr.A0z(c37601Hta.A00, betterTextView, enumC39924Ix7.optionStringId);
        K0A.A02(betterTextView, enumC39924Ix7, c37601Hta, 45);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        return new C37601Hta(ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e006e), this);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A01.size();
    }
}

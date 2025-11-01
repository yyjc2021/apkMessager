package p000X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.IjN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39217IjN extends CustomLinearLayout {
    public LayoutInflater A00;
    public C02P A01;
    public C0M4 A02;
    public C0M4 A03;
    public JEU A04;
    public InterfaceC44106KrC A05;
    public C40765JRk A06;
    public C40452JEv A07;

    public static BetterTextView A00(C39217IjN c39217IjN, String str) {
        BetterTextView betterTextView = (BetterTextView) ECF.A0C(c39217IjN.A00, c39217IjN, C01932._name_removed__res_0x7f1e0653);
        betterTextView.setText(str);
        c39217IjN.addView(betterTextView);
        return betterTextView;
    }

    public static void A01(C39217IjN c39217IjN) {
        c39217IjN.A00.inflate(C01932._name_removed__res_0x7f1e00b6, (ViewGroup) c39217IjN, true);
    }
}

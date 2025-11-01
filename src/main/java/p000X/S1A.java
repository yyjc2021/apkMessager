package p000X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes11.dex */
public final class S1A extends AbstractC56627SMd implements U88 {
    public static EnumC56733STq A04;
    public static final ImmutableMap A05;
    public static final ImmutableMap A06;
    public int A00;
    public C0M4 A01;
    public final TextView A02;
    public final ImageView A03;

    static {
        EnumC56733STq enumC56733STq = EnumC56733STq.MONTAGE;
        A04 = enumC56733STq;
        EnumC34141dR enumC34141dR = EnumC34141dR.A2m;
        EnumC56733STq enumC56733STq2 = EnumC56733STq.FB_ENTRY;
        A05 = ImmutableMap.m425of((Object) enumC56733STq, (Object) enumC34141dR, (Object) enumC56733STq2, (Object) EnumC34141dR.A0A);
        A06 = ImmutableMap.m425of((Object) enumC56733STq, (Object) 2132019990, (Object) enumC56733STq2, (Object) 2132019989);
    }

    public S1A(Context context, EnumC56733STq enumC56733STq) {
        super(context);
        this.A00 = 0;
        setChildrenDrawingOrderEnabled(true);
        A04 = enumC56733STq;
        A0T(C01932._name_removed__res_0x7f1e0112);
        this.A01 = C271918d.A00(114842);
        this.A03 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0438);
        this.A02 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b01ef);
        A00(this);
    }

    public static void A00(S1A s1a) {
        AbstractC93764aE.A0i();
        ImageView imageView = s1a.A03;
        GAV gav = (GAV) AbstractC272018e.A07(s1a.getContext(), 101183);
        ImmutableMap immutableMap = A05;
        EnumC56733STq enumC56733STq = A04;
        EnumC34141dR enumC34141dR = EnumC34141dR.A2m;
        EnumC34141dR enumC34141dR2 = (EnumC34141dR) immutableMap.getOrDefault(enumC56733STq, enumC34141dR);
        if (enumC34141dR2 == null) {
            enumC34141dR2 = enumC34141dR;
        }
        imageView.setImageDrawable(gav.A00(enumC34141dR2));
    }

    public void A0X(int i) {
        this.A00 = i;
        S18 s18 = (S18) this.A01.get();
        TextView textView = this.A02;
        s18.A01(textView, this.A00);
        Context context = getContext();
        textView.setBackground(context.getDrawable(C01903.orca_chat_badge_blue));
        textView.setTextColor(context.getColor(android.R.color.white));
    }

    @Override // p000X.U88
    public void Cwl(boolean z) {
        this.A03.setSelected(z);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        return i2;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(552531081);
        super.onAttachedToWindow();
        C2KC.A01(this, C0RG.A01);
        setContentDescription(getContext().getString(AnonymousClass001.A01(A06.getOrDefault(A04, 2132019990))));
        C0DX.A0C(302947077, iA06);
    }
}

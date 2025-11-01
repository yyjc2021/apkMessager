package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GS9 {
    public long A00;
    public View.OnClickListener A01;
    public FND A02;
    public C32963Fg7 A03;
    public GCM A04;
    public GL2 A05;
    public GCZ A06;
    public GCN A07;
    public HPY A08;
    public CJ8 A09;
    public HeterogeneousMap A0A;
    public Boolean A0B;
    public CharSequence A0C;
    public CharSequence A0D;
    public CharSequence A0E;
    public Set A0F = AnonymousClass001.A0x();
    public boolean A0G;

    public static GS9 A00() {
        return new GS9();
    }

    public static void A01(Context context, GS9 gs9, int i) {
        gs9.A05(context.getString(i));
    }

    public static void A02(EnumC34141dR enumC34141dR, EnumC45781zm enumC45781zm, GS9 gs9) {
        gs9.A04 = new GCM(enumC34141dR, enumC45781zm);
    }

    public static void A03(GS9 gs9, Object obj) {
        gs9.A00 = obj.hashCode();
    }

    public GS9 A04(FND fnd) {
        this.A02 = fnd;
        return this;
    }

    public /* bridge */ /* synthetic */ void A05(CharSequence charSequence) {
        this.A0E = charSequence;
        ECF.A1Y(charSequence);
    }
}

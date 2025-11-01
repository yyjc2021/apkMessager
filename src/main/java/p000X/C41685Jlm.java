package p000X;

import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import java.util.List;

/* renamed from: X.Jlm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41685Jlm {
    public static final MontageBackgroundColor[] A04;
    public List A02;
    public final C273418w A03 = C18N.A0L();
    public int A00;
    public MontageBackgroundColor A01 = A04[this.A00];

    static {
        MontageBackgroundColor montageBackgroundColor = new MontageBackgroundColor();
        montageBackgroundColor.A01 = new int[]{-16726273, -16748289};
        montageBackgroundColor.A00 = 2132020161;
        MontageBackgroundColor montageBackgroundColor2 = new MontageBackgroundColor();
        montageBackgroundColor2.A01 = new int[]{-377780, -41823};
        montageBackgroundColor2.A00 = 2132020164;
        MontageBackgroundColor montageBackgroundColor3 = new MontageBackgroundColor();
        montageBackgroundColor3.A01 = new int[]{-9025793, -12582724};
        montageBackgroundColor3.A00 = 2132020163;
        MontageBackgroundColor montageBackgroundColor4 = new MontageBackgroundColor();
        montageBackgroundColor4.A01 = new int[]{-15616, -33239};
        montageBackgroundColor4.A00 = 2132020159;
        MontageBackgroundColor montageBackgroundColor5 = new MontageBackgroundColor();
        montageBackgroundColor5.A01 = new int[]{-15479021, -14627083};
        montageBackgroundColor5.A00 = 2132020160;
        MontageBackgroundColor montageBackgroundColor6 = new MontageBackgroundColor();
        montageBackgroundColor6.A01 = new int[]{-1669755, -21130};
        montageBackgroundColor6.A00 = 2132020162;
        A04 = new MontageBackgroundColor[]{montageBackgroundColor, montageBackgroundColor2, montageBackgroundColor3, montageBackgroundColor4, montageBackgroundColor5, montageBackgroundColor6};
    }

    public final void A00(List list, int i) {
        C24750yX.A0G(list, 0);
        this.A02 = list;
        int iA0P = AbstractC36435HSq.A0P(list, i);
        this.A00 = iA0P;
        this.A01 = C40784JSd.A00(list, iA0P);
    }
}

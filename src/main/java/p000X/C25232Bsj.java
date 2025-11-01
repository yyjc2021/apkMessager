package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bsj */
/* loaded from: classes6.dex */
public final class C25232Bsj extends C1H4 {
    public FbUserSession A00;
    public C26787CjY A01;
    public CJL A02;
    public E7M A03;
    public E6N A04;
    public EmojiGradientModel A05;
    public MigColorScheme A06;
    public InterfaceC78183kB A07;
    public ImmutableList A08;
    public String A09;
    public boolean A0A;

    private final C26T A05(InterfaceC881248q interfaceC881248q, InterfaceC78183kB interfaceC78183kB) {
        boolean zAEm = this.A03.AEm(CJL.A04, interfaceC78183kB);
        C53332Zj c53332ZjA05 = C53322Zi.A05(interfaceC881248q.AgU());
        c53332ZjA05.A2P(this.A00);
        c53332ZjA05.A2Q(AbstractC53282Ze.A00);
        c53332ZjA05.A2S(interfaceC78183kB);
        c53332ZjA05.A2R(this.A06);
        float f = this.A0A ? 70.0f : 95.0f;
        c53332ZjA05.A0p(f);
        c53332ZjA05.A0a(f);
        ArrayList arrayListA1E = AbstractC16250gj.A1E(c53332ZjA05.A2N());
        if (zAEm) {
            arrayListA1E.add(A08(interfaceC881248q));
        }
        return A07(interfaceC881248q, arrayListA1E);
    }

    private final C26T A06(InterfaceC881248q interfaceC881248q, ImmutableList immutableList, String str, boolean z) {
        ArrayList arrayListA1E = AbstractC16250gj.A1E(new C25043BpY(this.A00, null, this.A06, immutableList, str, this.A0A ? 70.0f : 95.0f, 0));
        if (z) {
            arrayListA1E.add(A08(interfaceC881248q));
        }
        return A07(interfaceC881248q, arrayListA1E);
    }

    public static final C26T A07(InterfaceC881248q interfaceC881248q, List list) {
        C29Y c29y = C29X.A02;
        long jA03 = AbstractC22363AkO.A03();
        C29X c29xA0S = AbstractC165637oT.A0S(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA03), 0, jA03), C0RG.A00, C28u.CENTER);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it);
        }
        return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0S);
    }

    private final C49302Fg A08(InterfaceC881248q interfaceC881248q) {
        Drawable drawableA09 = AbstractC22356AkH.A09(EnumC34131dQ.A2K, AbstractC93754aD.A0O(), this.A06);
        C49312Fh c49312FhA05 = C49302Fg.A05(interfaceC881248q.AgU(), 0);
        c49312FhA05.A27("crossIconViewTag");
        c49312FhA05.A2S(drawableA09);
        c49312FhA05.A0R();
        c49312FhA05.A0H();
        AbstractC165617oR.A1L(c49312FhA05, C29961E3c.A00(this, 32));
        c49312FhA05.A17(2132019870);
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iOrdinal = this.A02.ordinal();
        if (iOrdinal == 0) {
            String str = this.A09;
            if (str == null) {
                str = this.A05.emoji;
            }
            ImmutableList immutableList = this.A08;
            if (!C27816D5r.A01(immutableList)) {
                immutableList = this.A05.integerGradientColors;
            }
            return A06(c479229a, immutableList, str, this.A03.AEm(CJL.A03, this.A07));
        }
        if (iOrdinal == 1) {
            return A05(c479229a, this.A07);
        }
        if (iOrdinal != 2) {
            throw C18N.A16();
        }
        FbUserSession fbUserSession = this.A00;
        E6N e6n = this.A04;
        if (!(e6n instanceof EmojiGradientModel)) {
            if (e6n instanceof C28078DKx) {
                return A05(c479229a, AbstractC22356AkH.A0W(fbUserSession).A0Q(((C28078DKx) e6n).A00));
            }
            throw AnonymousClass001.A0L("Unsupported model");
        }
        if (((C22937Au9) C272118f.A01(82551)).A02()) {
            EmojiGradientModel emojiGradientModel = this.A05;
            return A06(c479229a, emojiGradientModel.integerGradientColors, emojiGradientModel.emoji, false);
        }
        C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
        c49312FhA05.A27("staticDefaultImageViewTag");
        c49312FhA05.A2R(C01892.groups_communitymessaginggroupthreadimage_circle);
        c49312FhA05.A0G();
        float f = this.A0A ? 70.0f : 95.0f;
        c49312FhA05.A0p(f);
        c49312FhA05.A0a(f);
        return A07(c479229a, C24750yX.A07(c49312FhA05.A2N()));
    }
}

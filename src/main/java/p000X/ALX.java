package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ImmutableMap;
import java.util.List;

/* loaded from: classes5.dex */
public final class ALX implements InterfaceC22346Ak7 {
    public static final List A02;
    public final C273418w A00 = C273518x.A00(66287);
    public final List A01 = AbstractC12100Xa.A0g(A02);

    static {
        Integer num = C0RG.A00;
        A02 = AbstractC16250gj.A1H(new Reaction("\u2764", num), new Reaction("\u1f606", num), new Reaction("\u1f62e", num), new Reaction("\u1f622", num), new Reaction("\u1f621", num), new Reaction("\u1f44d", num), new Reaction("\u1f44e", num));
    }

    @Override // p000X.InterfaceC22184AhD
    public /* synthetic */ Drawable AXm(Context context) {
        return null;
    }

    @Override // p000X.InterfaceC22346Ak7
    public List AjH() {
        return A02;
    }

    @Override // p000X.InterfaceC22184AhD
    public /* synthetic */ Drawable B3u(Context context) {
        return null;
    }

    @Override // p000X.InterfaceC22184AhD
    public Drawable B8Z(Context context, FbUserSession fbUserSession, Reaction reaction) {
        C18P.A1I(context, reaction);
        return B8a(context, reaction);
    }

    @Override // p000X.InterfaceC22346Ak7
    public Drawable B8a(Context context, Reaction reaction) {
        C24750yX.A0G(reaction, 1);
        return ((C2IP) AbstractC165627oS.A0y(this.A00)).Alc(reaction.A01, AbstractC143086mX.A00);
    }

    @Override // p000X.InterfaceC22346Ak7
    public String B8d(Reaction reaction) {
        BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) AbstractC165627oS.A0y(this.A00), reaction.A01);
        if (basicEmojiA03 != null) {
            return basicEmojiA03.A00();
        }
        return null;
    }

    @Override // p000X.InterfaceC22346Ak7
    public ImmutableMap B8f() {
        return AbstractC93744aC.A0R(C18O.A0O());
    }

    @Override // p000X.InterfaceC22346Ak7
    public Drawable B8g(Context context, Reaction reaction) {
        return ((C2IP) AbstractC165627oS.A0y(this.A00)).Alc(reaction.A01, AbstractC143086mX.A01);
    }

    @Override // p000X.InterfaceC22346Ak7
    public void B8q(InterfaceC22277Aix interfaceC22277Aix) {
        interfaceC22277Aix.CO1(this.A01);
    }

    @Override // p000X.InterfaceC22346Ak7
    public void DDw(AnonymousClass971 anonymousClass971) {
        C24750yX.A0G(anonymousClass971, 0);
        anonymousClass971.A00.A03(new Reaction(((Reaction) this.A01.get(0)).A01, C0RG.A00).A01, "doubleTapNux");
    }

    @Override // p000X.InterfaceC22346Ak7
    public void DHE() {
    }

    @Override // p000X.InterfaceC22346Ak7
    public void DIw(List list) {
    }
}

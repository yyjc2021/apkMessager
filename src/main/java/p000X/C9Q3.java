package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Q3 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22170Agy A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A02;

    public C9Q3() {
        super("MessageRequestMediaWrapper");
    }

    public static C186908qo A05(C41681s6 c41681s6) {
        C9Q3 c9q3 = new C9Q3();
        C186908qo c186908qo = new C186908qo(c9q3, c41681s6, 0, 0);
        c186908qo.A03 = new String[]{"contentBuilder", "fbUserSession", "item"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c186908qo.A02 = bitSetA1D;
        c186908qo.A01 = c9q3;
        c186908qo.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c186908qo;
    }

    public static final C2H9 A06(C41681s6 c41681s6, C29T c29t, CharSequence charSequence, boolean z) {
        Context context = c41681s6.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66205);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2q(charSequence);
        c2heA05.A2Q();
        c2heA05.A2f(1.0f);
        c2heA05.A01.A0B = context.getColor(C01872._name_removed__res_0x7f180258);
        c2heA05.A0O();
        c2heA05.A2o(c29t);
        c2heA05.A2p(migColorSchemeA0Z);
        c2heA05.A2T();
        if (z) {
            c2heA05.A0r(10.0f);
        }
        return c2heA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C9Q3 c9q3 = (C9Q3) c1gf.A01;
            C9QS c9qs = (C9QS) AbstractC165617oR.A0K(c1gf.A00);
            FbUserSession fbUserSession = c9q3.A00;
            C181488gO c181488gO = c9q3.A02;
            C8W1 c8w1 = c9qs.A01;
            C8W2 c8w2 = c9qs.A00;
            int iA04 = AbstractC93754aD.A04(fbUserSession, c181488gO, 1);
            C18O.A1M(c8w1, 3, c8w2);
            C271918d c271918dA00 = C271918d.A00(100081);
            if (c8w1 == C8W1.HIDDEN) {
                c8w2.A01(C8W1.PREVIEW);
                ((EN0) c271918dA00.get()).A06(c181488gO.A03.A0V, c181488gO.A0L, 1, iA04, AnonymousClass001.A1S(c181488gO.A02));
                return null;
            }
            if (c8w1 == C8W1.PREVIEW) {
                c8w2.A01(C8W1.REVEALED);
                ((EN0) c271918dA00.get()).A06(c181488gO.A03.A0V, c181488gO.A0L, iA04, 3, AnonymousClass001.A1S(c181488gO.A02));
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        boolean z;
        C8W1 c8w1;
        SpannableString spannableString;
        int i;
        ImmutableList immutableList;
        C9QS c9qs = (C9QS) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A02;
        InterfaceC22170Agy interfaceC22170Agy = this.A01;
        C8W1 c8w12 = c9qs.A01;
        C8W2 c8w2 = c9qs.A00;
        C18Q.A0J(1, fbUserSession, c181488gO, interfaceC22170Agy, c8w12);
        C24750yX.A0G(c8w2, 5);
        c8w2.A00(c41681s6);
        C26T c26tA0X = null;
        C1GB c1gbACn = interfaceC22170Agy.ACn(c8w2, c8w12, new C8W3[]{null}, new boolean[]{false}, false, false);
        C24750yX.A0C(c1gbACn);
        if (c8w12 != C8W1.REVEALED) {
            Context context = c41681s6.A0C;
            Resources resourcesA0F = C18N.A0F(context);
            MessageRepliedTo messageRepliedTo = c181488gO.A03.A0G;
            if (messageRepliedTo == null || (immutableList = messageRepliedTo.A07) == null || immutableList.isEmpty()) {
                z = false;
                if (!c181488gO.A03() || z) {
                    c8w1 = C8W1.HIDDEN;
                    spannableString = new SpannableString(resourcesA0F.getString(c8w12 == c8w1 ? 2132025904 : 2132025906));
                    i = 2132025905;
                    if (c8w12 == c8w1) {
                        i = 2132025903;
                    }
                } else if (c181488gO.A02 != null || c181488gO.A0l) {
                    c8w1 = C8W1.HIDDEN;
                    spannableString = new SpannableString(resourcesA0F.getString(c8w12 == c8w1 ? 2132025926 : 2132025928));
                    i = 2132025927;
                    if (c8w12 == c8w1) {
                        i = 2132025925;
                    }
                }
                String string = resourcesA0F.getString(i);
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                C29T c29t = !c181488gO.A0l ? C29T.A0B : C29T.A04;
                C26u c26uA0N = AbstractC165647oU.A0N(c41681s6);
                c26uA0N.A15(c8w12 == c8w1 ? context.getColor(C01872._name_removed__res_0x7f180258) : 0);
                AbstractC165607oQ.A1N(c26uA0N, c41681s6, C9Q3.class, "MessageRequestMediaWrapper");
                c26uA0N.A2P(A06(c41681s6, c29t, string, true));
                c26tA0X = AbstractC165607oQ.A0X(c26uA0N, A06(c41681s6, c29t, spannableString, false));
            } else {
                ImageData imageData = ((Attachment) immutableList.get(0)).A07;
                z = true;
                if (imageData == null) {
                }
                if (c181488gO.A03()) {
                    c8w1 = C8W1.HIDDEN;
                    spannableString = new SpannableString(resourcesA0F.getString(c8w12 == c8w1 ? 2132025904 : 2132025906));
                    i = 2132025905;
                    if (c8w12 == c8w1) {
                    }
                    String string2 = resourcesA0F.getString(i);
                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                    if (!c181488gO.A0l) {
                    }
                    C26u c26uA0N2 = AbstractC165647oU.A0N(c41681s6);
                    c26uA0N2.A15(c8w12 == c8w1 ? context.getColor(C01872._name_removed__res_0x7f180258) : 0);
                    AbstractC165607oQ.A1N(c26uA0N2, c41681s6, C9Q3.class, "MessageRequestMediaWrapper");
                    c26uA0N2.A2P(A06(c41681s6, c29t, string2, true));
                    c26tA0X = AbstractC165607oQ.A0X(c26uA0N2, A06(c41681s6, c29t, spannableString, false));
                }
            }
        }
        return AbstractC165627oS.A0T(c1gbACn, c26tA0X, c41681s6).A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QS();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QS c9qs = (C9QS) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        C8W1 c8w1 = C8W1.HIDDEN;
        C8W2 c8w2 = new C8W2();
        c8w2.A00 = c41681s6;
        c9qs.A01 = c8w1;
        c9qs.A00 = c8w2;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}

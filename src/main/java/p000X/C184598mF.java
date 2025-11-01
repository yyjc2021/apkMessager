package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* renamed from: X.8mF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184598mF extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0B("MessageStickerComponentSpec");
    public static final InterfaceC21981Ade A08 = new InterfaceC21981Ade() { // from class: X.8mG
        @Override // p000X.InterfaceC21981Ade
        public String BFm(C181488gO c181488gO) {
            Message message = c181488gO.A03;
            if (message == null) {
                return null;
            }
            StickerPackMetadata stickerPackMetadata = message.A0w;
            String str = message.A1w;
            if (str != null) {
                return str;
            }
            if (stickerPackMetadata != null) {
                return stickerPackMetadata.A04;
            }
            return null;
        }
    };

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC21981Ade A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C178178Zh A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6T5 A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A06;

    public C184598mF() {
        super("MessageStickerComponent");
        this.A00 = 255;
        this.A03 = A08;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i;
        int i2 = c89744Gn.A01;
        if (i2 != -1933296085) {
            if (i2 == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C27632Cyy c27632Cyy = (C27632Cyy) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C0U5 c0u5 = c27632Cyy.A01;
        View view = c27632Cyy.A00;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
        C181488gO c181488gO = ((C184598mF) c4aq).A06;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, c181488gO, c0u5, view, accessibilityNodeInfoCompat);
        c0u5.A0Z(view, accessibilityNodeInfoCompat);
        C0QJ c0qj = C0QJ.A04;
        boolean zA03 = C5x9.A03(c181488gO.A03.A1w);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        if (zA03) {
            i = 2132017780;
            if (c181488gO.A0Z) {
                i = 2132017779;
            }
        } else {
            i = 2132017782;
        }
        AbstractC165627oS.A1D(accessibilityNodeInfoCompat, AbstractC93744aC.A0k(resourcesA09, i));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ac A[PHI: r16
      0x00ac: PHI (r16v3 boolean) = (r16v0 boolean), (r16v4 boolean) binds: [B:14:0x00aa, B:12:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(final C41681s6 c41681s6) {
        boolean z;
        boolean z2;
        C1922994o c1922994o;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C9QV c9qv = (C9QV) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A01;
        C181488gO c181488gO = this.A06;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        C6T5 c6t5 = this.A05;
        InterfaceC21981Ade interfaceC21981Ade = this.A03;
        int i = this.A00;
        String strA00 = c9qv.A01;
        C178178Zh c178178Zh = c9qv.A00;
        boolean z3 = c9qv.A02;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c181488gO, 2);
        C24750yX.A0G(interfaceC187048r6, 3);
        C24750yX.A0G(interfaceC21981Ade, 5);
        C24750yX.A0G(strA00, 7);
        C24750yX.A0G(c178178Zh, 8);
        AbstractC272018e.A05(68308);
        C271918d c271918d = new C271918d(65848);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C271918d c271918d2 = new C271918d(context, 98766);
        C82Q c82q = (C82Q) C272118f.A01(66521);
        AnonymousClass851 anonymousClass851 = (AnonymousClass851) C272118f.A01(67403);
        C272118f.A01(98495);
        InterfaceC21982Adf interfaceC21982Adf = new InterfaceC21982Adf() { // from class: X.94l
            @Override // p000X.InterfaceC21982Adf
            public final void CcS(Sticker sticker, String str) {
                C41681s6 c41681s62 = c41681s6;
                if (c41681s62.A02 != null) {
                    c41681s62.A0T(AbstractC165627oS.A0W(str, 0), "updateState:MessageStickerComponent.onUpdateContentDescription");
                }
            }
        };
        c178178Zh.A00 = c41681s6;
        c178178Zh.A02 = interfaceC21982Adf;
        String strBFm = interfaceC21981Ade.BFm(c181488gO);
        if (strBFm == null) {
            throw AnonymousClass001.A0O();
        }
        int iA00 = C85V.A00(null, strBFm);
        Message message = c181488gO.A03;
        ImmutableList immutableList = C2A7.A06;
        boolean zA01 = message.A1V != null ? c82q.A01(message) : false;
        if (!z3) {
            z = false;
            if (C5x9.A03(strBFm)) {
                z = true;
                z2 = interfaceC187048r6.BRR();
            }
        }
        String str = (String) C1923494u.A00.get(strBFm);
        if (str != null) {
            strBFm = str;
        }
        if (z3) {
            C1922794m c1922794m = new C1922794m(c41681s6, new C1922894n());
            C1922894n c1922894n = c1922794m.A01;
            c1922894n.A04 = fbUserSession;
            BitSet bitSet = c1922794m.A02;
            bitSet.set(0);
            c1922894n.A0B = zA01;
            c1922894n.A09 = new C82W(A07, zA01 ? anonymousClass851.A00() : null, strBFm, i, interfaceC187048r6.BJE(), true, z2, !zA01, zA01, false);
            c1922894n.A05 = InterfaceC84623wX.A05;
            c1922894n.A02 = interfaceC187048r6.Art(EnumC84603wV.A02);
            c1922894n.A08 = c181488gO;
            c1922894n.A06 = c6t5;
            C41731sB c41731sB = ((AbstractC88894Cm) c1922794m).A02;
            c1922894n.A01 = c41731sB.A05(iA00);
            c1922894n.A00 = c41731sB.A05(iA00);
            AbstractC88894Cm.A01(bitSet, c1922794m.A03);
            C18Q.A0O(c1922794m);
            c1922994o = c1922894n;
        } else {
            C1923094p c1923094p = new C1923094p(c41681s6, new C1922994o());
            C1922994o c1922994o2 = c1923094p.A01;
            c1922994o2.A01 = fbUserSession;
            BitSet bitSet2 = c1923094p.A02;
            bitSet2.set(0);
            c1922994o2.A05 = zA01;
            c1922994o2.A03 = c181488gO;
            bitSet2.set(1);
            c1922994o2.A04 = new C82W(A07, zA01 ? anonymousClass851.A00() : null, strBFm, i, interfaceC187048r6.BJE(), true, z2, !zA01, zA01, false);
            bitSet2.set(3);
            c1922994o2.A02 = c178178Zh;
            bitSet2.set(2);
            c271918d.get();
            C184688mO c184688mO = (C184688mO) c271918d2.get();
            if (C101734oz.A00(fbUserSession)) {
                boolean z4 = c181488gO.A0Z;
                ThreadCustomization threadCustomizationAiP = interfaceC187048r6.AiP();
                strA00 = z4 ? c184688mO.A00(fbUserSession, message, threadCustomizationAiP) : c184688mO.A01(fbUserSession, message, threadCustomizationAiP, false);
            }
            c1923094p.A2L(strA00);
            c1922994o2.A00 = z ? interfaceC187048r6.Art(EnumC84603wV.A02) : 0;
            c1923094p.A1h(c41681s6.A06(C1GE.A03, C184598mF.class, "MessageStickerComponent", null, -1933296085));
            AbstractC88894Cm.A05(bitSet2, c1923094p.A03, 4);
            c1922994o = c1922994o2;
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c1923094p.A0D();
                return c1922994o2;
            }
        }
        return c1922994o;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QV();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        String str;
        C9QV c9qv = (C9QV) abstractC64162vT;
        C181488gO c181488gO = this.A06;
        C178178Zh c178178Zh = this.A04;
        C6T5 c6t5 = this.A05;
        InterfaceC21981Ade interfaceC21981Ade = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c181488gO, 4);
        String strA0P = c41681s6.A0P(2132023216);
        if (c178178Zh == null) {
            c178178Zh = new C178178Zh();
        }
        if (c6t5 == null || interfaceC21981Ade == null || (str = c181488gO.A03.A1q) == null) {
            z = false;
        } else {
            String strBFm = interfaceC21981Ade.BFm(c181488gO);
            if (strBFm == null) {
                throw AnonymousClass001.A0O();
            }
            if (C5x9.A03(strBFm)) {
                z = true;
                if (!c6t5.A09.containsKey(str)) {
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c9qv.A01 = strA0P;
        c9qv.A00 = c178178Zh;
        c9qv.A02 = boolValueOf.booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A05, this.A06, this.A04, Integer.valueOf(this.A00), this.A03, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}

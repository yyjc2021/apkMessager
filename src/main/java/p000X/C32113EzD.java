package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchEnd;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.EzD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32113EzD extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HMU A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GE7 A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C33898Fxn A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Integer A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C32113EzD() {
        super("MessageSearchACTMessageListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        int i = c89744Gn.A01;
        if (i != 239257522) {
            if (i != 947264300) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            MessageSearchMessageModel messageSearchMessageModel = (MessageSearchMessageModel) c2qd.A01;
            MessageSearchMessageModel messageSearchMessageModel2 = (MessageSearchMessageModel) c2qd.A00;
            C18P.A1I(messageSearchMessageModel, messageSearchMessageModel2);
            return Boolean.valueOf(C24750yX.areEqual(messageSearchMessageModel.A09, messageSearchMessageModel2.A09));
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        MessageSearchMessageModel messageSearchMessageModel3 = (MessageSearchMessageModel) ((C2QO) obj).A01;
        C32113EzD c32113EzD = (C32113EzD) c4aq;
        String str = c32113EzD.A09;
        ThreadSummary threadSummary = c32113EzD.A03;
        ThreadSummary threadSummary2 = c32113EzD.A02;
        GE7 ge7 = c32113EzD.A04;
        Integer num = c32113EzD.A08;
        AbstractC22363AkO.A0u(0, c41681s6, ge7, num, messageSearchMessageModel3);
        if (messageSearchMessageModel3.A04.booleanValue()) {
            threadSummary = threadSummary2;
        }
        InterfaceC163557ke interfaceC163557keA02 = ge7.A02(c41681s6, threadSummary, messageSearchMessageModel3, num, str);
        C24750yX.A0C(interfaceC163557keA02);
        return AbstractC22354AkF.A0d(AbstractC22359AkK.A0R(c41681s6, interfaceC163557keA02), new C2Q5());
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        C33898Fxn c33898Fxn = this.A05;
        if (!z || c33898Fxn == null) {
            return;
        }
        List list = c33898Fxn.A00.A0M;
        if (list.isEmpty()) {
            return;
        }
        C1ON.A00().Cjl(new SearchInConversationQuerySearchEnd(C0RG.A00, list.size()));
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        boolean z = this.A0A;
        HMU hmu = this.A01;
        C24750yX.A0G(hmu, 7);
        if (!z || i2 + 1 < i3 - 5) {
            return;
        }
        hmu.CRx(null);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A07;
        boolean z = this.A0B;
        MigColorScheme migColorScheme = this.A06;
        boolean zA1a = AbstractC22361AkM.A1a(c44101wk, fbUserSession, immutableList);
        if (z) {
            AbstractC90174Ip.A0L(c44101wk, C0RG.A01, null, false);
        } else {
            AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, immutableList.isEmpty());
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(immutableList);
        c2q1A00.A05(AbstractC90174Ip.A0C(c44101wk, C32113EzD.class, "MessageSearchACTMessageListSection"));
        c2q1A00.A04(AbstractC90174Ip.A0A(c44101wk, C32113EzD.class, "MessageSearchACTMessageListSection"));
        c45131yYA0W.A01(c2q1A00.A01());
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        if (z) {
            BZP bzpA05 = C25452Bwq.A05(c44101wk);
            bzpA05.A2Q(fbUserSession);
            C24750yX.A0F(migColorScheme);
            bzpA05.A2R(migColorScheme);
            c1gbA2N = bzpA05.A2N();
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
            anonymousClass273A01.A19(zA1a ? 1 : 0);
            anonymousClass273A01.A15(0);
            c1gbA2N = anonymousClass273A01.A00;
        }
        c51502PvA00.A05(c1gbA2N);
        c45131yYA0W.A00(c51502PvA00);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32113EzD c32113EzD = (C32113EzD) abstractC874845h;
                MigColorScheme migColorScheme = this.A06;
                MigColorScheme migColorScheme2 = c32113EzD.A06;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                GE7 ge7 = this.A04;
                GE7 ge72 = c32113EzD.A04;
                if (ge7 != null) {
                    if (!ge7.equals(ge72)) {
                        return false;
                    }
                } else if (ge72 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32113EzD.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A0A == c32113EzD.A0A && this.A0B == c32113EzD.A0B) {
                    HMU hmu = this.A01;
                    HMU hmu2 = c32113EzD.A01;
                    if (hmu != null) {
                        if (!hmu.equals(hmu2)) {
                            return false;
                        }
                    } else if (hmu2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A07;
                    ImmutableList immutableList2 = c32113EzD.A07;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    C33898Fxn c33898Fxn = this.A05;
                    C33898Fxn c33898Fxn2 = c32113EzD.A05;
                    if (c33898Fxn != null) {
                        if (!c33898Fxn.equals(c33898Fxn2)) {
                            return false;
                        }
                    } else if (c33898Fxn2 != null) {
                        return false;
                    }
                    ThreadSummary threadSummary = this.A02;
                    ThreadSummary threadSummary2 = c32113EzD.A02;
                    if (threadSummary != null) {
                        if (!threadSummary.equals(threadSummary2)) {
                            return false;
                        }
                    } else if (threadSummary2 != null) {
                        return false;
                    }
                    String str = this.A09;
                    String str2 = c32113EzD.A09;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    Integer num = this.A08;
                    Integer num2 = c32113EzD.A08;
                    if (num != null) {
                        if (!num.equals(num2)) {
                            return false;
                        }
                    } else if (num2 != null) {
                        return false;
                    }
                    ThreadSummary threadSummary3 = this.A03;
                    ThreadSummary threadSummary4 = c32113EzD.A03;
                    if (threadSummary3 != null) {
                        if (!threadSummary3.equals(threadSummary4)) {
                            return false;
                        }
                    } else if (threadSummary4 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

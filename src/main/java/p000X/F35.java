package p000X;

import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;

/* loaded from: classes7.dex */
public final class F35 extends AbstractC89654Ge {

    /* renamed from: $t */
    public final int f1731$t;
    public final Object A00;

    public F35(Object obj, int i) {
        this.f1731$t = i;
        this.A00 = obj;
    }

    public static void A00(F35 f35) {
        F3B f3b = (F3B) f35.A00;
        f3b.A00.postValue(f3b.A04());
    }

    @Override // p000X.AbstractC89654Ge
    public void A02() {
        if (6 - this.f1731$t == 0) {
            A00(this);
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A03() {
        if (6 - this.f1731$t == 0) {
            A00(this);
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A04() {
        if (3 - this.f1731$t == 0) {
            F33 f33 = (F33) this.A00;
            C31774Et9 c31774Et9A00 = C31774Et9.A00(f33.A0D, null, null, null, null, 16367, false, F33.A04(f33), false);
            f33.A0D = c31774Et9A00;
            f33.A03.postValue(c31774Et9A00);
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A05() {
        if (1 - this.f1731$t == 0) {
            C176308Kz.A05((C176308Kz) this.A00);
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A06() {
        switch (this.f1731$t) {
            case 1:
                C176308Kz.A04((C176308Kz) this.A00);
                break;
            case 4:
                F34 f34 = (F34) this.A00;
                C31775EtA c31775EtA = f34.A09;
                VideoChatLink videoChatLink = AbstractC165627oS.A0j(f34.A08).A01;
                F34.A02(C31775EtA.A00(c31775EtA, null, null, null, null, null, null, 0, 32255, false, false, false, false, false, videoChatLink != null ? videoChatLink.A0X : false, false), f34);
                break;
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A07() {
        switch (this.f1731$t) {
            case 4:
                F34 f34 = (F34) this.A00;
                F34.A02(C31775EtA.A00(f34.A09, null, null, null, null, null, F34.A01(f34), 0, 32735, false, false, false, false, false, false, false), f34);
                break;
            case 6:
                A00(this);
                break;
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A08() {
        if (1 - this.f1731$t == 0) {
            C176308Kz.A05((C176308Kz) this.A00);
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A09() {
        switch (this.f1731$t) {
            case 1:
                C176308Kz.A03((C176308Kz) this.A00);
                break;
            case 3:
                F33.A01((F33) this.A00);
                break;
            case 6:
                A00(this);
                break;
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A0A() {
        switch (this.f1731$t) {
            case 3:
                F33 f33 = (F33) this.A00;
                F33.A01(f33);
                C31774Et9 c31774Et9A00 = C31774Et9.A00(f33.A0D, null, null, null, F33.A00(f33), AppLinksTransportProvider.DATAX_INCOMING_MTU, false, false, false);
                f33.A0D = c31774Et9A00;
                f33.A03.postValue(c31774Et9A00);
                break;
            case 4:
                F34 f34 = (F34) this.A00;
                C31775EtA c31775EtA = f34.A09;
                boolean zA1P = AnonymousClass001.A1P(AbstractC165627oS.A0j(f34.A08).A07(), 8);
                F34.A02(C31775EtA.A00(c31775EtA, null, null, null, F34.A00(f34), null, F34.A01(f34), 0, 32720, zA1P, F34.A03(f34), AnonymousClass001.A1P(AbstractC165627oS.A0j(f34.A08).A07(), 5), false, false, false, false), f34);
                break;
            case 5:
                F3A f3a = (F3A) this.A00;
                f3a.A02.postValue(Boolean.valueOf(F3A.A02(f3a)));
                F3A.A01(f3a);
                break;
            case 6:
                A00(this);
                break;
            case 7:
                Gt5 gt5 = (Gt5) this.A00;
                C40611px c40611px = (C40611px) AbstractC29061Hl.A06(gt5.A00, 66479);
                if (c40611px.A07() == 4) {
                    gt5.A05.AGJ();
                    c40611px.A0D(this);
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A0B() {
        switch (this.f1731$t) {
            case 1:
                C176308Kz c176308Kz = (C176308Kz) this.A00;
                C208259uf c208259ufA00 = C176308Kz.A00(c176308Kz);
                c208259ufA00.A00 = C176308Kz.A01(c176308Kz);
                c176308Kz.A0a(new C186868qk(c208259ufA00));
                break;
            case 6:
                A00(this);
                break;
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A0C() {
        switch (this.f1731$t) {
            case 4:
                F34 f34 = (F34) this.A00;
                C31775EtA c31775EtA = f34.A09;
                boolean zA0G = AbstractC165627oS.A0j(f34.A08).A0G();
                VideoChatLink videoChatLink = AbstractC165627oS.A0j(f34.A08).A01;
                F34.A02(C31775EtA.A00(c31775EtA, null, null, videoChatLink != null ? videoChatLink.A05 : null, null, AbstractC34557GbU.A06(f34).A06(), null, 0, 32559, false, false, false, zA0G, false, false, false), f34);
                break;
            case 6:
                A00(this);
                break;
        }
    }

    @Override // p000X.AbstractC89654Ge
    public void A0D() {
        switch (this.f1731$t) {
            case 0:
                C8L0.A01((C8L0) this.A00);
                break;
            case 1:
                C176308Kz c176308Kz = (C176308Kz) this.A00;
                C176308Kz.A02(c176308Kz);
                C176308Kz.A04(c176308Kz);
                break;
            case 2:
                F3E.A00((F3E) this.A00);
                break;
            case 3:
                F33.A01((F33) this.A00);
                break;
            case 4:
                F34 f34 = (F34) this.A00;
                C31775EtA c31775EtA = f34.A09;
                VideoChatLink videoChatLink = AbstractC165627oS.A0j(f34.A08).A01;
                F34.A02(C31775EtA.A00(c31775EtA, null, null, null, null, null, null, 0, 31743, false, false, false, false, false, false, videoChatLink != null ? videoChatLink.A0R : false), f34);
                break;
            case 5:
                F3A.A01((F3A) this.A00);
                break;
            case 6:
                F3B f3b = (F3B) this.A00;
                if (F3B.A02(f3b) != null) {
                    ((C176318La) C273418w.A0D(f3b.A0F)).A03();
                }
                f3b.A00.postValue(f3b.A04());
                break;
        }
    }
}

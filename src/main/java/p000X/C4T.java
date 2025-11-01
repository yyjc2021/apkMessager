package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.emoji.event.ActivateEmoji;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gif.event.ActivateGif;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.EnumSet;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class C4T extends AbstractC42536KBi implements InterfaceC163917lH {
    public final C273418w A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public C4T(Context context, AbstractC90674Kz abstractC90674Kz) {
        this.A00 = C273318u.A01(context, 65552);
        this.A02 = AnonymousClass016.A01(C29677DwW.A00(context, abstractC90674Kz, 0));
        this.A01 = AnonymousClass016.A01(C22408Al8.A08(abstractC90674Kz, context, 49));
    }

    private void A02(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C4H5 c4h5) {
        String str;
        if (this instanceof C18) {
            C18 c18 = (C18) this;
            C24750yX.A0G(c4h5, 3);
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c137236bs.A00);
            LithoView lithoView = c18.A09;
            if (lithoView == null) {
                str = "contentView";
            } else {
                str = "componentContext";
                if (c18.A08 != null) {
                    C1510271a c1510271a = c18.A0D;
                    if (c1510271a != null) {
                        C24750yX.A0G(fbUserSessionA0M, 0);
                        C146306sM c146306sM = new C146306sM();
                        c18.A04.getLifecycle().addObserver(new C42299K2e(c146306sM, 2));
                        C70E c70e = (C70E) interfaceC1518978u.AW9(C70E.class);
                        C1726884q c1726884q = (C1726884q) C18N.A0q(c18.A0F);
                        C42698KHq c42698KHq = (C42698KHq) c18.A0E.getValue();
                        ColorStateList colorStateList = c18.A01;
                        int i = C18N.A1X(AbstractC165617oR.A0Q(c18.A06), 72342801341228183L) ? 2132032704 : 2132032703;
                        boolean z = c70e.A01;
                        List listA07 = C24750yX.A07(c1510271a);
                        C33331bj c33331bj = C5NW.A01;
                        lithoView.A10(new C25226Bsd(colorStateList, c18.A02, c18.A03, fbUserSessionA0M, null, C5NX.A00(c18.A00), c42698KHq, c18.A0C, c146306sM, c1726884q, listA07, new C22370AkW(c4h5, 1), i, true, z, false, false));
                        View view = ((AbstractC42536KBi) c18).A00;
                        if (view == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ((C49) view).A00 = new C26815Ck0(c4h5);
                        return;
                    }
                    str = "scrollListener";
                }
            }
        } else {
            C17 c17 = (C17) this;
            C24750yX.A0G(c4h5, 3);
            View view2 = ((AbstractC42536KBi) c17).A00;
            if (view2 == null) {
                throw AnonymousClass001.A0O();
            }
            LithoView lithoView2 = (LithoView) view2;
            C41681s6 c41681s6 = c17.A02;
            if (c41681s6 != null) {
                C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29963E3e.A00(c4h5, 16));
                C24050BYx c24050BYxA05 = C25472BxA.A05(c41681s6);
                C136706ay c136706ay = c17.A03;
                c24050BYxA05.A15(c136706ay.A00.A0P.B0P().Ap2());
                c24050BYxA05.A01.A03 = c49332FjA0b;
                c24050BYxA05.A01.A05 = (C70D) interfaceC1518978u.AW9(C70D.class);
                c24050BYxA05.A02.set(0);
                c24050BYxA05.A01.A07 = EnumSet.of(EnumC681738u.A0A);
                c24050BYxA05.A01.A04 = AbstractC165627oS.A0y(c17.A01);
                c24050BYxA05.A02.set(1);
                C136646ar c136646ar = c136706ay.A00;
                c24050BYxA05.A01.A00 = c136646ar.A0P.B0P().B7P();
                int iB7P = c136646ar.A0P.B0P().B7P();
                C25472BxA c25472BxA = c24050BYxA05.A01;
                c25472BxA.A01 = iB7P;
                c25472BxA.A08 = true;
                c24050BYxA05.A02.set(2);
                c25472BxA.A09 = true;
                c24050BYxA05.A01.A02 = c136646ar.A0P.B0P().AeB();
                C25472BxA c25472BxAA2N = c24050BYxA05.A2N();
                C24750yX.A0C(c25472BxAA2N);
                lithoView2.A10(c25472BxAA2N);
                return;
            }
            str = "componentContext";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CAw() {
        ((C137226br) this.A02.getValue()).ARf(DeactivateAllEvent.A03);
        ((DXN) this.A01.getValue()).A00 = null;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A00);
        if (!(this instanceof C18)) {
            boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSessionA04), 36316765986827797L);
            LithoView lithoView = (LithoView) super.A00;
            if (zA1X) {
                if (lithoView != null) {
                    lithoView.A10(AbstractC22352AkD.A0P());
                    return;
                }
                return;
            } else {
                if (lithoView != null) {
                    lithoView.A12(null);
                    return;
                }
                return;
            }
        }
        C18 c18 = (C18) this;
        C24750yX.A0G(fbUserSessionA04, 0);
        LithoView lithoView2 = c18.A09;
        if (lithoView2 == null) {
            C24750yX.A0O("contentView");
            throw C0RU.createAndThrow();
        }
        lithoView2.A10(AbstractC22352AkD.A0P());
        View view = ((AbstractC42536KBi) c18).A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((C49) view).A00 = null;
        ((C42698KHq) c18.A0E.getValue()).A00 = null;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB2(ParcelableSecondaryData parcelableSecondaryData) {
        ComposerEvent activateGif;
        ((DXN) this.A01.getValue()).A00 = this;
        C137226br c137226br = (C137226br) this.A02.getValue();
        if (this instanceof C18) {
            C24750yX.A0G(C0RG.A00, 0);
            activateGif = new ActivateGif(false);
        } else {
            activateGif = ActivateEmoji.A03;
        }
        c137226br.ARf(activateGif);
    }

    @Override // p000X.InterfaceC163917lH
    public final void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        AbstractC93764aE.A13(c137236bs, interfaceC1518978u, capabilities);
        A02(interfaceC1518978u, c137236bs, (C137226br) this.A02.getValue());
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}

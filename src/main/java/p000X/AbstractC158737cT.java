package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.orca.R;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.threadview.overlay.DisableTitleBarOverlayFragment;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;

/* renamed from: X.7cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC158737cT implements C7n9 {
    @Override // p000X.C7n9
    public void AVd() {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            c6sr.A0y.A0N.suppressLayout(true);
            C135506Ww c135506Ww = c6sr.A1E;
            if (c135506Ww != null) {
                DisableTitleBarOverlayFragment disableTitleBarOverlayFragment = new DisableTitleBarOverlayFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("tint_overlay_color", Integer.MAX_VALUE);
                bundleA0G.putBoolean("is_tint_overlay_enabled", true);
                disableTitleBarOverlayFragment.setArguments(bundleA0G);
                C0A7 c0a7 = new C0A7(c135506Ww.A00.mFragmentManager);
                c0a7.A0S(disableTitleBarOverlayFragment, "disable_title_bar_fragment_tag", R.id._name_removed__res_0x7f0b16e8);
                c0a7.A06();
            }
        }
    }

    @Override // p000X.C7n9
    public void BsO(CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        if (this instanceof C137256by) {
            GJL gjl = new GJL(callToActionContextParams);
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            gjl.A08 = c6sr.A0j;
            gjl.A06 = c6sr.A0g;
            ((C34411GQb) c6sr.A2K.get()).A03(AbstractC93734aB.A0M(c6sr), new CallToActionContextParams(gjl), callToAction);
            c6sr.A0j = null;
        }
    }

    @Override // p000X.C7n9
    public void Bwr() {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            if (!c6sr.A1c || AbstractC93734aB.A0k(c6sr) == null) {
                return;
            }
            c6sr.A2S.get();
            AbstractC93734aB.A1P(c6sr);
        }
    }

    @Override // p000X.C7n9
    public void C8W() {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C6T5 c6t5 = c6sr.A0r;
            String str = c6t5.A01;
            if (str != null) {
                C114775aW.A01(c6t5.A06, "hot_like_cancel", 0.15f);
                C6T5.A03(c6t5, str);
            }
        }
    }

    @Override // p000X.C7n9
    public void C8X() {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C6T5.A00(null, c6sr.A0r);
        }
    }

    @Override // p000X.C7n9
    public boolean CAn(View view, int i, KeyEvent keyEvent) {
        if (!(this instanceof C137256by)) {
            return false;
        }
        C6SR c6sr = ((C137256by) this).A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C6T5 c6t5 = c6sr.A0r;
        C24750yX.A0G(keyEvent, 2);
        if (keyEvent.getAction() != 1 || i != 66 || view == null) {
            return false;
        }
        C6T5.A01(view, c6t5, true);
        C6T5.A00(view, c6t5);
        return true;
    }

    @Override // p000X.C7n9
    public void CB0(int i) {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            c6sr.A3S.CB0(i);
        }
    }

    @Override // p000X.C7n9
    public void CB7() throws Resources.NotFoundException {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C6ZE c6ze = c6sr.A1C;
            if (c6ze != null) {
                c6ze.A03(true);
            }
            c6sr.A3S.CB7();
            C6V9 c6v9 = c6sr.A0q.A02;
            if (C6V9.A06(c6v9)) {
                C6V9.A01(c6v9);
            }
            c6sr.A0q.A01(true);
            C135206Vq c135206Vq = c6sr.A1F;
            C135236Vt c135236Vt = (C135236Vt) c135206Vq.A0C.get();
            FbUserSession fbUserSession = c135206Vq.A08;
            c135236Vt.A0B = true;
            LithoView lithoView = c135236Vt.A06;
            if (lithoView == null || !c135236Vt.A0A) {
                return;
            }
            lithoView.A10(C135236Vt.A01(fbUserSession, lithoView.A0A, c135236Vt));
        }
    }

    @Override // p000X.C7n9
    public void CBg(View view) {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C6T5 c6t5 = c6sr.A0r;
            C24750yX.A0G(view, 0);
            if (AbstractC879047q.A00(view.getContext())) {
                C6T5.A01(view, c6t5, true);
                C6T5.A00(view, c6t5);
            }
        }
    }

    @Override // p000X.C7n9
    public void CEe(boolean z) {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            boolean z2 = !z;
            c6sr.A1F.A05(EnumC135216Vr.MENTIONS_TYPEAHEAD, z2);
            C135736Xz c135736Xz = c6sr.A0m.A00;
            if (c135736Xz != null) {
                C6Y2 c6y2 = c135736Xz.A00.A02;
                if (z2) {
                    if (c6y2 == null) {
                        return;
                    } else {
                        c6y2.A08.remove("mentions-typeahead");
                    }
                } else if (c6y2 == null) {
                    return;
                } else {
                    c6y2.A08.add("mentions-typeahead");
                }
                C6Y2.A02(c6y2);
            }
        }
    }

    @Override // p000X.C7n9
    public void CFl(ThreadKey threadKey) {
        if (this instanceof C137256by) {
            C6SR.A0N(threadKey, ((C137256by) this).A00);
        }
    }

    @Override // p000X.C7n9
    public void CIx() {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            if (c6sr.A1b) {
                C6SR.A0i(c6sr);
                Iterator it = c6sr.A13.A01.iterator();
                while (it.hasNext()) {
                    ((InterfaceC164597mS) it.next()).Bwu();
                }
            }
        }
    }

    @Override // p000X.C7n9
    public void CVw(Emoji emoji) {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C6T5 c6t5 = c6sr.A0r;
            C200999gC c200999gC = (C200999gC) c6t5.A04.get();
            C146096ru c146096ru = (C146096ru) C273418w.A0D(c200999gC.A00);
            String strA00 = emoji.A00();
            Drawable drawableA00 = c146096ru.A00(null, strA00);
            if (drawableA00 == null) {
                drawableA00 = ((InterfaceC77103i2) C273418w.A0D(c200999gC.A01)).AbQ(emoji);
            }
            C6T5.A02(c6t5, new C209429xY(drawableA00, null, strA00, 0, false, false));
        }
    }

    @Override // p000X.C7n9
    public void Cfr(C6HV c6hv, MontageComposerFragmentParams.Builder builder) {
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_montage_quick_cam");
            ImmutableSet immutableSet = C6SR.A4C;
            c6sr.A1d(c6sr.A0g, c6hv, builder, navigationTriggerA03);
        }
    }

    @Override // p000X.C7n9
    public void DGV() {
        C09Z c09z;
        if (this instanceof C137256by) {
            C6SR c6sr = ((C137256by) this).A00;
            ImmutableSet immutableSet = C6SR.A4C;
            c6sr.A0y.A0N.suppressLayout(false);
            C135506Ww c135506Ww = c6sr.A1E;
            if (c135506Ww == null || (c09z = (C09Z) c135506Ww.A00.mFragmentManager.A0a("disable_title_bar_fragment_tag")) == null) {
                return;
            }
            c09z.A10();
        }
    }
}

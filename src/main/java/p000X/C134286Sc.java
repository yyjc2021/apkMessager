package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.orca.threadview.ThreadViewActivity;
import com.facebook.threadview.ThreadViewMessagesRecyclerView;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134286Sc implements InterfaceC165037nE {
    public final /* synthetic */ C6SR A00;

    public C134286Sc(C6SR c6sr) {
        this.A00 = c6sr;
    }

    @Override // p000X.InterfaceC165037nE
    public void AEc(ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(threadKey);
        c141006ie.A02(enumC28021Bz);
        ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135506Ww c135506Ww = c6sr.A1E;
        if (c135506Ww != null) {
            C34231dc c34231dc = c135506Ww.A00;
            ThreadKey threadKey2 = threadViewParams.A08;
            C7BL c7bl = c34231dc.A0a;
            if (c7bl != null) {
                c7bl.A03(threadKey2);
            }
            c34231dc.A1b(threadViewParams);
        }
    }

    @Override // p000X.InterfaceC165037nE
    public void AGh() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135506Ww c135506Ww = c6sr.A1E;
        if (c135506Ww != null) {
            C7BL c7bl = c135506Ww.A00.A0a;
            if (c7bl instanceof C1277860f) {
                C1277860f c1277860f = (C1277860f) c7bl;
                C4CP c4cp = c1277860f.A01;
                c4cp.AGg();
                Context context = c1277860f.A02.A00;
                C24750yX.A0C(context);
                c4cp.CfZ(AbstractC26426CdH.A00(context, c1277860f.A00), EnumC680738j.THREAD);
            }
        }
    }

    @Override // p000X.InterfaceC165037nE
    public Activity AXY() {
        return this.A00.getActivity();
    }

    @Override // p000X.InterfaceC165037nE
    public C40191pC AbA() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        return (C40191pC) c6sr.A1F.A0A.get();
    }

    @Override // p000X.InterfaceC165037nE
    public Fragment Api() {
        return this.A00;
    }

    @Override // p000X.InterfaceC165037nE
    public ViewGroup AzW() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        return c6sr.A0C;
    }

    @Override // p000X.InterfaceC165037nE
    public InterfaceC165107nL BBW() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        InterfaceC165107nL interfaceC165107nL = c6sr.A1H;
        if (interfaceC165107nL != null) {
            return interfaceC165107nL;
        }
        InterfaceC165107nL interfaceC165107nLA01 = ((C51p) c6sr.A33.get()).A01(c6sr);
        c6sr.A1H = interfaceC165107nLA01;
        return interfaceC165107nLA01;
    }

    @Override // p000X.InterfaceC165037nE
    public EnumC28021Bz BJI() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        return c6sr.A14;
    }

    @Override // p000X.InterfaceC165037nE
    public C142326lE BOM(Message message) {
        return C6SR.A05(message, this.A00);
    }

    @Override // p000X.InterfaceC165037nE
    public boolean BVH() {
        C137796cr c137796cr;
        LithoView lithoView;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135206Vq c135206Vq = c6sr.A1F;
        C0M4 c0m4 = c135206Vq.A0B;
        if ((c0m4.get() == null || (lithoView = ((C135316Wb) c0m4.get()).A01) == null || lithoView.getVisibility() != 0) && ((C40191pC) c135206Vq.A0A.get()).A07.A03() != null) {
            return true;
        }
        C60U c60u = c6sr.A0o;
        if (c60u == C60U.A0A) {
            c60u = c6sr.A0p;
        }
        return (c60u == null || (c137796cr = (C137796cr) c60u.A06.A02(null, C137796cr.class)) == null || c137796cr.A00.isEmpty()) ? false : true;
    }

    @Override // p000X.InterfaceC165037nE
    public boolean Bbz() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135996Ze c135996Ze = c6sr.A0t;
        return c135996Ze != null && c135996Ze.A0C.A08;
    }

    @Override // p000X.InterfaceC165037nE
    public void Bdg() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135506Ww c135506Ww = c6sr.A1E;
        AnonymousClass066.A00(c135506Ww);
        C34231dc.A0F(c135506Ww.A00);
    }

    @Override // p000X.InterfaceC165037nE
    public void Bja() {
        this.A00.A1a();
    }

    @Override // p000X.InterfaceC165037nE
    public void Bjb(MessageDeepLinkInfo messageDeepLinkInfo) {
        C6SR.A0P(messageDeepLinkInfo, this.A00, true);
    }

    @Override // p000X.InterfaceC165037nE
    public void CF6() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c6sr.A0y.A0N;
        if (threadViewMessagesRecyclerView != null) {
            threadViewMessagesRecyclerView.postInvalidate();
        }
    }

    @Override // p000X.InterfaceC165037nE
    public void CFl(ThreadKey threadKey) {
        C6SR.A0N(threadKey, this.A00);
    }

    @Override // p000X.InterfaceC165037nE
    public void CZq() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135506Ww c135506Ww = c6sr.A1E;
        AnonymousClass066.A00(c135506Ww);
        C34231dc.A0I(c135506Ww.A00);
    }

    @Override // p000X.InterfaceC165037nE
    public void CfQ(MontageComposerFragmentParams montageComposerFragmentParams) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        Intent intentA1A = ThreadViewActivity.A1A(c6sr.A07, c6sr.A0g);
        intentA1A.putExtra("should_open_camera_instantly", true);
        intentA1A.putExtra("montage_composer_fragment_params", montageComposerFragmentParams);
        AbstractC10200Or.A09(c6sr.A07, intentA1A);
    }

    @Override // p000X.InterfaceC165037nE
    public void Cfe(ExtensionParams extensionParams) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        ((C135466Wr) c6sr.A2U.get()).A01(extensionParams);
    }

    @Override // p000X.InterfaceC165037nE
    public void CgB(int i) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135506Ww c135506Ww = c6sr.A1E;
        if (c135506Ww != null) {
            C34231dc.A0K(c135506Ww.A00, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165037nE
    public void Cgh() {
        ImmutableList immutableListA0B = C6SR.A0B(this.A00);
        int size = immutableListA0B.size();
        for (int i = 0; i < size; i++) {
            C142326lE c142326lE = (C142326lE) immutableListA0B.get(i);
            EnumC105054wK enumC105054wK = EnumC105054wK.A0T;
            C138126dU c138126dU = c142326lE.A02;
            if (c138126dU != null) {
                c138126dU.A0Y(enumC105054wK);
            }
        }
    }

    @Override // p000X.InterfaceC165037nE
    public void Clu(String str) {
        C6SR.A0c(this.A00);
    }

    @Override // p000X.InterfaceC165037nE
    public void Crd(boolean z) throws Resources.NotFoundException {
        C6SR.A0t(this.A00, z);
    }

    @Override // p000X.InterfaceC165037nE
    public void CvC(C5QV c5qv, Message message) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C136646ar c136646ar = c6sr.A0a;
        if (c136646ar != null) {
            c136646ar.A1n(c5qv, message);
        }
    }

    @Override // p000X.InterfaceC165037nE
    public void DAL(C6CV c6cv) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A0v.A01(c6cv);
    }

    @Override // p000X.InterfaceC165037nE
    public void DAM(String str, String str2) {
        boolean z;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C6TP c6tp = c6sr.A0w;
        Set set = c6tp.A00;
        if (set.contains(new C10230Ou(str, str2))) {
            set.remove(new C10230Ou(str, str2));
            z = false;
        } else {
            set.add(new C10230Ou(str, str2));
            z = true;
        }
        C130996Ei c130996Ei = new C130996Ei();
        c130996Ei.A00 = str;
        c130996Ei.A01 = str2;
        c130996Ei.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (c6tp) {
            Iterator it = c6tp.A01.iterator();
            while (it.hasNext()) {
                ((C97L) it.next()).A00.A00.A01(C130996Ei.class, c130996Ei);
            }
        }
    }

    @Override // p000X.InterfaceC165037nE
    public void DGW(Message message) {
        C28051Cd c28051CdA0K;
        int iAtr;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135406Wl c135406Wl = c6sr.A1A;
        FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(c6sr);
        boolean zA1W = AbstractC93744aC.A1W(fbUserSessionA0M);
        String str = message.A1f;
        if (str != null && !c135406Wl.A00.A00.contains(str)) {
            ThreadKey threadKey = message.A0V;
            if (threadKey != null) {
                C209259xE c209259xE = (C209259xE) C273418w.A0D(c135406Wl.A04);
                FOX fox = FOX.A0f;
                ImmutableList immutableList = message.A18;
                c209259xE.A01(fox, fbUserSessionA0M, threadKey, immutableList.size() > 0 ? AbstractC93734aB.A0r(immutableList, zA1W ? 1 : 0) : null);
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(c135406Wl.A00.A00);
            builder.add((Object) str);
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0F(immutableListBuild);
            C135416Wm c135416Wm = new C135416Wm(immutableListBuild);
            C97E c97e = c135406Wl.A01;
            if (c97e != null) {
                c97e.A00.A01.A01(C135416Wm.class, c135416Wm);
            }
            c135406Wl.A00 = c135416Wm;
            C135426Wn c135426Wn = (C135426Wn) C273418w.A0D(c135406Wl.A03);
            if (threadKey != null) {
                String strA0M = AbstractC10760Rg.A0M(str, ',');
                C28051Cd c28051CdA01 = C135426Wn.A01(threadKey);
                C0M4 c0m4 = c135426Wn.A02.A00;
                String strA0q = AbstractC93754aD.A0q(C18N.A0R(c0m4), c28051CdA01);
                int i = 0;
                for (int i2 = 0; i2 < strA0q.length(); i2++) {
                    if (strA0q.charAt(i2) == ',') {
                        i++;
                    }
                }
                if (i < 3) {
                    String strA0Z = AbstractC10760Rg.A0Z(strA0q, strA0M);
                    C48c c48cA0U = C18P.A0U(c0m4);
                    c48cA0U.CkH(c28051CdA01, strA0Z);
                    c48cA0U.commit();
                }
            }
        }
        C135436Wo c135436Wo = c6sr.A19;
        C24750yX.A0G(AbstractC93734aB.A0M(c6sr), zA1W ? 1 : 0);
        if (str == null || c135436Wo.A00.A00.contains(str)) {
            return;
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(c135436Wo.A00.A00);
        arrayListA0g.add(str);
        C135446Wp c135446Wp = new C135446Wp(C18N.A0d(arrayListA0g));
        C97H c97h = c135436Wo.A01;
        if (c97h != null) {
            c97h.A00.A01.A01(C135446Wp.class, c135446Wp);
        }
        c135436Wo.A00 = c135446Wp;
        C9h9 c9h9 = (C9h9) C273418w.A0D(c135436Wo.A03);
        if (!C18N.A1X(C273418w.A09(((C182098hY) C273418w.A0D(c9h9.A01)).A00), 36322443933010819L) || (iAtr = C273418w.A0B(c9h9.A02).Atr((c28051CdA0K = C18O.A0K(AbstractC28041Cc.A03, "psf_messages_tapped/")), zA1W ? 1 : 0)) >= 3) {
            return;
        }
        C48c c48cA0A = C273418w.A0A(c9h9.A02);
        c48cA0A.CkH(c28051CdA0K, Integer.valueOf(iAtr + 1));
        c48cA0A.commit();
    }

    @Override // p000X.InterfaceC165037nE
    public void DHf() {
        C6SR.A0h(this.A00);
    }

    @Override // p000X.InterfaceC165037nE
    public void DHp(int i) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A00 = i;
        DHf();
    }

    @Override // p000X.InterfaceC165037nE
    public void DIO() {
        C6SR.A0l(this.A00);
    }

    @Override // p000X.InterfaceC165037nE
    public void DIP(ImmutableList immutableList, Runnable runnable) {
        C6SR.A0o(this.A00, immutableList, runnable);
    }
}

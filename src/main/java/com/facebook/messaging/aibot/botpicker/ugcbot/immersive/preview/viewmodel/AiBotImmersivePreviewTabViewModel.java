package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC26073CQq;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BST;
import p000X.BUv;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0G;
import p000X.C0K4;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C18O;
import p000X.C23924BRb;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27862DAx;
import p000X.C28957DjX;
import p000X.C29009Dkz;
import p000X.C2ON;
import p000X.C34781ei;
import p000X.E6D;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC60216UDy;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiBotImmersivePreviewTabViewModel extends AndroidViewModel {
    public Application A00;
    public C2ON A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public AiBotImmersiveRepository A07;
    public Set A08;
    public C0K4 A09;
    public InterfaceC43091uq A0A;
    public InterfaceC17500kW A0B;
    public C0WC A0C;
    public C0WF A0D;
    public boolean A0E;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A00(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        if (C29009Dkz.A03(27, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(aiBotImmersivePreviewTabViewModel, interfaceC09350Kg, 27);
            }
        }
        Object obj = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            boolean zA1X = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(aiBotImmersivePreviewTabViewModel.A03), aiBotImmersivePreviewTabViewModel.A02), 72340211481580035L);
            C0WF c0wf = aiBotImmersivePreviewTabViewModel.A07.A0C;
            C28957DjX c28957DjX = new C28957DjX(aiBotImmersivePreviewTabViewModel, zA1X);
            c29009DkzA01.A00 = 1;
            if (c0wf.collect(c28957DjX, c29009DkzA01) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw AbstractC22352AkD.A0t();
    }

    public static final void A01(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel, boolean z) {
        ThreadKey threadKey;
        C23924BRb c23924BRbA06 = aiBotImmersivePreviewTabViewModel.A06();
        if (c23924BRbA06 == null || (threadKey = c23924BRbA06.A0B) == null) {
            return;
        }
        InterfaceC43091uq interfaceC43091uq = aiBotImmersivePreviewTabViewModel.A0A;
        BUv bUv = new BUv();
        bUv.A00 = threadKey;
        bUv.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC43091uq.DGA(bUv);
    }

    public static final void A02(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel, boolean z) {
        Object value;
        E6D e6d;
        InterfaceC60216UDy interfaceC60216UDy;
        int i;
        boolean z2;
        String str;
        int i2;
        boolean zA0Q;
        C0WC c0wc = aiBotImmersivePreviewTabViewModel.A0C;
        do {
            value = c0wc.getValue();
            BST bst = (BST) value;
            e6d = bst.A02;
            interfaceC60216UDy = bst.A04;
            i = bst.A00;
            z2 = bst.A05;
            str = bst.A03;
            i2 = bst.A01;
            zA0Q = C24750yX.A0Q(0, e6d, interfaceC60216UDy);
        } while (!c0wc.AH4(value, new BST(e6d, str, interfaceC60216UDy, i, i2, z2, z)));
        if (!aiBotImmersivePreviewTabViewModel.A0E || z) {
            return;
        }
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel.A06);
        C2ON c2on = aiBotImmersivePreviewTabViewModel.A01;
        C23924BRb c23924BRbA06 = aiBotImmersivePreviewTabViewModel.A06();
        String str2 = c23924BRbA06 != null ? c23924BRbA06.A0I : null;
        C23924BRb c23924BRbA062 = aiBotImmersivePreviewTabViewModel.A06();
        String str3 = c23924BRbA062 != null ? c23924BRbA062.A0D : null;
        C23924BRb c23924BRbA063 = aiBotImmersivePreviewTabViewModel.A06();
        String str4 = c23924BRbA063 != null ? c23924BRbA063.A0H : null;
        Integer numA00 = BST.A00(aiBotImmersivePreviewTabViewModel.A0D);
        String str5 = aiBotImmersivePreviewTabViewModel.A07.A06;
        boolean zA1Y = AbstractC22360AkL.A1Y(aiBotImmersivePreviewTabViewModel.A06(), zA0Q ? 1 : 0);
        long jA02 = C27862DAx.A02(str2);
        long jA01 = C27862DAx.A01(str3);
        if (str3 == null) {
            str4 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "video_intro_paused", str4, str5, C27862DAx.A04(zA0Q, zA0Q, zA1Y), C18O.A0x("agent_index", AbstractC93754aD.A0s(numA00)), 0);
    }

    public static final boolean A03(C23924BRb c23924BRb, AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel) {
        return c23924BRb != null && AbstractC22357AkI.A0P(aiBotImmersivePreviewTabViewModel.A03).A1I(aiBotImmersivePreviewTabViewModel.A02, c23924BRb.A0B);
    }

    public static final boolean A04(C23924BRb c23924BRb, AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel) {
        return c23924BRb != null && c23924BRb.A0f && A03(aiBotImmersivePreviewTabViewModel.A06(), aiBotImmersivePreviewTabViewModel);
    }

    public static boolean A05(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel) {
        return A04(aiBotImmersivePreviewTabViewModel.A06(), aiBotImmersivePreviewTabViewModel);
    }

    public final C23924BRb A06() {
        AbstractC26073CQq abstractC26073CQq = (AbstractC26073CQq) AbstractC12100Xa.A0a(((BST) this.A0C.getValue()).A04, ((BST) this.A0C.getValue()).A00);
        if (abstractC26073CQq == null || !(abstractC26073CQq instanceof C0G)) {
            return null;
        }
        return ((C0G) abstractC26073CQq).A00;
    }
}

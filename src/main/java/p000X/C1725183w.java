package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.viewer.MontageViewerActivity;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.83w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1725183w implements InterfaceC22350AkB {
    public static final Set A05;
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final EnumC93794aH A04;

    static {
        Set setSingleton = Collections.singleton("xma_open_story");
        C24750yX.A0C(setSingleton);
        A05 = setSingleton;
    }

    public C1725183w(Context context, FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        C18Q.A0J(1, context, enumC93794aH, threadKey, fbUserSession);
        this.A01 = context;
        this.A04 = enumC93794aH;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(98672);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    @Override // p000X.InterfaceC22350AkB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        Uri uriA04;
        MontageCard montageCard;
        boolean z;
        C24750yX.A0G(view, 0);
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (!A05.contains(c130906Du.A06)) {
            return false;
        }
        C273418w.A0G(this.A00);
        Context contextA0B = AbstractC93734aB.A0B(view);
        EnumC93794aH enumC93794aH = this.A04;
        FbUserSession fbUserSession = this.A02;
        boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(AbstractC1277960g.A00), 36323539150197030L);
        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
        boolean z2 = interfaceC1519178w instanceof C130906Du;
        if (z2) {
            C24750yX.A0K(interfaceC1519178w, AbstractC93724aA.A00(3));
            if (((C130906Du) interfaceC1519178w).A06.equals("xma_open_story") && zA1X && (montageCard = (MontageCard) AbstractC12100Xa.A0a(((AnonymousClass443) C1C7.A05(fbUserSession, 65743)).BeE(AbstractC93754aD.A09(AbstractC18180ln.A0g(c113955Wf.A0F))), 0)) != null) {
                C5QF c5qf = new C5QF();
                c5qf.A0D(montageCard.A0G);
                c5qf.A1q = montageCard.A0K;
                Message messageA0g = AbstractC93734aB.A0g(c5qf);
                C55052cz c55052cz = MontageBucketPreview.A0H;
                MontageUser montageUser = montageCard.A08;
                String str = montageUser != null ? montageUser.A02 : null;
                boolean z3 = montageCard.A0Q;
                if (!z3) {
                    z = montageCard.A0R;
                }
                Intent intentA1A = MontageViewerActivity.A1A(contextA0B, messageA0g, c55052cz.A01(montageCard, str, 1, z, z3), EnumC143056mU.A0R, "");
                C24750yX.A0C(intentA1A);
                AbstractC10200Or.A09(contextA0B, intentA1A);
                return true;
            }
        }
        GTB gtb = (GTB) AbstractC272018e.A05(101283);
        C15450fI c15450fI = new C15450fI(new C16070gR("android.intent.action.VIEW"), C0RG.A0N);
        C24750yX.A0G(gtb, 4);
        if (interfaceC1519178w instanceof C7JX) {
            try {
                uriA04 = C0C4.A04(((C7JX) interfaceC1519178w).A01);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        } else {
            if (!z2) {
                throw C18P.A0d(interfaceC1519178w, "Unrecognized CTA type when handling story share action, CTA: ", AnonymousClass001.A0k());
            }
            uriA04 = ((C130906Du) interfaceC1519178w).A00;
        }
        if (uriA04 != null && !c15450fI.Bd4(contextA0B, uriA04)) {
            gtb.A0D(contextA0B, uriA04, fbUserSession, enumC93794aH);
            return true;
        }
        return true;
    }
}

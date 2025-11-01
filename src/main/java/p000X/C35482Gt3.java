package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Gt3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35482Gt3 implements InterfaceC36383HQi {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C33924FyD A08;
    public AbstractC32578FQc A09;
    public BroadcastFlowIntentModel A0A;
    public GE0 A0B;
    public InterfaceC36314HNp A0C;
    public InterfaceC36317HNs A0D;
    public InterfaceC36404HRe A0E;
    public HQG A0F;
    public C33934FyO A0G;
    public HR3 A0H;
    public SettableFuture A0I;

    private final MediaResource A00() {
        BroadcastFlowIntentModel broadcastFlowIntentModel = this.A0A;
        if (!(broadcastFlowIntentModel instanceof ForwardIntentModel)) {
            return null;
        }
        C24750yX.A0K(broadcastFlowIntentModel, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel");
        Message message = ((ForwardIntentModel) broadcastFlowIntentModel).A00;
        ImmutableList immutableListA0E = ((C83343tv) C273418w.A0D(this.A02)).A0E(message);
        C24750yX.A0C(immutableListA0E);
        VideoAttachmentData videoAttachmentDataA0C = ((C83343tv) C273418w.A0D(this.A02)).A0C(message);
        if (immutableListA0E.isEmpty()) {
            if (videoAttachmentDataA0C != null) {
                return AbstractC157557aE.A01(videoAttachmentDataA0C, message);
            }
            return null;
        }
        Object objA0U = AbstractC12100Xa.A0U(immutableListA0E);
        C24750yX.A0C(objA0U);
        return AbstractC157557aE.A00((ImageAttachmentData) objA0U, message);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if ((r0 != null ? r0.A0R : null) == p000X.C5VO.A0I) goto L25;
     */
    @Override // p000X.InterfaceC36383HQi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPt(FbUserSession fbUserSession, BroadcastFlowMnetItem broadcastFlowMnetItem) throws NumberFormatException {
        C273418w.A0G(this.A07);
        String strA0j = AbstractC93744aC.A0j();
        if (broadcastFlowMnetItem != null) {
            ((C34358GJt) AbstractC272018e.A05(99969)).A01(fbUserSession, broadcastFlowMnetItem, strA0j);
        }
        BroadcastFlowIntentModel broadcastFlowIntentModel = this.A0A;
        if (broadcastFlowIntentModel != null && (broadcastFlowIntentModel instanceof ForwardIntentModel) && EnumC32463FLf.A0A == broadcastFlowIntentModel.BDW() && A00() != null) {
            C273418w.A0G(this.A05);
            MediaResource mediaResourceA00 = A00();
            if ((mediaResourceA00 != null ? mediaResourceA00.A0R : null) != C5VO.A0G) {
                if (C18N.A1X(AbstractC165617oR.A0Q(this.A05), 72340937325680819L)) {
                    MediaResource mediaResourceA002 = A00();
                }
            }
            C6HV c6hv = C6HV.A05;
            MediaResource mediaResourceA003 = A00();
            Context context = this.A0C.getContext();
            if (context != null) {
                ((C51p) C273418w.A0D(this.A06)).A00(context).AHf(new FDL(1, fbUserSession, c6hv, this, mediaResourceA003), AbstractC105624xc.A00);
                return;
            }
            return;
        }
        InterfaceC36404HRe interfaceC36404HRe = this.A0E;
        if (interfaceC36404HRe == null) {
            C24750yX.A0O("store");
            throw C0RU.createAndThrow();
        }
        if (!interfaceC36404HRe.B0k().A0t) {
            this.A0F.CvI();
            return;
        }
        FwE fwE = (FwE) C273418w.A0D(this.A03);
        Context context2 = this.A0C.getContext();
        C33935FyP c33935FyP = new C33935FyP(this);
        if (context2 != null) {
            C23061AwO c23061AwOA0Y = ECI.A0Y(context2, fwE.A00);
            c23061AwOA0Y.A0M(2132027604);
            c23061AwOA0Y.A05(2132027303);
            c23061AwOA0Y.A04();
            c23061AwOA0Y.A06(GTM.A00);
            GUS.A02(c23061AwOA0Y, c33935FyP, 59, 2132027249);
            c23061AwOA0Y.A08(GU2.A00);
            c23061AwOA0Y.A03();
        }
    }

    @Override // p000X.InterfaceC36383HQi
    public void C1O() {
        EW4 ew4 = this.A08.A00;
        FragmentActivity activity = ew4.getActivity();
        if (activity == null || ew4.A0G == null || !activity.getIntent().getBooleanExtra("extra_should_bcf_return_result", false) || !ew4.getActivity().getIntent().getBooleanExtra("extra_should_bcf_skip_navigation_after_share", false)) {
            Intent intentA00 = ((C34155G9s) ew4.A0g.get()).A00();
            intentA00.addFlags(335544320);
            AbstractC10200Or.A09(ew4.requireContext(), intentA00);
            EW4.A06(ew4);
            return;
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra(AbstractC76793hO.A00(457), true);
        ew4.getActivity().setResult(-1, intentA03);
        ew4.getActivity().finish();
    }

    @Override // p000X.InterfaceC36383HQi
    public void Cfs() {
        EW4 ew4 = this.A08.A00;
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
        AbstractC93734aB.A1H(intentA08, "fb-messenger://settings/montage");
        AbstractC10200Or.A09(ew4.requireContext(), intentA08);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @Override // p000X.InterfaceC36383HQi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DHv(boolean z) {
        BroadcastFlowIntentModel broadcastFlowIntentModelA00;
        boolean z2;
        ListenableFuture listenableFutureAu4 = this.A0D.Au4();
        if (!listenableFutureAu4.isDone() || (broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(listenableFutureAu4, "checkIsMontageInboxShareIntent")) == null) {
            return;
        }
        boolean z3 = broadcastFlowIntentModelA00 instanceof MontageShareIntentModel;
        InterfaceC36404HRe interfaceC36404HRe = this.A0E;
        if (interfaceC36404HRe == null) {
            C24750yX.A0O("store");
            throw C0RU.createAndThrow();
        }
        G6B g6bB0n = interfaceC36404HRe.B0n();
        if (z3) {
            z2 = z;
        }
        g6bB0n.A0w = z2;
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
    }
}

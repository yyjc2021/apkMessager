package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.io.IOException;

/* renamed from: X.DPj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28185DPj implements InterfaceC30149EAj {
    public final /* synthetic */ QrCodeBottomSheetFragment A00;

    public C28185DPj(QrCodeBottomSheetFragment qrCodeBottomSheetFragment) {
        this.A00 = qrCodeBottomSheetFragment;
    }

    @Override // p000X.InterfaceC30149EAj
    public void Bvr() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b5, code lost:
    
        r6 = "invite_link_settings";
     */
    @Override // p000X.InterfaceC30149EAj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CPv() {
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        QrCodeBottomSheetFragment qrCodeBottomSheetFragment = this.A00;
        Object objA0l = AbstractC165617oR.A0l(qrCodeBottomSheetFragment, 66203);
        CHG chg = MigBottomSheetDialogFragment.A00;
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(qrCodeBottomSheetFragment.A0A);
        String str = qrCodeBottomSheetFragment.A04;
        int iHashCode = str.hashCode();
        String str2 = null;
        str2 = null;
        str2 = null;
        str2 = null;
        if (iHashCode != -1592068801) {
            if (iHashCode != -1583681644) {
            }
        } else if (str.equals("direct_invite_sheet")) {
            ThreadSummary threadSummary = qrCodeBottomSheetFragment.A01;
            str2 = ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "direct_invite_sheet" : "community_direct_invite_sheet";
        }
        String strA1f = qrCodeBottomSheetFragment.A1f();
        ThreadSummary threadSummary2 = qrCodeBottomSheetFragment.A01;
        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, strA1f, ThreadKey.A0a(threadSummary2 != null ? threadSummary2.A0i : null) ? "render_chat_reset_qr_code_confirmation" : "render_community_reset_qr_code_confirmation", str2, null, null));
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(qrCodeBottomSheetFragment, c93784aGA0l);
        AbstractC22355AkG.A14(AbstractC93744aC.A05(qrCodeBottomSheetFragment), c23061AwOA0V, 2132031256);
        AbstractC22354AkF.A13(AbstractC93744aC.A05(qrCodeBottomSheetFragment), c23061AwOA0V, 2132031258);
        c23061AwOA0V.A04();
        DDF.A01(c23061AwOA0V, AbstractC93744aC.A05(qrCodeBottomSheetFragment).getString(2132031259), qrCodeBottomSheetFragment, 114);
        DDF.A00(c23061AwOA0V, AbstractC93744aC.A05(qrCodeBottomSheetFragment).getString(2132031257), qrCodeBottomSheetFragment, 115);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0V.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new DDM(4, objA0l, dialogInterfaceC37358HogA0L, qrCodeBottomSheetFragment));
        dialogInterfaceC37358HogA0L.show();
    }

    @Override // p000X.InterfaceC30149EAj
    public void CRJ() {
        C09370Kj c09370KjA06;
        QrCodeBottomSheetFragment qrCodeBottomSheetFragment = this.A00;
        Uri uriA00 = null;
        try {
            c09370KjA06 = QrCodeBottomSheetFragment.A06(qrCodeBottomSheetFragment);
        } catch (IOException unused) {
        }
        if (c09370KjA06 != null) {
            uriA00 = c09370KjA06.A00().A00(qrCodeBottomSheetFragment.requireContext());
            if (uriA00 != null) {
                C137366cA c137366cA = (C137366cA) C272118f.A01(66230);
                C51q c51qA00 = AbstractC22359AkK.A0p().A00(qrCodeBottomSheetFragment.getContext());
                FbUserSession fbUserSession = qrCodeBottomSheetFragment.fbUserSession;
                CallerContext callerContext = qrCodeBottomSheetFragment.A09;
                C24750yX.A0C(callerContext);
                Context contextRequireContext = qrCodeBottomSheetFragment.requireContext();
                String strA0t = C18N.A0t(qrCodeBottomSheetFragment.requireContext(), 2132031262);
                String strA0t2 = C18N.A0t(qrCodeBottomSheetFragment.requireContext(), 2132031254);
                C24750yX.A0G(fbUserSession, 0);
                C137366cA.A02(uriA00, fbUserSession, callerContext);
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                C137366cA.A01(contextRequireContext, fbUserSession, callerContext, c137366cA, new SaveMediaParams(uriA00, num, strA0t2, strA0t, false, false), c51qA00);
                QrCodeBottomSheetFragment.A0F(qrCodeBottomSheetFragment, "save_qr_code");
            }
        }
    }

    @Override // p000X.InterfaceC30149EAj
    public void CRX() {
    }

    @Override // p000X.InterfaceC30149EAj
    public void CU7() {
        String string;
        Resources resources;
        QrCodeBottomSheetFragment qrCodeBottomSheetFragment = this.A00;
        C09370Kj c09370KjA06 = QrCodeBottomSheetFragment.A06(qrCodeBottomSheetFragment);
        if (c09370KjA06 != null) {
            Intent intentA08 = AnonymousClass001.A08("android.intent.action.SEND");
            c09370KjA06.A00().A01(qrCodeBottomSheetFragment.requireContext(), intentA08, false);
            intentA08.setType("image/*");
            Context context = qrCodeBottomSheetFragment.getContext();
            if (context == null || (resources = context.getResources()) == null || (string = resources.getString(2132033027)) == null) {
                string = "";
            }
            AbstractC10200Or.A0B(qrCodeBottomSheetFragment.getContext(), Intent.createChooser(intentA08, string));
            QrCodeBottomSheetFragment.A0F(qrCodeBottomSheetFragment, C18M.A00(577));
        }
    }
}

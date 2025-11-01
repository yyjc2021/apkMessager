package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;

/* loaded from: classes5.dex */
public final class A7n implements View.OnClickListener {

    /* renamed from: $t */
    public final int f728$t;
    public final Object A00;
    public final boolean A01;

    public A7n(int i, Object obj, boolean z) {
        this.f728$t = i;
        this.A01 = z;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f728$t) {
            case 0:
                iA05 = C0DX.A05(662155498);
                if (this.A01) {
                    JSS jss = (JSS) this.A00;
                    jss.A01.post(new KQZ(jss));
                }
                ((JSS) this.A00).A03.onCancel();
                i = 988745543;
                break;
            case 1:
                iA05 = C0DX.A05(-621780580);
                boolean z = this.A01;
                PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation = (PublicChannelsThreadPreviewHintCardImplementation) this.A00;
                if (z) {
                    C135196Vp c135196Vp = publicChannelsThreadPreviewHintCardImplementation.A0B;
                    if (c135196Vp != null) {
                        c135196Vp.A00.A00 = true;
                        c135196Vp.A00();
                    }
                    PublicChannelsThreadPreviewHintCardImplementation.A02(publicChannelsThreadPreviewHintCardImplementation);
                } else {
                    ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A09;
                    if (threadSummary != null) {
                        if (threadSummary.A2F) {
                            String strA01 = PublicChannelsThreadPreviewHintCardImplementation.A01(publicChannelsThreadPreviewHintCardImplementation);
                            if (C2TH.A08(threadSummary)) {
                                ((C30185ECc) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A03)).A0I(publicChannelsThreadPreviewHintCardImplementation.A01, strA01, threadSummary.A0i.A04);
                            } else if (C2TH.A07(threadSummary)) {
                                C22369AkV.A00.A09(threadSummary.A0i.A04, strA01);
                            }
                            C179708cY c179708cY = (C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06);
                            ThreadKey threadKey = threadSummary.A0i;
                            C24750yX.A0C(threadKey);
                            c179708cY.A06(threadKey, "attempt_to_decline_invite_started");
                            C21069A1b c21069A1b = C21069A1b.A00;
                            FbUserSession fbUserSession = publicChannelsThreadPreviewHintCardImplementation.A01;
                            c21069A1b.A00(fbUserSession, strA01);
                            ((SJ0) AbstractC29061Hl.A06(fbUserSession, 68617)).A02(new C187208rO(publicChannelsThreadPreviewHintCardImplementation, 25), AbstractC165607oQ.A12(threadKey), String.valueOf(threadSummary.A0R), strA01, 3);
                        }
                        InterfaceC165037nE interfaceC165037nE = publicChannelsThreadPreviewHintCardImplementation.A0A;
                        if (interfaceC165037nE != null) {
                            interfaceC165037nE.Bdg();
                        }
                    }
                }
                i = 1632803626;
                break;
            default:
                iA05 = C0DX.A05(438950622);
                boolean z2 = this.A01;
                GeneratedStickerSearchFragment generatedStickerSearchFragment = (GeneratedStickerSearchFragment) this.A00;
                if (z2) {
                    GeneratedStickerSearchFragment.A0A(generatedStickerSearchFragment);
                } else {
                    generatedStickerSearchFragment.A0M = false;
                    GeneratedStickerSearchFragment.A0F(generatedStickerSearchFragment, generatedStickerSearchFragment.A1R(), false);
                }
                i = 1866404277;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}

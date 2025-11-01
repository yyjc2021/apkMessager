package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes5.dex */
public final class AOH implements C4LW {

    /* renamed from: $t */
    public final int f827$t;
    public final Object A00;
    public final String A01;

    public AOH(String str, Object obj, int i) {
        this.f827$t = i;
        this.A01 = str;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f827$t) {
            case 0:
                return;
            case 1:
                C207639tI.A00((C207639tI) this.A00, this.A01, false);
                return;
            case 2:
                AbstractC165607oQ.A1D((Context) this.A00, 2132026336, 0);
                return;
            case 3:
                C18960nH.A0J(AbstractC93724aA.A00(787), "Failure to send reaction.", th);
                return;
            case 4:
                C24750yX.A0G(th, 0);
                C8JM c8jm = (C8JM) C273418w.A0D(((C176318La) this.A00).A03);
                String message = th.getMessage();
                String str = this.A01;
                C56332fO c56332fOA00 = C8JM.A00(c8jm, "link_revoke_failed");
                if (c56332fOA00 != null) {
                    c56332fOA00.A0C("links_error_details", message);
                    c56332fOA00.A0C("links_link_url", str);
                    c56332fOA00.Beo();
                }
                C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. Error: %s url: %s.", "link_revoke_failed", message, str);
                return;
            case 5:
                C183268jp.A02((C183268jp) this.A00, this.A01);
                return;
            default:
                C7QJ c7qj = (C7QJ) ((C118115h4) this.A00).A08.get();
                String str2 = this.A01;
                synchronized (c7qj) {
                    String message2 = (th.getCause() == null || th.getCause().getMessage() == null) ? th.getMessage() : th.getCause().getMessage();
                    if (message2 != null) {
                        c7qj.A00.markerAnnotate(188226264, str2.hashCode(), "failure_reason", message2);
                    }
                    c7qj.A00.markerEnd(188226264, str2.hashCode(), (short) 3);
                }
                return;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Resources.NotFoundException {
        HT4 ht4;
        HT4 ht4A0F;
        HT4 ht4A0J;
        HT4 ht42;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        InterfaceC164457mD interfaceC164457mD;
        HT4 ht43;
        HT4 ht4A0J4;
        TreeJNI treeJNIA0L;
        Resources resources;
        int i;
        switch (this.f827$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, C9ES.class, -1756425186)) == null || (ht4A0J = C18N.A0J(ht4A0F, C9ER.class, 92645877, 930552731)) == null || (ht42 = (HT4) ht4A0J.A0N(C9EQ.class, 126029995)) == null || (ht4A0J2 = C18N.A0J(ht42, C9EP.class, -664008627, 717993062)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, C9EO.class, -1084680700, 878471901)) == null || !ht4A0J3.getBooleanValue(-1867169789)) {
                    return;
                }
                FUD fud = (FUD) C273418w.A0D(((C141806kE) this.A00).A03);
                String str = this.A01;
                String strA0t = ht4A0J3.A0t(-1739105871);
                if (strA0t == null) {
                    strA0t = "";
                }
                C48c c48cA0A = C273418w.A0A(fud.A00);
                c48cA0A.CkF(fud.A01.A06(str), strA0t);
                c48cA0A.commit();
                return;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                C207639tI.A00((C207639tI) this.A00, this.A01, (abstractC1519679d2 == null || (ht43 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J4 = C18N.A0J(ht43, C9EV.class, 1026442562, 601902225)) == null || (treeJNIA0L = ht4A0J4.A0L(1429193398, C9EU.class, 2018655471)) == null) ? false : treeJNIA0L.getBooleanValue(-218179558));
                return;
            case 2:
                DownloadedMedia downloadedMedia = (DownloadedMedia) obj;
                String string = this.A01;
                if (string == null) {
                    if (downloadedMedia == null) {
                        string = "";
                    } else {
                        int iIntValue = downloadedMedia.A01.intValue();
                        if (iIntValue == 0) {
                            resources = ((Context) this.A00).getResources();
                            i = 2132026337;
                        } else if (iIntValue != 1) {
                            if (iIntValue == 2) {
                                resources = ((Context) this.A00).getResources();
                                i = 2132026336;
                            }
                            string = "";
                        } else {
                            resources = ((Context) this.A00).getResources();
                            i = 2132026335;
                        }
                        string = resources.getString(i);
                    }
                }
                AbstractC165607oQ.A1G((Context) this.A00, string, 0);
                return;
            case 3:
                Boolean bool = (Boolean) obj;
                AnonymousClass066.A00(bool);
                if (bool.booleanValue()) {
                    MessageReactionsOverlayFragment messageReactionsOverlayFragment = (MessageReactionsOverlayFragment) this.A00;
                    Capabilities capabilities = MessageReactionsOverlayFragment.A0e;
                    messageReactionsOverlayFragment.A0G = true;
                    C181488gO c181488gO = messageReactionsOverlayFragment.A0C;
                    if (c181488gO != null) {
                        c181488gO.A06.A00();
                    }
                    String str2 = this.A01;
                    if (str2 != null && (interfaceC164457mD = messageReactionsOverlayFragment.A07) != null) {
                        interfaceC164457mD.D3q(str2);
                    }
                    MessageReactionsOverlayFragment.A0B(messageReactionsOverlayFragment, true);
                    if (str2 != null) {
                        Bundle bundleA0G = C18N.A0G();
                        C184108lM c184108lM = (C184108lM) messageReactionsOverlayFragment.A0V.get();
                        AnonymousClass066.A00(messageReactionsOverlayFragment.A01);
                        bundleA0G.putParcelable("emoji", C2IP.A03((C2IP) AbstractC165627oS.A0y(c184108lM.A01), str2));
                        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) messageReactionsOverlayFragment.A0R.get();
                        CallerContext callerContext = MessageReactionsOverlayFragment.A0f;
                        FbUserSession fbUserSession = messageReactionsOverlayFragment.A01;
                        AnonymousClass066.A00(fbUserSession);
                        C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContext, blueServiceOperationFactory, C18M.A00(16), 1474916719), true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                C8JM c8jm = (C8JM) C273418w.A0D(((C176318La) this.A00).A03);
                String str3 = this.A01;
                C8JM.A07(c8jm, "link_revoked", str3);
                C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. url: %s.", "link_revoked", str3);
                return;
            case 5:
                C183288jr c183288jr = (C183288jr) obj;
                C183268jp c183268jp = (C183268jp) this.A00;
                boolean zA1X = C18N.A1X(C1CO.A08(), 2342165281348078365L);
                String str4 = this.A01;
                if (zA1X) {
                    c183268jp.A04(c183288jr, str4);
                    C183268jp.A02(c183268jp, str4);
                    return;
                } else {
                    C183268jp.A02(c183268jp, str4);
                    c183268jp.A04(c183288jr, str4);
                    return;
                }
            default:
                C7QJ c7qj = (C7QJ) ((C118115h4) this.A00).A08.get();
                String str5 = this.A01;
                synchronized (c7qj) {
                    c7qj.A00.markerEnd(188226264, str5.hashCode(), (short) 2);
                }
                return;
        }
    }
}

package p000X;

import android.content.Context;
import com.facebook.chatheads.view.ChatHeadCloseTargetView;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.CancellationException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Tnb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59394Tnb implements C4LW {

    /* renamed from: $t */
    public final int f3424$t;
    public final Object A00;
    public final Object A01;

    public C59394Tnb(Object obj, Object obj2, int i) {
        this.f3424$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static void A00(C59394Tnb c59394Tnb, String str) {
        C18960nH.A02(C32190F4p.class, str);
        ((AbstractC62992t9) ((C3VJ) c59394Tnb.A00).A03).setException(new NullPointerException(str));
    }

    public static void A01(ListenableFuture listenableFuture, Object obj, Object obj2, int i) {
        C1E6.A0D(new C59394Tnb(obj, obj2, i), listenableFuture);
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f3424$t) {
            case 0:
                break;
            case 1:
            case 2:
            default:
                ((U9O) this.A01).onFailure(th);
                break;
            case 3:
                if (!(th instanceof CancellationException)) {
                    C56319S0n c56319S0n = (C56319S0n) this.A00;
                    int i = C56319S0n.A1m;
                    c56319S0n.A0T.softReport("ChatHeadWindowManager", "collapse failed on hiding thread controller", th);
                }
                ((AbstractC62992t9) this.A01).set(null);
                C56319S0n c56319S0n2 = (C56319S0n) this.A00;
                int i2 = C56319S0n.A1m;
                C273418w.A0C(((TAQ) c56319S0n2.A0b.get()).A00).markerEnd(937171283, (short) 3);
                break;
            case 4:
                if (!(th instanceof CancellationException)) {
                    InterfaceC17310kC interfaceC17310kC = C18960nH.A01;
                    C56319S0n c56319S0n3 = (C56319S0n) this.A00;
                    int i3 = C56319S0n.A1m;
                    C0NH c0nh = c56319S0n3.A0T;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Got exception opening chat head of type: ");
                    c0nh.softReport("ChatHeadWindowManager", AnonymousClass001.A0b(this.A01, sbA0k), th);
                    break;
                }
                break;
            case 5:
                if (!(th instanceof CancellationException)) {
                    InterfaceC17310kC interfaceC17310kC2 = C18960nH.A01;
                    C56319S0n c56319S0n4 = (C56319S0n) this.A00;
                    int i4 = C56319S0n.A1m;
                    c56319S0n4.A0T.softReport("ChatHeadWindowManager", "Got exception opening dive head", th);
                    break;
                }
                break;
            case 6:
                if (!(th instanceof CancellationException)) {
                    C18960nH.A08(C32190F4p.class, "Failed to get latest image request from ImagePipelineWrapper.", th, C18N.A1Z());
                    break;
                }
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException {
        Object obj2;
        Object obj3;
        switch (this.f3424$t) {
            case 0:
                ChatHeadCloseTargetView chatHeadCloseTargetView = (ChatHeadCloseTargetView) this.A00;
                ChatHeadCloseTargetView.A02(chatHeadCloseTargetView, chatHeadCloseTargetView.A00, chatHeadCloseTargetView.A01);
                break;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (obj3 = abstractC1519679d.A03) != null) {
                    ((U9O) this.A01).CYH(null, new TAG((C58462jc) obj3));
                    break;
                }
                break;
            case 2:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                ((U9O) this.A01).CYH(null, (abstractC1519679d2 == null || (obj2 = abstractC1519679d2.A03) == null) ? null : new TAI((C58462jc) obj2));
                break;
            case 3:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                if (!c56319S0n.A1g) {
                    BubbleView bubbleView = c56319S0n.A0S;
                    C0CO.A02(bubbleView);
                    UB0 ub0A0T = AbstractC56224RyX.A0T(bubbleView);
                    if (ub0A0T != null) {
                        ub0A0T.Bxv();
                    }
                    C56319S0n.A0B(c56319S0n);
                    C56319S0n.A0W(c56319S0n);
                    if (c56319S0n.A17 != null) {
                        c56319S0n.A1D();
                        C58432TFd c58432TFd = c56319S0n.A17;
                        ChatHeadService chatHeadService = c58432TFd.A01;
                        ImmutableSet immutableSet = ChatHeadService.A0x;
                        ((C5VM) chatHeadService.A0Z.get()).A00(c58432TFd.A00, "COLLAPSED");
                        C49Y c49y = chatHeadService.A03;
                        if (c49y != null) {
                            c49y.Cur(AnonymousClass001.A08("chat_head_collapsed"));
                        }
                    }
                    if (c56319S0n.A1K != null && ((C51432Pj) c56319S0n.A0m.get()).A01(c56319S0n.A0L) && C0DB.A01(c56319S0n.A1Z)) {
                        C56319S0n.A0c(c56319S0n);
                    }
                    ((AbstractC62992t9) this.A01).set(null);
                    C273418w.A0C(((TAQ) c56319S0n.A0b.get()).A00).markerEnd(937171283, (short) 2);
                    break;
                }
                break;
            case 4:
                C56319S0n c56319S0n2 = (C56319S0n) this.A00;
                int i = C56319S0n.A1m;
                if (!c56319S0n2.A1e && c56319S0n2.A1g) {
                    C56319S0n.A0R((SUL) this.A01, c56319S0n2);
                    c56319S0n2.A1i = true;
                    C56319S0n.A09(c56319S0n2);
                    break;
                }
                break;
            case 5:
                C56319S0n c56319S0n3 = (C56319S0n) this.A00;
                int i2 = C56319S0n.A1m;
                if (!c56319S0n3.A1e && c56319S0n3.A1g) {
                    SUL sul = SUL.INBOX_HEAD;
                    C56319S0n.A0R(sul, c56319S0n3);
                    c56319S0n3.A1i = true;
                    C56319S0n.A09(c56319S0n3);
                    C5PQ c5pq = c56319S0n3.A1N;
                    if (C18N.A1X(C1CO.A0B(c56319S0n3.A0L, 0), 36323629344117095L)) {
                        C5PQ.A00(c5pq);
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA15.put("uncollapse_landing", "inbox");
                        jSONObjectA15.put("legacy_table_source", "messenger_chat_head_events");
                        TTn.A02("uncollapse", "UNDEFINED", jSONObjectA15);
                    }
                    if (ECG.A1a(C1CO.A08(), 36323629344182632L)) {
                        C5PQ.A01(c5pq);
                        C186048pM.A02(EnumC186058pN.INBOX, null, 2);
                    }
                    BubbleView bubbleView2 = c56319S0n3.A0S;
                    C0CO.A02(bubbleView2);
                    UB0 ub0 = (UB0) bubbleView2.A0M.get(sul);
                    C0CO.A02(ub0);
                    Number number = (Number) this.A01;
                    C24750yX.A0G(number, 0);
                    ((F05) ((InterfaceC60180UCk) ub0)).A0J.A1d(number.intValue() == 2 ? EnumC34711eb.A08 : EnumC34711eb.A0A);
                    break;
                }
                break;
            default:
                C69613Gn c69613Gn = (C69613Gn) obj;
                if (c69613Gn != null) {
                    if (((ImageAttachmentData) this.A01).A0C != null) {
                        C2CD c2cd = (C2CD) AbstractC53412Zr.A09(c69613Gn.A00, null);
                        if (c2cd != null) {
                            C3VJ c3vj = (C3VJ) this.A00;
                            C32190F4p.A00((Context) c3vj.A01, c2cd, (C32190F4p) c3vj.A00, (SettableFuture) c3vj.A03, c3vj.A04);
                            break;
                        } else {
                            A00(this, "Image fetch info returned has no first available image request");
                            break;
                        }
                    } else {
                        A00(this, C18M.A00(808));
                        break;
                    }
                } else {
                    A00(this, "Fetching latest image request returned null");
                    break;
                }
        }
    }
}

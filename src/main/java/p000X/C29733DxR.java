package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.DxR */
/* loaded from: classes6.dex */
public final class C29733DxR extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1543$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29733DxR(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(1);
        this.f1543$t = i;
        this.A02 = obj;
        this.A00 = obj2;
        this.A04 = z;
        this.A03 = obj3;
        this.A01 = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00bb  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        D4Z d4z;
        Function0 function0A00;
        Function3 function3;
        BTN btn;
        boolean z2;
        switch (this.f1543$t) {
            case 0:
                CCR ccr = (CCR) obj;
                C24750yX.A0G(ccr, 0);
                Long l = (Long) this.A00;
                Long l2 = (Long) this.A01;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkDataA00 = C27781D3x.A00.A00(ccr);
                D88 d88 = EBG.A01;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkDataA002 = D88.A00(communityMessagingInviteLinkDataA00, l, l2);
                DAS das = (DAS) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                boolean z3 = this.A04;
                if (communityMessagingInviteLinkDataA002.A0L && !D4Z.A00(communityMessagingInviteLinkDataA002)) {
                    if (!z3) {
                        DAS.A00(das).A01(communityMessagingInviteLinkDataA002, "skip_join_sheet");
                        das.A0F.A00(communityMessagingInviteLinkDataA002, C22592AoB.A00(das, 22));
                        break;
                    } else {
                        SettableFuture settableFutureA0f = C18N.A0f();
                        C28534DcO c28534DcOA00 = C28534DcO.A00(settableFutureA0f, 20);
                        Long l3 = communityMessagingInviteLinkDataA002.A0C;
                        if (l3 != null) {
                            AbstractC26323Cba.A00(das.A00, fbUserSession, c28534DcOA00, l3.longValue());
                            settableFutureA0f.addListener(new RunnableC28849Dhm(das, ccr, settableFutureA0f, l), C273418w.A0E(das.A0D));
                            break;
                        }
                    }
                } else {
                    if (!z3) {
                        das.A04.DDQ();
                    }
                    DAS.A00(das).A01(communityMessagingInviteLinkDataA002, "already_joined");
                    Integer num = communityMessagingInviteLinkDataA002.A09;
                    Integer num2 = communityMessagingInviteLinkDataA002.A08;
                    C24750yX.A0C(num2);
                    if (num == null || num == C0RG.A00) {
                        z = true;
                        if (!communityMessagingInviteLinkDataA002.A0L) {
                            ((C27849D9s) C273418w.A0D(das.A08)).A04(das.A02, communityMessagingInviteLinkDataA002, das.A0H, false);
                        }
                        if (!z) {
                            EA6 ea6 = das.A0E;
                            if (ea6 != null) {
                                ea6.Ccs();
                            }
                            Long l4 = communityMessagingInviteLinkDataA002.A0D;
                            if (l4 != null) {
                                D4Z d4z2 = das.A0G;
                                if (((GRf) C273418w.A0D(d4z2.A04)).A06(ThreadKey.A05(l4.longValue()))) {
                                    C21081A4q c21081A4q = (C21081A4q) C272118f.A01(67852);
                                    Context context = das.A00;
                                    Long l5 = communityMessagingInviteLinkDataA002.A0B;
                                    if (l5 != null) {
                                        c21081A4q.A03(context, C0RG.A0N, l5.longValue());
                                        break;
                                    }
                                }
                                d4z = das.A0G;
                                function0A00 = C22408Al8.A08(communityMessagingInviteLinkDataA002, das, 35);
                            } else {
                                int iOrdinal = communityMessagingInviteLinkDataA002.A03.ordinal();
                                if (iOrdinal == 2) {
                                    d4z = das.A0G;
                                    function0A00 = C22408Al8.A08(communityMessagingInviteLinkDataA002, das, 35);
                                } else if (iOrdinal == 3 || iOrdinal == 4) {
                                    d4z = das.A0G;
                                    function0A00 = C22496Ama.A00(communityMessagingInviteLinkDataA002, das, fbUserSession, 6);
                                }
                            }
                            d4z.A01(communityMessagingInviteLinkDataA002, function0A00);
                            break;
                        } else {
                            D4Z d4z3 = das.A0G;
                            String str = communityMessagingInviteLinkDataA002.A0G;
                            Long l6 = communityMessagingInviteLinkDataA002.A0A;
                            FLX flx = communityMessagingInviteLinkDataA002.A03;
                            C24750yX.A0C(flx);
                            FLX flx2 = FLX.A02;
                            C27800D4x c27800D4x = (C27800D4x) C273418w.A0D(d4z3.A05);
                            if (flx != flx2) {
                                c27800D4x.A02(d4z3.A00, d4z3.A01, String.valueOf(str), AbstractC93754aD.A0s(communityMessagingInviteLinkDataA002.A0C));
                                break;
                            } else {
                                FbUserSession fbUserSession2 = d4z3.A01;
                                String strValueOf = String.valueOf(str);
                                String strValueOf2 = String.valueOf(l6);
                                Context context2 = d4z3.A00;
                                C24750yX.A0G(fbUserSession2, 0);
                                C18P.A1I(strValueOf, strValueOf2);
                                Uri uriA0A = AbstractC22356AkH.A0A(new Uri.Builder().scheme("fb").authority("group_chat_join_bottom_sheet").appendQueryParameter("groupID", strValueOf), "threadID", strValueOf2);
                                C24750yX.A0C(uriA0A);
                                ListenableFuture listenableFutureA0C = ((C45611zV) C273418w.A0D(c27800D4x.A01)).A0C(context2, AbstractC93734aB.A0G(uriA0A.toString()), null, fbUserSession2, C0RG.A0C);
                                C273418w.A0J(d4z3.A02, new C28532DcM(communityMessagingInviteLinkDataA002, d4z3, str, 0), listenableFutureA0C);
                                break;
                            }
                        }
                    } else {
                        z = false;
                        if (num2 == C0RG.A0C) {
                        }
                        if (!communityMessagingInviteLinkDataA002.A0L) {
                        }
                        if (!z) {
                        }
                    }
                }
                break;
            case 1:
                E9B e9b = (E9B) obj;
                C24750yX.A0G(e9b, 0);
                BTN btn2 = (BTN) this.A02;
                boolean z4 = btn2.A01;
                List list = (List) btn2.A00;
                Object obj2 = this.A00;
                boolean z5 = this.A04;
                C24750yX.A0J(list, obj2);
                e9b.Bcn(AbstractC58461THe.A01(new C44048Kpk(5, obj2, list), -432711523, true));
                if (!z4) {
                    if (!list.isEmpty()) {
                        C29846DzR c29846DzR = C29846DzR.A00;
                        C28934DjA c28934DjA = C28934DjA.A00;
                        e9b.Bcp(new C28926Dj1(list, (Function1) c29846DzR, 0), new C28926Dj1(list, (Function1) c28934DjA, 1), AbstractC58461THe.A01(new C28928Dj3(0, obj2, list, z5), 802480018, true), list.size());
                        btn = (BTN) this.A03;
                        z2 = btn.A01;
                        if (!z2 || !AbstractC22353AkE.A1a(btn.A00)) {
                            List list2 = (List) btn.A00;
                            Object obj3 = this.A01;
                            C24750yX.A0J(list2, obj3);
                            e9b.Bcn(AbstractC58461THe.A01(new HT6(obj3, 12), -550727784, true));
                            if (!z2) {
                                e9b.Bcn(AbstractC26641ChA.A00);
                                break;
                            } else {
                                C29848DzT c29848DzT = C29848DzT.A00;
                                C28936DjC c28936DjC = C28936DjC.A00;
                                e9b.Bcp(new C28926Dj1(list2, (Function1) c29848DzT, 4), new C28926Dj1(list2, (Function1) c28936DjC, 5), AbstractC58461THe.A01(new C28928Dj3(2, obj3, list2, z5), 802480018, true), list2.size());
                                break;
                            }
                        }
                    } else {
                        function3 = AbstractC58302T8p.A01;
                    }
                } else {
                    function3 = AbstractC58302T8p.A00;
                }
                e9b.Bcn(function3);
                btn = (BTN) this.A03;
                z2 = btn.A01;
                if (!z2) {
                    List list22 = (List) btn.A00;
                    Object obj32 = this.A01;
                    C24750yX.A0J(list22, obj32);
                    e9b.Bcn(AbstractC58461THe.A01(new HT6(obj32, 12), -550727784, true));
                    if (!z2) {
                    }
                }
            case 2:
                C40346JAp c40346JAp = (C40346JAp) this.A03;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                MediaResource mediaResource = (MediaResource) this.A01;
                return c40346JAp.A02(fbUserSession3, (ThreadKey) this.A02, (MediaResource) obj, mediaResource, this.A04);
            default:
                AbstractC272018e.A05(132830);
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                contextA03.getApplicationContext().getPackageName();
                C41961JsW.A01(contextA03);
                if (this.A04) {
                    JXZ jxz = (JXZ) AbstractC272018e.A05(115572);
                    Integer num3 = C0RG.A0C;
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FbUserSession) this.A01);
                    jxz.A01(EnumC39761IuU.A02, EnumC39821IvS.A02, num3, fbUserSessionImpl.A00);
                    D8w.A00.A02(contextA03, fbUserSessionImpl.A02, AbstractC50862Ofx.A00(44), "sticker_tray_viewer_button");
                }
                if (C18O.A1Y(this.A02, true)) {
                    C38698IVn.A06((FbUserSession) this.A01, (EnumC39946IxT) this.A03, true);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}

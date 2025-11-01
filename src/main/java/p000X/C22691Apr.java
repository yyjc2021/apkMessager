package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.profile.bottomsheet.dialog.AcceptFriendRequestBottomSheetDialogFragment;
import com.facebook.messaging.rtc.rpstore.threadinfo.ThreadInfoMiddlewareV2;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.user.model.User;
import com.facebook.widget.CustomViewPager;
import com.facebook.xapp.messaging.composer.broadcast.threadview.reactions.events.OnEmptyReactorsListRendered;
import com.google.common.collect.ImmutableMultimap;
import com.meta.common.monad.railway.Result;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Apr */
/* loaded from: classes6.dex */
public final class C22691Apr extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1004$t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22691Apr(int i, int i2, Object obj) {
        super(1);
        this.f1004$t = i2;
        this.A00 = i;
        this.A01 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x047a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object anonymousClass926;
        boolean zA1U;
        C42497K9v c42497K9v;
        C1GB c1gbA02;
        String str;
        C22583Ao2 c22583Ao2;
        User user;
        C0X0 c0x0BH4;
        C22583Ao2 c22583Ao22;
        switch (this.f1004$t) {
            case 0:
                C24750yX.A0G(obj, 0);
                C40942JYw c40942JYw = (C40942JYw) this.A01;
                c40942JYw.A02.invoke(obj, ((C03R) c40942JYw.A01.get(this.A00 - 1)).second);
                return C0Es.A00;
            case 1:
                C24750yX.A0G(obj, 0);
                C40309J9e c40309J9e = (C40309J9e) this.A01;
                return c40309J9e.A02.invoke(obj, ((C03R) c40309J9e.A01.get(this.A00 - 1)).second);
            case 2:
                c42497K9v = (C42497K9v) obj;
                C24750yX.A0G(c42497K9v, 0);
                C38534IPb c38534IPb = (C38534IPb) this.A01;
                Drawable drawable = c38534IPb.A00;
                if (drawable != null) {
                    int i = this.A00;
                    C41681s6 c41681s6 = c42497K9v.A00;
                    ISE ise = new ISE();
                    BWV bwv = new BWV(ise, c41681s6, 0, 0);
                    bwv.A00 = ise;
                    bwv.A01 = c41681s6;
                    ise.A00 = i;
                    ise.A01 = drawable;
                    bwv.A0L();
                    bwv.A0a(16.0f);
                    bwv.A0p(16.0f);
                    bwv.A0U(1.0f);
                    bwv.A0D();
                    ISE ise2 = bwv.A00;
                    if (ise2 != null) {
                        c42497K9v.A01.add(ise2);
                    }
                }
                String str2 = c38534IPb.A03;
                if (str2 != null) {
                    I2F i2fA00 = JD3.A00(c42497K9v.A00);
                    ((I25) i2fA00).A01 = str2;
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ((I25) i2fA00).A00 = new C41716JmM(C29W.A02, AbstractC93764aE.A0e("textAlignment", hashSetA0x, hashSetA0x), 2);
                    i2fA00.A00 = EnumC39922Ix5.A04;
                    i2fA00.A01 = c38534IPb.A01.interactiveSurface;
                    ((I25) i2fA00).A02 = false;
                    i2fA00.A03 = EnumC39843Ivo.A0B;
                    I2C.A00(i2fA00).A0U(1.0f);
                    CallerContext callerContext = C38534IPb.A05;
                    C24750yX.A0C(callerContext);
                    c1gbA02 = i2fA00.A02(callerContext);
                    if (c1gbA02 != null) {
                        c42497K9v.A01.add(c1gbA02);
                    }
                }
                return C0Es.A00;
            case 3:
                c42497K9v = (C42497K9v) obj;
                C24750yX.A0G(c42497K9v, 0);
                C28u c28u = C28u.CENTER;
                EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                Integer num = C0RG.A01;
                long jA0B = AbstractC165627oS.A0B();
                C29Y c29y = C29X.A02;
                C38534IPb c38534IPb2 = (C38534IPb) this.A01;
                c1gbA02 = new C38539IPg(AbstractC22361AkM.A0Q(C0RG.A0C, 0, AbstractC22352AkD.A04(1 - c38534IPb2.A02.intValue() != 0 ? 36.0f : 44.0f)), c28u, enumC49622Gn, num, new C22691Apr(this.A00, 2, c38534IPb2), jA0B);
                c42497K9v.A01.add(c1gbA02);
                return C0Es.A00;
            case 4:
                C4BP c4bp = (C4BP) obj;
                C24750yX.A0G(c4bp, 0);
                return c4bp.An1((C57162hE) this.A01, this.A00);
            case 5:
                C25076Bq5 c25076Bq5 = (C25076Bq5) this.A01;
                long j = C25076Bq5.A09;
                AbstractC22353AkE.A1V(c25076Bq5.A07, this.A00);
                return AnonymousClass001.A0K();
            case 6:
                C25 c25 = (C25) obj;
                C24750yX.A0G(c25, 0);
                AbstractC93744aC.A0O(((D92) this.A01).A01).flowAnnotate(c25.A00, "GDRIVE_NO_SERVICE_ERROR_CODE", String.valueOf(this.A00));
                return C0Es.A00;
            case 7:
                AbstractC93744aC.A0O(((C27845D9m) this.A01).A03).flowAnnotate(AnonymousClass001.A07(obj), "NUX_SOFT_COUNT", this.A00);
                return C0Es.A00;
            case 8:
                Collection collection = (Collection) obj;
                C24750yX.A0G(collection, 0);
                ArrayList arrayListA0v = AnonymousClass001.A0v(collection);
                arrayListA0v.set(this.A00, new C65012wz((C22614AoY) this.A01, C0RG.A01));
                return AbstractC12100Xa.A0m(arrayListA0v);
            case 9:
                C26904ClT c26904ClT = ((C25046Bpb) this.A01).A01;
                int i2 = this.A00;
                C25719C6q c25719C6q = c26904ClT.A00;
                Integer num2 = c25719C6q.A04;
                if (num2 == null || i2 != num2.intValue()) {
                    if (c25719C6q.A01 == null) {
                        str = "shareContactPrivacyControlLogger";
                    } else {
                        str = "fbUserSession";
                        if (c25719C6q.A00 != null) {
                            CVQ cvq = c25719C6q.A02;
                            if (cvq == null) {
                                str = "contactCardPreferenceManager";
                            } else {
                                if (!cvq.A06) {
                                    AbstractC45281yp.A00(cvq.A04, AbstractC22356AkH.A0Z(cvq.A01));
                                    cvq.A06 = true;
                                }
                                C2XI c2xi = (C2XI) C273418w.A0D(cvq.A02);
                                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c2xi.A00);
                                PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c2xi.A01).A00("461672704902838");
                                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new C59032Th5(i2, 0, mailboxFeatureA0Z, mailboxFutureImplA042, mailboxFutureImplA04, privacyContextA00), false);
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 10:
            case 18:
                AbstractC22353AkE.A1V((Function1) this.A01, this.A00);
                return C0Es.A00;
            case 11:
            case 12:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C09Z c09z = (C09Z) this.A01;
                int i3 = zA1U2 ? this.A00 : 2132032969;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                ((C133746Pz) AbstractC22356AkH.A0l(c09z, 49494)).A01(new C152387Av(i3));
                c09z.A0z();
                return C0Es.A00;
            case 13:
                int i4 = this.A00;
                if (i4 != 0) {
                    C25163BrU c25163BrU = (C25163BrU) this.A01;
                    float f = C25163BrU.A05;
                    AcceptFriendRequestBottomSheetDialogFragment acceptFriendRequestBottomSheetDialogFragment = c25163BrU.A01;
                    if (i4 == 1) {
                        C273418w c273418wA00 = C273518x.A00(69402);
                        Context context = acceptFriendRequestBottomSheetDialogFragment.getContext();
                        if (context != null) {
                            User user2 = acceptFriendRequestBottomSheetDialogFragment.A05;
                            if (user2 == null) {
                                str = "loadedUser";
                            } else {
                                C477828k c477828k = (C477828k) AbstractC22353AkE.A0r(acceptFriendRequestBottomSheetDialogFragment, 82499);
                                C2KN c2kn = acceptFriendRequestBottomSheetDialogFragment.A00;
                                C2KO c2ko = acceptFriendRequestBottomSheetDialogFragment.A01;
                                str = "loadedUser";
                                if (c2kn != null && c2ko != null && (c22583Ao2 = acceptFriendRequestBottomSheetDialogFragment.A02) != null) {
                                    C2KL c2kl = C2KL.SINGLE_CLICK;
                                    EnumC81693qi enumC81693qi = EnumC81693qi.A0c;
                                    C2KS c2ks = C2KS.A06;
                                    boolean z = acceptFriendRequestBottomSheetDialogFragment.A09;
                                    User user3 = acceptFriendRequestBottomSheetDialogFragment.A05;
                                    if (user3 != null) {
                                        c22583Ao2.A03(enumC81693qi, c2kn, c2ko, c2ks, c2kl, AbstractC22358AkJ.A0B(user3), z);
                                    }
                                }
                                FbUserSession fbUserSession = acceptFriendRequestBottomSheetDialogFragment.fbUserSession;
                                C1CQ c1cq = C1CQ.CAN_REQUEST;
                                D9W.A01(fbUserSession, c1cq, user2);
                                InterfaceC30122E9i interfaceC30122E9i = acceptFriendRequestBottomSheetDialogFragment.A03;
                                if (interfaceC30122E9i != null) {
                                    interfaceC30122E9i.C7A(c1cq);
                                }
                                User user4 = acceptFriendRequestBottomSheetDialogFragment.A05;
                                if (user4 != null) {
                                    String str3 = user4.A17;
                                    C24750yX.A0C(str3);
                                    String str4 = acceptFriendRequestBottomSheetDialogFragment.A07;
                                    if (str4 != null) {
                                        C477828k.A01(context, c477828k, str3, str4, new C22590Ao9(acceptFriendRequestBottomSheetDialogFragment, 28));
                                        ((C26971CmZ) C273418w.A0D(c273418wA00)).A00 = c1cq;
                                        C34218GDb c34218GDb = acceptFriendRequestBottomSheetDialogFragment.A06;
                                        if (c34218GDb != null) {
                                            c34218GDb.A01(acceptFriendRequestBottomSheetDialogFragment.fbUserSession, "DECLINE_FRIEND");
                                        }
                                        ((C34218GDb) C273418w.A0D(C27791Ba.A01(acceptFriendRequestBottomSheetDialogFragment, 100128))).A01(acceptFriendRequestBottomSheetDialogFragment.fbUserSession, "DECLINE_FRIEND");
                                        acceptFriendRequestBottomSheetDialogFragment.A0z();
                                    }
                                    str = "friendingChannel";
                                }
                            }
                        }
                    } else {
                        acceptFriendRequestBottomSheetDialogFragment.A0z();
                    }
                    return C0Es.A00;
                }
                C25163BrU c25163BrU2 = (C25163BrU) this.A01;
                float f2 = C25163BrU.A05;
                AcceptFriendRequestBottomSheetDialogFragment acceptFriendRequestBottomSheetDialogFragment2 = c25163BrU2.A01;
                C273418w c273418wA002 = C273518x.A00(69402);
                Context context2 = acceptFriendRequestBottomSheetDialogFragment2.getContext();
                if (context2 != null) {
                    C477828k c477828k2 = (C477828k) AbstractC22353AkE.A0r(acceptFriendRequestBottomSheetDialogFragment2, 82499);
                    C2KN c2kn2 = acceptFriendRequestBottomSheetDialogFragment2.A00;
                    C2KO c2ko2 = acceptFriendRequestBottomSheetDialogFragment2.A01;
                    str = "loadedUser";
                    if (c2kn2 == null || c2ko2 == null || (c22583Ao22 = acceptFriendRequestBottomSheetDialogFragment2.A02) == null) {
                        FbUserSession fbUserSession2 = acceptFriendRequestBottomSheetDialogFragment2.fbUserSession;
                        user = acceptFriendRequestBottomSheetDialogFragment2.A05;
                        if (user != null) {
                            C1CQ c1cq2 = C1CQ.ARE_FRIENDS;
                            D9W.A00(fbUserSession2, c1cq2, user);
                            FbUserSession fbUserSession3 = acceptFriendRequestBottomSheetDialogFragment2.fbUserSession;
                            User user5 = acceptFriendRequestBottomSheetDialogFragment2.A05;
                            if (user5 != null) {
                                D9W.A01(fbUserSession3, c1cq2, user5);
                                InterfaceC30122E9i interfaceC30122E9i2 = acceptFriendRequestBottomSheetDialogFragment2.A03;
                                if (interfaceC30122E9i2 != null) {
                                    interfaceC30122E9i2.C7A(c1cq2);
                                }
                                User user6 = acceptFriendRequestBottomSheetDialogFragment2.A05;
                                if (user6 != null) {
                                    String str5 = user6.A17;
                                    C24750yX.A0C(str5);
                                    String str6 = acceptFriendRequestBottomSheetDialogFragment2.A07;
                                    if (str6 != null) {
                                        C477828k.A00(context2, c477828k2, str5, str6, null, new C22590Ao9(acceptFriendRequestBottomSheetDialogFragment2, 27));
                                        ((C26971CmZ) C273418w.A0D(c273418wA002)).A00 = c1cq2;
                                        C34218GDb c34218GDb2 = acceptFriendRequestBottomSheetDialogFragment2.A06;
                                        if (c34218GDb2 != null) {
                                            c34218GDb2.A01(acceptFriendRequestBottomSheetDialogFragment2.fbUserSession, ECE.A00(239));
                                        }
                                        FragmentActivity activity = acceptFriendRequestBottomSheetDialogFragment2.getActivity();
                                        if (activity != null && (c0x0BH4 = activity.BH4()) != null) {
                                            c0x0BH4.A1P("request_key_accept_friend_request_click", new Bundle(0));
                                        }
                                        acceptFriendRequestBottomSheetDialogFragment2.A0z();
                                        InterfaceC30148EAi interfaceC30148EAi = acceptFriendRequestBottomSheetDialogFragment2.A04;
                                        if (interfaceC30148EAi != null) {
                                            interfaceC30148EAi.BnG();
                                        }
                                    }
                                    str = "friendingChannel";
                                }
                            }
                        }
                    } else {
                        C2KL c2kl2 = C2KL.SINGLE_CLICK;
                        EnumC81693qi enumC81693qi2 = EnumC81693qi.A0V;
                        C2KS c2ks2 = C2KS.A06;
                        boolean z2 = acceptFriendRequestBottomSheetDialogFragment2.A09;
                        User user7 = acceptFriendRequestBottomSheetDialogFragment2.A05;
                        if (user7 != null) {
                            c22583Ao22.A03(enumC81693qi2, c2kn2, c2ko2, c2ks2, c2kl2, AbstractC22358AkJ.A0B(user7), z2);
                            FbUserSession fbUserSession22 = acceptFriendRequestBottomSheetDialogFragment2.fbUserSession;
                            user = acceptFriendRequestBottomSheetDialogFragment2.A05;
                            if (user != null) {
                            }
                        }
                    }
                }
                return C0Es.A00;
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 14:
                C2KF c2kf = (C2KF) obj;
                C24750yX.A0G(c2kf, 0);
                Object obj2 = c2kf.A00;
                if (obj2 instanceof View) {
                    int[] iArr = new int[2];
                    ((View) obj2).getLocationOnScreen(iArr);
                    int[] iArr2 = (int[]) this.A01;
                    double d = this.A00;
                    long j2 = C25059Bpo.A07;
                    iArr2[0] = (int) (d * 0.4d);
                    iArr2[1] = (int) (d * 0.6d);
                    iArr2[2] = iArr[1];
                }
                return C0Es.A00;
            case 15:
            case 16:
                C25049Bpe c25049Bpe = (C25049Bpe) this.A01;
                c25049Bpe.A01.A00(this.A00, c25049Bpe.A06);
                return C0Es.A00;
            case 17:
                C24979BoW c24979BoW = (C24979BoW) this.A01;
                long j3 = C24979BoW.A07;
                C27002CnE c27002CnE = c24979BoW.A01;
                int i5 = this.A00;
                B68 b68 = c27002CnE.A00;
                C23120AxW c23120AxW = b68.A04;
                if (c23120AxW != null) {
                    c23120AxW.A00 = i5;
                    CustomViewPager customViewPager = b68.A0B;
                    if (customViewPager != null) {
                        customViewPager.A0S(i5, false);
                    }
                    C26157CUn c26157CUnA01 = B68.A01(b68);
                    if (c26157CUnA01 != null) {
                        CZT czt = b68.A06;
                        if (czt == null) {
                            str = "logger";
                        } else if (b68.A00 == null) {
                            str = "fbUserSession";
                        } else {
                            czt.A09(c26157CUnA01.A03);
                        }
                    }
                    B68.A05(b68);
                    B68.A04(b68);
                    B68.A06(b68);
                    return C0Es.A00;
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 19:
                InterfaceC44594KzE interfaceC44594KzE = (InterfaceC44594KzE) obj;
                C24750yX.A0G(interfaceC44594KzE, 0);
                int i6 = this.A00;
                C80113nm c80113nm = (C80113nm) interfaceC44594KzE;
                C79993na c79993na = (C79993na) this.A01;
                switch (i6) {
                    case 0:
                        C18O.A1K(c80113nm, 0, c79993na);
                        anonymousClass926 = new AnonymousClass926(c79993na, c80113nm);
                        break;
                    case 1:
                        C18O.A1K(c80113nm, 0, c79993na);
                        anonymousClass926 = new AnonymousClass927(c79993na, c80113nm);
                        break;
                    case 2:
                        C18O.A1K(c80113nm, 0, c79993na);
                        if (!C18N.A1X((InterfaceC88924Cq) C273418w.A0D(AbstractC93734aB.A0b()), 36325566374238852L)) {
                            anonymousClass926 = new AnonymousClass928(c79993na, c80113nm);
                            break;
                        } else {
                            anonymousClass926 = new ThreadInfoMiddlewareV2(c79993na, c80113nm);
                            break;
                        }
                    case 3:
                        C18O.A1K(c80113nm, 0, c79993na);
                        anonymousClass926 = new AnonymousClass929(AbstractC165637oT.A0G(C18P.A0H()), c79993na, c80113nm);
                        break;
                    case 4:
                        C18O.A1K(c80113nm, 0, c79993na);
                        anonymousClass926 = new C92A(AbstractC165637oT.A0G(C18P.A0H()), c79993na, c80113nm);
                        break;
                    case 5:
                        C18O.A1K(c80113nm, 0, c79993na);
                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                        C22692Aps c22692Aps = new C22692Aps();
                        anonymousClass926 = new C92C(c79993na, c80113nm, c22692Aps, new C36556HYj(c80113nm, c22692Aps, concurrentHashMap2, concurrentHashMap), concurrentHashMap2, concurrentHashMap);
                        break;
                    case 6:
                        C18O.A1K(c80113nm, 0, c79993na);
                        anonymousClass926 = new C92B(c79993na, c80113nm);
                        break;
                    default:
                        throw AbstractC22362AkN.A0v(i6);
                }
                return new C187868si(anonymousClass926, 2);
            case 20:
                Message message = (Message) obj;
                zA1U = message.what == this.A00 && C24750yX.areEqual(message.obj, this.A01);
                return Boolean.valueOf(zA1U);
            case 21:
                CQ0 cq0 = (CQ0) obj;
                C24750yX.A0G(cq0, 0);
                if (cq0 instanceof CFp) {
                    if (((CFp) cq0).A00 >= this.A00) {
                    }
                    return Boolean.valueOf(zA1U);
                }
                Result result = (Result) this.A01;
                C24750yX.A0G(result, 0);
                zA1U = AnonymousClass001.A1U(result.A04(E2P.A00, E2Q.A00));
                return Boolean.valueOf(zA1U);
            case 22:
                return C0Es.A00;
            case 23:
                KI2 ki2 = (KI2) this.A01;
                JNS jns = ki2.A07;
                ImmutableMultimap immutableMultimapA02 = KI2.A02((SHZ) obj, ki2, this.A00);
                MessageReactorsFragment messageReactorsFragment = jns.A00;
                if (immutableMultimapA02.isEmpty()) {
                    messageReactorsFragment.A05.Cjl(OnEmptyReactorsListRendered.A00);
                }
                if (messageReactorsFragment.A01 != null) {
                    MessageReactorsFragment.A06(messageReactorsFragment, immutableMultimapA02);
                    return C0Es.A00;
                }
                str = "lithoView";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 24:
                C41681s6 c41681s62 = (C41681s6) this.A01;
                c41681s62.A06(C1GE.A03, C9Q7.class, AbstractC165597oP.A00(369), new Object[]{AbstractC165607oQ.A09(c41681s62).getString(this.A00)}, 466811311);
                return C0Es.A00;
            case 25:
                C24750yX.A0G(obj, 0);
                CanvasCreationViewModel canvasCreationViewModel = ((C38523IOq) this.A01).A01;
                int i7 = this.A00;
                C41789Jna c41789Jna = canvasCreationViewModel.A02;
                C41789Jna.A00(c41789Jna);
                Map map = c41789Jna.A03;
                map.put("suggestion_type", "pill");
                map.put("content_id", obj);
                AbstractC22363AkO.A1Y(null, map, i7);
                C41789Jna.A01(c41789Jna, AbstractC36434HSp.A00(410), false);
                return C0Es.A00;
            default:
                C24750yX.A0G(obj, 0);
                IQZ iqz = (IQZ) this.A01;
                long j4 = IQZ.A0E;
                iqz.A08.invoke(iqz.A01, obj, String.valueOf(this.A00));
                return C0Es.A00;
        }
    }
}

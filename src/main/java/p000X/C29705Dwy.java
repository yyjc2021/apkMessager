package p000X;

import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29705Dwy extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1528$t;
    public final long A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29705Dwy(long j, Object obj, int i) {
        super(1);
        this.f1528$t = i;
        this.A00 = j;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String string;
        Map mapA0y;
        Integer numValueOf;
        String str;
        switch (this.f1528$t) {
            case 0:
                throw AnonymousClass001.A0R("setName");
            case 1:
                mapA0y = AbstractC22355AkG.A0y(obj);
                mapA0y.put("component", ((KGH) this.A01).A00.A01.getSimpleName());
                long j = this.A00;
                mapA0y.put("sizeConstraints", C49502Gb.A04(j));
                numValueOf = Integer.valueOf(AbstractC49512Gc.A01(j));
                str = "MaxPossibleWidthValue";
                break;
            case 2:
                mapA0y = AbstractC22355AkG.A0y(obj);
                mapA0y.put("component", ((C36760Hcq) this.A01).A00.A01.getSimpleName());
                long j2 = this.A00;
                mapA0y.put("sizeConstraints", C49502Gb.A04(j2));
                numValueOf = Integer.valueOf(AbstractC49512Gc.A00(j2));
                str = "MaxPossibleHeightValue";
                break;
            case 3:
                if (AnonymousClass001.A1U(obj)) {
                    MuteMemberOptionsFragment muteMemberOptionsFragment = (MuteMemberOptionsFragment) this.A01;
                    D8d d8d = muteMemberOptionsFragment.A04;
                    String str2 = "adminActionsUiHelper";
                    if (d8d != null) {
                        FragmentActivity fragmentActivityRequireActivity = muteMemberOptionsFragment.requireActivity();
                        MigColorScheme migColorScheme = muteMemberOptionsFragment.A05;
                        if (migColorScheme == null) {
                            str2 = "colorScheme";
                        } else {
                            long j3 = this.A00;
                            if (!muteMemberOptionsFragment.A0C || muteMemberOptionsFragment.A01 == 0) {
                                long jNow = C18P.A0P().now() + (j3 * 1000);
                                Calendar.getInstance().setTimeInMillis(jNow);
                                DateFormat timeInstance = DateFormat.getTimeInstance();
                                Long lValueOf = Long.valueOf(jNow);
                                timeInstance.format(lValueOf);
                                C1D3 c1d3A0E = AbstractC22364AkP.A0E();
                                User user = muteMemberOptionsFragment.A06;
                                if (user != null) {
                                    string = muteMemberOptionsFragment.getString(2132033772, user.A0a.firstName, AbstractC22364AkP.A0d(c1d3A0E, lValueOf, "MMMM"), AbstractC22364AkP.A0d(c1d3A0E, lValueOf, "dd"), AbstractC22364AkP.A0d(c1d3A0E, lValueOf, "hh:mm aa"));
                                    C24750yX.A0C(string);
                                    d8d.A02(fragmentActivityRequireActivity, migColorScheme, string, AnonymousClass001.A1N((muteMemberOptionsFragment.A01 > 0L ? 1 : (muteMemberOptionsFragment.A01 == 0L ? 0 : -1))));
                                    if (muteMemberOptionsFragment.A04 != null) {
                                        InterfaceC875145m interfaceC875145m = muteMemberOptionsFragment.A03;
                                        C0X0 parentFragmentManager = muteMemberOptionsFragment.getParentFragmentManager();
                                        if (interfaceC875145m == null || !interfaceC875145m.Baj()) {
                                            AbstractC22359AkK.A1D(muteMemberOptionsFragment, parentFragmentManager);
                                        } else {
                                            interfaceC875145m.Coh("MuteMemberOptionsFragment");
                                        }
                                    }
                                }
                                str2 = "user";
                            } else {
                                Resources resourcesA05 = AbstractC93744aC.A05(muteMemberOptionsFragment);
                                User user2 = muteMemberOptionsFragment.A06;
                                if (user2 != null) {
                                    string = AbstractC22360AkL.A0s(resourcesA05, user2, 2132033771);
                                    C24750yX.A0F(string);
                                    d8d.A02(fragmentActivityRequireActivity, migColorScheme, string, AnonymousClass001.A1N((muteMemberOptionsFragment.A01 > 0L ? 1 : (muteMemberOptionsFragment.A01 == 0L ? 0 : -1))));
                                    if (muteMemberOptionsFragment.A04 != null) {
                                    }
                                }
                                str2 = "user";
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 4:
                AbstractC272018e.A05(82507);
                DAB.A01((FbUserSession) this.A01, null, 2, this.A00);
                return C0Es.A00;
            case 5:
                C24970BoN c24970BoN = (C24970BoN) this.A01;
                long j4 = C24970BoN.A04;
                C27449CvI c27449CvI = c24970BoN.A02;
                long j5 = this.A00;
                EVe eVe = c27449CvI.A00;
                ((C31951Xi) C273418w.A0D(eVe.A0I)).A06(true);
                eVe.A1X();
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C27569Cxn) C272118f.A01(83304)).A00), "messenger_active_now_contact_click_event");
                if (c62112rgA0A.isSampled()) {
                    C23263Azv c23263Azv = new C23263Azv();
                    AbstractC22360AkL.A14(C2KN.A01, c23263Azv);
                    c23263Azv.A01(EnumC131656Hr.A06, "entry_point");
                    C23264Azw c23264Azw = new C23264Azw();
                    c23264Azw.A01(EnumC81693qi.A1t, "type");
                    B00 b00 = new B00();
                    AbstractC22358AkJ.A16(b00, j5);
                    C23265Azx c23265Azx = new C23265Azx();
                    c23265Azx.A01(C2KS.A06, "type");
                    c23265Azx.A02(b00, "user");
                    AbstractC22363AkO.A1A(c23265Azx, c23264Azw, c23263Azv, c62112rgA0A, "button");
                }
                return C0Es.A00;
            case 6:
                C0Ma c0Ma = (C0Ma) obj;
                C24750yX.A0G(c0Ma, 0);
                B24 b24 = new B24();
                b24.A06("elapsed_time_ms", Long.valueOf(this.A00));
                c0Ma.A09(b24, "surface_info");
                return ((Function1) this.A01).invoke(c0Ma);
            case 7:
                MailboxCallback mailboxCallback = (MailboxCallback) obj;
                C24750yX.A0G(mailboxCallback, 0);
                ((C5QX) this.A01).A06(mailboxCallback, this.A00);
                return C0Es.A00;
            case 8:
                Function1 function1 = (Function1) obj;
                C24750yX.A0G(function1, 0);
                ((C131266Fs) C273418w.A0D(((C5QX) this.A01).A06)).A02(new C22388Ako(function1, 98), this.A00);
                return C0Es.A00;
            case 9:
                long jA07 = AnonymousClass001.A07(obj);
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(((C26182CWq) this.A01).A01);
                long j6 = this.A00;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59011Tgi(6, j6, jA07, mailboxFeatureA0Z, mailboxFutureImplA04), false);
                return C0Es.A00;
            default:
                InterfaceC60177UCh interfaceC60177UCh = (InterfaceC60177UCh) obj;
                C24750yX.A0G(interfaceC60177UCh, 0);
                AbstractC57400Sme.A00(null, interfaceC60177UCh, AbstractC066207a.A01(C18N.A00(((U7V) this.A01).getValue()), 0.0f, 1.0f), 118, this.A00, 0L);
                return C0Es.A00;
        }
        mapA0y.put(str, numValueOf);
        return C0Es.A00;
    }
}

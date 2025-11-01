package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.util.TriState;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.users.username.EditUsernameEditText;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.BitSet;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.CFz */
/* loaded from: classes6.dex */
public abstract class AbstractC25831CFz extends LT4 implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "MessengerSettingFragment";
    public FbUserSession A00;
    public LithoView A01;
    public D4J A03;
    public MigColorScheme A02 = LightColorScheme.A00();
    public final InterfaceC878747m A04 = new DN0(this, 9);
    public final InterfaceC36401HRb A05 = C28260DSg.A00(this, 40);

    public static C41681s6 A07(Context context, AbstractC25831CFz abstractC25831CFz) {
        abstractC25831CFz.A1c();
        return new C41681s6(context);
    }

    public static LithoView A08(LayoutInflater layoutInflater, ViewGroup viewGroup, AbstractC25831CFz abstractC25831CFz) {
        LithoView lithoViewA1Y = abstractC25831CFz.A1Y(layoutInflater, viewGroup);
        C24750yX.A0C(lithoViewA1Y);
        return lithoViewA1Y;
    }

    public static C27357CtL A09(C27605CyS c27605CyS, Object obj, int i) {
        c27605CyS.A01(new C28260DSg(obj, i));
        return c27605CyS.A00();
    }

    public static C27357CtL A0A(C27605CyS c27605CyS, Object obj, int i) {
        c27605CyS.A01(new C28261DSh(obj, i));
        return c27605CyS.A00();
    }

    public static void A0B(C1GB c1gb, C41681s6 c41681s6, LithoView lithoView, AbstractC25831CFz abstractC25831CFz, C27357CtL c27357CtL) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(abstractC25831CFz.A1Z(c1gb, c41681s6, c27357CtL));
    }

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18O.A0C().A05(this);
        this.A03 = (D4J) AbstractC272018e.A05(82277);
        C272118f.A01(148001);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC35081fI.A00(this, new C28124DMz(AbstractC29061Hl.A02(fbUserSession, 68397), new DSQ(this, 2)));
        AbstractC35081fI.A00(this, this.A04);
    }

    public LithoView A1Y(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            return lithoView;
        }
        LithoView lithoView2 = (LithoView) layoutInflater.inflate(C01932._name_removed__res_0x7f1e0715, viewGroup, false);
        this.A01 = lithoView2;
        return lithoView2;
    }

    public C24134Bat A1Z(C1GB c1gb, C41681s6 c41681s6, C27357CtL c27357CtL) {
        AnonymousClass066.A00(c27357CtL);
        AnonymousClass066.A00(c1gb);
        if (c27357CtL != null && c27357CtL.A06) {
            InterfaceC36401HRb interfaceC36401HRb = this.A05;
            C24750yX.A0G(interfaceC36401HRb, 0);
            c27357CtL.A00 = interfaceC36401HRb;
        }
        AbstractC63432tz abstractC63432tzA01 = this.A03.A01(c41681s6, c27357CtL, A1a());
        C18P.A1I(abstractC63432tzA01, c1gb);
        C24134Bat c24134Bat = new C24134Bat();
        c24134Bat.A01 = abstractC63432tzA01;
        c24134Bat.A00 = c1gb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24134Bat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MigColorScheme A1a() {
        MigColorScheme migColorScheme;
        C74 c74;
        if (this instanceof C73) {
            C73 c73 = (C73) this;
            migColorScheme = c73.A02;
            c74 = c73;
        } else {
            if (!(this instanceof C74)) {
                return this.A02;
            }
            C74 c742 = (C74) this;
            migColorScheme = c742.A03;
            c74 = c742;
        }
        if (migColorScheme != null) {
            return migColorScheme;
        }
        MigColorScheme migColorScheme2 = ((AbstractC25831CFz) c74).A02;
        C24750yX.A0C(migColorScheme2);
        return migColorScheme2;
    }

    public void A1b() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A1c() {
        MigColorScheme migColorSchemeA1a;
        Integer num;
        int iBHB;
        C74 c74;
        View view = this.mView;
        if (view != null) {
            if (this instanceof C73) {
                C73 c73 = (C73) this;
                num = c73.A03;
                c74 = c73;
            } else if (!(this instanceof C74)) {
                migColorSchemeA1a = A1a();
                iBHB = migColorSchemeA1a.BHB();
                AbstractC165617oR.A11(view, iBHB);
            } else {
                C74 c742 = (C74) this;
                num = c742.A04;
                c74 = c742;
            }
            if (num != null) {
                iBHB = num.intValue();
                AbstractC165617oR.A11(view, iBHB);
            } else {
                migColorSchemeA1a = c74.A1a();
                iBHB = migColorSchemeA1a.BHB();
                AbstractC165617oR.A11(view, iBHB);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:1488:0x0de3  */
    /* JADX WARN: Removed duplicated region for block: B:1662:0x124a  */
    /* JADX WARN: Removed duplicated region for block: B:1701:0x1411  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        C6I c6i;
        Context context;
        String str;
        Context context2;
        Context context3;
        boolean z;
        Context context4;
        Context context5;
        Context context6;
        Bundle bundle;
        C24134Bat c24134BatA1Z;
        ComponentTree componentTree;
        LithoView lithoView;
        boolean z2;
        Context context7;
        Context context8;
        Context context9;
        C1GB c24871Bmm;
        ProgressBar progressBar;
        int i;
        Context context10;
        C93774aF c93774aF;
        C27357CtL c27357CtL;
        LithoView lithoView2;
        Context context11;
        Context context12;
        Context context13;
        if (this instanceof C25715C6m) {
            C25715C6m c25715C6m = (C25715C6m) this;
            LithoView lithoView3 = ((AbstractC25831CFz) c25715C6m).A01;
            if (lithoView3 == null || (context13 = c25715C6m.getContext()) == null) {
                return;
            }
            C41681s6 c41681s6A07 = A07(context13, c25715C6m);
            C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6A07);
            DAN dan = c25715C6m.A01;
            if (dan == null) {
                str = "privacySettingsListItemsCreator";
            } else {
                FbUserSession fbUserSession = c25715C6m.A00;
                if (fbUserSession != null) {
                    c22957AuUA05.A2O(DAN.A00(fbUserSession, c41681s6A07, dan, AbstractC22354AkF.A0k(c25715C6m)));
                    c22957AuUA05.A0K();
                    C22945AuI c22945AuIA06 = C22957AuU.A06(c22957AuUA05);
                    C27357CtL c27357CtL2 = c25715C6m.A02;
                    if (c27357CtL2 != null) {
                        AbstractC22354AkF.A1I(c22945AuIA06, c41681s6A07, lithoView3, c25715C6m, c27357CtL2);
                        return;
                    }
                    str = "titleBarParams";
                }
                str = "fbUserSession";
            }
        } else if (this instanceof C6Y) {
            C6Y c6y = (C6Y) this;
            LithoView lithoView4 = ((AbstractC25831CFz) c6y).A01;
            if (lithoView4 == null || (context12 = c6y.getContext()) == null) {
                return;
            }
            C41681s6 c41681s6A072 = A07(context12, c6y);
            FbUserSession fbUserSession2 = c6y.A00;
            if (fbUserSession2 != null) {
                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(c6y);
                boolean z3 = c6y.A03;
                DRS drsA00 = DRS.A00(c6y, 122);
                C24386Bex c24386Bex = new C24386Bex();
                c24386Bex.A00 = fbUserSession2;
                c24386Bex.A02 = migColorSchemeA0k;
                c24386Bex.A03 = z3;
                c24386Bex.A01 = drsA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C27357CtL c27357CtL3 = c6y.A01;
                if (c27357CtL3 != null) {
                    AbstractC22354AkF.A1I(c24386Bex, c41681s6A072, lithoView4, c6y, c27357CtL3);
                    return;
                }
                str = "titleBarParams";
            }
            str = "fbUserSession";
        } else if (this instanceof C6O) {
            C6O c6o = (C6O) this;
            LithoView lithoView5 = ((AbstractC25831CFz) c6o).A01;
            if (lithoView5 == null || (context11 = c6o.getContext()) == null) {
                return;
            }
            C41681s6 c41681s6A073 = A07(context11, c6o);
            C22957AuU c22957AuUA052 = C22945AuI.A05(c41681s6A073);
            DAN dan2 = c6o.A01;
            if (dan2 == null) {
                str = "listItemsCreator";
            } else {
                FbUserSession fbUserSession3 = c6o.A00;
                if (fbUserSession3 != null) {
                    c22957AuUA052.A2O(dan2.A05(fbUserSession3, c41681s6A073, AbstractC22354AkF.A0k(c6o)));
                    c22957AuUA052.A0K();
                    C22945AuI c22945AuIA062 = C22957AuU.A06(c22957AuUA052);
                    C27357CtL c27357CtL4 = c6o.A02;
                    if (c27357CtL4 != null) {
                        AbstractC22354AkF.A1I(c22945AuIA062, c41681s6A073, lithoView5, c6o, c27357CtL4);
                        return;
                    }
                    str = "titleBarParams";
                }
                str = "fbUserSession";
            }
        } else {
            if (this instanceof C25725C6x) {
                C25725C6x c25725C6x = (C25725C6x) this;
                LithoView lithoView6 = ((AbstractC25831CFz) c25725C6x).A01;
                if (lithoView6 == null || c25725C6x.getContext() == null) {
                    return;
                }
                c25725C6x.A1c();
                ComponentTree componentTree2 = lithoView6.A00;
                if (componentTree2 != null) {
                    C41681s6 c41681s6 = lithoView6.A0A;
                    C27605CyS c27605CyS = new C27605CyS();
                    c27605CyS.A01 = 2132034457;
                    C27357CtL c27357CtLA09 = A09(c27605CyS, c25725C6x, 33);
                    FbUserSession fbUserSession4 = c25725C6x.A01;
                    if (fbUserSession4 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    MigColorScheme migColorSchemeA0k2 = AbstractC22354AkF.A0k(c25725C6x);
                    String str2 = c25725C6x.A04;
                    boolean z4 = !c25725C6x.A07;
                    boolean z5 = c25725C6x.A06;
                    boolean z6 = c25725C6x.A05;
                    DRA dra = new DRA(c25725C6x, 4);
                    C24750yX.A0G(str2, 3);
                    C24690Bjr c24690Bjr = new C24690Bjr();
                    c24690Bjr.A00 = fbUserSession4;
                    c24690Bjr.A02 = migColorSchemeA0k2;
                    c24690Bjr.A03 = str2;
                    c24690Bjr.A06 = z4;
                    c24690Bjr.A05 = z5;
                    c24690Bjr.A04 = z6;
                    c24690Bjr.A01 = dra;
                    AbstractC22358AkJ.A1A(c24690Bjr, c41681s6, componentTree2, c25725C6x, c27357CtLA09);
                    return;
                }
                return;
            }
            if (this instanceof C25704C6b) {
                C25704C6b c25704C6b = (C25704C6b) this;
                if (c25704C6b.getContext() == null || (lithoView2 = ((AbstractC25831CFz) c25704C6b).A01) == null) {
                    return;
                }
                c25704C6b.A1c();
                C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(c25704C6b);
                FbUserSession fbUserSession5 = c25704C6b.A00;
                str = "fbUserSession";
                if (fbUserSession5 != null) {
                    MigColorScheme migColorSchemeA0k3 = AbstractC22354AkF.A0k(c25704C6b);
                    C28260DSg c28260DSgA00 = C28260DSg.A00(c25704C6b, 1);
                    if (c25704C6b.A03 == null) {
                        str = "privacyGating";
                    } else if (c25704C6b.A00 != null) {
                        String strA0P = c41681s6A0I.A0P(C1XP.A01() ? 2132030658 : 2132030666);
                        boolean z7 = c25704C6b.A05;
                        boolean z8 = c25704C6b.A04;
                        DRS drsA002 = DRS.A00(c25704C6b, StringTreeSet.OFFSET_BASE_ENCODING);
                        DRS drsA003 = DRS.A00(c25704C6b, 128);
                        C24766Bl5 c24766Bl5 = new C24766Bl5();
                        c24766Bl5.A00 = fbUserSession5;
                        c24766Bl5.A04 = migColorSchemeA0k3;
                        c24766Bl5.A05 = c28260DSgA00;
                        c24766Bl5.A06 = strA0P;
                        c24766Bl5.A08 = z7;
                        c24766Bl5.A07 = z8;
                        c24766Bl5.A03 = drsA002;
                        c24766Bl5.A02 = drsA003;
                        c24766Bl5.A01 = C273318u.A00(82246);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView2.A10(c24766Bl5);
                        return;
                    }
                }
            } else if (this instanceof C25707C6e) {
                C25707C6e c25707C6e = (C25707C6e) this;
                LithoView lithoView7 = ((AbstractC25831CFz) c25707C6e).A01;
                Context context14 = c25707C6e.getContext();
                if (lithoView7 == null || context14 == null || (c27357CtL = c25707C6e.A05) == null) {
                    return;
                }
                C41681s6 c41681s6A074 = A07(context14, c25707C6e);
                FbUserSession fbUserSession6 = c25707C6e.A01;
                if (fbUserSession6 != null) {
                    MigColorScheme migColorSchemeA0k4 = AbstractC22354AkF.A0k(c25707C6e);
                    List list = c25707C6e.A08;
                    int i2 = c25707C6e.A00;
                    List list2 = c25707C6e.A07;
                    C23150Ay2 c23150Ay2 = c25707C6e.A04;
                    if (c23150Ay2 != null) {
                        boolean z9 = c23150Ay2.A0A;
                        C26931Clu c26931Clu = c25707C6e.A0B;
                        String str3 = c25707C6e.A06;
                        C24750yX.A0G(list, 3);
                        AbstractC22361AkM.A0z(5, list2, c26931Clu, str3);
                        C25066Bpv c25066Bpv = new C25066Bpv();
                        c25066Bpv.A01 = fbUserSession6;
                        c25066Bpv.A03 = migColorSchemeA0k4;
                        c25066Bpv.A06 = list;
                        c25066Bpv.A00 = i2;
                        c25066Bpv.A05 = list2;
                        c25066Bpv.A07 = z9;
                        c25066Bpv.A02 = c26931Clu;
                        c25066Bpv.A04 = str3;
                        A0B(c25066Bpv, c41681s6A074, lithoView7, c25707C6e, c27357CtL);
                        return;
                    }
                    str = "viewModel";
                }
                str = "fbUserSession";
            } else {
                if (this instanceof C77) {
                    C77 c77 = (C77) this;
                    LithoView lithoView8 = ((AbstractC25831CFz) c77).A01;
                    if (lithoView8 == null || c77.getContext() == null) {
                        return;
                    }
                    c77.A1c();
                    FbUserSession fbUserSession7 = c77.A01;
                    if (fbUserSession7 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    MigColorScheme migColorSchemeA0k5 = AbstractC22354AkF.A0k(c77);
                    boolean z10 = c77.A08;
                    DRS drsA004 = DRS.A00(c77, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                    DFH dfhA01 = DFH.A01(c77, 34);
                    C24509Bgw c24509Bgw = new C24509Bgw();
                    c24509Bgw.A01 = fbUserSession7;
                    c24509Bgw.A03 = migColorSchemeA0k5;
                    c24509Bgw.A04 = z10;
                    c24509Bgw.A02 = drsA004;
                    c24509Bgw.A00 = dfhA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView8.A10(c24509Bgw);
                    return;
                }
                if (this instanceof C25708C6f) {
                    C25708C6f c25708C6f = (C25708C6f) this;
                    LithoView lithoView9 = ((AbstractC25831CFz) c25708C6f).A01;
                    if (lithoView9 == null || c25708C6f.getContext() == null) {
                        return;
                    }
                    c25708C6f.A1c();
                    C41681s6 c41681s6A0I2 = AbstractC22357AkI.A0I(c25708C6f);
                    C27605CyS c27605CyS2 = new C27605CyS();
                    c27605CyS2.A01 = 2132030734;
                    C27357CtL c27357CtLA00 = c27605CyS2.A00();
                    FbUserSession fbUserSession8 = c25708C6f.A00;
                    if (fbUserSession8 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    MigColorScheme migColorSchemeA0k6 = AbstractC22354AkF.A0k(c25708C6f);
                    boolean zA07 = ((C31951Xi) C273418w.A0D(c25708C6f.A06)).A07();
                    View.OnClickListener onClickListener = c25708C6f.A02;
                    UBW ubw = c25708C6f.A09;
                    List list3 = c25708C6f.A01;
                    EDS eds = EDS.A03;
                    C24750yX.A0G(onClickListener, 4);
                    AbstractC93754aD.A1M(ubw, list3);
                    C24686Bjn c24686Bjn = new C24686Bjn();
                    c24686Bjn.A01 = fbUserSession8;
                    c24686Bjn.A04 = migColorSchemeA0k6;
                    c24686Bjn.A06 = zA07;
                    c24686Bjn.A00 = onClickListener;
                    c24686Bjn.A03 = ubw;
                    c24686Bjn.A05 = list3;
                    c24686Bjn.A02 = eds;
                    A0B(c24686Bjn, c41681s6A0I2, lithoView9, c25708C6f, c27357CtLA00);
                    return;
                }
                if (!(this instanceof C25713C6k)) {
                    if (this instanceof C25712C6j) {
                        C25712C6j c25712C6j = (C25712C6j) this;
                        LithoView lithoView10 = ((AbstractC25831CFz) c25712C6j).A01;
                        Context context15 = c25712C6j.getContext();
                        if (lithoView10 == null || context15 == null) {
                            return;
                        }
                        C41681s6 c41681s6A075 = A07(context15, c25712C6j);
                        MigColorScheme migColorSchemeA0k7 = AbstractC22354AkF.A0k(c25712C6j);
                        String str4 = c25712C6j.A03;
                        C26930Clt c26930Clt = new C26930Clt(c25712C6j);
                        C28261DSh c28261DShA00 = C28261DSh.A00(c25712C6j, 168);
                        String strA0P2 = c41681s6A075.A0P(2132030668);
                        List list4 = c25712C6j.A04;
                        FbUserSession fbUserSession9 = c25712C6j.A00;
                        if (fbUserSession9 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        boolean zA1Z = AbstractC22357AkI.A1Z(str4);
                        C24735Bka c24735Bka = new C24735Bka();
                        c24735Bka.A02 = migColorSchemeA0k7;
                        c24735Bka.A04 = str4;
                        c24735Bka.A01 = c26930Clt;
                        c24735Bka.A03 = c28261DShA00;
                        c24735Bka.A05 = strA0P2;
                        c24735Bka.A07 = zA1Z;
                        c24735Bka.A06 = list4;
                        c24735Bka.A00 = fbUserSession9;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView10.A10(c24735Bka);
                        return;
                    }
                    if (this instanceof C6F) {
                        C6F c6f = (C6F) this;
                        LithoView lithoView11 = ((AbstractC25831CFz) c6f).A01;
                        Context context16 = c6f.getContext();
                        if (lithoView11 == null || context16 == null) {
                            return;
                        }
                        c6f.A1c();
                        Window window = c6f.A00;
                        if (window != null && (c93774aF = c6f.A03) != null) {
                            c93774aF.A02(window, c6f.A1a());
                        }
                        new C41681s6(context16);
                        FbUserSession fbUserSession10 = c6f.A01;
                        if (fbUserSession10 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        MigColorScheme migColorSchemeA0k8 = AbstractC22354AkF.A0k(c6f);
                        C26777CjO c26777CjO = new C26777CjO(c6f);
                        C24183Bbg c24183Bbg = new C24183Bbg();
                        c24183Bbg.A00 = fbUserSession10;
                        c24183Bbg.A02 = migColorSchemeA0k8;
                        c24183Bbg.A01 = c26777CjO;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView11.A10(c24183Bbg);
                        return;
                    }
                    if (this instanceof C6J) {
                        C6J c6j = (C6J) this;
                        LithoView lithoView12 = ((AbstractC25831CFz) c6j).A01;
                        if (lithoView12 == null || (context10 = c6j.getContext()) == null) {
                            return;
                        }
                        C41681s6 c41681s6A076 = A07(context10, c6j);
                        MigColorScheme migColorSchemeA0k9 = AbstractC22354AkF.A0k(c6j);
                        EnumC144606p6 enumC144606p6A00 = ((C144596p5) C273418w.A0D(c6j.A03)).A00();
                        C24097BaI c24097BaI = new C24097BaI();
                        c24097BaI.A01 = migColorSchemeA0k9;
                        c24097BaI.A00 = enumC144606p6A00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C27357CtL c27357CtL5 = c6j.A00;
                        if (c27357CtL5 != null) {
                            AbstractC22354AkF.A1I(c24097BaI, c41681s6A076, lithoView12, c6j, c27357CtL5);
                            return;
                        }
                    } else {
                        if (this instanceof C25724C6v) {
                            C25724C6v c25724C6v = (C25724C6v) this;
                            LithoView lithoView13 = ((AbstractC25831CFz) c25724C6v).A01;
                            if (lithoView13 == null || c25724C6v.getContext() == null) {
                                return;
                            }
                            c25724C6v.A1c();
                            ComponentTree componentTree3 = lithoView13.A00;
                            if (componentTree3 != null) {
                                C41681s6 c41681s62 = lithoView13.A0A;
                                C27605CyS c27605CyS3 = new C27605CyS();
                                c27605CyS3.A01 = 2132034481;
                                C27357CtL c27357CtLA092 = A09(c27605CyS3, c25724C6v, 56);
                                FbUserSession fbUserSession11 = c25724C6v.A01;
                                if (fbUserSession11 == null) {
                                    C18N.A1A();
                                    throw C0RU.createAndThrow();
                                }
                                MigColorScheme migColorSchemeA0k10 = AbstractC22354AkF.A0k(c25724C6v);
                                boolean z11 = !c25724C6v.A07;
                                DRA dra2 = new DRA(c25724C6v, 12);
                                C24433Bfi c24433Bfi = new C24433Bfi();
                                c24433Bfi.A00 = fbUserSession11;
                                c24433Bfi.A02 = migColorSchemeA0k10;
                                c24433Bfi.A03 = z11;
                                c24433Bfi.A01 = dra2;
                                AbstractC22358AkJ.A1A(c24433Bfi, c41681s62, componentTree3, c25724C6v, c27357CtLA092);
                                return;
                            }
                            return;
                        }
                        if (this instanceof C76) {
                            C76 c76 = (C76) this;
                            LithoView lithoView14 = ((AbstractC25831CFz) c76).A01;
                            Context context17 = c76.getContext();
                            if (lithoView14 == null || context17 == null) {
                                return;
                            }
                            c76.A1c();
                            new C41681s6(context17);
                            int i3 = c76.A01;
                            Integer num = c76.A05;
                            ThreadKey threadKeyA01 = C76.A01(c76);
                            if (threadKeyA01 == null) {
                                throw C18N.A0j();
                            }
                            FbUserSession fbUserSession12 = c76.A03;
                            if (fbUserSession12 == null) {
                                C18N.A1A();
                                throw C0RU.createAndThrow();
                            }
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c76.A0A);
                            InterfaceC30080E7r interfaceC30080E7r = c76.A0D;
                            int i4 = i3 >= 0 ? i3 : 0;
                            C24750yX.A0J(migColorSchemeA0o, interfaceC30080E7r);
                            C24619Bii c24619Bii = new C24619Bii();
                            c24619Bii.A01 = fbUserSession12;
                            c24619Bii.A04 = migColorSchemeA0o;
                            c24619Bii.A03 = interfaceC30080E7r;
                            c24619Bii.A00 = i4;
                            c24619Bii.A05 = num;
                            c24619Bii.A02 = threadKeyA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView14.A10(c24619Bii);
                            return;
                        }
                        if (this instanceof C25709C6g) {
                            C25709C6g c25709C6g = (C25709C6g) this;
                            LithoView lithoView15 = ((AbstractC25831CFz) c25709C6g).A01;
                            Context context18 = c25709C6g.getContext();
                            if (lithoView15 == null || context18 == null) {
                                return;
                            }
                            c25709C6g.A1c();
                            C41681s6 c41681s6A0I3 = AbstractC22357AkI.A0I(c25709C6g);
                            C27605CyS c27605CyS4 = new C27605CyS();
                            c27605CyS4.A01 = 2132032943;
                            C27357CtL c27357CtLA093 = A09(c27605CyS4, c25709C6g, 62);
                            MigColorScheme migColorSchemeA0k11 = AbstractC22354AkF.A0k(c25709C6g);
                            UBW ubw2 = c25709C6g.A05;
                            View.OnClickListener onClickListener2 = c25709C6g.A04;
                            C165727oc c165727oc = c25709C6g.A01;
                            if (c165727oc == null) {
                                C24750yX.A0O("consentManager");
                                throw C0RU.createAndThrow();
                            }
                            boolean zA00 = c165727oc.A01.A00(EnumC165757of.A02);
                            C24750yX.A0J(ubw2, onClickListener2);
                            C24434Bfj c24434Bfj = new C24434Bfj();
                            c24434Bfj.A02 = migColorSchemeA0k11;
                            c24434Bfj.A01 = ubw2;
                            c24434Bfj.A00 = onClickListener2;
                            c24434Bfj.A03 = zA00;
                            A0B(c24434Bfj, c41681s6A0I3, lithoView15, c25709C6g, c27357CtLA093);
                            return;
                        }
                        if (this instanceof C25716C6n) {
                            C25716C6n c25716C6n = (C25716C6n) this;
                            if (c25716C6n.getContext() == null || !c25716C6n.isAdded()) {
                                return;
                            }
                            c25716C6n.A1c();
                            LithoView lithoView16 = c25716C6n.A07;
                            if (lithoView16 == null) {
                                C41681s6 c41681s63 = c25716C6n.A06;
                                str = "componentContext";
                                if (c41681s63 != null) {
                                    LithoView lithoViewA04 = LithoView.A04(c41681s63, ComponentTree.A01(C25716C6n.A01(c25716C6n), c41681s63).A00());
                                    c25716C6n.A07 = lithoViewA04;
                                    FrameLayout frameLayout = c25716C6n.A01;
                                    if (frameLayout != null) {
                                        frameLayout.addView(lithoViewA04);
                                    }
                                }
                            } else {
                                lithoView16.A10(C25716C6n.A01(c25716C6n));
                            }
                            C25716C6n.A06(c25716C6n);
                            TextView textView = c25716C6n.A02;
                            if (textView != null) {
                                AbstractC22355AkG.A16(textView, c25716C6n.A1a());
                            }
                            TextView textView2 = c25716C6n.A02;
                            if (textView2 != null) {
                                textView2.setLinkTextColor(c25716C6n.A1a().AwF());
                            }
                            TextView textView3 = c25716C6n.A04;
                            if (textView3 != null) {
                                textView3.setTextColor(c25716C6n.A1a().BCT());
                            }
                            TextView textView4 = c25716C6n.A04;
                            if (textView4 != null) {
                                textView4.setLinkTextColor(c25716C6n.A1a().AwF());
                            }
                            TextView textView5 = c25716C6n.A03;
                            if (textView5 != null) {
                                textView5.setTextColor(c25716C6n.A1a().BCT());
                            }
                            TextView textView6 = c25716C6n.A03;
                            if (textView6 != null) {
                                textView6.setLinkTextColor(c25716C6n.A1a().AwF());
                            }
                            if (c25716C6n.A0I || c25716C6n.A0K) {
                                EditUsernameEditText editUsernameEditText = c25716C6n.A0A;
                                if (editUsernameEditText != null && (progressBar = editUsernameEditText.A03) != null) {
                                    i = 0;
                                    progressBar.setVisibility(i);
                                }
                            } else {
                                EditUsernameEditText editUsernameEditText2 = c25716C6n.A0A;
                                if (editUsernameEditText2 != null && (progressBar = editUsernameEditText2.A03) != null) {
                                    i = 8;
                                    progressBar.setVisibility(i);
                                }
                            }
                            C25716C6n.A05(c25716C6n);
                            return;
                        }
                        if (this instanceof C25721C6s) {
                            C25721C6s c25721C6s = (C25721C6s) this;
                            LithoView lithoView17 = ((AbstractC25831CFz) c25721C6s).A01;
                            if (lithoView17 == null || c25721C6s.getContext() == null) {
                                return;
                            }
                            c25721C6s.A1c();
                            ComponentTree componentTree4 = lithoView17.A00;
                            if (componentTree4 != null) {
                                C41681s6 c41681s64 = lithoView17.A0A;
                                C27357CtL c27357CtL6 = new C27357CtL(null, S2B.A01, C28260DSg.A00(c25721C6s, 52), null, 2132034462, 0, false, true, false);
                                List list5 = c25721C6s.A02;
                                if (list5 == null) {
                                    c24871Bmm = AbstractC22352AkD.A0P();
                                } else if (list5.isEmpty()) {
                                    c24871Bmm = new C24871Bmm();
                                } else {
                                    long j = C24934Bnn.A05;
                                    FbUserSession fbUserSession13 = c25721C6s.A00;
                                    if (fbUserSession13 == null) {
                                        C18N.A1A();
                                        throw C0RU.createAndThrow();
                                    }
                                    List list6 = c25721C6s.A02;
                                    C22439Ald c22439Ald = new C22439Ald(c25721C6s, 10);
                                    C24934Bnn c24934Bnn = new C24934Bnn();
                                    c24934Bnn.A00 = fbUserSession13;
                                    c24934Bnn.A01 = list6;
                                    c24934Bnn.A02 = c22439Ald;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c24871Bmm = c24934Bnn;
                                }
                                componentTree4.A0L(c25721C6s.A1Z(c24871Bmm, c41681s64, c27357CtL6));
                                return;
                            }
                            return;
                        }
                        if (this instanceof C25706C6d) {
                            C25706C6d c25706C6d = (C25706C6d) this;
                            LithoView lithoView18 = ((AbstractC25831CFz) c25706C6d).A01;
                            if (lithoView18 == null) {
                                return;
                            }
                            FbUserSession fbUserSession14 = c25706C6d.A00;
                            if (fbUserSession14 != null) {
                                C27013CnP c27013CnP = (C27013CnP) c25706C6d.A05.getValue();
                                MigColorScheme migColorScheme = c25706C6d.A04;
                                if (migColorScheme == null) {
                                    str = "colorScheme";
                                } else {
                                    CXp cXp = c25706C6d.A03;
                                    if (cXp != null) {
                                        C24750yX.A0G(c27013CnP, 2);
                                        C24427Bfc c24427Bfc = new C24427Bfc();
                                        c24427Bfc.A00 = fbUserSession14;
                                        c24427Bfc.A01 = c27013CnP;
                                        c24427Bfc.A03 = migColorScheme;
                                        c24427Bfc.A02 = cXp;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoView18.A11(c24427Bfc);
                                        return;
                                    }
                                    str = "viewData";
                                }
                            } else {
                                str = "fbUserSession";
                            }
                        } else {
                            if (this instanceof C25703C6a) {
                                C25703C6a c25703C6a = (C25703C6a) this;
                                LithoView lithoView19 = ((AbstractC25831CFz) c25703C6a).A01;
                                if (lithoView19 == null || c25703C6a.getContext() == null) {
                                    return;
                                }
                                c25703C6a.A1c();
                                ComponentTree componentTree5 = lithoView19.A00;
                                if (componentTree5 != null) {
                                    C41681s6 c41681s65 = lithoView19.A0A;
                                    C27605CyS c27605CyS5 = new C27605CyS();
                                    c27605CyS5.A01 = 2132025291;
                                    C27357CtL c27357CtLA094 = A09(c27605CyS5, c25703C6a, 34);
                                    MigColorScheme migColorSchemeA0k12 = AbstractC22354AkF.A0k(c25703C6a);
                                    String str5 = c25703C6a.A03;
                                    boolean z12 = c25703C6a.A04;
                                    DRA dra3 = new DRA(c25703C6a, 10);
                                    C24419BfU c24419BfU = new C24419BfU();
                                    c24419BfU.A01 = migColorSchemeA0k12;
                                    c24419BfU.A02 = str5;
                                    c24419BfU.A03 = z12;
                                    c24419BfU.A00 = dra3;
                                    AbstractC22358AkJ.A1A(c24419BfU, c41681s65, componentTree5, c25703C6a, c27357CtLA094);
                                    return;
                                }
                                return;
                            }
                            if (this instanceof C6X) {
                                C6X c6x = (C6X) this;
                                C27605CyS c27605CyS6 = new C27605CyS();
                                c27605CyS6.A01 = 2132034923;
                                C27357CtL c27357CtLA002 = c27605CyS6.A00();
                                LithoView lithoView20 = c6x.A01;
                                if (lithoView20 == null) {
                                    return;
                                }
                                C41681s6 c41681s6A0I4 = AbstractC22357AkI.A0I(c6x);
                                FbUserSession fbUserSession15 = c6x.A00;
                                if (fbUserSession15 != null) {
                                    MigColorScheme migColorSchemeA0k13 = AbstractC22354AkF.A0k(c6x);
                                    C124915uM c124915uM = c6x.A02;
                                    if (c124915uM != null) {
                                        boolean z13 = !AbstractC22359AkK.A1b(c124915uM.A09);
                                        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c6x, 106);
                                        C24415BfQ c24415BfQ = new C24415BfQ();
                                        c24415BfQ.A00 = fbUserSession15;
                                        c24415BfQ.A01 = migColorSchemeA0k13;
                                        c24415BfQ.A03 = z13;
                                        c24415BfQ.A02 = c22615AoZA0w;
                                        AbstractC22358AkJ.A1F(c24415BfQ, c41681s6A0I4, lithoView20, c6x, c27357CtLA002);
                                        return;
                                    }
                                    str = "unreadReelsSettingsRepository";
                                }
                            } else if (this instanceof C6M) {
                                C6M c6m = (C6M) this;
                                LithoView lithoView21 = ((AbstractC25831CFz) c6m).A01;
                                if (lithoView21 == null || (context9 = c6m.getContext()) == null) {
                                    return;
                                }
                                C41681s6 c41681s6A077 = A07(context9, c6m);
                                C27357CtL c27357CtL7 = c6m.A02;
                                if (c27357CtL7 != null) {
                                    FbUserSession fbUserSession16 = c6m.A00;
                                    if (fbUserSession16 != null) {
                                        MigColorScheme migColorSchemeA0k14 = AbstractC22354AkF.A0k(c6m);
                                        List list7 = c6m.A03;
                                        C22603AoM c22603AoM = new C22603AoM(c6m, 20);
                                        C24750yX.A0G(list7, 3);
                                        C24536BhN c24536BhN = new C24536BhN();
                                        c24536BhN.A00 = fbUserSession16;
                                        c24536BhN.A01 = migColorSchemeA0k14;
                                        c24536BhN.A02 = list7;
                                        c24536BhN.A04 = c22603AoM;
                                        c24536BhN.A03 = AnonymousClass016.A01(new C22603AoM(c24536BhN, 19));
                                        A0B(c24536BhN, c41681s6A077, lithoView21, c6m, c27357CtL7);
                                        return;
                                    }
                                    str = "fbUserSession";
                                }
                                str = "titleBarParams";
                            } else if (this instanceof C6D) {
                                C6D c6d = (C6D) this;
                                LithoView lithoView22 = ((AbstractC25831CFz) c6d).A01;
                                if (lithoView22 == null || (context8 = c6d.getContext()) == null) {
                                    return;
                                }
                                C41681s6 c41681s6A078 = A07(context8, c6d);
                                InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(c6d);
                                MigColorScheme migColorSchemeA0k15 = AbstractC22354AkF.A0k(c6d);
                                C24750yX.A0G(interfaceC875145mA0J, 2);
                                C24125Bak c24125Bak = new C24125Bak();
                                c24125Bak.A01 = migColorSchemeA0k15;
                                c24125Bak.A00 = interfaceC875145mA0J;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C27357CtL c27357CtL8 = c6d.A00;
                                if (c27357CtL8 != null) {
                                    AbstractC22354AkF.A1I(c24125Bak, c41681s6A078, lithoView22, c6d, c27357CtL8);
                                    return;
                                }
                            } else {
                                if (!(this instanceof C6R)) {
                                    if (this instanceof C6W) {
                                        C6W c6w = (C6W) this;
                                        if (c6w.A02 != null) {
                                            LithoView lithoView23 = ((AbstractC25831CFz) c6w).A01;
                                            Context context19 = c6w.getContext();
                                            if (lithoView23 == null || context19 == null) {
                                                return;
                                            }
                                            c6w.A1c();
                                            C27605CyS c27605CyS7 = new C27605CyS();
                                            c27605CyS7.A01 = 2132031038;
                                            C27357CtL c27357CtLA003 = c27605CyS7.A00();
                                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context19);
                                            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(c6w);
                                            Boolean bool = c6w.A02;
                                            FbUserSession fbUserSession17 = c6w.A00;
                                            if (fbUserSession17 == null) {
                                                C18N.A1A();
                                                throw C0RU.createAndThrow();
                                            }
                                            if (bool != null) {
                                                z2 = bool.booleanValue();
                                            }
                                            C27158Cpp c27158Cpp = new C27158Cpp(c6w, migColorSchemeA0V);
                                            C24750yX.A0G(migColorSchemeA0V, 2);
                                            C24399BfA c24399BfA = new C24399BfA();
                                            c24399BfA.A00 = fbUserSession17;
                                            c24399BfA.A02 = migColorSchemeA0V;
                                            c24399BfA.A03 = z2;
                                            c24399BfA.A01 = c27158Cpp;
                                            AbstractC22358AkJ.A1F(c24399BfA, c41681s6A0L, lithoView23, c6w, c27357CtLA003);
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof C6Q) {
                                        C6Q c6q = (C6Q) this;
                                        if (c6q.getContext() == null || (lithoView = ((AbstractC25831CFz) c6q).A01) == null) {
                                            return;
                                        }
                                        c6q.A1c();
                                        C41681s6 c41681s6A0I5 = AbstractC22357AkI.A0I(c6q);
                                        C27357CtL c27357CtL9 = c6q.A05;
                                        FbUserSession fbUserSession18 = c6q.A00;
                                        if (fbUserSession18 == null) {
                                            C18N.A1A();
                                            throw C0RU.createAndThrow();
                                        }
                                        MigColorScheme migColorSchemeA0k16 = AbstractC22354AkF.A0k(c6q);
                                        boolean z14 = c6q.A03;
                                        DRS drsA005 = DRS.A00(c6q, 126);
                                        C24387Bey c24387Bey = new C24387Bey();
                                        c24387Bey.A00 = fbUserSession18;
                                        c24387Bey.A02 = migColorSchemeA0k16;
                                        c24387Bey.A03 = z14;
                                        c24387Bey.A01 = drsA005;
                                        A0B(c24387Bey, c41681s6A0I5, lithoView, c6q, c27357CtL9);
                                        return;
                                    }
                                    if (this instanceof C25710C6h) {
                                        C25710C6h.A01((C25710C6h) this, C17700kr.A00);
                                        return;
                                    }
                                    if (this instanceof C6C) {
                                        C6C c6c = (C6C) this;
                                        LithoView lithoView24 = ((AbstractC25831CFz) c6c).A01;
                                        if (lithoView24 == null || c6c.getContext() == null) {
                                            return;
                                        }
                                        c6c.A1c();
                                        AbstractC272018e.A05(100078);
                                        C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(c6c.getContext());
                                        C44101wk c44101wk = new C44101wk(c6c.getContext());
                                        C27605CyS c27605CyS8 = new C27605CyS();
                                        c27605CyS8.A04 = c6c.getContext().getString(2132030738);
                                        C27357CtL c27357CtLA004 = c27605CyS8.A00();
                                        C26u c26uA01 = C26D.A01(c41681s6A0L2, null, 0);
                                        C2Sd c2SdA05 = C2SV.A05(c41681s6A0L2);
                                        C2SW c2sw = new C2SW();
                                        C2SX c2sx = new C2SX();
                                        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
                                        c44261x0A00.A01(EnumC44251wz.A03);
                                        c2sx.A00 = c44261x0A00.A00();
                                        AbstractC22358AkJ.A1L(c2sw, c2sx.A00(), c2SdA05);
                                        c2SdA05.A2X(c6c.A01);
                                        BZ3 bz3A05 = C25470Bx8.A05(c44101wk);
                                        bz3A05.A2P(2132023194);
                                        RunnableC28600Ddb runnableC28600Ddb = new RunnableC28600Ddb(c6c);
                                        C25470Bx8 c25470Bx8 = bz3A05.A01;
                                        c25470Bx8.A03 = runnableC28600Ddb;
                                        c25470Bx8.A04 = true;
                                        int iB7S = c6c.A1a().B7S();
                                        C25470Bx8 c25470Bx82 = bz3A05.A01;
                                        c25470Bx82.A00 = iB7S;
                                        c25470Bx82.A01 = Layout.Alignment.ALIGN_NORMAL;
                                        c2SdA05.A2T(bz3A05.A2N());
                                        C25624Bzc c25624Bzc = new C25624Bzc();
                                        FbUserSession fbUserSession19 = c6c.A00;
                                        AnonymousClass066.A00(fbUserSession19);
                                        c25624Bzc.A00 = fbUserSession19;
                                        c25624Bzc.A02 = c6c.A1a();
                                        c25624Bzc.A01 = c6c;
                                        c2SdA05.A2W(c25624Bzc);
                                        c24134BatA1Z = c6c.A1Z(AbstractC165607oQ.A0X(c26uA01, c2SdA05.A2N()), c41681s6A0L2, c27357CtLA004);
                                        componentTree = lithoView24.A00;
                                        if (componentTree == null) {
                                            AbstractC22354AkF.A1L(ComponentTree.A01(c24134BatA1Z, c41681s6A0L2), lithoView24);
                                            return;
                                        }
                                    } else if (this instanceof C25705C6c) {
                                        C25705C6c c25705C6c = (C25705C6c) this;
                                        LithoView lithoView25 = ((AbstractC25831CFz) c25705C6c).A01;
                                        if (lithoView25 == null || (bundle = c25705C6c.mArguments) == null || c25705C6c.A00 == null) {
                                            return;
                                        }
                                        String string = bundle.getString("item_id");
                                        String string2 = AbstractC93744aC.A05(c25705C6c).getString(2132027582);
                                        String string3 = c25705C6c.mArguments.getString("key_reason_screen_title");
                                        if (string3 == null) {
                                            string3 = c25705C6c.getString(2132027581);
                                        }
                                        String[] stringArray = c25705C6c.mArguments.getStringArray("key_reason_screen_reasons_desc");
                                        String[] stringArray2 = c25705C6c.mArguments.getStringArray("key_reason_screen_reasons_value");
                                        String string4 = c25705C6c.mArguments.getString("key_reason_screen_button_label");
                                        if (string4 == null) {
                                            string4 = c25705C6c.getString(2132027580);
                                        }
                                        if (string == null || stringArray == null || stringArray.length <= 0 || stringArray2 == null || stringArray2.length <= 0) {
                                            c25705C6c.A1b();
                                            return;
                                        }
                                        c25705C6c.A1c();
                                        C41681s6 c41681s6A0I6 = AbstractC22357AkI.A0I(c25705C6c);
                                        C27605CyS c27605CyS9 = new C27605CyS();
                                        c27605CyS9.A04 = string2;
                                        C27357CtL c27357CtLA0A = A0A(c27605CyS9, c25705C6c, 158);
                                        C26u c26uA012 = C26D.A01(c41681s6A0I6, null, 0);
                                        AbstractC165617oR.A1A(c26uA012);
                                        c26uA012.A2M(!c25705C6c.A03);
                                        BuH buH = new BuH();
                                        BXV bxv = new BXV(buH, c41681s6A0I6, 0, 0);
                                        bxv.A03 = new String[]{"colorScheme", "fbUserSession", "listener", "reasonsDesc", "reasonsValue", "screenTitle", "selectedReason"};
                                        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
                                        bxv.A02 = bitSetA1D;
                                        bxv.A01 = buH;
                                        bxv.A00 = c41681s6A0I6;
                                        bitSetA1D.clear();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        buH.A00 = c25705C6c.A00;
                                        bitSetA1D.set(1);
                                        MigColorScheme migColorSchemeA1a = c25705C6c.A1a();
                                        BuH buH2 = bxv.A01;
                                        buH2.A02 = migColorSchemeA1a;
                                        BitSet bitSet = bxv.A02;
                                        bitSet.set(0);
                                        buH2.A05 = stringArray;
                                        bitSet.set(3);
                                        buH2.A06 = stringArray2;
                                        bitSet.set(4);
                                        buH2.A03 = string3;
                                        bitSet.set(5);
                                        buH2.A04 = c25705C6c.A02;
                                        bitSet.set(6);
                                        buH2.A01 = new C26914Cld(c25705C6c);
                                        bitSet.set(2);
                                        AbstractC88894Cm.A05(bitSet, bxv.A03, 7);
                                        bxv.A0D();
                                        c26uA012.A2P(bxv.A01);
                                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6A0I6, null);
                                        anonymousClass273A01.A2V();
                                        anonymousClass273A01.A0r(16.0f);
                                        anonymousClass273A01.A0K();
                                        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6A0I6);
                                        c24067BZoA05.A2R(c25705C6c.A1a());
                                        c24067BZoA05.A2T(string4);
                                        c24067BZoA05.A2M(!TextUtils.isEmpty(c25705C6c.A02));
                                        c24067BZoA05.A0K();
                                        c24067BZoA05.A0w(16.0f);
                                        c24067BZoA05.A0t(16.0f);
                                        c24067BZoA05.A0H();
                                        c24067BZoA05.A01.A05 = c25705C6c.A03 ? EnumC94054aj.A03 : EnumC94054aj.A02;
                                        AbstractC22355AkG.A1D(c26uA012, C24067BZo.A06(new ViewOnClickListenerC27917DEq(c25705C6c, string, TextUtils.isEmpty(c25705C6c.A02) ? "" : c25705C6c.A02, 2), c24067BZoA05), anonymousClass273A01);
                                        c24134BatA1Z = c25705C6c.A1Z(c26uA012.A00, c41681s6A0I6, c27357CtLA0A);
                                        componentTree = lithoView25.A00;
                                        if (componentTree == null) {
                                            AbstractC22354AkF.A1L(ComponentTree.A01(c24134BatA1Z, c41681s6A0I6), lithoView25);
                                            return;
                                        }
                                    } else if (this instanceof C25719C6q) {
                                        C25719C6q c25719C6q = (C25719C6q) this;
                                        LithoView lithoView26 = ((AbstractC25831CFz) c25719C6q).A01;
                                        if (lithoView26 == null || (context6 = c25719C6q.getContext()) == null) {
                                            return;
                                        }
                                        c25719C6q.A1c();
                                        C27357CtL c27357CtL10 = new C27357CtL(null, S2B.A01, C28261DSh.A00(c25719C6q, 152), null, 2132020730, 0, false, true, false);
                                        C41681s6 c41681s6A0L3 = AbstractC22352AkD.A0L(context6);
                                        new C41681s6(context6);
                                        FbUserSession fbUserSession20 = c25719C6q.A00;
                                        str = "fbUserSession";
                                        if (fbUserSession20 != null) {
                                            MigColorScheme migColorSchemeA0k17 = AbstractC22354AkF.A0k(c25719C6q);
                                            boolean z15 = c25719C6q.A06;
                                            Integer num2 = c25719C6q.A04;
                                            Integer numValueOf = Integer.valueOf(num2 != null ? num2.intValue() : 1);
                                            C26904ClT c26904ClT = c25719C6q.A08;
                                            Boolean bool2 = c25719C6q.A03;
                                            Integer num3 = c25719C6q.A05;
                                            C24750yX.A0G(c26904ClT, 5);
                                            C25046Bpb c25046Bpb = new C25046Bpb();
                                            c25046Bpb.A00 = fbUserSession20;
                                            c25046Bpb.A02 = migColorSchemeA0k17;
                                            c25046Bpb.A06 = z15;
                                            c25046Bpb.A04 = numValueOf;
                                            c25046Bpb.A01 = c26904ClT;
                                            c25046Bpb.A03 = bool2;
                                            c25046Bpb.A05 = num3;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (c25719C6q.A07) {
                                                if (c25719C6q.A01 == null) {
                                                    str = "shareContactPrivacyControlLogger";
                                                } else if (c25719C6q.A00 != null) {
                                                    c25719C6q.A07 = false;
                                                }
                                            }
                                            lithoView26.A11(c25719C6q.A1Z(c25046Bpb, c41681s6A0L3, c27357CtL10));
                                            return;
                                        }
                                    } else if (this instanceof C6G) {
                                        C6G c6g = (C6G) this;
                                        LithoView lithoView27 = ((AbstractC25831CFz) c6g).A01;
                                        if (lithoView27 == null) {
                                            return;
                                        }
                                        FbUserSession fbUserSession21 = c6g.A00;
                                        if (fbUserSession21 != null) {
                                            C23961BSy c23961BSy = new C23961BSy(false, 4);
                                            C26885Cl9 c26885Cl9 = (C26885Cl9) c6g.A04.getValue();
                                            MigColorScheme migColorSchemeA0k18 = AbstractC22354AkF.A0k(c6g);
                                            C23078Awj c23078Awj = c6g.A01;
                                            str = "viewModel";
                                            if (c23078Awj != null) {
                                                EnumC25942CKo enumC25942CKo = (EnumC25942CKo) c23078Awj.A00.getValue();
                                                if (enumC25942CKo == null) {
                                                    enumC25942CKo = EnumC25942CKo.A03;
                                                }
                                                C23078Awj c23078Awj2 = c6g.A01;
                                                if (c23078Awj2 != null) {
                                                    int iA01 = ((EbIrbBackupProgressApi) C273418w.A0D(c23078Awj2.A02)).A01();
                                                    C23078Awj c23078Awj3 = c6g.A01;
                                                    if (c23078Awj3 != null) {
                                                        int i5 = AbstractC22362AkN.A0i(c23078Awj3.A02).A02;
                                                        C23078Awj c23078Awj4 = c6g.A01;
                                                        if (c23078Awj4 != null) {
                                                            int i6 = i5 - AbstractC22362AkN.A0i(c23078Awj4.A02).A01;
                                                            C23078Awj c23078Awj5 = c6g.A01;
                                                            if (c23078Awj5 != null) {
                                                                int i7 = AbstractC22362AkN.A0i(c23078Awj5.A02).A02;
                                                                C23882BPj c23882BPj = new C23882BPj();
                                                                c23882BPj.A03 = enumC25942CKo;
                                                                c23882BPj.A00 = iA01;
                                                                c23882BPj.A01 = i6;
                                                                c23882BPj.A02 = i7;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                C26884Cl8 c26884Cl8 = (C26884Cl8) c6g.A03.getValue();
                                                                C18O.A1O(c26885Cl9, 3, c26884Cl8);
                                                                C24607BiW c24607BiW = new C24607BiW();
                                                                c24607BiW.A00 = fbUserSession21;
                                                                c24607BiW.A01 = c23961BSy;
                                                                c24607BiW.A04 = c26885Cl9;
                                                                c24607BiW.A05 = migColorSchemeA0k18;
                                                                c24607BiW.A02 = c23882BPj;
                                                                c24607BiW.A03 = c26884Cl8;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                lithoView27.A11(c24607BiW);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (this instanceof C25714C6l) {
                                        C25714C6l c25714C6l = (C25714C6l) this;
                                        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = c25714C6l.A03;
                                        str = "viewData";
                                        if (encryptedBackupsSettingFragmentViewData != null) {
                                            C0WF c0wf = encryptedBackupsSettingFragmentViewData.A0U;
                                            if (c0wf == null) {
                                                str = "_settingModel";
                                            } else {
                                                C194979Hm c194979Hm = (C194979Hm) c0wf.getValue();
                                                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2 = c25714C6l.A03;
                                                if (encryptedBackupsSettingFragmentViewData2 != null) {
                                                    C0WF c0wf2 = encryptedBackupsSettingFragmentViewData2.A0T;
                                                    if (c0wf2 != null) {
                                                        c25714C6l.A1e(c194979Hm, (C23901BQe) c0wf2.getValue());
                                                        return;
                                                    }
                                                    str = "_contentModel";
                                                }
                                            }
                                        }
                                    } else if (this instanceof C6N) {
                                        C6N c6n = (C6N) this;
                                        LithoView lithoView28 = ((AbstractC25831CFz) c6n).A01;
                                        if (lithoView28 == null) {
                                            return;
                                        }
                                        FbUserSession fbUserSession22 = c6n.A00;
                                        if (fbUserSession22 != null) {
                                            CXh cXh = c6n.A01;
                                            if (cXh != null) {
                                                Object value = cXh.A02.getValue();
                                                C3y c3y = C3y.A00;
                                                C23961BSy c23961BSy2 = new C23961BSy(C24750yX.areEqual(value, c3y), 3);
                                                C26882Cl6 c26882Cl6 = (C26882Cl6) c6n.A04.getValue();
                                                CXh cXh2 = c6n.A01;
                                                str = "viewData";
                                                if (cXh2 != null) {
                                                    boolean zAreEqual = C24750yX.areEqual(cXh2.A02.getValue(), C3x.A00);
                                                    CXh cXh3 = c6n.A01;
                                                    if (cXh3 != null) {
                                                        boolean zAreEqual2 = C24750yX.areEqual(cXh3.A02.getValue(), c3y);
                                                        CXh cXh4 = c6n.A01;
                                                        if (cXh4 != null) {
                                                            BTC btc = new BTC(cXh4.A01.getValue(), 2, zAreEqual, zAreEqual2);
                                                            C26881Cl5 c26881Cl5 = (C26881Cl5) c6n.A03.getValue();
                                                            MigColorScheme migColorSchemeA0k19 = AbstractC22354AkF.A0k(c6n);
                                                            C18O.A1N(c26882Cl6, 3, c26881Cl5);
                                                            C24605BiU c24605BiU = new C24605BiU();
                                                            c24605BiU.A00 = fbUserSession22;
                                                            c24605BiU.A01 = c23961BSy2;
                                                            c24605BiU.A04 = c26882Cl6;
                                                            c24605BiU.A02 = btc;
                                                            c24605BiU.A03 = c26881Cl5;
                                                            c24605BiU.A05 = migColorSchemeA0k19;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            lithoView28.A11(c24605BiU);
                                                            return;
                                                        }
                                                    }
                                                }
                                            } else {
                                                str = "viewData";
                                            }
                                        }
                                    } else if (this instanceof C6L) {
                                        C6L c6l = (C6L) this;
                                        LithoView lithoView29 = ((AbstractC25831CFz) c6l).A01;
                                        if (lithoView29 == null) {
                                            return;
                                        }
                                        C41681s6 c41681s66 = lithoView29.A0A;
                                        C27605CyS c27605CyS10 = new C27605CyS();
                                        c27605CyS10.A04 = "EB SDK Jest-E2E Tests Buttons";
                                        C27357CtL c27357CtLA005 = c27605CyS10.A00();
                                        FbUserSession fbUserSession23 = c6l.A00;
                                        if (fbUserSession23 != null) {
                                            MigColorScheme migColorSchemeA0k20 = AbstractC22354AkF.A0k(c6l);
                                            C26880Cl4 c26880Cl4 = c6l.A01;
                                            if (c26880Cl4 != null) {
                                                C24226BcN c24226BcN = new C24226BcN();
                                                c24226BcN.A00 = fbUserSession23;
                                                c24226BcN.A02 = migColorSchemeA0k20;
                                                c24226BcN.A01 = c26880Cl4;
                                                AbstractC22358AkJ.A1F(c24226BcN, c41681s66, lithoView29, c6l, c27357CtLA005);
                                                return;
                                            }
                                            str = "componentListener";
                                        }
                                        str = "fbUserSession";
                                    } else {
                                        if (this instanceof C6K) {
                                            C6K c6k = (C6K) this;
                                            LithoView lithoView30 = ((AbstractC25831CFz) c6k).A01;
                                            if (lithoView30 == null) {
                                                return;
                                            }
                                            C41681s6 c41681s67 = lithoView30.A0A;
                                            C27605CyS c27605CyS11 = new C27605CyS();
                                            c27605CyS11.A04 = "EB Passkey playground";
                                            C27357CtL c27357CtLA006 = c27605CyS11.A00();
                                            FbUserSession fbUserSession24 = c6k.A00;
                                            if (fbUserSession24 != null) {
                                                MigColorScheme migColorSchemeA0k21 = AbstractC22354AkF.A0k(c6k);
                                                C26859Ckj c26859Ckj = c6k.A01;
                                                if (c26859Ckj != null) {
                                                    C24222BcJ c24222BcJ = new C24222BcJ();
                                                    c24222BcJ.A00 = fbUserSession24;
                                                    c24222BcJ.A02 = migColorSchemeA0k21;
                                                    c24222BcJ.A01 = c26859Ckj;
                                                    AbstractC22358AkJ.A1F(c24222BcJ, c41681s67, lithoView30, c6k, c27357CtLA006);
                                                    return;
                                                }
                                                str = "componentListener";
                                            }
                                        } else {
                                            if (this instanceof C6V) {
                                                C6V c6v = (C6V) this;
                                                LithoView lithoView31 = ((AbstractC25831CFz) c6v).A01;
                                                if (lithoView31 == null || (context5 = c6v.getContext()) == null) {
                                                    return;
                                                }
                                                C41681s6 c41681s6A079 = A07(context5, c6v);
                                                C22957AuU c22957AuUA053 = C22945AuI.A05(c41681s6A079);
                                                DBB dbbA00 = ((C27464CvY) C273418w.A0D(c6v.A03)).A00(c41681s6A079, AbstractC22354AkF.A0k(c6v));
                                                String strA0x = AbstractC22354AkF.A0x(c6v, 2132035127);
                                                C23090Aww c23090Aww = c6v.A00;
                                                if (c23090Aww != null) {
                                                    DBB.A06(dbbA00, DRS.A00(c6v, 58), "", strA0x, AbstractC22359AkK.A1a(c23090Aww.A00));
                                                    dbbA00.A0L(AbstractC22354AkF.A0x(c6v, 2132035122));
                                                    C22957AuU.A07(c22957AuUA053, dbbA00.A03);
                                                    c22957AuUA053.A0K();
                                                    C22945AuI c22945AuIA063 = C22957AuU.A06(c22957AuUA053);
                                                    C27357CtL c27357CtL11 = c6v.A01;
                                                    if (c27357CtL11 != null) {
                                                        AbstractC22354AkF.A1I(c22945AuIA063, c41681s6A079, lithoView31, c6v, c27357CtL11);
                                                        return;
                                                    }
                                                }
                                                str = "viewModel";
                                            } else if (this instanceof C6B) {
                                                C6B c6b = (C6B) this;
                                                Context context20 = c6b.getContext();
                                                if (context20 == null) {
                                                    return;
                                                }
                                                C41681s6 c41681s6A0L4 = AbstractC22352AkD.A0L(context20);
                                                MigColorScheme migColorSchemeA0k22 = AbstractC22354AkF.A0k(c6b);
                                                LithoView lithoView32 = ((AbstractC25831CFz) c6b).A01;
                                                if (lithoView32 == null) {
                                                    return;
                                                }
                                                FbUserSession fbUserSession25 = c6b.A00;
                                                if (fbUserSession25 != null) {
                                                    String strA0P3 = c41681s6A0L4.A0P(2132021785);
                                                    String strA0P4 = c41681s6A0L4.A0P(2132021784);
                                                    String strA0P5 = c41681s6A0L4.A0P(2132021781);
                                                    String strA0P6 = c41681s6A0L4.A0P(2132021779);
                                                    C27122CpE c27122CpE = c6b.A01;
                                                    if (c27122CpE != null) {
                                                        C46118Lqn c46118Lqn = new C46118Lqn(c27122CpE, strA0P5, strA0P3, strA0P4, strA0P6);
                                                        C24196Bbt c24196Bbt = new C24196Bbt();
                                                        c24196Bbt.A00 = fbUserSession25;
                                                        c24196Bbt.A02 = migColorSchemeA0k22;
                                                        c24196Bbt.A01 = c46118Lqn;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        lithoView32.A10(c24196Bbt);
                                                        return;
                                                    }
                                                    str = "settingListener";
                                                }
                                            } else if (this instanceof C6A) {
                                                C6A c6a = (C6A) this;
                                                Context context21 = c6a.getContext();
                                                if (context21 == null) {
                                                    return;
                                                }
                                                C41681s6 c41681s6A0L5 = AbstractC22352AkD.A0L(context21);
                                                MigColorScheme migColorSchemeA0k23 = AbstractC22354AkF.A0k(c6a);
                                                LithoView lithoView33 = ((AbstractC25831CFz) c6a).A01;
                                                if (lithoView33 == null) {
                                                    return;
                                                }
                                                FbUserSession fbUserSession26 = c6a.A00;
                                                if (fbUserSession26 != null) {
                                                    String strA0P7 = c41681s6A0L5.A0P(2132021787);
                                                    String strA0P8 = c41681s6A0L5.A0P(2132021786);
                                                    String strA0P9 = c41681s6A0L5.A0P(2132021788);
                                                    C27121CpD c27121CpD = c6a.A01;
                                                    if (c27121CpD != null) {
                                                        BTM btm = new BTM(c27121CpD, strA0P9, strA0P7, strA0P8);
                                                        C24195Bbs c24195Bbs = new C24195Bbs();
                                                        c24195Bbs.A00 = fbUserSession26;
                                                        c24195Bbs.A02 = migColorSchemeA0k23;
                                                        c24195Bbs.A01 = btm;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        lithoView33.A10(c24195Bbs);
                                                        return;
                                                    }
                                                    str = "settingListener";
                                                }
                                            } else if (this instanceof C69) {
                                                C69 c69 = (C69) this;
                                                Context context22 = c69.getContext();
                                                if (context22 == null) {
                                                    return;
                                                }
                                                C41681s6 c41681s6A0L6 = AbstractC22352AkD.A0L(context22);
                                                MigColorScheme migColorSchemeA0k24 = AbstractC22354AkF.A0k(c69);
                                                LithoView lithoView34 = ((AbstractC25831CFz) c69).A01;
                                                if (lithoView34 == null) {
                                                    return;
                                                }
                                                FbUserSession fbUserSession27 = c69.A00;
                                                if (fbUserSession27 != null) {
                                                    String strA0P10 = c41681s6A0L6.A0P(2132021780);
                                                    String strA0P11 = c41681s6A0L6.A0P(2132021778);
                                                    String strA0P12 = c41681s6A0L6.A0P(2132021781);
                                                    C27120CpC c27120CpC = c69.A01;
                                                    if (c27120CpC != null) {
                                                        BTM btm2 = new BTM(c27120CpC, strA0P12, strA0P10, strA0P11);
                                                        C24194Bbr c24194Bbr = new C24194Bbr();
                                                        c24194Bbr.A00 = fbUserSession27;
                                                        c24194Bbr.A02 = migColorSchemeA0k24;
                                                        c24194Bbr.A01 = btm2;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        lithoView34.A10(c24194Bbr);
                                                        return;
                                                    }
                                                    str = "settingListener";
                                                }
                                            } else {
                                                if (this instanceof C6H) {
                                                    C6H c6h = (C6H) this;
                                                    LithoView lithoView35 = ((AbstractC25831CFz) c6h).A01;
                                                    Context context23 = c6h.getContext();
                                                    if (lithoView35 == null || context23 == null || c6h.A01 == null) {
                                                        return;
                                                    }
                                                    c6h.A1c();
                                                    FbUserSession fbUserSession28 = c6h.A04;
                                                    MigColorScheme migColorSchemeA0k25 = AbstractC22354AkF.A0k(c6h);
                                                    E6P e6p = c6h.A01;
                                                    if (e6p == null) {
                                                        C24750yX.A0O("screen");
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    C22475AmF c22475AmF = new C22475AmF(c6h, 19);
                                                    C22475AmF c22475AmF2 = new C22475AmF(c6h, 20);
                                                    C29963E3e c29963E3eA00 = C29963E3e.A00(c6h, 26);
                                                    C22602AoL c22602AoLA01 = C22602AoL.A01(c6h, 42);
                                                    C29963E3e c29963E3eA002 = C29963E3e.A00(c6h, 27);
                                                    C29963E3e c29963E3eA003 = C29963E3e.A00(c6h, 28);
                                                    C22475AmF c22475AmF3 = new C22475AmF(c6h, 21);
                                                    C22475AmF c22475AmF4 = new C22475AmF(c6h, 22);
                                                    C22475AmF c22475AmF5 = new C22475AmF(c6h, 23);
                                                    C22475AmF c22475AmF6 = new C22475AmF(c6h, 15);
                                                    C22475AmF c22475AmF7 = new C22475AmF(c6h, 16);
                                                    C22475AmF c22475AmF8 = new C22475AmF(c6h, 17);
                                                    C29963E3e c29963E3eA004 = C29963E3e.A00(c6h, 25);
                                                    C22475AmF c22475AmF9 = new C22475AmF(c6h, 18);
                                                    C24750yX.A0G(fbUserSession28, 1);
                                                    C24858BmZ c24858BmZ = new C24858BmZ();
                                                    c24858BmZ.A00 = fbUserSession28;
                                                    c24858BmZ.A02 = migColorSchemeA0k25;
                                                    c24858BmZ.A01 = e6p;
                                                    c24858BmZ.A0B = c22475AmF;
                                                    c24858BmZ.A09 = c22475AmF2;
                                                    c24858BmZ.A0D = c29963E3eA00;
                                                    c24858BmZ.A0G = c22602AoLA01;
                                                    c24858BmZ.A0E = c29963E3eA002;
                                                    c24858BmZ.A0C = c29963E3eA003;
                                                    c24858BmZ.A08 = c22475AmF3;
                                                    c24858BmZ.A06 = c22475AmF4;
                                                    c24858BmZ.A05 = c22475AmF5;
                                                    c24858BmZ.A0A = c22475AmF6;
                                                    c24858BmZ.A07 = c22475AmF7;
                                                    c24858BmZ.A03 = c22475AmF8;
                                                    c24858BmZ.A0F = c29963E3eA004;
                                                    c24858BmZ.A04 = c22475AmF9;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    lithoView35.A10(c24858BmZ);
                                                    return;
                                                }
                                                if (this instanceof C67) {
                                                    C67 c67 = (C67) this;
                                                    LithoView lithoView36 = ((AbstractC25831CFz) c67).A01;
                                                    Context context24 = c67.getContext();
                                                    if (lithoView36 == null || context24 == null) {
                                                        return;
                                                    }
                                                    C41681s6 c41681s6A0710 = A07(context24, c67);
                                                    C27605CyS c27605CyS12 = new C27605CyS();
                                                    c27605CyS12.A01 = 2132024569;
                                                    C27357CtL c27357CtLA007 = c27605CyS12.A00();
                                                    FbUserSession fbUserSession29 = c67.A00;
                                                    str = "fbUserSession";
                                                    if (fbUserSession29 != null) {
                                                        MigColorScheme migColorSchemeA0k26 = AbstractC22354AkF.A0k(c67);
                                                        C26814Cjz c26814Cjz = (C26814Cjz) C273418w.A0D(c67.A01);
                                                        FbUserSession fbUserSession30 = c67.A00;
                                                        if (fbUserSession30 != null) {
                                                            C273418w.A0G(c26814Cjz.A00);
                                                            boolean zA002 = C181618gk.A00(fbUserSession30);
                                                            UBW ubw3 = c67.A02;
                                                            C24750yX.A0G(ubw3, 4);
                                                            C24348BeL c24348BeL = new C24348BeL();
                                                            c24348BeL.A00 = fbUserSession29;
                                                            c24348BeL.A02 = migColorSchemeA0k26;
                                                            c24348BeL.A03 = zA002;
                                                            c24348BeL.A01 = ubw3;
                                                            A0B(c24348BeL, c41681s6A0710, lithoView36, c67, c27357CtLA007);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    if (this instanceof C25723C6u) {
                                                        C25723C6u c25723C6u = (C25723C6u) this;
                                                        LithoView lithoView37 = ((AbstractC25831CFz) c25723C6u).A01;
                                                        if (lithoView37 == null || c25723C6u.getContext() == null) {
                                                            return;
                                                        }
                                                        boolean z16 = c25723C6u.requireArguments().getBoolean("isToggled");
                                                        String strValueOf = String.valueOf(c25723C6u.requireArguments().getString("pageId"));
                                                        c25723C6u.A1c();
                                                        ComponentTree componentTree6 = lithoView37.A00;
                                                        if (componentTree6 != null) {
                                                            C41681s6 c41681s68 = lithoView37.A0A;
                                                            C27605CyS c27605CyS13 = new C27605CyS();
                                                            c27605CyS13.A01 = 2132026907;
                                                            C27357CtL c27357CtLA0A2 = A0A(c27605CyS13, c25723C6u, 42);
                                                            Context context25 = c25723C6u.getContext();
                                                            FbUserSession fbUserSession31 = c25723C6u.A00;
                                                            if (fbUserSession31 == null) {
                                                                C18N.A1A();
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            MigColorScheme migColorSchemeA0k27 = AbstractC22354AkF.A0k(c25723C6u);
                                                            C24750yX.A0G(strValueOf, 5);
                                                            C24478BgR c24478BgR = new C24478BgR();
                                                            c24478BgR.A00 = context25;
                                                            c24478BgR.A01 = fbUserSession31;
                                                            c24478BgR.A02 = migColorSchemeA0k27;
                                                            c24478BgR.A04 = z16;
                                                            c24478BgR.A03 = strValueOf;
                                                            AbstractC22358AkJ.A1A(c24478BgR, c41681s68, componentTree6, c25723C6u, c27357CtLA0A2);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof C25722C6t) {
                                                        C25722C6t c25722C6t = (C25722C6t) this;
                                                        LithoView lithoView38 = ((AbstractC25831CFz) c25722C6t).A01;
                                                        if (lithoView38 == null || c25722C6t.getContext() == null) {
                                                            return;
                                                        }
                                                        boolean z17 = c25722C6t.requireArguments().getBoolean("isToggled");
                                                        String strValueOf2 = String.valueOf(c25722C6t.requireArguments().getString("pageId"));
                                                        String strValueOf3 = String.valueOf(c25722C6t.requireArguments().getString("pageName"));
                                                        c25722C6t.A1c();
                                                        ComponentTree componentTree7 = lithoView38.A00;
                                                        if (componentTree7 != null) {
                                                            C41681s6 c41681s69 = lithoView38.A0A;
                                                            C27605CyS c27605CyS14 = new C27605CyS();
                                                            c27605CyS14.A01 = 2132019035;
                                                            C27357CtL c27357CtLA0A3 = A0A(c27605CyS14, c25722C6t, 41);
                                                            FbUserSession fbUserSession32 = c25722C6t.A00;
                                                            if (fbUserSession32 == null) {
                                                                C18N.A1A();
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            MigColorScheme migColorSchemeA0k28 = AbstractC22354AkF.A0k(c25722C6t);
                                                            C24750yX.A0G(strValueOf2, 4);
                                                            C24473BgM c24473BgM = new C24473BgM();
                                                            c24473BgM.A00 = fbUserSession32;
                                                            c24473BgM.A01 = migColorSchemeA0k28;
                                                            c24473BgM.A04 = z17;
                                                            c24473BgM.A02 = strValueOf2;
                                                            c24473BgM.A03 = strValueOf3;
                                                            AbstractC22358AkJ.A1A(c24473BgM, c41681s69, componentTree7, c25722C6t, c27357CtLA0A3);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof C6P) {
                                                        C6P c6p = (C6P) this;
                                                        LithoView lithoView39 = ((AbstractC25831CFz) c6p).A01;
                                                        if (lithoView39 == null || (context4 = c6p.getContext()) == null) {
                                                            return;
                                                        }
                                                        C41681s6 c41681s6A0711 = A07(context4, c6p);
                                                        FbUserSession fbUserSession33 = c6p.A00;
                                                        if (fbUserSession33 == null) {
                                                            C18N.A1A();
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        MigColorScheme migColorSchemeA0k29 = AbstractC22354AkF.A0k(c6p);
                                                        LiveData liveData = ((C23121AxX) c6p.A05.getValue()).A00;
                                                        C26765CjC c26765CjC = c6p.A02;
                                                        AbstractC22360AkL.A1O(liveData, c26765CjC);
                                                        C24329Be2 c24329Be2 = new C24329Be2();
                                                        c24329Be2.A01 = fbUserSession33;
                                                        c24329Be2.A03 = migColorSchemeA0k29;
                                                        c24329Be2.A00 = liveData;
                                                        c24329Be2.A02 = c26765CjC;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        C27605CyS c27605CyS15 = new C27605CyS();
                                                        c27605CyS15.A01 = 2132019029;
                                                        AbstractC22354AkF.A1I(c24329Be2, c41681s6A0711, lithoView39, c6p, c27605CyS15.A00());
                                                        lithoView39.A15(new C1071551n(c6p));
                                                        lithoView39.A0z(c6p);
                                                        return;
                                                    }
                                                    if (this instanceof C6T) {
                                                        C6T c6t = (C6T) this;
                                                        LithoView lithoView40 = ((AbstractC25831CFz) c6t).A01;
                                                        Context context26 = c6t.getContext();
                                                        if (lithoView40 == null || context26 == null) {
                                                            return;
                                                        }
                                                        C41681s6 c41681s6A0712 = A07(context26, c6t);
                                                        C27605CyS c27605CyS16 = new C27605CyS();
                                                        c27605CyS16.A01 = 2132019004;
                                                        C27357CtL c27357CtLA0A4 = A0A(c27605CyS16, c6t, 40);
                                                        TriState triState = TriState.UNSET;
                                                        TriState triStateValueOf = C18P.A1Z(c6t.A0A) ? TriState.valueOf(((C6XW) c6t.A09.getValue()).A03()) : TriState.UNSET;
                                                        C24750yX.A0F(triStateValueOf);
                                                        if (c6t.A01 == TriState.YES) {
                                                            z = c6t.A04;
                                                        }
                                                        FbUserSession fbUserSession34 = c6t.A00;
                                                        if (fbUserSession34 == null) {
                                                            C18N.A1A();
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        MigColorScheme migColorSchemeA0k30 = AbstractC22354AkF.A0k(c6t);
                                                        C2CD c2cd = c6t.A02;
                                                        boolean z18 = c6t.A05;
                                                        boolean z19 = c6t.A04;
                                                        C27102Cot c27102Cot = new C27102Cot(c41681s6A0712, c6t);
                                                        C24755Bku c24755Bku = new C24755Bku();
                                                        c24755Bku.A00 = fbUserSession34;
                                                        c24755Bku.A05 = migColorSchemeA0k30;
                                                        c24755Bku.A03 = c2cd;
                                                        c24755Bku.A07 = z18;
                                                        c24755Bku.A06 = z19;
                                                        c24755Bku.A08 = z;
                                                        c24755Bku.A01 = triState;
                                                        c24755Bku.A02 = triStateValueOf;
                                                        c24755Bku.A04 = c27102Cot;
                                                        A0B(c24755Bku, c41681s6A0712, lithoView40, c6t, c27357CtLA0A4);
                                                        return;
                                                    }
                                                    if (this instanceof C73) {
                                                        C73 c73 = (C73) this;
                                                        LithoView lithoView41 = ((AbstractC25831CFz) c73).A01;
                                                        if (lithoView41 == null || c73.getContext() == null) {
                                                            return;
                                                        }
                                                        c73.A1c();
                                                        C73.A01(lithoView41, c73);
                                                        return;
                                                    }
                                                    if (this instanceof C74) {
                                                        C74 c74 = (C74) this;
                                                        LithoView lithoView42 = ((AbstractC25831CFz) c74).A01;
                                                        if (lithoView42 == null || c74.getContext() == null) {
                                                            return;
                                                        }
                                                        c74.A1c();
                                                        C74.A01(lithoView42, (BQM) ((C26198CYe) C273418w.A0D(c74.A07)).A08.getValue(), c74, (CQB) ((C26198CYe) C273418w.A0D(c74.A07)).A07.getValue(), (List) ((C26198CYe) C273418w.A0D(c74.A07)).A09.getValue());
                                                        return;
                                                    }
                                                    if (this instanceof C25726C6y) {
                                                        C25726C6y c25726C6y = (C25726C6y) this;
                                                        LithoView lithoView43 = ((AbstractC25831CFz) c25726C6y).A01;
                                                        if (lithoView43 == null || (context3 = c25726C6y.getContext()) == null) {
                                                            return;
                                                        }
                                                        c25726C6y.A1c();
                                                        new C41681s6(context3);
                                                        Bundle bundle2 = c25726C6y.mArguments;
                                                        C25726C6y.A01(lithoView43, c25726C6y, bundle2 != null ? bundle2.getBoolean("arg_is_control_enabled") : true);
                                                        return;
                                                    }
                                                    if (this instanceof C25720C6r) {
                                                        C25720C6r c25720C6r = (C25720C6r) this;
                                                        LithoView lithoView44 = ((AbstractC25831CFz) c25720C6r).A01;
                                                        if (lithoView44 == null || c25720C6r.getContext() == null) {
                                                            return;
                                                        }
                                                        c25720C6r.A1c();
                                                        ComponentTree componentTree8 = lithoView44.A00;
                                                        if (componentTree8 != null) {
                                                            C41681s6 c41681s610 = lithoView44.A0A;
                                                            C27605CyS c27605CyS17 = new C27605CyS();
                                                            c27605CyS17.A01 = 2132034449;
                                                            C27357CtL c27357CtLA0A5 = A0A(c27605CyS17, c25720C6r, 33);
                                                            FbUserSession fbUserSession35 = c25720C6r.A01;
                                                            if (fbUserSession35 == null) {
                                                                C18N.A1A();
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            MigColorScheme migColorSchemeA0k31 = AbstractC22354AkF.A0k(c25720C6r);
                                                            boolean z20 = !c25720C6r.A03;
                                                            DRS drsA006 = DRS.A00(c25720C6r, 20);
                                                            C24325Bdy c24325Bdy = new C24325Bdy();
                                                            c24325Bdy.A00 = fbUserSession35;
                                                            c24325Bdy.A02 = migColorSchemeA0k31;
                                                            c24325Bdy.A03 = z20;
                                                            c24325Bdy.A01 = drsA006;
                                                            AbstractC22358AkJ.A1A(c24325Bdy, c41681s610, componentTree8, c25720C6r, c27357CtLA0A5);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof MemuSettingFragment) {
                                                        MemuSettingFragment memuSettingFragment = (MemuSettingFragment) this;
                                                        LithoView lithoView45 = ((AbstractC25831CFz) memuSettingFragment).A01;
                                                        if (lithoView45 == null || memuSettingFragment.getContext() == null) {
                                                            return;
                                                        }
                                                        memuSettingFragment.A1c();
                                                        C0K4 c0k4 = memuSettingFragment.A07;
                                                        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                                                        MigColorScheme migColorSchemeA0k32 = AbstractC22354AkF.A0k(memuSettingFragment);
                                                        boolean z21 = memuSettingFragment.A03;
                                                        boolean z22 = memuSettingFragment.A05;
                                                        c0k4.getValue();
                                                        boolean zA1X = C18N.A1X(C1CO.A08(), 36324896359340003L);
                                                        boolean z23 = memuSettingFragment.A04;
                                                        DRS drsA007 = DRS.A00(memuSettingFragment, 16);
                                                        DRS drsA008 = DRS.A00(memuSettingFragment, 17);
                                                        DRS drsA009 = DRS.A00(memuSettingFragment, 18);
                                                        DRS drsA0010 = DRS.A00(memuSettingFragment, 19);
                                                        C24750yX.A0G(fbUserSessionA0C, 1);
                                                        C25100BqT c25100BqT = new C25100BqT();
                                                        c25100BqT.A00 = fbUserSessionA0C;
                                                        c25100BqT.A05 = migColorSchemeA0k32;
                                                        c25100BqT.A06 = z21;
                                                        c25100BqT.A08 = z22;
                                                        c25100BqT.A09 = zA1X;
                                                        c25100BqT.A07 = z23;
                                                        c25100BqT.A02 = drsA007;
                                                        c25100BqT.A01 = drsA008;
                                                        c25100BqT.A03 = drsA009;
                                                        c25100BqT.A04 = drsA0010;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        ComponentTree componentTree9 = lithoView45.A00;
                                                        if (componentTree9 != null) {
                                                            componentTree9.A0L(memuSettingFragment.A1Z(c25100BqT, lithoView45.A0A, new C27357CtL(null, S2B.A01, C28261DSh.A00(memuSettingFragment, 29), null, 2132034421, 0, false, true, false)));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof C25718C6p) {
                                                        C27633Cz0 c27633Cz0 = ((C25718C6p) this).A01;
                                                        if (c27633Cz0 != null) {
                                                            c27633Cz0.A02();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (this instanceof C71) {
                                                        C71 c71 = (C71) this;
                                                        LithoView lithoView46 = ((AbstractC25831CFz) c71).A01;
                                                        if (lithoView46 == null || c71.getContext() == null) {
                                                            return;
                                                        }
                                                        C46119Lqo c46119Lqo = (C46119Lqo) ((C23138Axp) c71.A02.getValue()).A06.getValue();
                                                        FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c71.A01);
                                                        MigColorScheme migColorSchemeA0k33 = AbstractC22354AkF.A0k(c71);
                                                        String str6 = c46119Lqo.A05;
                                                        D5V d5v = (D5V) c46119Lqo.A00;
                                                        String str7 = c46119Lqo.A03;
                                                        String str8 = c46119Lqo.A06;
                                                        List list8 = (List) c46119Lqo.A01;
                                                        Set set = (Set) c46119Lqo.A02;
                                                        String str9 = c46119Lqo.A04;
                                                        C29962E3d c29962E3dA00 = C29962E3d.A00(c71, 20);
                                                        C29962E3d c29962E3dA002 = C29962E3d.A00(c71, 21);
                                                        C29962E3d c29962E3dA003 = C29962E3d.A00(c71, 22);
                                                        C29962E3d c29962E3dA004 = C29962E3d.A00(c71, 23);
                                                        AbstractC22361AkM.A0y(1, fbUserSessionA0C2, d5v, str7);
                                                        AbstractC22360AkL.A1Q(list8, set);
                                                        C24829Bm6 c24829Bm6 = new C24829Bm6();
                                                        c24829Bm6.A00 = fbUserSessionA0C2;
                                                        c24829Bm6.A01 = migColorSchemeA0k33;
                                                        c24829Bm6.A05 = str6;
                                                        c24829Bm6.A02 = d5v;
                                                        c24829Bm6.A03 = str7;
                                                        c24829Bm6.A06 = str8;
                                                        c24829Bm6.A07 = list8;
                                                        c24829Bm6.A08 = set;
                                                        c24829Bm6.A04 = str9;
                                                        c24829Bm6.A0B = c29962E3dA00;
                                                        c24829Bm6.A09 = c29962E3dA002;
                                                        c24829Bm6.A0C = c29962E3dA003;
                                                        c24829Bm6.A0A = c29962E3dA004;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        lithoView46.A10(AbstractC22352AkD.A0V(new C38508IOb(EnumC39955Ixc.A02, new C43765Kkn(c24829Bm6, 27)), AbstractC93754aD.A1b(JAC.class, AbstractC33121bL.A05("IMPLEMENTATION")), null));
                                                        return;
                                                    }
                                                    if (this instanceof C75) {
                                                        LithoView lithoView47 = this.A01;
                                                        if (lithoView47 == null || getContext() == null) {
                                                            return;
                                                        }
                                                        A1c();
                                                        C29038Dm0.A00(lithoView47, this, AbstractC22355AkG.A0E(this), 47);
                                                        C29038Dm0.A00(lithoView47, this, AbstractC22355AkG.A0E(this), 49);
                                                        AbstractC42681u7.A02(null, null, new C22434AlY(lithoView47, this, null, 1), AbstractC22355AkG.A0E(this), 3);
                                                        return;
                                                    }
                                                    if (this instanceof C6U) {
                                                        C6U c6u = (C6U) this;
                                                        C27605CyS c27605CyS18 = new C27605CyS();
                                                        c27605CyS18.A01 = 2132018292;
                                                        C27357CtL c27357CtLA008 = c27605CyS18.A00();
                                                        LithoView lithoView48 = c6u.A01;
                                                        if (lithoView48 == null) {
                                                            return;
                                                        }
                                                        C41681s6 c41681s6A0I7 = AbstractC22357AkI.A0I(c6u);
                                                        FbUserSession fbUserSession36 = c6u.A00;
                                                        if (fbUserSession36 != null) {
                                                            MigColorScheme migColorSchemeA0k34 = AbstractC22354AkF.A0k(c6u);
                                                            C113205Sr c113205Sr = c6u.A02;
                                                            if (c113205Sr != null) {
                                                                boolean z24 = !AbstractC22359AkK.A1b(c113205Sr.A05);
                                                                C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(c6u, 4);
                                                                C22615AoZ c22615AoZA0w3 = AbstractC22352AkD.A0w(c6u, 5);
                                                                C24457Bg6 c24457Bg6 = new C24457Bg6();
                                                                c24457Bg6.A00 = fbUserSession36;
                                                                c24457Bg6.A01 = migColorSchemeA0k34;
                                                                c24457Bg6.A04 = z24;
                                                                c24457Bg6.A02 = c22615AoZA0w2;
                                                                c24457Bg6.A03 = c22615AoZA0w3;
                                                                AbstractC22358AkJ.A1F(c24457Bg6, c41681s6A0I7, lithoView48, c6u, c27357CtLA008);
                                                                return;
                                                            }
                                                            str = "metaAiLookupSettingsRepository";
                                                        }
                                                    } else {
                                                        if (this instanceof C6E) {
                                                            C6E c6e = (C6E) this;
                                                            LithoView lithoView49 = ((AbstractC25831CFz) c6e).A01;
                                                            Context context27 = c6e.getContext();
                                                            if (lithoView49 == null || context27 == null) {
                                                                return;
                                                            }
                                                            C41681s6 c41681s6A0713 = A07(context27, c6e);
                                                            C27605CyS c27605CyS19 = new C27605CyS();
                                                            c27605CyS19.A01 = 2132030972;
                                                            C27357CtL c27357CtLA009 = c27605CyS19.A00();
                                                            FbUserSession fbUserSession37 = c6e.A00;
                                                            if (fbUserSession37 == null) {
                                                                C18N.A1A();
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            MigColorScheme migColorSchemeA0k35 = AbstractC22354AkF.A0k(c6e);
                                                            UBW ubw4 = c6e.A02;
                                                            C24750yX.A0G(ubw4, 3);
                                                            C24167BbQ c24167BbQ = new C24167BbQ();
                                                            c24167BbQ.A00 = fbUserSession37;
                                                            c24167BbQ.A02 = migColorSchemeA0k35;
                                                            c24167BbQ.A01 = ubw4;
                                                            A0B(c24167BbQ, c41681s6A0713, lithoView49, c6e, c27357CtLA009);
                                                            return;
                                                        }
                                                        if (this instanceof C68) {
                                                            C68 c68 = (C68) this;
                                                            LithoView lithoView50 = ((AbstractC25831CFz) c68).A01;
                                                            Context context28 = c68.getContext();
                                                            if (lithoView50 == null || context28 == null) {
                                                                return;
                                                            }
                                                            C33141bN c33141bN = c68.A01;
                                                            if (c33141bN == null) {
                                                                str = "migColorSchemeResolver";
                                                            } else {
                                                                MigColorScheme migColorSchemeA00 = c33141bN.A00();
                                                                C41681s6 c41681s6A0714 = A07(context28, c68);
                                                                C27605CyS c27605CyS20 = new C27605CyS();
                                                                c27605CyS20.A01 = 2132027039;
                                                                C27357CtL c27357CtLA0010 = c27605CyS20.A00();
                                                                FbUserSession fbUserSession38 = c68.A00;
                                                                if (fbUserSession38 != null) {
                                                                    C24098BaJ c24098BaJ = new C24098BaJ();
                                                                    c24098BaJ.A00 = fbUserSession38;
                                                                    c24098BaJ.A01 = migColorSchemeA00;
                                                                    A0B(c24098BaJ, c41681s6A0714, lithoView50, c68, c27357CtLA0010);
                                                                    return;
                                                                }
                                                            }
                                                        } else if (this instanceof C6S) {
                                                            C6S c6s = (C6S) this;
                                                            LithoView lithoView51 = ((AbstractC25831CFz) c6s).A01;
                                                            if (lithoView51 == null || (context2 = c6s.getContext()) == null) {
                                                                return;
                                                            }
                                                            C41681s6 c41681s6A0715 = A07(context2, c6s);
                                                            C0M4 c0m4 = c6s.A02;
                                                            if (c0m4 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            Integer numA00 = ((C33271bb) c0m4.get()).A00();
                                                            C0M4 c0m42 = c6s.A03;
                                                            if (c0m42 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            MigColorScheme migColorSchemeA002 = ((C33141bN) c0m42.get()).A00();
                                                            FbUserSession fbUserSession39 = c6s.A00;
                                                            if (fbUserSession39 != null) {
                                                                C26744Cir c26744Cir = c6s.A06;
                                                                String strA00 = AbstractC33281bc.A00(numA00);
                                                                C24750yX.A0G(c26744Cir, 3);
                                                                C24316Bdp c24316Bdp = new C24316Bdp();
                                                                c24316Bdp.A00 = fbUserSession39;
                                                                c24316Bdp.A02 = migColorSchemeA002;
                                                                c24316Bdp.A01 = c26744Cir;
                                                                c24316Bdp.A03 = strA00;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                C27357CtL c27357CtL12 = c6s.A05;
                                                                if (c27357CtL12 != null) {
                                                                    AbstractC22354AkF.A1I(c24316Bdp, c41681s6A0715, lithoView51, c6s, c27357CtL12);
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            if (!(this instanceof C6I) || (context = (c6i = (C6I) this).getContext()) == null) {
                                                                return;
                                                            }
                                                            C41681s6 c41681s6A0L7 = AbstractC22352AkD.A0L(context);
                                                            MigColorScheme migColorSchemeA0k36 = AbstractC22354AkF.A0k(c6i);
                                                            LithoView lithoView52 = ((AbstractC25831CFz) c6i).A01;
                                                            if (lithoView52 == null) {
                                                                return;
                                                            }
                                                            String strA0P13 = c41681s6A0L7.A0P(2132022807);
                                                            Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6A0L7);
                                                            String strA0P14 = c41681s6A0L7.A0P(2132022805);
                                                            String strA0P15 = c41681s6A0L7.A0P(2132022806);
                                                            ClickableSpan clickableSpan = c6i.A00;
                                                            if (clickableSpan == null) {
                                                                str = "privacyNoticeClickableSpan";
                                                            } else {
                                                                C0DK c0dk = new C0DK(resourcesA0E);
                                                                c0dk.A03(strA0P14);
                                                                SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dk, clickableSpan, "[[face-and-hand-effects-privacy-notice]]", strA0P15);
                                                                String strA0P16 = c41681s6A0L7.A0P(2132022808);
                                                                C40295J8q c40295J8q = c6i.A01;
                                                                if (c40295J8q == null) {
                                                                    str = "flmEffectConsentController";
                                                                } else {
                                                                    boolean zA1W = C18O.A1W(c40295J8q.A00.getValue(), TriState.YES);
                                                                    C27089Cog c27089Cog = c6i.A02;
                                                                    if (c27089Cog != null) {
                                                                        BTE bte = new BTE(c27089Cog, spannableStringA0D, strA0P13, strA0P16, zA1W);
                                                                        C24096BaH c24096BaH = new C24096BaH();
                                                                        c24096BaH.A01 = migColorSchemeA0k36;
                                                                        c24096BaH.A00 = bte;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        lithoView52.A10(c24096BaH);
                                                                        return;
                                                                    }
                                                                    str = "settingListener";
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            str = "titleBarParams";
                                        }
                                        str = "fbUserSession";
                                    }
                                    componentTree.A0L(c24134BatA1Z);
                                    return;
                                }
                                C6R c6r = (C6R) this;
                                LithoView lithoView53 = ((AbstractC25831CFz) c6r).A01;
                                if (lithoView53 == null || (context7 = c6r.getContext()) == null) {
                                    return;
                                }
                                C41681s6 c41681s6A0716 = A07(context7, c6r);
                                FbUserSession fbUserSession40 = c6r.A00;
                                if (fbUserSession40 != null) {
                                    MigColorScheme migColorSchemeA0k37 = AbstractC22354AkF.A0k(c6r);
                                    boolean z25 = c6r.A02;
                                    DRS drsA0011 = DRS.A00(c6r, MapboxConstants.ANIMATION_DURATION_SHORT);
                                    C24400BfB c24400BfB = new C24400BfB();
                                    c24400BfB.A00 = fbUserSession40;
                                    c24400BfB.A02 = migColorSchemeA0k37;
                                    c24400BfB.A03 = z25;
                                    c24400BfB.A01 = drsA0011;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C27357CtL c27357CtL13 = c6r.A01;
                                    if (c27357CtL13 != null) {
                                        AbstractC22354AkF.A1I(c24400BfB, c41681s6A0716, lithoView53, c6r, c27357CtL13);
                                        return;
                                    }
                                    str = "titleBarParams";
                                }
                                str = "fbUserSession";
                            }
                        }
                    }
                    C24750yX.A0O("titleBarParams");
                    throw C0RU.createAndThrow();
                }
                C25713C6k c25713C6k = (C25713C6k) this;
                C27605CyS c27605CyS21 = new C27605CyS();
                c27605CyS21.A01 = 2132025504;
                C27357CtL c27357CtLA0011 = c27605CyS21.A00();
                LithoView lithoView54 = c25713C6k.A02;
                if (lithoView54 == null) {
                    return;
                }
                Context context29 = c25713C6k.A00;
                if (context29 == null) {
                    str = "context";
                } else {
                    C41681s6 c41681s6A0L8 = AbstractC22352AkD.A0L(context29);
                    FbUserSession fbUserSession41 = c25713C6k.A01;
                    str = "fbUserSession";
                    if (fbUserSession41 != null) {
                        MigColorScheme migColorSchemeA0k38 = AbstractC22354AkF.A0k(c25713C6k);
                        C0M4 c0m43 = c25713C6k.A06.A00;
                        boolean z26 = ((C27141CpX) c0m43.get()).A00;
                        C27141CpX c27141CpX = (C27141CpX) c0m43.get();
                        if (c25713C6k.A01 != null) {
                            boolean zAc7 = C273418w.A0B(c27141CpX.A01).Ac7(C1DM.A3G, true);
                            UBW ubw5 = c25713C6k.A04;
                            if (ubw5 == null) {
                                str = "memoriesToggleListener";
                            } else {
                                UBW ubw6 = c25713C6k.A09;
                                UBW ubw7 = c25713C6k.A03;
                                if (ubw7 != null) {
                                    C24750yX.A0G(ubw6, 6);
                                    C24679Bjg c24679Bjg = new C24679Bjg();
                                    c24679Bjg.A00 = fbUserSession41;
                                    c24679Bjg.A04 = migColorSchemeA0k38;
                                    c24679Bjg.A06 = z26;
                                    c24679Bjg.A05 = zAc7;
                                    c24679Bjg.A03 = ubw5;
                                    c24679Bjg.A01 = ubw6;
                                    c24679Bjg.A02 = ubw7;
                                    AbstractC22358AkJ.A1F(c24679Bjg, c41681s6A0L8, lithoView54, c25713C6k, c27357CtLA0011);
                                    return;
                                }
                                str = "memoriesThreadLevelOptOutListener";
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        String str;
        if (this instanceof C25715C6m) {
            ((C27486Cvv) C273418w.A0D(((C25715C6m) this).A04)).A01 = null;
            return false;
        }
        if (this instanceof C25705C6c) {
            this.mFragmentManager.A0v();
            return true;
        }
        if (this instanceof C25719C6q) {
            C25719C6q c25719C6q = (C25719C6q) this;
            if (c25719C6q.A01 == null) {
                str = "shareContactPrivacyControlLogger";
            } else {
                if (c25719C6q.A00 != null) {
                    return false;
                }
                str = "fbUserSession";
            }
        } else {
            if (!(this instanceof C25723C6u)) {
                return false;
            }
            C25723C6u c25723C6u = (C25723C6u) this;
            InterfaceC875145m interfaceC875145m = c25723C6u.A01;
            str = "contentViewManager";
            if (interfaceC875145m != null) {
                if (!interfaceC875145m.Baj()) {
                    return false;
                }
                InterfaceC875145m interfaceC875145m2 = c25723C6u.A01;
                if (interfaceC875145m2 != null) {
                    interfaceC875145m2.Coh("marketing_messaging_opt_in_status_hub_fragment_content_tag");
                    return true;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

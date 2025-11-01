package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountrecovery.MessengerAccountRecoveryActivity;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.accountswitch.addaccount.AddAccountDialogFragment;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.messaging.accountswitch.fragment.OneClickAddAccountDialogFragment;
import com.facebook.messaging.accountswitch.fragment.SaveLoginInfoDialogFragment;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.user.model.User;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4O extends AbstractC25831CFz implements InterfaceC83863v3, CallerContextable {
    public static final CallerContext A14 = CallerContext.A06(F4O.class);
    public static final String __redex_internal_original_name = "SwitchAccountsFragment";
    public int A00;
    public int A01;
    public AuthIdentifyUserResult A02;
    public FbUserSession A03;
    public BlueServiceOperationFactory A04;
    public DialogC37896Hzm A05;
    public LithoView A06;
    public LithoView A07;
    public NOy A08;
    public C34332GIo A09;
    public C34368GKe A0A;
    public C34425GQr A0B;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public NCI A0K;
    public C30467EOr A0L;
    public Boolean A0M;
    public ExecutorService A0O;
    public final C273418w A0d = C273518x.A00(98432);
    public final C56Z A0r = (C56Z) C272118f.A01(98433);
    public final C273418w A0f = C273318u.A00(32884);
    public final C273418w A0b = C18N.A0L();
    public final C273418w A0Y = C273318u.A00(98361);
    public final C37981kX A0P = (C37981kX) C272118f.A01(16683);
    public final C34663GdH A0s = (C34663GdH) C272118f.A01(99495);
    public final C273418w A0V = AbstractC93734aB.A0W();
    public final C273418w A0R = C273318u.A00(132364);
    public final C273418w A0g = C273518x.A00(132367);
    public final C273418w A0Q = C273318u.A02(this, 114784);
    public final C273418w A0i = C273318u.A00(670);
    public final C273418w A0Z = C27791Ba.A01(this, 49309);
    public final C273418w A0e = C273318u.A00(101391);
    public final C273418w A0u = C273318u.A02(this, 16682);
    public final C273418w A0m = C273518x.A00(68228);
    public final C273418w A0n = C273318u.A00(101379);
    public final C273418w A0l = C273318u.A02(this, 98772);
    public final C273418w A0j = C273318u.A02(this, 99067);
    public final C273418w A0X = C273318u.A02(this, 49670);
    public final C273418w A0p = C27791Ba.A01(this, 49494);
    public final C273418w A0T = C273318u.A00(101383);
    public final C273418w A0U = C273518x.A00(101384);
    public final C273418w A0S = C273318u.A00(132363);
    public final C273418w A0o = C273318u.A00(101291);
    public final C273418w A0k = AbstractC22354AkF.A09();
    public final C273418w A0h = C273318u.A00(66038);
    public final C273418w A0W = C273518x.A00(16406);
    public final C273418w A0a = ECF.A0X();
    public List A0N = AnonymousClass001.A0t();
    public ArrayList A0C = AnonymousClass001.A0t();
    public ArrayList A0D = AnonymousClass001.A0t();
    public final List A13 = AnonymousClass001.A0t();
    public final InterfaceC09450Kv A12 = new EGR(this, 0);
    public final C2LH A10 = (C2LH) C272118f.A01(67321);
    public final Fu9 A0z = new Fu9(this);
    public final OZR A0q = new C49550NqR(this, 6);
    public final MMk A0w = new C46211LtP(this, 18);
    public final Fu7 A0x = new Fu7(this);
    public final C33703Fu8 A0y = new C33703Fu8(this);
    public final InterfaceC93344Yu A11 = new C34976GiU(this);
    public final C4GU A0t = new C35695Gyt(this, 0);
    public final C52082Sn A0v = new C52082Sn();
    public final C273418w A0c = C273518x.A00(99777);

    public static final C37931kS A01(F4O f4o) {
        return (C37931kS) C273418w.A0D(f4o.A0u);
    }

    private final void A02() {
        C1GB c25126Bqt;
        LithoView lithoView = this.A07;
        if (this.A0H || lithoView == null) {
            return;
        }
        C41681s6 c41681s6 = lithoView.A0A;
        C24750yX.A0F(c41681s6);
        if (this.A0E) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0a(56.0f);
            c26uA01.A2V();
            C29T c29t = C29T.A08;
            C29V c29v = C29V.A09;
            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            C41731sB c41731sB = c41681s6.A0E;
            C34332GIo c34332GIo = this.A09;
            if (c34332GIo == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c25126Bqt = AbstractC165607oQ.A0X(c26uA01, new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorSchemeA0k, null, c41731sB.A0C(((C469524r) C273418w.A0D(((C34009Fzz) C273418w.A0D(((C34414GQf) C273418w.A0D(c34332GIo.A03)).A03)).A01)).A03(C1BN.A02()) ? 2132029829 : 2132029807), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, true, false));
        } else {
            MigColorScheme migColorSchemeA0k2 = AbstractC22354AkF.A0k(this);
            EnumC34121dP enumC34121dP = EnumC34121dP.A02;
            GwU gwUA00 = GwU.A00(this, 0);
            C41731sB c41731sB2 = c41681s6.A0E;
            C34332GIo c34332GIo2 = this.A09;
            if (c34332GIo2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c25126Bqt = new C25126Bqt(null, migColorSchemeA0k2, EnumC93924aW.A02, enumC34121dP, gwUA00, null, c41731sB2.A0C(((C469524r) C273418w.A0D(((C34009Fzz) C273418w.A0D(((C34414GQf) C273418w.A0D(c34332GIo2.A03)).A03)).A01)).A03(C1BN.A02()) ? 2132029831 : 2132029823), null, 0, true, false, false, false);
        }
        lithoView.A10(c25126Bqt);
    }

    private final void A03() {
        C34368GKe c34368GKe = this.A0A;
        if (c34368GKe == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c34368GKe.A01("mswitchaccounts_max_reached_show");
        AbstractC272018e.A05(68401);
        Context context = getContext();
        if (context == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C23061AwO c23061AwO = new C23061AwO(context, AbstractC22354AkF.A0k(this));
        c23061AwO.A04();
        c23061AwO.A0M(2132029787);
        c23061AwO.A05(2132029786);
        c23061AwO.A0D(new GTO(2), 2132021598);
        c23061AwO.A03();
    }

    private final void A04(DialogInterfaceC37358Hog dialogInterfaceC37358Hog, GRP grp, String str) {
        Iterator it = this.A13.iterator();
        while (it.hasNext()) {
            if (str.equals(((FirstPartySsoSessionInfo) it.next()).A08)) {
                ((C125865w9) C273418w.A0D(this.A0Z)).A02(grp);
                return;
            }
        }
        dialogInterfaceC37358Hog.show();
    }

    private final void A05(PasswordCredentials passwordCredentials) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("passwordCredentials", passwordCredentials);
        DialogC37896Hzm dialogC37896Hzm = this.A05;
        if (dialogC37896Hzm != null) {
            dialogC37896Hzm.dismiss();
        }
        if (this.A0H) {
            this.A05 = null;
        } else {
            Context context = getContext();
            if (context != null) {
                this.A05 = DialogC37896Hzm.A01(context, null, getString(2132029546), true, false);
            }
        }
        ((C2OL) C273418w.A0D(this.A0U)).A02(__redex_internal_original_name);
        C273418w.A0G(this.A0h);
        TraceLogger.broadcastEvent(10000008, 0, null);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        BlueServiceOperationFactory blueServiceOperationFactory = this.A04;
        if (blueServiceOperationFactory == null) {
            throw AnonymousClass001.A0O();
        }
        C1E6.A0E(new C30640EYz(fbUserSessionA0L, this, 0), ECG.A09(C1EO.A00(bundleA0G, fbUserSessionA0L, A14, blueServiceOperationFactory, AbstractC44809L6o.A00(17), -1599274449), true), this.A0O);
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(F4O f4o) {
        int size;
        ArrayList arrayList;
        String str;
        LithoView lithoView = f4o.A06;
        if (f4o.A0H || lithoView == null) {
            return;
        }
        C41681s6 c41681s6 = lithoView.A0A;
        boolean z = f4o.A0E;
        MigColorScheme migColorSchemeA1a = f4o.A1a();
        lithoView.setBackgroundColor(z ? migColorSchemeA1a.AlR() : migColorSchemeA1a.BHB());
        C34332GIo c34332GIo = f4o.A09;
        if (c34332GIo == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Context contextA00 = C41681s6.A00(c41681s6);
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(f4o);
        List listAX6 = ((InterfaceC36412HRm) C273418w.A0D(f4o.A0d)).AX6();
        C33703Fu8 c33703Fu8 = f4o.A0y;
        boolean z2 = f4o.A0E;
        boolean z3 = f4o.A0J;
        FbUserSession fbUserSession = f4o.A03;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C24750yX.A0G(c33703Fu8, 3);
        HashMap mapA04 = ((C34414GQf) C273418w.A0D(c34332GIo.A03)).A04(listAX6);
        ImmutableList.Builder builder = ImmutableList.builder();
        C34414GQf c34414GQf = (C34414GQf) C273418w.A0D(c34332GIo.A03);
        ArrayList arrayListA0v = AnonymousClass001.A0v(listAX6);
        C0VB.A02(arrayListA0v, new C22903Atb(mapA04, fbUserSession, 2));
        C34009Fzz c34009Fzz = (C34009Fzz) C273418w.A0D(c34414GQf.A03);
        if (!arrayListA0v.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((MessengerAccountInfo) next).A0F) {
                    arrayListA0t.add(next);
                } else {
                    arrayListA0t2.add(next);
                }
            }
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            for (Object obj : arrayListA0t2) {
                MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) obj;
                if (messengerAccountInfo.A0E || messengerAccountInfo.A0G || messengerAccountInfo.A0D || messengerAccountInfo.A0C) {
                    arrayList = arrayListA0t3;
                } else {
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                    if (fbUserSessionImpl.A04 || (str = messengerAccountInfo.A0A) == null || str.length() == 0 || !C24750yX.areEqual(fbUserSessionImpl.A00, str)) {
                        String str2 = messengerAccountInfo.A0A;
                        if (str2 != null && str2.length() != 0) {
                            C0M4 c0m4 = c34009Fzz.A00.A00;
                            if (c0m4.get() == null || !C24750yX.areEqual(((ViewerContext) c0m4.get()).mUserId, str2)) {
                            }
                        }
                        arrayList = arrayListA0t4;
                    }
                }
                arrayList.add(obj);
            }
            Iterator it2 = arrayListA0t3.iterator();
            while (it2.hasNext()) {
                builder.add((Object) C34332GIo.A00(contextA00, fbUserSession, c33703Fu8, c34332GIo, (MessengerAccountInfo) it2.next(), migColorSchemeA0k, mapA04, z2));
            }
            if (z3) {
                if (AbstractC33509Fqo.A00.A00(C18O.A0k((C4A5) C273418w.A0D(((C469524r) C273418w.A0D(((C34414GQf) C273418w.A0D(c34332GIo.A03)).A04)).A02), 72903062645309649L)) && C18N.A1X((C4A5) C273418w.A0D(((C469524r) C273418w.A0D(c34332GIo.A01)).A02), 72340112691695890L)) {
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    c1083656wA0c.A02(new C57A(null, Gv5.A03(c33703Fu8, 6), null, null, null, "android.widget.Button", 0, false, false));
                    c1083656wA0c.A05(migColorSchemeA0k);
                    c1083656wA0c.A03 = new C57C(EnumC34131dQ.A5n, EnumC45771zl.SIZE_32, EnumC45781zm.A0J, migColorSchemeA0k, "", 0);
                    C273418w.A0D(c34332GIo.A03);
                    c1083656wA0c.A08(C18N.A0t(contextA00, 2132029828));
                    C273418w.A0G(c34332GIo.A00);
                    if (C34831en.A00()) {
                        c1083656wA0c.A01();
                    }
                    AbstractC22358AkJ.A1N(c1083656wA0c, builder);
                }
            }
            C0M4 c0m42 = c34332GIo.A02.A00;
            c0m42.get();
            if (C34421dv.A00(fbUserSession) && !arrayListA0t.isEmpty()) {
                int i = D9Y.A00;
                LightColorScheme.A00();
                String strA00 = C18M.A00(794);
                C273418w.A0G(c34332GIo.A00);
                C29T c29t = C34831en.A00() ? C29T.A05 : C29T.A03;
                C29V c29v = C29V.A0B;
                EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                builder.add((Object) D9Y.A00(c29v, c29t, migColorSchemeA0k, strA00, enumC45451zD.A00(), i, enumC45451zD.A00(), -1L, false));
                Iterator it3 = arrayListA0t.iterator();
                while (it3.hasNext()) {
                    builder.add((Object) C34332GIo.A00(contextA00, fbUserSession, c33703Fu8, c34332GIo, (MessengerAccountInfo) it3.next(), migColorSchemeA0k, mapA04, z2));
                }
            }
            if (((C34421dv) c0m42.get()).A01()) {
                c0m42.get();
                if (!C34421dv.A00(fbUserSession)) {
                    if (!arrayListA0t3.isEmpty()) {
                        int i2 = D9Y.A00;
                        LightColorScheme.A00();
                        String strA0t = C18N.A0t(contextA00, 2132029791);
                        C273418w.A0G(c34332GIo.A00);
                        C29T c29t2 = C34831en.A00() ? C29T.A05 : C29T.A03;
                        C29V c29v2 = C29V.A0B;
                        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                        builder.add((Object) D9Y.A00(c29v2, c29t2, migColorSchemeA0k, strA0t, enumC45451zD2.A00(), i2, enumC45451zD2.A00(), -1L, false));
                    }
                    Iterator it4 = arrayListA0t4.iterator();
                    while (it4.hasNext()) {
                        builder.add((Object) C34332GIo.A00(contextA00, fbUserSession, c33703Fu8, c34332GIo, (MessengerAccountInfo) it4.next(), migColorSchemeA0k, mapA04, z2));
                    }
                }
            }
        }
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        c1083656wA0c2.A02(new C57A(null, new C35575Guc(0, c33703Fu8, z2), null, null, null, "android.widget.Button", 0, false, false));
        c1083656wA0c2.A05(migColorSchemeA0k);
        c1083656wA0c2.A03 = new C57C(EnumC34131dQ.A5n, EnumC45771zl.SIZE_32, EnumC45781zm.A0J, migColorSchemeA0k, "", 0);
        c1083656wA0c2.A08(C18N.A0t(contextA00, ((C469524r) C273418w.A0D(((C34414GQf) C273418w.A0D(c34332GIo.A03)).A04)).A03(fbUserSession) ? 2132029830 : 2132029795));
        C273418w.A0G(c34332GIo.A00);
        if (C34831en.A00()) {
            c1083656wA0c2.A01();
        }
        AbstractC22358AkJ.A1N(c1083656wA0c2, builder);
        if (listAX6.size() <= 1) {
            int i3 = D9Y.A00;
            int i4 = D9Y.A01;
            LightColorScheme.A00();
            builder.add((Object) D9Y.A02(migColorSchemeA0k, AbstractC165627oS.A14(contextA00, 5, 2132033820), i4, i3, AbstractC22353AkE.A00()));
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        C469524r c469524r = (C469524r) C273418w.A0D(f4o.A0m);
        FbUserSession fbUserSession2 = f4o.A03;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c469524r.A03(fbUserSession2)) {
            C4GG c4ggA0e = C18N.A0e(immutableListA01);
            int i5 = 0;
            while (c4ggA0e.hasNext()) {
                if (C24750yX.areEqual(c4ggA0e.next().getClass(), C1087458v.class)) {
                    i5++;
                }
            }
            f4o.A00 = i5;
            size = immutableListA01.size() - f4o.A00;
        } else {
            size = immutableListA01.size();
        }
        f4o.A01 = size;
        C32034Exu c32034Exu = new C32034Exu();
        C31791EtS c31791EtS = new C31791EtS(c32034Exu, c41681s6, 0, 0);
        c31791EtS.A03 = new String[]{"fbUserSession", "listEventsController", "listItems"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31791EtS.A02 = bitSetA1D;
        c31791EtS.A01 = c32034Exu;
        c31791EtS.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession3 = f4o.A03;
        if (fbUserSession3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c32034Exu.A00 = fbUserSession3;
        bitSetA1D.set(0);
        MigColorScheme migColorSchemeA1a2 = f4o.A1a();
        C32034Exu c32034Exu2 = c31791EtS.A01;
        c32034Exu2.A03 = migColorSchemeA1a2;
        c32034Exu2.A04 = immutableListA01;
        BitSet bitSet = c31791EtS.A02;
        bitSet.set(2);
        c32034Exu2.A02 = f4o.A0x;
        c32034Exu2.A01 = f4o.A0v;
        bitSet.set(1);
        AbstractC88894Cm.A05(bitSet, c31791EtS.A03, 3);
        c31791EtS.A0D();
        lithoView.A10(c31791EtS.A01);
    }

    public static final void A0C(F4O f4o) {
        if (AnonymousClass001.A0K().equals(f4o.A0M) && !C18P.A0Y().A2I) {
            Context contextRequireContext = f4o.requireContext();
            if (f4o.A0K == null) {
                throw AnonymousClass001.A0O();
            }
            NCI.A00(contextRequireContext, GUS.A00(contextRequireContext, 2)).show();
        } else if (((InterfaceC36412HRm) C273418w.A0D(f4o.A0d)).BRl()) {
            f4o.A03();
        } else {
            ArrayList arrayList = f4o.A0C;
            if (arrayList.isEmpty() || arrayList.size() != f4o.A0D.size()) {
                A0D(f4o);
            } else {
                PasswordCredentials passwordCredentials = new PasswordCredentials("", C0RG.A01, "");
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("passwordCredentials", passwordCredentials);
                bundleA0G.putString("case", "2");
                bundleA0G.putStringArrayList(AbstractC44809L6o.A00(142), f4o.A0D);
                bundleA0G.putStringArrayList("emails", f4o.A0C);
                ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
                Iterator itA14 = ECH.A14((InterfaceC36412HRm) C273418w.A0D(f4o.A0d));
                while (itA14.hasNext()) {
                    MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) itA14.next();
                    String str = messengerAccountInfo.A0A;
                    if (str != null && !messengerAccountInfo.A0D) {
                        arrayListA0t.add(str);
                    }
                }
                bundleA0G.putStringArrayList("uids", arrayListA0t);
                NOy nOy = f4o.A08;
                if (nOy == null) {
                    throw AnonymousClass001.A0O();
                }
                nOy.A05(bundleA0G, "action_auth_identify_user", 0);
            }
        }
        if (f4o.A03 != null) {
            Bundle bundle = f4o.mArguments;
            String string = "";
            if (bundle != null) {
                string = bundle.getString("entering_source", "");
                C24750yX.A0C(string);
            }
            if (string.equals(EEG.A0M.sourceName)) {
                C273418w.A0G(f4o.A0c);
                if (C124205t1.A00()) {
                    C272118f.A01(101295);
                    GRh.A00(FOU.A0N, CNR.SINGLE_CLICK, FOJ.ACCOUNT_SWITCHER, FOJ.MENU_MAIN_PAGE, null, FNY.A01, null, null, null, null, ECI.A0w());
                }
            }
        }
    }

    public static final void A0D(F4O f4o) {
        A01(f4o).A0A(true);
        if (f4o.isAdded()) {
            FbUserSession fbUserSessionA0L = C18P.A0L(f4o);
            NFx nFx = (NFx) C273418w.A0D(f4o.A0T);
            C24750yX.A0G(fbUserSessionA0L, 0);
            NFx.A00(fbUserSessionA0L, nFx, C0RG.A01, "", null);
            ((NM3) C273418w.A0D(f4o.A0R)).A04("switch_account_add_new");
            C0M4 c0m4 = f4o.A0g.A00;
            ((NMC) c0m4.get()).A06(true);
            ((NMC) c0m4.get()).A03("caa_login");
            if (f4o.A0G) {
                boolean z = AddAccountDialogFragment.A0H;
                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(f4o);
                AddAccountDialogFragment addAccountDialogFragment = new AddAccountDialogFragment();
                addAccountDialogFragment.A1a(migColorSchemeA0k);
                AddAccountDialogFragment.A0H = true;
                f4o.A0I(addAccountDialogFragment);
                return;
            }
            C1Ed c1EdA06 = C1CO.A06();
            if (f4o.getContext() != null) {
                Context contextRequireContext = f4o.requireContext();
                if (((C4MQ) C272118f.A01(131090)).AcD(C1DO.A0A, 18308852877774957L)) {
                    if ("android_maa_legacy_entrypoint_migration_deviceid".length() <= 0) {
                        throw AnonymousClass001.A0L("qeUniverse parameter can't be empty");
                    }
                    if ("messenger_migrate_switcher_add_account_flow".length() <= 0) {
                        throw AnonymousClass001.A0L("paramName parameter can't be empty");
                    }
                    C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("device_id", c30851Pw.A03());
                    graphQlQueryParamSetA0U.A06(AbstractC22351AkC.A00(83), "android_maa_legacy_entrypoint_migration_deviceid");
                    graphQlQueryParamSetA0U.A06("param_name", "messenger_migrate_switcher_add_account_flow");
                    graphQlQueryParamSetA0U.A04(AbstractC76793hO.A00(28), false);
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30738EbB.class, "FXGrowthLogExposureDeviceIdQEBoolParamMutation", null, null, "fbandroid", 1298917479, 0, 2271140578L, 2271140578L, false, true));
                    C65602y5 c65602y5A01 = C1O9.A01(contextRequireContext);
                    SettableFuture settableFutureA0f = C18N.A0f();
                    C65602y5.A01(c65602y5A01, new C30364EJw(settableFutureA0f, 1), new C34864Ggf(settableFutureA0f, 0), c99824lLA02, null);
                }
            }
            if (c1EdA06.Ac4(18308852877381735L)) {
                if (f4o.getContext() == null || f4o.getActivity() == null) {
                    return;
                }
                Intent intentA1C = AccountLoginActivity.A1C(f4o.requireContext(), "entry_point_switch_account_caa_login", null, false);
                intentA1C.putExtra(AbstractC36434HSp.A00(100), true);
                AbstractC10200Or.A06(f4o.getActivity(), intentA1C, 2210);
                return;
            }
            FragmentActivity activity = f4o.getActivity();
            C24750yX.A0F(activity);
            AbstractC10200Or.A06(f4o.getActivity(), AccountLoginActivity.A1A(activity, MGO.A06, "SWITCH_ADD_ACCOUNT", null, null, false), 1);
            Bundle bundle = f4o.mArguments;
            if (bundle != null) {
                bundle.remove("trigger_dialog_on_resume");
            }
        }
    }

    public static final void A0E(F4O f4o, MessengerAccountInfo messengerAccountInfo) {
        String str = messengerAccountInfo.A0A;
        if (str == null) {
            throw AnonymousClass001.A0P("User id can not be null");
        }
        if (str.equals(ECH.A0y(C18P.A0Y()))) {
            return;
        }
        GD1 gd1 = new GD1(AbstractC93744aC.A05(f4o));
        gd1.A00 = f4o.A1a().Ajy();
        gd1.A00(2132033819);
        GRP grp = new GRP(gd1);
        AbstractC272018e.A05(68401);
        Context context = f4o.getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwO = new C23061AwO(context, AbstractC22354AkF.A0k(f4o));
        FbUserSession fbUserSessionA0L = C18P.A0L(f4o);
        c23061AwO.A0K(true);
        c23061AwO.A0M(2132029802);
        c23061AwO.A0J(AbstractC22356AkH.A0q(f4o, messengerAccountInfo.A05, 2132029801));
        c23061AwO.A0D(new DialogInterfaceOnClickListenerC34448GTb(fbUserSessionA0L, messengerAccountInfo, f4o, str, 0), 2132029799);
        c23061AwO.A07(new GTO(0));
        f4o.A04(c23061AwO.A0L(), grp, str);
    }

    public static final void A0F(F4O f4o, MessengerAccountInfo messengerAccountInfo, boolean z) {
        C34425GQr c34425GQr = f4o.A0B;
        if (c34425GQr != null) {
            FbUserSession fbUserSession = f4o.A03;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            c34425GQr.A07(fbUserSession, messengerAccountInfo, AbstractC33010Fhl.A00(f4o.getActivity()), z);
        }
        if (f4o.A03 != null) {
            Bundle bundle = f4o.mArguments;
            String string = "";
            if (bundle != null) {
                string = bundle.getString("entering_source", "");
                C24750yX.A0C(string);
            }
            if (string.equals(EEG.A0M.sourceName)) {
                C273418w.A0G(f4o.A0c);
                if (C124205t1.A00()) {
                    C272118f.A01(101295);
                    GRh.A00(FOU.A0W, CNR.SINGLE_CLICK, FOJ.ACCOUNT_SWITCHER, FOJ.MENU_MAIN_PAGE, null, FNY.A01, null, null, null, null, ECI.A0w());
                }
            }
        }
    }

    public static final void A0G(F4O f4o, String str) {
        MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) C273418w.A0D(f4o.A0d)).AX5(str);
        if (messengerAccountInfoAX5 != null) {
            A0F(f4o, messengerAccountInfoAX5, false);
            Bundle bundle = f4o.mArguments;
            if (bundle != null) {
                bundle.remove("target_user_id");
            }
        }
    }

    public static final void A0H(F4O f4o, Function0 function0) {
        String strA0y = ECH.A0y(C18P.A0Y());
        if (strA0y == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) C273418w.A0D(f4o.A0d)).AX5(strA0y);
        if (messengerAccountInfoAX5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (!f4o.A10.A00.Ac4(18312310326058187L) || messengerAccountInfoAX5.A03 != MessengerAccountType.A03 || f4o.A0P.A01(strA0y) != null) {
            function0.invoke();
            return;
        }
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(f4o);
        SaveLoginInfoDialogFragment saveLoginInfoDialogFragment = new SaveLoginInfoDialogFragment();
        saveLoginInfoDialogFragment.A00 = function0;
        saveLoginInfoDialogFragment.A1a(migColorSchemeA0k);
        f4o.A0I(saveLoginInfoDialogFragment);
    }

    private final void A0I(BaseLoadingActionDialogFragment baseLoadingActionDialogFragment) {
        C34425GQr c34425GQr;
        if (!isAdded() || (c34425GQr = this.A0B) == null) {
            return;
        }
        c34425GQr.A08(baseLoadingActionDialogFragment);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A03 = AbstractC22359AkK.A0I(this);
        this.A0M = (Boolean) AbstractC272018e.A05(66275);
        this.A0K = (NCI) AbstractC272018e.A05(132401);
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0L = (C30467EOr) C1C7.A02(null, fbUserSession, 101388);
        this.A0A = (C34368GKe) AbstractC272018e.A05(101385);
        this.A04 = AbstractC22359AkK.A0J();
        this.A0O = ECI.A19();
        this.A09 = (C34332GIo) AbstractC272018e.A05(100694);
        this.A0I = false;
        String str = EEG.A0V.sourceName;
        Bundle bundle2 = this.mArguments;
        String string = "";
        if (bundle2 != null) {
            string = bundle2.getString("entering_source", "");
            C24750yX.A0C(string);
        }
        this.A0E = C24750yX.areEqual(str, string);
        FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(this);
        C30467EOr c30467EOr = this.A0L;
        if (c30467EOr == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        List listAX6 = ((InterfaceC36412HRm) C273418w.A0D(this.A0d)).AX6();
        Fu9 fu9 = this.A0z;
        List list = this.A13;
        List list2 = this.A0N;
        C24750yX.A0G(list, 3);
        C24750yX.A0G(list2, 4);
        c30467EOr.A05 = fu9;
        c30467EOr.A0A.addAll(list);
        c30467EOr.A09.addAll(list2);
        c30467EOr.A0J(listAX6);
        ((InterfaceC36412HRm) C273418w.A0D(this.A0d)).D0g(this.A11);
        C273418w.A0G(this.A0o);
        C34425GQr c34425GQrA00 = GEO.A00(requireContext(), getChildFragmentManager(), fbUserSessionA0I);
        this.A0B = c34425GQrA00;
        c34425GQrA00.A06(fbUserSessionA0I);
        if (bundle != null) {
            this.A0F = bundle.getBoolean("unseen_fetched", false);
        }
        FZU fzu = (FZU) C273418w.A0D(this.A0l);
        C24750yX.A0F(fzu);
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(fzu.A03)), this.A12, "com.facebook.orca.ACTION_notification_to_account_switch");
        fzu.A01 = c28301DrA0N;
        C24750yX.A0F(c28301DrA0N);
        c28301DrA0N.Cm1();
        C34425GQr c34425GQr = this.A0B;
        if (c34425GQr != null) {
            FbUserSession fbUserSession2 = this.A03;
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ((NM3) C273418w.A0D(c34425GQr.A05)).A02(fbUserSession2);
            C273418w.A0G(c34425GQr.A0U);
            if (C2AO.A03()) {
                NM3 nm3 = (NM3) C273418w.A0D(c34425GQr.A05);
                String strBGH = C273418w.A0B(c34425GQr.A0K).BGH(C30721Ph.A02);
                if (strBGH == null) {
                    strBGH = "";
                }
                AbstractC93744aC.A0O(nm3.A03).flowAnnotate(nm3.A00, AnonymousClass000.A00(229), AbstractC10760Rg.A0n("experiment=", "android_biim_me_settings_entry_point", strBGH, ':'));
            }
            ((NM3) C273418w.A0D(c34425GQr.A05)).A04("switch_account_view");
            MessagingPerformanceLogger.A0C(fbUserSession2, ECH.A0G(c34425GQr.A0N), "accountswitcher");
            synchronized (C273418w.A0D(c34425GQr.A0M)) {
            }
            ((AbstractC63092tJ) C273418w.A0D(c34425GQr.A0S)).A0F("account_switcher_drawn");
            ((C1WL) C273418w.A0D(c34425GQr.A0T)).A00(fbUserSession2, "account_switcher_drawn");
            ((AbstractC63092tJ) C273418w.A0D(c34425GQr.A0F)).A0G("account_switcher_drawn");
            NFx.A00(fbUserSession2, (NFx) C273418w.A0D(c34425GQr.A08), C0RG.A00, "", c34425GQr.A03());
            if (((C85323yF) C273418w.A0D(c34425GQr.A0X)).B2j() > 0) {
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator itA14 = ECH.A14((InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O));
                while (itA14.hasNext()) {
                    String str2 = ((MessengerAccountInfo) itA14.next()).A0A;
                    if (str2 != null) {
                        C28051Cd c28051Cd = C30721Ph.A02;
                        ECG.A1T(str2, linkedHashMapA10, C273418w.A0B(c34425GQr.A0K).Atr(AbstractC1083156q.A00(str2, !r1.A0D), 0));
                    }
                }
                C34130G8h c34130G8h = (C34130G8h) C273418w.A0D(c34425GQr.A0P);
                User userA0Y = C18P.A0Y();
                String str3 = userA0Y != null ? userA0Y.A17 : null;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34130G8h.A00), "profile_engagement");
                if (c62112rgA0A.isSampled()) {
                    ECI.A1I(c62112rgA0A, "impression");
                    if (str3 == null) {
                        str3 = "";
                    }
                    c62112rgA0A.A7f("profile_id", str3);
                    c62112rgA0A.A7f("profile_product_bucket", "messenger_profile_account_switcher");
                    c62112rgA0A.A7f("profile_subsurface", "switch_account_page");
                    c62112rgA0A.A6Z("event_metadata", linkedHashMapA10);
                    c62112rgA0A.Beo();
                }
            }
        }
        NOy nOy = new NOy(this, null, null, this.A0w, "auth_identify_user", AbstractC44809L6o.A00(492), null, false);
        NOy.A03(nOy);
        this.A08 = nOy;
        FragmentActivity activity = getActivity();
        ECH.A0p(this.A0W).submit(new O89(this));
        if (activity instanceof SwitchAccountActivity) {
            SwitchAccountActivity switchAccountActivity = (SwitchAccountActivity) activity;
            this.A0H = switchAccountActivity.A01;
            c34425GQrA00.A0f = switchAccountActivity;
        }
        c34425GQrA00.A0k = this.A0H;
        if (C18N.A1X((C4A5) C273418w.A0D(((C469524r) C273418w.A0D(this.A0m)).A02), 72340112691958035L)) {
            return;
        }
        ListenableFuture listenableFutureA00 = EDO.A00(ECH.A0p(this.A0a), fbUserSessionA0I, this, 0);
        C24750yX.A0C(listenableFutureA00);
        C1E6.A0E(EDM.A00(this, 4), listenableFutureA00, this.A0O);
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        A02();
        A06(this);
    }

    public final void A1e(MessengerAccountInfo messengerAccountInfo) {
        String str = messengerAccountInfo.A0A;
        if (str == null) {
            throw AnonymousClass001.A0P("User id can not be null");
        }
        GD1 gd1 = new GD1(AbstractC93744aC.A05(this));
        gd1.A00 = A1a().Ajy();
        gd1.A00(2132033821);
        GRP grp = new GRP(gd1);
        boolean zA1T = AnonymousClass001.A1T(this.A0P.A01(str));
        AbstractC272018e.A05(68401);
        Context context = getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwO = new C23061AwO(context, AbstractC22354AkF.A0k(this));
        c23061AwO.A04();
        c23061AwO.A0M(zA1T ? 2132029805 : 2132029820);
        c23061AwO.A05(zA1T ? 2132029804 : 2132029819);
        c23061AwO.A0D(new DialogInterfaceOnClickListenerC48740NQd(0, messengerAccountInfo, this, zA1T), zA1T ? 2132029803 : 2132029818);
        c23061AwO.A07(new GTO(1));
        A04(c23061AwO.A0L(), grp, str);
    }

    public final void A1f(List list) {
        C34425GQr c34425GQr = this.A0B;
        if (c34425GQr != null) {
            c34425GQr.A0i.addAll(list);
        }
        this.A0N = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = (LinkedFbUserFromIgSessionInfo) it.next();
            InterfaceC36412HRm interfaceC36412HRm = (InterfaceC36412HRm) C273418w.A0D(this.A0d);
            String str = linkedFbUserFromIgSessionInfo.A02;
            C24750yX.A0C(str);
            if (interfaceC36412HRm.AX5(str) == null && !((InterfaceC36412HRm) C273418w.A0D(this.A0d)).BRl()) {
                ((NPK) C273418w.A0D(this.A0S)).A0A(EnumC46611MHt.A0j);
                InterfaceC36412HRm interfaceC36412HRm2 = (InterfaceC36412HRm) C273418w.A0D(this.A0d);
                if (this.A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC36412HRm2.Ctb(AbstractC85433yQ.A00(linkedFbUserFromIgSessionInfo));
                C30467EOr c30467EOr = this.A0L;
                if (c30467EOr == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c30467EOr.A0J(((InterfaceC36412HRm) C273418w.A0D(this.A0d)).AX6());
            }
        }
    }

    public final void A1g(List list) {
        Bundle bundle;
        C24750yX.A0G(list, 0);
        List<FirstPartySsoSessionInfo> list2 = this.A13;
        list2.clear();
        list2.addAll(list);
        boolean z = false;
        for (FirstPartySsoSessionInfo firstPartySsoSessionInfo : list2) {
            InterfaceC36412HRm interfaceC36412HRm = (InterfaceC36412HRm) C273418w.A0D(this.A0d);
            String str = firstPartySsoSessionInfo.A08;
            C24750yX.A0B(str);
            if (interfaceC36412HRm.AX5(str) == null && !((InterfaceC36412HRm) C273418w.A0D(this.A0d)).BRl()) {
                InterfaceC36412HRm interfaceC36412HRm2 = (InterfaceC36412HRm) C273418w.A0D(this.A0d);
                if (this.A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC36412HRm2.Ctb(AbstractC85433yQ.A01(firstPartySsoSessionInfo));
                z = true;
            }
        }
        if (z) {
            C30467EOr c30467EOr = this.A0L;
            if (c30467EOr == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c30467EOr.A0J(((InterfaceC36412HRm) C273418w.A0D(this.A0d)).AX6());
        }
        if (list2.isEmpty() || (bundle = this.mArguments) == null || !"sso".equals(bundle.getString("trigger_dialog_on_resume"))) {
            return;
        }
        FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = (FirstPartySsoSessionInfo) list2.get(0);
        if (isAdded()) {
            User userA0Y = C18P.A0Y();
            String strA00 = firstPartySsoSessionInfo2 != null ? firstPartySsoSessionInfo2.A00(AbstractC93724aA.A00(287)) : null;
            C0M4 c0m4 = this.A0m.A00;
            if (!((C469524r) c0m4.get()).A02() || userA0Y == null || AbstractC29281Ij.A09(strA00) || !C24750yX.areEqual(strA00, userA0Y.A17)) {
                if (firstPartySsoSessionInfo2 != null && userA0Y != null) {
                    String str2 = firstPartySsoSessionInfo2.A08;
                    String str3 = userA0Y.A17;
                    if (!C24750yX.areEqual(str2, str3)) {
                        if (((C469524r) c0m4.get()).A02() && strA00 != null && strA00.length() != 0 && !AbstractC29281Ij.A09(strA00) && !strA00.equals(str3)) {
                            A0G(this, strA00);
                            return;
                        }
                        if (((InterfaceC36412HRm) C273418w.A0D(this.A0d)).BRl()) {
                            InterfaceC36412HRm interfaceC36412HRm3 = (InterfaceC36412HRm) C273418w.A0D(this.A0d);
                            C24750yX.A0B(str2);
                            if (interfaceC36412HRm3.AX5(str2) == null) {
                                A03();
                                return;
                            }
                        }
                        C0M4 c0m42 = this.A0S.A00;
                        ((NPK) c0m42.get()).A0H(EnumC46611MHt.A3R, str2);
                        C37931kS c37931kSA01 = A01(this);
                        if (this.A03 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        boolean zA0D = c37931kSA01.A0D(str2);
                        if (zA0D) {
                            ((NPK) c0m42.get()).A09(EnumC46611MHt.A0T);
                        }
                        C34368GKe c34368GKe = this.A0A;
                        if (c34368GKe == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c34368GKe.A01("mswitchaccounts_sso_diode");
                        A0I(AbstractC47178Mdi.A00(firstPartySsoSessionInfo2, AbstractC22354AkF.A0k(this), null, this.A0H, zA0D));
                    }
                }
                Bundle bundle2 = this.mArguments;
                if (bundle2 != null) {
                    bundle2.remove("trigger_dialog_on_resume");
                }
            }
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_list";
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String strA00;
        String str;
        BaseLoadingActionDialogFragment baseLoadingActionDialogFragment;
        super.onActivityResult(i, i2, intent);
        A01(this).A0A(false);
        if (i == 1) {
            if (i2 == -1) {
                if (intent == null) {
                    throw AnonymousClass001.A0O();
                }
                if ("com.facebook.messaging.accountswitch.SWITH_OPERATION_COMPLETE".equals(intent.getAction())) {
                    C34425GQr c34425GQr = this.A0B;
                    if (c34425GQr != null) {
                        c34425GQr.A05(intent);
                        return;
                    }
                    return;
                }
                if (AnonymousClass001.A1W("com.facebook.messaging.accountswitch.SWITH_OPEN_AR", intent)) {
                    Intent intentA0E = C18N.A0E(getContext(), MessengerAccountRecoveryActivity.class);
                    intentA0E.putExtra(AbstractC44809L6o.A00(409), true);
                    AbstractC93754aD.A0c(this.A0k).A0D(intentA0E, this, 2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            if (i2 == -1 && intent != null) {
                String stringExtra = intent.getStringExtra(AbstractC44809L6o.A00(302));
                String stringExtra2 = intent.getStringExtra(AbstractC44809L6o.A00(299));
                if (AbstractC29281Ij.A0D(stringExtra, stringExtra2)) {
                    return;
                }
                A05(new PasswordCredentials(stringExtra, stringExtra2, C0RG.A01, "switcher_recovered_account"));
                return;
            }
        } else {
            if (intent != null && i == 3) {
                String stringExtra3 = intent.getStringExtra("account_switch_add_account_selection");
                if (stringExtra3 == null || !stringExtra3.equals("account_switch_add_account_selection_continue_click_extra_value")) {
                    A0D(this);
                    return;
                }
                AuthIdentifyUserResult authIdentifyUserResult = this.A02;
                if (authIdentifyUserResult == null || (str = authIdentifyUserResult.A00) == null) {
                    strA00 = "";
                } else {
                    A01(this);
                    strA00 = C37931kS.A00(str);
                }
                C24750yX.A0F(strA00);
                AuthIdentifyUserResult authIdentifyUserResult2 = this.A02;
                ArrayList<String> arrayList = this.A0C;
                ArrayList<String> arrayList2 = this.A0D;
                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
                C24750yX.A0G(arrayList, 1);
                C24750yX.A0G(arrayList2, 2);
                OneClickAddAccountDialogFragment oneClickAddAccountDialogFragment = new OneClickAddAccountDialogFragment();
                oneClickAddAccountDialogFragment.A1a(migColorSchemeA0k);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("auth_identify_user_result", authIdentifyUserResult2);
                bundleA0G.putStringArrayList(AbstractC44809L6o.A00(49), arrayList);
                bundleA0G.putStringArrayList("oauth_tokens", arrayList2);
                bundleA0G.putString("sl_user_name", "");
                bundleA0G.putString("sl_password", "");
                bundleA0G.putString(AbstractC44809L6o.A00(459), strA00);
                oneClickAddAccountDialogFragment.setArguments(bundleA0G);
                A0I(oneClickAddAccountDialogFragment);
                return;
            }
            if (i == 3) {
                return;
            }
        }
        C34425GQr c34425GQr2 = this.A0B;
        if (c34425GQr2 == null || (baseLoadingActionDialogFragment = c34425GQr2.A0d) == null) {
            return;
        }
        baseLoadingActionDialogFragment.onActivityResult(i, i2, intent);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C34425GQr c34425GQr;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (!(fragment instanceof BaseLoadingActionDialogFragment) || (c34425GQr = this.A0B) == null) {
            return;
        }
        BaseLoadingActionDialogFragment baseLoadingActionDialogFragment = (BaseLoadingActionDialogFragment) fragment;
        c34425GQr.A0d = baseLoadingActionDialogFragment;
        if (baseLoadingActionDialogFragment != null) {
            baseLoadingActionDialogFragment.A08 = c34425GQr;
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(227727005);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(getContext());
        AbstractC22355AkG.A15(customLinearLayout, -1);
        customLinearLayout.setOrientation(1);
        Context context = customLinearLayout.getContext();
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A07 = lithoView;
        ECI.A1C(lithoView, customLinearLayout);
        LithoView lithoView2 = new LithoView(context, (AttributeSet) null);
        this.A06 = lithoView2;
        customLinearLayout.addView(lithoView2, new LinearLayout.LayoutParams(-1, -1));
        C0DX.A08(-1741042478, iA02);
        return customLinearLayout;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-356372819);
        super.onDestroy();
        C34425GQr c34425GQr = this.A0B;
        if (c34425GQr != null) {
            ((InterfaceC36412HRm) C273418w.A0D(c34425GQr.A0O)).D0g(null);
        }
        C30467EOr c30467EOr = this.A0L;
        if (c30467EOr != null) {
            c30467EOr.A05 = null;
        }
        FZU fzu = (FZU) C273418w.A0D(this.A0l);
        if (fzu != null) {
            C4EB c4eb = fzu.A01;
            if (c4eb != null && c4eb.BaV()) {
                C4EB c4eb2 = fzu.A01;
                C24750yX.A0F(c4eb2);
                c4eb2.DGl();
            }
            fzu.A01 = null;
        }
        if (AbstractC93754aD.A0q(C273418w.A0B(this.A0b), AbstractC37941kT.A05).equals(AbstractC44809L6o.A00(559))) {
            A01(this).A03();
        }
        C0DX.A08(-300065157, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        MessengerAccountInfo messengerAccountInfoAX5;
        String str;
        String string;
        C37931kS c37931kSA01;
        EnumC46611MHt enumC46611MHt;
        int iA02 = C0DX.A02(-307821876);
        super.onResume();
        FragmentActivity activity = getActivity();
        FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(this);
        if (activity != null) {
            Intent intent = activity.getIntent();
            C0M4 c0m4 = this.A0f.A00;
            if (((C83923vA) c0m4.get()).A05(activity.getIntent())) {
                if (this.mArguments == null) {
                    setArguments(C18N.A0G());
                }
                Bundle bundle = this.mArguments;
                C83923vA c83923vA = (C83923vA) c0m4.get();
                String queryParameter = null;
                if (intent != null && intent.getData() != null && c83923vA.A05(intent)) {
                    queryParameter = intent.getData().getQueryParameter("uid");
                }
                String str2 = ((FbUserSessionImpl) fbUserSessionA0I).A00;
                if (bundle != null && queryParameter != null && queryParameter.length() != 0) {
                    if (!queryParameter.equals(str2)) {
                        List listAX6 = ((InterfaceC36412HRm) C273418w.A0D(this.A0d)).AX6();
                        if ((listAX6 instanceof Collection) && listAX6.isEmpty()) {
                            bundle.putString("trigger_dialog_on_resume", "add");
                        } else {
                            Iterator it = listAX6.iterator();
                            while (it.hasNext()) {
                                if (queryParameter.equals(((MessengerAccountInfo) it.next()).A0A)) {
                                    bundle.putString("target_user_id", queryParameter);
                                    break;
                                }
                            }
                            bundle.putString("trigger_dialog_on_resume", "add");
                        }
                    } else if (getActivity() != null) {
                        HT8 ht8 = new HT8(requireContext());
                        ht8.A0J(getString(2132029650));
                        ht8.A0G(null, getString(2132029486));
                        ht8.A03();
                    }
                    activity.getIntent().setData(null);
                }
            } else if (C83933vB.A01(intent)) {
                C24750yX.A0F(intent);
                A05(new PasswordCredentials(C83933vB.A00(intent), (intent == null || intent.getData() == null || intent.getData().getQueryParameter("n") == null) ? "" : intent.getData().getQueryParameter("n"), C0RG.A0P, "one_click_login_account_switch"));
                activity.getIntent().setData(null);
            }
        }
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || !"sso".equals(bundle2.getString("trigger_dialog_on_resume"))) {
            Bundle bundle3 = this.mArguments;
            String string2 = bundle3 != null ? bundle3.getString("trigger_switch_user_id") : null;
            Bundle bundle4 = this.mArguments;
            String string3 = bundle4 != null ? bundle4.getString("target_user_id") : null;
            Bundle bundle5 = this.mArguments;
            String string4 = bundle5 != null ? bundle5.getString("target_owner_id_dialog_param") : null;
            Bundle bundle6 = this.mArguments;
            MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = bundle6 == null ? null : (MessengerAccountSwitchUiInfo) bundle6.getParcelable("target_account_switch_ui_info");
            Bundle bundle7 = this.mArguments;
            if (bundle7 != null && "add".equals(bundle7.getString("trigger_dialog_on_resume"))) {
                A0C(this);
            } else if (string2 != null && string2.length() != 0) {
                FbUserSession fbUserSessionA0I2 = AbstractC22359AkK.A0I(this);
                A01(this).A07(EnumC46611MHt.A1H);
                Bundle bundle8 = this.mArguments;
                String string5 = bundle8 != null ? bundle8.getString("trigger_switch_user_id") : null;
                if (string5 != null && string5.length() != 0) {
                    MessengerAccountInfo messengerAccountInfoAX52 = ((InterfaceC36412HRm) C273418w.A0D(this.A0d)).AX5(string5);
                    if (messengerAccountInfoAX52 == null || messengerAccountInfoAX52.A05 == null) {
                        c37931kSA01 = A01(this);
                        enumC46611MHt = EnumC46611MHt.A1F;
                    } else {
                        c37931kSA01 = A01(this);
                        enumC46611MHt = EnumC46611MHt.A1G;
                    }
                    c37931kSA01.A07(enumC46611MHt);
                }
                Bundle bundle9 = this.mArguments;
                String string6 = "";
                if (bundle9 != null) {
                    string6 = bundle9.getString("browser_name", "");
                    C24750yX.A0C(string6);
                }
                if (string6.length() == 0) {
                    string = "";
                } else {
                    Bundle bundle10 = this.mArguments;
                    string = "";
                    if (bundle10 != null) {
                        string = bundle10.getString("browser_name", "");
                        C24750yX.A0C(string);
                    }
                }
                Bundle bundle11 = this.mArguments;
                String string7 = "";
                if (bundle11 != null) {
                    string7 = bundle11.getString("mb", "");
                    C24750yX.A0C(string7);
                }
                if (string7.length() != 0) {
                    if (string5 == null || string5.length() == 0) {
                        string7 = "";
                    } else {
                        A01(this).A09(string5);
                        A01(this).A07(EnumC46611MHt.A1L);
                    }
                }
                Context context = getContext();
                if (context != null) {
                    A01(this).A05(context, fbUserSessionA0I2, C0RG.A01, string, string7, true, true);
                }
                Bundle bundle12 = this.mArguments;
                if (bundle12 != null) {
                    bundle12.putString("trigger_switch_user_id", null);
                }
            } else if (messengerAccountSwitchUiInfo != null) {
                C34425GQr c34425GQr = this.A0B;
                if (c34425GQr != null) {
                    c34425GQr.A0A(messengerAccountSwitchUiInfo, AbstractC33010Fhl.A00(getActivity()));
                }
            } else if (string3 != null && string3.length() != 0) {
                A0G(this, string3);
            } else if (string4 != null && string4.length() != 0 && (messengerAccountInfoAX5 = ((InterfaceC36412HRm) C273418w.A0D(this.A0d)).AX5(string4)) != null && (str = messengerAccountInfoAX5.A05) != null) {
                AbstractC272018e.A05(68401);
                Context context2 = getContext();
                if (context2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C23061AwO c23061AwO = new C23061AwO(context2, AbstractC22354AkF.A0k(this));
                c23061AwO.A0K(true);
                AbstractC22354AkF.A12(requireContext(), c23061AwO, 2132029825);
                c23061AwO.A0J(C18O.A0f(requireContext(), str, 2132029824));
                c23061AwO.A0A(new GTO(3));
                c23061AwO.A03();
            }
        }
        ArrayList arrayListA0r = C18O.A0r(((InterfaceC36412HRm) C273418w.A0D(this.A0d)).AX6());
        Iterator itA14 = ECH.A14((InterfaceC36412HRm) C273418w.A0D(this.A0d));
        while (itA14.hasNext()) {
            arrayListA0r.add(((MessengerAccountInfo) itA14.next()).A0A);
        }
        if (this.A03 == null) {
            throw AnonymousClass001.A0O();
        }
        ((C45E) AbstractC93754aD.A0l(66317)).AFg(arrayListA0r);
        if (!this.A0F) {
            if (C18P.A1O()) {
                C5XH c5xh = (C5XH) C273418w.A0D(this.A0X);
                FbUserSession fbUserSession = this.A03;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c5xh.A00(fbUserSession);
            }
            C34663GdH c34663GdH = this.A0s;
            FbUserSession fbUserSession2 = this.A03;
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c34663GdH.A00(fbUserSession2);
            c34663GdH.A07 = false;
            this.A0F = true;
        }
        C0DX.A08(1438148739, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("unseen_fetched", this.A0F);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(431230069);
        super.onStart();
        C34425GQr c34425GQr = this.A0B;
        if (c34425GQr != null) {
            c34425GQr.A0C(this.A0t);
        }
        C0DX.A08(-1768300753, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-1275185971);
        super.onStop();
        this.A0s.A07 = true;
        C34425GQr c34425GQr = this.A0B;
        if (c34425GQr != null) {
            c34425GQr.A0B(this.A0t);
        }
        C0DX.A08(-828143034, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A02();
        A06(this);
    }
}

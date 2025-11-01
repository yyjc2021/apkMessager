package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.BaseBundle;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.facebook.bloks.messenger.activity.MSGBloksTransparentActivity;
import com.facebook.bloks.messenger.hosting.screenqueries.MSGBloksScreenQueryBottomSheetHostFragment;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.1bL */
/* loaded from: classes2.dex */
public abstract class AbstractC33121bL {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:311:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC50500OVr A00(HTZ htz, int i) {
        BTE bte;
        EnumC34121dP enumC34121dP;
        BT6 bt6;
        EnumC34141dR enumC34141dRA00;
        C44970LEv c44970LEv;
        String strA0G;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        if (i == 16542) {
            return AbstractC44978LFp.A04(null, htz);
        }
        if (i == 16690) {
            return AbstractC57447SnS.A00(htz);
        }
        if (i != 16700) {
            if (i == 16737) {
                return AbstractC40358JBb.A00(htz);
            }
            if (i != 16790) {
                throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i));
            }
            if (!(htz.A05 == 16790)) {
                throw AnonymousClass001.A0L(String.valueOf("Bottom sheet container config model must be of type bk.data.screen.containerconfig.bottomsheet.Msg"));
            }
            HTZ htzB0l = htz.B0l(38);
            if (htzB0l == null || htzB0l.A05 != 16797) {
                c44970LEv = null;
            } else {
                String string = htzB0l.getString(36);
                HTZ htzB0l2 = htzB0l.B0l(35);
                BR1 br1 = null;
                if (htzB0l2 != null && htzB0l2.A05 == 16798 && (strA0G = htzB0l2.A0G()) != null && (interfaceC44543KyPAnO = htzB0l2.AnO(35)) != null) {
                    br1 = new BR1(htzB0l2, interfaceC44543KyPAnO, strA0G);
                }
                c44970LEv = new C44970LEv(br1, string, false, htzB0l.getBoolean(38, false));
            }
            Object objA01 = HTZ.A01(htz, 35);
            Boolean bool = objA01 instanceof Boolean ? (Boolean) objA01 : null;
            Object objA012 = HTZ.A01(htz, 40);
            Integer num = objA012 instanceof Integer ? (Integer) objA012 : null;
            Object objA013 = HTZ.A01(htz, 42);
            Boolean bool2 = objA013 instanceof Boolean ? (Boolean) objA013 : null;
            Object objA014 = HTZ.A01(htz, 45);
            return new C44971LEw(c44970LEv, bool, bool2, objA014 instanceof Boolean ? (Boolean) objA014 : null, num);
        }
        HTZ htzB0l3 = htz.B0l(35);
        if (htzB0l3 != null) {
            String string2 = htzB0l3.getString(38);
            String string3 = htzB0l3.getString(42);
            boolean z = htzB0l3.getBoolean(36, false);
            HTZ htzB0l4 = htzB0l3.B0l(35);
            if (htzB0l4 == null) {
                bt6 = null;
            } else {
                String string4 = htzB0l4.getString(35);
                if (string4 != null) {
                    switch (string4.hashCode()) {
                        case 3357525:
                            if (string4.equals("more")) {
                                enumC34121dP = EnumC34121dP.A05;
                                break;
                            } else {
                                enumC34121dP = EnumC34121dP.A02;
                                break;
                            }
                        case 3387192:
                            if (string4.equals("none")) {
                                enumC34121dP = EnumC34121dP.A06;
                                break;
                            }
                            break;
                        case 94756344:
                            if (string4.equals("close")) {
                                enumC34121dP = EnumC34121dP.A03;
                                break;
                            }
                            break;
                    }
                    bt6 = new BT6(enumC34121dP, htzB0l4, htzB0l4.AnO(36), htzB0l4.getBoolean(44, false));
                }
            }
            List listAeZ = htzB0l3.AeZ(41);
            C24750yX.A0C(listAeZ);
            List<HTZ> listA0k = AbstractC12100Xa.A0k(listAeZ);
            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0k, 10));
            for (HTZ htz2 : listA0k) {
                C24750yX.A0G(htz2, 0);
                HTZ htzB0l5 = htz2.B0l(38);
                String string5 = htz2.getString(42);
                if (htzB0l5 == null) {
                    enumC34141dRA00 = null;
                } else {
                    if (string5 != null && string5.length() != 0) {
                        throw AnonymousClass001.A0P("Navbar button cannot have both a title and an icon. Set one of the other.");
                    }
                    String string6 = htzB0l5.getString(35);
                    enumC34141dRA00 = AbstractC22966Aud.A00(string6 != null ? string6 : "");
                }
                arrayList.add(new LFl(enumC34141dRA00, htz2, htz2.AnO(41), string5, htz2.getString(35), htz2.getInt(36, 0), htz2.getBoolean(40, true)));
            }
            bte = new BTE(bt6, string2, string3, arrayList, z);
        } else {
            bte = null;
        }
        String string7 = htz.getString(36);
        Integer numValueOf = string7 != null ? Integer.valueOf(MaD.A00(string7)) : null;
        HTZ htzB0l6 = htz.B0l(48);
        Boolean boolValueOf = htzB0l6 != null ? Boolean.valueOf(htzB0l6.getBoolean(36, false)) : null;
        HTZ htzB0l7 = htz.B0l(48);
        return new LFO(bte, null, boolValueOf, htzB0l7 != null ? Boolean.valueOf(htzB0l7.getBoolean(35, false)) : null, numValueOf, htz.getBoolean(49, false));
    }

    public static C1082356f A01() {
        return new C1082356f();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.3HM] */
    public static C25694C4p A02(final BSZ bsz) {
        Context context = (Context) bsz.A02;
        final FbUserSession fbUserSessionA08 = C1BN.A08(C273318u.A05(context, 65552));
        LifecycleOwner lifecycleOwner = (LifecycleOwner) bsz.A07;
        MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) bsz.A03;
        FbUserSession fbUserSession = (FbUserSession) bsz.A05;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) bsz.A00;
        C143526nJ c143526nJ = (C143526nJ) bsz.A01;
        InterfaceC875945w interfaceC875945w = (InterfaceC875945w) bsz.A04;
        InterfaceC90084Ig interfaceC90084Ig = (InterfaceC90084Ig) bsz.A06;
        ?? r5 = new Object() { // from class: X.3HM
        };
        BaseBundle baseBundle = (BaseBundle) bsz.A08;
        C18Q.A0J(1, context, lifecycleOwner, mailboxThreadSourceKey, fbUserSession);
        C18O.A1O(threadViewAiBotParamsMetadata, 5, c143526nJ);
        C24750yX.A0G(interfaceC875945w, 7);
        C24750yX.A0G(interfaceC90084Ig, 8);
        C25694C4p c25694C4p = new C25694C4p();
        ((AbstractC142366lK) c25694C4p).A00 = context;
        ((AbstractC142366lK) c25694C4p).A02 = lifecycleOwner;
        ((AbstractC142366lK) c25694C4p).A07 = mailboxThreadSourceKey;
        ((AbstractC142366lK) c25694C4p).A03 = fbUserSession;
        ((AbstractC142366lK) c25694C4p).A06 = c143526nJ;
        Integer num = C0RG.A0C;
        ((AbstractC142366lK) c25694C4p).A09 = AnonymousClass016.A00(num, new C22387Akn(c25694C4p, 49));
        ((AbstractC142366lK) c25694C4p).A04 = AbstractC29061Hl.A02(fbUserSession, 82700);
        ((AbstractC142366lK) c25694C4p).A0B = (baseBundle == null || !baseBundle.getBoolean(AbstractC22351AkC.A00(754))) && threadViewAiBotParamsMetadata.A0e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25694C4p.A00 = context;
        c25694C4p.A0F = mailboxThreadSourceKey;
        c25694C4p.A01 = fbUserSession;
        c25694C4p.A0C = threadViewAiBotParamsMetadata;
        c25694C4p.A0D = c143526nJ;
        c25694C4p.A0E = interfaceC875945w;
        c25694C4p.A0G = interfaceC90084Ig;
        c25694C4p.A09 = r5;
        c25694C4p.A08 = mailboxThreadSourceKey.A00;
        c25694C4p.A07 = C27791Ba.A00(context, 67679);
        c25694C4p.A02 = C273518x.A00(67762);
        c25694C4p.A03 = C273518x.A00(67782);
        c25694C4p.A04 = C273518x.A00(83136);
        c25694C4p.A0K = threadViewAiBotParamsMetadata.A0c;
        c25694C4p.A0H = C17700kr.A00;
        c25694C4p.A06 = C273518x.A00(16618);
        c25694C4p.A0I = AnonymousClass016.A00(num, new C22387Akn(c25694C4p, 48));
        c25694C4p.A05 = AbstractC29061Hl.A02(fbUserSession, 82906);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25694C4p;
    }

    public static ListenableFuture A03(final Context context, final String str, final Set set) {
        context.getPackageName();
        final C1082356f c1082356f = new C1082356f();
        AnonymousClass469 anonymousClass469ListeningDecorator = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
        C24750yX.A0C(anonymousClass469ListeningDecorator);
        ListenableFuture listenableFutureSubmit = anonymousClass469ListeningDecorator.submit(new Callable() { // from class: X.56i
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() throws JSONException {
                String str2;
                ArrayList arrayListA02;
                ArrayList arrayList = new ArrayList();
                L9J l9j = c1082356f;
                C1082556j c1082556j = new C1082556j();
                l9j.A00 = "4.0";
                c1082556j.A03 = l9j;
                synchronized (C1083356s.A00) {
                }
                C56t c56t = new C56t(c1082556j);
                for (C1082256e c1082256e : set) {
                    Map map = c1082256e.A01;
                    if (map != null && (str2 = (String) map.get("resolver_type")) != null) {
                        int iHashCode = str2.hashCode();
                        if (iHashCode != -786997656) {
                            if (iHashCode != -782042377) {
                                if (iHashCode == -385236069 && str2.equals("account_manager")) {
                                    arrayListA02 = AbstractC1083456u.A00(context, str, null, c1082256e, l9j);
                                    arrayList.addAll(arrayListA02);
                                }
                            } else if (str2.equals("content_provider")) {
                                arrayListA02 = AbstractC1083456u.A01(context, str, null, c1082256e, c56t);
                                arrayList.addAll(arrayListA02);
                            }
                        } else if (str2.equals(AbstractC22351AkC.A00(67))) {
                            arrayListA02 = AbstractC1083456u.A02(context, str, null, c1082256e, c56t);
                            arrayList.addAll(arrayListA02);
                        }
                    }
                    Log.e("DefaultFxUnifiedAccessLibraryImpl", "Invalid Resolve Type");
                }
                return arrayList;
            }
        });
        C24750yX.A0C(listenableFutureSubmit);
        return listenableFutureSubmit;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static AbstractC37438Hqe A04(final FragmentActivity fragmentActivity, KL1 kl1, String str, Function1 function1) {
        final AnonymousClass473 anonymousClass473A01;
        AbstractC37438Hqe c39425Iop;
        InterfaceC44164Ks8 interfaceC44164Ks8;
        InterfaceC30062E6z interfaceC30062E6z;
        InterfaceC44164Ks8 interfaceC44164Ks82;
        InterfaceC30062E6z kl3;
        InterfaceC44164Ks8 interfaceC44164Ks83;
        InterfaceC44164Ks8 interfaceC44164Ks84;
        switch (str.hashCode()) {
            case -2107026117:
                if (str.equals(AbstractC36434HSp.A00(234))) {
                    Integer numA02 = kl1.A02();
                    if (numA02 != C0RG.A02) {
                        throw A07(numA02, "People summary bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks85 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39576IrS();
                    interfaceC44164Ks84 = interfaceC44164Ks85;
                    interfaceC44164Ks83 = interfaceC44164Ks84;
                    kl3 = new KL0((C39661Isp) kl1, function1);
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -1762295835:
                if (str.equals(AbstractC36434HSp.A00(199))) {
                    Integer numA022 = kl1.A02();
                    if (numA022 != C0RG.A07) {
                        throw A07(numA022, "Task bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks86 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39635IsP();
                    C07260Aa.A04(function1, 1);
                    C39668Isw c39668Isw = (C39668Isw) kl1;
                    C24750yX.A0G(c39668Isw, 2);
                    C42771KKs c42771KKs = new C42771KKs();
                    c42771KKs.A01 = function1;
                    c42771KKs.A00 = c39668Isw;
                    interfaceC44164Ks82 = interfaceC44164Ks86;
                    interfaceC30062E6z = c42771KKs;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -1652659777:
                if (str.equals(AbstractC36434HSp.A00(179))) {
                    Integer numA023 = kl1.A02();
                    if (numA023 != C0RG.A00) {
                        throw A07(numA023, "Artifact bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    C24750yX.A0G(anonymousClass473A01, 1);
                    C38A c38a = new C38A();
                    c38a.A01 = anonymousClass473A01;
                    c38a.A00 = fragmentActivity;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39425Iop = new C39421Iol();
                    C07260Aa.A04(function1, 1);
                    C39670Isy c39670Isy = (C39670Isy) kl1;
                    C24750yX.A0G(c39670Isy, 2);
                    C42769KKq c42769KKq = new C42769KKq();
                    c42769KKq.A01 = function1;
                    c42769KKq.A00 = c39670Isy;
                    interfaceC44164Ks82 = c38a;
                    interfaceC30062E6z = c42769KKq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -1373753777:
                if (str.equals(AbstractC36434HSp.A00(222))) {
                    Integer numA024 = kl1.A02();
                    if (numA024 != C0RG.A03) {
                        throw A07(numA024, "Psi bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks87 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39636IsQ();
                    C07260Aa.A04(function1, 1);
                    C39669Isx c39669Isx = (C39669Isx) kl1;
                    C24750yX.A0G(c39669Isx, 2);
                    C42774KKv c42774KKv = new C42774KKv();
                    c42774KKv.A01 = function1;
                    c42774KKv.A00 = c39669Isx;
                    interfaceC44164Ks82 = interfaceC44164Ks87;
                    interfaceC30062E6z = c42774KKv;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -1319107088:
                if (str.equals(AbstractC36434HSp.A00(257))) {
                    Integer numA025 = kl1.A02();
                    if (numA025 != C0RG.A0N) {
                        throw A07(numA025, "Task bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks88 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39652Isg();
                    C07260Aa.A04(function1, 1);
                    C39663Isr c39663Isr = (C39663Isr) kl1;
                    C24750yX.A0G(c39663Isr, 2);
                    C42775KKw c42775KKw = new C42775KKw();
                    c42775KKw.A01 = function1;
                    c42775KKw.A00 = c39663Isr;
                    interfaceC44164Ks82 = interfaceC44164Ks88;
                    interfaceC30062E6z = c42775KKw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -1307066044:
                if (str.equals(AbstractC36434HSp.A00(177))) {
                    Integer numA026 = kl1.A02();
                    if (numA026 != C0RG.A06) {
                        throw A07(numA026, "AI Media fragment cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks89 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39649Isd();
                    C39660Iso c39660Iso = (C39660Iso) kl1;
                    C24750yX.A0G(c39660Iso, 2);
                    C42768KKp c42768KKp = new C42768KKp();
                    c42768KKp.A01 = function1;
                    c42768KKp.A00 = c39660Iso;
                    interfaceC44164Ks82 = interfaceC44164Ks89;
                    interfaceC30062E6z = c42768KKp;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -875682528:
                if (str.equals(AbstractC36434HSp.A00(76))) {
                    Integer numA027 = kl1.A02();
                    if (numA027 != C0RG.A04) {
                        throw A07(numA027, "Install bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks810 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39642IsW();
                    C07260Aa.A04(function1, 1);
                    C39665Ist c39665Ist = (C39665Ist) kl1;
                    C24750yX.A0G(c39665Ist, 2);
                    C42770KKr c42770KKr = new C42770KKr();
                    c42770KKr.A01 = function1;
                    c42770KKr.A00 = c39665Ist;
                    interfaceC44164Ks82 = interfaceC44164Ks810;
                    interfaceC30062E6z = c42770KKr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -677857216:
                if (str.equals(AbstractC36434HSp.A00(176))) {
                    Integer numA028 = kl1.A02();
                    if (numA028 != C0RG.A0Y) {
                        throw A07(numA028, "AI Lookup bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks811 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39648Isc();
                    C39664Iss c39664Iss = (C39664Iss) kl1;
                    C24750yX.A0G(c39664Iss, 2);
                    C42767KKo c42767KKo = new C42767KKo();
                    c42767KKo.A01 = function1;
                    c42767KKo.A00 = c39664Iss;
                    interfaceC44164Ks82 = interfaceC44164Ks811;
                    interfaceC30062E6z = c42767KKo;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -595036756:
                if (str.equals(AbstractC36434HSp.A00(89))) {
                    Integer numA029 = kl1.A02();
                    if (numA029 != C0RG.A01) {
                        throw A07(numA029, "Task bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    C24750yX.A0G(anonymousClass473A01, 1);
                    C38B c38b = new C38B();
                    c38b.A01 = anonymousClass473A01;
                    c38b.A00 = fragmentActivity;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39425Iop = new C39423Ion();
                    interfaceC44164Ks8 = c38b;
                    C07260Aa.A04(function1, 1);
                    interfaceC44164Ks83 = interfaceC44164Ks8;
                    kl3 = new KL3((C39671Isz) kl1, function1);
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -138246698:
                if (str.equals(AbstractC36434HSp.A00(233))) {
                    Integer numA0210 = kl1.A02();
                    if (numA0210 != C0RG.A05) {
                        throw A07(numA0210, "Personalization bottom sheet cannot be created for incorrect feature ");
                    }
                    C39651Isf c39651Isf = new C39651Isf();
                    c39651Isf.setArguments(AbstractC41938Js5.A00(kl1, new KL4() { // from class: X.38C
                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = fragmentActivity;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    }, kl1.A01()));
                    return c39651Isf;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case -98278139:
                if (str.equals(AbstractC36434HSp.A00(81))) {
                    Integer numA0211 = kl1.A02();
                    if (numA0211 != C0RG.A15) {
                        throw A07(numA0211, "Task bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks812 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39641IsV();
                    C07260Aa.A04(function1, 1);
                    C39662Isq c39662Isq = (C39662Isq) kl1;
                    C24750yX.A0G(c39662Isq, 2);
                    C42772KKt c42772KKt = new C42772KKt();
                    c42772KKt.A01 = function1;
                    c42772KKt.A00 = c39662Isq;
                    interfaceC44164Ks82 = interfaceC44164Ks812;
                    interfaceC30062E6z = c42772KKt;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 2402146:
                if (str.equals("NOOP")) {
                    throw new C25040zi("Noop createAsFragment can't return a fragment");
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 356456382:
                if (str.equals(AbstractC36434HSp.A00(187))) {
                    Integer numA0212 = kl1.A02();
                    if (numA0212 != C0RG.A1O) {
                        throw A07(numA0212, "Contextual task bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks813 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39575IrR();
                    interfaceC44164Ks84 = interfaceC44164Ks813;
                    interfaceC44164Ks83 = interfaceC44164Ks84;
                    kl3 = new KL0((C39661Isp) kl1, function1);
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 564223482:
                if (str.equals(AbstractC36434HSp.A00(200))) {
                    Integer numA0213 = kl1.A02();
                    if (numA0213 != C0RG.A0u) {
                        throw A07(numA0213, "Task bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    InterfaceC44164Ks8 interfaceC44164Ks814 = new KL4(fragmentActivity, anonymousClass473A01) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A01, 1);
                            this.A01 = anonymousClass473A01;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    c39425Iop = new C39650Ise();
                    C07260Aa.A04(function1, 1);
                    C39667Isv c39667Isv = (C39667Isv) kl1;
                    C24750yX.A0G(c39667Isv, 2);
                    C42773KKu c42773KKu = new C42773KKu();
                    c42773KKu.A01 = function1;
                    c42773KKu.A00 = c39667Isv;
                    interfaceC44164Ks82 = interfaceC44164Ks814;
                    interfaceC30062E6z = c42773KKu;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC44164Ks83 = interfaceC44164Ks82;
                    kl3 = interfaceC30062E6z;
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 1118276764:
                if (str.equals(AbstractC36434HSp.A00(242))) {
                    return Wk4.A00(fragmentActivity, kl1);
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 1410162646:
                if (str.equals(AbstractC36434HSp.A00(178))) {
                    Integer numA0214 = kl1.A02();
                    if (numA0214 != C0RG.A0j) {
                        throw A07(numA0214, "AI Planner bottom sheet cannot be created for incorrect feature ");
                    }
                    final AnonymousClass473 anonymousClass473A012 = kl1.A01();
                    KL4 kl4 = new KL4(fragmentActivity, anonymousClass473A012) { // from class: X.38D
                        public final FragmentActivity A00;
                        public final AnonymousClass473 A01;

                        {
                            C24750yX.A0G(anonymousClass473A012, 1);
                            this.A01 = anonymousClass473A012;
                            this.A00 = fragmentActivity;
                        }

                        @Override // p000X.KL4
                        public void A00() {
                            C0X0 c0x0BH4;
                            FragmentActivity fragmentActivity2 = this.A00;
                            if (fragmentActivity2 == null || (c0x0BH4 = fragmentActivity2.BH4()) == null) {
                                return;
                            }
                            c0x0BH4.A0v();
                        }
                    };
                    C39637IsR c39637IsR = new C39637IsR();
                    c39637IsR.setArguments(AbstractC41938Js5.A00(kl1, kl4, anonymousClass473A012));
                    return c39637IsR;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            case 1562092788:
                if (str.equals(AbstractC36434HSp.A00(38))) {
                    Integer numA0215 = kl1.A02();
                    if (numA0215 != C0RG.A01) {
                        throw A07(numA0215, "Task bottom sheet cannot be created for incorrect feature ");
                    }
                    anonymousClass473A01 = kl1.A01();
                    C24750yX.A0G(anonymousClass473A01, 1);
                    C38B c38b2 = new C38B();
                    c38b2.A01 = anonymousClass473A01;
                    c38b2.A00 = fragmentActivity;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39425Iop = new C39425Iop();
                    interfaceC44164Ks8 = c38b2;
                    C07260Aa.A04(function1, 1);
                    interfaceC44164Ks83 = interfaceC44164Ks8;
                    kl3 = new KL3((C39671Isz) kl1, function1);
                    c39425Iop.setArguments(AbstractC41938Js5.A00(kl3, interfaceC44164Ks83, anonymousClass473A01));
                    return c39425Iop;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            default:
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
        }
    }

    public static JAC A05(String str) {
        InterfaceC44544KyQ c72543Va;
        C41782JnS c41782JnS;
        String str2;
        boolean z;
        if (str.equals(AbstractC22351AkC.A00(324))) {
            c72543Va = new InterfaceC44544KyQ() { // from class: X.3Vb
                public final C273418w A00 = C273518x.A00(16710);

                @Override // p000X.InterfaceC44544KyQ
                public Drawable Akb(Context context, EnumC39812IvJ enumC39812IvJ) {
                    int iAbG;
                    int iAbE;
                    C2J0 c2j0;
                    int iOrdinal = enumC39812IvJ.ordinal();
                    if (iOrdinal != 0 && iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            c2j0 = C2J0.A0G;
                        } else {
                            if (iOrdinal != 3) {
                                throw C18N.A16();
                            }
                            c2j0 = C2J0.A0H;
                        }
                        FbUserSession fbUserSessionA02 = C1BN.A02();
                        C50202Iy c50202Iy = C50202Iy.A01;
                        C24750yX.A0C(c50202Iy);
                        C24750yX.A0G(fbUserSessionA02, 0);
                        return c50202Iy.A04(context, fbUserSessionA02, c2j0);
                    }
                    boolean z2 = enumC39812IvJ == EnumC39812IvJ.A03;
                    MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(context, null, 66205);
                    if (z2) {
                        iAbG = context.getColor(C01872._name_removed__res_0x7f1802aa);
                        iAbE = context.getColor(C01872._name_removed__res_0x7f1802ab);
                    } else {
                        iAbG = migColorScheme.AbG();
                        iAbE = migColorScheme.AbE();
                    }
                    ShapeDrawable shapeDrawable = new ShapeDrawable();
                    shapeDrawable.setShape(new OvalShape());
                    shapeDrawable.getPaint().setColor(iAbG);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setStroke(50, iAbE);
                    Drawable drawableMutate = ((C45761zk) C272118f.A01(16710)).A0A(EnumC34131dQ.A1c, 0).mutate();
                    C24750yX.A0C(drawableMutate);
                    drawableMutate.setColorFilter(new PorterDuffColorFilter(migColorScheme.BOc(), PorterDuff.Mode.SRC_IN));
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, gradientDrawable, drawableMutate});
                    layerDrawable.setLayerInset(0, 50, 50, 50, 50);
                    layerDrawable.setLayerInset(2, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                    return layerDrawable;
                }

                @Override // p000X.InterfaceC44544KyQ
                public int As7(EnumC40032Iyw enumC40032Iyw) {
                    C45761zk c45761zk;
                    EnumC34131dQ enumC34131dQ;
                    C24750yX.A0G(enumC40032Iyw, 0);
                    switch (enumC40032Iyw.ordinal()) {
                        case 1:
                            FbUserSession fbUserSessionA02 = C1BN.A02();
                            C24750yX.A0C(C50202Iy.A01);
                            C24750yX.A0G(fbUserSessionA02, 0);
                            return C2J1.A00(C2J0.A0B);
                        case 2:
                            return C01903.meta_ai_idle_ring;
                        case 3:
                            return C01892.fb_ic_gen_ai_star_outline_24;
                        case 4:
                            return C01892.fb_ic_gen_ai_star_filled_24;
                        case 5:
                            return C01892.fb_ic_arrow_up_circle_filled_24;
                        case 6:
                        case 26:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A6G;
                            break;
                        case 7:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A0C;
                            break;
                        case 8:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A5Q;
                            break;
                        case 9:
                        case 10:
                        case 113:
                            return C01892.fb_ic_cross_outline_24;
                        case 11:
                            return C01892.fb_ic_dots_3_horizontal_filled_24;
                        case 12:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A2o;
                            break;
                        case 13:
                            return C01892.fb_ic_arrow_right_filled_16;
                        case 14:
                            return C01892.fb_ic_arrow_left_filled_16;
                        case 15:
                            return C01892.fb_ic_arrow_left_outline_16;
                        case 16:
                            return C01892.fb_ic_undo_filled_20;
                        case 17:
                            return C01892.fb_ic_redo_filled_20;
                        case 18:
                            return C01892.fb_ic_messages_outline_24;
                        case 19:
                            return C01892.fb_ic_chevron_left_outline_24;
                        case 20:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A3y;
                            break;
                        case 21:
                            return C01892.fb_ic_app_meta_ai_outline_24;
                        case 22:
                        case 51:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A6d;
                            break;
                        case 23:
                            return C01892.messenger_icons_data_32;
                        case 24:
                        case 97:
                        case 157:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A5e;
                            break;
                        case 25:
                        case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A0l;
                            break;
                        case 27:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A4h;
                            break;
                        case 28:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A2i;
                            break;
                        case 29:
                            return C01903.fb_ic_chevron_right_24;
                        case 30:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                        case 44:
                        case 46:
                        case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        case 49:
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        case C0251MC.android_payment.__CONFIG__ /* 56 */:
                        case 59:
                        case 71:
                        case 73:
                        case 78:
                        case 79:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 86:
                        case 89:
                        case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 98:
                        case 99:
                        case 103:
                        case 105:
                        case 112:
                        case 116:
                        case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                        case 128:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 141:
                        case 143:
                        case 148:
                        case 149:
                        case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                        default:
                            throw AnonymousClass002.A05(enumC40032Iyw, "Icon not found for ", AnonymousClass001.A0k());
                        case 31:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A2q;
                            break;
                        case 32:
                            return C01892.fb_ic_gen_ai_pencil_outline_24;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        case 159:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A5V;
                            break;
                        case 34:
                        case 142:
                            return C01892.fb_ic_cross_circle_filled_24;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                            return C01892.fb_ic_gen_ai_send_filled_24;
                        case 36:
                            return C01914.memu_brand_assets_simplified_ring;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                            return C01892.messenger_icons_gen_ai_chat_32;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A3x;
                            break;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                            return C01892.meta_brand_design_system_icons_raster_circle_circle_outline_24;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                            return C01892.meta_brand_design_system_icons_raster_circle_outline_24;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                        case 62:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A0x;
                            break;
                        case 45:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1o;
                            break;
                        case 47:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A2H;
                            break;
                        case 52:
                            return C01892.fb_ic_bar_chart_star_outline_24;
                        case 53:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A0o;
                            break;
                        case 54:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A0q;
                            break;
                        case 55:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A57;
                            break;
                        case 57:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A55;
                            break;
                        case 58:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A50;
                            break;
                        case 60:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1V;
                            break;
                        case 61:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1U;
                            break;
                        case StringTreeSet.PAYLOAD_MASK /* 63 */:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A6v;
                            break;
                        case 64:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A4U;
                            break;
                        case 65:
                        case 136:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A42;
                            break;
                        case 66:
                            return C01892.fb_ic_hand_thumbs_up_outline_20;
                        case 67:
                            return C01892.fb_ic_hand_thumbs_down_outline_20;
                        case 68:
                            return C01892.fb_ic_hand_thumbs_up_filled_20;
                        case 69:
                            return C01892.fb_ic_hand_thumbs_down_filled_20;
                        case 70:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A5m;
                            break;
                        case 72:
                            return C01892.fb_ic_bulb_outline_24;
                        case 74:
                            return C01903.fb_ic_plus_24;
                        case 75:
                            return C01892.fb_ic_trash_filled_24;
                        case 76:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1w;
                            break;
                        case 77:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1r;
                            break;
                        case 80:
                            return C01892.fb_ic_audio_wave_outline_24;
                        case 85:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A5U;
                            break;
                        case 87:
                            return C01903.f3571xd37df67c;
                        case 88:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A4W;
                            break;
                        case 100:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A0P;
                            break;
                        case 101:
                            return C01903.video_camera_outline_24_svg;
                        case 102:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1u;
                            break;
                        case 106:
                            return C01903.f3570x70c81c43;
                        case 107:
                        case 155:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A4s;
                            break;
                        case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1Z;
                            break;
                        case 109:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A3X;
                            break;
                        case 110:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A5n;
                            break;
                        case 111:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A41;
                            break;
                        case 114:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1K;
                            break;
                        case 115:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A2M;
                            break;
                        case 117:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A3T;
                            break;
                        case 118:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A2p;
                            break;
                        case 119:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A6U;
                            break;
                        case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1Q;
                            break;
                        case 121:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A56;
                            break;
                        case 122:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A0I;
                            break;
                        case 123:
                        case 126:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A4R;
                            break;
                        case 124:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A3t;
                            break;
                        case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A7C;
                            break;
                        case 133:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A46;
                            break;
                        case 134:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A2n;
                            break;
                        case 135:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A3s;
                            break;
                        case 137:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A7i;
                            break;
                        case 138:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A1A;
                            break;
                        case 139:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A7L;
                            break;
                        case 140:
                            return C01892.fb_ic_gen_ai_profile_filled_24;
                        case 144:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A5p;
                            break;
                        case 145:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A7v;
                            break;
                        case 146:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A4Q;
                            break;
                        case 147:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A0H;
                            break;
                        case 151:
                            return C01892.fb_ic_gen_ai_memory_filled_24;
                        case 152:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A2y;
                            break;
                        case 153:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A6g;
                            break;
                        case 154:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A22;
                            break;
                        case 156:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A10;
                            break;
                        case 158:
                            c45761zk = (C45761zk) C273418w.A0D(this.A00);
                            enumC34131dQ = EnumC34131dQ.A7U;
                            break;
                    }
                    return c45761zk.A04(enumC34131dQ);
                }

                @Override // p000X.InterfaceC44544KyQ
                public int B8X(Integer num) {
                    C24750yX.A0G(num, 0);
                    return -1;
                }
            };
            c41782JnS = new C41782JnS("https://transparency.meta.com/policies/other-policies/meta-AI-disclosures", "https://www.facebook.com/legal/ai-terms", "https://www.facebook.com/privacy/genai/", "https://www.facebook.com/privacy/center", AbstractC22351AkC.A00(7), "https://www.facebook.com/privacy/genai", "https://www.facebook.com/help/messenger-app/1650578132174157?ref=ipl", "https://www.facebook.com/privacy/guide/genai", "https://www.facebook.com/privacy/dialog/ai-partners", "https://www.facebook.com/help/contact/6359191084165019", "https://www.facebook.com/privacy/guide/genai", "https://www.facebook.com/help/contact/6359191084165019", "https://www.facebook.com/legal/uk-ai-terms", "https://www.facebook.com/legal/eu-ai-terms", "https://www.facebook.com/legal/br-ai-terms");
            str2 = "Messenger";
            z = true;
        } else {
            if (!str.equals("NOOP")) {
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
            }
            c72543Va = new C72543Va();
            str2 = "";
            c41782JnS = new C41782JnS("", "", "", "", "", "", "", "", "", "", "", "", "", "", "");
            z = false;
        }
        JAC jac = new JAC();
        jac.A01 = c72543Va;
        jac.A00 = c41782JnS;
        jac.A02 = str2;
        jac.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jac;
    }

    /* JADX WARN: Finally extract failed */
    public static C201059gI A06(AnonymousClass473 anonymousClass473, InterfaceC22082AfI interfaceC22082AfI, Integer num) {
        C24750yX.A0G(anonymousClass473, 0);
        C201059gI c201059gI = new C201059gI();
        c201059gI.A00 = C273518x.A00(98362);
        AbstractC272018e.A0F((C4MP) C271918d.A00(779).get());
        try {
            C21308AGo c21308AGo = new C21308AGo();
            c21308AGo.A00 = interfaceC22082AfI;
            c21308AGo.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c201059gI.A01 = c21308AGo;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c201059gI;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static IllegalAccessError A07(Integer num, String str) {
        return new IllegalAccessError(AbstractC10760Rg.A0Z(str, JHV.A00(num)));
    }

    public static Integer A08(ThreadKey threadKey) {
        int i;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (threadKey.A15()) {
            i = 10438;
        } else {
            if (!threadKey.A1T()) {
                if (!threadKey.A13()) {
                    return null;
                }
                C272118f.A01(67762);
                if (!C24750yX.areEqual(String.valueOf(threadKey.A02), C34781ei.A0E(fbUserSessionA06))) {
                    return null;
                }
            }
            i = 11154;
        }
        return Integer.valueOf(i);
    }

    public static String A09() {
        C273418w.A0G(AbstractC48598NBo.A00);
        return C30851Pw.A01(C272118f.A01(114698));
    }

    public static String A0A() {
        C273418w.A0G(AbstractC48598NBo.A00);
        String strA02 = ((C59362mL) C272118f.A01(67732)).A02();
        return strA02 == null ? "" : strA02;
    }

    public static String A0B(Context context) {
        C273418w.A0G(AbstractC48598NBo.A00);
        return ((NjM) C18N.A0n(context, 131401)).A06();
    }

    public static List A0C(int i) {
        if (i == 0) {
            return null;
        }
        if (i == 1) {
            return (List) AbstractC84913x7.A00.getValue();
        }
        throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i));
    }

    public static C122715q4 A0D(Context context, C118825ig c118825ig, AnonymousClass473 anonymousClass473, String str, String str2, String str3, AbstractC63382tr abstractC63382tr, C4D0 c4d0, C1082256e c1082256e) {
        C24750yX.A0G(c4d0, 0);
        C18Q.A0W(context, c1082256e, str);
        C24750yX.A0G(abstractC63382tr, 7);
        C43317KdB c43317KdB = new C43317KdB(context, c118825ig, anonymousClass473, str, str2, str3, null, abstractC63382tr, c1082256e);
        return AbstractC42681u7.A01(C0RG.A00, C0AR.A00, c43317KdB, c4d0);
    }

    public static void A0E() {
        if (((Boolean) AbstractC53212Yw.A04.A00.get()).booleanValue()) {
            return;
        }
        C0M4 c0m4 = AbstractC53212Yw.A02.A00;
        InterfaceC90164Io interfaceC90164IoA00 = C53222Yx.A00((C53222Yx) c0m4.get());
        C1DO c1do = C1DO.A0A;
        if (((MobileConfigUnsafeContext) interfaceC90164IoA00).AcD(c1do, 36318990785657663L)) {
            return;
        }
        ((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) c0m4.get())).AcD(c1do, 2342162000000596811L);
    }

    @NeverInline
    public static void A0F(int i) {
        if (i != 13326 && i != 13336 && i != 16927) {
            throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i));
        }
    }

    public static void A0G(Context context, C48951Ndv c48951Ndv, HYA hya, int i, boolean z) {
        FragmentActivity fragmentActivity;
        EnumC36980HgU enumC36980HgU;
        int i2;
        InterfaceC875145m interfaceC875145m;
        C06I c06i;
        Intent intentA0E;
        View view;
        if (i != 16542) {
            if (i == 16700) {
                C24750yX.A0G(c48951Ndv, 1);
                if (z && AbstractC40365JBi.A00(hya)) {
                    Bundle bundleA0G = C18N.A0G();
                    c48951Ndv.A01(bundleA0G, false);
                    Integer num = C18O.A1Y(c48951Ndv.A04, true) ? C0RG.A0Y : C0RG.A0u;
                    InterfaceC875145m interfaceC875145m2 = (InterfaceC875145m) hya.A00.get(R.id._name_removed__res_0x7f0b0255);
                    if (interfaceC875145m2 != null) {
                        LFR lfr = new LFR();
                        lfr.setArguments(bundleA0G);
                        interfaceC875145m2.DA6(lfr, num, c48951Ndv.A07);
                        return;
                    }
                    return;
                }
                c06i = (C06I) C272118f.A01(3);
                intentA0E = C18N.A0E(context, MSGBloksActivity.class);
                intentA0E.putExtra("__nav_data_type", "screen_query");
                intentA0E.putExtra(AbstractC44809L6o.A00(131), C48951Ndv.A00(c48951Ndv, false));
                intentA0E.putExtra("target_fragment", 2);
                String str = c48951Ndv.A07;
                boolean zA1S = AnonymousClass001.A1S(C36822Hdq.A00(str));
                boolean zA1S2 = AnonymousClass001.A1S(C36822Hdq.A01.A01(str));
                if (C18O.A1Y(c48951Ndv.A04, false) || zA1S) {
                    intentA0E.putExtra("disable_enter_animation", true);
                }
                if (zA1S2) {
                    intentA0E.putExtra("disable_exit_animation", true);
                }
            } else {
                if (i != 16790) {
                    throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i));
                }
                C24750yX.A0G(c48951Ndv, 1);
                FragmentActivity fragmentActivity2 = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
                if (fragmentActivity2 == null) {
                    throw AnonymousClass001.A0L("Unable to launch Bloks bottom sheet fragment without FragmentActivity!");
                }
                if (z && AbstractC40365JBi.A00(hya)) {
                    BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragmentA00 = AbstractC40363JBg.A00(fragmentActivity2);
                    if (baseMigBottomSheetDialogFragmentA00 != null) {
                        List listA0B = baseMigBottomSheetDialogFragmentA00.getChildFragmentManager().A0U.A0B();
                        C24750yX.A0C(listA0B);
                        Fragment fragment = (Fragment) AbstractC12100Xa.A0X(listA0B);
                        if (fragment != null && (view = fragment.mView) != null) {
                            Rect rect = new Rect();
                            view.getGlobalVisibleRect(rect);
                            int i3 = rect.bottom - rect.top;
                            if (Integer.valueOf(i3) != null) {
                                c48951Ndv.A09.put("__infra__bottom_sheet_template_height", AbstractC10760Rg.A0D(i3, "px"));
                            }
                        }
                        Bundle bundleA0G2 = C18N.A0G();
                        c48951Ndv.A01(bundleA0G2, false);
                        C0A7 c0a7 = new C0A7(baseMigBottomSheetDialogFragmentA00.getChildFragmentManager());
                        if (C18O.A1Y(c48951Ndv.A04, true)) {
                            c0a7.A0F(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f01006d, R.anim._name_removed__res_0x7f010066, R.anim._name_removed__res_0x7f01006e);
                        }
                        C44969LEu c44969LEu = new C44969LEu();
                        c44969LEu.setArguments(bundleA0G2);
                        String str2 = c48951Ndv.A07;
                        c0a7.A0T(c44969LEu, str2, R.id._name_removed__res_0x7f0b0267);
                        c0a7.A0X(str2);
                        c0a7.A06();
                        return;
                    }
                    return;
                }
                int i4 = C18O.A08(context).heightPixels;
                InterfaceC50500OVr interfaceC50500OVr = c48951Ndv.A02;
                C24750yX.A0K(interfaceC50500OVr, "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.screenqueries.MSGBloksBottomSheetContainerConfig");
                Integer num2 = ((C44971LEw) interfaceC50500OVr).A04;
                c48951Ndv.A09.put("__infra__bottom_sheet_template_height", AbstractC10760Rg.A0D((i4 * (num2 != null ? num2.intValue() : 30)) / 100, "px"));
                if (AbstractC40365JBi.A00(hya)) {
                    Bundle bundleA0G3 = C18N.A0G();
                    c48951Ndv.A01(bundleA0G3, false);
                    MSGBloksScreenQueryBottomSheetHostFragment mSGBloksScreenQueryBottomSheetHostFragment = new MSGBloksScreenQueryBottomSheetHostFragment();
                    mSGBloksScreenQueryBottomSheetHostFragment.setArguments(bundleA0G3);
                    mSGBloksScreenQueryBottomSheetHostFragment.A0x(fragmentActivity2.BH4(), c48951Ndv.A07);
                    return;
                }
                c06i = (C06I) C272118f.A01(3);
                intentA0E = C18N.A0E(context, MSGBloksTransparentActivity.class);
                intentA0E.putExtra("__nav_data_type", "screen_query");
                intentA0E.putExtra(AbstractC44809L6o.A00(131), C48951Ndv.A00(c48951Ndv, false));
                intentA0E.putExtra("target_fragment", 4);
            }
            c06i.A06().A0B(context, intentA0E);
            return;
        }
        C1Ed c1Ed = AbstractC69233Ew.A00;
        C24750yX.A0G(c48951Ndv, 1);
        Activity activityA00 = LBN.A00(context);
        if (!(activityA00 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityA00) == null) {
            throw AnonymousClass001.A0P("Unable to launch CDS bottom sheet fragment without FragmentActivity");
        }
        InterfaceC50500OVr interfaceC50500OVr2 = c48951Ndv.A02;
        C24750yX.A0K(interfaceC50500OVr2, "null cannot be cast to non-null type com.meta.foa.cds.CdsOpenScreenConfig");
        LG4 lg4 = (LG4) interfaceC50500OVr2;
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A07 = lg4;
        String str3 = c48951Ndv.A07;
        c48198Mvn.A0A = str3;
        c48198Mvn.A00 = c48951Ndv.A00;
        if (AbstractC40365JBi.A00(hya) && (interfaceC875145m = (InterfaceC875145m) hya.A00.get(R.id._name_removed__res_0x7f0b0255)) != null) {
            c48198Mvn.A02 = interfaceC875145m;
        }
        C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
        Bundle bundleA0G4 = C18N.A0G();
        NH1 nh1A00 = lg4.A00();
        String str4 = c48951Ndv.A06;
        AbstractC48466N6g.A01(bundleA0G4, c49946O5f, nh1A00, str4, str3);
        MsgCdsBottomSheetFragment msgCdsBottomSheetFragmentA00 = AbstractC48466N6g.A00(bundleA0G4, EnumC46564MFr.A02);
        if (z) {
            Boolean bool = c48951Ndv.A04;
            if (bool == null || bool.booleanValue()) {
                enumC36980HgU = lg4.A00;
                if (enumC36980HgU == null) {
                    enumC36980HgU = EnumC36980HgU.A02;
                }
            } else {
                enumC36980HgU = EnumC36980HgU.A04;
            }
            Integer num3 = lg4.A0K;
            int iIntValue = num3 != null ? num3.intValue() : 32;
            Integer numA00 = lg4.A0J;
            if (numA00 == null) {
                numA00 = iIntValue != 0 ? AbstractC47455MiP.A00(iIntValue) : null;
            }
            HYD hyd = c48951Ndv.A03;
            C44944LDo c44944LDoA00 = NO5.A00(context);
            if (c44944LDoA00 == null) {
                throw AnonymousClass001.A0P(AbstractC44809L6o.A00(211));
            }
            InterfaceC50568OZd interfaceC50568OZdA01 = NP3.A01(context, c48951Ndv, NP3.A00(c44944LDoA00), hyd, c49946O5f, str3);
            C44935LDd c44935LDd = new C44935LDd(enumC36980HgU);
            C24750yX.A0G(C44945LDp.A05, 0);
            c44944LDoA00.A02(interfaceC50568OZdA01, new C44933LDb(C44943LDn.A02(numA00), c44935LDd));
            return;
        }
        if (lg4.A0G != EnumC44982LFw.A06) {
            Integer num4 = lg4.A0K;
            NP3.A06(msgCdsBottomSheetFragmentA00, fragmentActivity, c48951Ndv, c49946O5f.A04, c49946O5f, new LE7(null, lg4.A0J, num4 != null ? num4.intValue() : 32), str3);
            return;
        }
        Boolean bool2 = c48951Ndv.A04;
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : true;
        InterfaceC875145m interfaceC875145m3 = c49946O5f.A02;
        if (interfaceC875145m3 != null) {
            interfaceC875145m3.DA6(msgCdsBottomSheetFragmentA00, !zBooleanValue ? C0RG.A0u : C0RG.A0j, str3);
            AnonymousClass001.A09().post(new OFI(msgCdsBottomSheetFragmentA00, fragmentActivity, c48951Ndv, c49946O5f, lg4));
            return;
        }
        Bundle bundleA0G5 = C18N.A0G();
        N4M.A01(bundleA0G5, c49946O5f);
        bundleA0G5.putString("__nav_data_type", "screen_query");
        c48951Ndv.A01(bundleA0G5, false);
        Intent intentA0E2 = C18N.A0E(context, MSGBloksActivity.class);
        intentA0E2.putExtras(bundleA0G5);
        NH1 nh1A002 = lg4.A00();
        C24750yX.A0G(str3, 1);
        Bundle bundleA0G6 = C18N.A0G();
        bundleA0G6.putBundle(AbstractC44809L6o.A00(423), nh1A002.A00());
        bundleA0G6.putBoolean(AbstractC44809L6o.A00(477), true);
        bundleA0G6.putBoolean(AnonymousClass000.A00(21), true);
        bundleA0G6.putString(AbstractC36434HSp.A00(126), str3);
        bundleA0G6.putString(AbstractC44809L6o.A00(445), AbstractC48468N6i.A01(nh1A002.A0K));
        bundleA0G6.putString(AbstractC44809L6o.A00(343), "Bloks");
        intentA0E2.putExtras(bundleA0G6);
        intentA0E2.putExtra("app_id", str4);
        Bundle bundleA0G7 = C18N.A0G();
        N4M.A01(bundleA0G7, c49946O5f);
        intentA0E2.putExtra(AbstractC44809L6o.A00(326), bundleA0G7);
        intentA0E2.putExtra("target_fragment", 1);
        if (!lg4.A0S) {
            i2 = lg4.A0P ? 268468224 : 67108864;
            C09a c09aA00 = C09a.A00();
            C24750yX.A0C(c09aA00);
            c09aA00.A05().A0B(context, intentA0E2);
            if (zBooleanValue && (context instanceof Activity)) {
                ((Activity) context).overridePendingTransition(0, 0);
                return;
            }
        }
        intentA0E2.addFlags(i2);
        C09a c09aA002 = C09a.A00();
        C24750yX.A0C(c09aA002);
        c09aA002.A05().A0B(context, intentA0E2);
        if (zBooleanValue) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0053, code lost:
    
        if (r4 != false) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0H(Context context, FQS fqs) throws IOException {
        FN1 fn1;
        Bitmap bitmap;
        C1BN.A0E(context);
        if (fqs instanceof C32151Ezu) {
            C32151Ezu c32151Ezu = (C32151Ezu) fqs;
            fn1 = FN1.A0T;
            if (context instanceof Activity) {
                C52W c52w = (C52W) C272118f.A01(131190);
                C24750yX.A0G(context, 0);
                ArrayList arrayListA00 = ((C46943MXk) C273418w.A0D(c52w.A0M)).A00(context, null, null);
                boolean zAHG = false;
                if (!arrayListA00.isEmpty() && (bitmap = (Bitmap) arrayListA00.get(0)) != null) {
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("temp_setting_screenshot.png", 0);
                        zAHG = ((InterfaceC44429KwX) C273418w.A0D(c52w.A0L)).AHG(bitmap, fileOutputStreamOpenFileOutput);
                        fileOutputStreamOpenFileOutput.close();
                        bitmap.recycle();
                    } catch (Exception unused) {
                    }
                }
                c32151Ezu.A01.CZX(103);
                return;
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("bug_screenshot_extra", "temp_setting_screenshot.png");
            bundleA0G.putParcelable("thread_key_extra", c32151Ezu.A00);
            c32151Ezu.A01.CZY(103, bundleA0G);
        } else {
            if (!fqs.equals(C32152Ezv.A00)) {
                throw C18N.A16();
            }
            fn1 = FN1.A0R;
            C52W c52w2 = (C52W) C272118f.A01(131190);
            N3P n3p = new N3P();
            n3p.A00(context);
            n3p.A01(fn1);
            n3p.A02(true);
            c52w2.A0C(new NE8(n3p));
        }
        C48703NLp c48703NLp = (C48703NLp) C272118f.A01(132456);
        c48703NLp.A03(fn1);
        C48703NLp.A01(c48703NLp, "bug_reporter_triggered", C48703NLp.A00(fn1));
    }

    public static void A0I(Context context, SettableFuture settableFuture) {
        C273418w c273418w = AbstractC48598NBo.A00;
        C24750yX.A0G(settableFuture, 1);
        C41599JkF c41599JkF = (C41599JkF) C273418w.A0D(c273418w);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        String strA01 = C30851Pw.A01(C272118f.A01(114698));
        String strA00 = ECE.A00(50);
        C06T c06tA02 = anonymousClass067.A02();
        C06T.A00(c06tA02, strA01, strA00);
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSet, "input");
        C84803wu c84803wu = new C84803wu(C32F.class, "CreateOneTimeChallengeNonceCreate", null, null, "fbandroid", -1051172106, 0, 1437277130L, 1437277130L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C99824lL c99824lL = new C99824lL(c84803wu);
        try {
            C24750yX.A0F(C65602y5.A01(C1O9.A01(context), new C63942v2(settableFuture, 6), new C44823L7f(settableFuture, 4), c99824lL, (ExecutorService) C273418w.A0D(c41599JkF.A01)));
        } catch (Exception e) {
            settableFuture.setException(e);
        }
    }

    public static void A0J(EnumC46562MFp enumC46562MFp, Long l, byte[] bArr, long j) {
        EnumC125695vq enumC125695vq;
        C24750yX.A0G(enumC46562MFp, 1);
        AbstractC69453Fu.A00.A00.get();
        if (j < -99 || j > 500000) {
            j = -97;
        }
        AbstractC69453Fu.A01.getValue();
        LCi lCi = (LCi) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 131306);
        int iOrdinal = enumC46562MFp.ordinal();
        if (iOrdinal == 0) {
            enumC125695vq = EnumC125695vq.CHAT_D;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            enumC125695vq = EnumC125695vq.DGW;
        }
        lCi.A03(enumC125695vq, l, bArr, j);
    }

    public static void A0K(C139376fn c139376fn, HeroPlayerSetting heroPlayerSetting) {
        EnumC115775cV enumC115775cV;
        int i;
        String strName;
        String strName2;
        C139426fs c139426fs = C139426fs.A07;
        C24750yX.A0G(heroPlayerSetting, 1);
        C02M.A05("VideoPrefetchMarkerLoggerFb4aImpl.start", -117074256);
        try {
            if (C139426fs.A08) {
                long jA01 = C273418w.A01(C139426fs.A01);
                C131986Jb c131986Jb = c139376fn.A0D;
                int iA00 = AbstractC157597aI.A00(c131986Jb.A0K, String.valueOf(c139376fn.A0K));
                C139446fu c139446fu = C139426fs.A06;
                String str = c139376fn.A0S;
                C24750yX.A0B(str);
                C02M.A05("VideoPrefetchFb4aMarkerStateHelper.enqueueMarkerStart", -576034879);
                try {
                    C139446fu.A02(c139446fu, new OFC(c139446fu, str, iA00, jA01));
                    C02M.A00(-1423051629);
                    C1BN.A0C();
                    C273418w.A0G(C139426fs.A03);
                    C139446fu.A02(c139446fu, new OEG(new C54518R9f(C139426fs.A00, c131986Jb, heroPlayerSetting), c139446fu, iA00));
                    ArrayMap arrayMap = new ArrayMap();
                    C131986Jb c131986Jb2 = c139376fn.A0D;
                    arrayMap.put("VIDEO_ID", c131986Jb2.A0K);
                    arrayMap.put("FORMAT_TYPE", c131986Jb2.A08.name());
                    int i2 = c139376fn.A01;
                    Integer numValueOf = Integer.valueOf(i2);
                    if (i2 != -1 && numValueOf != null) {
                        arrayMap.put("BIT_RATE", numValueOf);
                    }
                    int i3 = c139376fn.A03;
                    Integer numValueOf2 = Integer.valueOf(i3);
                    if (i3 != -1 && numValueOf2 != null) {
                        arrayMap.put("PREFETCH_SEGMENT", numValueOf2);
                    }
                    arrayMap.put("CONTENT_TYPE", c131986Jb2.A07.name());
                    arrayMap.put("IS_SPHERICAL", Boolean.valueOf(c131986Jb2.A0T));
                    arrayMap.put("IS_BROADCAST", Boolean.valueOf(c131986Jb2.A0Q));
                    long j = c139376fn.A06;
                    Long lValueOf = Long.valueOf(j);
                    if (j != -1 && lValueOf != null) {
                        arrayMap.put("PREFETCH_DURATION", lValueOf);
                    }
                    arrayMap.put("VIDEO_TOTAL_DURATION", Integer.valueOf(c139376fn.A05));
                    arrayMap.put("PREFETCH_ORIGIN", c131986Jb2.A0E);
                    arrayMap.put("PLAYER_ORIGIN", c131986Jb2.A0C);
                    arrayMap.put("PLAYER_SUB_ORIGIN", c131986Jb2.A0D);
                    arrayMap.put("CONTAINER_MODULE", c139376fn.A0G);
                    arrayMap.put("PREFETCH_TAG", str);
                    arrayMap.put("PREFETCHING_MODULE", c139376fn.A0R);
                    arrayMap.put("USE_HERO_MANAGER_BACKGROUND_THREAD", Boolean.valueOf(c139376fn.A0M));
                    arrayMap.put("IS_BACKGROUND_PREFETCH", Boolean.valueOf(c139376fn.A0U));
                    arrayMap.put("IS_SPONSORED", Boolean.valueOf(c131986Jb2.A0U));
                    arrayMap.put("IS_AD_BREAK", Boolean.valueOf(c131986Jb2.A0O));
                    String upperCase = c139376fn.A0C.toString().toUpperCase(Locale.ROOT);
                    C24750yX.A0C(upperCase);
                    arrayMap.put("QUEUE_BEHAVIOR", upperCase);
                    long jA012 = C115075bE.A04.A00().A01();
                    if (jA012 >= 0) {
                        EnumC115775cV enumC115775cV2 = EnumC115775cV.DEGRADED;
                        C115405bn c115405bn = heroPlayerSetting.qualityMapperBoundMsConfig;
                        Iterator it = AbstractC16250gj.A1H(C18O.A0y(enumC115775cV2, c115405bn.degradedValue), C18O.A0y(EnumC115775cV.POOR, c115405bn.poorValue), C18O.A0y(EnumC115775cV.MODERATE, c115405bn.moderateValue), C18O.A0y(EnumC115775cV.GOOD, c115405bn.goodValue)).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                enumC115775cV = EnumC115775cV.EXCELLENT;
                                break;
                            }
                            C03R c03r = (C03R) it.next();
                            if (jA012 < AnonymousClass001.A01(c03r.second)) {
                                enumC115775cV = (EnumC115775cV) c03r.first;
                                break;
                            }
                        }
                    } else {
                        enumC115775cV = EnumC115775cV.UNKNOWN;
                    }
                    EnumC57652i8 enumC57652i8A06 = ((FbDataConnectionManager) C272118f.A01(16831)).A06();
                    if (enumC115775cV != null && (strName2 = enumC115775cV.name()) != null) {
                        arrayMap.put("HERO_CONNECTION_QUALITY", strName2);
                    }
                    if (enumC57652i8A06 != null && (strName = enumC57652i8A06.name()) != null) {
                        arrayMap.put("FB_CONNECTION_QUALITY", strName);
                    }
                    arrayMap.put("VIDEO_POS", c139376fn.A0Q);
                    c139426fs.A01(arrayMap, c131986Jb.A0K, String.valueOf(c139376fn.A0K));
                    String str2 = c139376fn.A0D.A0K;
                    if (str2 != null) {
                        ConcurrentHashMap concurrentHashMap = ((TBF) C273418w.A0D(C139426fs.A04)).A00;
                        Long l = (Long) concurrentHashMap.get(str2);
                        if (l == null || jA01 <= l.longValue()) {
                            concurrentHashMap.put(str2, Long.valueOf(jA01));
                            if (concurrentHashMap.size() > 200) {
                                Set setKeySet = concurrentHashMap.keySet();
                                C24750yX.A0C(setKeySet);
                                concurrentHashMap.remove(AbstractC12100Xa.A0N(setKeySet));
                            }
                        }
                    }
                    i = -1699549565;
                } catch (Throwable th) {
                    C02M.A00(129352339);
                    throw th;
                }
            } else {
                i = 2031546005;
            }
            C02M.A00(i);
        } catch (Throwable th2) {
            C02M.A00(222058517);
            throw th2;
        }
    }

    public static void A0L(String str, String str2, String str3, String str4, Map map) {
        String strA00 = AbstractC36434HSp.A00(110);
        C62112rg c62112rgA0A = C18O.A0A(((C41599JkF) C273418w.A0D(AbstractC69353Fk.A00)).A00, "caa_login_client_events_fb_msgr");
        if (c62112rgA0A.isSampled()) {
            LO0 lo0 = new LO0();
            lo0.A07("event", str);
            lo0.A07(AbstractC36434HSp.A00(103), str2);
            lo0.A07(AbstractC36434HSp.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), strA00);
            lo0.A07(AbstractC36434HSp.A00(102), str3);
            lo0.A07(AbstractC93724aA.A00(1709), C41599JkF.A00());
            lo0.A09(AbstractC36434HSp.A00(20), map);
            lo0.A06(AbstractC44809L6o.A00(7), 0L);
            lo0.A07("exception_message", str4);
            lo0.A07(AbstractC44809L6o.A00(52), C18O.A0e());
            c62112rgA0A.A7h(lo0, "core");
            c62112rgA0A.A7h(new LO1(), "login_params");
            c62112rgA0A.Beo();
        }
    }

    public static boolean A0M() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A03(), 72342350369989274L);
    }

    public static boolean A0N() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A03(), 72342350370054811L);
    }

    public static boolean A0O() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A03(), 72342350370120348L);
    }

    public static boolean A0P() {
        C1BN.A0C();
        return C18N.A1X(C1CO.A08(), 36324071725618337L);
    }

    public static boolean A0Q(int i) {
        switch (i) {
            case 52:
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
            case 58:
            case 61:
            case 62:
            case 67:
            case 68:
            case 69:
            case 70:
            case 73:
            case 78:
            case 80:
            case 82:
            case 49856:
            case 49857:
            case 49869:
            case 49888:
            case 49892:
            case 49893:
            case 49894:
            case 49909:
            case 49914:
            case 50020:
            case 50031:
            case 50033:
            case 50074:
            case 50210:
            case 50213:
            case 50226:
            case 50272:
            case 50314:
            case 50343:
            case 50371:
            case 50402:
            case 50456:
            case 50503:
            case 50566:
            case 50609:
            case 50679:
            case 50705:
            case 50744:
            case 51104:
            case 51286:
            case 51302:
            case 52142:
            case 52168:
            case 52368:
            case 52495:
                return true;
            default:
                return false;
        }
    }

    public static boolean A0R(int i) {
        return i == 13326 || i == 13336 || i == 16927;
    }

    public static int[] A0S() {
        return new int[]{0, 1};
    }
}

package p000X;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.browser.iabcontext.IABIconConfig;
import com.facebook.browser.iabcontext.IABUIConfig;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.BrowserLiteActivity;
import com.facebook.browser.lite.BrowserLiteWebChromeClient;
import com.facebook.browser.lite.chrome.container.defaultchrome.DefaultBrowserLiteChrome;
import com.facebook.browser.lite.chrome.widgets.progressbar.BrowserLiteProgressBar;
import com.facebook.browser.lite.extensions.browserhistory.LinkHistorySignalsWriter;
import com.facebook.browser.lite.extensions.browserhistory.LinkHistoryUiDataWriter;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import com.facebook.browser.lite.views.BrowserLiteErrorScreen;
import com.facebook.browser.lite.views.BrowserLiteGestureDelegateView;
import com.facebook.browser.lite.views.BrowserLiteWrapperView;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.IABBwPayPalExtension;
import com.facebook.iabadscontext.IABPostClickPersonalizationDataExtension;
import com.facebook.iabadscontext.IabAdCreativeOptimizationConfigByType;
import com.facebook.iabadscontext.ShopsExtensionData;
import com.facebook.iabeventlogging.model.IABEmptyEvent;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABFirstPauseEvent;
import com.facebook.iabeventlogging.model.IABLandingPageStartedEvent;
import com.facebook.iabeventlogging.model.IABLaunchEvent;
import com.facebook.iabeventlogging.model.IABViewableEvent;
import com.facebook.iabeventlogging.model.IABWebviewEndEvent;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.secure.fileprovider.SecureFileProvider;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLK extends Fragment implements InterfaceC50561OYr, InterfaceC50550OYb {
    public static final String __redex_internal_original_name = "BrowserLiteFragment";
    public int A01;
    public int A03;
    public int A04;
    public int A05;
    public Context A07;
    public Intent A08;
    public Bundle A0A;
    public View A0B;
    public View A0C;
    public View A0D;
    public FrameLayout A0E;
    public TextView A0F;
    public C47899Mq9 A0G;
    public MTL A0H;
    public MTL A0I;
    public MTM A0J;
    public C45180LUy A0K;
    public C48210Mvz A0L;
    public MW3 A0M;
    public NG3 A0N;
    public C48706NLt A0O;
    public C48125MuD A0P;
    public ORQ A0Q;
    public NOT A0R;
    public OZQ A0S;
    public MTN A0T;
    public C48088MtQ A0U;
    public C47031May A0V;
    public ViewOnTouchListenerC45174LUs A0W;
    public OZ4 A0X;
    public OZT A0Y;
    public MTQ A0Z;
    public C48335MzV A0a;
    public BrowserLiteErrorScreen A0b;
    public BrowserLiteErrorScreen A0c;
    public BrowserLiteWrapperView A0d;
    public C48159Mut A0e;
    public C48408N3o A0f;
    public String A0k;
    public String A0m;
    public String A0n;
    public ExecutorService A0s;
    public boolean A0t;
    public boolean A10;
    public boolean A14;
    public boolean A15;
    public long A17;
    public DefaultLifecycleObserver A18;
    public C47029Maw A19;
    public OXW A1A;
    public String A1B;
    public boolean A1F;
    public boolean A1I;
    public final AbstractC10740Re A1K;
    public final OY0 A1M;
    public final MOO A1O;
    public volatile String A1T;
    public final HashMap A1S = AnonymousClass001.A0w();
    public String A0j = __redex_internal_original_name;
    public final Set A1P = AnonymousClass001.A0x();
    public final Stack A1Q = new Stack();
    public Uri A09 = Uri.EMPTY;
    public int A02 = 0;
    public long A06 = -1;
    public String A0l = "about:blank";
    public boolean A1D = true;
    public boolean A0u = false;
    public boolean A0v = false;
    public boolean A1C = false;
    public boolean A16 = false;
    public int A00 = 0;
    public boolean A1E = false;
    public boolean A0w = true;
    public boolean A11 = false;
    public Long A0i = null;
    public boolean A12 = false;
    public boolean A13 = false;
    public boolean A1J = false;
    public final C48334MzU A1L = new C48334MzU();
    public final ViewOnTouchListenerC48825Nbc A1N = new ViewOnTouchListenerC48825Nbc();
    public ArrayList A0o = AnonymousClass001.A0t();
    public ArrayList A0q = AnonymousClass001.A0t();
    public ArrayList A0p = AnonymousClass001.A0t();
    public ArrayList A0r = AnonymousClass001.A0t();
    public boolean A0x = true;
    public boolean A0y = false;
    public ZonePolicy A0g = ZonePolicy.A03;
    public boolean A1H = true;
    public boolean A1G = false;
    public boolean A0z = false;
    public final C47655Mm0 A1R = new C47655Mm0(this);
    public Integer A0h = 0;

    public LLK() {
        C49103NgZ c49103NgZ = new C49103NgZ(19791876, 0);
        this.A1M = c49103NgZ;
        MOO moo = new MOO();
        moo.A00 = c49103NgZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A1O = moo;
        this.A1K = registerForActivityResult(new C0S3(), new C48852Nc9(this, 0));
        this.A17 = 0L;
        this.A0m = null;
    }

    private int A01() {
        LVK lvkBKL = BKL();
        if (lvkBKL != null) {
            O6F o6fA06 = lvkBKL.A06();
            int i = o6fA06.currentIndex;
            for (int i2 = i + 1; i2 < o6fA06.historyEntryList.size(); i2++) {
                String str = o6fA06.A00(i2).A03;
                if (str != null && NQ1.A04(AbstractC44812L6r.A0D(str))) {
                    return i2 - i;
                }
            }
        }
        return 0;
    }

    private int A02(int i) {
        LVK lvkBKL = BKL();
        int i2 = 0;
        if (lvkBKL == null) {
            return 0;
        }
        if (!lvkBKL.A0S()) {
            return i - 1;
        }
        O6F o6fA06 = lvkBKL.A06();
        int i3 = o6fA06.currentIndex;
        for (int i4 = i3 - 1; i4 > -1; i4--) {
            String str = o6fA06.A00(i4).A03;
            if (str != null && NQ1.A04(AbstractC44812L6r.A0D(str)) && (i2 = i2 + 1) == i) {
                return i4 - i3;
            }
        }
        return i - o6fA06.historyEntryList.size();
    }

    public static LVI A03(LVK lvk) {
        Object obj;
        if (lvk == null) {
            return null;
        }
        Object obj2 = null;
        LJC ljc = ((LVJ) lvk).A03;
        if (ljc != null && (obj = ljc.A00) != null) {
            obj2 = obj;
        }
        if (obj2 instanceof LVI) {
            return (LVI) obj2;
        }
        return null;
    }

    public static final C48125MuD A04(Intent intent) {
        C48710NLy.A01(NBY.A01, AbstractC10760Rg.A0V("Initializing new instance! hashCode ", intent.hashCode()));
        C48125MuD.A04 = intent.hashCode();
        C48125MuD c48125MuD = new C48125MuD();
        IabCommonTrait iabCommonTrait = (IabCommonTrait) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("EXTRA_IAB_CONTEXT", IabCommonTrait.class) : intent.getParcelableExtra("EXTRA_IAB_CONTEXT"));
        IABAdsContext iABAdsContext = (iabCommonTrait == null || !(iabCommonTrait instanceof IABAdsContext)) ? null : (IABAdsContext) iabCommonTrait;
        c48125MuD.A00 = iABAdsContext;
        c48125MuD.A01 = iABAdsContext != null ? iABAdsContext.A05 : null;
        c48125MuD.A03 = intent.getBooleanExtra("SHOULD_INCLUDE_IAB_SESSION_ID_IN_TEST_ARM_COOKIE", false);
        c48125MuD.A02 = AbstractC104534v3.A01();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48125MuD;
    }

    public static final MHL A05(String str) {
        Object next;
        C24750yX.A0G(str, 0);
        Iterator<E> it = MHL.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((MHL) next).value, str)) {
                break;
            }
        }
        MHL mhl = (MHL) next;
        if (mhl != null) {
            return mhl;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("No matching enum value found for '", str, '\''));
    }

    private LVK A06() {
        C46832MRx c46832MRx;
        String str;
        IABBwPayPalExtension iABBwPayPalExtension;
        Nh2 nh2;
        Bundle extras;
        C0CT.A01(1L, "BLF.createWebView", 367460536);
        this.A1G = false;
        MUl mUl = NKV.A02;
        if (mUl == null) {
            mUl = null;
        }
        Intent intent = getIntent();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        C47661Mm7 c47661Mm7A0P = A0P();
        OY0 oy0 = this.A1M;
        OZQ ozq = this.A0S;
        C48408N3o c48408N3o = this.A0f;
        C48706NLt c48706NLt = this.A0O;
        NG3 ng3 = this.A0N;
        AbstractC44812L6r.A1O(this);
        String strA0A = A0A(this);
        C24750yX.A0G(intent, 1);
        AbstractC22361AkM.A0z(5, oy0, c48408N3o, c48706NLt);
        AbstractC93744aC.A1L(ng3, 9, strA0A);
        MYK myk = new MYK();
        myk.A01 = intent;
        myk.A00 = fragmentActivityRequireActivity;
        myk.A05 = c47661Mm7A0P;
        myk.A06 = oy0;
        myk.A04 = ozq;
        myk.A07 = c48408N3o;
        myk.A03 = c48706NLt;
        myk.A02 = ng3;
        myk.A08 = strA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LVK lvkA00 = myk.A00();
        lvkA00.A0C = new C47656Mm1(this);
        C48834Nbl c48834Nbl = new C48834Nbl(this, lvkA00);
        LVJ lvj = (LVJ) lvkA00;
        M1G m1g = lvj.A02;
        if (m1g == null) {
            str = "webView";
        } else {
            m1g.setDownloadListener(c48834Nbl);
            Intent intent2 = this.A08;
            if (intent2 != null && (extras = intent2.getExtras()) != null) {
                this.A0t = extras.getBoolean("BrowserLiteIntent.EXTRA_SHOULD_REFRESH_ON_RESUME", false);
            }
            WebSettings webSettingsA04 = lvkA00.A04();
            NBY.A01.A05("initWebViewClient for WebView(%s)", lvkA00.A0H());
            MTN mtn = this.A0T;
            OZ4 oz4 = this.A0X;
            ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs = this.A0W;
            C45180LUy c45180LUy = this.A0K;
            NOT not = this.A0R;
            Context context = this.A07;
            Intent intent3 = this.A08;
            boolean z = this.A15;
            MOO moo = this.A1O;
            C47661Mm7 c47661Mm7A0P2 = A0P();
            LVI lvi = new LVI();
            lvi.A01 = -1L;
            lvi.A00 = 0;
            lvi.A0M = true;
            lvi.A04 = null;
            lvi.A0O = false;
            lvi.A0I = null;
            lvi.A0K = AnonymousClass001.A0w();
            lvi.A0A = new C49103NgZ(19791876, 0);
            lvi.A0H = null;
            lvi.A09 = c47661Mm7A0P2;
            lvi.A08 = mtn;
            lvi.A07 = not;
            lvi.A0B = viewOnTouchListenerC45174LUs;
            lvi.A06 = c45180LUy;
            lvi.A05 = this;
            lvi.A0D = this;
            lvi.A02 = context;
            lvi.A03 = intent3;
            lvi.A0N = z;
            lvi.A0E = moo;
            lvi.A0J = NNY.A00().A03(InterfaceC50582Oay.class);
            lvi.A0C = oz4;
            lvi.A0Q = intent3.getBooleanExtra("BrowserLiteIntent.EXTRA_IAB_NEW_URL_CHECK_ENABLED_FOR_SSL_ERROR", false);
            if (!this.A14) {
                this.A14 = true;
                Intent intent4 = this.A08;
                if (intent4 == null || !intent4.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_BUFFER_PIXEL_REQUESTS", false)) {
                    nh2 = null;
                } else {
                    IabCommonTrait iabCommonTraitA00 = AbstractC48728NNx.A00(this.A08);
                    IABAdsContext iABAdsContext = (iabCommonTraitA00 == null || !(iabCommonTraitA00 instanceof IABAdsContext)) ? null : (IABAdsContext) iabCommonTraitA00;
                    Context context2 = this.A07;
                    if (getIntent().getExtras() == null) {
                        new Bundle();
                    } else {
                        getIntent().getExtras();
                    }
                    C24750yX.A0G(context2, 0);
                    nh2 = new Nh2();
                    nh2.A00 = context2;
                    nh2.A01 = iABAdsContext;
                    nh2.A02 = AbstractC165607oQ.A0L();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                this.A0Y = nh2;
            }
            lvi.A0F = this.A0Y;
            Intent intent5 = lvi.A03;
            Bundle bundleExtra = intent5.getBundleExtra("BrowserLiteIntent.EXTRA_1PC_DISABLED_PIXEL_BLOOM_FILTER");
            if (bundleExtra != null) {
                int i = bundleExtra.getInt("BrowserLiteIntent.EXTRA_1PC_DISABLED_PIXEL_BLOOM_FILTER_NUM_HASHES");
                int i2 = bundleExtra.getInt("BrowserLiteIntent.EXTRA_1PC_DISABLED_PIXEL_BLOOM_FILTER_NUM_BITS");
                byte[] byteArray = bundleExtra.getByteArray("BrowserLiteIntent.EXTRA_1PC_DISABLED_PIXEL_BLOOM_FILTER_BITS");
                C24750yX.A0G(byteArray, 3);
                c46832MRx = new C46832MRx();
                c46832MRx.A01 = i;
                c46832MRx.A00 = i2;
                c46832MRx.A02 = byteArray;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c46832MRx = null;
            }
            boolean z2 = !intent5.getBooleanExtra("BrowserLiteIntent.EXTRA_ENABLE_BROWSER_PROPERTY_CLICK_ID", false) || intent5.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_EPD_OPT_OUT", false);
            MQ3 mq3 = new MQ3();
            mq3.A00 = c46832MRx;
            mq3.A01 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lvi.A0G = mq3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A0P();
            lvkA00.A0O(lvi);
            A0P();
            OZ4 oz42 = this.A0X;
            ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs2 = this.A0W;
            this.A08.getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_THEME");
            ContentResolver contentResolver = requireActivity().getContentResolver();
            C48408N3o c48408N3o2 = this.A0f;
            OZQ ozq2 = this.A0S;
            boolean booleanExtra = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_ENABLE_PROMPT_DIALOG_LOGGING", false);
            BrowserLiteWebChromeClient browserLiteWebChromeClient = new BrowserLiteWebChromeClient();
            browserLiteWebChromeClient.A00 = 0;
            browserLiteWebChromeClient.A0L = false;
            browserLiteWebChromeClient.A0K = false;
            browserLiteWebChromeClient.A0J = true;
            browserLiteWebChromeClient.A0G = lvkA00;
            browserLiteWebChromeClient.A0A = this;
            browserLiteWebChromeClient.A08 = (FrameLayout) requireView().findViewById(R.id._name_removed__res_0x7f0b08fb);
            browserLiteWebChromeClient.A0I = NNY.A00().A03(InterfaceC50581Oax.class);
            browserLiteWebChromeClient.A0E = oz42;
            browserLiteWebChromeClient.A0D = viewOnTouchListenerC45174LUs2;
            browserLiteWebChromeClient.A02 = contentResolver;
            browserLiteWebChromeClient.A0H = c48408N3o2;
            browserLiteWebChromeClient.A0B = ozq2;
            browserLiteWebChromeClient.A0K = booleanExtra;
            browserLiteWebChromeClient.A0F = moo;
            FragmentActivity activity = browserLiteWebChromeClient.A0A.getActivity();
            if (activity != null) {
                browserLiteWebChromeClient.A03 = activity.getIntent();
            }
            if (browserLiteWebChromeClient.A0A.A0P() != null) {
                browserLiteWebChromeClient.A0A.A0P();
                browserLiteWebChromeClient.A0A.A0P();
                if (!browserLiteWebChromeClient.A0K) {
                    browserLiteWebChromeClient.A0A.A0P();
                    browserLiteWebChromeClient.A0K = false;
                }
            }
            OZ4 oz43 = browserLiteWebChromeClient.A0E;
            if (oz43 != null) {
                oz43.BTl();
            } else {
                BrowserLiteProgressBar browserLiteProgressBar = (BrowserLiteProgressBar) browserLiteWebChromeClient.A0A.requireView().findViewById(R.id._name_removed__res_0x7f0b1226);
                browserLiteWebChromeClient.A0C = browserLiteProgressBar;
                if (browserLiteProgressBar == null) {
                    browserLiteWebChromeClient.A0C = (BrowserLiteProgressBar) ((ViewStub) browserLiteWebChromeClient.A0A.requireView().findViewById(R.id._name_removed__res_0x7f0b122b)).inflate();
                } else {
                    browserLiteProgressBar.setVisibility(0);
                }
                browserLiteWebChromeClient.A0C.setProgress(0);
                MOO moo2 = browserLiteWebChromeClient.A0F;
                List list = browserLiteWebChromeClient.A0I;
                if (list != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    C0CT.A01(1L, AbstractC44813L6s.A0g("onSetChromeProgressBar", sbA0k), 816672587);
                    OY0 oy02 = moo2.A00;
                    AbstractC48721NNh.A03(oy02, AbstractC44811L6q.A0o(sbA0k));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    AbstractC48721NNh.A00(oy02, AnonymousClass001.A0e("_end", AbstractC44811L6q.A0o(sbA0k)));
                    C0CT.A00(1L, 1323293114);
                }
            }
            if (this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_ENABLE_LOCATION_PERMISSION_DIALOG_AFTER_FULLY_EXPANDED", true)) {
                browserLiteWebChromeClient.A0J = false;
            }
            str = "webView";
            LJA lja = new LJA();
            lja.A00 = browserLiteWebChromeClient;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lvj.A01 = lja;
            M1G m1g2 = lvj.A02;
            if (m1g2 != null) {
                m1g2.setWebChromeClient(lja);
                lvkA00.A0E = browserLiteWebChromeClient;
                lvkA00.A0D = new C48157Mur(this, lvkA00, this.A17);
                ViewOnTouchListenerC48823Nba viewOnTouchListenerC48823Nba = new ViewOnTouchListenerC48823Nba();
                ViewOnTouchListenerC48825Nbc viewOnTouchListenerC48825Nbc = this.A1N;
                if (viewOnTouchListenerC48825Nbc != null) {
                    viewOnTouchListenerC48823Nba.A00.add(viewOnTouchListenerC48825Nbc);
                }
                C48408N3o c48408N3o3 = this.A0f;
                NOT not2 = this.A0R;
                ArrayList arrayList = this.A0p;
                ArrayList arrayList2 = this.A0q;
                ELS els = new ELS(this, 2);
                C24750yX.A0G(c48408N3o3, 1);
                AbstractC93764aE.A0k(2, not2, arrayList, arrayList2);
                ViewOnTouchListenerC48827Nbe viewOnTouchListenerC48827Nbe = new ViewOnTouchListenerC48827Nbe();
                viewOnTouchListenerC48827Nbe.A02 = c48408N3o3;
                viewOnTouchListenerC48827Nbe.A01 = not2;
                viewOnTouchListenerC48827Nbe.A03 = arrayList;
                viewOnTouchListenerC48827Nbe.A04 = arrayList2;
                viewOnTouchListenerC48827Nbe.A00 = els;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LinkedHashSet linkedHashSet = viewOnTouchListenerC48823Nba.A00;
                linkedHashSet.add(viewOnTouchListenerC48827Nbe);
                if (this.A08.getBooleanExtra("extra_enable_swipe_down_to_dismiss", false)) {
                    Runnable runnable = new Runnable() { // from class: X.O7F
                        public static final String __redex_internal_original_name = "BrowserLiteFragment$$ExternalSyntheticLambda3";

                        @Override // java.lang.Runnable
                        public final void run() {
                            LLK llk = this.A00;
                            llk.AGK(6, llk.A0l);
                        }
                    };
                    ViewOnTouchListenerC48822NbZ viewOnTouchListenerC48822NbZ = new ViewOnTouchListenerC48822NbZ();
                    viewOnTouchListenerC48822NbZ.A00 = runnable;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    linkedHashSet.add(viewOnTouchListenerC48822NbZ);
                }
                ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs3 = this.A0W;
                if (viewOnTouchListenerC45174LUs3 != null) {
                    linkedHashSet.add(viewOnTouchListenerC45174LUs3);
                }
                M1G m1g3 = lvj.A02;
                if (m1g3 != null) {
                    m1g3.setOnTouchListener(viewOnTouchListenerC48823Nba);
                    lvkA00.A0c = this.A13;
                    WebView.setWebContentsDebuggingEnabled(this.A1F);
                    if (this.A16) {
                        M1G m1g4 = lvj.A02;
                        if (m1g4 != null) {
                            m1g4.setBackgroundColor(0);
                        }
                    }
                    String host = Uri.parse(this.A0l).getHost();
                    if (A0P() != null) {
                        A0P();
                        A0P();
                    }
                    AbstractC44812L6r.A1O(this);
                    C48125MuD c48125MuD = this.A0P;
                    if (c48125MuD != null) {
                        if (c48125MuD.A01 != null) {
                            Context context3 = this.A07;
                            AbstractC44812L6r.A1O(this);
                            String strA0A2 = A0A(this);
                            C24750yX.A0G(context3, 0);
                            C24750yX.A0G(strA0A2, 1);
                            C48125MuD c48125MuD2 = C48125MuD.A05;
                            if (c48125MuD2 != null && (iABBwPayPalExtension = c48125MuD2.A01) != null) {
                                ArrayList arrayListA1D = AbstractC16250gj.A1D(NP8.A02(iABBwPayPalExtension.A02, strA0A2));
                                String str2 = iABBwPayPalExtension.A01;
                                if (str2 == null || str2.length() == 0) {
                                    Set setA13 = C18N.A13("meta_clipped_offer");
                                    Pattern pattern = AbstractC48728NNx.A01;
                                    NHI.A02(setA13);
                                } else {
                                    NGo nGo = new NGo();
                                    nGo.A05("meta_clipped_offer", str2);
                                    nGo.A04(".paypal.com");
                                    nGo.A01();
                                    nGo.A02();
                                    arrayListA1D.add(C24750yX.A03(nGo.A00));
                                }
                                AbstractC48728NNx.A03(context3, ECI.A15("https://paypal.com", arrayListA1D), true);
                            }
                        } else {
                            BSl bSl = new BSl(0L, null, 0, "");
                            String strA02 = NP8.A02("", "");
                            NGo nGo2 = new NGo();
                            nGo2.A05("meta_clipped_offer", "");
                            nGo2.A04(".paypal.com");
                            nGo2.A01();
                            nGo2.A02();
                            Set setA07 = AbstractC23750vr.A07(strA02, C24750yX.A03(nGo2.A00), NP8.A00(bSl), NP8.A00(new BSl(0L, "paypal-shopper-session-id", 0, "")));
                            Pattern pattern2 = AbstractC48728NNx.A01;
                            NHI.A02(setA07);
                        }
                    }
                    this.A0A.putString("Tracking.CLICK_ID", lvi.A07(host).A01);
                    ArrayList arrayList3 = this.A0q;
                    if (arrayList3 != null) {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        String strA0g = AbstractC44813L6s.A0g("newWebViewCreated", sbA0k2);
                        C0CT.A01(1L, strA0g, 537911426);
                        OY0 oy03 = moo.A00;
                        AbstractC48721NNh.A03(oy03, sbA0k2);
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC50583Oaz) it2.next()).newWebViewCreated(lvkA00);
                        }
                        AbstractC48721NNh.A02(oy03, strA0g, sbA0k2, 1L);
                    }
                    if (A0P() != null) {
                        A0P();
                        boolean z3 = myk.A09;
                        if (A08(this) != C0RG.A00) {
                            if (A0P() != null) {
                                A0P();
                                M1G m1gA05 = lvkA00.A05();
                                if (m1gA05.getParent() != null) {
                                    ((ViewGroup) m1gA05.getParent()).removeView(m1gA05);
                                }
                            }
                            A0P();
                        }
                        if (z3 && (A08(this) == C0RG.A0C || A08(this) == C0RG.A0N)) {
                            if (mUl != null) {
                                Long l = mUl.A02;
                                if (l != null) {
                                    A0E(this, lvkA00, l.longValue());
                                }
                                String str3 = mUl.A04;
                                this.A0l = str3;
                                if (!TextUtils.isEmpty(str3) && !str3.equals("about:blank")) {
                                    this.A0n = str3;
                                }
                                if (this.A0X != null) {
                                    Uri uriA02 = C0C4.A02(new AnonymousClass154(), str3);
                                    this.A0X.DJd(str3, uriA02 != null && AnonymousClass001.A1Q(uriA02, "https") ? C0RG.A01 : C0RG.A0N);
                                    this.A0X.Ccp(str3);
                                }
                                A0U(mUl.A03);
                            }
                            BrowserLiteWebChromeClient browserLiteWebChromeClientA0E = lvkA00.A0E();
                            if (browserLiteWebChromeClientA0E != null) {
                                browserLiteWebChromeClientA0E.A07(lvkA00, lvkA00.A05().getProgress());
                            }
                        }
                    }
                    this.A1H = !webSettingsA04.supportMultipleWindows();
                    FrameLayout frameLayout = this.A0E;
                    if (frameLayout != null) {
                        frameLayout.addView(lvkA00.A05());
                    }
                    AbstractC48721NNh.A00(oy0, "BLF.createWebView_end");
                    AbstractC44812L6r.A1O(this);
                    AbstractC44812L6r.A1O(this);
                    C0CT.A00(1L, -994124696);
                    return lvkA00;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static LVK A07(LLK llk) {
        M1G m1g;
        LVK lvkBKL = llk.BKL();
        if (lvkBKL != null) {
            try {
                m1g = ((LVJ) lvkBKL).A02;
            } catch (Exception unused) {
            }
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g.onPause();
            lvkBKL.A09(8);
            M1G m1g2 = ((LVJ) lvkBKL).A02;
            if (m1g2 == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g2.stopLoading();
        }
        LVK lvkA06 = llk.A06();
        MOO moo = llk.A1O;
        ArrayList arrayList = llk.A0q;
        if (arrayList != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("pushNewWebView", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                it.next();
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
        Stack stack = llk.A1Q;
        stack.push(lvkA06);
        if (lvkA06.A0Y) {
            AbstractC44812L6r.A1O(llk);
        }
        C48408N3o c48408N3o = llk.A0f;
        int size = stack.size();
        if (c48408N3o.A0g) {
            c48408N3o.A05 = Math.max(c48408N3o.A05, size);
        }
        llk.A0L(lvkA06);
        if (llk.getIntent().getSerializableExtra("BrowserLiteIntent.IABLoggingExtras.IAB_NV_SOURCE") != null) {
            if (llk.BKL() != null && llk.A0y) {
                llk.A0P();
            }
            llk.getIntent().removeExtra("BrowserLiteIntent.IABLoggingExtras.IAB_NV_SOURCE");
        }
        Intent intent = llk.A08;
        if (intent != null && !"THEME_INSTAGRAM_SIDE_PANEL".equals(intent.getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_THEME"))) {
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction("CLOSE_CLIPS_RIGHT_PANEL_FRAGMENT");
            llk.A07.sendBroadcast(intentA03);
        }
        return lvkA06;
    }

    public static Integer A08(LLK llk) {
        return NEF.A00(llk.getIntent());
    }

    public static Integer A09(String str) {
        if (str.equals("PAYMENT_SAVE_AUTOFILL_CONTACT_AND_PAYMENT_AUTOFILL")) {
            return C0RG.A00;
        }
        if (str.equals("PAYMENT_SAVE_AUTOFILL_IAB_CLOSE")) {
            return C0RG.A01;
        }
        if (str.equals("PAYMENT_SAVE_AUTOFILL_NONE")) {
            return C0RG.A0C;
        }
        if (str.equals("PAYMENT_SAVE_AUTOFILL_CONTACT_SAVE_AUTOFILL_IAB_CLOSE")) {
            return C0RG.A0N;
        }
        if (str.equals("PAYMENT_SAVE_AUTOFILL_CONTACT_AND_PAYMENT_AUTOFILL_IAB_CLOSE")) {
            return C0RG.A0Y;
        }
        if (str.equals("CONTACT_SAVE_AUTOFILL_CONTACT_AUTOFILL")) {
            return C0RG.A0j;
        }
        if (str.equals("CONTACT_SAVE_AUTOFILL_IAB_CLOSE")) {
            return C0RG.A0u;
        }
        if (str.equals("CONTACT_SAVE_AUTOFILL_NONE")) {
            return C0RG.A15;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A0A(LLK llk) {
        MUl mUl;
        Intent intent;
        String stringExtra = llk.getIntent().getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
        if (AbstractC47480Mip.A00.A01(llk.getIntent()) && (mUl = NKV.A02) != null && (intent = mUl.A00) != null) {
            stringExtra = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
            llk.getIntent().putExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID", stringExtra);
        }
        if (stringExtra != null) {
            return stringExtra;
        }
        String strA0e = C18O.A0e();
        llk.getIntent().putExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID", strA0e);
        return strA0e;
    }

    private void A0B(int i) {
        Context context = this.A07;
        C24750yX.A0G(context, 0);
        String strA0t = C18N.A0t(context, i);
        AbstractC165607oQ.A1G(this.A07.getApplicationContext(), strA0t, AbstractC165627oS.A1W(strA0t.length(), 60) ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0C(Bundle bundle, LLK llk, boolean z) throws Exception {
        boolean zA0M;
        LVK lvkA07;
        String scheme;
        if (llk.getActivity() != null) {
            if (llk.getIntent().hasExtra("BrowserLiteIntent.EXTRA_TAB_ID")) {
                Bundle bundleAXX = AbstractC47072Mbq.A00().AXX();
                if (bundleAXX != null) {
                    LVK lvkA06 = llk.A06();
                    M1G m1g = ((LVJ) lvkA06).A02;
                    if (m1g == null) {
                        AbstractC44810L6p.A14();
                        throw C0RU.createAndThrow();
                    }
                    m1g.restoreState(bundleAXX);
                    Stack stack = llk.A1Q;
                    stack.push(lvkA06);
                    llk.A0L((LVK) stack.peek());
                    zA0M = true;
                } else {
                    zA0M = false;
                }
                if (bundle == null) {
                    if (zA0M) {
                        return;
                    }
                } else if (!zA0M) {
                    return;
                } else {
                    C18960nH.A0G(__redex_internal_original_name, "Restoring from saved state failed, fallback to initially provided URL.");
                }
            } else if (bundle != null) {
                zA0M = llk.A0M(bundle);
                if (!zA0M) {
                }
            }
            if (!z || (lvkA07 = llk.BKL()) == null) {
                lvkA07 = A07(llk);
            }
            String stringExtra = llk.A08.getStringExtra("BrowserLiteIntent.EXTRA_REFERER");
            if (!TextUtils.isEmpty(stringExtra)) {
                MNM.A00 = stringExtra;
            }
            Uri uri = llk.A09;
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("Referer", MNM.A00);
            C47661Mm7 c47661Mm7A0P = llk.A0P();
            if (c47661Mm7A0P != null) {
                if (NQ1.A05(llk.A09)) {
                    mapA0w.put("X-FB-Use-WebLite", ConstantsKt.CAMERA_ID_BACK);
                }
                C0K4 c0k4 = c47661Mm7A0P.A00;
                if (c0k4.getValue() != null) {
                    c0k4.getValue();
                }
            }
            Intent intent = llk.A08;
            String str = null;
            if (intent != null) {
                String stringExtra2 = intent.getStringExtra("BrowserLiteIntent.EXTRA_POST_DATA");
                Uri uri2 = llk.A09;
                if (!TextUtils.isEmpty(stringExtra2) && !NQ1.A06(uri2) && ((uri2 == null || (scheme = uri2.getScheme()) == null || (!scheme.equals("fb") && !scheme.equals("fb-messenger") && !scheme.equals(AnonymousClass000.A00(232)) && !scheme.equals("fb-work") && !scheme.equals("dialtone"))) && URLUtil.isHttpsUrl(uri2.toString()))) {
                    str = stringExtra2;
                }
            }
            llk.A0S(uri, lvkA07, str, mapA0w);
        }
    }

    public static void A0D(LLK llk) {
        Stack stack = llk.A1Q;
        if (!stack.isEmpty()) {
            LVK lvk = (LVK) stack.pop();
            lvk.A09(8);
            FrameLayout frameLayout = llk.A0E;
            if (frameLayout != null) {
                frameLayout.removeView(lvk.A05());
            }
            MOO moo = llk.A1O;
            ArrayList arrayList = llk.A0q;
            if (arrayList != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String strA0g = AbstractC44813L6s.A0g("webViewPopped", sbA0k);
                long jA06 = AbstractC44812L6r.A06(strA0g);
                OY0 oy0 = moo.A00;
                AbstractC48721NNh.A03(oy0, sbA0k);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC50583Oaz) it.next()).webViewPopped(lvk);
                }
                AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
            }
            llk.A0K(lvk);
            LVK lvkBKL = llk.BKL();
            if (lvkBKL != null) {
                lvkBKL.A09(0);
                M1G m1g = ((LVJ) lvkBKL).A02;
                if (m1g == null) {
                    AbstractC44810L6p.A14();
                    throw C0RU.createAndThrow();
                }
                m1g.onResume();
                llk.A0L(lvkBKL);
                BrowserLiteWebChromeClient browserLiteWebChromeClientA0E = lvkBKL.A0E();
                M1G m1gA05 = lvkBKL.A05();
                if (browserLiteWebChromeClientA0E != null) {
                    browserLiteWebChromeClientA0E.A07(lvkBKL, m1gA05.getProgress());
                    return;
                }
                return;
            }
        }
        llk.AGL(null);
    }

    public static void A0E(LLK llk, LVK lvk, long j) {
        C48408N3o c48408N3o = llk.A0f;
        if (c48408N3o.A0g) {
            c48408N3o.A0D = j;
        }
        M1G m1g = ((LVJ) lvk).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        int iComputeHorizontalScrollRange = m1g.computeHorizontalScrollRange();
        if (c48408N3o.A0g) {
            c48408N3o.A06 = iComputeHorizontalScrollRange;
        }
        int i = Resources.getSystem().getDisplayMetrics().widthPixels;
        C48408N3o c48408N3o2 = llk.A0f;
        if (c48408N3o2.A0g) {
            c48408N3o2.A07 = i;
        }
        llk.A0J.A02.setValue(lvk.A0I());
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0F(LLK llk, LVK lvk, boolean z) {
        IABEvent iABFirstPauseEvent;
        M1G m1g;
        if (lvk != null) {
            if (z) {
                M1G m1g2 = ((LVJ) lvk).A02;
                if (m1g2 == null) {
                    AbstractC44810L6p.A14();
                    throw C0RU.createAndThrow();
                }
                m1g2.pauseTimers();
            }
            try {
                m1g = ((LVJ) lvk).A02;
            } catch (Exception unused) {
            }
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g.onPause();
            AbstractC44812L6r.A1O(llk);
            if (llk.A1D) {
                llk.A1D = false;
                if (llk.A17 > 0) {
                    long jNanoTime = System.nanoTime();
                    OY0 oy0 = llk.A1M;
                    AbstractC48721NNh.A01(oy0, "BLF.onPause", jNanoTime);
                    AbstractC48721NNh.A01(oy0, "first_on_pause_ts", jNanoTime - llk.A17);
                }
                LVK lvk2 = (LVK) llk.A1Q.firstElement();
                A0G(llk, null);
                String strA0I = lvk2.A0I();
                llk.A0J.A02.setValue(strA0I);
                C48408N3o c48408N3o = llk.A0f;
                String str = (String) llk.A0J.A01.getValue();
                long j = llk.A0J.A00;
                if (c48408N3o.A0g) {
                    Parcelable.Creator creator = IABEvent.CREATOR;
                    String str2 = c48408N3o.A0a;
                    long j2 = c48408N3o.A0K;
                    long jA00 = C48408N3o.A00(c48408N3o);
                    long j3 = c48408N3o.A0M;
                    long j4 = c48408N3o.A0N;
                    long j5 = c48408N3o.A0D;
                    long j6 = c48408N3o.A0H;
                    long j7 = c48408N3o.A0J;
                    ArrayList arrayList = c48408N3o.A0e;
                    ZonedValue zonedValue = c48408N3o.A0R;
                    String str3 = c48408N3o.A0X;
                    int i = c48408N3o.A00;
                    int i2 = c48408N3o.A02;
                    int i3 = c48408N3o.A03;
                    int i4 = c48408N3o.A01;
                    if (str != null) {
                        boolean z2 = str.isEmpty() ? false : true;
                        iABFirstPauseEvent = new IABFirstPauseEvent(c48408N3o.A0P, zonedValue, str2, strA0I, str3, str, arrayList, c48408N3o.A0f, i, i2, i3, i4, j2, jA00, j3, j4, j, -1L, j5, j6, j7, c48408N3o.A0F, c48408N3o.A0G, c48408N3o.A0L, z2, c48408N3o.A0k);
                    }
                } else {
                    iABFirstPauseEvent = IABEvent.A04;
                }
                AbstractC44810L6p.A1C(llk, iABFirstPauseEvent);
                llk.A1I = llk.A0t;
            }
        }
    }

    public static void A0G(LLK llk, String str) {
        String strA0X;
        AbstractC45006LJm abstractC45006LJm;
        HashMap map;
        SslError sslError;
        if (llk.A1G) {
            return;
        }
        if (str != null) {
            Locale locale = Locale.US;
            if (!str.toLowerCase(locale).contains("onPageInteractive".toLowerCase(locale))) {
                return;
            }
        }
        Stack stack = llk.A1Q;
        if (stack.isEmpty()) {
            C18960nH.A0P(llk.A0j, "webViewStack is empty when trying to log timing event %s", str);
            return;
        }
        LVK lvk = (LVK) stack.firstElement();
        if (llk.A15 && lvk != null) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            long j = lvk.A01;
            if (j != -1) {
                linkedHashMapA10.put("fbevents_ms", String.valueOf(j));
            }
            long j2 = lvk.A09;
            if (j2 != -1) {
                linkedHashMapA10.put("tr_ms", String.valueOf(j2));
            }
            long j3 = lvk.A02;
            if (j3 != -1) {
                linkedHashMapA10.put("ga_collect_ms", String.valueOf(j3));
            }
            long j4 = lvk.A03;
            if (j4 != -1) {
                linkedHashMapA10.put("ga_js_ms", String.valueOf(j4));
            }
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                A0I(llk.A1M, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
        }
        LVK lvkBKL = llk.BKL();
        if (lvkBKL != null && lvkBKL.A04().getUserAgentString() != null) {
            OY0 oy0 = llk.A1M;
            LVK lvkBKL2 = llk.BKL();
            A0I(oy0, "user_agent", lvkBKL2 != null ? lvkBKL2.A04().getUserAgentString() : null);
        }
        LVI lviA03 = A03(lvk);
        if (lviA03 != null && (sslError = lviA03.A04) != null) {
            OY0 oy02 = llk.A1M;
            A0I(oy02, "ssl_error_url", sslError.getUrl());
            A0I(oy02, "ssl_primary_error", AbstractC10760Rg.A0V("", sslError.getPrimaryError()));
        }
        MTN mtn = llk.A0T;
        if (mtn != null && (abstractC45006LJm = mtn.A01) != null && (map = ((DefaultBrowserLiteChrome) abstractC45006LJm).A0K) != null) {
            Iterator itA102 = AnonymousClass001.A10(map);
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                A0I(llk.A1M, AnonymousClass001.A0j(entryA132), Integer.toString(AnonymousClass001.A01(entryA132.getValue())));
            }
        }
        OY0 oy03 = llk.A1M;
        A0I(oy03, "nav_bar_back_btn_press", Integer.toString(llk.A03));
        BrowserLiteErrorScreen browserLiteErrorScreen = llk.A0b;
        if (browserLiteErrorScreen != null && browserLiteErrorScreen.A03) {
            String strA00 = browserLiteErrorScreen.A02;
            if (strA00 == null) {
                strA00 = (llk.A0v && browserLiteErrorScreen.getVisibility() == 0) ? ECE.A00(453) : "error";
            }
            A0I(oy03, "error_screen_user_action", strA00);
        }
        if (llk.A0v) {
            A0I(oy03, "close_browser_action", Integer.toString(llk.A02));
        }
        A0I(oy03, "webview_provider_name", LVJ.A04);
        FragmentActivity activity = llk.getActivity();
        if (activity != null && (strA0X = AnonymousClass001.A0X(activity)) != null) {
            A0I(oy03, "component_container_name", strA0X);
        }
        oy03.Bg4("has_deep_link", AnonymousClass001.A1S(llk.A0J.A01.getValue()));
        AbstractC48721NNh.A04(oy03, (short) 2);
        NOT not = llk.A0R;
        NOT.A01(new LUJ(llk.A07.getApplicationContext(), llk.A0A, not, llk.A0g, lvk.A0I(), (String) llk.A0J.A01.getValue(), llk.A01, llk.A06, lvk.A07, lvk.A04, lvk.A05, lvk.A0V, llk.A0v, lvk.A0W, llk.A1E), not);
        llk.A1G = true;
    }

    public static void A0H(LLK llk, boolean z) {
        if (llk.A1T == null || llk.A1T.equalsIgnoreCase("NONE")) {
            return;
        }
        C48334MzU c48334MzU = llk.A1L;
        Set set = c48334MzU.A02;
        synchronized (set) {
            c48334MzU.A00.clear();
            set.clear();
            c48334MzU.A01.clear();
        }
        if (z) {
            llk.A1T = "NONE";
        }
    }

    public static void A0I(OY0 oy0, String str, String str2) {
        C24750yX.A0G(str, 1);
        oy0.B8G().markerAnnotate(oy0.getMarkerId(), oy0.Atq(), str, str2);
    }

    public static final void A0J(C48213Mw2 c48213Mw2, NG9 ng9, IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension) {
        boolean z;
        boolean z2;
        Integer num;
        Integer num2;
        for (IabAdCreativeOptimizationConfigByType iabAdCreativeOptimizationConfigByType : iABPostClickPersonalizationDataExtension.A00) {
            if (iabAdCreativeOptimizationConfigByType != null) {
                Integer[] numArrA00 = C0RG.A00(2);
                int length = numArrA00.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    } else {
                        if (C24750yX.areEqual(AbstractC47040MbK.A00(numArrA00[i]), iabAdCreativeOptimizationConfigByType.A00)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
                Integer[] numArrA002 = C0RG.A00(8);
                int length2 = numArrA002.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        z2 = false;
                        break;
                    } else {
                        if (C24750yX.areEqual(AbstractC47048MbS.A00(numArrA002[i2]), iabAdCreativeOptimizationConfigByType.A01)) {
                            z2 = true;
                            break;
                        }
                        i2++;
                    }
                }
                if (!z || !z2) {
                    return;
                }
                String str = iabAdCreativeOptimizationConfigByType.A00;
                if (str.equals("PAYMENT_SAVE_AUTOFILL_BEHAVIOR")) {
                    num = C0RG.A00;
                } else {
                    if (!str.equals("CONTACT_SAVE_AUTOFILL_BEHAVIOR")) {
                        throw AnonymousClass001.A0L(str);
                    }
                    num = C0RG.A01;
                }
                String str2 = iabAdCreativeOptimizationConfigByType.A01;
                ((List) c48213Mw2.A0E.A00).add(new BTS(num, A09(str2), 0));
                if (str.equals("PAYMENT_SAVE_AUTOFILL_BEHAVIOR")) {
                    num2 = C0RG.A00;
                } else {
                    if (!str.equals("CONTACT_SAVE_AUTOFILL_BEHAVIOR")) {
                        throw AnonymousClass001.A0L(str);
                    }
                    num2 = C0RG.A01;
                }
                Integer numA09 = A09(str2);
                C18P.A1I(num2, numA09);
                if (num2 == C0RG.A01) {
                    Map mapA0x = C18O.A0x("contact_aco_config_value", AbstractC47048MbS.A00(numA09));
                    String str3 = EnumC99524kr.A03.value;
                    NHE.A01(new C46101LqC(null, null, null, null, null, null, null, null, null, str3, mapA0x, false), ng9, null, "CONTACT_ACO_CONFIG", str3);
                } else if (num2 == C0RG.A00) {
                    Map mapA0x2 = C18O.A0x("payment_aco_config_value", AbstractC47048MbS.A00(numA09));
                    String str4 = EnumC99524kr.A06.value;
                    NHE.A01(new C46101LqC(null, null, null, null, null, null, null, null, null, str4, mapA0x2, false), ng9, null, "PAYMENT_ACO_CONFIG", str4);
                }
            }
        }
    }

    private void A0K(LVK lvk) {
        M1G m1g;
        if (!this.A1H) {
            LVJ lvj = (LVJ) lvk;
            M1G m1g2 = lvj.A02;
            if (m1g2 != null) {
                m1g2.setTag(null);
                M1G m1g3 = lvj.A02;
                if (m1g3 != null) {
                    m1g3.clearHistory();
                    M1G m1g4 = lvj.A02;
                    if (m1g4 != null) {
                        m1g4.removeAllViews();
                        try {
                            m1g = lvj.A02;
                        } catch (Exception unused) {
                        }
                        if (m1g == null) {
                            AbstractC44810L6p.A14();
                            throw C0RU.createAndThrow();
                        }
                        m1g.onPause();
                        lvk.A07();
                        lvk.A0X = true;
                    }
                }
            }
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        lvk.A0J();
        N7R.A00(new OAF(lvk.A05(), AbstractC47014Mah.A00()));
    }

    private void A0L(LVK lvk) {
        OZ4 oz4 = this.A0X;
        if (oz4 != null) {
            oz4.CHZ(lvk);
            return;
        }
        MTN mtn = this.A0T;
        if (mtn == null || lvk == null) {
            return;
        }
        BrowserLiteWebChromeClient browserLiteWebChromeClientA0E = lvk.A0E();
        AbstractC45006LJm abstractC45006LJm = mtn.A01;
        if (abstractC45006LJm != null) {
            DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) abstractC45006LJm;
            defaultBrowserLiteChrome.A0H = lvk;
            defaultBrowserLiteChrome.A01(lvk.A0G());
            if (browserLiteWebChromeClientA0E != null) {
                BrowserLiteWebChromeClient.A02(browserLiteWebChromeClientA0E, browserLiteWebChromeClientA0E.A00);
            }
            defaultBrowserLiteChrome.A00(defaultBrowserLiteChrome.A0H.A0H());
        }
    }

    private boolean A0M(Bundle bundle) {
        String str;
        String str2;
        if (bundle.containsKey("web_view_number")) {
            int i = bundle.getInt("web_view_number");
            if (i != 0) {
                for (int i2 = 0; i2 < i; i2++) {
                    String strA0V = AbstractC10760Rg.A0V("web_view_", i2);
                    if (bundle.containsKey(strA0V)) {
                        Bundle bundle2 = bundle.getBundle(strA0V);
                        LVK lvkA06 = A06();
                        C24750yX.A0G(bundle2, 0);
                        M1G m1g = ((LVJ) lvkA06).A02;
                        if (m1g == null) {
                            AbstractC44810L6p.A14();
                            throw C0RU.createAndThrow();
                        }
                        m1g.restoreState(bundle2);
                        this.A1Q.push(lvkA06);
                    } else {
                        NBY.A01.A04(this.A0j, "Info for webview %d (total %d) not found!", AbstractC44813L6s.A1b(i2, i));
                    }
                }
                A0L((LVK) this.A1Q.peek());
                MOO moo = this.A1O;
                ArrayList arrayList = this.A0q;
                if (arrayList != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    String strA0g = AbstractC44813L6s.A0g("restoreWebViewStack", sbA0k);
                    long jA06 = AbstractC44812L6r.A06(strA0g);
                    OY0 oy0 = moo.A00;
                    AbstractC48721NNh.A03(oy0, sbA0k);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
                }
                return true;
            }
            str = this.A0j;
            str2 = "0 webview saved!";
        } else {
            str = this.A0j;
            str2 = "The fragment is reconstructed but without webview state number info!";
        }
        NBY.A01.A04(str, str2, new Object[0]);
        return false;
    }

    public static boolean A0N(LVK lvk, String str) {
        if (lvk.A0R()) {
            return false;
        }
        String strA0H = lvk.A0H();
        return strA0H == null || "about:blank".equals(strA0H) || strA0H.equals(str);
    }

    public int A0O() {
        Iterator it = this.A1Q.iterator();
        int i = 0;
        while (it.hasNext()) {
            O6F o6fA06 = ((AbstractC46992MZn) it.next()).A06();
            int size = o6fA06.currentIndex + 1;
            if (size > o6fA06.historyEntryList.size()) {
                size = o6fA06.historyEntryList.size();
            }
            if (size == 0) {
                size = 0;
            } else {
                O6G o6gA00 = o6fA06.A00(0);
                if (size == 1) {
                    size = !"about:blank".equals(o6gA00 != null ? o6gA00.A03 : null) ? 1 : 0;
                } else {
                    String str = o6gA00 != null ? o6gA00.A03 : null;
                    O6G o6gA002 = o6fA06.A00(1);
                    String str2 = o6gA002 != null ? o6gA002.A03 : null;
                    if ("about:blank".equals(str) || AbstractC18140lj.A0c(str, str2, false)) {
                        size--;
                    }
                }
            }
            i += size;
        }
        return i;
    }

    public C47661Mm7 A0P() {
        MTM mtm;
        C48088MtQ c48088MtQ = this.A0U;
        if (c48088MtQ == null) {
            Intent intent = getIntent();
            Context context = getContext();
            if (intent == null || context == null || (mtm = this.A0J) == null) {
                return null;
            }
            c48088MtQ = new C48088MtQ(context, intent, mtm);
            this.A0U = c48088MtQ;
        }
        return (C47661Mm7) c48088MtQ.A03.getValue();
    }

    public String A0Q() {
        Intent intent = this.A08;
        if (intent == null) {
            return null;
        }
        return AbstractC48728NNx.A01(this.A08, intent.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES"));
    }

    public void A0R(int i) {
        BrowserLiteWrapperView browserLiteWrapperView = this.A0d;
        if (browserLiteWrapperView != null) {
            ArrayList arrayListA03 = NNY.A00().A03(LV2.class);
            MOO moo = browserLiteWrapperView.A0A;
            if (moo != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String strA0g = AbstractC44813L6s.A0g("onBrowserExit", sbA0k);
                long jA06 = AbstractC44812L6r.A06(strA0g);
                OY0 oy0 = moo.A00;
                AbstractC48721NNh.A03(oy0, sbA0k);
                Iterator it = arrayListA03.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
            }
        }
        try {
            if (A08(this) == C0RG.A0C || A08(this) == C0RG.A0N) {
                Iterator it2 = NNY.A00().A03(ORS.class).iterator();
                while (it2.hasNext()) {
                    ORS ors = (ORS) it2.next();
                    HashMap map = this.A1S;
                    Bundle bundleA0G = C18N.A0G();
                    C48213Mw2 c48213Mw2 = ((LV2) ors).A00.A07;
                    bundleA0G.putSerializable("mOptOutDomains", new ConcurrentHashMap((Map) c48213Mw2.A0I.A01));
                    bundleA0G.putSerializable("mDomainAcceptedAutofill", new HashMap(c48213Mw2.A08.A04));
                    map.put("autofill_controller", bundleA0G);
                }
            }
            AbstractC44812L6r.A1O(this);
            NNY nnyA00 = NNY.A00();
            nnyA00.A05();
            nnyA00.A00 = null;
            nnyA00.A04 = null;
            WeakReference weakReference = nnyA00.A06;
            if (weakReference != null) {
                weakReference.clear();
                nnyA00.A06 = null;
            }
            nnyA00.A03 = null;
            nnyA00.A01 = null;
            nnyA00.A02 = null;
            NNY.A08 = null;
            this.A02 = i;
            this.A0v = true;
            AbstractC44812L6r.A1O(this);
            AbstractC44812L6r.A1O(this);
            if (A0P() != null) {
                A0P();
            }
        } catch (IllegalStateException e) {
            C18960nH.A0J(this.A0j, "preparedForExit() error getting intent: %s", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0S(Uri uri, LVK lvk, String str, Map map) throws Exception {
        IABEmptyEvent iABEmptyEvent;
        Integer numA08 = A08(this);
        Integer num = C0RG.A00;
        if (numA08 == num || !((A08(this) == C0RG.A0N || A08(this) == C0RG.A0C) && lvk.A0Y)) {
            if (this.A06 < 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.A06 = jCurrentTimeMillis;
                C48408N3o c48408N3o = this.A0f;
                if (c48408N3o.A0g) {
                    c48408N3o.A0N = jCurrentTimeMillis;
                    Parcelable.Creator creator = IABEvent.CREATOR;
                    String str2 = c48408N3o.A0a;
                    long jA00 = C48408N3o.A00(c48408N3o);
                    ZonedValue zonedValue = c48408N3o.A0R;
                    boolean z = c48408N3o.A0j;
                    IabCommonTrait iabCommonTrait = c48408N3o.A0P;
                    List list = c48408N3o.A0f;
                    AbstractC22360AkL.A1N(str2, zonedValue);
                    IABLandingPageStartedEvent iABLandingPageStartedEvent = new IABLandingPageStartedEvent(MJe.A0I, str2, jCurrentTimeMillis, jA00);
                    iABLandingPageStartedEvent.A00 = jA00;
                    iABLandingPageStartedEvent.A02 = zonedValue;
                    iABLandingPageStartedEvent.A04 = z;
                    iABLandingPageStartedEvent.A01 = iabCommonTrait;
                    iABLandingPageStartedEvent.A03 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iABEmptyEvent = iABLandingPageStartedEvent;
                } else {
                    iABEmptyEvent = IABEvent.A04;
                }
                AbstractC44810L6p.A1C(this, iABEmptyEvent);
                lvk.A06 = this.A06;
            }
            String string = uri.toString();
            if (!TextUtils.isEmpty(str)) {
                try {
                    byte[] bytes = str.getBytes("UTF-8");
                    M1G m1g = ((LVJ) lvk).A02;
                    if (m1g == null) {
                        AbstractC44810L6p.A14();
                        throw C0RU.createAndThrow();
                    }
                    if (string == null) {
                        string = "about:blank";
                    }
                    if (bytes == null) {
                        bytes = new byte[0];
                    }
                    m1g.postUrl(string, bytes);
                    return;
                } catch (UnsupportedEncodingException e) {
                    NBY.A01.A02(this.A0j, "Failed postUrl", e, new Object[0]);
                    return;
                }
            }
            MOO moo = this.A1O;
            ArrayList arrayList = this.A0q;
            if (arrayList != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String strA0g = AbstractC44813L6s.A0g("onLoadExternalUrl", sbA0k);
                long jA06 = AbstractC44812L6r.A06(strA0g);
                OY0 oy0 = moo.A00;
                AbstractC48721NNh.A03(oy0, sbA0k);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC50583Oaz) it.next()).onLoadExternalUrl(lvk, string);
                    } catch (Exception e2) {
                        C18960nH.A0J(__redex_internal_original_name, "Plugin crashed when handling onLoadExternalUrl", e2);
                        throw e2;
                    }
                }
                AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
            }
            OY0 oy02 = this.A1M;
            AbstractC48721NNh.A00(oy02, "BLF.loadExternalUrl_start");
            if (A08(this) != num && A08(this) == C0RG.A01 && lvk.A0Y) {
                lvk.A08();
                return;
            }
            NBY.A00(this.A0j, "Loading Url-> %s with no delay", string);
            C48408N3o c48408N3o2 = this.A0f;
            String str3 = MNM.A00;
            if (c48408N3o2.A0g) {
                c48408N3o2.A0b = str3;
            }
            Iterator it2 = this.A0q.iterator();
            while (it2.hasNext()) {
                if (((InterfaceC50583Oaz) it2.next()).shouldInterceptLoadUrl(lvk, string)) {
                    NBY.A01.A05("Intercepted loadUrl for url %s, not loading", string);
                    return;
                }
            }
            C24750yX.A0G(string, 0);
            M1G m1g2 = ((LVJ) lvk).A02;
            if (m1g2 == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g2.loadUrl(string, map);
            AbstractC48721NNh.A00(oy02, "BLF.loadExternalUrl_end");
        }
    }

    public void A0T(MJR mjr, Integer num) {
        OZQ ozq = this.A0S;
        if (ozq != null) {
            ozq.Ber(this.A0f.A02(mjr, num, null));
        }
    }

    public void A0U(String str) {
        LVK lvkBKL;
        AbstractC45006LJm abstractC45006LJm;
        if (str == null) {
            str = "";
        }
        String str2 = this.A1B;
        if (str2 != null) {
            str = str2;
        }
        this.A0k = str;
        MTN mtn = this.A0T;
        if (mtn != null && (((lvkBKL = mtn.A02.BKL()) == null || !lvkBKL.A0a) && (abstractC45006LJm = mtn.A01) != null)) {
            abstractC45006LJm.A01(str);
        }
        MOO moo = this.A1O;
        ArrayList arrayList = this.A0o;
        if (arrayList != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("onSetChromeTitle", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC50584Ob0) it.next()).onSetChromeTitle(str);
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x00a8, code lost:
    
        if (p000X.AnonymousClass001.A1Q(r1, "instagram") == false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x00f1, code lost:
    
        if (r7 != false) goto L174;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0V(String str) {
        int iBQN;
        boolean z;
        C48710NLy c48710NLy = NBY.A01;
        c48710NLy.A05("handleInvalidProtocol %s", str);
        BrowserLiteCallback browserLiteCallback = this.A0R.A04;
        if (browserLiteCallback != null) {
            try {
                iBQN = browserLiteCallback.BQN(str);
            } catch (RemoteException e) {
                C18960nH.A0J("BrowserLiteCallbacker", "Error in handleInvalidProtocolSync", e);
            }
        } else {
            iBQN = 0;
        }
        Iterator it = this.A0q.iterator();
        while (it.hasNext()) {
            it.next();
        }
        IabCommonTrait iabCommonTraitA00 = AbstractC48728NNx.A00(this.A08);
        if (iabCommonTraitA00 != null && (iabCommonTraitA00 instanceof IABAdsContext)) {
            AbstractC44812L6r.A1O(this);
        }
        if (iBQN != 1) {
            if (iBQN != 2) {
                if (iBQN == 3) {
                    A0B(R.string._name_removed__res_0x7f1400b1);
                } else if (this.A0w) {
                    this.A0J.A01.setValue(str);
                    if (getIntent() != null) {
                        boolean z2 = getIntent().getBooleanExtra("BrowserLiteIntent.IAB_EXTERNAL_INTERSTITIAL_ENABLED", false);
                        if (str != null) {
                            A0P();
                            if (C24750yX.A0W("fb-messenger://bloks_lwi_generic_client_callback/", 1, str) || C24750yX.A0W("fb-messenger://msg_messaging_ad_creation_payment_update_success/", 1, str)) {
                                C1BN.A0A();
                                if (!C18N.A1X(C1CO.A08(), 36326133310053308L)) {
                                    C1BN.A0A();
                                    if (C18N.A1X(C1CO.A08(), 36326133310118845L)) {
                                    }
                                }
                                Uri uriA04 = C0C4.A04(str);
                                if (z2) {
                                    if (!AbstractC17990lQ.A00(uriA04)) {
                                        if (!AbstractC17990lQ.A01(uriA04)) {
                                            if (uriA04 != null) {
                                            }
                                            Context context = this.A07;
                                            Intent intentA00 = AbstractC48714NMp.A00(str);
                                            if (intentA00 != null) {
                                                try {
                                                    if (context.getPackageManager().resolveActivity(intentA00, 0) != null) {
                                                        FragmentActivity activity = getActivity();
                                                        if (isAdded() && activity != null && !activity.isFinishing()) {
                                                            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                                                            Context context2 = this.A07;
                                                            C24750yX.A0G(context2, 0);
                                                            AlertDialog.Builder title = builder.setTitle(C18N.A0t(context2, R.string._name_removed__res_0x7f1400ab));
                                                            Context context3 = this.A07;
                                                            C24750yX.A0G(context3, 0);
                                                            AlertDialog.Builder message = title.setMessage(C18N.A0t(context3, R.string._name_removed__res_0x7f1400a8));
                                                            Context context4 = this.A07;
                                                            C24750yX.A0G(context4, 0);
                                                            AlertDialog.Builder positiveButton = message.setPositiveButton(C18N.A0t(context4, R.string._name_removed__res_0x7f1400aa), new NQa(str, this, 0));
                                                            Context context5 = this.A07;
                                                            C24750yX.A0G(context5, 0);
                                                            positiveButton.setNegativeButton(C18N.A0t(context5, R.string._name_removed__res_0x7f1400a9), DialogInterfaceOnClickListenerC48749NQv.A01(this, 3)).setOnDismissListener(new DialogInterfaceOnDismissListenerC48751NQx(this, 0));
                                                            builder.create().show();
                                                            if (this.A0S != null) {
                                                                A0T(MJR.A1S, C0RG.A01);
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e2) {
                                                    c48710NLy.A04("BrowserContextHelper", AbstractC10760Rg.A0x("url passed in: ", str, "\n", e2.getMessage()), new Object[0]);
                                                }
                                            }
                                            A0B(R.string._name_removed__res_0x7f1400b1);
                                        }
                                    }
                                }
                                Intent intent = this.A08;
                                if (intent != null) {
                                    z = LVG.A01(str, this.A08.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_CAMPAIGN_GROUP_IDS"), this.A08.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_AD_ACCOUNT_IDS"), this.A08.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_PACKAGE_NAME"), intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IAB_PLAY_STORE_ALLEYOOP_ENABLED", false));
                                }
                                Context context6 = this.A07;
                                Intent intentA002 = AbstractC48714NMp.A00(str);
                                boolean z3 = false;
                                try {
                                    if (intentA002 != null) {
                                        try {
                                        } catch (Exception e3) {
                                            c48710NLy.A04("BrowserContextHelper", e3.toString(), new Object[0]);
                                        }
                                        if (context6.getPackageManager().resolveActivity(intentA002, 0) == null) {
                                            String str2 = intentA002.getPackage();
                                            if (!TextUtils.isEmpty(str2)) {
                                                Iterator it2 = AbstractC48714NMp.A00.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        break;
                                                    }
                                                    OZW ozw = (OZW) it2.next();
                                                    Bundle bundleAJe = ozw.AJe(null, str2, z);
                                                    if (ozw.DG4(context6, bundleAJe)) {
                                                        z3 = true;
                                                        if (bundleAJe.getStringArrayList("package_names") == LVG.A00) {
                                                            AbstractC44813L6s.A10(this, str, z);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (AbstractC48714NMp.A02(context6, intentA002)) {
                                            z3 = true;
                                        }
                                    }
                                } catch (Exception e4) {
                                    c48710NLy.A04("BrowserContextHelper", AbstractC10760Rg.A0x("url passed in: ", str, "\n", e4.getMessage()), new Object[0]);
                                }
                                Iterator it3 = this.A0q.iterator();
                                while (it3.hasNext()) {
                                    it3.next();
                                }
                                if (!z3) {
                                    A0B(R.string._name_removed__res_0x7f1400b1);
                                }
                                return z3;
                            }
                        }
                    }
                }
                return false;
            }
            AGL(str);
        }
        return true;
    }

    @Override // p000X.InterfaceC50550OYb
    public boolean ADV() {
        LVK lvkBKL = BKL();
        if (lvkBKL != null) {
            if (!this.A1J) {
                return lvkBKL.A0S();
            }
            if (A02(1) < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50550OYb
    public boolean ADW() {
        LVK lvkBKL = BKL();
        if (lvkBKL == null) {
            return false;
        }
        if (this.A1J) {
            return A01() != 0;
        }
        M1G m1g = ((LVJ) lvkBKL).A02;
        if (m1g != null) {
            return m1g.canGoForward();
        }
        AbstractC44810L6p.A14();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50561OYr
    public void AGK(int i, String str) {
        String str2;
        Intent intent;
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        String str3 = null;
        C24750yX.A0G(C0RG.A0X, 1);
        quickPerformanceLoggerA0m.withMarker(19804153, 0).pointEditor("IABExtensions.pre_exit.browser_close_attempted").markerEditingCompleted();
        this.A02 = i;
        if (!this.A1C && (intent = this.A08) != null) {
            try {
                intent.putExtra("BrowserLiteIntent.EXTRA_BROWSER_DWELL_TIME_MS", this.A0a.A00());
                Iterator it = this.A0o.iterator();
                while (it.hasNext()) {
                    InterfaceC50584Ob0 interfaceC50584Ob0 = (InterfaceC50584Ob0) it.next();
                    if (interfaceC50584Ob0.onHandleNewIntentInBackground("ACTION_PROMPT_IAB_AUTOFILL_ON_EXIT_BROWSER", this.A08) || interfaceC50584Ob0.onHandleNewIntentInBackground("ACTION_META_REWARD_PROMPT_PRE_EXIT_DIALOG_ON_EXIT_BROWSER", this.A08)) {
                        this.A1C = true;
                        return;
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (this.A0S != null && i == 2 && this.A10) {
            A0T(MJR.A2S, C0RG.A00);
        }
        C48706NLt c48706NLt = this.A0O;
        if (c48706NLt != null && c48706NLt.A04()) {
            long j = A0Q() != null ? Long.parseLong(A0Q()) : 0L;
            AbstractC44812L6r.A1O(this);
            String strA0A = A0A(this);
            if (i == 1) {
                str3 = "IAB_CLOSE_BUTTON_CLICK";
            } else if (i == 2) {
                str3 = "IAB_CLOSE_SWIPE_EXIT";
            }
            Intent intent2 = this.A08;
            String stringExtra = intent2 == null ? null : intent2.getStringExtra("BWP_MEDIA_ID");
            if (str3 != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("pageCloseReason", str3);
                mapA0w.put("is_organic", String.valueOf(this.A0O.A06));
                mapA0w.put("media_id", stringExtra);
                NOT.A00().A09("PAGE_CLOSED", strA0A, mapA0w, j);
            }
        }
        NG3 ng3 = this.A0N;
        if (ng3 != null && ng3.A02()) {
            long j2 = A0Q() != null ? Long.parseLong(A0Q()) : 0L;
            AbstractC44812L6r.A1O(this);
            String strA0A2 = A0A(this);
            if (i != 1) {
                str2 = i == 2 ? "IAB_CLOSE_SWIPE_EXIT" : "IAB_CLOSE_BUTTON_CLICK";
            }
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.put("pageCloseReason", str2);
            NOT.A00().A08("PAGE_CLOSED", strA0A2, mapA0w2, j2);
        }
        BrowserLiteWrapperView browserLiteWrapperView = this.A0d;
        if (browserLiteWrapperView != null && !browserLiteWrapperView.A0B && browserLiteWrapperView.A02 != 2) {
            browserLiteWrapperView.A01(i, str);
            return;
        }
        MOO moo = this.A1O;
        ArrayList arrayList = this.A0o;
        if (arrayList != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("onBrowserClose", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((InterfaceC50584Ob0) it2.next()).onBrowserClose();
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
        if (this.A0Q != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putLong("BrowserLiteIntent.EXTRA_BROWSER_DWELL_TIME_MS", this.A0a.A00());
            BrowserLiteActivity.A0C(bundleA0G, (BrowserLiteActivity) this.A0Q, str, this.A02);
        }
        C20800qY.A00.A02(AbstractC19630oQ.A6Q, EnumC20320pd.CRITICAL_REPORT, "");
        if (A0P() != null) {
            this.A07.getApplicationContext();
        }
    }

    @Override // p000X.InterfaceC50561OYr
    public void AGL(String str) {
        if (this.A0S != null) {
            A0T(MJR.A2U, C0RG.A00);
        }
        AGK(4, str);
    }

    @Override // p000X.InterfaceC50561OYr, p000X.InterfaceC50550OYb
    public LVK BKL() {
        Stack stack = this.A1Q;
        if (stack.isEmpty()) {
            return null;
        }
        return (LVK) stack.peek();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001d  */
    @Override // p000X.InterfaceC50550OYb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BYL() {
        String dataString = this.A08.getDataString();
        LVK lvkBKL = BKL();
        if (lvkBKL != null) {
            if (this.A1Q.size() == 1) {
                boolean z = lvkBKL.A0S() ? false : true;
                String strA0H = lvkBKL.A0H();
                if (z || dataString.equalsIgnoreCase(strA0H)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50550OYb
    public boolean Bqj(int i) {
        LVK lvkBKL = BKL();
        if (lvkBKL != null) {
            BrowserLiteWebChromeClient browserLiteWebChromeClientA0E = lvkBKL.A0E();
            if (browserLiteWebChromeClientA0E == null || browserLiteWebChromeClientA0E.A08.getVisibility() != 0) {
                int iA02 = A02(i);
                if (iA02 < 0) {
                    M1G m1g = ((LVJ) lvkBKL).A02;
                    if (m1g == null) {
                        AbstractC44810L6p.A14();
                        throw C0RU.createAndThrow();
                    }
                    m1g.goBackOrForward(iA02);
                    return true;
                }
                if (this.A1Q.size() > 1) {
                    A0D(this);
                    if (iA02 == 0 || Bqj(iA02)) {
                        return true;
                    }
                }
            } else {
                browserLiteWebChromeClientA0E.A05();
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC50550OYb
    public void C6j() {
        LVK lvkBKL = BKL();
        if (lvkBKL != null) {
            if (this.A1J) {
                int iA01 = A01();
                M1G m1g = ((LVJ) lvkBKL).A02;
                if (m1g != null) {
                    m1g.goBackOrForward(iA01);
                    return;
                }
            } else {
                M1G m1g2 = ((LVJ) lvkBKL).A02;
                if (m1g2 != null) {
                    m1g2.goForward();
                    return;
                }
            }
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007d A[ORIG_RETURN, RETURN] */
    @Override // p000X.InterfaceC50561OYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean C8B(boolean z) {
        LVK lvkBKL;
        List listAlT;
        this.A02 = 2;
        ArrayList arrayList = this.A0o;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((InterfaceC50584Ob0) it.next()).onHandleBackButtonPress()) {
                    break;
                }
            }
            lvkBKL = BKL();
            if (lvkBKL != null) {
                return false;
            }
            IabCommonTrait iabCommonTraitA00 = AbstractC48728NNx.A00(this.A08);
            if (iabCommonTraitA00 != null && (listAlT = iabCommonTraitA00.AlT()) != null && listAlT.contains(MJC.A0H)) {
                AbstractC44812L6r.A1O(this);
            }
            BrowserLiteWebChromeClient browserLiteWebChromeClientA0E = lvkBKL.A0E();
            if (browserLiteWebChromeClientA0E != null && browserLiteWebChromeClientA0E.A08.getVisibility() == 0) {
                browserLiteWebChromeClientA0E.A05();
            } else if (lvkBKL.A0S()) {
                M1G m1g = ((LVJ) lvkBKL).A02;
                if (m1g == null) {
                    AbstractC44810L6p.A14();
                    throw C0RU.createAndThrow();
                }
                m1g.goBack();
            } else {
                if (this.A1Q.size() <= 1) {
                    return false;
                }
                A0D(this);
            }
        } else {
            lvkBKL = BKL();
            if (lvkBKL != null) {
            }
        }
        if (z) {
            this.A03++;
        }
        return true;
    }

    @Override // p000X.InterfaceC50561OYr
    public void D5f(int i) {
        LVK lvkBKL;
        BrowserLiteWebChromeClient browserLiteWebChromeClientA0E;
        if (BKL() == null || (lvkBKL = BKL()) == null || (browserLiteWebChromeClientA0E = lvkBKL.A0E()) == null) {
            return;
        }
        OZ4 oz4 = browserLiteWebChromeClientA0E.A0E;
        if (oz4 != null) {
            oz4.D3d(i);
        } else {
            browserLiteWebChromeClientA0E.A0C.setVisibility(i);
        }
    }

    @Override // p000X.InterfaceC50561OYr
    public Intent getIntent() {
        int i;
        Intent intent = this.A08;
        if (intent != null) {
            return intent;
        }
        Bundle bundle = this.mArguments;
        if (bundle != null && !bundle.isEmpty()) {
            Intent intent2 = (Intent) bundle.getParcelable("BrowserLiteIntent.ACTIVITY_INTENT");
            if (intent2 != null) {
                return intent2;
            }
            i = getActivity() instanceof BrowserLiteActivity ? 1 : 2;
            return AbstractC76803hP.A03();
        }
        if (getActivity() instanceof BrowserLiteActivity) {
            return requireActivity().getIntent();
        }
        this.A0h = Integer.valueOf(i);
        return AbstractC76803hP.A03();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1005:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:1019:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:1023:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:1063:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:1073:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:1076:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:1081:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:1087:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x0a9c  */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:1109:0x0adc  */
    /* JADX WARN: Removed duplicated region for block: B:1112:0x0aeb  */
    /* JADX WARN: Removed duplicated region for block: B:1126:0x0b71  */
    /* JADX WARN: Removed duplicated region for block: B:1129:0x0b93  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x0bd8  */
    /* JADX WARN: Removed duplicated region for block: B:1134:0x0be2  */
    /* JADX WARN: Removed duplicated region for block: B:1148:0x0c3c  */
    /* JADX WARN: Removed duplicated region for block: B:1151:0x0c45  */
    /* JADX WARN: Removed duplicated region for block: B:1154:0x0c4e  */
    /* JADX WARN: Removed duplicated region for block: B:1157:0x0c5a  */
    /* JADX WARN: Removed duplicated region for block: B:1170:0x0cad  */
    /* JADX WARN: Removed duplicated region for block: B:1192:0x0d20  */
    /* JADX WARN: Removed duplicated region for block: B:1193:0x0d2b  */
    /* JADX WARN: Removed duplicated region for block: B:1194:0x0d2e  */
    /* JADX WARN: Removed duplicated region for block: B:1195:0x0d32  */
    /* JADX WARN: Removed duplicated region for block: B:1196:0x0d38  */
    /* JADX WARN: Removed duplicated region for block: B:1214:0x0de7  */
    /* JADX WARN: Removed duplicated region for block: B:1217:0x0dfd  */
    /* JADX WARN: Removed duplicated region for block: B:1265:0x0fd8  */
    /* JADX WARN: Removed duplicated region for block: B:1348:0x1236  */
    /* JADX WARN: Removed duplicated region for block: B:1350:0x1251  */
    /* JADX WARN: Removed duplicated region for block: B:1355:0x1261  */
    /* JADX WARN: Removed duplicated region for block: B:1429:0x13e5  */
    /* JADX WARN: Removed duplicated region for block: B:1466:0x1551  */
    /* JADX WARN: Removed duplicated region for block: B:1470:0x159b  */
    /* JADX WARN: Removed duplicated region for block: B:1473:0x15be  */
    /* JADX WARN: Removed duplicated region for block: B:1480:0x15fb  */
    /* JADX WARN: Removed duplicated region for block: B:1522:0x1770  */
    /* JADX WARN: Removed duplicated region for block: B:1525:0x177b  */
    /* JADX WARN: Removed duplicated region for block: B:1532:0x17c7  */
    /* JADX WARN: Removed duplicated region for block: B:1535:0x17cc  */
    /* JADX WARN: Removed duplicated region for block: B:1538:0x17da  */
    /* JADX WARN: Removed duplicated region for block: B:1542:0x17ed  */
    /* JADX WARN: Removed duplicated region for block: B:1543:0x17f5  */
    /* JADX WARN: Removed duplicated region for block: B:1586:0x1911  */
    /* JADX WARN: Removed duplicated region for block: B:1599:0x066e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1601:0x06ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1606:0x17f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:829:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:865:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:936:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:970:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:973:0x041a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:979:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:981:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:988:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:992:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x04d6  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(final Bundle bundle) throws JSONException {
        boolean z;
        int i;
        List list;
        IABEvent iABEvent;
        boolean z2;
        boolean z3;
        int intExtra;
        ArrayList arrayList;
        Bundle bundle2;
        final boolean z4;
        NCX ncxA00;
        View viewA04;
        N01 n01;
        boolean z5;
        String str;
        String str2;
        boolean zA1W;
        InterfaceC44638Kzx interfaceC44638KzxA00;
        N2a n2a;
        EnumC46584MGr[] enumC46584MGrArr;
        boolean booleanExtra;
        EnumC46584MGr enumC46584MGr;
        EnumC46584MGr enumC46584MGr2;
        EnumC46584MGr[] enumC46584MGrArr2;
        EnumC46584MGr enumC46584MGr3;
        IABUIConfig iABUIConfig;
        IABIconConfig iABIconConfig;
        C48210Mvz c48210Mvz;
        C47661Mm7 c47661Mm7;
        C49117Ngo c49117Ngo;
        String str3;
        ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs;
        N14 n14;
        BrowserLiteWrapperView browserLiteWrapperView;
        MW3 mw3;
        ArrayList arrayListA0t;
        ArrayList arrayListA0t2;
        ArrayList arrayListA0t3;
        EnumC46584MGr[] enumC46584MGrArr3;
        Intent intent;
        InterfaceC50550OYb interfaceC50550OYb;
        InterfaceC50561OYr interfaceC50561OYr;
        InterfaceC50550OYb interfaceC50550OYb2;
        boolean booleanExtra2;
        boolean booleanExtra3;
        boolean booleanExtra4;
        Integer num;
        List list2;
        InterfaceC50561OYr interfaceC50561OYr2;
        OZQ ozq;
        HashSet hashSet;
        boolean z6;
        List list3;
        IabCommonTrait iabCommonTrait;
        C47661Mm7 c47661Mm7A02;
        ShopsExtensionData shopsExtensionData;
        ResultReceiver resultReceiver;
        C37804Hxl c37804Hxl;
        String stringExtra;
        IABAdsContext iABAdsContext;
        String stringExtra2;
        String string;
        InterfaceC50561OYr interfaceC50561OYr3;
        InterfaceC50550OYb interfaceC50550OYb3;
        InterfaceC50550OYb interfaceC50550OYb4;
        Intent intent2;
        FrameLayout frameLayout;
        IABEvent iABEvent2;
        int i2;
        String scheme;
        int iA02 = C0DX.A02(-1873553545);
        C0CT.A01(1L, "BLF.onActivityCreated", -143904278);
        OY0 oy0 = this.A1M;
        AbstractC48721NNh.A00(oy0, "BLF.onActivityCreated_start");
        ((QuickPerformanceLogger) C272118f.A01(16494)).withMarker(19804153, 0).pointEditor("IAB.BrowserLiteFragment.onActivityCreated").markerEditingCompleted();
        super.onActivityCreated(bundle);
        Intent intent3 = getIntent();
        this.A08 = intent3;
        Uri data = intent3.getData();
        LE5 le5 = new LE5(this, 1);
        this.A18 = le5;
        ProcessLifecycleOwner.newInstance.getLifecycle().addObserver(le5);
        Set set = NQ1.A05;
        if (C24750yX.areEqual((data == null || (scheme = data.getScheme()) == null) ? null : C24750yX.A04(scheme), "chrome")) {
            z = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_ALLOW_CHROME_URLS", false);
        }
        if (data == null || !(NQ1.A04(data) || z)) {
            i = 1851865155;
        } else {
            this.A09 = data;
            boolean booleanExtra5 = this.A08.getBooleanExtra("BrowserLiteIntent.IAB_WHATSAPP_INTERSTITIAL_DISABLED", false);
            int i3 = 0;
            while (true) {
                list = AbstractC48714NMp.A00;
                if (i3 >= list.size()) {
                    i3 = -1;
                    break;
                } else if (list.get(i3) instanceof C49127NhA) {
                    break;
                } else {
                    i3++;
                }
            }
            if (booleanExtra5 && i3 == -1) {
                list.add(new C49127NhA());
            } else if (i3 != -1) {
                list.remove(i3);
            }
            int i4 = 0;
            while (true) {
                if (i4 >= list.size()) {
                    i4 = -1;
                    break;
                } else if (list.get(i4) instanceof C49126Nh9) {
                    break;
                } else {
                    i4++;
                }
            }
            A0P();
            AbstractC165637oT.A12(FbInjector.A00());
            if (!C18N.A1X(C1CO.A08(), 36323882747188026L) && i4 != -1) {
                list.remove(i4);
            }
            this.A0N = NG3.A00(this.A08);
            C48706NLt c48706NLtA00 = C48706NLt.A00(this.A08);
            this.A0O = c48706NLtA00;
            if (!c48706NLtA00.A04()) {
                boolean z7 = this.A0N.A03();
                Intent intent4 = this.A08;
                C24750yX.A0G(intent4, 0);
                C48125MuD c48125MuDA04 = C48125MuD.A05;
                if (c48125MuDA04 == null) {
                    c48125MuDA04 = A04(intent4);
                    C48125MuD.A05 = c48125MuDA04;
                }
                if (C48125MuD.A04 != intent4.hashCode()) {
                    c48125MuDA04 = A04(intent4);
                    C48125MuD.A05 = c48125MuDA04;
                }
                this.A0P = c48125MuDA04;
                if (A0P() != null) {
                    A0P();
                    String host = this.A09.getHost();
                    NBY.A00(this.A0j, "Pre-resolve DNS for %s for URL %s", host, this.A09);
                    ExecutorService executorServiceNewSingleThreadExecutor = this.A0s;
                    if (executorServiceNewSingleThreadExecutor == null) {
                        executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC44817L6y(1));
                        this.A0s = executorServiceNewSingleThreadExecutor;
                    }
                    C24750yX.A0G(host, 1);
                    RunnableC49964O6b runnableC49964O6b = new RunnableC49964O6b();
                    runnableC49964O6b.A00 = host;
                    runnableC49964O6b.A01 = AbstractC93734aB.A1C(oy0);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    executorServiceNewSingleThreadExecutor.execute(runnableC49964O6b);
                }
                C48408N3o c48408N3o = this.A0f;
                String string2 = this.A09.toString();
                if (c48408N3o.A0g) {
                    c48408N3o.A0R = new ZonedValue(c48408N3o.A0S, string2);
                }
                Integer numA08 = A08(this);
                Integer num2 = C0RG.A00;
                if (numA08 != num2) {
                    if (AbstractC47480Mip.A00.A01(getIntent())) {
                        if (A08(this) == C0RG.A0C) {
                            C48408N3o c48408N3o2 = this.A0f;
                            if (c48408N3o2.A0g) {
                                c48408N3o2.A0A = 257 | c48408N3o2.A0A;
                            }
                            i2 = 257;
                        } else if (A08(this) == C0RG.A01 || A08(this) == C0RG.A0N) {
                            C48408N3o c48408N3o3 = this.A0f;
                            if (c48408N3o3.A0g) {
                                c48408N3o3.A0A = 1 | c48408N3o3.A0A;
                            }
                            i2 = 1;
                        }
                        oy0.B8G().markerAnnotate(oy0.getMarkerId(), oy0.Atq(), "hot_instance_used", i2);
                    }
                }
                C48408N3o c48408N3o4 = this.A0f;
                String stringExtra3 = this.A08.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_NODES");
                if (c48408N3o4.A0g) {
                    c48408N3o4.A0c = stringExtra3;
                }
                A0P();
                C48408N3o c48408N3o5 = this.A0f;
                long j = this.A0J.A00;
                if (c48408N3o5.A0g) {
                    Parcelable.Creator creator = IABEvent.CREATOR;
                    String str4 = c48408N3o5.A0a;
                    long jA00 = C48408N3o.A00(c48408N3o5);
                    ZonedValue zonedValue = c48408N3o5.A0R;
                    long j2 = c48408N3o5.A0M;
                    String str5 = c48408N3o5.A0X;
                    long j3 = c48408N3o5.A0A;
                    List list4 = c48408N3o5.A0f;
                    IabCommonTrait iabCommonTrait2 = c48408N3o5.A0P;
                    String str6 = c48408N3o5.A0Z;
                    IABLaunchEvent iABLaunchEvent = new IABLaunchEvent(MJe.A0K, str4, j, jA00);
                    iABLaunchEvent.A03 = zonedValue;
                    iABLaunchEvent.A01 = j2;
                    iABLaunchEvent.A04 = str5;
                    iABLaunchEvent.A00 = j3;
                    iABLaunchEvent.A07 = list4;
                    iABLaunchEvent.A02 = iabCommonTrait2;
                    iABLaunchEvent.A05 = null;
                    iABLaunchEvent.A06 = str6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iABEvent = iABLaunchEvent;
                } else {
                    iABEvent = IABEvent.A04;
                }
                Bundle bundle3 = this.A0A;
                ZonePolicy zonePolicy = this.A0g;
                A0P();
                NOT notA00 = NOT.A00();
                NOT.A01(new LU7(bundle3, notA00, iABEvent, zonePolicy), notA00);
                Intent intent5 = getIntent();
                NEF nef = AbstractC47480Mip.A00;
                if (nef.A01(intent5) && A08(this) == C0RG.A0N) {
                    MKT mkt = MKT.FB_ANDROID_HOT_INSTANCE_V2;
                    C48408N3o c48408N3o6 = this.A0f;
                    if (c48408N3o6.A0g) {
                        long jA002 = C48408N3o.A00(c48408N3o6);
                        String str7 = c48408N3o6.A0a;
                        ZonedValue zonedValue2 = c48408N3o6.A0R;
                        long j4 = c48408N3o6.A0M;
                        C18O.A1M(str7, 1, zonedValue2);
                        IABViewableEvent iABViewableEvent = new IABViewableEvent(MJe.A0a, str7, jA002, jA002);
                        iABViewableEvent.A01 = jA002;
                        iABViewableEvent.A00 = jA002;
                        iABViewableEvent.A04 = zonedValue2;
                        iABViewableEvent.A02 = j4;
                        iABViewableEvent.A05 = null;
                        iABViewableEvent.A03 = mkt;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        iABEvent2 = iABViewableEvent;
                    } else {
                        iABEvent2 = IABEvent.A04;
                    }
                    AbstractC44810L6p.A1C(this, iABEvent2);
                }
                View viewRequireView = requireView();
                this.A0E = (FrameLayout) viewRequireView.findViewById(R.id._name_removed__res_0x7f0b1896);
                if (this.A08.getDoubleExtra("BrowserLiteIntent.TRANSPARENT_BG_COLOR", 0.0d) != 0.0d && (frameLayout = this.A0E) != null) {
                    this.A16 = true;
                    frameLayout.setBackgroundColor(0);
                }
                this.A0C = viewRequireView.findViewById(R.id._name_removed__res_0x7f0b02f9);
                this.A0B = viewRequireView.findViewById(R.id._name_removed__res_0x7f0b02f7);
                int intExtra2 = this.A08.getIntExtra("BrowserLiteIntent.EXTRA_LE_DESIGN_EXPERIMENT_STYLE", 0);
                boolean z8 = this.A08.getIntExtra("BrowserLiteIntent.EXTRA_LE_DESIGN_EXPERIMENT_STYLE", 0) != 0;
                C48408N3o c48408N3o7 = this.A0f;
                if (c48408N3o7.A0g) {
                    c48408N3o7.A0k = z8;
                }
                this.A10 = z8;
                Context context = viewRequireView.getContext();
                synchronized (C1075053c.class) {
                    synchronized (C33481c7.class) {
                        if (!C1CO.A06().Ac4(18309617381561454L)) {
                            z2 = C33481c7.A00 != null;
                        }
                    }
                }
                if (!z2) {
                    C41549JjR.A00(context);
                    C41016Jan.A00(AbstractC40560JJb.A01);
                }
                boolean booleanExtra6 = this.A08.getBooleanExtra("watch_and_browse_is_in_watch_and_browse", false);
                boolean booleanExtra7 = this.A08.getBooleanExtra("xnb_is_using_xnb_launcher", false);
                if (!booleanExtra6 && !booleanExtra7 && (intent2 = this.A08) != null && intent2.getBooleanExtra("BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", false)) {
                    NNY.A00().A05();
                }
                NNY.A00().A00 = this.A0U;
                NNY.A00().A06 = AbstractC93734aB.A1C(viewRequireView);
                NNY.A00().A03 = this;
                NNY.A00().A01 = this;
                NNY.A00().A02 = this.A0X;
                NNY.A00().A04 = this.A0e;
                NNY.A00().A05 = Boolean.valueOf(nef.A01(getIntent()));
                NNY nnyA00 = NNY.A00();
                C48088MtQ c48088MtQ = nnyA00.A00;
                Context context2 = c48088MtQ == null ? null : c48088MtQ.A01.A00;
                Intent intent6 = c48088MtQ == null ? null : c48088MtQ.A01.A01;
                Object obj = nnyA00.A06.get();
                if (context2 != null && intent6 != null && obj != null) {
                    FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC272018e.A07(context2, 65552));
                    C48706NLt c48706NLt = C48706NLt.A08;
                    NG3 ng3 = NG3.A07;
                    C48125MuD c48125MuD = C48125MuD.A05;
                    if (c48706NLt == null) {
                        if (ng3 != null && ng3.A02() && (interfaceC50561OYr = nnyA00.A01) != null && (interfaceC50550OYb2 = nnyA00.A03) != null) {
                            nnyA00.A07.add(C45169LUl.A01.A00(intent6, interfaceC50561OYr, interfaceC50550OYb2));
                        }
                        if (c48125MuD != null && c48125MuD.A01 != null && nnyA00.A01 != null && (interfaceC50550OYb = nnyA00.A03) != null) {
                            List list5 = nnyA00.A07;
                            LUn lUn = new LUn(intent6, new NKd(), new C45170LUm(), interfaceC50550OYb);
                            LUn.A05 = lUn;
                            list5.add(lUn);
                        }
                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", false)) {
                            nnyA00.A07.add(new LV1());
                        }
                        booleanExtra2 = intent6.getBooleanExtra(ECE.A00(270), false);
                        booleanExtra3 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_ADVANCED_SAFE_BROWSING_ENABLED", false);
                        booleanExtra4 = intent6.getBooleanExtra(ECE.A00(271), false);
                        String stringExtra4 = intent6.getStringExtra(ECE.A00(259));
                        if (!booleanExtra3 || stringExtra4 == null) {
                            num = null;
                        } else if (stringExtra4.equals("SAFE")) {
                            num = num2;
                        } else {
                            if (!stringExtra4.equals("UNSAFE")) {
                                throw AnonymousClass001.A0L(stringExtra4);
                            }
                            num = C0RG.A01;
                        }
                        if (!booleanExtra2 || booleanExtra3) {
                            list2 = nnyA00.A07;
                            interfaceC50561OYr2 = nnyA00.A01;
                            C48088MtQ c48088MtQ2 = nnyA00.A00;
                            ozq = c48088MtQ2 != null ? null : (OZQ) c48088MtQ2.A02.A02.getValue();
                            hashSet = (HashSet) intent6.getSerializableExtra(ECE.A00(260));
                            if (!intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FROM_OPEN_THREAD", false) || intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FROM_E2EE_THREAD", false)) {
                                z6 = true;
                                C49123Nh1 c49123Nh1 = new C49123Nh1();
                                c49123Nh1.A05 = false;
                                c49123Nh1.A01 = new C47665MmB();
                                c49123Nh1.A02 = interfaceC50561OYr2;
                                c49123Nh1.A00 = ozq;
                                c49123Nh1.A04 = hashSet;
                                c49123Nh1.A07 = booleanExtra4;
                                c49123Nh1.A06 = z6;
                                c49123Nh1.A03 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                list2.add(c49123Nh1);
                            } else {
                                z6 = false;
                                if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_LOG_OPEN_SWB_EVENTS_AS_E2EE", false)) {
                                }
                                C49123Nh1 c49123Nh12 = new C49123Nh1();
                                c49123Nh12.A05 = false;
                                c49123Nh12.A01 = new C47665MmB();
                                c49123Nh12.A02 = interfaceC50561OYr2;
                                c49123Nh12.A00 = ozq;
                                c49123Nh12.A04 = hashSet;
                                c49123Nh12.A07 = booleanExtra4;
                                c49123Nh12.A06 = z6;
                                c49123Nh12.A03 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                list2.add(c49123Nh12);
                            }
                        }
                        if (intent6.getStringExtra("BrowserLiteIntent.EXTRA_AD_DISCLAIMER_URL") != null) {
                            List list6 = nnyA00.A07;
                            String stringExtra5 = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AD_DISCLAIMER_URL");
                            String stringExtra6 = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AD_DISCLAIMER_TITLE");
                            boolean booleanExtra8 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOW_AD_DISCLAIMER_IMMEDIATELY", false);
                            C24750yX.A0G(stringExtra5, 1);
                            C45178LUw c45178LUw = new C45178LUw();
                            c45178LUw.A04 = stringExtra5;
                            c45178LUw.A03 = stringExtra6;
                            c45178LUw.A05 = booleanExtra8;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            list6.add(c45178LUw);
                        }
                        list3 = nnyA00.A07;
                        list3.add(new C37802Hxj());
                        if (intent6.getBooleanExtra(ECE.A00(269), false)) {
                            C24750yX.A0G(fbUserSessionA0A, 1);
                            C45177LUv c45177LUv = new C45177LUv();
                            c45177LUv.A00 = fbUserSessionA0A;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            list3.add(c45177LUv);
                        }
                        if (intent6.getBooleanExtra(ECE.A00(268), false)) {
                            C24750yX.A0G(fbUserSessionA0A, 1);
                            C45176LUu c45176LUu = new C45176LUu();
                            c45176LUu.A00 = fbUserSessionA0A;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            list3.add(c45176LUu);
                        }
                        if (intent6.getBooleanExtra(ECE.A00(274), false) && intent6.getExtras() != null) {
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context2, 65552);
                            CallerContext callerContext = LV3.A0C;
                            Bundle extras = intent6.getExtras();
                            intent6.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                            C18O.A1M(extras, 2, interfaceC90234Iy);
                            LV3 lv3 = new LV3();
                            lv3.A03 = interfaceC90234Iy;
                            lv3.A08 = AbstractC104534v3.A01();
                            lv3.A05 = C273518x.A00(131740);
                            lv3.A0A = C05A.A0E();
                            lv3.mContext = context2;
                            lv3.A04 = NOT.A00();
                            lv3.A07 = extras.getString(AbstractC93724aA.A00(1147), "pre_txn");
                            string = extras.getString("extra_p2m_deeplink");
                            if (string != null) {
                                throw AnonymousClass001.A0O();
                            }
                            Uri uriA04 = C0C4.A04(string);
                            lv3.A00 = uriA04;
                            String string3 = extras.getString(AbstractC93724aA.A00(1146));
                            String string4 = extras.getString(AbstractC93724aA.A00(1148));
                            String string5 = extras.getString(AbstractC93724aA.A00(339));
                            String queryParameter = uriA04.getQueryParameter("bsp_type");
                            if (queryParameter == null) {
                                queryParameter = XplatRemoteAsset.UNKNOWN;
                            }
                            Locale locale = Locale.ROOT;
                            lv3.A01 = EnumC56832SXu.valueOf(AbstractC44810L6p.A0u(locale, queryParameter));
                            String queryParameter2 = uriA04.getQueryParameter("p2m_use_case");
                            if (queryParameter2 == null) {
                                queryParameter2 = "MESSENGER_TH";
                            }
                            lv3.A02 = EnumC46657MKj.valueOf(AbstractC44810L6p.A0u(locale, queryParameter2));
                            HashMap mapA0w = AnonymousClass001.A0w();
                            lv3.A09 = mapA0w;
                            mapA0w.put("order_ref", string3);
                            mapA0w.put("seller_id", string5);
                            mapA0w.put("redirect_url", string4);
                            AbstractC93744aC.A1M(lv3.A01, "bsp_type", mapA0w);
                            mapA0w.put("extra_p2m_deeplink", extras.getString("extra_p2m_deeplink"));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            list3.add(lv3);
                        }
                        NNY.A01(intent6, nnyA00);
                        if (!intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FROM_OPEN_THREAD", false) && !intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FROM_E2EE_THREAD", false)) {
                            MHL mhlA05 = MHL.A02;
                            MHL mhlA052 = mhlA05;
                            stringExtra = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_CONTACT_OPT_IN_STATUS");
                            if (!AbstractC29281Ij.A0A(stringExtra)) {
                                try {
                                    mhlA05 = A05(stringExtra);
                                } catch (IllegalArgumentException e) {
                                    NHD.A02((C0NX) AbstractC272018e.A05(66216), e.getMessage() != null ? e.getMessage() : "Failed to find matching enum");
                                }
                            }
                            int intExtra3 = intent6.getIntExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_CONSECUTIVE_DECLINE_COUNT", 0);
                            boolean booleanExtra9 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_ELIGIBLE_FOR_BROWSER_SETTING_REOPT_IN_PROMPT", false);
                            boolean booleanExtra10 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_CONTACT_ELIGIBLE_FOR_BROWSER_SETTING_REOPT_IN_PROMPT", false);
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            boolean booleanExtra11 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_ADS_CONSENT_ACCEPTED", false);
                            IabCommonTrait iabCommonTrait3 = (IabCommonTrait) intent6.getParcelableExtra("EXTRA_IAB_CONTEXT");
                            iABAdsContext = (iabCommonTrait3 == null && (iabCommonTrait3 instanceof IABAdsContext)) ? (IABAdsContext) iabCommonTrait3 : null;
                            boolean booleanExtra12 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_SHOULD_SHOW_FBPAY_DISCLOSURE", false);
                            stringExtra2 = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_OPT_IN_STATUS");
                            if (!AbstractC29281Ij.A0A(stringExtra2)) {
                                try {
                                    mhlA052 = A05(stringExtra2);
                                } catch (IllegalArgumentException e2) {
                                    NHD.A02((C0NX) AbstractC272018e.A05(66216), e2.getMessage() != null ? e2.getMessage() : "Failed to find matching enum");
                                }
                            }
                            String stringExtra7 = intent6.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                            String str8 = stringExtra7 != null ? stringExtra7 : "";
                            String stringExtra8 = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_AUTOFILL_BLOCK_LIST");
                            HashSet hashSetA0y = stringExtra8 == null ? AnonymousClass001.A0y(stringExtra8.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) : AnonymousClass001.A0x();
                            String stringExtra9 = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_CONTACT_AUTOFILL_BLOCK_LIST");
                            HashSet hashSetA0y2 = stringExtra9 == null ? AnonymousClass001.A0y(stringExtra9.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) : AnonymousClass001.A0x();
                            String str9 = iABAdsContext != null ? iABAdsContext.A0K : null;
                            Bundle bundleExtra = intent6.getBundleExtra("BrowserLiteIntent.EXTRA_TRACKING");
                            InterfaceC50561OYr interfaceC50561OYr4 = nnyA00.A01;
                            C24750yX.A0G(fbUserSessionA0A, 0);
                            C99424kh c99424kh = new C99424kh();
                            Context applicationContext = !C18N.A1X(c99424kh.A00, 36324230639867310L) ? context2.getApplicationContext() : context2;
                            C24750yX.A0G(num2, 10);
                            EnumC46576MGd enumC46576MGd = EnumC46576MGd.A03;
                            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                            C46081Lpi c46081Lpi = new C46081Lpi();
                            c46081Lpi.A03 = str8;
                            c46081Lpi.A01 = enumC46576MGd;
                            c46081Lpi.A02 = str9;
                            c46081Lpi.A04 = linkedHashSetA1B;
                            c46081Lpi.A07 = false;
                            c46081Lpi.A00 = 0;
                            c46081Lpi.A05 = false;
                            c46081Lpi.A06 = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            BTQ btq = new BTQ(hashSetA0y, hashSetA0y2, 4);
                            C194979Hm c194979Hm = new C194979Hm(false, false, 0);
                            C46082Lpj c46082Lpj = new C46082Lpj();
                            c46082Lpj.A02 = mhlA05;
                            c46082Lpj.A04 = mhlA05;
                            c46082Lpj.A03 = mhlA05;
                            c46082Lpj.A06 = booleanExtra11;
                            c46082Lpj.A08 = booleanExtra9;
                            c46082Lpj.A07 = booleanExtra10;
                            c46082Lpj.A09 = false;
                            c46082Lpj.A05 = c194979Hm;
                            c46082Lpj.A01 = intExtra3;
                            c46082Lpj.A00 = 0;
                            C18170lm c18170lm = C18170lm.A00;
                            C24750yX.A0G(c18170lm, 1);
                            C46103LqF c46103LqF = new C46103LqF();
                            c46103LqF.A0A = c18170lm;
                            c46103LqF.A0G = c18170lm;
                            c46103LqF.A0F = c18170lm;
                            c46103LqF.A03 = null;
                            c46103LqF.A0H = null;
                            c46103LqF.A0B = null;
                            c46103LqF.A07 = null;
                            c46103LqF.A04 = null;
                            c46103LqF.A0C = null;
                            c46103LqF.A01 = null;
                            c46103LqF.A02 = null;
                            c46103LqF.A00 = null;
                            c46103LqF.A08 = null;
                            c46103LqF.A09 = null;
                            c46103LqF.A0D = null;
                            c46103LqF.A0I = null;
                            c46103LqF.A06 = null;
                            c46103LqF.A0E = null;
                            c46103LqF.A0J = null;
                            c46103LqF.A05 = null;
                            C22571Anq c22571Anq = new C22571Anq(num2, 0);
                            C23962BSz c23962BSz = new C23962BSz(1, null, 1, null);
                            C23962BSz c23962BSz2 = new C23962BSz(1, null, 0, null);
                            C46094Lq3 c46094Lq3 = new C46094Lq3();
                            c46094Lq3.A04 = false;
                            c46094Lq3.A01 = null;
                            c46094Lq3.A00 = null;
                            c46094Lq3.A02 = null;
                            c46094Lq3.A03 = false;
                            String strA0e = C18O.A0e();
                            C08540Fu c08540FuA0E = C05A.A0E();
                            C24750yX.A0G(strA0e, 1);
                            C24750yX.A0G(c08540FuA0E, 7);
                            C46100LqB c46100LqB = new C46100LqB();
                            c46100LqB.A06 = strA0e;
                            c46100LqB.A07 = null;
                            c46100LqB.A01 = null;
                            c46100LqB.A03 = null;
                            c46100LqB.A02 = null;
                            c46100LqB.A00 = null;
                            c46100LqB.A09 = c08540FuA0E;
                            c46100LqB.A04 = null;
                            c46100LqB.A05 = null;
                            c46100LqB.A08 = c08540FuA0E;
                            c46100LqB.A0A = false;
                            BTQ btq2 = new BTQ((C46104LqI) null, (List) null, (Map) null, (DefaultConstructorMarker) null, 7, 2);
                            C22571Anq c22571Anq2 = new C22571Anq((List) null, (DefaultConstructorMarker) null, 1, 3);
                            BTK btk = new BTK();
                            Integer num3 = C0RG.A0N;
                            EnumC46581MGk enumC46581MGk = EnumC46581MGk.A0A;
                            Integer num4 = C0RG.A01;
                            BTP btp = new BTP(enumC46581MGk, num4);
                            C24750yX.A0G(num3, 8);
                            C46102LqD c46102LqD = new C46102LqD();
                            c46102LqD.A04 = num2;
                            c46102LqD.A02 = num2;
                            c46102LqD.A05 = num2;
                            c46102LqD.A09 = false;
                            c46102LqD.A08 = c08540FuA0E;
                            c46102LqD.A0B = false;
                            c46102LqD.A07 = c08540FuA0E;
                            c46102LqD.A03 = num3;
                            c46102LqD.A00 = 0;
                            c46102LqD.A01 = btp;
                            c46102LqD.A0A = false;
                            c46102LqD.A06 = null;
                            C46108LqX c46108LqX = new C46108LqX();
                            C22571Anq c22571Anq3 = new C22571Anq((List) null, (DefaultConstructorMarker) null, 1, 2);
                            C22571Anq c22571Anq4 = new C22571Anq((Map) null, (DefaultConstructorMarker) null, 1, 4);
                            BTQ btq3 = new BTQ((List) null, (Map) null, (Map) null, (DefaultConstructorMarker) null, 7, 0);
                            C48009Ms0 c48009Ms0 = new C48009Ms0();
                            C46114Lqg c46114Lqg = new C46114Lqg();
                            BTP btp2 = new BTP(EnumC46581MGk.A07, num4);
                            C46098Lq8 c46098Lq8 = new C46098Lq8();
                            c46098Lq8.A06 = false;
                            c46098Lq8.A05 = false;
                            c46098Lq8.A00 = 0;
                            c46098Lq8.A01 = btp2;
                            c46098Lq8.A02 = c08540FuA0E;
                            c46098Lq8.A03 = false;
                            c46098Lq8.A04 = false;
                            BTP btp3 = new BTP(EnumC46581MGk.A03, num2);
                            C46097Lq7 c46097Lq7 = new C46097Lq7();
                            c46097Lq7.A03 = c08540FuA0E;
                            c46097Lq7.A05 = false;
                            c46097Lq7.A06 = false;
                            c46097Lq7.A04 = c08540FuA0E;
                            c46097Lq7.A02 = null;
                            c46097Lq7.A01 = null;
                            c46097Lq7.A00 = btp3;
                            Integer num5 = C0RG.A0Y;
                            C48688NKo c48688NKo = new C48688NKo(num5, num5, num5);
                            C17700kr c17700kr = C17700kr.A00;
                            C24750yX.A0G(c17700kr, 4);
                            C46092Lpy c46092Lpy = new C46092Lpy();
                            c46092Lpy.A00 = c48688NKo;
                            c46092Lpy.A02 = c17700kr;
                            c46092Lpy.A01 = c17700kr;
                            BT0 bt0 = new BT0(3, null, false, 0, null);
                            C22571Anq c22571Anq5 = new C22571Anq();
                            C48213Mw2 c48213Mw2 = new C48213Mw2();
                            c48213Mw2.A0M = c23962BSz;
                            c48213Mw2.A0L = c23962BSz2;
                            c48213Mw2.A03 = c46081Lpi;
                            c48213Mw2.A00 = c46094Lq3;
                            c48213Mw2.A02 = c46100LqB;
                            c48213Mw2.A0J = btq2;
                            c48213Mw2.A01 = null;
                            c48213Mw2.A04 = c46103LqF;
                            c48213Mw2.A0F = c22571Anq2;
                            c48213Mw2.A0K = btk;
                            c48213Mw2.A0I = btq;
                            c48213Mw2.A0A = c46102LqD;
                            c48213Mw2.A05 = c46082Lpj;
                            c48213Mw2.A0B = c46108LqX;
                            c48213Mw2.A0E = c22571Anq3;
                            c48213Mw2.A0G = c22571Anq4;
                            c48213Mw2.A0H = btq3;
                            c48213Mw2.A07 = c48009Ms0;
                            c48213Mw2.A0P = applicationContext;
                            c48213Mw2.A0O = c46114Lqg;
                            c48213Mw2.A09 = c46098Lq8;
                            c48213Mw2.A08 = c46097Lq7;
                            c48213Mw2.A06 = c46092Lpy;
                            c48213Mw2.A0C = c22571Anq;
                            c48213Mw2.A0N = bt0;
                            c48213Mw2.A0D = c22571Anq5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C99434ki c99434ki = new C99434ki(AbstractC93754aD.A0K());
                            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
                            AbstractC272018e.A05(147517);
                            C0NX c0nxA0X = C18P.A0X();
                            C24750yX.A0G(quickPerformanceLogger, 1);
                            C48400N2s c48400N2s = new C48400N2s();
                            c48400N2s.A01 = quickPerformanceLogger;
                            c48400N2s.A00 = c99424kh;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String str10 = ((FbUserSessionImpl) fbUserSessionA0A).A02;
                            Context context3 = context2;
                            C99414kg c99414kg = new C99414kg(context3, fbUserSessionA0A, str8);
                            C41875Jqv c41875Jqv = new C41875Jqv();
                            c41875Jqv.A00 = context3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            JV7 jv7 = new JV7();
                            jv7.A00 = context2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            MON mon = new MON();
                            mon.A00 = fbUserSessionA0A;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C43081up c43081upA06 = AbstractC43031uk.A06(num2);
                            C43081up c43081upA01 = AbstractC43061un.A01(AbstractC43031uk.A05(false));
                            MOM mom = new MOM();
                            mom.A00 = fbUserSessionA0A;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C99454kk c99454kk = new C99454kk(str10, fbUserSessionA0A);
                            C24750yX.A0G(c0nxA0X, 7);
                            NG9 ng9 = new NG9();
                            ng9.A0Q = fbUserSessionA0A;
                            ng9.A00 = context2;
                            ng9.A0D = c99424kh;
                            ng9.A09 = c48400N2s;
                            ng9.A05 = c99454kk;
                            ng9.A0N = c0nxA0X;
                            ng9.A01 = bundleExtra;
                            ng9.A0C = c99414kg;
                            ng9.A0H = c41875Jqv;
                            ng9.A0K = interfaceC50561OYr4;
                            ng9.A0G = jv7;
                            ng9.A0J = c99434ki;
                            ng9.A0F = mon;
                            ng9.A0S = c43081upA06;
                            ng9.A0T = c43081upA01;
                            ng9.A0E = mom;
                            ng9.A07 = c48213Mw2;
                            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(ng9);
                            C48243Mxl c48243Mxl = new C48243Mxl();
                            c48243Mxl.A00 = weakReferenceA1C;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ng9.A06 = c48243Mxl;
                            ng9.A0R = c08540FuA0E;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C48213Mw2 c48213Mw22 = ng9.A07;
                            C46082Lpj c46082Lpj2 = c48213Mw22.A05;
                            c46082Lpj2.A04 = mhlA052;
                            if (iABAdsContext != null) {
                                IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension = iABAdsContext.A07;
                                if (iABPostClickPersonalizationDataExtension != null) {
                                    A0J(c48213Mw22, ng9, iABPostClickPersonalizationDataExtension);
                                }
                                IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension2 = iABAdsContext.A08;
                                if (iABPostClickPersonalizationDataExtension2 != null) {
                                    A0J(c48213Mw22, ng9, iABPostClickPersonalizationDataExtension2);
                                }
                                c48213Mw22.A03.A05 = true;
                            }
                            LV2 lv2 = new LV2();
                            lv2.A00 = ng9;
                            ((Map) ng9.A07.A0I.A01).putAll(mapA0w2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c46082Lpj2.A09 = booleanExtra12;
                            list3.add(lv2);
                            if (nnyA00.A04 != null) {
                                nnyA00.A02();
                            }
                        }
                        IabCommonTrait iabCommonTrait4 = (IabCommonTrait) intent6.getParcelableExtra("EXTRA_IAB_CONTEXT");
                        IABAdsContext iABAdsContext2 = (iabCommonTrait4 == null && (iabCommonTrait4 instanceof IABAdsContext)) ? (IABAdsContext) iabCommonTrait4 : null;
                        iabCommonTrait = (IabCommonTrait) intent6.getParcelableExtra("EXTRA_IAB_CONTEXT");
                        list3.add(new C37801Hxi());
                        list3.add(new C45175LUt());
                        if (!intent6.getBooleanExtra("BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", false)) {
                            list3.add(new LinkHistorySignalsWriter(null));
                        } else if (nnyA00.A02() != null) {
                            nnyA00.A02();
                        }
                        if (intent6.getBooleanExtra("BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", false)) {
                            list3.add(new LinkHistoryUiDataWriter(null));
                        }
                        if (intent6.getExtras() != null) {
                            boolean z9 = false;
                            if (intent6.getBooleanExtra("EXTRA_IAB_CALL_EXTENSION_ENABLED", false) && intent6.getStringExtra(AbstractC36434HSp.A00(201)) != null) {
                                AbstractC272018e.A05(82083);
                                intent6.getBooleanExtra("watch_and_browse_is_in_watch_and_install", false);
                                intent6.getBooleanExtra("watch_and_browse_is_in_watch_and_browse", false);
                                AbstractC272018e.A05(82083);
                                if (intent6.getStringExtra(AbstractC36434HSp.A00(203)) != null || C18N.A1X(C1CO.A08(), 36318067364017497L)) {
                                    Context contextA0R = context2;
                                    while (true) {
                                        if (!(contextA0R instanceof ContextWrapper)) {
                                            break;
                                        }
                                        if (contextA0R instanceof Activity) {
                                            if (!AbstractC36554HYh.A07((Activity) contextA0R, AnonymousClass000.A00(17))) {
                                                break;
                                            }
                                        } else {
                                            contextA0R = AbstractC36435HSq.A0R(contextA0R);
                                        }
                                    }
                                    if (intent6.getBooleanExtra(AbstractC36434HSp.A00(204), false) && intent6.getBooleanExtra(AbstractC36434HSp.A00(202), false) && (intent6.getBooleanExtra(AbstractC36434HSp.A00(205), false) || intent6.getBooleanExtra("EXTRA_IAB_CALL_EXTENSION_ENABLE_NATIVE_CALL_FOR_CALL_EXTENSION", false))) {
                                        z9 = true;
                                    }
                                }
                                Bundle extras2 = intent6.getExtras();
                                if (z9) {
                                    C24750yX.A0G(extras2, 2);
                                    C37803Hxk c37803Hxk = new C37803Hxk();
                                    c37803Hxk.A00 = context2;
                                    c37803Hxk.A01 = extras2;
                                    c37803Hxk.A0E = "";
                                    c37803Hxk.A09 = "";
                                    c37803Hxk.A08 = "";
                                    c37803Hxk.A0C = "";
                                    c37803Hxk.A07 = "";
                                    c37803Hxk.A0B = "";
                                    c37803Hxk.A0A = "";
                                    c37803Hxk.A03 = "";
                                    c37803Hxk.A04 = "";
                                    c37803Hxk.A0D = "";
                                    c37803Hxk.A06 = "";
                                    c37803Hxk.A05 = "";
                                    c37803Hxk.A0F = AnonymousClass001.A0w();
                                    c37804Hxl = c37803Hxk;
                                } else {
                                    C24750yX.A0G(extras2, 2);
                                    C37804Hxl c37804Hxl2 = new C37804Hxl();
                                    c37804Hxl2.A00 = context2;
                                    c37804Hxl2.A02 = extras2;
                                    c37804Hxl2.A09 = AnonymousClass001.A0w();
                                    c37804Hxl = c37804Hxl2;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                list3.add(c37804Hxl);
                            }
                        }
                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_FBPAY_OFFSITE_JSSDK_SUPPORT", false)) {
                            LVA lva = new LVA();
                            lva.A04 = iABAdsContext2;
                            lva.A00 = LBf.A00(lva, 2);
                            lva.A01 = LBf.A00(lva, 3);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            list3.add(lva);
                        }
                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_PAY_WITH_X_PAYPAL_MFA_SUPPORT", false)) {
                            InterfaceC50561OYr interfaceC50561OYr5 = nnyA00.A01;
                            C45181LUz c45181LUz = new C45181LUz();
                            c45181LUz.A00 = intent6;
                            c45181LUz.A05 = iABAdsContext2;
                            c45181LUz.A01 = intent6;
                            c45181LUz.A06 = iABAdsContext2;
                            c45181LUz.A04 = interfaceC50561OYr5;
                            c45181LUz.A02 = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
                            c45181LUz.A08 = new C43769Kkr(c45181LUz, 9);
                            c45181LUz.A07 = AnonymousClass016.A00(C0RG.A0C, C50367OOd.A01(c45181LUz, 45));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            list3.add(c45181LUz);
                        }
                        list3.add(new LV7());
                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_PROMO_EXTENSION_ENABLED", false)) {
                            list3.add(new LV6(0));
                        }
                        if (iabCommonTrait != null) {
                            List listAlT = iabCommonTrait.AlT();
                            if (listAlT.contains(MJC.A0H)) {
                                nnyA00.A02();
                                if (listAlT.contains(MJC.A0I)) {
                                    LV8 lv8 = new LV8();
                                    C49040NfW c49040NfW = new C49040NfW(lv8, 9);
                                    lv8.A00 = c49040NfW;
                                    AbstractC47014Mah.A00().A01(c49040NfW, "IABSAOffShopifySummaryExpander");
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    list3.add(lv8);
                                }
                                if ((iabCommonTrait instanceof IABAdsContext) && (shopsExtensionData = ((IABAdsContext) iabCommonTrait).A0B) != null && (resultReceiver = shopsExtensionData.A00) != null) {
                                    C45179LUx c45179LUx = new C45179LUx();
                                    c45179LUx.A00 = resultReceiver;
                                    c45179LUx.A01 = new C48335MzV();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    list3.add(c45179LUx);
                                }
                            }
                        }
                        if (nnyA00.A02() != null) {
                            nnyA00.A02();
                        }
                        if (nnyA00.A02() != null) {
                            nnyA00.A02();
                        }
                        if (nnyA00.A02() != null) {
                            nnyA00.A02();
                        }
                        nnyA00.A02();
                        c47661Mm7A02 = nnyA00.A02();
                        if (c47661Mm7A02 != null) {
                            C1BN.A0A();
                            if (!C18O.A0k(C1CO.A08(), 36887549960455928L).equals("[]")) {
                                InterfaceC50561OYr interfaceC50561OYr6 = nnyA00.A01;
                                C48088MtQ c48088MtQ3 = nnyA00.A00;
                                OZQ ozq2 = c48088MtQ3 == null ? null : (OZQ) c48088MtQ3.A02.A02.getValue();
                                LV9 lv9 = new LV9();
                                lv9.A01 = c47661Mm7A02;
                                lv9.A00 = ozq2;
                                lv9.A04 = C18N.A10();
                                lv9.A02 = interfaceC50561OYr6 != null ? ((LLK) interfaceC50561OYr6).A0f : null;
                                lv9.A03 = AnonymousClass001.A0w();
                                C48216Mw7 c48216Mw7 = (C48216Mw7) c47661Mm7A02.A00.getValue();
                                if (c48216Mw7 != null) {
                                    boolean z10 = c48216Mw7.A00();
                                    lv9.A05 = z10;
                                    try {
                                        C1BN.A0A();
                                        JSONArray jSONArray = new JSONArray(C18O.A0k(C1CO.A08(), 36887549960455928L));
                                        int length = jSONArray.length();
                                        for (int i5 = 0; i5 < length; i5++) {
                                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                                            String string6 = jSONObject.getString("pattern");
                                            JSONArray jSONArray2 = jSONObject.getJSONArray("quirks");
                                            Map map = lv9.A04;
                                            int length2 = jSONArray2.length();
                                            String[] strArr = new String[length2];
                                            for (int i6 = 0; i6 < length2; i6++) {
                                                String string7 = jSONArray2.getString(i6);
                                                C24750yX.A0C(string7);
                                                strArr[i6] = string7;
                                            }
                                            map.put(string6, strArr);
                                        }
                                    } catch (JSONException e3) {
                                        NBY.A01.A02("IABQuirksMode", "JSONException for parsing Quirks config", e3, new Object[0]);
                                    }
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    list3.add(lv9);
                                }
                            }
                        }
                        nnyA00.A02();
                        nnyA00.A04();
                    } else if (c48706NLt.A03.A00 == C0RG.A01) {
                        NNY.A01(intent6, nnyA00);
                        List list7 = nnyA00.A07;
                        list7.add(new C45175LUt());
                        InterfaceC50561OYr interfaceC50561OYr7 = nnyA00.A01;
                        if (interfaceC50561OYr7 != null && (interfaceC50550OYb4 = nnyA00.A03) != null) {
                            list7.add(C49121Ngz.A0B.A00(intent6, interfaceC50561OYr7, interfaceC50550OYb4));
                        }
                        nnyA00.A04();
                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", false)) {
                        }
                        booleanExtra2 = intent6.getBooleanExtra(ECE.A00(270), false);
                        booleanExtra3 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_ADVANCED_SAFE_BROWSING_ENABLED", false);
                        booleanExtra4 = intent6.getBooleanExtra(ECE.A00(271), false);
                        String stringExtra42 = intent6.getStringExtra(ECE.A00(259));
                        if (booleanExtra3) {
                            num = null;
                            if (!booleanExtra2) {
                                list2 = nnyA00.A07;
                                interfaceC50561OYr2 = nnyA00.A01;
                                C48088MtQ c48088MtQ22 = nnyA00.A00;
                                if (c48088MtQ22 != null) {
                                }
                                hashSet = (HashSet) intent6.getSerializableExtra(ECE.A00(260));
                                if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FROM_OPEN_THREAD", false)) {
                                    z6 = true;
                                    C49123Nh1 c49123Nh122 = new C49123Nh1();
                                    c49123Nh122.A05 = false;
                                    c49123Nh122.A01 = new C47665MmB();
                                    c49123Nh122.A02 = interfaceC50561OYr2;
                                    c49123Nh122.A00 = ozq;
                                    c49123Nh122.A04 = hashSet;
                                    c49123Nh122.A07 = booleanExtra4;
                                    c49123Nh122.A06 = z6;
                                    c49123Nh122.A03 = num;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    list2.add(c49123Nh122);
                                    if (intent6.getStringExtra("BrowserLiteIntent.EXTRA_AD_DISCLAIMER_URL") != null) {
                                    }
                                    list3 = nnyA00.A07;
                                    list3.add(new C37802Hxj());
                                    if (intent6.getBooleanExtra(ECE.A00(269), false)) {
                                    }
                                    if (intent6.getBooleanExtra(ECE.A00(268), false)) {
                                    }
                                    if (intent6.getBooleanExtra(ECE.A00(274), false)) {
                                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(context2, 65552);
                                        CallerContext callerContext2 = LV3.A0C;
                                        Bundle extras3 = intent6.getExtras();
                                        intent6.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                                        C18O.A1M(extras3, 2, interfaceC90234Iy2);
                                        LV3 lv32 = new LV3();
                                        lv32.A03 = interfaceC90234Iy2;
                                        lv32.A08 = AbstractC104534v3.A01();
                                        lv32.A05 = C273518x.A00(131740);
                                        lv32.A0A = C05A.A0E();
                                        lv32.mContext = context2;
                                        lv32.A04 = NOT.A00();
                                        lv32.A07 = extras3.getString(AbstractC93724aA.A00(1147), "pre_txn");
                                        string = extras3.getString("extra_p2m_deeplink");
                                        if (string != null) {
                                        }
                                    }
                                    NNY.A01(intent6, nnyA00);
                                    if (!intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FROM_OPEN_THREAD", false)) {
                                        MHL mhlA053 = MHL.A02;
                                        MHL mhlA0522 = mhlA053;
                                        stringExtra = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_CONTACT_OPT_IN_STATUS");
                                        if (!AbstractC29281Ij.A0A(stringExtra)) {
                                        }
                                        int intExtra32 = intent6.getIntExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_CONSECUTIVE_DECLINE_COUNT", 0);
                                        boolean booleanExtra92 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_ELIGIBLE_FOR_BROWSER_SETTING_REOPT_IN_PROMPT", false);
                                        boolean booleanExtra102 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_CONTACT_ELIGIBLE_FOR_BROWSER_SETTING_REOPT_IN_PROMPT", false);
                                        HashMap mapA0w22 = AnonymousClass001.A0w();
                                        boolean booleanExtra112 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_ADS_CONSENT_ACCEPTED", false);
                                        IabCommonTrait iabCommonTrait32 = (IabCommonTrait) intent6.getParcelableExtra("EXTRA_IAB_CONTEXT");
                                        if (iabCommonTrait32 == null) {
                                            boolean booleanExtra122 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_SHOULD_SHOW_FBPAY_DISCLOSURE", false);
                                            stringExtra2 = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_OPT_IN_STATUS");
                                            if (!AbstractC29281Ij.A0A(stringExtra2)) {
                                            }
                                            String stringExtra72 = intent6.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                                            if (stringExtra72 != null) {
                                            }
                                            String stringExtra82 = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_AUTOFILL_BLOCK_LIST");
                                            if (stringExtra82 == null) {
                                            }
                                            String stringExtra92 = intent6.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_CONTACT_AUTOFILL_BLOCK_LIST");
                                            if (stringExtra92 == null) {
                                            }
                                            if (iABAdsContext != null) {
                                            }
                                            Bundle bundleExtra2 = intent6.getBundleExtra("BrowserLiteIntent.EXTRA_TRACKING");
                                            InterfaceC50561OYr interfaceC50561OYr42 = nnyA00.A01;
                                            C24750yX.A0G(fbUserSessionA0A, 0);
                                            C99424kh c99424kh2 = new C99424kh();
                                            if (!C18N.A1X(c99424kh2.A00, 36324230639867310L)) {
                                            }
                                            C24750yX.A0G(num2, 10);
                                            EnumC46576MGd enumC46576MGd2 = EnumC46576MGd.A03;
                                            LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
                                            C46081Lpi c46081Lpi2 = new C46081Lpi();
                                            c46081Lpi2.A03 = str8;
                                            c46081Lpi2.A01 = enumC46576MGd2;
                                            c46081Lpi2.A02 = str9;
                                            c46081Lpi2.A04 = linkedHashSetA1B2;
                                            c46081Lpi2.A07 = false;
                                            c46081Lpi2.A00 = 0;
                                            c46081Lpi2.A05 = false;
                                            c46081Lpi2.A06 = true;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            BTQ btq4 = new BTQ(hashSetA0y, hashSetA0y2, 4);
                                            C194979Hm c194979Hm2 = new C194979Hm(false, false, 0);
                                            C46082Lpj c46082Lpj3 = new C46082Lpj();
                                            c46082Lpj3.A02 = mhlA053;
                                            c46082Lpj3.A04 = mhlA053;
                                            c46082Lpj3.A03 = mhlA053;
                                            c46082Lpj3.A06 = booleanExtra112;
                                            c46082Lpj3.A08 = booleanExtra92;
                                            c46082Lpj3.A07 = booleanExtra102;
                                            c46082Lpj3.A09 = false;
                                            c46082Lpj3.A05 = c194979Hm2;
                                            c46082Lpj3.A01 = intExtra32;
                                            c46082Lpj3.A00 = 0;
                                            C18170lm c18170lm2 = C18170lm.A00;
                                            C24750yX.A0G(c18170lm2, 1);
                                            C46103LqF c46103LqF2 = new C46103LqF();
                                            c46103LqF2.A0A = c18170lm2;
                                            c46103LqF2.A0G = c18170lm2;
                                            c46103LqF2.A0F = c18170lm2;
                                            c46103LqF2.A03 = null;
                                            c46103LqF2.A0H = null;
                                            c46103LqF2.A0B = null;
                                            c46103LqF2.A07 = null;
                                            c46103LqF2.A04 = null;
                                            c46103LqF2.A0C = null;
                                            c46103LqF2.A01 = null;
                                            c46103LqF2.A02 = null;
                                            c46103LqF2.A00 = null;
                                            c46103LqF2.A08 = null;
                                            c46103LqF2.A09 = null;
                                            c46103LqF2.A0D = null;
                                            c46103LqF2.A0I = null;
                                            c46103LqF2.A06 = null;
                                            c46103LqF2.A0E = null;
                                            c46103LqF2.A0J = null;
                                            c46103LqF2.A05 = null;
                                            C22571Anq c22571Anq6 = new C22571Anq(num2, 0);
                                            C23962BSz c23962BSz3 = new C23962BSz(1, null, 1, null);
                                            C23962BSz c23962BSz22 = new C23962BSz(1, null, 0, null);
                                            C46094Lq3 c46094Lq32 = new C46094Lq3();
                                            c46094Lq32.A04 = false;
                                            c46094Lq32.A01 = null;
                                            c46094Lq32.A00 = null;
                                            c46094Lq32.A02 = null;
                                            c46094Lq32.A03 = false;
                                            String strA0e2 = C18O.A0e();
                                            C08540Fu c08540FuA0E2 = C05A.A0E();
                                            C24750yX.A0G(strA0e2, 1);
                                            C24750yX.A0G(c08540FuA0E2, 7);
                                            C46100LqB c46100LqB2 = new C46100LqB();
                                            c46100LqB2.A06 = strA0e2;
                                            c46100LqB2.A07 = null;
                                            c46100LqB2.A01 = null;
                                            c46100LqB2.A03 = null;
                                            c46100LqB2.A02 = null;
                                            c46100LqB2.A00 = null;
                                            c46100LqB2.A09 = c08540FuA0E2;
                                            c46100LqB2.A04 = null;
                                            c46100LqB2.A05 = null;
                                            c46100LqB2.A08 = c08540FuA0E2;
                                            c46100LqB2.A0A = false;
                                            BTQ btq22 = new BTQ((C46104LqI) null, (List) null, (Map) null, (DefaultConstructorMarker) null, 7, 2);
                                            C22571Anq c22571Anq22 = new C22571Anq((List) null, (DefaultConstructorMarker) null, 1, 3);
                                            BTK btk2 = new BTK();
                                            Integer num32 = C0RG.A0N;
                                            EnumC46581MGk enumC46581MGk2 = EnumC46581MGk.A0A;
                                            Integer num42 = C0RG.A01;
                                            BTP btp4 = new BTP(enumC46581MGk2, num42);
                                            C24750yX.A0G(num32, 8);
                                            C46102LqD c46102LqD2 = new C46102LqD();
                                            c46102LqD2.A04 = num2;
                                            c46102LqD2.A02 = num2;
                                            c46102LqD2.A05 = num2;
                                            c46102LqD2.A09 = false;
                                            c46102LqD2.A08 = c08540FuA0E2;
                                            c46102LqD2.A0B = false;
                                            c46102LqD2.A07 = c08540FuA0E2;
                                            c46102LqD2.A03 = num32;
                                            c46102LqD2.A00 = 0;
                                            c46102LqD2.A01 = btp4;
                                            c46102LqD2.A0A = false;
                                            c46102LqD2.A06 = null;
                                            C46108LqX c46108LqX2 = new C46108LqX();
                                            C22571Anq c22571Anq32 = new C22571Anq((List) null, (DefaultConstructorMarker) null, 1, 2);
                                            C22571Anq c22571Anq42 = new C22571Anq((Map) null, (DefaultConstructorMarker) null, 1, 4);
                                            BTQ btq32 = new BTQ((List) null, (Map) null, (Map) null, (DefaultConstructorMarker) null, 7, 0);
                                            C48009Ms0 c48009Ms02 = new C48009Ms0();
                                            C46114Lqg c46114Lqg2 = new C46114Lqg();
                                            BTP btp22 = new BTP(EnumC46581MGk.A07, num42);
                                            C46098Lq8 c46098Lq82 = new C46098Lq8();
                                            c46098Lq82.A06 = false;
                                            c46098Lq82.A05 = false;
                                            c46098Lq82.A00 = 0;
                                            c46098Lq82.A01 = btp22;
                                            c46098Lq82.A02 = c08540FuA0E2;
                                            c46098Lq82.A03 = false;
                                            c46098Lq82.A04 = false;
                                            BTP btp32 = new BTP(EnumC46581MGk.A03, num2);
                                            C46097Lq7 c46097Lq72 = new C46097Lq7();
                                            c46097Lq72.A03 = c08540FuA0E2;
                                            c46097Lq72.A05 = false;
                                            c46097Lq72.A06 = false;
                                            c46097Lq72.A04 = c08540FuA0E2;
                                            c46097Lq72.A02 = null;
                                            c46097Lq72.A01 = null;
                                            c46097Lq72.A00 = btp32;
                                            Integer num52 = C0RG.A0Y;
                                            C48688NKo c48688NKo2 = new C48688NKo(num52, num52, num52);
                                            C17700kr c17700kr2 = C17700kr.A00;
                                            C24750yX.A0G(c17700kr2, 4);
                                            C46092Lpy c46092Lpy2 = new C46092Lpy();
                                            c46092Lpy2.A00 = c48688NKo2;
                                            c46092Lpy2.A02 = c17700kr2;
                                            c46092Lpy2.A01 = c17700kr2;
                                            BT0 bt02 = new BT0(3, null, false, 0, null);
                                            C22571Anq c22571Anq52 = new C22571Anq();
                                            C48213Mw2 c48213Mw23 = new C48213Mw2();
                                            c48213Mw23.A0M = c23962BSz3;
                                            c48213Mw23.A0L = c23962BSz22;
                                            c48213Mw23.A03 = c46081Lpi2;
                                            c48213Mw23.A00 = c46094Lq32;
                                            c48213Mw23.A02 = c46100LqB2;
                                            c48213Mw23.A0J = btq22;
                                            c48213Mw23.A01 = null;
                                            c48213Mw23.A04 = c46103LqF2;
                                            c48213Mw23.A0F = c22571Anq22;
                                            c48213Mw23.A0K = btk2;
                                            c48213Mw23.A0I = btq4;
                                            c48213Mw23.A0A = c46102LqD2;
                                            c48213Mw23.A05 = c46082Lpj3;
                                            c48213Mw23.A0B = c46108LqX2;
                                            c48213Mw23.A0E = c22571Anq32;
                                            c48213Mw23.A0G = c22571Anq42;
                                            c48213Mw23.A0H = btq32;
                                            c48213Mw23.A07 = c48009Ms02;
                                            c48213Mw23.A0P = applicationContext;
                                            c48213Mw23.A0O = c46114Lqg2;
                                            c48213Mw23.A09 = c46098Lq82;
                                            c48213Mw23.A08 = c46097Lq72;
                                            c48213Mw23.A06 = c46092Lpy2;
                                            c48213Mw23.A0C = c22571Anq6;
                                            c48213Mw23.A0N = bt02;
                                            c48213Mw23.A0D = c22571Anq52;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C99434ki c99434ki2 = new C99434ki(AbstractC93754aD.A0K());
                                            QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) C272118f.A01(16494);
                                            AbstractC272018e.A05(147517);
                                            C0NX c0nxA0X2 = C18P.A0X();
                                            C24750yX.A0G(quickPerformanceLogger2, 1);
                                            C48400N2s c48400N2s2 = new C48400N2s();
                                            c48400N2s2.A01 = quickPerformanceLogger2;
                                            c48400N2s2.A00 = c99424kh2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            String str102 = ((FbUserSessionImpl) fbUserSessionA0A).A02;
                                            Context context32 = context2;
                                            C99414kg c99414kg2 = new C99414kg(context32, fbUserSessionA0A, str8);
                                            C41875Jqv c41875Jqv2 = new C41875Jqv();
                                            c41875Jqv2.A00 = context32;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            JV7 jv72 = new JV7();
                                            jv72.A00 = context2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            MON mon2 = new MON();
                                            mon2.A00 = fbUserSessionA0A;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C43081up c43081upA062 = AbstractC43031uk.A06(num2);
                                            C43081up c43081upA012 = AbstractC43061un.A01(AbstractC43031uk.A05(false));
                                            MOM mom2 = new MOM();
                                            mom2.A00 = fbUserSessionA0A;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C99454kk c99454kk2 = new C99454kk(str102, fbUserSessionA0A);
                                            C24750yX.A0G(c0nxA0X2, 7);
                                            NG9 ng92 = new NG9();
                                            ng92.A0Q = fbUserSessionA0A;
                                            ng92.A00 = context2;
                                            ng92.A0D = c99424kh2;
                                            ng92.A09 = c48400N2s2;
                                            ng92.A05 = c99454kk2;
                                            ng92.A0N = c0nxA0X2;
                                            ng92.A01 = bundleExtra2;
                                            ng92.A0C = c99414kg2;
                                            ng92.A0H = c41875Jqv2;
                                            ng92.A0K = interfaceC50561OYr42;
                                            ng92.A0G = jv72;
                                            ng92.A0J = c99434ki2;
                                            ng92.A0F = mon2;
                                            ng92.A0S = c43081upA062;
                                            ng92.A0T = c43081upA012;
                                            ng92.A0E = mom2;
                                            ng92.A07 = c48213Mw23;
                                            WeakReference weakReferenceA1C2 = AbstractC93734aB.A1C(ng92);
                                            C48243Mxl c48243Mxl2 = new C48243Mxl();
                                            c48243Mxl2.A00 = weakReferenceA1C2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            ng92.A06 = c48243Mxl2;
                                            ng92.A0R = c08540FuA0E2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C48213Mw2 c48213Mw222 = ng92.A07;
                                            C46082Lpj c46082Lpj22 = c48213Mw222.A05;
                                            c46082Lpj22.A04 = mhlA0522;
                                            if (iABAdsContext != null) {
                                            }
                                            LV2 lv22 = new LV2();
                                            lv22.A00 = ng92;
                                            ((Map) ng92.A07.A0I.A01).putAll(mapA0w22);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c46082Lpj22.A09 = booleanExtra122;
                                            list3.add(lv22);
                                            if (nnyA00.A04 != null) {
                                            }
                                        }
                                    }
                                    IabCommonTrait iabCommonTrait42 = (IabCommonTrait) intent6.getParcelableExtra("EXTRA_IAB_CONTEXT");
                                    if (iabCommonTrait42 == null) {
                                        iabCommonTrait = (IabCommonTrait) intent6.getParcelableExtra("EXTRA_IAB_CONTEXT");
                                        list3.add(new C37801Hxi());
                                        list3.add(new C45175LUt());
                                        if (!intent6.getBooleanExtra("BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", false)) {
                                        }
                                        if (intent6.getBooleanExtra("BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", false)) {
                                        }
                                        if (intent6.getExtras() != null) {
                                        }
                                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_FBPAY_OFFSITE_JSSDK_SUPPORT", false)) {
                                        }
                                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_PAY_WITH_X_PAYPAL_MFA_SUPPORT", false)) {
                                        }
                                        list3.add(new LV7());
                                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_PROMO_EXTENSION_ENABLED", false)) {
                                        }
                                        if (iabCommonTrait != null) {
                                        }
                                        if (nnyA00.A02() != null) {
                                        }
                                        if (nnyA00.A02() != null) {
                                        }
                                        if (nnyA00.A02() != null) {
                                        }
                                        nnyA00.A02();
                                        c47661Mm7A02 = nnyA00.A02();
                                        if (c47661Mm7A02 != null) {
                                        }
                                        nnyA00.A02();
                                        nnyA00.A04();
                                    }
                                }
                            }
                        }
                    } else {
                        if (c48706NLt.A03() && (interfaceC50561OYr3 = nnyA00.A01) != null && (interfaceC50550OYb3 = nnyA00.A03) != null) {
                            nnyA00.A07.add(C49121Ngz.A0B.A00(intent6, interfaceC50561OYr3, interfaceC50550OYb3));
                        }
                        if (ng3 != null) {
                            nnyA00.A07.add(C45169LUl.A01.A00(intent6, interfaceC50561OYr, interfaceC50550OYb2));
                        }
                        if (c48125MuD != null) {
                            List list52 = nnyA00.A07;
                            LUn lUn2 = new LUn(intent6, new NKd(), new C45170LUm(), interfaceC50550OYb);
                            LUn.A05 = lUn2;
                            list52.add(lUn2);
                        }
                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", false)) {
                        }
                        booleanExtra2 = intent6.getBooleanExtra(ECE.A00(270), false);
                        booleanExtra3 = intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_ADVANCED_SAFE_BROWSING_ENABLED", false);
                        booleanExtra4 = intent6.getBooleanExtra(ECE.A00(271), false);
                        String stringExtra422 = intent6.getStringExtra(ECE.A00(259));
                        if (booleanExtra3) {
                        }
                    }
                }
                this.A0o = NNY.A00().A03(InterfaceC50584Ob0.class);
                this.A0q = NNY.A00().A03(InterfaceC50583Oaz.class);
                this.A0p = NNY.A00().A03(LV0.class);
                this.A0r = NNY.A00().A03(ORR.class);
                A0P();
                AbstractC44812L6r.A1O(this);
                if (!this.A10 || (intent = this.A08) == null) {
                    z3 = false;
                    String stringExtra10 = this.A08.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES");
                    this.A0l = this.A09.toString();
                    if (this.A10) {
                        View view = this.A0B;
                        ColorDrawable colorDrawable = new ColorDrawable(0);
                        C24750yX.A0G(view, 0);
                        view.setBackground(colorDrawable);
                        View view2 = this.A0C;
                        ColorDrawable colorDrawable2 = new ColorDrawable(0);
                        C24750yX.A0G(view2, 0);
                        view2.setBackground(colorDrawable2);
                        this.A0d = (BrowserLiteWrapperView) viewRequireView.findViewById(R.id._name_removed__res_0x7f0b0315);
                        this.A0L = null;
                        IabCommonTrait iabCommonTraitA00 = AbstractC48728NNx.A00(this.A08);
                        if (z7) {
                            Context context4 = this.A07;
                            OZQ ozq3 = this.A0S;
                            Intent intent7 = this.A08;
                            Bundle bundle4 = this.A0A;
                            AbstractC44812L6r.A1O(this);
                            String strA0A = A0A(this);
                            String strA0Q = A0Q();
                            z5 = true;
                            C24750yX.A0H(context4, 1, ozq3);
                            AbstractC93754aD.A1M(intent7, bundle4);
                            C24750yX.A0G(strA0A, 8);
                            MW3 mw32 = new MW3();
                            mw32.A08 = C273318u.A01(context4, 65552);
                            if (intent7.getExtras() == null) {
                                new Bundle();
                            }
                            mw32.A05 = new C47661Mm7();
                            FbUserSession fbUserSessionA04 = C273418w.A04(mw32.A08);
                            C47661Mm7 c47661Mm72 = mw32.A05;
                            if (c47661Mm72 == null) {
                                if (intent7.getExtras() == null) {
                                    new Bundle();
                                }
                                c47661Mm72 = new C47661Mm7();
                            }
                            N2a n2a2 = new N2a(context4, intent7, bundle4, fbUserSessionA04, iabCommonTraitA00, null, ozq3, c47661Mm72, this, this, strA0A);
                            mw32.A00 = n2a2.A00(fbUserSessionA04, EnumC46584MGr.A05);
                            mw32.A02 = n2a2.A00(fbUserSessionA04, EnumC46584MGr.A0A);
                            EnumC46584MGr enumC46584MGr4 = EnumC46584MGr.A0I;
                            mw32.A01 = n2a2.A00(fbUserSessionA04, enumC46584MGr4);
                            C48706NLt c48706NLt2 = C48706NLt.A08;
                            if (c48706NLt2 == null || !c48706NLt2.A03()) {
                                arrayListA0t = AnonymousClass001.A0t();
                            } else {
                                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                arrayListA0t4.add(EnumC46584MGr.A0B);
                                if (intent7.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_CRASH_RENDERER", false)) {
                                    arrayListA0t4.add(EnumC46584MGr.A0D);
                                }
                                if (intent7.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", false)) {
                                    arrayListA0t4.add(EnumC46584MGr.A0M);
                                }
                                char c = 6;
                                if (AbstractC44812L6r.A1W(intent7, "BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", 1)) {
                                    enumC46584MGrArr3 = new EnumC46584MGr[9];
                                    enumC46584MGrArr3[0] = EnumC46584MGr.A0L;
                                    enumC46584MGrArr3[1] = EnumC46584MGr.A03;
                                    enumC46584MGrArr3[2] = EnumC46584MGr.A0K;
                                    enumC46584MGrArr3[3] = EnumC46584MGr.A0G;
                                    enumC46584MGrArr3[4] = EnumC46584MGr.A0E;
                                    enumC46584MGrArr3[5] = EnumC46584MGr.A08;
                                    enumC46584MGrArr3[6] = EnumC46584MGr.A0J;
                                    enumC46584MGrArr3[7] = enumC46584MGr4;
                                    c = '\b';
                                } else {
                                    enumC46584MGrArr3 = new EnumC46584MGr[7];
                                    enumC46584MGrArr3[0] = EnumC46584MGr.A0L;
                                    enumC46584MGrArr3[1] = EnumC46584MGr.A08;
                                    enumC46584MGrArr3[2] = EnumC46584MGr.A03;
                                    enumC46584MGrArr3[3] = EnumC46584MGr.A0K;
                                    enumC46584MGrArr3[4] = EnumC46584MGr.A0J;
                                    enumC46584MGrArr3[5] = enumC46584MGr4;
                                }
                                enumC46584MGrArr3[c] = EnumC46584MGr.A0O;
                                AbstractC44810L6p.A1Q(arrayListA0t4, enumC46584MGrArr3);
                                if (context4 instanceof Activity) {
                                    Activity activity = (Activity) context4;
                                    C24750yX.A0G(activity, 0);
                                    if (activity.getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_INDICATE_HELIUM_USAGE", false)) {
                                        arrayListA0t4.add(EnumC46584MGr.A0N);
                                    }
                                }
                                arrayListA0t4.add(EnumC46584MGr.A09);
                                arrayListA0t = n2a2.A01(fbUserSessionA04, arrayListA0t4);
                            }
                            mw32.A0A = arrayListA0t;
                            mw32.A04 = ozq3;
                            mw32.A07 = this;
                            NOT notA002 = NOT.A00();
                            intent7.getStringExtra("offerid");
                            intent7.getBooleanExtra("IN_WATCH_AND_MORE_OVERLAY", false);
                            mw32.A06 = new N14(notA002, ozq3, strA0Q);
                            mw32.A09 = C0RG.A01;
                            C48706NLt c48706NLt3 = C48706NLt.A08;
                            if (c48706NLt3 == null || !c48706NLt3.A03()) {
                                arrayListA0t2 = AnonymousClass001.A0t();
                            } else {
                                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                AbstractC44810L6p.A1Q(arrayListA0t5, new EnumC46584MGr[]{EnumC46584MGr.A08, EnumC46584MGr.A04, EnumC46584MGr.A0C, EnumC46584MGr.A09, enumC46584MGr4});
                                arrayListA0t2 = n2a2.A01(fbUserSessionA04, arrayListA0t5);
                            }
                            mw32.A0C = arrayListA0t2;
                            C48706NLt c48706NLt4 = C48706NLt.A08;
                            if (c48706NLt4 == null || !c48706NLt4.A03()) {
                                arrayListA0t3 = AnonymousClass001.A0t();
                            } else {
                                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                                arrayListA0t6.add(EnumC46584MGr.A0L);
                                if (intent7.getBooleanExtra("BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", false)) {
                                    arrayListA0t6.add(EnumC46584MGr.A0G);
                                }
                                AbstractC44810L6p.A1Q(arrayListA0t6, new EnumC46584MGr[]{EnumC46584MGr.A03, EnumC46584MGr.A0K, EnumC46584MGr.A0B});
                                arrayListA0t3 = n2a2.A01(fbUserSessionA04, arrayListA0t6);
                            }
                            mw32.A0B = arrayListA0t3;
                            mw32.A03 = n2a2.A00(fbUserSessionA04, EnumC46584MGr.A0J);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0M = mw32;
                        } else {
                            z5 = false;
                            if (z3) {
                                A0P();
                                Context context5 = this.A07;
                                OZQ ozq4 = this.A0S;
                                Intent intent8 = this.A08;
                                Bundle bundle5 = this.A0A;
                                MTM mtm = this.A0J;
                                C24750yX.A0H(context5, 1, ozq4);
                                C24750yX.A0G(bundle5, 6);
                                C24750yX.A0G(mtm, 9);
                                C48210Mvz c48210Mvz2 = new C48210Mvz();
                                c48210Mvz2.A00 = intent8;
                                c48210Mvz2.A01 = iabCommonTraitA00;
                                c48210Mvz2.A0G = C273318u.A01(context5, 65552);
                                c48210Mvz2.A0I = AnonymousClass001.A0t();
                                c48210Mvz2.A0L = AnonymousClass001.A0t();
                                c48210Mvz2.A0M = AnonymousClass001.A0t();
                                c48210Mvz2.A0H = num2;
                                c48210Mvz2.A0K = AnonymousClass001.A0t();
                                c48210Mvz2.A0J = AnonymousClass001.A0t();
                                String strA01 = AbstractC48728NNx.A01(intent8, stringExtra10);
                                FbUserSession fbUserSessionA042 = C273418w.A04(c48210Mvz2.A0G);
                                if (intent8 == null) {
                                    str = "Intent is null, this should never happen";
                                } else if (intent8.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID") != null) {
                                    NOT notA003 = NOT.A00();
                                    intent8.getBooleanExtra("IN_WATCH_AND_MORE_OVERLAY", false);
                                    C24750yX.A0F(notA003);
                                    intent8.getStringExtra("offerid");
                                    c48210Mvz2.A0E = new N14(notA003, ozq4, strA01);
                                    c48210Mvz2.A0H = C0RG.A01;
                                    if (!intent8.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", false) || !intent8.getBooleanExtra("BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", false)) {
                                        N14 n142 = c48210Mvz2.A0E;
                                        C49086NgH c49086NgH = new C49086NgH();
                                        c49086NgH.A08 = this;
                                        c49086NgH.A03 = notA003;
                                        c49086NgH.A04 = ozq4;
                                        c49086NgH.A07 = n142;
                                        c49086NgH.A01 = bundle5;
                                        c49086NgH.A09 = AnonymousClass001.A0t();
                                        c49086NgH.A06 = new C47664MmA(c49086NgH);
                                        c49086NgH.A02 = ViewOnClickListenerC48818NbV.A00(c49086NgH, 35);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c48210Mvz2.A0D = c49086NgH;
                                    }
                                    if (intent8.getExtras() == null) {
                                        new Bundle();
                                    }
                                    c48210Mvz2.A0C = new C47661Mm7();
                                    String stringExtra11 = intent8.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                                    if (stringExtra11 != null) {
                                        C47661Mm7 c47661Mm73 = c48210Mvz2.A0C;
                                        if (c47661Mm73 == null) {
                                            if (intent8.getExtras() == null) {
                                                new Bundle();
                                            }
                                            c47661Mm73 = new C47661Mm7();
                                        }
                                        N2a n2a3 = new N2a(context5, intent8, bundle5, fbUserSessionA042, iabCommonTraitA00, mtm, ozq4, c47661Mm73, this, this, stringExtra11);
                                        c48210Mvz2.A0A = n2a3;
                                        EnumC46584MGr enumC46584MGr5 = EnumC46584MGr.A0L;
                                        InterfaceC44638Kzx interfaceC44638KzxA002 = n2a3.A00(fbUserSessionA042, enumC46584MGr5);
                                        C24750yX.A0K(interfaceC44638KzxA002, "null cannot be cast to non-null type com.facebook.browser.lite.bondi.features.base.IShareStaticAction");
                                        c48210Mvz2.A08 = (C49085NgG) interfaceC44638KzxA002;
                                        N2a n2a4 = c48210Mvz2.A0A;
                                        str2 = "staticActionProvider";
                                        if (n2a4 != null) {
                                            c48210Mvz2.A05 = n2a4.A00(fbUserSessionA042, EnumC46584MGr.A05);
                                            IABAdsContext iABAdsContext3 = iabCommonTraitA00 instanceof IABAdsContext ? (IABAdsContext) iabCommonTraitA00 : null;
                                            if (iABAdsContext3 == null || (iABUIConfig = iABAdsContext3.A00) == null || (iABIconConfig = iABUIConfig.A00) == null) {
                                                zA1W = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", 1);
                                                boolean zA1W2 = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.EXTRA_SHOULD_SHOW_TABS_ICON_IN_HEADER", 1);
                                                boolean zA1W3 = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", 1);
                                                boolean zA1W4 = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.EXTRA_IS_WEB_PAGE_TRANSLATION_ENABLED", 1);
                                                C48210Mvz.A00(c48210Mvz2);
                                                if (!zA1W) {
                                                    N2a n2a5 = c48210Mvz2.A0A;
                                                    interfaceC44638KzxA00 = n2a5 != null ? n2a5.A00(fbUserSessionA042, EnumC46584MGr.A0M) : null;
                                                }
                                                c48210Mvz2.A04 = interfaceC44638KzxA00;
                                                n2a = c48210Mvz2.A0A;
                                                if (n2a != null) {
                                                    ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                                                    if (zA1W4) {
                                                        arrayListA0t7.add(EnumC46584MGr.A0P);
                                                    }
                                                    EnumC46584MGr enumC46584MGr6 = zA1W ? EnumC46584MGr.A03 : EnumC46584MGr.A08;
                                                    if (zA1W3) {
                                                        enumC46584MGrArr = new EnumC46584MGr[4];
                                                        enumC46584MGrArr[0] = enumC46584MGr5;
                                                        enumC46584MGrArr[1] = enumC46584MGr6;
                                                        if (zA1W) {
                                                            enumC46584MGrArr[2] = EnumC46584MGr.A0F;
                                                            enumC46584MGr3 = EnumC46584MGr.A0M;
                                                        } else {
                                                            enumC46584MGrArr[2] = EnumC46584MGr.A03;
                                                            enumC46584MGr3 = EnumC46584MGr.A0F;
                                                        }
                                                        enumC46584MGrArr[3] = enumC46584MGr3;
                                                    } else {
                                                        enumC46584MGrArr = new EnumC46584MGr[3];
                                                        enumC46584MGrArr[0] = enumC46584MGr5;
                                                        if (zA1W) {
                                                            enumC46584MGrArr[1] = EnumC46584MGr.A0M;
                                                        } else {
                                                            enumC46584MGrArr[1] = enumC46584MGr6;
                                                            enumC46584MGr6 = EnumC46584MGr.A03;
                                                        }
                                                        enumC46584MGrArr[2] = enumC46584MGr6;
                                                    }
                                                    AbstractC44810L6p.A1Q(arrayListA0t7, enumC46584MGrArr);
                                                    c48210Mvz2.A0I.addAll(n2a.A01(fbUserSessionA042, arrayListA0t7));
                                                    N2a n2a6 = c48210Mvz2.A0A;
                                                    if (n2a6 != null) {
                                                        ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                                                        if (zA1W) {
                                                            arrayListA0t8.add(EnumC46584MGr.A0M);
                                                        }
                                                        if (zA1W4) {
                                                            arrayListA0t8.add(EnumC46584MGr.A0P);
                                                        }
                                                        EnumC46584MGr enumC46584MGr7 = EnumC46584MGr.A03;
                                                        AbstractC44810L6p.A1Q(arrayListA0t8, new EnumC46584MGr[]{enumC46584MGr5, enumC46584MGr7});
                                                        if (zA1W3) {
                                                            arrayListA0t8.add(EnumC46584MGr.A0F);
                                                        }
                                                        c48210Mvz2.A0L.addAll(n2a6.A01(fbUserSessionA042, arrayListA0t8));
                                                        N2a n2a7 = c48210Mvz2.A0A;
                                                        if (n2a7 != null) {
                                                            boolean zA1W5 = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.EXTRA_SHOULD_CRASH_RENDERER", 1);
                                                            if (context5 instanceof Activity) {
                                                                Activity activity2 = (Activity) context5;
                                                                C24750yX.A0G(activity2, 0);
                                                                booleanExtra = activity2.getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_INDICATE_HELIUM_USAGE", false);
                                                            } else {
                                                                booleanExtra = false;
                                                            }
                                                            ArrayList arrayListA0t9 = AnonymousClass001.A0t();
                                                            if (zA1W5) {
                                                                arrayListA0t9.add(EnumC46584MGr.A0D);
                                                            }
                                                            if (zA1W) {
                                                                arrayListA0t9.add(EnumC46584MGr.A0M);
                                                            }
                                                            if (zA1W4) {
                                                                arrayListA0t9.add(EnumC46584MGr.A0P);
                                                            }
                                                            if (zA1W3) {
                                                                enumC46584MGr2 = EnumC46584MGr.A0K;
                                                                EnumC46584MGr enumC46584MGr8 = EnumC46584MGr.A0G;
                                                                EnumC46584MGr enumC46584MGr9 = EnumC46584MGr.A0E;
                                                                enumC46584MGr = EnumC46584MGr.A08;
                                                                enumC46584MGrArr2 = new EnumC46584MGr[]{enumC46584MGr5, enumC46584MGr7, enumC46584MGr2, enumC46584MGr8, enumC46584MGr9, enumC46584MGr};
                                                            } else {
                                                                enumC46584MGr = EnumC46584MGr.A08;
                                                                enumC46584MGr2 = EnumC46584MGr.A0K;
                                                                enumC46584MGrArr2 = new EnumC46584MGr[]{enumC46584MGr5, enumC46584MGr, enumC46584MGr7, enumC46584MGr2};
                                                            }
                                                            AbstractC44810L6p.A1Q(arrayListA0t9, enumC46584MGrArr2);
                                                            EnumC46584MGr enumC46584MGr10 = EnumC46584MGr.A0J;
                                                            EnumC46584MGr enumC46584MGr11 = EnumC46584MGr.A0I;
                                                            EnumC46584MGr enumC46584MGr12 = EnumC46584MGr.A0O;
                                                            AbstractC44810L6p.A1Q(arrayListA0t9, new EnumC46584MGr[]{enumC46584MGr10, enumC46584MGr11, enumC46584MGr12});
                                                            if (booleanExtra) {
                                                                arrayListA0t9.add(EnumC46584MGr.A0N);
                                                            }
                                                            EnumC46584MGr enumC46584MGr13 = EnumC46584MGr.A09;
                                                            arrayListA0t9.add(enumC46584MGr13);
                                                            c48210Mvz2.A0M.addAll(n2a7.A01(fbUserSessionA042, arrayListA0t9));
                                                            N2a n2a8 = c48210Mvz2.A0A;
                                                            if (n2a8 != null) {
                                                                c48210Mvz2.A07 = n2a8.A00(fbUserSessionA042, enumC46584MGr12);
                                                                N2a n2a9 = c48210Mvz2.A0A;
                                                                if (n2a9 != null) {
                                                                    ArrayList arrayListA0t10 = AnonymousClass001.A0t();
                                                                    AbstractC44810L6p.A1Q(arrayListA0t10, new EnumC46584MGr[]{enumC46584MGr, EnumC46584MGr.A04, EnumC46584MGr.A0C, enumC46584MGr13, enumC46584MGr11});
                                                                    c48210Mvz2.A0K.addAll(n2a9.A01(fbUserSessionA042, arrayListA0t10));
                                                                    N2a n2a10 = c48210Mvz2.A0A;
                                                                    if (n2a10 != null) {
                                                                        boolean z11 = zA1W && !zA1W2;
                                                                        ArrayList arrayListA15 = ECG.A15(enumC46584MGr5);
                                                                        if (zA1W3) {
                                                                            arrayListA15.add(EnumC46584MGr.A0G);
                                                                        }
                                                                        AbstractC44810L6p.A1Q(arrayListA15, new EnumC46584MGr[]{enumC46584MGr7, enumC46584MGr2});
                                                                        if (zA1W4) {
                                                                            arrayListA15.add(EnumC46584MGr.A0P);
                                                                        }
                                                                        if (z11) {
                                                                            arrayListA15.add(EnumC46584MGr.A0M);
                                                                        }
                                                                        c48210Mvz2.A0J.addAll(n2a10.A01(fbUserSessionA042, arrayListA15));
                                                                        N2a n2a11 = c48210Mvz2.A0A;
                                                                        if (n2a11 != null) {
                                                                            c48210Mvz2.A03 = n2a11.A00(fbUserSessionA042, enumC46584MGr10);
                                                                            if (zA1W4) {
                                                                                N2a n2a12 = c48210Mvz2.A0A;
                                                                                if (n2a12 != null) {
                                                                                    InterfaceC44638Kzx interfaceC44638KzxA003 = n2a12.A00(fbUserSessionA042, EnumC46584MGr.A0P);
                                                                                    c48210Mvz2.A09 = interfaceC44638KzxA003 instanceof C49079NgA ? (C49079NgA) interfaceC44638KzxA003 : null;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                boolean zA1P = AnonymousClass001.A1P(iABIconConfig.A02 ? 1 : 0, 1);
                                                Integer num6 = iABIconConfig.A00;
                                                if (zA1P && num6 == num2) {
                                                    N2a n2a13 = c48210Mvz2.A0A;
                                                    if (n2a13 != null) {
                                                        c48210Mvz2.A06 = n2a13.A00(fbUserSessionA042, EnumC46584MGr.A07);
                                                        zA1W = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", 1);
                                                        boolean zA1W22 = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.EXTRA_SHOULD_SHOW_TABS_ICON_IN_HEADER", 1);
                                                        boolean zA1W32 = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", 1);
                                                        boolean zA1W42 = AbstractC44812L6r.A1W(intent8, "BrowserLiteIntent.EXTRA_IS_WEB_PAGE_TRANSLATION_ENABLED", 1);
                                                        C48210Mvz.A00(c48210Mvz2);
                                                        if (!zA1W) {
                                                        }
                                                        c48210Mvz2.A04 = interfaceC44638KzxA00;
                                                        n2a = c48210Mvz2.A0A;
                                                        if (n2a != null) {
                                                        }
                                                    }
                                                }
                                            }
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A0L = c48210Mvz2;
                                        }
                                        C24750yX.A0O(str2);
                                        throw C0RU.createAndThrow();
                                    }
                                    C18960nH.A0G("BondiFeatureHelper", "iabSessionId is still null, this should never happen");
                                    c48210Mvz2.A0F = this;
                                    c48210Mvz2.A0B = ozq4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0L = c48210Mvz2;
                                } else {
                                    str = "iabSessionId is still null, this should never happen";
                                }
                                C18960nH.A0G("BondiFeatureHelper", str);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0L = c48210Mvz2;
                            }
                        }
                        AbstractC44812L6r.A1O(this);
                        OZQ ozq5 = this.A0S;
                        if (!booleanExtra6) {
                            boolean z12 = booleanExtra7;
                            ViewStub viewStub = (ViewStub) viewRequireView.requireViewById(R.id._name_removed__res_0x7f0b1208);
                            viewStub.setBackgroundColor(0);
                            if (z5 && (mw3 = this.A0M) != null) {
                                C49118Ngp c49118Ngp = new C49118Ngp();
                                c49118Ngp.A03 = this;
                                c49118Ngp.A01 = mw3;
                                c49118Ngp.A00 = viewStub;
                                Intent intent9 = getIntent();
                                if (intent9 != null) {
                                    if (intent9.getExtras() == null) {
                                        new Bundle();
                                    }
                                    c49118Ngp.A02 = new C47661Mm7();
                                }
                                c49118Ngp.D3X(C01932._name_removed__res_0x7f1e00ef);
                                c49118Ngp.Clt();
                                c49117Ngo = c49118Ngp;
                            } else {
                                if (z3 && (c48210Mvz = this.A0L) != null) {
                                    Context context6 = this.A07;
                                    C24750yX.A0G(context6, 8);
                                    C49119Ngq c49119Ngq = new C49119Ngq();
                                    c49119Ngq.A04 = ozq5;
                                    c49119Ngq.A08 = this;
                                    c49119Ngq.A09 = this;
                                    c49119Ngq.A03 = c48210Mvz;
                                    c49119Ngq.A01 = viewStub;
                                    c49119Ngq.A0E = z12;
                                    c49119Ngq.A00 = context6;
                                    c49119Ngq.A0A = AnonymousClass001.A0t();
                                    C49070Ng0 c49070Ng0 = new C49070Ng0(c49119Ngq);
                                    c49119Ngq.A06 = c49070Ng0;
                                    Intent intent10 = getIntent();
                                    if (intent10 == null || intent10.getExtras() == null) {
                                        new Bundle();
                                        c47661Mm7 = new C47661Mm7();
                                    } else {
                                        c47661Mm7 = new C47661Mm7();
                                    }
                                    c49119Ngq.A07 = c47661Mm7;
                                    c49119Ngq.D3X(C01932._name_removed__res_0x7f1e00b0);
                                    C49086NgH c49086NgH2 = c48210Mvz.A0D;
                                    if (c49086NgH2 != null) {
                                        c49086NgH2.A09.add(c49070Ng0);
                                    }
                                    c49119Ngq.A0D = c48210Mvz.A0M;
                                    c49119Ngq.A0C = c48210Mvz.A0K;
                                    c49119Ngq.A0B = c48210Mvz.A0J;
                                    c49119Ngq.A02 = c48210Mvz.A03;
                                    if (c49119Ngq.A07 != null) {
                                        C49119Ngq.A01(c49119Ngq, false);
                                        C47661Mm7 c47661Mm74 = c49119Ngq.A07;
                                        c49117Ngo = c49119Ngq;
                                        if (c47661Mm74 == null) {
                                        }
                                        C24750yX.A0O(str2);
                                        throw C0RU.createAndThrow();
                                    }
                                    str2 = "browserMobileConfig";
                                    C24750yX.A0O(str2);
                                    throw C0RU.createAndThrow();
                                }
                                ViewStub viewStub2 = (ViewStub) viewRequireView.requireViewById(R.id._name_removed__res_0x7f0b13ef);
                                C24750yX.A0G(viewStub2, 4);
                                C49117Ngo c49117Ngo2 = new C49117Ngo();
                                c49117Ngo2.A03 = this;
                                c49117Ngo2.A04 = this;
                                c49117Ngo2.A00 = viewStub;
                                c49117Ngo2.A01 = viewStub2;
                                c49117Ngo = c49117Ngo2;
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0X = c49117Ngo;
                            Intent intent11 = this.A08;
                            if (intent11 != null) {
                                intent11.getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_THEME");
                            }
                            Iterator it = this.A0r.iterator();
                            if (it.hasNext()) {
                                it.next();
                                throw AnonymousClass001.A0R("setUpBrowserChromeControllerByTheme");
                            }
                            if (!z3 && !this.A0O.A04() && !this.A0N.A03()) {
                                this.A0X.D3X(C01932._name_removed__res_0x7f1e018b);
                            }
                            View viewRequireView2 = requireView();
                            if (this.A0X == null) {
                                A0P();
                            } else {
                                OZQ ozq6 = this.A0S;
                                if (ozq6 != null && this.A08 != null) {
                                    if (z5) {
                                        MW3 mw33 = this.A0M;
                                        if (mw33 != null) {
                                            Context context7 = this.A07;
                                            Intent intent12 = getIntent();
                                            int intExtra4 = intent12 != null ? intent12.getIntExtra("BrowserLiteIntent.EXTRA_BONDI_FOOTER_COLLAPSE_SPEED", 400) : 400;
                                            getIntent();
                                            viewOnTouchListenerC45174LUs = new ViewOnTouchListenerC45174LUs();
                                            viewOnTouchListenerC45174LUs.A03 = true;
                                            viewOnTouchListenerC45174LUs.A00 = context7;
                                            View viewA042 = AbstractC44811L6q.A04((ViewStub) viewRequireView2.requireViewById(R.id._name_removed__res_0x7f0b036f), C01932._name_removed__res_0x7f1e00ec);
                                            viewOnTouchListenerC45174LUs.A01 = viewA042;
                                            AbstractC44812L6r.A1G(context7);
                                            ImageView imageViewA0Q = AbstractC36436HSr.A0Q(viewA042, R.id._name_removed__res_0x7f0b0365);
                                            InterfaceC44638Kzx interfaceC44638Kzx = mw33.A02;
                                            if (interfaceC44638Kzx != null) {
                                                imageViewA0Q.setOnClickListener(interfaceC44638Kzx.B3D());
                                                imageViewA0Q.setImageDrawable(interfaceC44638Kzx.As5(context7));
                                                imageViewA0Q.setContentDescription(interfaceC44638Kzx.AkF(context7));
                                                imageViewA0Q.setVisibility(0);
                                            }
                                            C41953JsN c41953JsN = new C41953JsN(intExtra4);
                                            MZ0 mz0 = new MZ0();
                                            mz0.A03 = false;
                                            mz0.A04 = false;
                                            mz0.A05 = true;
                                            mz0.A02 = this;
                                            mz0.A01 = ozq6;
                                            mz0.A00 = c41953JsN;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            viewOnTouchListenerC45174LUs.A02 = mz0;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A0W = viewOnTouchListenerC45174LUs;
                                        } else {
                                            str3 = "BwPStaticActionHelper is null but session is BwP";
                                            C18960nH.A0G(__redex_internal_original_name, str3);
                                        }
                                    } else if (z3) {
                                        if (this.A0L != null) {
                                            viewOnTouchListenerC45174LUs = null;
                                            this.A0W = viewOnTouchListenerC45174LUs;
                                        } else {
                                            str3 = "BondiStaticActionHelper is null but bondi is enabled";
                                            C18960nH.A0G(__redex_internal_original_name, str3);
                                        }
                                    }
                                    ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs2 = this.A0W;
                                    if (viewOnTouchListenerC45174LUs2 != null) {
                                        this.A0o.add(viewOnTouchListenerC45174LUs2);
                                        this.A0q.add(viewOnTouchListenerC45174LUs2);
                                        Context context8 = this.A07;
                                        C48210Mvz c48210Mvz3 = this.A0L;
                                        OZ4 oz4 = this.A0X;
                                        Intent intent13 = getIntent();
                                        MW3 mw34 = this.A0M;
                                        C18O.A1N(context8, 1, intent13);
                                        C45180LUy c45180LUy = new C45180LUy();
                                        c45180LUy.A03 = context8;
                                        c45180LUy.A05 = c48210Mvz3;
                                        c45180LUy.A09 = oz4;
                                        c45180LUy.A07 = viewOnTouchListenerC45174LUs2;
                                        c45180LUy.A06 = mw34;
                                        c45180LUy.A00 = context8.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190043) - context8.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
                                        if (c48210Mvz3 != null) {
                                            n14 = c48210Mvz3.A0E;
                                            if (n14 == null) {
                                                str2 = "moreInfoStore";
                                                C24750yX.A0O(str2);
                                                throw C0RU.createAndThrow();
                                            }
                                        } else {
                                            n14 = null;
                                        }
                                        c45180LUy.A08 = n14;
                                        c45180LUy.A01 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                                        c45180LUy.A04 = new GestureDetector(context8, new C45003LIz(AbstractC44810L6p.A0A(AbstractC93754aD.A0l(65552)), c45180LUy, viewOnTouchListenerC45174LUs2, oz4));
                                        c45180LUy.A0A = null;
                                        c45180LUy.A02 = intent13.getIntExtra("BrowserLiteIntent.EXTRA_BONDI_HEADER_FOOTER_ANIMATION_ON_FLING_THRESHOLD", SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A0K = c45180LUy;
                                        this.A0o.add(c45180LUy);
                                        this.A0q.add(c45180LUy);
                                    }
                                }
                            }
                            BrowserLiteGestureDelegateView browserLiteGestureDelegateView = (BrowserLiteGestureDelegateView) viewRequireView.findViewById(R.id._name_removed__res_0x7f0b0300);
                            if (browserLiteGestureDelegateView != null && (browserLiteWrapperView = this.A0d) != null) {
                                OZ4 oz42 = this.A0X;
                                this.A08.getBooleanExtra("extra_is_fragment_mode", false);
                                MOO moo = this.A1O;
                                browserLiteWrapperView.A09 = this;
                                browserLiteWrapperView.A07 = this;
                                browserLiteWrapperView.A08 = oz42;
                                browserLiteWrapperView.A02 = intExtra2;
                                browserLiteWrapperView.A0A = moo;
                                browserLiteWrapperView.A05 = browserLiteWrapperView.findViewById(R.id._name_removed__res_0x7f0b02f5);
                                int iA05 = (int) ((AbstractC36438HSt.A05(browserLiteWrapperView.getContext()) * 0.0f) + 0.5f);
                                browserLiteWrapperView.A01 = iA05;
                                if (browserLiteWrapperView.A02 != 2) {
                                    FragmentActivity activity3 = browserLiteWrapperView.A07.getActivity();
                                    AnonymousClass066.A00(activity3);
                                    int identifier = RedexResourcesCompat.getIdentifier(activity3.getResources(), "status_bar_height", "dimen", "android");
                                    browserLiteWrapperView.A01 = iA05 + (identifier > 0 ? AbstractC36437HSs.A09(activity3, identifier) : 0);
                                }
                                BrowserLiteWrapperView.A00(browserLiteWrapperView);
                                browserLiteWrapperView.setY(0.0f);
                                browserLiteWrapperView.A05.setAlpha(0.0f);
                                BrowserLiteWrapperView browserLiteWrapperView2 = this.A0d;
                                boolean zA1U = AbstractC93754aD.A1U(intExtra2, 2);
                                boolean booleanExtra13 = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_ADJUST_DRAG_DISTANCE", false);
                                boolean booleanExtra14 = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_SHOULD_DISABLE_SWIPE_TO_CLOSE", false);
                                double doubleExtra = this.A08.getDoubleExtra("BrowserLiteIntent.EXTRA_DRAG_TO_CLOSE_THRESHOLD", 1.0d);
                                browserLiteGestureDelegateView.A04 = browserLiteWrapperView2;
                                browserLiteGestureDelegateView.A09 = zA1U;
                                Context context9 = browserLiteGestureDelegateView.getContext();
                                browserLiteGestureDelegateView.A02 = (int) ((10.0f * AbstractC36438HSt.A05(context9)) + 0.5f);
                                browserLiteGestureDelegateView.A03 = new GestureDetector(context9, new C45002LIy(browserLiteGestureDelegateView));
                                browserLiteGestureDelegateView.A08 = booleanExtra14;
                                if (!booleanExtra13) {
                                    doubleExtra = 1.0d;
                                }
                                browserLiteGestureDelegateView.A00 = doubleExtra;
                                BrowserLiteWrapperView browserLiteWrapperView3 = this.A0d;
                                boolean zA1P2 = AnonymousClass001.A1P(intExtra2, 2);
                                BrowserLiteWrapperView.A00(browserLiteWrapperView3);
                                float f = browserLiteWrapperView3.A00;
                                if (zA1P2) {
                                    browserLiteWrapperView3.setY(f);
                                    browserLiteWrapperView3.A05.setAlpha(0.4f);
                                } else {
                                    browserLiteWrapperView3.A02(new DecelerateInterpolator(1.5f), null, f, 300L);
                                }
                            }
                        }
                    }
                    if (this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_DEBUG_OVERLAY_ENABLED", false) && (viewA04 = AbstractC44811L6q.A04((ViewStub) viewRequireView.findViewById(R.id._name_removed__res_0x7f0b0302), C01932._name_removed__res_0x7f1e00cf)) != null) {
                        TextView textView = (TextView) viewA04;
                        this.A0F = textView;
                        N01.A04 = true;
                        textView.bringToFront();
                        this.A0F.setMovementMethod(new ScrollingMovementMethod());
                        n01 = N01.A03;
                        if (n01 == null) {
                            n01 = new N01();
                            N01.A03 = n01;
                        }
                        n01.A00 = this.A0F;
                        NBY.A00(this.A0j, "debug overlay. separate data dir: %s, click source %s", false, getIntent().getStringExtra("iab_click_source"));
                    }
                    this.A1E = true;
                    this.A1F = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_IN_APP_BROWSER_PROFILING_ENABLED", false);
                    this.A15 = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_LOG_FB_TRACKING_REQUEST", false);
                    this.A1T = this.A08.getStringExtra(ECE.A00(275));
                    this.A1T = this.A1T == null ? this.A1T : "NONE";
                    this.A1J = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_SAFE_BROWSING_ENABLED", false);
                    this.A1B = this.A08.getStringExtra("BrowserLiteIntent.EXTRA_STATIC_TITLE_TEXT");
                    AbstractC48721NNh.A00(oy0, "BLF.onActivityCreated.setUpBrowserChromeControllerByTheme_start");
                    if (!this.A10) {
                        Intent intent14 = this.A08;
                        if (intent14 != null) {
                            intent14.getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_THEME");
                        }
                        ViewStub viewStub3 = (ViewStub) viewRequireView.findViewById(R.id._name_removed__res_0x7f0b1208);
                        C24750yX.A0G(viewStub3, 2);
                        MTN mtn = new MTN();
                        mtn.A03 = this;
                        mtn.A02 = this;
                        mtn.A00 = viewStub3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0T = mtn;
                        Iterator it2 = this.A0r.iterator();
                        if (it2.hasNext()) {
                            it2.next();
                            throw AnonymousClass001.A0R("setUpBrowserChromeControllerByTheme");
                        }
                        MTN mtn2 = this.A0T;
                        C24750yX.A0G(mtn2, 0);
                        View viewA043 = AbstractC44811L6q.A04(mtn2.A00, C01932._name_removed__res_0x7f1e0187);
                        C24750yX.A0K(viewA043, "null cannot be cast to non-null type com.facebook.browser.lite.chrome.container.base.AbstractBrowserLiteChrome");
                        AbstractC45006LJm abstractC45006LJm = (AbstractC45006LJm) viewA043;
                        mtn2.A01 = abstractC45006LJm;
                        if (abstractC45006LJm != null) {
                            InterfaceC50550OYb interfaceC50550OYb5 = mtn2.A03;
                            InterfaceC50561OYr interfaceC50561OYr8 = mtn2.A02;
                            DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) abstractC45006LJm;
                            defaultBrowserLiteChrome.A0F = interfaceC50550OYb5;
                            defaultBrowserLiteChrome.A0E = interfaceC50561OYr8;
                            abstractC45006LJm.bringToFront();
                        }
                    }
                    AbstractC48721NNh.A00(oy0, "BLF.onActivityCreated.setUpBrowserChromeControllerByTheme_end");
                    intExtra = this.A08.getIntExtra("BrowserLiteIntent.EXTRA_TOAST_RES_ID", -1);
                    if (intExtra > 0) {
                        A0B(intExtra);
                    }
                    MOO moo2 = this.A1O;
                    arrayList = this.A0o;
                    if (arrayList != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        String strA0g = AbstractC44813L6s.A0g("onActivityCreated", sbA0k);
                        C0CT.A01(1L, strA0g, 537911426);
                        OY0 oy02 = moo2.A00;
                        AbstractC48721NNh.A03(oy02, sbA0k);
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC50584Ob0) it3.next()).onActivityCreated(bundle);
                        }
                        AbstractC48721NNh.A02(oy02, strA0g, sbA0k, 1L);
                    }
                    boolean zA1S = AnonymousClass001.A1S(getIntent().getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_HISTORY_ITEM_ID"));
                    boolean booleanExtra15 = getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_RELOAD_URL_IN_CURRENT_IAB", false);
                    bundle2 = this.mArguments;
                    if (bundle2 != null) {
                        z4 = false;
                    } else if (!zA1S) {
                        z4 = false;
                        if (booleanExtra15) {
                            z4 = true;
                            A0M(bundle2);
                        }
                    }
                    Runnable runnable = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_DISABLE_INIT_EXCEPTION_HANDLING", false) ? new Runnable() { // from class: X.OD4
                        public static final String __redex_internal_original_name = "BrowserLiteFragment$$ExternalSyntheticLambda13";

                        @Override // java.lang.Runnable
                        public final void run() {
                            LLK llk = this;
                            try {
                                LLK.A0C(bundle, llk, z4);
                            } catch (Exception e4) {
                                C18960nH.A0J(LLK.__redex_internal_original_name, "Exception while creating WebView.", e4);
                                C18960nH.A0R(llk.A0j, e4, "Unexpected error");
                                llk.AGL(null);
                            }
                        }
                    } : new Runnable() { // from class: X.OD5
                        public static final String __redex_internal_original_name = "BrowserLiteFragment$$ExternalSyntheticLambda14";

                        @Override // java.lang.Runnable
                        public final void run() throws Exception {
                            LLK.A0C(bundle, this, z4);
                        }
                    };
                    AbstractC44812L6r.A1O(this);
                    runnable.run();
                    ncxA00 = NCX.A00();
                    synchronized (ncxA00) {
                        LinkedList linkedList = ncxA00.A00;
                        Iterator it4 = linkedList.iterator();
                        boolean z13 = false;
                        while (it4.hasNext()) {
                            WeakReference weakReference = (WeakReference) it4.next();
                            if (weakReference.get() == null) {
                                it4.remove();
                            } else if (this == weakReference.get()) {
                                z13 = true;
                            }
                        }
                        if (!z13) {
                            linkedList.addLast(AbstractC93734aB.A1C(this));
                        }
                    }
                    NOT not = this.A0R;
                    NOT.A01(new LUM(this.A0A, not, this.A09.toString()), not);
                    if (A08(this) != num2) {
                        MUl mUl = NKV.A02;
                        if (mUl != null) {
                            Iterator it5 = NNY.A00().A03(ORS.class).iterator();
                            while (it5.hasNext()) {
                                ORS ors = (ORS) it5.next();
                                BaseBundle baseBundle = (BaseBundle) mUl.A05.get("autofill_controller");
                                if (baseBundle != null) {
                                    LV2 lv23 = (LV2) ors;
                                    if (baseBundle.containsKey("mOptOutDomains")) {
                                        Object obj2 = baseBundle.get("mOptOutDomains");
                                        obj2.getClass();
                                        if (obj2 instanceof ConcurrentHashMap) {
                                            ((Map) lv23.A00.A07.A0I.A01).putAll((ConcurrentHashMap) obj2);
                                        }
                                    }
                                    if (baseBundle.containsKey("mDomainAcceptedAutofill")) {
                                        Object obj3 = baseBundle.get("mDomainAcceptedAutofill");
                                        obj3.getClass();
                                        if (obj3 instanceof HashMap) {
                                            C48213Mw2 c48213Mw24 = lv23.A00.A07;
                                            HashMap map2 = (HashMap) obj3;
                                            C24750yX.A0G(c48213Mw24, 0);
                                            C24750yX.A0G(map2, 1);
                                            C46097Lq7 c46097Lq73 = c48213Mw24.A08;
                                            LinkedHashMap linkedHashMapA05 = C05A.A05(c46097Lq73.A04, map2);
                                            C24750yX.A0G(linkedHashMapA05, 0);
                                            c46097Lq73.A04 = linkedHashMapA05;
                                        }
                                    }
                                }
                            }
                        }
                        Handler handler = NKV.A00;
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    }
                    if (this.A0S != null && !this.A0v && bundle != null) {
                        A0T(MJR.A1D, C0RG.A0C);
                    }
                    this.A08.getExtras();
                    Nh3 nh3 = new Nh3();
                    nh3.A00 = C273518x.A00(132760);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A1A = nh3;
                    C47655Mm0 c47655Mm0 = this.A1R;
                    C24750yX.A0G(c47655Mm0, 0);
                    ((M0p) C273418w.A0D(nh3.A00)).A00 = c47655Mm0;
                    AbstractC48721NNh.A00(oy0, "BLF.onActivityCreated_end");
                    C0CT.A00(1L, -1619028133);
                    i = -281484841;
                } else {
                    z3 = true;
                    if (!intent.getBooleanExtra("BrowserLiteIntent.EXTRA_BONDI_ENABLED", false)) {
                    }
                    String stringExtra102 = this.A08.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES");
                    this.A0l = this.A09.toString();
                    if (this.A10) {
                    }
                    if (this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_DEBUG_OVERLAY_ENABLED", false)) {
                        TextView textView2 = (TextView) viewA04;
                        this.A0F = textView2;
                        N01.A04 = true;
                        textView2.bringToFront();
                        this.A0F.setMovementMethod(new ScrollingMovementMethod());
                        n01 = N01.A03;
                        if (n01 == null) {
                        }
                        n01.A00 = this.A0F;
                        NBY.A00(this.A0j, "debug overlay. separate data dir: %s, click source %s", false, getIntent().getStringExtra("iab_click_source"));
                    }
                    this.A1E = true;
                    this.A1F = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_IN_APP_BROWSER_PROFILING_ENABLED", false);
                    this.A15 = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_LOG_FB_TRACKING_REQUEST", false);
                    this.A1T = this.A08.getStringExtra(ECE.A00(275));
                    this.A1T = this.A1T == null ? this.A1T : "NONE";
                    this.A1J = this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_SAFE_BROWSING_ENABLED", false);
                    this.A1B = this.A08.getStringExtra("BrowserLiteIntent.EXTRA_STATIC_TITLE_TEXT");
                    AbstractC48721NNh.A00(oy0, "BLF.onActivityCreated.setUpBrowserChromeControllerByTheme_start");
                    if (!this.A10) {
                    }
                    AbstractC48721NNh.A00(oy0, "BLF.onActivityCreated.setUpBrowserChromeControllerByTheme_end");
                    intExtra = this.A08.getIntExtra("BrowserLiteIntent.EXTRA_TOAST_RES_ID", -1);
                    if (intExtra > 0) {
                    }
                    MOO moo22 = this.A1O;
                    arrayList = this.A0o;
                    if (arrayList != null) {
                    }
                    boolean zA1S2 = AnonymousClass001.A1S(getIntent().getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_HISTORY_ITEM_ID"));
                    boolean booleanExtra152 = getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_RELOAD_URL_IN_CURRENT_IAB", false);
                    bundle2 = this.mArguments;
                    if (bundle2 != null) {
                    }
                    if (this.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_DISABLE_INIT_EXCEPTION_HANDLING", false)) {
                    }
                    AbstractC44812L6r.A1O(this);
                    runnable.run();
                    ncxA00 = NCX.A00();
                    synchronized (ncxA00) {
                    }
                }
            }
        }
        C0DX.A08(i, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0110  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        BrowserLiteWebChromeClient browserLiteWebChromeClientA0E;
        Uri[] result;
        ArrayList arrayListA0t;
        ValueCallback valueCallback;
        Uri uriA06;
        LVK lvkBKL = BKL();
        if (lvkBKL != null && (browserLiteWebChromeClientA0E = lvkBKL.A0E()) != null && (i == 1 || i == 2 || i == 4)) {
            List<Uri> listEmptyList = Collections.emptyList();
            if (i == 1) {
                if (i2 == -1 && intent != null) {
                    Uri data = intent.getData();
                    listEmptyList = Collections.singletonList(data);
                }
                browserLiteWebChromeClientA0E.A04 = null;
                arrayListA0t = AnonymousClass001.A0t();
                for (Uri uri : listEmptyList) {
                    if (uri != null) {
                        try {
                            LLK llk = browserLiteWebChromeClientA0E.A0A;
                            FragmentActivity fragmentActivityRequireActivity = llk.requireActivity();
                            if (SecureFileProvider.A01(fragmentActivityRequireActivity, uri)) {
                                uriA06 = uri;
                            } else {
                                C0MD c0md = new C0MD();
                                c0md.A0B(fragmentActivityRequireActivity, uri);
                                uriA06 = C12190Xj.A01(fragmentActivityRequireActivity).A06(c0md.A0A());
                            }
                            if (SecureFileProvider.A01(llk.requireActivity(), uriA06)) {
                                arrayListA0t.add(uriA06);
                            } else {
                                NBY.A00("BrowserLiteWebChromeClient", AnonymousClass001.A0Z(uri, "File is converted but still not secured from uri = ", AnonymousClass001.A0k()), new Object[0]);
                            }
                        } catch (IOException | SecurityException unused) {
                            NBY.A01.A05(AnonymousClass001.A0Z(uri, "failed to open file from uri = ", AnonymousClass001.A0k()), new Object[0]);
                            arrayListA0t.clear();
                        }
                    }
                }
                if (arrayListA0t.isEmpty()) {
                    MOO moo = browserLiteWebChromeClientA0E.A0F;
                    List list = browserLiteWebChromeClientA0E.A0I;
                    if (list != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        String strA0g = AbstractC44813L6s.A0g("onFilePickerClose", sbA0k);
                        long jA06 = AbstractC44812L6r.A06(strA0g);
                        OY0 oy0 = moo.A00;
                        AbstractC48721NNh.A03(oy0, sbA0k);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC50581Oax) it.next()).onFilePickerClose(arrayListA0t);
                        }
                        AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
                    }
                    if (i == 1) {
                        ValueCallback valueCallback2 = browserLiteWebChromeClientA0E.A06;
                        if (valueCallback2 != null) {
                            valueCallback2.onReceiveValue(arrayListA0t.get(0));
                            browserLiteWebChromeClientA0E.A06 = null;
                        }
                    } else if ((i == 2 || i == 4) && (valueCallback = browserLiteWebChromeClientA0E.A05) != null) {
                        valueCallback.onReceiveValue(arrayListA0t.toArray(new Uri[0]));
                        browserLiteWebChromeClientA0E.A05 = null;
                    }
                } else {
                    ValueCallback valueCallback3 = browserLiteWebChromeClientA0E.A05;
                    if (valueCallback3 != null) {
                        valueCallback3.onReceiveValue(null);
                        browserLiteWebChromeClientA0E.A05 = null;
                    }
                }
            } else {
                if (i == 2) {
                    if (intent == null || intent.getClipData() == null) {
                        result = WebChromeClient.FileChooserParams.parseResult(i2, intent);
                        if (result != null) {
                        }
                    } else {
                        int itemCount = intent.getClipData().getItemCount();
                        result = new Uri[itemCount];
                        for (int i3 = 0; i3 < itemCount; i3++) {
                            result[i3] = intent.getClipData().getItemAt(i3).getUri();
                        }
                    }
                    listEmptyList = Arrays.asList(result);
                } else if (i == 4 && i2 == -1 && (data = browserLiteWebChromeClientA0E.A04) != null) {
                    listEmptyList = Collections.singletonList(data);
                }
                browserLiteWebChromeClientA0E.A04 = null;
                arrayListA0t = AnonymousClass001.A0t();
                while (r12.hasNext()) {
                }
                if (arrayListA0t.isEmpty()) {
                }
            }
        }
        MOO moo2 = this.A1O;
        ArrayList arrayList = this.A0o;
        if (arrayList != null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            String strA0g2 = AbstractC44813L6s.A0g("onActivityResult", sbA0k2);
            long jA062 = AbstractC44812L6r.A06(strA0g2);
            OY0 oy02 = moo2.A00;
            AbstractC48721NNh.A03(oy02, sbA0k2);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
            AbstractC48721NNh.A02(oy02, strA0g2, sbA0k2, jA062);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) throws PackageManager.NameNotFoundException {
        String strA02;
        IABAdsContext iABAdsContext;
        ZonePolicy zonePolicy;
        super.onAttach(context);
        this.A07 = context;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if ((activity.getIntent() == null ? this.A08 : activity.getIntent()) != null) {
                this.A17 = activity.getIntent().getLongExtra("BrowserLiteIntent.HANDLE_INTENT_START_TIME", 0L);
            }
        }
        AbstractC48721NNh.A00(this.A1M, "BLF.onSelfAttached");
        getIntent().setExtrasClassLoader(LLK.class.getClassLoader());
        NBY.A00 = getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_LOGCAT", false);
        this.A0A = getIntent().getBundleExtra("BrowserLiteIntent.EXTRA_TRACKING");
        String strA0A = A0A(this);
        String stringExtra = getIntent().getStringExtra(ECE.A00(103));
        if (stringExtra != null) {
            ZonePolicy[] zonePolicyArrValues = ZonePolicy.values();
            int length = zonePolicyArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    zonePolicy = ZonePolicy.A03;
                    break;
                }
                zonePolicy = zonePolicyArrValues[i];
                if (C24750yX.areEqual(zonePolicy.name(), stringExtra)) {
                    break;
                } else {
                    i++;
                }
            }
            this.A0g = zonePolicy;
        }
        this.A0x = getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_IS_LOGGING_ENABLED", true) && this.A0g == ZonePolicy.A03;
        Bundle bundle = this.A0A;
        new Bundle();
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : C18N.A0G();
        C24750yX.A0G(strA0A, 0);
        bundle2.putString("Tracking.ARG_SESSION_ID", strA0A);
        bundle2.putBoolean("Tracking.ENABLED", this.A0x);
        this.A0A = new Bundle(bundle2);
        getIntent().putExtra("BrowserLiteIntent.EXTRA_TRACKING", this.A0A);
        boolean z = this.A0x;
        C17980lP c17980lP = C17980lP.A00;
        ZonePolicy zonePolicy2 = this.A0g;
        C48408N3o c48408N3o = new C48408N3o();
        c48408N3o.A0R = new ZonedValue(ZonePolicy.A03, "");
        c48408N3o.A0A = 0L;
        c48408N3o.A0M = -1L;
        c48408N3o.A0N = -1L;
        c48408N3o.A0D = -1L;
        c48408N3o.A0E = -1L;
        c48408N3o.A0C = -1L;
        c48408N3o.A0H = -1L;
        c48408N3o.A0J = -1L;
        c48408N3o.A00 = -1;
        c48408N3o.A02 = 9;
        c48408N3o.A03 = 9;
        c48408N3o.A01 = 0;
        c48408N3o.A0K = -1L;
        c48408N3o.A07 = -1;
        c48408N3o.A06 = -1;
        c48408N3o.A0O = -1L;
        c48408N3o.A0F = -1L;
        c48408N3o.A0G = -1L;
        c48408N3o.A0I = -1L;
        c48408N3o.A0j = false;
        c48408N3o.A0h = false;
        c48408N3o.A0i = false;
        c48408N3o.A0l = false;
        c48408N3o.A0B = -1L;
        c48408N3o.A0U = false;
        c48408N3o.A0T = false;
        c48408N3o.A04 = 1;
        c48408N3o.A05 = 1;
        c48408N3o.A0L = -1L;
        c48408N3o.A08 = -1L;
        c48408N3o.A09 = -1L;
        c48408N3o.A0Y = null;
        c48408N3o.A0b = null;
        c48408N3o.A0g = z;
        c48408N3o.A0Q = c17980lP;
        c48408N3o.A0e = AnonymousClass001.A0t();
        c48408N3o.A0f = AnonymousClass001.A0t();
        c48408N3o.A0S = zonePolicy2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0f = c48408N3o;
        this.A0g.A00();
        long jCurrentTimeMillis = System.currentTimeMillis();
        MTM mtm = new MTM();
        mtm.A03 = strA0A;
        mtm.A00 = jCurrentTimeMillis;
        mtm.A02 = new MutableLiveData();
        mtm.A01 = new MutableLiveData();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0J = mtm;
        this.A0U = new C48088MtQ(context, getIntent(), this.A0J);
        A0P();
        this.A0V = new C47031May();
        NOT notA00 = NOT.A00();
        this.A0R = notA00;
        Context applicationContext = this.A07.getApplicationContext();
        notA00.A00++;
        if (notA00.A01 != null) {
            NOT.A01(new LU5(notA00, 1), notA00);
            synchronized (notA00) {
            }
        } else {
            Intent intentA08 = AnonymousClass001.A08("com.facebook.browser.lite.BrowserLiteCallback");
            intentA08.setPackage(applicationContext.getPackageName());
            List<ResolveInfo> listQueryIntentServices = applicationContext.getPackageManager().queryIntentServices(intentA08, 0);
            if (!listQueryIntentServices.isEmpty() && listQueryIntentServices.size() <= 1) {
                HandlerThread handlerThread = new HandlerThread("BrowserLiteCallbacker");
                AbstractC11190Tg.A00(handlerThread);
                notA00.A03 = handlerThread;
                handlerThread.start();
                notA00.A02 = AbstractC36437HSs.A0W(notA00.A03);
                notA00.A05 = new C22I();
                notA00.A01 = new NR7(notA00, 0);
                Intent intent = new Intent(intentA08);
                AbstractC44811L6q.A0u(intent, applicationContext.getPackageName(), ((PackageItemInfo) listQueryIntentServices.get(0).serviceInfo).name);
                applicationContext.bindService(intent, notA00.A01, 513);
            }
        }
        String stringExtra2 = getIntent().getStringExtra("iab_click_source");
        if (context instanceof ORQ) {
            this.A0Q = (ORQ) context;
        }
        this.A0e = new C48159Mut();
        long longExtra = getIntent().getLongExtra(ECE.A00(280), -1L);
        Long lValueOf = Long.valueOf(longExtra);
        if (longExtra == -1) {
            lValueOf = Long.valueOf(getIntent().getLongExtra(AnonymousClass000.A00(178), -1L));
        }
        long jLongValue = lValueOf.longValue();
        C48408N3o c48408N3o2 = this.A0f;
        if (c48408N3o2.A0g) {
            c48408N3o2.A0X = stringExtra2;
            c48408N3o2.A0M = jLongValue;
        }
        if (this.A0x) {
            A0P();
        }
        C48408N3o c48408N3o3 = this.A0f;
        if (c48408N3o3.A0g) {
            c48408N3o3.A0a = strA0A;
        }
        String stringExtra3 = getIntent().getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES");
        Intent intent2 = getIntent();
        if (stringExtra3 == null || (strA02 = AbstractC48728NNx.A02(stringExtra3)) == null) {
            IabCommonTrait iabCommonTraitA00 = AbstractC48728NNx.A00(intent2);
            strA02 = (iabCommonTraitA00 == null || !(iabCommonTraitA00 instanceof IABAdsContext) || (iABAdsContext = (IABAdsContext) iabCommonTraitA00) == null) ? null : iABAdsContext.A0O;
        }
        if (c48408N3o3.A0g) {
            c48408N3o3.A0d = strA02;
        }
        C48408N3o c48408N3o4 = this.A0f;
        if (c48408N3o4.A0g && context != 0) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                long j = packageInfo.firstInstallTime;
                long j2 = packageInfo.lastUpdateTime;
                if (c48408N3o4.A0g) {
                    c48408N3o4.A08 = j;
                    c48408N3o4.A09 = j2;
                }
            } catch (Exception e) {
                C18960nH.A0I("IABEventLogger", "Failed to retrieve app install/update times", e);
            }
        }
        C48408N3o c48408N3o5 = this.A0f;
        if (c48408N3o5.A0g && context != 0) {
            try {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (c48408N3o5.A0g) {
                    c48408N3o5.A0Y = string;
                }
            } catch (Exception e2) {
                C18960nH.A0I("IABEventLogger", "Failed to retrieve device ID", e2);
            }
        }
        this.A0S = (OZQ) this.A0U.A02.A02.getValue();
        int iIntValue = this.A0h.intValue();
        if (iIntValue != 0) {
            A0T(iIntValue == 1 ? MJR.A1N : MJR.A1O, C0RG.A0N);
        }
        MJR mjr = (MJR) getIntent().getSerializableExtra(ECE.A00(261));
        if (mjr == null) {
            mjr = MJR.A0L;
        }
        A0T(mjr, C0RG.A0N);
        IabCommonTrait iabCommonTraitA002 = AbstractC48728NNx.A00(getIntent());
        C48408N3o c48408N3o6 = this.A0f;
        if (c48408N3o6.A0g) {
            c48408N3o6.A0P = iabCommonTraitA002;
            c48408N3o6.A0f = iabCommonTraitA002 != null ? iabCommonTraitA002.AlT() : Arrays.asList(MJC.A0E);
        }
        this.A0a = new C48335MzV();
        C20800qY.A00.A02(AbstractC19630oQ.A6Q, EnumC20320pd.CRITICAL_REPORT, strA0A);
        A0P();
        this.A0y = getIntent().getBooleanExtra("BrowserLiteIntent.IABLoggingExtras.IAB_IS_NON_VIEWABLE_SYSTEM_ENABLED", false);
        AbstractC44812L6r.A1O(this);
        AbstractC44812L6r.A1O(this);
        if (A0P() != null) {
            A0P();
            A0P();
            A0P();
        }
        if (A0P() != null) {
            A0P();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        MOO moo = this.A1O;
        ArrayList arrayList = this.A0o;
        if (arrayList != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("onAttachFragment", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC50584Ob0) it.next()).onAttachFragment(fragment);
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        AbstractC45006LJm abstractC45006LJm;
        DefaultBrowserLiteChrome defaultBrowserLiteChrome;
        C45005LJk c45005LJk;
        super.onConfigurationChanged(configuration);
        if (this.A0S != null && !this.A0v) {
            A0T(MJR.A1C, C0RG.A0C);
        }
        BrowserLiteWrapperView browserLiteWrapperView = this.A0d;
        if (browserLiteWrapperView != null) {
            BrowserLiteWrapperView.A00(browserLiteWrapperView);
            browserLiteWrapperView.setY(browserLiteWrapperView.A00);
            browserLiteWrapperView.A05.setAlpha(0.4f);
        }
        MTN mtn = this.A0T;
        if (mtn == null || (abstractC45006LJm = mtn.A01) == null || (c45005LJk = (defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) abstractC45006LJm).A0D) == null || !c45005LJk.isShowing()) {
            return;
        }
        defaultBrowserLiteChrome.A0D.dismiss();
        defaultBrowserLiteChrome.A0D = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(854155533);
        if (this.A19 == null) {
            this.A19 = new C47029Maw();
        }
        if (A0P() != null) {
            A0P();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36310576950673919L) && this.A19 != null && bundle != null) {
                getContext();
            }
        }
        AbstractC44812L6r.A1O(this);
        C47899Mq9 c47899Mq9 = new C47899Mq9();
        this.A0G = c47899Mq9;
        AbstractC47014Mah.A00().A01(c47899Mq9.A00, "TrimmedHtmlExtractor");
        AbstractC44812L6r.A1O(this);
        AbstractC44812L6r.A1O(this);
        super.onCreate(bundle);
        C0DX.A08(-1374976343, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-578117275);
        AbstractC48721NNh.A00(this.A1M, "BLF.onCreateView");
        AbstractC44812L6r.A1O(this);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e00d1, viewGroup, false);
        C24750yX.A0C(viewInflate);
        this.A0D = viewInflate;
        C0DX.A08(411889245, iA02);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x014e A[SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() {
        OXW oxw;
        boolean z;
        Handler handler;
        M1G m1g;
        String str;
        int iA02 = C0DX.A02(302275037);
        DefaultLifecycleObserver defaultLifecycleObserver = this.A18;
        if (defaultLifecycleObserver != null) {
            ProcessLifecycleOwner.newInstance.getLifecycle().removeObserver(defaultLifecycleObserver);
        }
        NOT not = this.A0R;
        Context applicationContext = this.A07.getApplicationContext();
        if (not.A01 != null) {
            not.A02.post(new OAI(applicationContext, not));
        }
        NCX ncxA00 = NCX.A00();
        synchronized (ncxA00) {
            Iterator it = ncxA00.A00.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() == null || weakReference.get() == this) {
                    it.remove();
                }
            }
        }
        ExecutorService executorService = this.A0s;
        if (executorService != null) {
            executorService.shutdownNow();
            this.A0s = null;
        }
        while (true) {
            Stack stack = this.A1Q;
            if (stack.isEmpty()) {
                if (A0P() != null) {
                    A0P();
                    C1BN.A0A();
                    if (C18N.A1X(C1CO.A08(), 36323887043728210L) && (oxw = this.A1A) != null) {
                        oxw.DHD();
                        this.A1A = null;
                    }
                }
                if (this.A0G != null) {
                    AbstractC47014Mah.A00().A04.remove("TrimmedHtmlExtractor");
                    this.A0G = null;
                }
                super.onDestroy();
                C0DX.A08(1453376115, iA02);
                return;
            }
            LVK lvk = (LVK) stack.pop();
            lvk.A0F = null;
            lvk.A0I = new C49105Ngb();
            if (A08(this) != C0RG.A00) {
                if (stack.isEmpty()) {
                    Integer numA08 = A08(this);
                    boolean z2 = numA08 == C0RG.A0N || numA08 == C0RG.A0C;
                    boolean z3 = !TextUtils.isEmpty((CharSequence) this.A0J.A01.getValue());
                    if (!z2 || (!z3)) {
                        Intent intent = getIntent();
                        String str2 = this.A0k;
                        String str3 = this.A0l;
                        MUl mUl = new MUl();
                        mUl.A05 = AnonymousClass001.A0w();
                        mUl.A02 = null;
                        mUl.A00 = intent;
                        mUl.A01 = lvk;
                        mUl.A03 = str2;
                        mUl.A04 = str3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        mUl.A02 = this.A0i;
                        HashMap map = this.A1S;
                        Iterator itA0t = C18O.A0t(map);
                        while (itA0t.hasNext()) {
                            Object next = itA0t.next();
                            Object obj = map.get(next);
                            if (obj != null) {
                                mUl.A05.put(next, obj);
                            }
                        }
                        Intent intent2 = this.A08;
                        Integer numA082 = A08(this);
                        if (A0P() == null || A0P().A00.getValue() == null) {
                            z = false;
                            Handler handler2 = NKV.A00;
                            boolean booleanExtra = intent2.getBooleanExtra("BrowserLiteIntent.EXTRA_WEBVIEW_HOT_INSTANCE_MEMORY_PRESSURE_ENABLED", false);
                            long longExtra = intent2.getLongExtra("BrowserLiteIntent.EXTRA_WEBVIEW_HOT_INSTANCE_CACHE_TTL", LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                            NKV.A02 = mUl;
                            LVK lvk2 = mUl.A01;
                            Context contextA03 = lvk2.A03();
                            handler = NKV.A00;
                            if (handler == null) {
                                handler = new Handler(contextA03.getApplicationContext().getMainLooper());
                                NKV.A00 = handler;
                            }
                            handler.postDelayed(new RunnableC49973O6k(), longExtra);
                            lvk2.A0C = null;
                            LVJ lvj = (LVJ) lvk2;
                            m1g = lvj.A02;
                            if (m1g == null) {
                                m1g.setDownloadListener(null);
                                lvk2.A0O(new LVH());
                                str = "webView";
                                M1G m1g2 = lvj.A02;
                                if (m1g2 == null) {
                                    break;
                                }
                                m1g2.setWebChromeClient(null);
                                lvk2.A0E = null;
                                lvk2.A0D = null;
                                M1G m1g3 = lvj.A02;
                                if (m1g3 == null) {
                                    break;
                                }
                                m1g3.setOnTouchListener(null);
                                lvk2.A0M = null;
                                lvk2.A0Y = true;
                                WebSettings webSettingsA04 = lvk2.A04();
                                if (!z) {
                                    String userAgentString = webSettingsA04.getUserAgentString();
                                    int iIntValue = numA082.intValue();
                                    MKT mkt = iIntValue != 2 ? iIntValue != 3 ? MKT.HOT_INSTANCE : MKT.FB_ANDROID_HOT_INSTANCE_V2 : MKT.ANDROID_INSTANT_HOT_INSTANCE;
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append(" FBNV/");
                                    String strA0b = AnonymousClass001.A0b(Long.valueOf(mkt.mValue), sbA0k);
                                    if (!userAgentString.endsWith(strA0b)) {
                                        webSettingsA04.setUserAgentString(AbstractC10760Rg.A0Z(userAgentString, strA0b));
                                    }
                                } else if (webSettingsA04 instanceof LJB) {
                                    LJB ljb = (LJB) webSettingsA04;
                                    MYB myb = ljb.A01;
                                    C24750yX.A0G(myb, 2);
                                    int iIntValue2 = numA082.intValue();
                                    myb.A00 = iIntValue2 != 2 ? iIntValue2 != 3 ? MKT.HOT_INSTANCE : MKT.FB_ANDROID_HOT_INSTANCE_V2 : MKT.ANDROID_INSTANT_HOT_INSTANCE;
                                    String strA00 = myb.A00();
                                    C24750yX.A0G(strA00, 0);
                                    ljb.A00.setUserAgentString(strA00);
                                }
                                if (booleanExtra) {
                                    C47660Mm6 c47660Mm6 = NKV.A03;
                                    if (c47660Mm6 == null) {
                                        c47660Mm6 = new C47660Mm6();
                                        NKV.A03 = c47660Mm6;
                                    }
                                    Nl6 nl6 = NKV.A01;
                                    if (nl6 == null) {
                                        NKV.A01 = new Nl6();
                                    } else {
                                        ((AnonymousClass456) C273418w.A0D(c47660Mm6.A00)).DGz(nl6);
                                    }
                                    C47660Mm6 c47660Mm62 = NKV.A03;
                                    Nl6 nl62 = NKV.A01;
                                    C24750yX.A0G(nl62, 0);
                                    ((AnonymousClass456) C273418w.A0D(c47660Mm62.A00)).CmS(nl62);
                                }
                            } else {
                                str = "webView";
                                break;
                            }
                        } else {
                            z = true;
                            if (!((C48216Mw7) A0P().A00.getValue()).A00()) {
                            }
                            Handler handler22 = NKV.A00;
                            boolean booleanExtra2 = intent2.getBooleanExtra("BrowserLiteIntent.EXTRA_WEBVIEW_HOT_INSTANCE_MEMORY_PRESSURE_ENABLED", false);
                            long longExtra2 = intent2.getLongExtra("BrowserLiteIntent.EXTRA_WEBVIEW_HOT_INSTANCE_CACHE_TTL", LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                            NKV.A02 = mUl;
                            LVK lvk22 = mUl.A01;
                            Context contextA032 = lvk22.A03();
                            handler = NKV.A00;
                            if (handler == null) {
                            }
                            handler.postDelayed(new RunnableC49973O6k(), longExtra2);
                            lvk22.A0C = null;
                            LVJ lvj2 = (LVJ) lvk22;
                            m1g = lvj2.A02;
                            if (m1g == null) {
                            }
                        }
                    }
                }
            }
            A0K(lvk);
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(962977713);
        FrameLayout frameLayout = this.A0E;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.A0E = null;
        }
        this.A0D = null;
        MTN mtn = this.A0T;
        if (mtn != null) {
            mtn.A01 = null;
        }
        super.onDestroyView();
        C0DX.A08(-585307556, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(1519663965);
        super.onDetach();
        A0P();
        C0DX.A08(679101474, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0236  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPause() {
        String strA0H;
        IABEvent iABEvent;
        C48408N3o c48408N3o;
        long j;
        int iA02 = C0DX.A02(-1482343754);
        super.onPause();
        LVK lvkBKL = BKL();
        String strA0G = null;
        if (lvkBKL != null) {
            strA0H = lvkBKL.A0H();
            strA0G = lvkBKL.A0G();
        } else {
            strA0H = null;
        }
        NOT not = this.A0R;
        boolean z = this.A0v;
        Bundle bundle = this.A0A;
        C48328MzN c48328MzN = C48328MzN.A02;
        if (c48328MzN == null) {
            c48328MzN = new C48328MzN();
            C48328MzN.A02 = c48328MzN;
        }
        ArrayList arrayList = c48328MzN.A00;
        long[] jArr = new long[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            C24750yX.A0C(obj);
            jArr[i] = AnonymousClass001.A07(obj);
        }
        arrayList.clear();
        NOT.A01(new LUG(bundle, not, this.A0g, strA0H, jArr, z), not);
        C48408N3o c48408N3o2 = this.A0f;
        if (c48408N3o2.A0g) {
            c48408N3o2.A0K = C48408N3o.A00(c48408N3o2);
        }
        this.A0a.A02 = SystemClock.elapsedRealtime();
        ArrayList arrayList2 = this.A0o;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((InterfaceC50584Ob0) it.next()).onPause(this.A0v);
            }
        }
        if (this.A0v) {
            C48408N3o c48408N3o3 = this.A0f;
            if (c48408N3o3.A0g) {
                c48408N3o3.A0O = 0L;
            }
            A0F(this, lvkBKL, true);
            A0P();
            if (!this.A13) {
                C48408N3o c48408N3o4 = this.A0f;
                long j2 = c48408N3o4.A0K;
                if (c48408N3o4.A0g) {
                    c48408N3o4.A0J = j2;
                }
                AbstractC44810L6p.A1C(this, c48408N3o4.A01());
            }
            C48408N3o c48408N3o5 = this.A0f;
            int i2 = this.A02;
            if (c48408N3o5.A0g) {
                c48408N3o5.A00 = i2;
            }
            AbstractC139386fo.A00.set(EnumC139396fp.A04);
            Integer numA08 = A08(this);
            Integer num = C0RG.A00;
            if (numA08 != num) {
                if (A08(this) == C0RG.A0C) {
                    c48408N3o = this.A0f;
                    j = 257;
                } else if (A08(this) == C0RG.A01 || A08(this) == C0RG.A0N) {
                    c48408N3o = this.A0f;
                    j = 1;
                }
                if (c48408N3o.A0g) {
                    c48408N3o.A0O = j;
                }
            }
            C48408N3o c48408N3o6 = this.A0f;
            int size2 = this.A1Q.size();
            if (c48408N3o6.A0g) {
                c48408N3o6.A04 = size2;
            }
            if (A0P() != null) {
                A0P();
            }
            C48408N3o c48408N3o7 = this.A0f;
            LVK lvkBKL2 = BKL();
            String userAgentString = lvkBKL2 != null ? lvkBKL2.A04().getUserAgentString() : null;
            String str = (String) this.A0J.A02.getValue();
            String str2 = (String) this.A0J.A01.getValue();
            long jA00 = this.A0a.A00();
            long j3 = this.A0J.A00;
            if (c48408N3o7.A0g) {
                Parcelable.Creator creator = IABEvent.CREATOR;
                String str3 = c48408N3o7.A0a;
                IabCommonTrait iabCommonTrait = c48408N3o7.A0P;
                List list = c48408N3o7.A0f;
                long j4 = c48408N3o7.A0K;
                long jA002 = C48408N3o.A00(c48408N3o7);
                String str4 = c48408N3o7.A0b;
                long j5 = c48408N3o7.A0M;
                long j6 = c48408N3o7.A0N;
                long j7 = c48408N3o7.A0D;
                long j8 = c48408N3o7.A0H;
                long j9 = c48408N3o7.A0J;
                ArrayList arrayList3 = c48408N3o7.A0e;
                ZonedValue zonedValue = c48408N3o7.A0R;
                String str5 = c48408N3o7.A0X;
                int i3 = c48408N3o7.A00;
                int i4 = c48408N3o7.A02;
                int i5 = c48408N3o7.A03;
                int i6 = c48408N3o7.A01;
                if (str2 != null) {
                    boolean z2 = str2.isEmpty() ? false : true;
                    boolean z3 = c48408N3o7.A0k;
                    long j10 = c48408N3o7.A0O;
                    long j11 = c48408N3o7.A0E;
                    long j12 = c48408N3o7.A0C;
                    boolean z4 = c48408N3o7.A0h;
                    boolean z5 = c48408N3o7.A0i;
                    boolean z6 = c48408N3o7.A0l;
                    long j13 = c48408N3o7.A0B;
                    String str6 = c48408N3o7.A0c;
                    long j14 = c48408N3o7.A0F;
                    long j15 = c48408N3o7.A0G;
                    long j16 = c48408N3o7.A0I;
                    String str7 = c48408N3o7.A0Z;
                    boolean zBooleanValue = c48408N3o7.A0U.booleanValue();
                    boolean zBooleanValue2 = c48408N3o7.A0T.booleanValue();
                    int i7 = c48408N3o7.A04;
                    int i8 = c48408N3o7.A05;
                    long j17 = c48408N3o7.A0L;
                    long j18 = c48408N3o7.A08;
                    long j19 = c48408N3o7.A09;
                    String str8 = c48408N3o7.A0Y;
                    IABWebviewEndEvent iABWebviewEndEvent = new IABWebviewEndEvent(MJe.A0b, str3, j4, jA002);
                    iABWebviewEndEvent.A0R = iabCommonTrait;
                    iABWebviewEndEvent.A0o = list;
                    iABWebviewEndEvent.A0H = j14;
                    iABWebviewEndEvent.A0I = j15;
                    iABWebviewEndEvent.A0K = j16;
                    iABWebviewEndEvent.A0e = str4;
                    iABWebviewEndEvent.A0W = userAgentString;
                    iABWebviewEndEvent.A0j = null;
                    iABWebviewEndEvent.A0f = null;
                    iABWebviewEndEvent.A0O = j5;
                    iABWebviewEndEvent.A0P = j6;
                    iABWebviewEndEvent.A0B = j3;
                    iABWebviewEndEvent.A0N = -1L;
                    iABWebviewEndEvent.A0F = j7;
                    iABWebviewEndEvent.A0J = j8;
                    iABWebviewEndEvent.A0L = j9;
                    iABWebviewEndEvent.A0A = j4;
                    iABWebviewEndEvent.A0k = arrayList3;
                    if (zonedValue == null) {
                        zonedValue = new ZonedValue(ZonePolicy.A03, "");
                    }
                    iABWebviewEndEvent.A0S = zonedValue;
                    iABWebviewEndEvent.A0d = str;
                    iABWebviewEndEvent.A0X = str5;
                    iABWebviewEndEvent.A01 = i3;
                    iABWebviewEndEvent.A04 = i4;
                    iABWebviewEndEvent.A05 = i5;
                    iABWebviewEndEvent.A02 = i6;
                    iABWebviewEndEvent.A0w = z2;
                    iABWebviewEndEvent.A0Y = str2;
                    iABWebviewEndEvent.A0y = z3;
                    iABWebviewEndEvent.A0Q = j10;
                    iABWebviewEndEvent.A0u = false;
                    iABWebviewEndEvent.A0a = null;
                    iABWebviewEndEvent.A0b = null;
                    iABWebviewEndEvent.A0G = j11;
                    iABWebviewEndEvent.A0E = j12;
                    iABWebviewEndEvent.A0s = z4;
                    iABWebviewEndEvent.A0t = z5;
                    iABWebviewEndEvent.A0v = false;
                    iABWebviewEndEvent.A0q = z6;
                    iABWebviewEndEvent.A0D = j13;
                    iABWebviewEndEvent.A0h = str6;
                    iABWebviewEndEvent.A0z = false;
                    iABWebviewEndEvent.A0x = false;
                    iABWebviewEndEvent.A0p = AnonymousClass001.A0t();
                    iABWebviewEndEvent.A0V = null;
                    iABWebviewEndEvent.A0U = null;
                    iABWebviewEndEvent.A0T = null;
                    iABWebviewEndEvent.A0n = null;
                    iABWebviewEndEvent.A0c = str7;
                    iABWebviewEndEvent.A10 = zBooleanValue;
                    iABWebviewEndEvent.A0r = zBooleanValue2;
                    iABWebviewEndEvent.A06 = i7;
                    iABWebviewEndEvent.A07 = i8;
                    iABWebviewEndEvent.A03 = 0;
                    iABWebviewEndEvent.A00 = 0;
                    iABWebviewEndEvent.A0M = j17;
                    iABWebviewEndEvent.A0C = jA00;
                    iABWebviewEndEvent.A0i = null;
                    iABWebviewEndEvent.A0g = null;
                    iABWebviewEndEvent.A0l = null;
                    iABWebviewEndEvent.A0m = null;
                    iABWebviewEndEvent.A08 = j18;
                    iABWebviewEndEvent.A09 = j19;
                    iABWebviewEndEvent.A0Z = str8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iABEvent = iABWebviewEndEvent;
                }
            } else {
                iABEvent = IABEvent.A04;
            }
            AbstractC44810L6p.A1C(this, iABEvent);
            A0H(this, true);
            NOT not2 = this.A0R;
            HashMap mapA0w = AnonymousClass001.A0w();
            Intent intent = getIntent();
            mapA0w.put(C18M.A00(594), Integer.valueOf(this.A02));
            mapA0w.put("total_navigation_number", Integer.valueOf(this.A05));
            mapA0w.put("same_domain_navigation_number", Integer.valueOf(this.A04));
            mapA0w.put("number_scrolls", Integer.valueOf(this.A1N.A00));
            mapA0w.put("EXTRA_HOT_INSTANCE_WILL_BE_USED", Boolean.valueOf(AbstractC93744aC.A1X(A08(this), num)));
            Bundle extras = intent.getExtras();
            if (extras != null) {
                mapA0w.put("EXTRA_REFERENCE_ID", extras.getString("EXTRA_REFERENCE_ID"));
            }
            NOT.A01(new LUF(this.A0A, not2, this.A0g, strA0H, strA0G, mapA0w), not2);
        }
        NOT not3 = this.A0R;
        NOT.A01(new LUK(this.A07.getApplicationContext(), not3), not3);
        OXW oxw = this.A1A;
        if (oxw != null) {
            oxw.DDO();
        }
        C0DX.A08(1501722259, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(858974070);
        super.onResume();
        BrowserLiteWrapperView browserLiteWrapperView = this.A0d;
        if (browserLiteWrapperView != null) {
            BrowserLiteWrapperView.A00(browserLiteWrapperView);
            browserLiteWrapperView.setY(browserLiteWrapperView.A00);
            browserLiteWrapperView.A05.setAlpha(0.4f);
        }
        Intent intentA03 = this.A08;
        if (intentA03 == null) {
            intentA03 = AbstractC76803hP.A03();
        }
        this.A0O = C48706NLt.A00(intentA03);
        Intent intentA032 = this.A08;
        if (intentA032 == null) {
            intentA032 = AbstractC76803hP.A03();
        }
        this.A0N = NG3.A00(intentA032);
        Intent intentA033 = this.A08;
        if (intentA033 == null) {
            intentA033 = AbstractC76803hP.A03();
        }
        C48125MuD c48125MuDA04 = C48125MuD.A05;
        if (c48125MuDA04 == null) {
            c48125MuDA04 = A04(intentA033);
            C48125MuD.A05 = c48125MuDA04;
        }
        if (C48125MuD.A04 != intentA033.hashCode()) {
            c48125MuDA04 = A04(intentA033);
            C48125MuD.A05 = c48125MuDA04;
        }
        this.A0P = c48125MuDA04;
        NOT not = this.A0R;
        NOT.A01(new LU8(this.A08.getBundleExtra("BrowserLiteIntent.EXTRA_TRACKING"), not, this.A0g, this.A0l), not);
        C48408N3o c48408N3o = this.A0f;
        if (c48408N3o.A0g) {
            long j = c48408N3o.A0K;
            if (j != -1) {
                c48408N3o.A0e.add(AnonymousClass001.A0v(Arrays.asList(Long.valueOf(j), Long.valueOf(C48408N3o.A00(c48408N3o)))));
            }
        }
        C48335MzV c48335MzV = this.A0a;
        long j2 = c48335MzV.A02;
        if (j2 != -1) {
            c48335MzV.A00 += SystemClock.elapsedRealtime() - j2;
            c48335MzV.A02 = -1L;
        }
        LVK lvkBKL = BKL();
        if (lvkBKL != null) {
            LVJ lvj = (LVJ) lvkBKL;
            M1G m1g = lvj.A02;
            if (m1g != null) {
                m1g.onResume();
                M1G m1g2 = lvj.A02;
                if (m1g2 != null) {
                    m1g2.resumeTimers();
                }
            }
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        if (this.A1I) {
            N7R.A00(new O7H(this));
            this.A1I = false;
        }
        ArrayList arrayList = this.A0o;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC50584Ob0) it.next()).onResume();
            }
        }
        OXW oxw = this.A1A;
        if (oxw != null) {
            oxw.DCj();
        }
        C0DX.A08(-1537495745, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Stack stack;
        if (this.A0S != null && !this.A0v) {
            A0T(MJR.A1E, C0RG.A0C);
        }
        if (A0P() != null) {
            A0P();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36310576950673919L) && this.A19 != null) {
                int i = 0;
                while (true) {
                    stack = this.A1Q;
                    if (i >= stack.size()) {
                        break;
                    }
                    Bundle bundleA0G = C18N.A0G();
                    ((AbstractC46992MZn) stack.get(i)).A0A(bundleA0G);
                    bundle.putBundle(AbstractC10760Rg.A0V("web_view_", i), bundleA0G);
                    i++;
                }
                bundle.putInt("web_view_number", stack.size());
                getContext();
            }
        }
        if (A0P() != null) {
            A0P();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36310576950673919L) && this.A19 == null) {
                C18960nH.A0G(this.A0j, "big bundle save/restore enabled but big bundle is null");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        Intent intent;
        int iA02 = C0DX.A02(-745114919);
        super.onAttach(activity);
        this.A07 = activity;
        if (activity.getIntent() == null) {
            intent = this.A08;
        } else {
            intent = activity.getIntent();
        }
        if (intent != null) {
            this.A17 = activity.getIntent().getLongExtra("BrowserLiteIntent.HANDLE_INTENT_START_TIME", 0L);
        }
        C0DX.A08(787829324, iA02);
    }
}

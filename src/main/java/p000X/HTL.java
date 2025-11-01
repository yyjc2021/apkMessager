package p000X;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.Preference;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.dextricks.Constants;
import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.viewer.communityhighlights.model.CommunityHighlightsMediaViewerArgs;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.quicksnap.usecase.MsgrQuicksnapMarkDeletedUsecase;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.search.SearchEditText;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.note.p096ui.consumption.reactions.NotesReactionsManager;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.stickers.model.Sticker;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.widget.listview.BetterListView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.WeakReference;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HTL extends C4MP {

    /* renamed from: $t */
    public final int f2104$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HTL(C45U c45u, int i) {
        super(c45u);
        this.f2104$t = i;
    }

    public static void A00(InterfaceC44416KwK interfaceC44416KwK, C40308J9d c40308J9d, ImmutableMap immutableMap, Object obj, Object obj2) {
        c40308J9d.A00(interfaceC44416KwK, (InterfaceC44416KwK) immutableMap.get(obj), obj2);
    }

    public static void A01(C40308J9d c40308J9d, ImmutableMap immutableMap, Object obj, Object obj2, Object obj3) {
        c40308J9d.A00((InterfaceC44416KwK) immutableMap.get(obj), (InterfaceC44416KwK) immutableMap.get(obj2), obj3);
    }

    public J6L A02(Context context, Bundle bundle) {
        AbstractC272018e.A0F(this);
        try {
            J6L j6l = new J6L();
            j6l.A06 = AbstractC272018e.A0A(404);
            j6l.A08 = AbstractC272018e.A0A(359);
            j6l.A05 = AbstractC272018e.A0A(403);
            j6l.A03 = AbstractC93744aC.A0G();
            j6l.A00 = context;
            j6l.A04 = AbstractC272018e.A0B(context, 312);
            j6l.A02 = (MVW) AbstractC272018e.A07(context, 131539);
            j6l.A01 = bundle;
            j6l.A07 = C28961Hb.A00(C272118f.A02(376), AbstractC272018e.A0A(311));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return j6l;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C48189Mvb A03(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C48189Mvb c48189Mvb = new C48189Mvb();
            c48189Mvb.A05 = C271918d.A00(131777);
            c48189Mvb.A00 = FbInjector.A00();
            c48189Mvb.A06 = C271818c.A00(131140);
            c48189Mvb.A04 = AbstractC93744aC.A0G();
            c48189Mvb.A03 = (C40370JBn) AbstractC272018e.A05(115506);
            c48189Mvb.A01 = context;
            c48189Mvb.A02 = fbUserSession;
            c48189Mvb.A07 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c48189Mvb;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C36748Hcc A04(View view) {
        AbstractC272018e.A0F(this);
        try {
            C36748Hcc c36748Hcc = new C36748Hcc();
            c36748Hcc.A06 = AnonymousClass001.A0x();
            C113465Tw c113465Tw = (C113465Tw) C272118f.A01(67306);
            c36748Hcc.A00 = view;
            C39028If0 c39028If0 = new C39028If0(c36748Hcc);
            C113475Ty c113475Ty = new C113475Ty(c113465Tw);
            C865641e c865641e = C36748Hcc.A08;
            c113475Ty.A09(c865641e);
            c113475Ty.A02 = 0.3d;
            c113475Ty.A00 = 0.3d;
            c113475Ty.A0A(c39028If0);
            c36748Hcc.A03 = c113475Ty;
            C113475Ty c113475Ty2 = new C113475Ty(c113465Tw);
            c113475Ty2.A09(c865641e);
            c113475Ty2.A02 = 0.3d;
            c113475Ty2.A00 = 0.3d;
            c113475Ty2.A0A(c39028If0);
            c36748Hcc.A04 = c113475Ty2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c36748Hcc;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C37038HhX A05(Cursor cursor) {
        AbstractC272018e.A0F(this);
        try {
            return new C37038HhX(cursor);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C46946MXn A06(FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C46946MXn c46946MXn = new C46946MXn();
            c46946MXn.A01 = C271818c.A00(16424);
            c46946MXn.A04 = AbstractC93744aC.A0F();
            c46946MXn.A02 = C271918d.A00(49611);
            c46946MXn.A00 = fbUserSession;
            c46946MXn.A03 = AbstractC93734aB.A0L(fbUserSession, 49192);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46946MXn;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C57271Sk4 A07(Context context, FbUserSession fbUserSession, OWC owc, String str) {
        AbstractC272018e.A0F(this);
        try {
            C57271Sk4 c57271Sk4 = new C57271Sk4();
            c57271Sk4.A05 = C0RG.A00;
            c57271Sk4.A00 = -1L;
            c57271Sk4.A07 = AnonymousClass001.A0t();
            c57271Sk4.A01 = context;
            c57271Sk4.A02 = fbUserSession;
            C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 163949);
            Preconditions.checkNotNull(str);
            c57271Sk4.A06 = str;
            Preconditions.checkNotNull(owc);
            c57271Sk4.A03 = owc;
            c57271Sk4.A04 = c271918dA0J;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c57271Sk4;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x022b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x022f, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C36477HUt A08(Context context, String str) {
        Integer num;
        AbstractC272018e.A0F(this);
        try {
            C36477HUt c36477HUt = new C36477HUt();
            C271818c c271818cA00 = C271818c.A00(131128);
            c36477HUt.A0I = C271818c.A00(65750);
            c36477HUt.A0J = C271818c.A00(67182);
            c36477HUt.A0H = C271818c.A00(115503);
            c36477HUt.A0U = false;
            c36477HUt.A01 = 100;
            c36477HUt.A03 = context;
            ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
            HTL htlA0s = AbstractC36435HSq.A0s(401);
            C41698Jm0 c41698Jm0 = (C41698Jm0) C272118f.A01(115502);
            C27801Bb c27801BbA0U = ECF.A0U(context, 49668);
            C36474HUq c36474HUq = (C36474HUq) C272118f.A01(114888);
            C271818c c271818cA002 = C271818c.A00(65725);
            C40379JBw c40379JBw = (C40379JBw) C272118f.A01(114887);
            Looper looper = (Looper) AbstractC272018e.A05(16401);
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            AbstractC272018e.A0F(htlA0s);
            K5D k5d = new K5D();
            k5d.A02 = fbUserSessionA0N;
            C36474HUq c36474HUq2 = (C36474HUq) C272118f.A01(114888);
            C40379JBw c40379JBw2 = (C40379JBw) C272118f.A01(114887);
            C58443TFz c58443TFz = (C58443TFz) AbstractC272018e.A05(164005);
            k5d.A05 = c58443TFz;
            c58443TFz.A02 = k5d;
            k5d.A04 = c36474HUq2;
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            k5d.A06 = interfaceC90164IoA08;
            k5d.A03 = c40379JBw2;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            k5d.A00 = mobileConfigUnsafeContext.AxI(36593971765577631L);
            mobileConfigUnsafeContext.AxI(36593971765643168L);
            k5d.A01 = 0L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c36477HUt.A04 = k5d;
            c36477HUt.A0S = executorService;
            C58443TFz c58443TFz2 = (C58443TFz) AbstractC272018e.A05(164005);
            c36477HUt.A0F = c58443TFz2;
            c58443TFz2.A02 = c36477HUt;
            c36477HUt.A05 = c41698Jm0;
            c36477HUt.A0K = c27801BbA0U;
            c36477HUt.A0E = c36474HUq;
            c36477HUt.A0G = c271818cA002;
            c36477HUt.A0D = c40379JBw;
            c36477HUt.A06 = new C41635Jkq(looper, fbUserSessionA0N, c36477HUt, c36474HUq, C18N.A1X(C1CO.A08(), 36314584142848577L));
            c36477HUt.A0C = new C40893JWw();
            c36477HUt.A0B = new C40893JWw();
            String strA0v = C18N.A0v(C1CO.A08(), 36875274943529480L);
            int iIntValue = 0;
            if (strA0v != null && !strA0v.isEmpty()) {
                C0SJ c0sj = new C0SJ(0);
                for (String str2 : strA0v.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
                    String[] strArrSplit = str2.split(":");
                    if (strArrSplit.length == 2) {
                        try {
                            c0sj.put(strArrSplit[0], Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                if (c0sj.containsKey(str) && (num = (Integer) c0sj.get(str)) != null) {
                    iIntValue = num.intValue();
                }
            }
            c36477HUt.A00 = iIntValue;
            c36477HUt.A0A = new HUY(fbUserSessionA0N, c36477HUt);
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c271818cA00.get();
            int i = c36477HUt.A00;
            HUX hux = new HUX();
            hux.A02 = C271818c.A00(16795);
            hux.A03 = lightweightQuickPerformanceLogger;
            hux.A00 = 15990790;
            hux.A06 = false;
            hux.A05 = str;
            hux.A01 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c36477HUt.A09 = hux;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = (LightweightQuickPerformanceLogger) c271818cA00.get();
            int i2 = c36477HUt.A00;
            HUX hux2 = new HUX();
            hux2.A02 = C271818c.A00(16795);
            hux2.A03 = lightweightQuickPerformanceLogger2;
            hux2.A00 = 15990793;
            hux2.A06 = false;
            hux2.A05 = str;
            hux2.A01 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c36477HUt.A08 = hux2;
            c36477HUt.A0P = AnonymousClass001.A0w();
            c36477HUt.A0O = AnonymousClass001.A0w();
            c36477HUt.A0Q = AnonymousClass001.A0w();
            c36477HUt.A0N = AnonymousClass001.A0w();
            c36477HUt.A0R = AnonymousClass001.A0w();
            c36477HUt.A07 = new JTE(c36477HUt);
            boolean z = (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0;
            JTE jte = c36477HUt.A07;
            jte.A01 = z;
            if (AbstractC12590aM.A02("dalvik.vm.usejit").equals("true")) {
                jte.A02 = true;
            } else {
                jte.A02 = false;
            }
            if (AbstractC12590aM.A02("dalvik.vm.usejitprofiles").equals("true")) {
                jte.A03 = true;
            } else {
                jte.A03 = false;
            }
            jte.A00 = AbstractC12590aM.A02("pm.dexopt.bg-dexopt");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c36477HUt;
        } finally {
        }
    }

    public EffectActivity A09(Context context, FbUserSession fbUserSession, EffectItem effectItem, String str, String str2, String str3, String str4, String str5) {
        AbstractC272018e.A0F(this);
        try {
            EffectActivity effectActivity = new EffectActivity(str, str3, new C43285KcF(str4, str5));
            effectActivity.A05 = ECG.A0B();
            effectActivity.A03 = C271818c.A00(16414);
            effectActivity.A04 = AbstractC93744aC.A0G();
            effectActivity.A0A = false;
            effectActivity.A01 = fbUserSession;
            effectActivity.A00 = context;
            C175488Hc c175488Hc = (C175488Hc) C1C7.A04(fbUserSession, 67691);
            effectActivity.A08 = str2;
            effectActivity.A09 = AnonymousClass001.A0w();
            C200379e8 c200379e8 = new C200379e8();
            c200379e8.A01 = AnonymousClass001.A0x();
            c200379e8.A00 = AnonymousClass001.A0x();
            c200379e8.A03 = AnonymousClass001.A0x();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            effectActivity.A02 = c200379e8;
            Preconditions.checkArgument(c175488Hc.A0C(effectItem), "Effect should be downloaded and usable to create effect activity obj");
            effectActivity.A06 = effectItem;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return effectActivity;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C34820Gfu A0A(Context context, String str) {
        AbstractC272018e.A0F(this);
        try {
            return new C34820Gfu(context, str);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C37905Hzv A0B(Context context) {
        AbstractC272018e.A0F(this);
        try {
            C37905Hzv c37905Hzv = new C37905Hzv(context);
            c37905Hzv.A05 = C0RG.A00;
            c37905Hzv.A06 = false;
            c37905Hzv.A02 = K09.A00(c37905Hzv, 26);
            c37905Hzv.A01 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c37905Hzv;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40237J6a A0C(Context context, String str, String str2, String str3, UUID uuid, int i) {
        AbstractC272018e.A0F(this);
        try {
            C40237J6a c40237J6a = new C40237J6a();
            c40237J6a.A03 = (FbDataConnectionManager) C272118f.A01(16831);
            c40237J6a.A06 = C271818c.A00(65723);
            c40237J6a.A04 = AbstractC93744aC.A0H();
            c40237J6a.A05 = C271818c.A00(131128);
            c40237J6a.A02 = context;
            c40237J6a.A01 = context;
            c40237J6a.A07 = ECF.A0U(context, 131208);
            c40237J6a.A0B = str;
            c40237J6a.A0D = uuid;
            c40237J6a.A08 = str2;
            c40237J6a.A09 = str3;
            c40237J6a.A0A = "3.0.0";
            c40237J6a.A0C = new ConcurrentHashMap();
            c40237J6a.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40237J6a;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public IRT A0D(C4D5 c4d5) {
        AbstractC272018e.A0F(this);
        try {
            IRT irt = new IRT();
            C273418w c273418wA00 = C273518x.A00(115505);
            irt.A00 = c273418wA00;
            C145346qT c145346qT = (C145346qT) C273418w.A0D(c273418wA00);
            C24750yX.A0G(c145346qT, 2);
            C42323K3c c42323K3c = new C42323K3c();
            c42323K3c.A01 = c4d5;
            c42323K3c.A00 = c145346qT;
            c42323K3c.A02 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            irt.A01 = c42323K3c;
            ((C145346qT) C273418w.A0D(irt.A00)).A00(c42323K3c);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return irt;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C49363Nmn A0E(Context context, FbUserSession fbUserSession, ViewerContext viewerContext, PaginableList paginableList) {
        AbstractC272018e.A0F(this);
        try {
            C49363Nmn c49363Nmn = new C49363Nmn();
            c49363Nmn.A04 = C271818c.A00(16414);
            c49363Nmn.A01 = fbUserSession;
            c49363Nmn.A00 = context;
            c49363Nmn.A05 = AbstractC22352AkD.A0J(context, 98731);
            c49363Nmn.A03 = paginableList;
            c49363Nmn.A02 = viewerContext;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c49363Nmn;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public NNZ A0F(Activity activity, FbUserSession fbUserSession, OZR ozr, Integer num, Integer num2, String str, String str2, String str3) {
        String strA00 = AbstractC44809L6o.A00(181);
        AbstractC272018e.A0F(this);
        try {
            NNZ nnz = new NNZ();
            nnz.A01 = FbInjector.A00();
            nnz.A05 = C271818c.A00(16962);
            nnz.A0I = AnonymousClass001.A0w();
            nnz.A06 = AbstractC93744aC.A0F();
            nnz.A07 = C271918d.A00(135);
            nnz.A08 = C271818c.A00(114698);
            nnz.A04 = C271918d.A00(132363);
            nnz.A0B = null;
            nnz.A02 = fbUserSession;
            nnz.A03 = AbstractC22352AkD.A0J(activity, 114784);
            nnz.A0H = str;
            nnz.A09 = ozr;
            nnz.A00 = activity;
            nnz.A0E = str2;
            nnz.A0C = num;
            nnz.A0D = num2;
            nnz.A0F = strA00;
            nnz.A0G = str3;
            nnz.A0A = str.endsWith("@gmail.com") ^ true ? num == C0RG.A15 ? new IY1() : new IY0() : new C38762IXz();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return nnz;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public N2V A0G(FragmentActivity fragmentActivity, Integer num) {
        AbstractC272018e.A0F(this);
        try {
            N2V n2v = new N2V();
            n2v.A02 = (JKF) C272118f.A01(114736);
            n2v.A03 = AbstractC93744aC.A0F();
            n2v.A01 = (C48300Mys) AbstractC272018e.A05(115510);
            n2v.A05 = ECG.A0M();
            n2v.A04 = C271918d.A00(115364);
            n2v.A00 = fragmentActivity;
            n2v.A07 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return n2v;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C125665vm A0H(Context context, FbUserSession fbUserSession, SingleMontageAd singleMontageAd, int i) {
        AbstractC272018e.A0F(this);
        try {
            C125665vm c125665vm = new C125665vm();
            c125665vm.A0L = (InterfaceC77103i2) C272118f.A01(66287);
            Context contextA00 = FbInjector.A00();
            c125665vm.A04 = contextA00;
            c125665vm.A0E = (C113595Um) C272118f.A01(67301);
            c125665vm.A0K = (FiJ) AbstractC272018e.A05(101261);
            c125665vm.A0F = C271818c.A00(101182);
            c125665vm.A08 = new EOF(c125665vm, 0);
            c125665vm.A09 = new EOF(c125665vm, 1);
            c125665vm.A07 = new EOF(c125665vm, 2);
            c125665vm.A0D = fbUserSession;
            c125665vm.A0J = new C40891JWu(fbUserSession, context);
            c125665vm.A00 = ((MontageAdsMediaInfo) singleMontageAd.A04.get(i)).A01;
            c125665vm.A0O = false;
            c125665vm.A0I = singleMontageAd;
            c125665vm.A0A = new GestureDetector(contextA00, new EOK(fbUserSession, c125665vm));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c125665vm;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C32167F3h A0I(Context context, FbUserSession fbUserSession, C0M4 c0m4, C101074nl c101074nl, GQd gQd) {
        AbstractC272018e.A0F(this);
        try {
            C32167F3h c32167F3h = new C32167F3h("TincanCacheServiceHandler");
            c32167F3h.A03 = C271818c.A00(114737);
            c32167F3h.A05 = C271918d.A00(99882);
            c32167F3h.A08 = C271918d.A00(99883);
            c32167F3h.A07 = C271818c.A00(16587);
            c32167F3h.A09 = C271818c.A00(114865);
            c32167F3h.A06 = C271818c.A00(69405);
            c32167F3h.A0C = C271918d.A00(100328);
            c32167F3h.A04 = C271918d.A00(16420);
            c32167F3h.A0D = C271818c.A00(49466);
            c32167F3h.A00 = context;
            c32167F3h.A0A = AbstractC22352AkD.A0J(context, 100331);
            c32167F3h.A0B = AbstractC22352AkD.A0J(context, 67092);
            c32167F3h.A01 = fbUserSession;
            c32167F3h.A0F = c101074nl;
            c32167F3h.A0E = c101074nl.A0D;
            c32167F3h.A0G = gQd;
            c32167F3h.A02 = c0m4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32167F3h;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C37512Hs7 A0J(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        AbstractC272018e.A0F(this);
        try {
            C18P.A1I(fbUserSession, migColorScheme);
            C37512Hs7 c37512Hs7 = new C37512Hs7();
            c37512Hs7.A00 = fbUserSession;
            c37512Hs7.A07 = migColorScheme;
            c37512Hs7.A03 = (C40723JPr) AbstractC272018e.A05(115476);
            c37512Hs7.A02 = (JDQ) AbstractC272018e.A05(115475);
            c37512Hs7.A05 = (C40610JLb) AbstractC272018e.A05(115471);
            c37512Hs7.A06 = (KB0) AbstractC272018e.A05(115472);
            c37512Hs7.A01 = C273318u.A00(147734);
            c37512Hs7.A09 = AnonymousClass001.A0t();
            c37512Hs7.A08 = AnonymousClass001.A0t();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c37512Hs7;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public J54 A0K(FbUserSession fbUserSession, InterfaceC44269Ktq interfaceC44269Ktq, InterfaceC161457h9 interfaceC161457h9) {
        AbstractC272018e.A0F(this);
        try {
            C18P.A1J(fbUserSession, interfaceC161457h9);
            J54 j54 = new J54();
            j54.A00 = fbUserSession;
            j54.A01 = interfaceC44269Ktq;
            j54.A03 = interfaceC161457h9;
            j54.A02 = (C41571Jjn) AbstractC272018e.A05(115470);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return j54;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40261pM A0L(Context context, FbUserSession fbUserSession, Integer num) {
        AbstractC272018e.A0F(this);
        try {
            C40261pM c40261pM = new C40261pM(null);
            c40261pM.A06 = C271818c.A00(66247);
            c40261pM.A07 = C271818c.A00(49449);
            c40261pM.A0C = C271918d.A00(82099);
            c40261pM.A08 = C271918d.A00(82098);
            c40261pM.A04 = C271818c.A00(67797);
            c40261pM.A0A = C271818c.A00(67118);
            c40261pM.A0B = AbstractC93734aB.A0b();
            Integer num2 = C0RG.A00;
            c40261pM.A0H = num2;
            c40261pM.A0J = num2;
            c40261pM.A0I = num2;
            c40261pM.A0K = "error";
            c40261pM.A0D = new C4J9() { // from class: X.1pc
                public C40421pc() {
                }

                @Override // p000X.C4J9
                public void C8M(C23N c23n, C23M c23m, String str) {
                    int size;
                    String strAYw;
                    Integer num3;
                    Integer num4;
                    C40261pM c40261pM2 = c40261pM;
                    FbUserSession fbUserSession2 = c40261pM2.A02;
                    String strA00 = AbstractC120495m6.A00(c40261pM2.A0J);
                    Integer num5 = c40261pM2.A0G;
                    Integer num6 = C0RG.A01;
                    if (num5 == num6 && (num3 = c40261pM2.A0H) != (num4 = C0RG.A00)) {
                        StringBuilder sbA0o = AnonymousClass001.A0o(AbstractC120495m6.A00(num3));
                        sbA0o.append("->");
                        sbA0o.append(AbstractC120495m6.A00(num4));
                        sbA0o.append("; hide_reason=");
                        C40261pM.A02(c40261pM2, str, sbA0o);
                    }
                    Integer num7 = C0RG.A00;
                    C40261pM.A00(fbUserSession2, c40261pM2, num7);
                    c40261pM2.A0J = num7;
                    ((C4LP) c40261pM2).A00.A05(c40261pM2);
                    C40191pC c40191pC = ((C4LP) c40261pM2).A00;
                    synchronized (c40191pC) {
                        size = c40191pC.A07.size();
                    }
                    if (((C4LP) c40261pM2).A00.A02() != null) {
                        strAYw = ((C4LP) c40261pM2).A00.A02().AYw();
                        Preconditions.checkNotNull(strAYw);
                    } else {
                        strAYw = "none";
                    }
                    C1W8 c1w8 = (C1W8) c40261pM2.A04.get();
                    Integer num8 = c40261pM2.A0G;
                    c1w8.A04(fbUserSession2, AbstractC120485m5.A00(num8), str, c23m.name(), c23n.name(), strA00, strAYw, size);
                    ((C123635rw) c40261pM2.A07.get()).A01(num8, num7);
                    if (num8 == num6) {
                        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) c40261pM2.A0A.get();
                        if (messagingConnectionBlackoutLogger.A0K) {
                            messagingConnectionBlackoutLogger.A00 = null;
                            Iterator it = messagingConnectionBlackoutLogger.A0I.iterator();
                            while (it.hasNext()) {
                                int iIntValue = ((Number) it.next()).intValue();
                                if (MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).isMarkerOn(729356106, iIntValue) && MessagingConnectionBlackoutLogger.A01(messagingConnectionBlackoutLogger, iIntValue).A0C != null) {
                                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerPoint(729356106, iIntValue, "connection_banner_hide");
                                }
                            }
                        }
                    }
                }

                @Override // p000X.C4J9
                public void CUN(C23N c23n, C23M c23m, Integer num3, String str) {
                    int size;
                    String strAYw;
                    C40261pM c40261pM2 = c40261pM;
                    FbUserSession fbUserSession2 = c40261pM2.A02;
                    C40261pM.A00(fbUserSession2, c40261pM2, num3);
                    C40191pC c40191pC = ((C4LP) c40261pM2).A00;
                    synchronized (c40191pC) {
                        size = c40191pC.A07.size();
                    }
                    if (((C4LP) c40261pM2).A00.A02() != null) {
                        strAYw = ((C4LP) c40261pM2).A00.A02().AYw();
                        Preconditions.checkNotNull(strAYw);
                    } else {
                        strAYw = "none";
                    }
                    C1W8 c1w8 = (C1W8) c40261pM2.A04.get();
                    Integer num4 = c40261pM2.A0G;
                    c1w8.A05(fbUserSession2, AbstractC120485m5.A00(num4), str, AbstractC120495m6.A00(num3), c23m.name(), c23n.name(), strAYw, size);
                    boolean zA09 = ((C4LP) c40261pM2).A00.A09(c40261pM2);
                    String strA00 = ((C4LP) c40261pM2).A00.A02() == c40261pM2 ? AbstractC120495m6.A00(c40261pM2.A0J) : ((C4LP) c40261pM2).A00.A02() != null ? ((C4LP) c40261pM2).A00.A02().AYw() : XplatRemoteAsset.UNKNOWN;
                    if (zA09) {
                        c40261pM2.A0K = str;
                    }
                    if (num4 == C0RG.A01) {
                        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) c40261pM2.A0A.get();
                        Preconditions.checkNotNull(strA00);
                        C24750yX.A0G(strA00, 1);
                        if (messagingConnectionBlackoutLogger.A0K) {
                            messagingConnectionBlackoutLogger.A00 = strA00;
                            Iterator it = messagingConnectionBlackoutLogger.A0I.iterator();
                            while (it.hasNext()) {
                                int iA08 = C18P.A08(it);
                                if (MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).isMarkerOn(729356106, iA08) && MessagingConnectionBlackoutLogger.A01(messagingConnectionBlackoutLogger, iA08).A0C == null) {
                                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerPoint(729356106, iA08, "connection_banner_show");
                                    MessagingConnectionBlackoutLogger.A01(messagingConnectionBlackoutLogger, iA08).A0C = messagingConnectionBlackoutLogger.A00;
                                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerAnnotate(729356106, iA08, "connection_banner_content", strA00);
                                }
                            }
                        }
                    }
                }
            };
            c40261pM.A02 = fbUserSession;
            c40261pM.A01 = context;
            c40261pM.A05 = AbstractC22352AkD.A0J(context, 16731);
            c40261pM.A00 = context;
            c40261pM.A09 = ECF.A0U(context, 131212);
            c40261pM.A0G = num;
            c40261pM.A0E = ECH.A0V(context);
            c40261pM.A0F = ((C1ZH) C272118f.A01(16645)).A00(C18M.A00(216));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40261pM;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public EY6 A0M(FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(fbUserSession, 1);
            EY6 ey6 = new EY6((C1BC) C272118f.A01(16458));
            ey6.A01 = C273318u.A00(16740);
            ey6.A02 = C273318u.A00(49319);
            ey6.A03 = C273518x.A00(16744);
            ey6.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ey6;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C23116AxS A0N(Context context, FbUserSession fbUserSession, long j) {
        AbstractC272018e.A0F(this);
        try {
            C18O.A1L(context, 1, fbUserSession);
            C23116AxS c23116AxS = new C23116AxS();
            c23116AxS.A02 = context;
            c23116AxS.A01 = j;
            c23116AxS.A03 = fbUserSession;
            c23116AxS.A07 = new BTQ((ThreadKey) null, (List) null, 7);
            c23116AxS.A05 = C273518x.A00(67682);
            c23116AxS.A0C = "";
            c23116AxS.A0F = true;
            c23116AxS.A0B = "";
            c23116AxS.A06 = C273518x.A00(68574);
            c23116AxS.A04 = AbstractC165607oQ.A0O();
            c23116AxS.A08 = new C22497Amb(c23116AxS, 7);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23116AxS;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public MagicWordsViewData A0O(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        LiveData mutableLiveData;
        MediatorLiveData mediatorLiveData;
        LiveData liveData;
        DGL dgl;
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(threadKey, 2);
            MagicWordsViewData magicWordsViewData = new MagicWordsViewData();
            magicWordsViewData.A01 = context;
            magicWordsViewData.A07 = fbUserSession;
            magicWordsViewData.A0H = C273518x.A00(65894);
            magicWordsViewData.A0D = C273318u.A00(82806);
            magicWordsViewData.A0A = C273518x.A00(67682);
            magicWordsViewData.A08 = C273518x.A00(67425);
            magicWordsViewData.A0C = C273318u.A01(context, 98726);
            magicWordsViewData.A0E = C273318u.A00(99130);
            magicWordsViewData.A0F = C273318u.A00(99131);
            magicWordsViewData.A09 = AbstractC22354AkF.A0D();
            magicWordsViewData.A0B = C273518x.A00(67916);
            magicWordsViewData.A0G = C273518x.A00(65574);
            MutableLiveData mutableLiveData2 = new MutableLiveData();
            magicWordsViewData.A06 = mutableLiveData2;
            LiveData liveDataSwitchMap = Transformations.switchMap(mutableLiveData2, new C22395Akv(magicWordsViewData, 32));
            magicWordsViewData.A04 = liveDataSwitchMap;
            magicWordsViewData.A02 = Transformations.switchMap(liveDataSwitchMap, new C22395Akv(magicWordsViewData, 31));
            magicWordsViewData.A05 = new MediatorLiveData();
            magicWordsViewData.A0M = C18N.A10();
            magicWordsViewData.A0L = AnonymousClass001.A0x();
            magicWordsViewData.A0K = "\u1f389";
            magicWordsViewData.A0N = AbstractC16250gj.A1H(((HT1) C273418w.A0D(magicWordsViewData.A0G)).getString(2132025045), ((HT1) C273418w.A0D(magicWordsViewData.A0G)).getString(2132025044), ((HT1) C273418w.A0D(magicWordsViewData.A0G)).getString(2132025043), ((HT1) C273418w.A0D(magicWordsViewData.A0G)).getString(2132025042));
            if (((C54182bI) C273418w.A0D(magicWordsViewData.A08)).A00(threadKey) || threadKey.A15()) {
                C33799Fvu c33799Fvu = (C33799Fvu) C273418w.A0D(magicWordsViewData.A0F);
                mutableLiveData = new MutableLiveData();
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82472);
                if (threadKey.A15()) {
                    ((C112715Pz) C1C7.A05(fbUserSession, 66406)).A01(new C30259EFm(3, fbUserSession, mutableLiveData, threadKey, c33799Fvu, c273418wA02), threadKey.A01);
                } else {
                    ((F80) C273418w.A0D(c273418wA02)).A00(new EDN(22, mutableLiveData, fbUserSession, c33799Fvu), threadKey.A0x());
                }
            } else {
                mutableLiveData = Transformations.map(liveDataSwitchMap, new C22395Akv(magicWordsViewData, 29));
            }
            magicWordsViewData.A03 = mutableLiveData;
            AbstractC22357AkI.A0G(magicWordsViewData.A0A).A00(mutableLiveData2, threadKey);
            FbUserSession fbUserSession2 = magicWordsViewData.A07;
            C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession2, 82805);
            AbstractC22360AkL.A1B(magicWordsViewData.A0B, fbUserSession2);
            if (C18N.A1X(C1CO.A08(), 36315099539973563L) || ((C54182bI) C273418w.A0D(magicWordsViewData.A08)).A00(threadKey) || ((CR9) C273418w.A0D(c273418wA022)).A00.contains(threadKey)) {
                mediatorLiveData = magicWordsViewData.A05;
                liveData = magicWordsViewData.A03;
                dgl = new DGL(new C22395Akv(magicWordsViewData, 30), 52);
            } else {
                C22G c22gA0G = AbstractC22357AkI.A0G(magicWordsViewData.A0A);
                mediatorLiveData = magicWordsViewData.A05;
                C08540Fu c08540FuA0E = C05A.A0E();
                C24750yX.A0G(c08540FuA0E, 2);
                CSS css = new CSS();
                css.A00 = 1;
                css.A01 = c08540FuA0E;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22gA0G.A00(mediatorLiveData, css);
                liveData = magicWordsViewData.A02;
                dgl = new DGL(new C22732Aqe(43, threadKey, magicWordsViewData, c273418wA022), 52);
            }
            mediatorLiveData.addSource(liveData, dgl);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return magicWordsViewData;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C100944nX A0P(Cursor cursor, FbUserSession fbUserSession, String str) {
        AbstractC272018e.A0F(this);
        try {
            C100944nX c100944nX = new C100944nX();
            c100944nX.A1H = (C100664n4) AbstractC272018e.A05(49169);
            c100944nX.A1A = C271918d.A00(82568);
            c100944nX.A1G = (C100774nG) AbstractC272018e.A05(49383);
            c100944nX.A1D = C271918d.A00(100692);
            c100944nX.A1B = C271918d.A00(98613);
            C271918d c271918dA00 = C271918d.A00(147546);
            c100944nX.A1F = c271918dA00;
            c100944nX.A1E = C271918d.A00(67878);
            c100944nX.A1C = C271918d.A00(82110);
            c100944nX.A19 = fbUserSession;
            c100944nX.A1K = new C55039RYc(fbUserSession, c100944nX, 0);
            c100944nX.A10 = cursor.getColumnIndexOrThrow("thread_key");
            c100944nX.A0p = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(218));
            c100944nX.A0o = cursor.getColumnIndexOrThrow("senders");
            c100944nX.A0q = cursor.getColumnIndexOrThrow("snippet");
            c100944nX.A0r = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(220));
            c100944nX.A00 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(365));
            if (AbstractC29281Ij.A0A(str)) {
                str = "timestamp_ms";
            }
            c100944nX.A12 = cursor.getColumnIndexOrThrow(str);
            c100944nX.A0Y = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(541));
            c100944nX.A02 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(376));
            c100944nX.A13 = cursor.getColumnIndexOrThrow(C18M.A00(601));
            c100944nX.A05 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(396));
            c100944nX.A06 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(398));
            c100944nX.A0R = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(76));
            c100944nX.A0A = cursor.getColumnIndexOrThrow("folder");
            c100944nX.A09 = cursor.getColumnIndexOrThrow("draft");
            c100944nX.A0c = cursor.getColumnIndexOrThrow("mute_until");
            c100944nX.A0b = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1409));
            c100944nX.A0L = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(71));
            c100944nX.A0U = cursor.getColumnIndexOrThrow(AnonymousClass000.A00(309));
            c100944nX.A0H = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(70));
            c100944nX.A0O = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(175));
            c100944nX.A0M = cursor.getColumnIndexOrThrow("invite_uri");
            c100944nX.A0P = cursor.getColumnIndexOrThrow("is_joinable");
            c100944nX.A0m = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(637));
            c100944nX.A01 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS));
            c100944nX.A17 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(235));
            c100944nX.A0I = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(642));
            c100944nX.A0x = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(673));
            c100944nX.A0C = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(638));
            c100944nX.A0D = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(639));
            c100944nX.A0G = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT));
            c100944nX.A0F = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(512));
            c100944nX.A07 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(641));
            c100944nX.A0y = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(506));
            c100944nX.A03 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(377));
            c100944nX.A0f = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(505));
            c100944nX.A0J = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(507));
            c100944nX.A0g = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(617));
            c100944nX.A0d = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(202));
            c100944nX.A15 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(97));
            c100944nX.A04 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(395));
            c100944nX.A0B = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(500));
            c100944nX.A0s = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(670));
            c100944nX.A0u = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(672));
            c100944nX.A0t = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(671));
            c100944nX.A0e = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1501));
            c100944nX.A0S = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(177));
            c100944nX.A0v = cursor.getColumnIndexOrThrow("theme_id");
            c100944nX.A0h = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(676));
            c100944nX.A0E = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1180));
            c100944nX.A0z = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1635));
            c100944nX.A14 = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1670));
            c100944nX.A0K = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(359));
            c100944nX.A0V = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1278));
            c100944nX.A18 = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1264));
            c100944nX.A16 = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1688));
            c100944nX.A0l = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1547));
            c100944nX.A0n = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1559));
            c100944nX.A0k = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1491));
            c100944nX.A08 = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1106));
            c100944nX.A0a = cursor.getColumnIndexOrThrow("magic_words");
            c100944nX.A0i = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1479));
            c100944nX.A0j = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1480));
            c100944nX.A0X = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(386));
            c100944nX.A0Q = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS));
            c100944nX.A0W = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(385));
            c100944nX.A0Z = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1279));
            c100944nX.A0T = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1263));
            c100944nX.A0N = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1231));
            c100944nX.A0w = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1633));
            c100944nX.A11 = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1641));
            c271918dA00.get();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c100944nX;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public JTL A0Q(Cursor cursor, FbUserSession fbUserSession, String str) {
        AbstractC272018e.A0F(this);
        try {
            JTL jtl = new JTL();
            jtl.A02 = fbUserSession;
            jtl.A01 = cursor;
            jtl.A00 = cursor.getColumnIndexOrThrow(str);
            jtl.A03 = ImmutableList.m410of();
            jtl.A04 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return jtl;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C100954nY A0R(Cursor cursor, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C100954nY c100954nY = new C100954nY();
            c100954nY.A14 = (C100814nK) AbstractC272018e.A05(49385);
            c100954nY.A0w = C271918d.A00(82568);
            c100954nY.A13 = (C7XU) C272118f.A01(100678);
            c100954nY.A0u = C271918d.A00(67382);
            c100954nY.A12 = (C100824nL) AbstractC272018e.A05(49386);
            c100954nY.A0t = C271918d.A00(49170);
            c100954nY.A0x = C271918d.A00(49169);
            c100954nY.A11 = (C100784nH) AbstractC272018e.A05(49384);
            c100954nY.A0v = C271918d.A00(67381);
            c100954nY.A0z = (C100834nM) AbstractC272018e.A05(49387);
            c100954nY.A10 = (Fv4) AbstractC272018e.A05(98580);
            c100954nY.A15 = (C100904nT) AbstractC272018e.A05(115507);
            c100954nY.A0y = C271918d.A00(67380);
            c100954nY.A0s = (C37991kY) AbstractC272018e.A05(98420);
            c100954nY.A0r = fbUserSession;
            c100954nY.A0g = cursor.getColumnIndexOrThrow("name");
            c100954nY.A0m = cursor.getColumnIndexOrThrow("pic_hash");
            c100954nY.A0l = cursor.getColumnIndexOrThrow("pic");
            c100954nY.A0W = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(553));
            c100954nY.A0Y = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(576));
            c100954nY.A08 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(444));
            c100954nY.A07 = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1089));
            c100954nY.A0M = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(538));
            c100954nY.A0j = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(611));
            c100954nY.A09 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(445));
            c100954nY.A0R = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(540));
            c100954nY.A0B = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(501));
            c100954nY.A0p = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(89));
            cursor.getColumnIndexOrThrow("rtc_room_info");
            c100954nY.A0P = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(539));
            c100954nY.A0I = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(534));
            c100954nY.A04 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(390));
            c100954nY.A0L = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(537));
            c100954nY.A0U = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(542));
            c100954nY.A0V = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(551));
            c100954nY.A0h = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1419));
            c100954nY.A0f = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(190));
            c100954nY.A0b = cursor.getColumnIndex("inbox_to_montage_preview_message_id");
            c100954nY.A0e = cursor.getColumnIndex("inbox_to_montage_preview_text");
            c100954nY.A0d = cursor.getColumnIndex("inbox_to_montage_preview_sticker_id");
            c100954nY.A0a = cursor.getColumnIndex("inbox_to_montage_preview_attachments");
            c100954nY.A0Z = cursor.getColumnIndex("inbox_to_montage_latest_message_timestamp_ms");
            c100954nY.A0c = cursor.getColumnIndex("inbox_to_montage_sender");
            c100954nY.A0i = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(202));
            c100954nY.A01 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(364));
            c100954nY.A02 = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(935));
            c100954nY.A0A = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(497));
            c100954nY.A03 = cursor.getColumnIndexOrThrow(AbstractC76793hO.A00(371));
            c100954nY.A0O = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1277));
            c100954nY.A0N = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1276));
            c100954nY.A0C = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(359));
            c100954nY.A0H = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1254));
            c100954nY.A0Q = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(384));
            c100954nY.A0o = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1538));
            c100954nY.A0D = cursor.getColumnIndexOrThrow(AbstractC93724aA.A00(1184));
            c100954nY.A00 = cursor.getColumnIndex("ad_client_token");
            c100954nY.A0X = cursor.getColumnIndex(AbstractC93724aA.A00(1338));
            c100954nY.A0q = cursor.getColumnIndex(AbstractC93724aA.A00(1668));
            c100954nY.A0F = cursor.getColumnIndex(AbstractC93724aA.A00(1241));
            c100954nY.A0J = cursor.getColumnIndex(AbstractC93724aA.A00(1261));
            c100954nY.A0k = cursor.getColumnIndex(AbstractC93724aA.A00(8));
            c100954nY.A0T = cursor.getColumnIndex(AbstractC93724aA.A00(386));
            c100954nY.A0G = cursor.getColumnIndex(AbstractC93724aA.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS));
            c100954nY.A0S = cursor.getColumnIndex(AbstractC93724aA.A00(385));
            c100954nY.A06 = cursor.getColumnIndex(AbstractC93724aA.A00(1055));
            c100954nY.A05 = cursor.getColumnIndex(AbstractC93724aA.A00(1054));
            c100954nY.A0K = cursor.getColumnIndex(AbstractC93724aA.A00(1262));
            c100954nY.A0n = cursor.getColumnIndex(AbstractC93724aA.A00(1503));
            c100954nY.A0E = cursor.getColumnIndex("is_ai_agent_active");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c100954nY;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C100974na A0S(Cursor cursor, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C100974na c100974na = new C100974na();
            c100974na.A09 = C271918d.A00(49170);
            c100974na.A0A = C271918d.A00(49177);
            c100974na.A0B = C271918d.A00(49169);
            c100974na.A08 = fbUserSession;
            c100974na.A02 = cursor.getColumnIndexOrThrow("latest_montage_preview_message_id");
            c100974na.A04 = cursor.getColumnIndexOrThrow("latest_montage_preview_message_type");
            c100974na.A07 = cursor.getColumnIndexOrThrow("latest_montage_preview_text");
            c100974na.A06 = cursor.getColumnIndexOrThrow("latest_montage_preview_sticker_id");
            c100974na.A01 = cursor.getColumnIndexOrThrow("latest_montage_preview_attachments");
            c100974na.A03 = cursor.getColumnIndexOrThrow("latest_montage_message_timestamp_ms");
            c100974na.A05 = cursor.getColumnIndexOrThrow("latest_montage_preview_pending_send_attachment");
            c100974na.A00 = cursor.getColumnIndexOrThrow("latest_montage_message_sender");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c100974na;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C37518HsD A0T(Context context, FbUserSession fbUserSession, C36518HWv c36518HWv) {
        AbstractC272018e.A0F(this);
        try {
            C37518HsD c37518HsD = new C37518HsD();
            c37518HsD.A07 = (InterfaceC44270Ktr) C272118f.A01(100729);
            c37518HsD.A04 = C271818c.A00(66287);
            c37518HsD.A05 = AbstractC93744aC.A0F();
            c37518HsD.A06 = C271918d.A00(49282);
            c37518HsD.A01 = new DFY(c37518HsD, 3);
            c37518HsD.A0C = ImmutableList.m410of();
            c37518HsD.A0B = LightColorScheme.A00();
            c37518HsD.A02 = fbUserSession;
            c37518HsD.A00 = context;
            c37518HsD.A0A = (JWV) AbstractC272018e.A05(114908);
            c37518HsD.A03 = c36518HWv;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c37518HsD;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C32880Fdu A0U(Context context, FvL fvL) {
        AbstractC272018e.A0F(this);
        try {
            C32880Fdu c32880Fdu = new C32880Fdu();
            c32880Fdu.A01 = (C48J) AbstractC272018e.A05(16442);
            c32880Fdu.A00 = context;
            c32880Fdu.A02 = fvL;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32880Fdu;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C119815kr A0V(FbUserSession fbUserSession, String str) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(fbUserSession, 4);
            C119815kr c119815kr = new C119815kr();
            c119815kr.A01 = AbstractC165607oQ.A0O();
            c119815kr.A02 = AbstractC165607oQ.A0L();
            c119815kr.A03 = (C119835kt) C1C7.A05(fbUserSession, 98505);
            c119815kr.A06 = str;
            c119815kr.A04 = "";
            c119815kr.A05 = "";
            c119815kr.A00 = AbstractC105354x7.A00(new C38171l0(AbstractC93724aA.A00(460), str), new C38171l0(AbstractC93724aA.A00(458), ""), new C38171l0(AbstractC93724aA.A00(459), ""));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c119815kr;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public GIU A0W(Context context, FRXParams fRXParams, String str) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(context, 1);
            GIU giu = new GIU();
            giu.A00 = context;
            giu.A02 = str;
            giu.A01 = fRXParams;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return giu;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C32967FgB A0X(Context context) {
        AbstractC272018e.A0F(this);
        try {
            C32967FgB c32967FgB = new C32967FgB();
            c32967FgB.A00 = context;
            c32967FgB.A01 = C271918d.A00(66038);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32967FgB;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public KAX A0Y(Context context, Bundle bundle, View view, InterfaceC44519Ky1 interfaceC44519Ky1, WeakReference weakReference) {
        AbstractC272018e.A0F(this);
        try {
            KAX kax = new KAX();
            kax.A00 = context;
            C271918d c271918dA0i = AbstractC36437HSs.A0i(context);
            kax.A0A = AnonymousClass001.A1T(bundle);
            kax.A01 = view.getResources();
            kax.A06 = (LinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b1494);
            View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b0729);
            kax.A02 = viewRequireViewById;
            Integer num = C0RG.A01;
            C2KC.A01(viewRequireViewById, num);
            K0A.A02(viewRequireViewById, interfaceC44519Ky1, kax, 32);
            Context context2 = view.getContext();
            View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b072a);
            Drawable drawableA09 = AbstractC22356AkH.A09(EnumC34131dQ.A5l, (C45761zk) C272118f.A01(16710), (MigColorScheme) c271918dA0i.get());
            Preconditions.checkNotNull(viewFindViewById);
            ((ImageView) viewFindViewById).setImageDrawable(C45801zo.A00(context2.getResources(), drawableA09, context2.getColor(C01872._name_removed__res_0x7f18000c)));
            kax.A05 = AbstractC36436HSr.A0Q(view, R.id._name_removed__res_0x7f0b0ce4);
            CardView cardView = (CardView) view.requireViewById(R.id._name_removed__res_0x7f0b0ce3);
            kax.A09 = cardView;
            cardView.setVisibility(4);
            cardView.A02(((MigColorScheme) c271918dA0i.get()).AeB());
            TextView textViewA0B = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1707);
            kax.A07 = textViewA0B;
            AbstractC22355AkG.A16(textViewA0B, (MigColorScheme) c271918dA0i.get());
            TextView textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b15d0);
            kax.A08 = textViewA0D;
            if (textViewA0D != null) {
                AbstractC22355AkG.A16(textViewA0D, (MigColorScheme) c271918dA0i.get());
            }
            View viewRequireViewById2 = view.requireViewById(R.id._name_removed__res_0x7f0b0604);
            kax.A04 = viewRequireViewById2;
            C2KC.A01(viewRequireViewById2, num);
            K08.A00(viewRequireViewById2, interfaceC44519Ky1, weakReference, kax, 8);
            View viewRequireViewById3 = view.requireViewById(R.id._name_removed__res_0x7f0b1187);
            kax.A03 = viewRequireViewById3;
            C2KC.A01(viewRequireViewById3, num);
            K0A.A02(viewRequireViewById3, interfaceC44519Ky1, kax, 33);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return kax;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public KAW A0Z(View view, InterfaceC44520Ky2 interfaceC44520Ky2) {
        AbstractC272018e.A0F(this);
        try {
            KAW kaw = new KAW();
            Context context = view.getContext();
            kaw.A00 = context;
            C271918d c271918dA0i = AbstractC36437HSs.A0i(context);
            kaw.A01 = view.findViewById(R.id._name_removed__res_0x7f0b1494);
            Hu5 hu5 = new Hu5();
            hu5.A00 = interfaceC44520Ky2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            kaw.A05 = hu5;
            try {
                C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                MigColorScheme migColorScheme = (MigColorScheme) c271918dA0i.get();
                C42538KBk c42538KBk = new C42538KBk();
                c42538KBk.A00 = interfaceC44520Ky2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C38768IYf c38768IYf = new C38768IYf();
                c38768IYf.A04 = ImmutableList.m410of();
                ((AbstractC37502Hrx) c38768IYf).A00 = context;
                ((AbstractC37502Hrx) c38768IYf).A01 = c45761zk;
                c38768IYf.A03 = migColorScheme;
                c38768IYf.A02 = c42538KBk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kaw.A04 = c38768IYf;
                ViewPager2 viewPager2 = (ViewPager2) view.requireViewById(R.id._name_removed__res_0x7f0b13e1);
                kaw.A03 = viewPager2;
                viewPager2.A07(hu5);
                viewPager2.A06(c38768IYf);
                viewPager2.A01 = 1;
                viewPager2.A04.requestLayout();
                int iA0A = AbstractC36436HSr.A0A(context.getResources());
                K39 k39 = new K39();
                if (iA0A < 0) {
                    throw AnonymousClass001.A0L("Margin must be non-negative");
                }
                k39.A00 = iA0A;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                viewPager2.A08(k39);
                TextView textViewA0B = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1538);
                kaw.A02 = textViewA0B;
                AbstractC36435HSq.A1S(textViewA0B);
                AbstractC22355AkG.A16(textViewA0B, (MigColorScheme) c271918dA0i.get());
                K0A.A02(textViewA0B, interfaceC44520Ky2, kaw, 34);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return kaw;
            } catch (Throwable th) {
                throw th;
            }
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C38757IXu A0a(InterfaceC44211Kst interfaceC44211Kst, FbUserSession fbUserSession, String str, String str2, String str3) {
        EnumC40052IzS enumC40052IzS;
        EnumC40040IzG enumC40040IzG;
        AbstractC272018e.A0F(this);
        try {
            C38757IXu c38757IXu = new C38757IXu();
            ((JB3) c38757IXu).A03 = AnonymousClass001.A0w();
            ((JB3) c38757IXu).A01 = interfaceC44211Kst;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((AbstractC37739Hvr) c38757IXu).A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38757IXu.A03 = AbstractC36436HSr.A0Y();
            c38757IXu.A02 = fbUserSession;
            if (TextUtils.isEmpty(str2)) {
                enumC40052IzS = EnumC40052IzS.UNKNOWN;
            } else {
                EnumC40052IzS[] enumC40052IzSArrValues = EnumC40052IzS.values();
                int length = enumC40052IzSArrValues.length;
                for (int i = 0; i < length; i++) {
                    enumC40052IzS = enumC40052IzSArrValues[i];
                    String strName = enumC40052IzS.name();
                    Locale locale = Locale.US;
                    if (strName.toLowerCase(locale).equals(str2.toLowerCase(locale))) {
                        break;
                    }
                }
                enumC40052IzS = EnumC40052IzS.UNKNOWN;
            }
            c38757IXu.A00 = enumC40052IzS;
            if (TextUtils.isEmpty(str3)) {
                enumC40040IzG = EnumC40040IzG.UNKNOWN;
            } else {
                EnumC40040IzG[] enumC40040IzGArrValues = EnumC40040IzG.values();
                int length2 = enumC40040IzGArrValues.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    enumC40040IzG = enumC40040IzGArrValues[i2];
                    String strName2 = enumC40040IzG.name();
                    Locale locale2 = Locale.US;
                    if (strName2.toLowerCase(locale2).equals(str3.toLowerCase(locale2))) {
                        break;
                    }
                }
                enumC40040IzG = EnumC40040IzG.UNKNOWN;
            }
            c38757IXu.A01 = enumC40040IzG;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c38757IXu;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C38760IXx A0b(Fragment fragment, FbUserSession fbUserSession, InterfaceC44599KzJ interfaceC44599KzJ) {
        AbstractC272018e.A0F(this);
        try {
            C38760IXx c38760IXx = new C38760IXx();
            c38760IXx.A02 = fbUserSession;
            c38760IXx.A00 = fragment;
            c38760IXx.A03 = interfaceC44599KzJ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c38760IXx;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C42553KBz A0c(View view, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C42553KBz c42553KBz = new C42553KBz();
            c42553KBz.A05 = AbstractC36435HSq.A0s(514);
            c42553KBz.A08 = LightColorScheme.A00();
            c42553KBz.A03 = fbUserSession;
            c42553KBz.A01 = view;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c42553KBz;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C41999JtV A0d(ViewGroup viewGroup, FbUserSession fbUserSession, MediaPickerEnvironment mediaPickerEnvironment, C6HV c6hv) {
        AbstractC272018e.A0F(this);
        try {
            C41999JtV c41999JtV = new C41999JtV();
            c41999JtV.A0B = C271918d.A00(518);
            c41999JtV.A0F = C271918d.A00(100813);
            c41999JtV.A0E = AbstractC36436HSr.A0a();
            c41999JtV.A0H = C271918d.A00(114837);
            c41999JtV.A0G = C271818c.A00(114892);
            c41999JtV.A0J = C271818c.A00(65777);
            c41999JtV.A0c = false;
            c41999JtV.A07 = fbUserSession;
            Context context = viewGroup.getContext();
            c41999JtV.A01 = context;
            c41999JtV.A0C = AbstractC22352AkD.A0J(context, 100992);
            c41999JtV.A0I = C271918d.A00(519);
            c41999JtV.A0M = AbstractC36437HSs.A0i(context);
            c41999JtV.A0K = AbstractC22352AkD.A0J(context, 101100);
            c41999JtV.A0A = AbstractC22352AkD.A0J(context, 66204);
            c41999JtV.A0L = ECF.A0U(context, 49494);
            c41999JtV.A0D = C271918d.A00(68401);
            c41999JtV.A03 = viewGroup;
            c41999JtV.A0O = mediaPickerEnvironment;
            c41999JtV.A0U = c6hv;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c41999JtV;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C37510Hs5 A0e(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme, Integer num) {
        AbstractC272018e.A0F(this);
        try {
            C37510Hs5 c37510Hs5 = new C37510Hs5();
            c37510Hs5.A03 = AbstractC36435HSq.A0s(521);
            c37510Hs5.A02 = AbstractC36435HSq.A0s(520);
            c37510Hs5.A04 = C271918d.A00(147835);
            c37510Hs5.A06 = new JM5(c37510Hs5);
            c37510Hs5.A05 = new JM4(c37510Hs5);
            c37510Hs5.A0A = ImmutableList.m410of();
            c37510Hs5.A0B = ImmutableList.m410of();
            c37510Hs5.A01 = fbUserSession;
            c37510Hs5.A00 = context;
            c37510Hs5.A08 = migColorScheme;
            c37510Hs5.A09 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c37510Hs5;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C37520HsF A0f(Context context, FbUserSession fbUserSession, C40296J8r c40296J8r, C6HV c6hv, Boolean bool, Integer num) {
        AbstractC272018e.A0F(this);
        try {
            C37520HsF c37520HsF = new C37520HsF();
            c37520HsF.A0B = (C40418JDn) AbstractC272018e.A05(114948);
            c37520HsF.A07 = C271918d.A00(529);
            c37520HsF.A09 = AbstractC36437HSs.A0h();
            c37520HsF.A0D = new JMA(c37520HsF);
            c37520HsF.A0E = new KC6(c37520HsF);
            c37520HsF.A0K = AnonymousClass001.A0t();
            c37520HsF.A08 = C271918d.A00(68401);
            c37520HsF.A0H = ImmutableList.m410of();
            c37520HsF.A01 = context;
            c37520HsF.A00 = context;
            c37520HsF.A06 = AbstractC36435HSq.A0s(530);
            c37520HsF.A02 = (LayoutInflater) C28231Dh.A01(c37520HsF.A00, 131212);
            c37520HsF.A0A = ECF.A0U(context, 49494);
            c37520HsF.A0F = c40296J8r;
            c37520HsF.A0G = c6hv;
            c37520HsF.A0J = Integer.valueOf(num != null ? num.intValue() : HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            c37520HsF.A0I = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            c37520HsF.A05 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c37520HsF;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40915JXs A0g(FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(fbUserSession, 1);
            C40915JXs c40915JXs = new C40915JXs();
            c40915JXs.A01 = fbUserSession;
            c40915JXs.A00 = C18N.A0D();
            c40915JXs.A02 = AbstractC36436HSr.A0e();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40915JXs;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C52739PsZ A0h(FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(fbUserSession, 1);
            C52739PsZ c52739PsZ = new C52739PsZ();
            c52739PsZ.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c52739PsZ;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C41971Jsi A0i(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, CommunityHighlightsMediaViewerArgs communityHighlightsMediaViewerArgs, SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs, MediaViewerTheme mediaViewerTheme, ThreadKey threadKey, ImmutableSet immutableSet, Integer num, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        boolean z9;
        boolean z10;
        AbstractC272018e.A0F(this);
        try {
            C18O.A1O(c0x0, 4, immutableSet);
            C41971Jsi c41971Jsi = new C41971Jsi();
            c41971Jsi.A04 = view;
            c41971Jsi.A00 = context;
            c41971Jsi.A0q = threadKey;
            c41971Jsi.A0Y = AbstractC22354AkF.A0U(context);
            c41971Jsi.A0I = AbstractC22355AkG.A0H(588);
            c41971Jsi.A0H = AbstractC22355AkG.A0H(587);
            c41971Jsi.A0l = (C40422JDr) AbstractC272018e.A05(164190);
            c41971Jsi.A0K = C273318u.A00(147842);
            c41971Jsi.A0V = C273318u.A00(164193);
            c41971Jsi.A0U = C273318u.A00(164192);
            c41971Jsi.A0W = C273318u.A00(164194);
            c41971Jsi.A0T = C273318u.A00(164191);
            c41971Jsi.A0X = C273318u.A00(164195);
            c41971Jsi.A0R = C273318u.A01(context, 83183);
            c41971Jsi.A0Q = C273318u.A00(81980);
            c41971Jsi.A0J = C273518x.A00(67365);
            c41971Jsi.A0L = C273518x.A00(16759);
            c41971Jsi.A0M = AbstractC36436HSr.A0e();
            c41971Jsi.A0S = C273318u.A00(66055);
            c41971Jsi.A0N = C273318u.A00(68007);
            c41971Jsi.A0O = C273518x.A00(115407);
            c41971Jsi.A0P = C273318u.A01(context, 68195);
            boolean z11 = true;
            c41971Jsi.A0u = true;
            c41971Jsi.A0v = true;
            c41971Jsi.A01 = context;
            c41971Jsi.A0G = fbUserSession;
            c41971Jsi.A0F = c0x0;
            c41971Jsi.A0r = immutableSet;
            c41971Jsi.A0E = (Toolbar) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0db5);
            c41971Jsi.A03 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0f73);
            c41971Jsi.A07 = (ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0db2);
            c41971Jsi.A02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b02c5);
            View viewA02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0daf);
            C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
            c41971Jsi.A05 = (ViewStub) viewA02;
            c41971Jsi.A0B = (ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0db3);
            c41971Jsi.A0A = (ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0ecf);
            c41971Jsi.A0C = (ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1387);
            c41971Jsi.A09 = (ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0740);
            c41971Jsi.A0D = (ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b186a);
            c41971Jsi.A08 = (ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b00ae);
            c41971Jsi.A06 = (ViewStub) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b02c3);
            if (!z8) {
                z9 = z;
            }
            c41971Jsi.A0z = z9;
            c41971Jsi.A0g = mediaViewerTheme;
            if (!z8) {
                z10 = z2;
            }
            c41971Jsi.A10 = z10;
            c41971Jsi.A0y = z3;
            c41971Jsi.A11 = z4;
            c41971Jsi.A13 = z5;
            c41971Jsi.A12 = z6;
            if (!z7 || z8) {
                z11 = false;
            }
            c41971Jsi.A14 = z11;
            c41971Jsi.A0s = num;
            c41971Jsi.A0f = sharedAlbumMediaViewerArgs;
            c41971Jsi.A0Z = communityHighlightsMediaViewerArgs;
            c41971Jsi.A0t = str;
            c41971Jsi.A0x = z8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c41971Jsi;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C197179Qq A0j(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(context, 1);
            ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
            ExecutorService executorServiceA19 = ECI.A19();
            C175508He c175508He = (C175508He) AbstractC272018e.A05(98478);
            AbstractC272018e.A05(83179);
            C125375vG c125375vG = (C125375vG) AbstractC272018e.A07(context, 98415);
            C272118f.A01(98435);
            C197179Qq c197179Qq = new C197179Qq(context, C18N.A0D(), fbUserSession, (C175518Hf) C272118f.A01(98477), c175508He, c125375vG, executorService, executorServiceA19);
            c197179Qq.A01 = context;
            c197179Qq.A02 = fbUserSession;
            c197179Qq.A03 = C273318u.A00(100767);
            c197179Qq.A00 = FbInjector.A00();
            c197179Qq.A05 = C273318u.A00(100811);
            c197179Qq.A04 = C273518x.A00(132317);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c197179Qq;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C197189Qr A0k(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C18P.A1I(context, fbUserSession);
            ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
            ExecutorService executorServiceA19 = ECI.A19();
            C175508He c175508He = (C175508He) AbstractC272018e.A05(98478);
            AbstractC272018e.A05(83179);
            C125375vG c125375vG = (C125375vG) AbstractC272018e.A07(context, 98415);
            C272118f.A01(98435);
            C197189Qr c197189Qr = new C197189Qr(context, C18N.A0D(), fbUserSession, (C175518Hf) C272118f.A01(98477), c175508He, c125375vG, executorService, executorServiceA19);
            c197189Qr.A01 = context;
            c197189Qr.A02 = fbUserSession;
            c197189Qr.A03 = C273318u.A00(100767);
            c197189Qr.A04 = C273318u.A00(66745);
            c197189Qr.A00 = FbInjector.A00();
            c197189Qr.A06 = C273318u.A00(100811);
            c197189Qr.A07 = C273318u.A00(114872);
            c197189Qr.A05 = C273518x.A00(132317);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c197189Qr;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C32924Fex A0l(FbUserSession fbUserSession, MailboxCallback mailboxCallback, C2TU c2tu, C23K c23k) {
        AbstractC272018e.A0F(this);
        try {
            C32924Fex c32924Fex = new C32924Fex();
            c32924Fex.A01 = new C30260EFn(c32924Fex, 8);
            c32924Fex.A00 = fbUserSession;
            c32924Fex.A03 = c2tu;
            c32924Fex.A04 = c23k;
            c32924Fex.A02 = mailboxCallback;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32924Fex;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public EIG A0m(FbUserSession fbUserSession, MontageCard montageCard) {
        AbstractC272018e.A0F(this);
        try {
            return new EIG(fbUserSession, montageCard);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C30347EJe A0n(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            return new C30347EJe(fbUserSession, context);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C64S A0o(FbUserSession fbUserSession, InterfaceC164727mf interfaceC164727mf) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(fbUserSession, 1);
            C64S c64s = new C64S();
            c64s.A05 = fbUserSession;
            c64s.A0G = interfaceC164727mf;
            c64s.A06 = CallerContext.A08(C64S.class, "messenger_montage_thumbnail");
            Context context = interfaceC164727mf.getContext();
            c64s.A04 = context;
            c64s.A01 = context.getColor(C01872._name_removed__res_0x7f1802a7);
            c64s.A0B = (C83343tv) C272118f.A01(32879);
            c64s.A07 = C273518x.A00(98494);
            c64s.A0C = (C82883ss) C272118f.A01(32873);
            c64s.A0E = (C51432Pj) C272118f.A01(98437);
            c64s.A0I = (C64T) AbstractC272018e.A05(115508);
            c64s.A08 = C273318u.A00(69455);
            c64s.A09 = C273318u.A00(49501);
            c64s.A0A = AbstractC165607oQ.A0J();
            c64s.A00 = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c64s;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C64Q A0p(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(fbUserSession, 1);
            final C64Q c64q = new C64Q();
            AbstractC36437HSs.A1G(((AbstractC36484HVb) c64q).A00);
            ((AbstractC36484HVb) c64q).A00 = null;
            c64q.A02 = fbUserSession;
            c64q.A00 = context;
            c64q.A01 = context;
            C64S c64sA0o = AbstractC22355AkG.A0H(437).A0o(fbUserSession, new InterfaceC164727mf() { // from class: X.64R
                @Override // p000X.InterfaceC164727mf
                public C53F AsT() {
                    return new C53F(c64q.A03.A01);
                }

                @Override // p000X.InterfaceC164727mf
                public void Crt() {
                    c64q.A03.A00(C5LL.A02);
                }

                @Override // p000X.InterfaceC164727mf
                public void Cwx(CallerContext callerContext) {
                    C24750yX.A0G(callerContext, 0);
                    c64q.A03.A03 = callerContext;
                }

                @Override // p000X.InterfaceC164727mf
                public void Czv(C53F c53f) {
                    C64Q c64q2 = c64q;
                    c64q2.A03.A01 = new C53G(c53f);
                    Drawable drawable = (Drawable) c64q2.A03.A05;
                    Drawable drawable2 = ((AbstractC36484HVb) c64q2).A00;
                    if (drawable2 != null) {
                        drawable2.setCallback(null);
                    }
                    ((AbstractC36484HVb) c64q2).A00 = drawable;
                    if (drawable != null) {
                        drawable.setCallback(c64q2);
                    }
                }

                @Override // p000X.InterfaceC164727mf
                public void Czx(InterfaceC162197iL interfaceC162197iL) {
                    C24750yX.A0G(interfaceC162197iL, 0);
                    C64Q c64q2 = c64q;
                    C64U c64u = c64q2.A03;
                    c64u.A02 = interfaceC162197iL;
                    Drawable drawable = (Drawable) c64u.A05;
                    Drawable drawable2 = ((AbstractC36484HVb) c64q2).A00;
                    if (drawable2 != null) {
                        drawable2.setCallback(null);
                    }
                    ((AbstractC36484HVb) c64q2).A00 = drawable;
                    if (drawable != null) {
                        drawable.setCallback(c64q2);
                    }
                }

                @Override // p000X.InterfaceC164727mf
                public Context getContext() {
                    return c64q.A01;
                }
            });
            c64q.A04 = c64sA0o;
            c64sA0o.A0H = c64q;
            C7n7 c7n7 = (C7n7) C1075053c.A01().AK9(null);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0M = true;
            c64q.A03 = new C64U(C18N.A0F(context), c7n7, null, c53gA0E, C5LL.A02, CallerContext.A0B("MontageTileDrawable"));
            c64q.A05 = new C64V(context);
            ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(context.getColor(C01872._name_removed__res_0x7f1802a7));
            Drawable drawable = ((AbstractC36484HVb) c64q).A00;
            if (drawable != null) {
                drawable.setCallback(null);
            }
            ((AbstractC36484HVb) c64q).A00 = colorDrawableA06;
            colorDrawableA06.setCallback(c64q);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c64q;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C25856CGy A0q(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        AbstractC272018e.A0F(this);
        try {
            C18P.A1J(context, fbUserSession);
            C25856CGy c25856CGy = new C25856CGy();
            c25856CGy.A00 = context;
            c25856CGy.A03 = threadKey;
            c25856CGy.A01 = fbUserSession;
            c25856CGy.A02 = AbstractC99564kv.A00(context, fbUserSession, C0RG.A0C);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c25856CGy;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x017b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x017f, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C42348K4b A0r(View view, ViewGroup viewGroup, FbUserSession fbUserSession, C40994JaO c40994JaO) {
        AbstractC272018e.A0F(this);
        try {
            C42348K4b c42348K4b = new C42348K4b();
            c42348K4b.A0Y = new C40854JVg(c42348K4b);
            c42348K4b.A0h = false;
            c42348K4b.A0i = false;
            c42348K4b.A0j = false;
            c42348K4b.A0e = AnonymousClass001.A0t();
            c42348K4b.A0f = AnonymousClass001.A0w();
            c42348K4b.A0Z = new C42583KDd(c42348K4b, 1);
            C271918d c271918dA00 = C271918d.A00(49282);
            c42348K4b.A0N = c271918dA00;
            c42348K4b.A0E = C271918d.A00(503);
            c42348K4b.A0P = C271918d.A00(512);
            c42348K4b.A0J = C271918d.A00(508);
            c42348K4b.A0I = C271918d.A00(507);
            c42348K4b.A0F = C271918d.A00(504);
            c42348K4b.A0G = C271918d.A00(505);
            c42348K4b.A0H = C271918d.A00(506);
            c42348K4b.A0K = C271918d.A00(509);
            c42348K4b.A0M = C271818c.A00(67301);
            c42348K4b.A0O = C271918d.A00(511);
            C271918d c271918dA002 = C271918d.A00(510);
            c42348K4b.A0n = false;
            c42348K4b.A0S = null;
            c42348K4b.A0o = true;
            c42348K4b.A04 = -1;
            c42348K4b.A00 = 0.0f;
            c42348K4b.A01 = 0.0f;
            c42348K4b.A07 = 0L;
            c42348K4b.A02 = 0.0f;
            c42348K4b.A03 = 0.0f;
            c42348K4b.A0t = false;
            c42348K4b.A0q = false;
            c42348K4b.A0w = AbstractC36435HSq.A1Y();
            c42348K4b.A0d = ImmutableList.m410of();
            c42348K4b.A0D = fbUserSession;
            Context context = view.getContext();
            c42348K4b.A08 = context;
            c42348K4b.A0L = AbstractC22352AkD.A0J(context, 114809);
            c42348K4b.A0B = view;
            c42348K4b.A0W = c40994JaO;
            c42348K4b.A0C = viewGroup;
            AbstractC272018e.A0F((HTL) c271918dA002.get());
            J7m j7m = new J7m();
            j7m.A0F = (C45761zk) AbstractC22354AkF.A0u();
            j7m.A05 = new C0KE(20);
            j7m.A0C = new C0KE(20);
            j7m.A0A = new C0KE(1);
            j7m.A04 = new C0KE(1);
            j7m.A0D = new C0KE(1);
            j7m.A03 = new C0KE(1);
            j7m.A08 = new C0KE(1);
            j7m.A07 = new C0KE(1);
            j7m.A06 = new C0KE(1);
            j7m.A09 = new C0KE(1);
            j7m.A0B = new C0KE(1);
            j7m.A0E = fbUserSession;
            j7m.A00 = context;
            Preconditions.checkNotNull(viewGroup);
            j7m.A02 = viewGroup;
            j7m.A01 = LayoutInflater.from(context);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c42348K4b.A0X = j7m;
            c42348K4b.A06 = AbstractC36437HSs.A08(context);
            c42348K4b.A05 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
            C113475Ty c113475Ty = new C113475Ty((C113465Tw) c271918dA00.get());
            c113475Ty.A05 = true;
            c113475Ty.A09(C865641e.A03(40.0d, 3.0d));
            c42348K4b.A0b = c113475Ty;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c42348K4b;
        } finally {
        }
    }

    public C27161Cps A0s(S3Y s3y) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(s3y, 1);
            C27161Cps c27161Cps = new C27161Cps();
            c27161Cps.A01 = s3y;
            c27161Cps.A00 = AbstractC22354AkF.A0D();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c27161Cps;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public MsgrQuicksnapMarkDeletedUsecase A0t(FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(fbUserSession, 1);
            MsgrQuicksnapMarkDeletedUsecase msgrQuicksnapMarkDeletedUsecase = new MsgrQuicksnapMarkDeletedUsecase();
            msgrQuicksnapMarkDeletedUsecase.A00 = fbUserSession;
            msgrQuicksnapMarkDeletedUsecase.A02 = AbstractC29061Hl.A02(fbUserSession, 82736);
            msgrQuicksnapMarkDeletedUsecase.A01 = C273518x.A00(68081);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return msgrQuicksnapMarkDeletedUsecase;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public GBA A0u(Context context, HM6 hm6) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(hm6, 2);
            GBA gba = new GBA();
            gba.A00 = context;
            gba.A06 = hm6;
            gba.A01 = C273518x.A00(99815);
            gba.A02 = C273318u.A01(context, 99814);
            gba.A03 = C273318u.A01(context, 66204);
            gba.A04 = C273318u.A00(66848);
            gba.A05 = C273318u.A00(67006);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return gba;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C41703Jm6 A0v(Context context, FbUserSession fbUserSession, InterfaceC44610KzU interfaceC44610KzU, C2B8 c2b8, C43961wV c43961wV) {
        AbstractC272018e.A0F(this);
        try {
            C41703Jm6 c41703Jm6 = new C41703Jm6();
            c41703Jm6.A01 = fbUserSession;
            c41703Jm6.A00 = context;
            c41703Jm6.A08 = c43961wV;
            c41703Jm6.A06 = interfaceC44610KzU;
            c41703Jm6.A07 = c2b8;
            C273418w c273418wA00 = C273518x.A00(66086);
            c41703Jm6.A05 = c273418wA00;
            c41703Jm6.A02 = C273518x.A00(67782);
            c41703Jm6.A04 = C273518x.A00(66946);
            c41703Jm6.A03 = AbstractC165607oQ.A0M();
            EnumEntries enumEntries = FN5.A01;
            C2B8 c2b82 = C2B8.A0S;
            boolean z = true;
            c41703Jm6.A0B = c2b8 == c2b82 && AbstractC36439HSu.A1a(c273418wA00) && C18N.A1X(C1CO.A08(), 36321052370551916L) && !(AbstractC36439HSu.A1a(c41703Jm6.A05) && C18N.A1X(C1CO.A08(), 36321052372649080L));
            if (c2b8 != c2b82 || ((!AbstractC36439HSu.A1a(c41703Jm6.A05) || !C18N.A1X(C1CO.A08(), 36321052370551916L)) && (!AbstractC36439HSu.A1a(c41703Jm6.A05) || !C18N.A1X(C1CO.A08(), 36321052372649080L)))) {
                z = false;
            }
            c41703Jm6.A0A = z;
            c41703Jm6.A09 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c41703Jm6;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public G4l A0w(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            G4l g4l = new G4l();
            g4l.A02 = C271818c.A00(16397);
            g4l.A05 = (G8X) AbstractC272018e.A05(99349);
            g4l.A03 = C271818c.A00(101072);
            g4l.A00 = context;
            g4l.A04 = (GS4) C1C7.A04(fbUserSession, 99278);
            g4l.A01 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return g4l;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C30420EMi A0x(FbUserSession fbUserSession, Map map) {
        AbstractC272018e.A0F(this);
        try {
            String str = C30420EMi.A03;
            C24750yX.A0G(fbUserSession, 1);
            C30420EMi c30420EMi = new C30420EMi();
            c30420EMi.A00 = fbUserSession;
            c30420EMi.A02 = map;
            c30420EMi.A01 = AbstractC165607oQ.A0O();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c30420EMi;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C35360Gqh A0y(FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            C35360Gqh c35360Gqh = new C35360Gqh();
            c35360Gqh.A03 = new C056602h(new EGU(c35360Gqh, 15));
            c35360Gqh.A02 = (C41321rL) C272118f.A01(66086);
            c35360Gqh.A01 = (AnonymousClass649) AbstractC272018e.A05(49319);
            c35360Gqh.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c35360Gqh;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C32970FgM A0z(ScheduledExecutorService scheduledExecutorService) {
        AbstractC272018e.A0F(this);
        try {
            C32970FgM c32970FgM = new C32970FgM();
            c32970FgM.A02 = scheduledExecutorService;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32970FgM;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public EZL A10(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            EZL ezl = new EZL((C5R9) C272118f.A01(49440), (C47P) C272118f.A01(98421));
            ezl.A00 = context;
            ezl.A02 = (GT3) AbstractC272018e.A07(context, 100224);
            ezl.A01 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ezl;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C201109gP A11(Context context) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(context, 1);
            C201109gP c201109gP = new C201109gP();
            c201109gP.A00 = context;
            c201109gP.A01 = C273518x.A00(100027);
            c201109gP.A02 = C273518x.A00(66024);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c201109gP;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public GCK A12(ThreadKey threadKey) {
        AbstractC272018e.A0F(this);
        try {
            GCK gck = new GCK();
            gck.A00 = AbstractC36436HSr.A0Y();
            gck.A01 = threadKey;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return gck;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C35536Gtz A13(FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m) {
        AbstractC272018e.A0F(this);
        try {
            C35536Gtz c35536Gtz = new C35536Gtz();
            c35536Gtz.A02 = C271918d.A00(98363);
            c35536Gtz.A00 = fbUserSession;
            c35536Gtz.A01 = interfaceC875145m;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c35536Gtz;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C35537Gu0 A14(Context context, FbUserSession fbUserSession, HO1 ho1) {
        AbstractC272018e.A0F(this);
        try {
            C35537Gu0 c35537Gu0 = new C35537Gu0();
            c35537Gu0.A02 = C271818c.A00(66042);
            c35537Gu0.A03 = C271918d.A00(147489);
            c35537Gu0.A01 = fbUserSession;
            c35537Gu0.A00 = context;
            c35537Gu0.A04 = ho1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c35537Gu0;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public EGW A15(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            EGW egw = new EGW();
            egw.A0E = C271818c.A00(65723);
            egw.A05 = (C1XE) C272118f.A01(114737);
            egw.A0I = (C33403Fp3) AbstractC272018e.A05(100350);
            egw.A0G = (C100864nP) C272118f.A01(49388);
            egw.A0F = (GI8) C272118f.A01(100339);
            egw.A0D = C271818c.A00(16434);
            egw.A0A = C271818c.A00(16587);
            egw.A08 = C271818c.A00(131140);
            egw.A07 = C271818c.A00(16753);
            egw.A06 = C271818c.A00(16424);
            egw.A09 = AbstractC93744aC.A0G();
            egw.A0B = C271918d.A00(65926);
            egw.A0J = (Ff6) AbstractC272018e.A07(context, 100334);
            egw.A0C = AbstractC93734aB.A0L(fbUserSession, 68611);
            egw.A0H = (C51S) C28231Dh.A01(context, 65901);
            egw.A01 = fbUserSession;
            egw.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return egw;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C35508GtX A16(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, AbstractC32953Ffv abstractC32953Ffv) {
        AbstractC272018e.A0F(this);
        try {
            AbstractC22363AkO.A1U(context, fbUserSession, threadSummary, c0x0);
            C35508GtX c35508GtX = new C35508GtX();
            C1722582r c1722582r = (C1722582r) AbstractC272018e.A05(67542);
            c35508GtX.A0C = c1722582r;
            c35508GtX.A08 = C273318u.A01(context, 66826);
            c35508GtX.A0D = AbstractC93754aD.A0Y(context);
            c35508GtX.A05 = C273318u.A00(67541);
            c35508GtX.A06 = C273318u.A01(context, 66318);
            c35508GtX.A07 = C273318u.A01(context, 16689);
            c35508GtX.A09 = threadSummary;
            c35508GtX.A00 = context;
            c35508GtX.A02 = fbUserSession;
            c35508GtX.A01 = c0x0;
            c35508GtX.A0A = abstractC32953Ffv;
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            c1722582r.A03 = c35508GtX;
            c1722582r.A00 = context;
            C273418w.A0G(c1722582r.A06);
            EnumC32520FNw enumC32520FNwA01 = GR6.A01(threadSummary);
            c1722582r.A01 = enumC32520FNwA01;
            C273418w.A0G(c1722582r.A05);
            C273418w.A0G(c1722582r.A07);
            c1722582r.A02 = GGE.A00(enumC32520FNwA01, FNA.A0J, GGF.A00(threadKey), threadKey.A04);
            C273418w.A0G(c35508GtX.A05);
            c35508GtX.A0B = new C34413GQe(context, threadSummary);
            c35508GtX.A04 = C273318u.A00(67367);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c35508GtX;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40269J7o A17(Context context, C0K1 c0k1) {
        AbstractC272018e.A0F(this);
        try {
            C40269J7o c40269J7o = new C40269J7o();
            c40269J7o.A0M = (C54482bo) AbstractC272018e.A05(16808);
            c40269J7o.A0K = (C51002Nl) C272118f.A01(16780);
            c40269J7o.A07 = AbstractC93744aC.A0G();
            c40269J7o.A05 = (C34370GKg) C272118f.A01(100291);
            c40269J7o.A0N = (GzH) C272118f.A01(100882);
            c40269J7o.A0Q = (HIN) C272118f.A01(100865);
            c40269J7o.A0I = (C54492bp) C272118f.A01(66076);
            c40269J7o.A0E = C271918d.A00(32977);
            c40269J7o.A08 = C271818c.A00(16876);
            c40269J7o.A02 = (C1MV) C272118f.A01(66303);
            c40269J7o.A0T = new C43226KbD(c40269J7o, 7);
            c40269J7o.A0S = new C43226KbD(c40269J7o, 8);
            c40269J7o.A01 = (Handler) C272118f.A01(32856);
            C1ZH c1zh = (C1ZH) C272118f.A01(16645);
            c40269J7o.A0P = c1zh;
            c40269J7o.A0H = (C58162j1) C272118f.A01(67398);
            c40269J7o.A0J = (C59155TjJ) C272118f.A01(115518);
            c40269J7o.A06 = (C1E2) AbstractC272018e.A05(67710);
            c40269J7o.A09 = C271818c.A00(65750);
            c40269J7o.A03 = AbstractC36440HSv.A0J();
            c40269J7o.A0F = C271818c.A00(49641);
            c40269J7o.A0C = C271818c.A00(16738);
            c40269J7o.A0A = C271918d.A00(131074);
            c40269J7o.A0D = AbstractC36436HSr.A0Y();
            c40269J7o.A0B = C271918d.A00(67575);
            c40269J7o.A0G = C271818c.A00(66952);
            c40269J7o.A04 = (C02P) AbstractC93734aB.A11();
            c40269J7o.A00 = context;
            c40269J7o.A0L = (JYH) AbstractC272018e.A07(context, 115055);
            c40269J7o.A0O = c1zh.A00(C18M.A00(216));
            c40269J7o.A0R = c0k1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40269J7o;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public RAJ A18(Context context, FbUserSession fbUserSession, C174888Ek c174888Ek) {
        AbstractC272018e.A0F(this);
        try {
            RAJ raj = new RAJ();
            raj.A00 = FbInjector.A00();
            raj.A05 = C271818c.A00(16469);
            raj.A04 = C271918d.A00(148443);
            raj.A06 = AbstractC93744aC.A0F();
            raj.A07 = C271918d.A00(132728);
            raj.A01 = fbUserSession;
            raj.A08 = (C8ER) AbstractC272018e.A07(context, 66331);
            raj.A03 = c174888Ek;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return raj;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C41965Jsa A19(C118825ig c118825ig, String str, String str2, String str3, List list, List list2, boolean z) {
        AbstractC272018e.A0F(this);
        try {
            C41965Jsa c41965Jsa = new C41965Jsa();
            c41965Jsa.A04 = (C84883x4) C272118f.A01(81950);
            c41965Jsa.A02 = ECG.A0B();
            c41965Jsa.A01 = AbstractC36440HSv.A0J();
            c41965Jsa.A03 = (JO6) C28231Dh.A01(c118825ig.A00, 115250);
            c41965Jsa.A07 = str;
            c41965Jsa.A0A = str2;
            c41965Jsa.A0E = list;
            c41965Jsa.A0D = list2;
            c41965Jsa.A05 = c118825ig;
            c41965Jsa.A09 = str3;
            c41965Jsa.A0H = z;
            c41965Jsa.A0F = AnonymousClass001.A0w();
            c41965Jsa.A0G = AnonymousClass001.A0x();
            c41965Jsa.A00 = new Handler();
            c41965Jsa.A06 = new KSS(c41965Jsa);
            c41965Jsa.A0B = AnonymousClass001.A0w();
            Set set = C41965Jsa.A0I;
            set.add("GDPR_VARIABLE_MATCH");
            set.add("substring");
            AbstractC42032JuC.A02(c118825ig).A02 = new C42606KEa(c41965Jsa);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c41965Jsa;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C118725iW A1A(FbUserSession fbUserSession, String str) {
        AbstractC272018e.A0F(this);
        try {
            C118725iW c118725iW = new C118725iW();
            c118725iW.A01 = AbstractC36436HSr.A0X();
            c118725iW.A03 = new ConcurrentHashMap();
            c118725iW.A04 = false;
            c118725iW.A00 = fbUserSession;
            c118725iW.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c118725iW;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C118735iX A1B(FbUserSession fbUserSession, String str) {
        AbstractC272018e.A0F(this);
        try {
            C118735iX c118735iX = new C118735iX();
            c118735iX.A02 = C271918d.A00(115513);
            c118735iX.A01 = AbstractC93744aC.A0H();
            c118735iX.A00 = fbUserSession;
            c118735iX.A03 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c118735iX;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C48719NNc A1C(Context context) {
        AbstractC272018e.A0F(this);
        try {
            C48719NNc c48719NNc = new C48719NNc();
            c48719NNc.A01 = (C02P) AbstractC93734aB.A11();
            c48719NNc.A02 = AbstractC36437HSs.A0i(context);
            c48719NNc.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c48719NNc;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C46986MZh A1D(Preference preference) {
        AbstractC272018e.A0F(this);
        try {
            C46986MZh c46986MZh = new C46986MZh();
            c46986MZh.A00 = preference;
            c46986MZh.A01 = C18N.A0L();
            NRF nrf = new NRF();
            nrf.A00 = c46986MZh;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c46986MZh.A02 = nrf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46986MZh;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public AnonymousClass624 A1E(FbUserSession fbUserSession, InterfaceC112105Nb interfaceC112105Nb) {
        AbstractC272018e.A0F(this);
        try {
            int iA04 = AbstractC93754aD.A04(fbUserSession, interfaceC112105Nb, 1);
            AnonymousClass624 anonymousClass624 = new AnonymousClass624();
            anonymousClass624.A00 = fbUserSession;
            anonymousClass624.A04 = interfaceC112105Nb;
            anonymousClass624.A01 = C273518x.A00(65608);
            anonymousClass624.A06 = AbstractC29461Jl.A01();
            anonymousClass624.A05 = C17700kr.A00;
            anonymousClass624.A03 = new H6F(anonymousClass624, 3);
            anonymousClass624.A02 = new C9TX(anonymousClass624, iA04);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return anonymousClass624;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public NotesReactionsManager A1F(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            NotesReactionsManager notesReactionsManager = new NotesReactionsManager();
            notesReactionsManager.A01 = fbUserSession;
            notesReactionsManager.A00 = context;
            notesReactionsManager.A02 = C273318u.A00(83131);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return notesReactionsManager;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public NotesCreationScreenInfoManager A1G(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            NotesCreationScreenInfoManager notesCreationScreenInfoManager = new NotesCreationScreenInfoManager();
            notesCreationScreenInfoManager.A01 = fbUserSession;
            notesCreationScreenInfoManager.A00 = context;
            notesCreationScreenInfoManager.A02 = C273318u.A00(68418);
            notesCreationScreenInfoManager.A03 = (C126815yE) C1C7.A05(fbUserSession, 83208);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return notesCreationScreenInfoManager;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public NM5 A1H(Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.Creative creative, QuickPromotionDefinition quickPromotionDefinition, String str) {
        AbstractC272018e.A0F(this);
        try {
            AbstractC22363AkO.A1U(context, fbUserSession, quickPromotionDefinition, str);
            C24750yX.A0G(creative, 5);
            NM5 nm5 = new NM5();
            nm5.A00 = context;
            nm5.A01 = fbUserSession;
            nm5.A0C = quickPromotionDefinition;
            nm5.A0D = str;
            nm5.A0B = creative;
            nm5.A02 = interstitialTrigger;
            nm5.A05 = C18N.A0L();
            nm5.A04 = AbstractC93734aB.A0d();
            nm5.A03 = C273318u.A00(131655);
            nm5.A07 = C27791Ba.A00(context, 131117);
            nm5.A06 = C273518x.A00(131098);
            nm5.A0A = C273318u.A00(115634);
            nm5.A08 = C273318u.A00(131689);
            nm5.A09 = C273318u.A00(115633);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return nm5;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40294J8p A1I(FbUserSession fbUserSession, C37343HoH c37343HoH) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(fbUserSession, 1);
            C40294J8p c40294J8p = new C40294J8p();
            c40294J8p.A00 = fbUserSession;
            c40294J8p.A06 = AbstractC93734aB.A0W();
            Context contextA0B = AbstractC93734aB.A0B(c37343HoH);
            c40294J8p.A01 = C273318u.A01(contextA0B, 114841);
            c40294J8p.A04 = C273318u.A00(115636);
            c40294J8p.A09 = new C43226KbD(contextA0B, 22);
            c40294J8p.A02 = C27791Ba.A00(contextA0B, 114764);
            c40294J8p.A03 = C27791Ba.A00(contextA0B, 115310);
            c40294J8p.A05 = C27791Ba.A00(contextA0B, 115509);
            c40294J8p.A07 = c37343HoH;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40294J8p;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public A4V A1J(Activity activity) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(activity, 1);
            A4V a4v = new A4V();
            a4v.A03 = ((C186188pa) C271918d.A00(135).get()).A0C(activity);
            a4v.A00 = activity;
            a4v.A01 = activity;
            a4v.A02 = C27791Ba.A00(activity, 131201);
            a4v.A04 = AnonymousClass016.A01(new C50888OgQ(a4v, 2));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return a4v;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40818JTt A1K(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            long j = C40818JTt.A06;
            C24750yX.A0H(fbUserSession, 1, context);
            C40818JTt c40818JTt = new C40818JTt();
            c40818JTt.A01 = fbUserSession;
            c40818JTt.A00 = context;
            Integer num = C0RG.A0C;
            c40818JTt.A05 = AnonymousClass016.A00(num, new C43359Ke7(c40818JTt));
            EnumC28201Db enumC28201Db = EnumC28201Db.A02;
            c40818JTt.A03 = C28L.A00(CallerContext.A0B(AbstractC22351AkC.A00(37)), enumC28201Db, 0, true, false, false);
            c40818JTt.A04 = AnonymousClass016.A00(num, new C50888OgQ(c40818JTt, 8));
            c40818JTt.A02 = C273318u.A01(context, 66827);
            ((C37061is) C18N.A0q(c40818JTt.A05)).A09(EnumC28011By.A0M);
            C37061is c37061is = (C37061is) C18N.A0q(c40818JTt.A05);
            if (c37061is.A06 != enumC28201Db) {
                c37061is.A06 = enumC28201Db;
                C37061is.A08(c37061is, false);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40818JTt;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40262J7d A1L(Context context, FbUserSession fbUserSession, JOX jox, Sticker sticker, int i, boolean z) {
        AbstractC272018e.A0F(this);
        try {
            C24750yX.A0G(context, 2);
            C40262J7d c40262J7d = new C40262J7d();
            c40262J7d.A02 = fbUserSession;
            c40262J7d.A01 = context;
            c40262J7d.A05 = sticker;
            c40262J7d.A00 = i;
            c40262J7d.A04 = jox;
            c40262J7d.A03 = C273318u.A00(68588);
            c40262J7d.A06 = ((AbstractC22422AlM) C28231Dh.A01(context, 82081)).B74(sticker, z);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40262J7d;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C146426sY A1M(Context context, FbUserSession fbUserSession, EBH ebh, InterfaceC163967lM interfaceC163967lM, boolean z) {
        AbstractC272018e.A0F(this);
        try {
            return new C146426sY(context, fbUserSession, ebh, interfaceC163967lM, z);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public K95 A1N(int i) {
        AbstractC272018e.A0F(this);
        try {
            K95 k95 = new K95();
            k95.A01 = FbInjector.A00();
            k95.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return k95;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public NQ2 A1O(Activity activity) {
        long j;
        boolean z;
        LithoView lithoView;
        AbstractC272018e.A0F(this);
        try {
            NQ2 nq2 = new NQ2();
            nq2.A03 = C271818c.A00(49157);
            nq2.A07 = C271918d.A00(115048);
            nq2.A05 = C271818c.A00(49371);
            nq2.A04 = C271818c.A00(131141);
            nq2.A06 = C271918d.A00(98545);
            nq2.A02 = C271818c.A00(49378);
            nq2.A01 = new C51713Oyh(nq2, 3);
            nq2.A0B = new C45183LWd(nq2);
            if (activity instanceof FbFragmentActivity) {
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) activity;
                C07Y c07yA2i = fbFragmentActivity.A2i();
                C48708NLv c48708NLv = c07yA2i.A03;
                c07yA2i.A03 = null;
                j = fbFragmentActivity.A2i().A00;
                if (c48708NLv != null && ((lithoView = c48708NLv.A03) == null || lithoView.getParent() == null)) {
                    nq2.A09 = c48708NLv;
                    z = false;
                }
                nq2.A0C = z;
                nq2.A00 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nq2;
            }
            j = -1;
            nq2.A09 = new C48708NLv(C271918d.A00(66216));
            z = true;
            nq2.A0C = z;
            nq2.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return nq2;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x003c A[Catch: all -> 0x023d, TryCatch #2 {all -> 0x023d, blocks: (B:129:0x0003, B:133:0x0055, B:135:0x0063, B:137:0x006c, B:138:0x008e, B:140:0x00e2, B:144:0x0177, B:149:0x01b8, B:154:0x0214, B:158:0x0239, B:159:0x023c, B:141:0x0129, B:143:0x0169, B:132:0x003c, B:145:0x017c, B:148:0x01ac, B:150:0x01c5, B:152:0x01e7, B:153:0x01ef), top: B:167:0x0003, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JYO A1P(Context context, FbUserSession fbUserSession, C58462jc c58462jc, C32650FTk c32650FTk, J5I j5i, L0R l0r, boolean z) {
        boolean z2;
        EnumC40012Iyb enumC40012Iyb;
        EnumC40012Iyb enumC40012Iyb2;
        Object c42370K4y;
        ImmutableMap.Builder builder;
        AbstractC272018e.A0F(this);
        try {
            JYO jyo = new JYO();
            jyo.A08 = (C41615JkV) C272118f.A01(115073);
            HTL htlA0s = AbstractC36435HSq.A0s(397);
            jyo.A05 = htlA0s;
            jyo.A00 = context;
            HTL htlA0s2 = AbstractC36435HSq.A0s(398);
            jyo.A04 = htlA0s2;
            jyo.A0C = l0r;
            jyo.A03 = c58462jc;
            jyo.A02 = c58462jc.A15();
            jyo.A06 = c32650FTk;
            if (z) {
                C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1354792126, 1675310908);
                C28051Cd c28051Cd = C41615JkV.A05;
                if (c58462jcA0K == null || !c58462jcA0K.getBooleanValue(1470747746)) {
                    z2 = true;
                    ImmutableMap.Builder builderA0O = C18O.A0O();
                    enumC40012Iyb2 = EnumC40012Iyb.START;
                    String string = enumC40012Iyb2.toString();
                    C24750yX.A0G(string, 0);
                    C42368K4w c42368K4w = new C42368K4w();
                    c42368K4w.A00 = string;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0O.put(enumC40012Iyb2, c42368K4w);
                    enumC40012Iyb = EnumC40012Iyb.INTRO;
                    builder = builderA0O;
                    c42370K4y = new C42370K4y(jyo);
                } else {
                    z2 = false;
                    ImmutableMap.Builder builderA0O2 = C18O.A0O();
                    enumC40012Iyb = EnumC40012Iyb.START;
                    enumC40012Iyb2 = enumC40012Iyb;
                    String string2 = enumC40012Iyb.toString();
                    C24750yX.A0G(string2, 0);
                    C42368K4w c42368K4w2 = new C42368K4w();
                    c42368K4w2.A00 = string2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder = builderA0O2;
                    c42370K4y = c42368K4w2;
                }
            }
            builder.put(enumC40012Iyb, c42370K4y);
            EnumC40012Iyb enumC40012Iyb3 = EnumC40012Iyb.FIRSTPAGE;
            builder.put(enumC40012Iyb3, new C39074Ifk(jyo));
            EnumC40012Iyb enumC40012Iyb4 = EnumC40012Iyb.SURVEYBODY;
            builder.put(enumC40012Iyb4, new K50(jyo));
            EnumC40012Iyb enumC40012Iyb5 = EnumC40012Iyb.OUTRO;
            builder.put(enumC40012Iyb5, new C42371K4z(jyo));
            EnumC40012Iyb enumC40012Iyb6 = EnumC40012Iyb.CANCELLED;
            builder.put(enumC40012Iyb6, new K51(jyo));
            EnumC40012Iyb enumC40012Iyb7 = EnumC40012Iyb.END;
            ImmutableMap immutableMapA16 = ECF.A16(builder, enumC40012Iyb7, new C42369K4x(jyo));
            jyo.A0D = immutableMapA16;
            InterfaceC44416KwK interfaceC44416KwK = (InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb2);
            C24750yX.A0G(interfaceC44416KwK, 1);
            C40308J9d c40308J9d = new C40308J9d();
            c40308J9d.A00 = interfaceC44416KwK;
            c40308J9d.A01 = AnonymousClass001.A0w();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                if (z2) {
                    InterfaceC44416KwK interfaceC44416KwK2 = (InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb2);
                    EnumC40000IyP enumC40000IyP = EnumC40000IyP.STARTSURVEY;
                    EnumC40012Iyb enumC40012Iyb8 = EnumC40012Iyb.INTRO;
                    A00(interfaceC44416KwK2, c40308J9d, immutableMapA16, enumC40012Iyb8, enumC40000IyP);
                    InterfaceC44416KwK interfaceC44416KwK3 = (InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb8);
                    EnumC40000IyP enumC40000IyP2 = EnumC40000IyP.NEXT;
                    A00(interfaceC44416KwK3, c40308J9d, immutableMapA16, enumC40012Iyb3, enumC40000IyP2);
                    InterfaceC44416KwK interfaceC44416KwK4 = (InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb8);
                    EnumC40000IyP enumC40000IyP3 = EnumC40000IyP.CANCEL;
                    A00(interfaceC44416KwK4, c40308J9d, immutableMapA16, enumC40012Iyb6, enumC40000IyP3);
                    A01(c40308J9d, immutableMapA16, enumC40012Iyb3, enumC40012Iyb4, enumC40000IyP2);
                    A00((InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb4), c40308J9d, immutableMapA16, enumC40012Iyb4, enumC40000IyP2);
                    A01(c40308J9d, immutableMapA16, enumC40012Iyb5, enumC40012Iyb7, enumC40000IyP2);
                    A01(c40308J9d, immutableMapA16, enumC40012Iyb6, enumC40012Iyb7, enumC40000IyP2);
                    A00((InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb4), c40308J9d, immutableMapA16, enumC40012Iyb5, EnumC40000IyP.COMPLETE);
                    A01(c40308J9d, immutableMapA16, enumC40012Iyb3, enumC40012Iyb6, enumC40000IyP3);
                    A01(c40308J9d, immutableMapA16, enumC40012Iyb4, enumC40012Iyb6, enumC40000IyP3);
                } else {
                    A00((InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb2), c40308J9d, immutableMapA16, enumC40012Iyb3, EnumC40000IyP.STARTSURVEY);
                    InterfaceC44416KwK interfaceC44416KwK5 = (InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb3);
                    EnumC40000IyP enumC40000IyP4 = EnumC40000IyP.NEXT;
                    A00(interfaceC44416KwK5, c40308J9d, immutableMapA16, enumC40012Iyb4, enumC40000IyP4);
                    A00((InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb4), c40308J9d, immutableMapA16, enumC40012Iyb4, enumC40000IyP4);
                    A01(c40308J9d, immutableMapA16, enumC40012Iyb5, enumC40012Iyb7, enumC40000IyP4);
                    A01(c40308J9d, immutableMapA16, enumC40012Iyb6, enumC40012Iyb7, enumC40000IyP4);
                    A00((InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb4), c40308J9d, immutableMapA16, enumC40012Iyb5, EnumC40000IyP.COMPLETE);
                    InterfaceC44416KwK interfaceC44416KwK6 = (InterfaceC44416KwK) immutableMapA16.get(enumC40012Iyb3);
                    EnumC40000IyP enumC40000IyP5 = EnumC40000IyP.CANCEL;
                    A00(interfaceC44416KwK6, c40308J9d, immutableMapA16, enumC40012Iyb6, enumC40000IyP5);
                    A01(c40308J9d, immutableMapA16, enumC40012Iyb4, enumC40012Iyb6, enumC40000IyP5);
                }
            } catch (C79303mM e) {
                C18960nH.A0M("Survey Remix: ", "%s %s: The SurveyManager State machine was not initialized correctly. THIS MUST BE FIXED AND WILL BREAK SURVEY DELIVERY!", e, "Survey Remix: ", "SurveyManager");
                c40308J9d = null;
            }
            jyo.A01 = c40308J9d;
            AbstractC272018e.A0F(htlA0s2);
            try {
                K4S k4s = new K4S();
                k4s.A01 = (C35261ff) C272118f.A01(16661);
                C271818c c271818cA0F = AbstractC93744aC.A0F();
                k4s.A04 = C271818c.A00(16422);
                k4s.A00 = context;
                c271818cA0F.get();
                k4s.A06 = ((FbSharedPreferences) c271818cA0F.get()).Ac7(HUS.A00, false);
                k4s.A05 = j5i;
                k4s.A03 = c58462jc;
                k4s.A02 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                jyo.A0B = k4s;
                C58462jc c58462jc2 = jyo.A02;
                AbstractC272018e.A0F(htlA0s);
                C42011Jtk c42011Jtk = new C42011Jtk();
                c42011Jtk.A04 = (C41615JkV) C272118f.A01(115073);
                c42011Jtk.A08 = new Random();
                c42011Jtk.A01 = fbUserSession;
                C58462jc c58462jcA0K2 = C18N.A0K(c58462jc2, 592157427, 1012143089);
                if (c58462jcA0K2 == null) {
                    C18960nH.A0G("Survey Remix: ", "Survey Flow is null.");
                } else {
                    c42011Jtk.A02 = c58462jcA0K2;
                    c42011Jtk.A07 = AnonymousClass001.A0t();
                    c42011Jtk.A00 = 0;
                    c42011Jtk.A06 = AnonymousClass001.A0t();
                    c42011Jtk.A03 = (C38017I4k) c58462jcA0K2.A0L(-1982999361, C38017I4k.class, 1802722879);
                    c42011Jtk.A09 = false;
                    c42011Jtk.A05 = k4s;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                jyo.A0A = c42011Jtk;
                C58462jc c58462jcA0K3 = C18N.A0K(c58462jc, -1354792126, 1675310908);
                C28051Cd c28051Cd2 = C41615JkV.A05;
                J2P j2p = new J2P();
                j2p.A00 = c58462jcA0K3;
                jyo.A09 = j2p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jyo;
            } finally {
                AbstractC272018e.A0D();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public J5K A1Q(Context context) {
        AbstractC272018e.A0F(this);
        try {
            J5K j5k = new J5K();
            int iA00 = C0CS.A00(context, 3.0f);
            j5k.A01 = iA00;
            int iA002 = C0CS.A00(context, 6.0f);
            j5k.A00 = iA002;
            j5k.A03 = (iA002 * 3) + (iA00 * 2);
            j5k.A02 = iA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return j5k;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C6Hx A1R(int i) {
        AbstractC272018e.A0F(this);
        try {
            return new C6Hx(i);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C40983JaD A1S(Context context, Path path, Drawable drawable, CallerContext callerContext, ContextChain contextChain, C53512a1 c53512a1, C53612aB c53612aB, C53872ab c53872ab, float f, int i, int i2, int i3, boolean z) {
        AbstractC272018e.A0F(this);
        try {
            C40983JaD c40983JaD = new C40983JaD();
            c40983JaD.A08 = null;
            c40983JaD.A0B = null;
            c40983JaD.A0C = null;
            c40983JaD.A0G = C271818c.A00(16782);
            c40983JaD.A0N = true;
            c40983JaD.A0F = C271918d.A00(16804);
            c40983JaD.A0E = C271818c.A00(16440);
            c40983JaD.A05 = context;
            c40983JaD.A0I = c53512a1;
            c40983JaD.A0M = z;
            c40983JaD.A03 = i;
            c40983JaD.A02 = i2;
            c40983JaD.A07 = drawable;
            c40983JaD.A0L = c53872ab;
            c40983JaD.A00 = f;
            c40983JaD.A0J = c53612aB;
            c40983JaD.A01 = i3;
            c40983JaD.A06 = path;
            c40983JaD.A09 = callerContext;
            c40983JaD.A0A = contextChain;
            c40983JaD.A0K = new C53892ad(context.getResources());
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c40983JaD;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public J5N A1T(Uri uri, Op0 op0, ImmutableList immutableList) {
        AbstractC272018e.A0F(this);
        try {
            AbstractC22360AkL.A1N(uri, op0);
            J5N j5n = new J5N();
            j5n.A01 = AbstractC165607oQ.A0K();
            j5n.A00 = AbstractC93734aB.A0d();
            j5n.A02 = C273518x.A00(114781);
            C4KU c4ku = (C4KU) AbstractC36436HSr.A0p();
            InterfaceC55907Rs9 interfaceC55907Rs9 = (InterfaceC55907Rs9) AbstractC272018e.A05(68624);
            C0NH c0nhA0O = C18P.A0O();
            C40459JFc c40459JFc = new C40459JFc();
            boolean zA1W = C18O.A1W(op0, Op0.A02);
            j5n.A03 = new C53915QiX(uri, (InterfaceC17960lN) C273418w.A0D(j5n.A00), interfaceC55907Rs9, c4ku, c40459JFc, new KHJ(c0nhA0O), new C54521R9i(j5n), immutableList, ECH.A18(j5n.A01), zA1W);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return j5n;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public RA7 A1U(C53908QiQ c53908QiQ, boolean z) {
        AbstractC272018e.A0F(this);
        try {
            RA7 ra7 = new RA7();
            ra7.A0Q = z;
            ra7.A0K = true;
            float[] fArr = new float[16];
            ra7.A0S = fArr;
            ra7.A0A = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            ra7.A0P = true;
            ra7.A0N = true;
            C273418w c273418wA00 = C273518x.A00(32785);
            ra7.A0G = c273418wA00;
            ra7.A0F = C273318u.A00(115480);
            ra7.A0O = true;
            ra7.A0E = (C2DT) C273418w.A0D(c273418wA00);
            if (c53908QiQ == null) {
                c53908QiQ = new C53908QiQ(null, C53908QiQ.A01);
            }
            ra7.A0H = c53908QiQ;
            C8DA c8da = new C8DA(c53908QiQ.positionData);
            ra7.A0D = c8da;
            Matrix.setIdentityM(fArr, 0);
            C8DB c8db = new C8DB(4);
            c8db.A00 = 5;
            c8db.A00(c8da, "aPosition");
            c8db.A00(new C8DA(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f}), AbstractC165597oP.A00(399));
            ra7.A0C = new C8DC(c8db);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ra7;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C54582RBr A1V(FbUserSession fbUserSession, QYO qyo, InterfaceC55825RqL interfaceC55825RqL) {
        AbstractC272018e.A0F(this);
        try {
            C18P.A1J(fbUserSession, interfaceC55825RqL);
            C54582RBr c54582RBr = new C54582RBr();
            c54582RBr.A00 = fbUserSession;
            c54582RBr.A01 = qyo;
            c54582RBr.A02 = interfaceC55825RqL;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c54582RBr;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public I00 A1W(Context context, ImmutableList immutableList, boolean z) {
        AbstractC272018e.A0F(this);
        try {
            I00 i00 = new I00(context, AbstractC41929Jru.A03(context) ? 2 : 1);
            i00.A02 = AbstractC36440HSv.A0J();
            i00.A03 = (PhoneNumberUtil) C272118f.A01(131168);
            i00.A0A = z;
            i00.A08 = (immutableList == null || immutableList.size() == 0) ? ImmutableList.copyOf(Locale.getISOCountries()) : ImmutableList.copyOf((Collection) immutableList);
            i00.A0F(" ");
            View viewInflate = LayoutInflater.from(i00.A0F).inflate(C01932._name_removed__res_0x7f1e0163, i00.A0I);
            i00.A00 = viewInflate;
            i00.A05 = (SearchEditText) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b05d9);
            i00.A07 = (BetterListView) i00.A00.requireViewById(R.id._name_removed__res_0x7f0b05d7);
            i00.A04 = (FbButton) i00.A00.requireViewById(R.id._name_removed__res_0x7f0b03de);
            i00.A05.requestFocus();
            i00.A06 = new C49840O0s(i00, 3);
            i00.A09 = i00.A02.A04();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = i00.A08.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                int countryCodeForRegion = i00.A03.getCountryCodeForRegion(strA0h);
                if (countryCodeForRegion != 0) {
                    Collator collator = KQC.A04;
                    arrayListA0t.add(new KQC(strA0h, AbstractC10760Rg.A0V("+", countryCodeForRegion), new Locale(i00.A09.getLanguage(), strA0h).getDisplayCountry(i00.A09)));
                }
            }
            Collections.sort(arrayListA0t);
            KQC[] kqcArr = (KQC[]) arrayListA0t.toArray(new KQC[0]);
            i00.A0B = kqcArr;
            C37271HmC c37271HmC = new C37271HmC(i00.A0F, i00, kqcArr);
            i00.A01 = c37271HmC;
            i00.A07.setAdapter((ListAdapter) c37271HmC);
            i00.A07.setOnItemClickListener(new K1H(i00, 3));
            C42131JyC.A00(i00.A05, i00, 16);
            K07.A01(i00.A04, i00, 65);
            i00.A0I.getLayoutParams().height = -1;
            i00.A0E = 1003;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return i00;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C148566wF A1X(Context context, FbUserSession fbUserSession, C0M4 c0m4, ThreadKey threadKey, Iterable iterable) {
        AbstractC272018e.A0F(this);
        try {
            return new C148566wF(context, fbUserSession, c0m4, threadKey, iterable);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C1726884q A1Y(Context context, FbUserSession fbUserSession, InterfaceC22132AgI interfaceC22132AgI, ImmutableList immutableList, String str, String str2, String str3, int i, boolean z, boolean z2) {
        AbstractC272018e.A0F(this);
        try {
            return new InterfaceC30112E8y(context, fbUserSession, interfaceC22132AgI, immutableList, str, str2, str3, i, z, z2) { // from class: X.84q
                public ImmutableList A00;
                public String A01;
                public final int A02;
                public final Context A03;
                public final FbUserSession A04;
                public final InterfaceC22132AgI A05;
                public final C1726984r A06;
                public final String A07;
                public final String A08;
                public final boolean A09;
                public final boolean A0A;

                public C1726884q(Context context2, FbUserSession fbUserSession2, InterfaceC22132AgI interfaceC22132AgI2, ImmutableList immutableList2, String str4, String str22, String str32, int i2, boolean z3, boolean z22) {
                    C271918d c271918d = new C271918d(65536);
                    this.A06 = new C1726984r();
                    this.A03 = context2;
                    this.A04 = fbUserSession2;
                    this.A02 = i2;
                    this.A09 = z3;
                    this.A0A = z22;
                    this.A08 = str4;
                    this.A07 = str22;
                    this.A05 = interfaceC22132AgI2 == null ? (InterfaceC22132AgI) c271918d.get() : interfaceC22132AgI2;
                    this.A00 = immutableList2;
                    this.A01 = str32;
                }

                @Override // p000X.InterfaceC30112E8y
                public /* bridge */ /* synthetic */ ListenableFuture DCL(Object obj) {
                    String str4 = (String) obj;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C58472je c58472je = new C58472je(65);
                    boolean z3 = this.A09;
                    C9YF c9yf = z3 ? C9YF.A04 : C9YF.A02;
                    ImmutableMap immutableMap = AbstractC205119oD.A01;
                    Object obj2 = immutableMap.get(c9yf);
                    if (obj2 == null) {
                        throw AnonymousClass001.A0P("Media type can't be null.");
                    }
                    c58472je.A0B("type", (ImmutableList) obj2);
                    Integer numValueOf = Integer.valueOf(this.A02);
                    c58472je.A09(Property.ICON_TEXT_FIT_HEIGHT, numValueOf);
                    if (this.A0A) {
                        c58472je.A0A("animation_type", "PREVIEW");
                    }
                    builder.add((Object) c58472je);
                    if (z3) {
                        C58472je c58472je2 = new C58472je(65);
                        Object obj3 = immutableMap.get(C9YF.A04);
                        if (obj3 == null) {
                            throw AnonymousClass001.A0P("Media type can't be null.");
                        }
                        c58472je2.A0B("type", (ImmutableList) obj3);
                        c58472je2.A09(Property.ICON_TEXT_FIT_HEIGHT, numValueOf);
                        c58472je2.A0A("animation_type", "STILL");
                        builder.add((Object) c58472je2);
                    }
                    if (TextUtils.isEmpty(str4)) {
                        str4 = this.A01;
                    }
                    C58472je c58472je3 = new C58472je(61);
                    c58472je3.A0A("query", str4 == null ? "" : str4);
                    c58472je3.A0A("query_type", TextUtils.isEmpty(str4) ? "TRENDING" : "SEARCH");
                    c58472je3.A0A("search_interface", this.A08);
                    c58472je3.A0A("filter_type", this.A07);
                    c58472je3.A09("num", 40);
                    c58472je3.A0B("result_types", ImmutableList.m411of((Object) "ANIMATION"));
                    C58472je c58472je4 = new C58472je(59);
                    c58472je4.A0B("type", AbstractC205119oD.A00);
                    c58472je4.A09(Property.ICON_TEXT_FIT_HEIGHT, numValueOf);
                    c58472je3.A0B("app_icon_params", ImmutableList.m411of((Object) c58472je4));
                    c58472je3.A0A("group_by", "UNGROUPED");
                    c58472je3.A0A("group_id", null);
                    c58472je3.A0B("media_params", builder.build());
                    ImmutableList immutableList2 = this.A00;
                    if (immutableList2 != null && !immutableList2.isEmpty()) {
                        c58472je3.A0B("allowed_app_fbids", immutableList2);
                    }
                    C84783ws c64352vo = new C64352vo(134);
                    InterfaceC22132AgI interfaceC22132AgI2 = this.A05;
                    FbUserSession fbUserSession2 = this.A04;
                    interfaceC22132AgI2.A5Q(c58472je3);
                    c64352vo.A02(c58472je3, "request");
                    C84793wt c84793wtAdA = interfaceC22132AgI2.AdA(c64352vo);
                    C1OB c1obA02 = C1O9.A02(fbUserSession2);
                    AbstractC93734aB.A1N(c84793wtAdA, 195771409088126L);
                    return C2AA.A01(this.A06, c1obA02.A03(c84793wtAdA));
                }
            };
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C43266Kbv A1Z() {
        AbstractC272018e.A0F(this);
        try {
            C43266Kbv c43266Kbv = new C43266Kbv();
            c43266Kbv.A00 = AbstractC93734aB.A0X();
            c43266Kbv.A02 = C273318u.A00(66265);
            c43266Kbv.A01 = AbstractC165607oQ.A0L();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c43266Kbv;
        } finally {
            AbstractC272018e.A0D();
        }
    }
}

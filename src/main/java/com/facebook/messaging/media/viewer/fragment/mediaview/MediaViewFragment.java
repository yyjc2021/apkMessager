package com.facebook.messaging.media.viewer.fragment.mediaview;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewFragmentViewCreated;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.facebook.messaging.media.download.params.PhotoToDownload;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.facebook.messaging.media.viewer.adapter.MediaPagerAdapter$MediaSaveState;
import com.facebook.messaging.media.viewer.adapter.MediaViewPager;
import com.facebook.messaging.media.viewer.communityhighlights.model.CommunityHighlightsMediaViewerArgs;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.viewonce.nux.ViewOnceMessageNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p000X.A6a;
import p000X.AA5;
import p000X.ACH;
import p000X.ACI;
import p000X.AbstractC069908w;
import p000X.AbstractC07540Bh;
import p000X.AbstractC105624xc;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11620Va;
import p000X.AbstractC12100Xa;
import p000X.AbstractC157367Zs;
import p000X.AbstractC16250gj;
import p000X.AbstractC182408iA;
import p000X.AbstractC209819yc;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC33231bW;
import p000X.AbstractC36434HSp;
import p000X.AbstractC40450JEt;
import p000X.AbstractC43401vU;
import p000X.AbstractC44809L6o;
import p000X.AbstractC48312Ay;
import p000X.AbstractC77253iK;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C02P;
import p000X.C03H;
import p000X.C0A7;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C1079354x;
import p000X.C111895Mg;
import p000X.C113355Tl;
import p000X.C11670Vf;
import p000X.C118395hd;
import p000X.C123085qr;
import p000X.C131626Ho;
import p000X.C135586Xg;
import p000X.C136646ar;
import p000X.C137366cA;
import p000X.C145166q5;
import p000X.C147916v2;
import p000X.C157927ar;
import p000X.C158777cY;
import p000X.C158787cZ;
import p000X.C158797ca;
import p000X.C160517fd;
import p000X.C1738389u;
import p000X.C1738489v;
import p000X.C18560mS;
import p000X.C186188pa;
import p000X.C188438uU;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C194979Hm;
import p000X.C197729Uk;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1Dq;
import p000X.C1ON;
import p000X.C205749pS;
import p000X.C205759pT;
import p000X.C205769pU;
import p000X.C205779pV;
import p000X.C21297AGd;
import p000X.C21299AGf;
import p000X.C22427AlR;
import p000X.C22478AmI;
import p000X.C22554AnZ;
import p000X.C23061AwO;
import p000X.C23927BRe;
import p000X.C24750yX;
import p000X.C26922Cll;
import p000X.C26923Clm;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27451CvK;
import p000X.C27638Cz5;
import p000X.C27791Ba;
import p000X.C28504Dbu;
import p000X.C29680DwZ;
import p000X.C2A7;
import p000X.C2P5;
import p000X.C2TH;
import p000X.C33151bO;
import p000X.C34820Gfu;
import p000X.C36499HVs;
import p000X.C37629Hu2;
import p000X.C37757Hwx;
import p000X.C39238IkA;
import p000X.C39242IkF;
import p000X.C40235J5y;
import p000X.C40423JDs;
import p000X.C40424JDt;
import p000X.C40899JXc;
import p000X.C40900JXd;
import p000X.C40901JXe;
import p000X.C40995JaQ;
import p000X.C41201r9;
import p000X.C41853JqY;
import p000X.C41971Jsi;
import p000X.C41996JtR;
import p000X.C42027Ju7;
import p000X.C42057Jui;
import p000X.C42585KDf;
import p000X.C43961wV;
import p000X.C49Y;
import p000X.C4DX;
import p000X.C4EB;
import p000X.C51p;
import p000X.C54054QnB;
import p000X.C56572SIe;
import p000X.C5Q4;
import p000X.C5QQ;
import p000X.C5Rw;
import p000X.C5VO;
import p000X.C5Z2;
import p000X.C62112rg;
import p000X.C6HV;
import p000X.C6HY;
import p000X.C6HZ;
import p000X.C7Sa;
import p000X.C7U9;
import p000X.C7V4;
import p000X.C7Xo;
import p000X.C7ZS;
import p000X.C82903su;
import p000X.C84443wC;
import p000X.C866641o;
import p000X.C8s4;
import p000X.C93784aG;
import p000X.C93814aK;
import p000X.C9ZW;
import p000X.CAh;
import p000X.CHG;
import p000X.CNN;
import p000X.D3S;
import p000X.DLT;
import p000X.DOA;
import p000X.DOC;
import p000X.DialogInterfaceOnKeyListenerC42107Jva;
import p000X.E99;
import p000X.E9N;
import p000X.Fw1;
import p000X.G2G;
import p000X.GDQ;
import p000X.GmI;
import p000X.HTL;
import p000X.IFJ;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC165107nL;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC36397HQx;
import p000X.InterfaceC44554Kya;
import p000X.InterfaceC44575Kyv;
import p000X.InterfaceC44576Kyw;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC875945w;
import p000X.InterfaceC876245z;
import p000X.InterfaceC880348f;
import p000X.InterfaceC90164Io;
import p000X.J26;
import p000X.J27;
import p000X.J4J;
import p000X.J7l;
import p000X.JML;
import p000X.JMM;
import p000X.JMN;
import p000X.JMO;
import p000X.JMQ;
import p000X.JQ8;
import p000X.JVP;
import p000X.K33;
import p000X.KUY;
import p000X.Pig;
import p000X.Q1H;
import p000X.RunnableC42928KRg;
import p000X.RunnableC43000KUa;
import p000X.Sq4;
import p000X.ViewOnClickListenerC27912DEl;
import p000X.ViewOnLayoutChangeListenerC36489HVh;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MediaViewFragment extends AbstractC48312Ay implements InterfaceC83863v3, InterfaceC876245z, InterfaceC880348f, CallerContextable {
    public static final C7ZS A1Z = new C7ZS();
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Context A06;
    public View A07;
    public View A08;
    public View A09;
    public FbUserSession A0A;
    public C93814aK A0B;
    public C02P A0C;
    public HTL A0D;
    public C7Sa A0E;
    public Q1H A0F;
    public D3S A0G;
    public MediaViewPager A0H;
    public C40995JaQ A0I;
    public Sq4 A0J;
    public C41853JqY A0K;
    public CommunityHighlightsMediaViewerArgs A0L;
    public C27638Cz5 A0M;
    public C37757Hwx A0N;
    public InterfaceC36397HQx A0O;
    public C27451CvK A0P;
    public AA5 A0Q;
    public C1738389u A0R;
    public InterfaceC44554Kya A0S;
    public C41971Jsi A0T;
    public J7l A0U;
    public SharedAlbumMediaViewerArgs A0V;
    public MediaViewerTheme A0W;
    public ThreadKey A0X;
    public ThreadSummary A0Y;
    public MontageComposerFragment A0Z;
    public C1079354x A0a;
    public C1738489v A0b;
    public MediaMessageItem A0c;
    public MediaMessageItem A0d;
    public MediaMessageItem A0e;
    public C5QQ A0f;
    public InterfaceC165107nL A0g;
    public C43961wV A0h;
    public ImmutableSet A0i;
    public Integer A0j;
    public String A0k;
    public String A0l;
    public Executor A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public HTL A0y;
    public InterfaceC187048r6 A0z;
    public C205759pT A10;
    public C7Xo A11;
    public boolean A12;
    public boolean A13;
    public final Map A1T;
    public final C0K4 A1U;
    public final C82903su A1W = (C82903su) C272118f.A01(32875);
    public final C273418w A1I = C273518x.A00(100097);
    public final C273418w A16 = C273518x.A00(65727);
    public final C273418w A1D = C273518x.A00(66230);
    public final C273418w A1H = C273318u.A02(this, 66203);
    public final C273418w A1L = C273318u.A02(this, 83162);
    public final C273418w A1K = C273318u.A02(this, 81979);
    public final C273418w A1O = C273318u.A00(81981);
    public final C273418w A1E = C273318u.A02(this, 99702);
    public final C273418w A1F = C273318u.A00(147840);
    public final C273418w A1P = C273518x.A00(65894);
    public final C273418w A1M = C273318u.A02(this, 68195);
    public final C273418w A1N = C273318u.A00(83174);
    public final C273418w A1G = C273318u.A00(83242);
    public final C273418w A1B = C273318u.A00(69505);
    public final C273418w A19 = C273518x.A00(69506);
    public final C273418w A1R = C273518x.A00(16398);
    public final C273418w A1Q = C27791Ba.A01(this, 49494);
    public final C273418w A15 = C273318u.A02(this, 66504);
    public final C273418w A17 = C273518x.A00(16831);
    public final C273418w A14 = C273518x.A00(285);
    public final C273418w A1J = C273318u.A00(115537);
    public final C273418w A1A = C273518x.A00(100027);
    public final QuickPerformanceLogger A1X = QuickPerformanceLoggerProvider.getQPLInstance();
    public final C273418w A1C = C273318u.A00(69199);
    public final HashSet A1S = AnonymousClass001.A0x();
    public final C273418w A18 = C273318u.A00(16396);
    public final C40901JXe A1V = new C40901JXe();
    public final Runnable A1Y = new RunnableC42928KRg(this);

    public MediaViewFragment() {
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C24750yX.A0C(regularImmutableSet);
        this.A0i = regularImmutableSet;
        this.A1T = AnonymousClass001.A0w();
        this.A1U = AnonymousClass016.A01(new C29680DwZ(this, 15));
    }

    public static final C34820Gfu A06(MediaViewFragment mediaViewFragment) {
        C273418w.A0G(mediaViewFragment.A1C);
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A03(), 72340168526270830L)) {
            return null;
        }
        Context context = mediaViewFragment.A06;
        if (context != null) {
            GDQ gdq = (GDQ) AbstractC272018e.A07(context, 82473);
            Context context2 = mediaViewFragment.A06;
            if (context2 != null) {
                return gdq.A02(context2, 2132026172, true);
            }
        }
        C24750yX.A0O("themeWrappedContext");
        throw C0RU.createAndThrow();
    }

    public static final ImmutableList A08(MediaViewFragment mediaViewFragment) {
        String str;
        Integer num = C0RG.A00;
        Integer num2 = mediaViewFragment.A0j;
        if (num2 == null) {
            str = "mediaViewerEntryPoint";
        } else {
            str = "galleryMediaModel";
            InterfaceC44554Kya interfaceC44554Kya = mediaViewFragment.A0S;
            if (num == num2) {
                if (interfaceC44554Kya != null) {
                    return interfaceC44554Kya.BB1();
                }
            } else if (interfaceC44554Kya != null) {
                return interfaceC44554Kya.AWC();
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A09() {
        C93814aK c93814aK;
        if (this.A0o || (c93814aK = this.A0B) == null) {
            return;
        }
        if (this.A0A == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C93814aK.A00(c93814aK, 1);
    }

    public static final void A0A(Uri uri, MediaViewFragment mediaViewFragment) {
        C123085qr c123085qr = (C123085qr) C273418w.A0D(mediaViewFragment.A1E);
        CallerContext callerContextA0B = CallerContext.A0B("MediaViewFragment");
        Integer num = C0RG.A15;
        List listA07 = C24750yX.A07(uri);
        FbUserSession fbUserSession = mediaViewFragment.A0A;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c123085qr.A0C(fbUserSession, callerContextA0B, null, num, null, listA07, true, true);
    }

    public static final void A0B(MediaViewPager mediaViewPager, MediaViewFragment mediaViewFragment, int i, boolean z) {
        ValueAnimator valueAnimatorOfInt;
        C36499HVs c36499HVs;
        ViewGroup.LayoutParams layoutParams = mediaViewPager.getLayoutParams();
        if (layoutParams != null) {
            View viewFindViewById = mediaViewPager.getRootView().findViewById(R.id.content);
            int translationY = (int) mediaViewPager.getTranslationY();
            int height = viewFindViewById != null ? viewFindViewById.getHeight() : 0;
            View view = mediaViewFragment.A09;
            if (view != null && view.getVisibility() == 0) {
                height -= view.getHeight();
            }
            int[] iArr = new int[2];
            iArr[0] = translationY;
            if (z) {
                iArr[1] = height;
                valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
                valueAnimatorOfInt.setDuration(i + 250);
                valueAnimatorOfInt.addUpdateListener(new C42057Jui(layoutParams, mediaViewPager, height));
                c36499HVs = new C36499HVs(mediaViewFragment, 1);
            } else {
                iArr[1] = 0;
                valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
                valueAnimatorOfInt.setDuration(i + 100);
                AbstractC93744aC.A13(valueAnimatorOfInt, mediaViewPager, 2);
                c36499HVs = new C36499HVs(mediaViewFragment, 2);
            }
            valueAnimatorOfInt.addListener(c36499HVs);
            C0ID.A00(valueAnimatorOfInt);
        }
    }

    public static final void A0C(MediaViewFragment mediaViewFragment) {
        String str;
        MediaMessageItem mediaMessageItem = mediaViewFragment.A0d;
        if (mediaMessageItem != null) {
            Message messageAzZ = mediaMessageItem.AzZ();
            if (messageAzZ != null && messageAzZ.A0V != null) {
                C1738489v c1738489v = mediaViewFragment.A0b;
                if (c1738489v == null) {
                    str = "mediaMessageDataCache";
                } else {
                    c1738489v.A03(null);
                    c1738489v.A02 = null;
                    c1738489v.mediaMessageListeners.clear();
                    C1738389u c1738389u = mediaViewFragment.A0R;
                    if (c1738389u == null) {
                        str = "sharedMediaLoader";
                    } else {
                        c1738389u.A01();
                    }
                }
            }
            mediaViewFragment.A10();
            return;
        }
        str = "initialMediaItem";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0D(MediaViewFragment mediaViewFragment) {
        C93814aK c93814aK = mediaViewFragment.A0B;
        if (c93814aK != null) {
            if (mediaViewFragment.A0A == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C93814aK.A00(c93814aK, -1);
        }
    }

    public static final void A0E(MediaViewFragment mediaViewFragment) {
        Window window;
        Dialog dialog = mediaViewFragment.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null || window.getDecorView() == null) {
            return;
        }
        window.addFlags(512);
        WindowManager.LayoutParams attributes = window.getAttributes();
        View decorView = window.getDecorView();
        C24750yX.A0C(decorView);
        if (AbstractC40450JEt.A00(decorView)) {
            attributes.layoutInDisplayCutoutMode = AbstractC93744aC.A05(mediaViewFragment).getConfiguration().orientation == 2 ? 0 : 1;
            window.setAttributes(attributes);
        }
        C11670Vf c11670VfA06 = C0AH.A06(window.getDecorView());
        if (c11670VfA06 != null) {
            AbstractC11620Va abstractC11620Va = c11670VfA06.A00;
            abstractC11620Va.A00();
            abstractC11620Va.A01(7);
        }
    }

    public static final void A0F(MediaViewFragment mediaViewFragment) {
        C37757Hwx c37757Hwx = mediaViewFragment.A0N;
        if (c37757Hwx != null) {
            C0A7 c0a7 = new C0A7(mediaViewFragment.getChildFragmentManager());
            c0a7.A0L(c37757Hwx);
            c0a7.A07();
        }
    }

    public static final void A0G(MediaViewFragment mediaViewFragment) {
        MediaResource mediaResourceAyd;
        String str;
        C40995JaQ c40995JaQ = mediaViewFragment.A0I;
        if (c40995JaQ == null) {
            str = "mediaViewPagerController";
        } else {
            MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
            if (mediaMessageItemA03 != null && mediaMessageItemA03.BZv()) {
                return;
            }
            C40901JXe c40901JXe = mediaViewFragment.A1V;
            FbUserSession fbUserSession = mediaViewFragment.A0A;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                ThreadKey threadKey = mediaViewFragment.A0X;
                if (threadKey != null) {
                    if (c40901JXe.A01(fbUserSession, threadKey)) {
                        C0M4 c0m4 = mediaViewFragment.A18.A00;
                        Handler handler = (Handler) c0m4.get();
                        Runnable runnable = mediaViewFragment.A1Y;
                        handler.removeCallbacks(runnable);
                        MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
                        if (mediaMessageItem == null || (mediaResourceAyd = mediaMessageItem.Ayd()) == null || mediaResourceAyd.A08 <= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT || mediaViewFragment.A13 || mediaViewFragment.A12) {
                            return;
                        }
                        ((Handler) c0m4.get()).postDelayed(runnable, 2000L);
                        return;
                    }
                    return;
                }
                str = "threadKey";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0H(MediaViewFragment mediaViewFragment) {
        C41971Jsi c41971Jsi;
        C41971Jsi c41971Jsi2 = mediaViewFragment.A0T;
        if (c41971Jsi2 != null) {
            if (c41971Jsi2.A03.getVisibility() == 0) {
                c41971Jsi = mediaViewFragment.A0T;
                if (c41971Jsi != null) {
                    c41971Jsi.A04.setVisibility(0);
                    return;
                }
            } else {
                C41971Jsi c41971Jsi3 = mediaViewFragment.A0T;
                if (c41971Jsi3 != null) {
                    c41971Jsi3.A03.setVisibility(0);
                    c41971Jsi = mediaViewFragment.A0T;
                    if (c41971Jsi != null) {
                    }
                }
            }
        }
        C24750yX.A0O("mediaViewOverlayController");
        throw C0RU.createAndThrow();
    }

    public static final void A0I(MediaViewFragment mediaViewFragment) {
        Window window;
        Dialog dialog = mediaViewFragment.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null || window.getDecorView() == null) {
            return;
        }
        window.clearFlags(512);
        C11670Vf c11670VfA06 = C0AH.A06(window.getDecorView());
        if (c11670VfA06 != null) {
            AbstractC11620Va abstractC11620Va = c11670VfA06.A00;
            abstractC11620Va.A00();
            abstractC11620Va.A02(7);
        }
    }

    public static final void A0J(MediaViewFragment mediaViewFragment) {
        String str;
        C41971Jsi c41971Jsi = mediaViewFragment.A0T;
        if (c41971Jsi != null) {
            View view = c41971Jsi.A04;
            view.setVisibility(view.getVisibility() == 0 ? 8 : 0);
            C40995JaQ c40995JaQ = mediaViewFragment.A0I;
            if (c40995JaQ == null) {
                C24750yX.A0O("mediaViewPagerController");
            } else {
                c40995JaQ.A08(!c40995JaQ.A09.A0J, mediaViewFragment.A0p);
                View view2 = mediaViewFragment.A09;
                if (view2 != null) {
                    view2.setVisibility(view2.getVisibility() == 8 ? 0 : 8);
                }
                C27638Cz5 c27638Cz5 = mediaViewFragment.A0M;
                if (c27638Cz5 != null) {
                    if (c27638Cz5.A0N) {
                        c27638Cz5.A03();
                    } else {
                        c27638Cz5.A02();
                    }
                }
                C41971Jsi c41971Jsi2 = mediaViewFragment.A0T;
                String str2 = "mediaViewOverlayController";
                if (c41971Jsi2 != null) {
                    if (c41971Jsi2.A04.getVisibility() == 0) {
                        MediaViewerTheme mediaViewerTheme = mediaViewFragment.A0W;
                        str = "mediaViewerTheme";
                        if (mediaViewerTheme != null) {
                            mediaViewFragment.A1S(mediaViewerTheme.A01, mediaViewerTheme.A00);
                        }
                    } else {
                        mediaViewFragment.A1S(-16777216, -16777216);
                    }
                    C41971Jsi c41971Jsi3 = mediaViewFragment.A0T;
                    if (c41971Jsi3 != null) {
                        str2 = "mediaViewerContainer";
                        if (AnonymousClass001.A1O(c41971Jsi3.A04.getVisibility())) {
                            A0I(mediaViewFragment);
                            View view3 = mediaViewFragment.A08;
                            if (view3 != null) {
                                view3.setPadding(0, mediaViewFragment.A03, mediaViewFragment.A05, mediaViewFragment.A04);
                                return;
                            }
                        } else {
                            A0E(mediaViewFragment);
                            View view4 = mediaViewFragment.A08;
                            if (view4 != null) {
                                view4.setPadding(0, 0, 0, 0);
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
            }
            throw C0RU.createAndThrow();
        }
        str = "mediaViewOverlayController";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0K(MediaViewFragment mediaViewFragment, int i) {
        String str;
        AbstractC93754aD.A17(mediaViewFragment.A07);
        C41971Jsi c41971Jsi = mediaViewFragment.A0T;
        if (c41971Jsi == null) {
            str = "mediaViewOverlayController";
        } else {
            c41971Jsi.A04.setVisibility(8);
            MediaViewPager mediaViewPager = mediaViewFragment.A0H;
            if (mediaViewPager == null) {
                str = "mediaViewPager";
            } else {
                A0B(mediaViewPager, mediaViewFragment, i, true);
                C41853JqY c41853JqY = mediaViewFragment.A0K;
                if (c41853JqY != null) {
                    C41853JqY.A01(c41853JqY, C0RG.A00);
                    return;
                }
                str = "mediaViewerLogger";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0L(MediaViewFragment mediaViewFragment, MediaMessageItem mediaMessageItem) {
        String str;
        SettableFuture settableFutureA01;
        ThreadKey threadKey = mediaViewFragment.A0X;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            if (!threadKey.A15()) {
                Message messageAzZ = mediaMessageItem.AzZ();
                ImmutableSet immutableSet = C2A7.A07;
                if (messageAzZ != null) {
                    boolean z = ThreadKey.A0v(messageAzZ.A0V);
                    str = "runtimePermissionsManager";
                    String strA00 = AbstractC22351AkC.A00(76);
                    if (z || mediaMessageItem.Ayd().A02() == null) {
                        C137366cA c137366cA = (C137366cA) C273418w.A0D(mediaViewFragment.A1D);
                        FbUserSession fbUserSession = mediaViewFragment.A0A;
                        if (fbUserSession != null) {
                            CallerContext callerContextA08 = CallerContext.A08(mediaViewFragment.getClass(), strA00);
                            Context context = mediaViewFragment.A06;
                            if (context != null) {
                                InterfaceC165107nL interfaceC165107nL = mediaViewFragment.A0g;
                                if (interfaceC165107nL != null) {
                                    Uri uri = mediaMessageItem.Ayd().A0G;
                                    C24750yX.A0G(uri, 4);
                                    Integer num = C0RG.A00;
                                    C24750yX.A0G(num, 0);
                                    settableFutureA01 = C137366cA.A01(context, fbUserSession, callerContextA08, c137366cA, new SaveMediaParams(uri, num, null, null, true, false), interfaceC165107nL);
                                    C273418w.A0J(mediaViewFragment.A1R, new C22478AmI(mediaViewFragment, 2), settableFutureA01);
                                    return;
                                }
                            }
                            C24750yX.A0O("themeWrappedContext");
                        }
                        C24750yX.A0O("fbUserSession");
                    } else {
                        C0M4 c0m4 = mediaViewFragment.A1D.A00;
                        C137366cA c137366cA2 = (C137366cA) c0m4.get();
                        FbUserSession fbUserSession2 = mediaViewFragment.A0A;
                        if (fbUserSession2 != null) {
                            CallerContext callerContextA082 = CallerContext.A08(mediaViewFragment.getClass(), strA00);
                            Context context2 = mediaViewFragment.A06;
                            if (context2 != null) {
                                c0m4.get();
                                PhotoToDownload photoToDownloadA00 = C137366cA.A00(mediaMessageItem);
                                InterfaceC165107nL interfaceC165107nL2 = mediaViewFragment.A0g;
                                if (interfaceC165107nL2 != null) {
                                    DownloadPhotosParams downloadPhotosParams = new DownloadPhotosParams(ImmutableList.m411of((Object) photoToDownloadA00), C0RG.A00, false, true);
                                    settableFutureA01 = C18N.A0f();
                                    interfaceC165107nL2.AHe(C137366cA.A05, new C197729Uk(context2, fbUserSession2, null, callerContextA082, c137366cA2, downloadPhotosParams, settableFutureA01), AbstractC105624xc.A00);
                                    C273418w.A0J(mediaViewFragment.A1R, new C22478AmI(mediaViewFragment, 2), settableFutureA01);
                                    return;
                                }
                            }
                            C24750yX.A0O("themeWrappedContext");
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                }
                throw C0RU.createAndThrow();
            }
            C23927BRe c23927BRe = new C23927BRe(C24750yX.A03(mediaMessageItem.AsZ()), 1, mediaMessageItem.Ayd().A0y, mediaMessageItem.AyR(), mediaMessageItem.BV8());
            C41996JtR c41996JtR = (C41996JtR) C273418w.A0D(mediaViewFragment.A1J);
            Context context3 = mediaViewFragment.A06;
            if (context3 != null) {
                C41996JtR.A02(context3, mediaViewFragment, c41996JtR, new C22427AlR(6, context3, c41996JtR, c23927BRe, new C22554AnZ(mediaViewFragment, 39), true));
                return;
            }
            str = "themeWrappedContext";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0M(MediaViewFragment mediaViewFragment, Integer num) {
        String str;
        ParticipantInfo participantInfo;
        String str2;
        MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
        if (mediaMessageItem != null) {
            C41853JqY c41853JqY = mediaViewFragment.A0K;
            String str3 = null;
            if (c41853JqY == null) {
                str2 = "mediaViewerLogger";
            } else {
                Message messageAzZ = mediaMessageItem.AzZ();
                ThreadKey threadKey = mediaViewFragment.A0X;
                if (threadKey != null) {
                    C5VO c5vo = mediaMessageItem.Ayd().A0R;
                    String strAyR = mediaMessageItem.AyR();
                    if (messageAzZ == null || (participantInfo = messageAzZ.A0L) == null) {
                        str = null;
                        if (messageAzZ != null) {
                        }
                        C24750yX.A0G(num, 0);
                        if (messageAzZ != null || c5vo == null) {
                            return;
                        }
                        if (c5vo == C5VO.A0G || c5vo == C5VO.A0I) {
                            if (AbstractC182408iA.A05(messageAzZ) || C118395hd.A02(messageAzZ)) {
                                int iIntValue = num.intValue();
                                C9ZW c9zw = iIntValue != 0 ? iIntValue != 1 ? C9ZW.EXTERNAL_SHARE : C9ZW.DOWNLOAD_TAP : C9ZW.FORWARED_MESSAGE;
                                String string = threadKey.A06.toString();
                                String str4 = messageAzZ.A1f;
                                Pig pig = c5vo.ordinal() != 0 ? Pig.VIDEO : Pig.IMAGE;
                                CNN cnn = CNN.MEDIA_VIEWER;
                                C62112rg c62112rgA0A = C18O.A0A(c41853JqY.A00, "meta_ai_client_interaction_events");
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A5q(c9zw, "event_type");
                                    c62112rgA0A.A7f("thread_session_id", null);
                                    c62112rgA0A.A7f("thread_type", string);
                                    c62112rgA0A.A7f("message_id", str4);
                                    c62112rgA0A.A7u("content_types", C24750yX.A07(pig));
                                    c62112rgA0A.A7f("media_id", strAyR);
                                    c62112rgA0A.A7f(AbstractC44809L6o.A00(29), str);
                                    c62112rgA0A.A7u("action_type", C24750yX.A07(cnn));
                                    c62112rgA0A.A7f("response_id", str3);
                                    c62112rgA0A.Beo();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    str = participantInfo.A0G.f3830id;
                    BotResponseMetadata botResponseMetadata = messageAzZ.A0o;
                    if (botResponseMetadata != null) {
                        str3 = botResponseMetadata.A0E;
                    }
                    C24750yX.A0G(num, 0);
                    if (messageAzZ != null) {
                        return;
                    } else {
                        return;
                    }
                }
                str2 = "threadKey";
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0N(MediaViewFragment mediaViewFragment, Integer num) {
        InterfaceC12540aG interfaceC12540aG;
        int i;
        C62112rg c62112rgA0A;
        boolean z;
        String str;
        MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
        if (mediaMessageItem != null) {
            C41853JqY c41853JqY = mediaViewFragment.A0K;
            if (c41853JqY == null) {
                str = "mediaViewerLogger";
            } else {
                ThreadKey threadKey = mediaViewFragment.A0X;
                if (threadKey == null) {
                    str = "threadKey";
                } else {
                    Message messageAzZ = mediaMessageItem.AzZ();
                    Long lValueOf = Long.valueOf(mediaMessageItem.Ayd().A08);
                    C24750yX.A0G(num, 0);
                    switch (num.intValue()) {
                        case 0:
                            interfaceC12540aG = c41853JqY.A00;
                            i = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                            c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(i));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f("error_message", null);
                                c62112rgA0A.A6X(TraceFieldType.ErrorCode, null);
                                c62112rgA0A.A7f("connection_quality", null);
                                c62112rgA0A.A5q(null, AbstractC36434HSp.A00(9));
                                AbstractC93734aB.A1M(c62112rgA0A, c41853JqY.A01);
                                c62112rgA0A.A7f("media_type", c41853JqY.A02);
                                c62112rgA0A.A6X("position", null);
                                c62112rgA0A.A6X(TraceFieldType.Duration, lValueOf);
                                c62112rgA0A.Beo();
                                return;
                            }
                            return;
                        case 1:
                            String strA02 = null;
                            String strA03 = null;
                            c62112rgA0A = C18O.A0A(c41853JqY.A00, C18M.A00(2054));
                            if (c62112rgA0A.isSampled()) {
                                if (messageAzZ == null || !(AbstractC182408iA.A05(messageAzZ) || C118395hd.A02(messageAzZ))) {
                                    z = false;
                                } else {
                                    strA03 = AbstractC182408iA.A03(messageAzZ);
                                    strA02 = AbstractC182408iA.A02(messageAzZ);
                                    z = true;
                                }
                                c62112rgA0A.A7f("error_message", null);
                                c62112rgA0A.A6X(TraceFieldType.ErrorCode, null);
                                c62112rgA0A.A7f("connection_quality", null);
                                c62112rgA0A.A5q(null, AbstractC36434HSp.A00(9));
                                AbstractC93734aB.A1M(c62112rgA0A, c41853JqY.A01);
                                c62112rgA0A.A7f("media_type", c41853JqY.A02);
                                c62112rgA0A.A6X("position", null);
                                c62112rgA0A.A6X(TraceFieldType.Duration, lValueOf);
                                AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
                                String str2 = null;
                                if (z) {
                                    str2 = strA03;
                                }
                                c62112rgA0A.A7f(AbstractC44809L6o.A00(2), str2);
                                c62112rgA0A.A7f(AbstractC36434HSp.A00(41), z ? strA02 : null);
                                c62112rgA0A.Beo();
                                return;
                            }
                            return;
                        case 2:
                            interfaceC12540aG = c41853JqY.A00;
                            i = 2055;
                            c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(i));
                            if (c62112rgA0A.isSampled()) {
                            }
                            break;
                        case 3:
                            interfaceC12540aG = c41853JqY.A00;
                            i = 2047;
                            c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(i));
                            if (c62112rgA0A.isSampled()) {
                            }
                            break;
                        case 4:
                            interfaceC12540aG = c41853JqY.A00;
                            i = 2046;
                            c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(i));
                            if (c62112rgA0A.isSampled()) {
                            }
                            break;
                        case 5:
                            interfaceC12540aG = c41853JqY.A00;
                            i = 2049;
                            c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(i));
                            if (c62112rgA0A.isSampled()) {
                            }
                            break;
                        default:
                            return;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0O(MediaViewFragment mediaViewFragment, String str) {
        View view;
        String str2;
        Window window;
        Dialog dialog = mediaViewFragment.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        if (mediaViewFragment.A0e == null) {
            C273418w.A06(mediaViewFragment.A16).DBI("MediaViewFragment", AbstractC10760Rg.A0Z("SelectedMediaItem is null when try to open ", str));
            return;
        }
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        String strA00 = AbstractC22351AkC.A00(233);
        if (strA00.equals(str)) {
            builder.A0A = C6HZ.A05;
            builder.A0b = true;
            builder.A04(AnonymousClass001.A0t());
            MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
            builder.A0G = mediaMessageItem == null ? mediaMessageItem.Ayd() : null;
            builder.A0D = C6HY.A07;
            builder.A04 = mediaMessageItem != null ? mediaMessageItem.AzZ() : null;
            builder.A0E = !str.equals(strA00) ? C6HV.A0K : str.equals("Remix") ? C6HV.A0B : C6HV.A18;
            view = mediaViewFragment.A08;
            str2 = "mediaViewerContainer";
            if (view != null) {
                builder.A0L = Integer.valueOf(view.getPaddingLeft());
                View view2 = mediaViewFragment.A08;
                if (view2 != null) {
                    builder.A0N = Integer.valueOf(view2.getPaddingTop());
                    View view3 = mediaViewFragment.A08;
                    if (view3 != null) {
                        builder.A0M = Integer.valueOf(view3.getPaddingRight());
                        View view4 = mediaViewFragment.A08;
                        if (view4 != null) {
                            builder.A0K = Integer.valueOf(view4.getPaddingBottom());
                            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_photo_view");
                            MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
                            C0X0 childFragmentManager = mediaViewFragment.getChildFragmentManager();
                            C24750yX.A0C(childFragmentManager);
                            AbstractC157367Zs.A01(childFragmentManager, montageComposerFragmentParamsA00, navigationTriggerA03, com.facebook.orca.R.id._name_removed__res_0x7f0b0dab);
                            return;
                        }
                    }
                }
            }
        } else {
            ThreadKey threadKey = mediaViewFragment.A0X;
            if (threadKey == null) {
                str2 = "threadKey";
            } else {
                builder.A05 = threadKey;
                builder.A02(mediaViewFragment.A0i);
                builder.A0A = C6HZ.A05;
                builder.A0b = true;
                builder.A04(AnonymousClass001.A0t());
                MediaMessageItem mediaMessageItem2 = mediaViewFragment.A0e;
                builder.A0G = mediaMessageItem2 == null ? mediaMessageItem2.Ayd() : null;
                builder.A0D = C6HY.A07;
                builder.A04 = mediaMessageItem2 != null ? mediaMessageItem2.AzZ() : null;
                builder.A0E = !str.equals(strA00) ? C6HV.A0K : str.equals("Remix") ? C6HV.A0B : C6HV.A18;
                view = mediaViewFragment.A08;
                str2 = "mediaViewerContainer";
                if (view != null) {
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    public static final void A0P(MediaViewFragment mediaViewFragment, String str, boolean z) {
        C40995JaQ c40995JaQ = mediaViewFragment.A0I;
        String str2 = "mediaViewPagerController";
        if (c40995JaQ != null) {
            MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
            C40995JaQ c40995JaQ2 = mediaViewFragment.A0I;
            if (c40995JaQ2 != null) {
                View viewA02 = c40995JaQ2.A02(c40995JaQ2.A03.A0I());
                if (mediaMessageItemA03 == null || !str.equals(mediaMessageItemA03.AyR()) || !(viewA02 instanceof C39242IkF)) {
                    return;
                }
                C157927ar c157927ar = C157927ar.A00;
                FbUserSession fbUserSession = mediaViewFragment.A0A;
                if (fbUserSession == null) {
                    str2 = "fbUserSession";
                } else {
                    Integer num = mediaViewFragment.A0j;
                    if (num == null) {
                        str2 = "mediaViewerEntryPoint";
                    } else {
                        ThreadKey threadKey = mediaViewFragment.A0X;
                        if (threadKey != null) {
                            ((C39242IkF) viewA02).A01(mediaMessageItemA03, null, z, c157927ar.A00(fbUserSession, threadKey, num));
                            return;
                        }
                        str2 = "threadKey";
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    public static final boolean A0Q(MediaViewFragment mediaViewFragment) {
        C111895Mg c111895Mg;
        C42027Ju7 c42027Ju7;
        C40995JaQ c40995JaQ = mediaViewFragment.A0I;
        if (c40995JaQ != null) {
            if (!(c40995JaQ.A02(c40995JaQ.A03.A0I()) instanceof C39242IkF)) {
                return false;
            }
            C40995JaQ c40995JaQ2 = mediaViewFragment.A0I;
            if (c40995JaQ2 != null) {
                View viewA02 = c40995JaQ2.A02(c40995JaQ2.A03.A0I());
                C24750yX.A0K(viewA02, "null cannot be cast to non-null type com.facebook.messaging.media.viewer.photo.PhotoMessageView");
                ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = ((C39242IkF) viewA02).A0C;
                return (zoomablePhotoMessageVitoView == null || (c111895Mg = zoomablePhotoMessageVitoView.A01) == null || (c42027Ju7 = c111895Mg.A04) == null || c42027Ju7.A07() <= 1.0f) ? false : true;
            }
        }
        C24750yX.A0O("mediaViewPagerController");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        A0q(2, R.style.Theme.NoTitleBar);
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setCanceledOnTouchOutside(false);
        dialogA0y.setOnKeyListener(new DialogInterfaceOnKeyListenerC42107Jva(this, 1));
        Window window = dialogA0y.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            AbstractC43401vU.A03(window, -16777216);
            window.getAttributes().windowAnimations = C01942._name_removed__res_0x7f1f0719;
        }
        return dialogA0y;
    }

    @Override // p000X.C09Z
    public void A10() {
        if (this.mFragmentManager != null) {
            super.A10();
        }
    }

    public final int A1R() {
        KeyEvent.Callback callback;
        C40995JaQ c40995JaQ = this.A0I;
        if (c40995JaQ == null) {
            C24750yX.A0O("mediaViewPagerController");
            throw C0RU.createAndThrow();
        }
        J4J j4j = c40995JaQ.A09.A05;
        if (j4j == null || (callback = j4j.A01) == null || !(callback instanceof InterfaceC44576Kyw)) {
            return 0;
        }
        return ((InterfaceC44576Kyw) callback).BNZ().A00;
    }

    public final void A1S(int i, int i2) {
        C40995JaQ c40995JaQ = this.A0I;
        String str = "mediaViewPagerController";
        if (c40995JaQ != null) {
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
            c40995JaQ.A03.setBackground(new GradientDrawable(orientation, new int[]{i2, i}));
            C27451CvK c27451CvK = this.A0P;
            if (c27451CvK != null) {
                c27451CvK.A00(i, i2);
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{i2, i});
                if (this.A0x) {
                    View view = this.A07;
                    if (view != null) {
                        view.setAlpha(0.8f);
                    }
                    C40995JaQ c40995JaQ2 = this.A0I;
                    if (c40995JaQ2 != null) {
                        Drawable background = c40995JaQ2.A03.getBackground();
                        if (background != null) {
                            background.setAlpha(204);
                        }
                        C41971Jsi c41971Jsi = this.A0T;
                        if (c41971Jsi == null) {
                            str = "mediaViewOverlayController";
                        } else {
                            c41971Jsi.A04.setAlpha(0.8f);
                            gradientDrawable.setAlpha(204);
                        }
                    }
                }
                View view2 = this.A07;
                if (view2 != null) {
                    view2.setBackground(gradientDrawable);
                    return;
                }
                return;
            }
            str = "systemBarChangeListener";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1T(MediaViewerTheme mediaViewerTheme) {
        String str;
        int i;
        int i2;
        C27638Cz5 c27638Cz5;
        Integer num = this.A0j;
        if (num != null) {
            if (num == C0RG.A0N || this.A0x) {
                return;
            }
            if (mediaViewerTheme != null) {
                this.A0W = mediaViewerTheme;
            }
            C41971Jsi c41971Jsi = this.A0T;
            str = "mediaViewOverlayController";
            if (c41971Jsi != null) {
                MediaViewerTheme mediaViewerTheme2 = this.A0W;
                if (mediaViewerTheme2 != null) {
                    c41971Jsi.A05(mediaViewerTheme2);
                    C41971Jsi c41971Jsi2 = this.A0T;
                    if (c41971Jsi2 != null) {
                        if (c41971Jsi2.A04.getVisibility() == 0) {
                            MediaViewerTheme mediaViewerTheme3 = this.A0W;
                            if (mediaViewerTheme3 != null) {
                                i2 = mediaViewerTheme3.A01;
                                i = mediaViewerTheme3.A00;
                            }
                        } else {
                            i = -16777216;
                            i2 = -16777216;
                        }
                        A1S(i2, i);
                        J7l j7l = this.A0U;
                        if (j7l == null) {
                            c27638Cz5 = this.A0M;
                            if (c27638Cz5 != null) {
                                return;
                            }
                            MediaViewerTheme mediaViewerTheme4 = this.A0W;
                            if (mediaViewerTheme4 != null) {
                                c27638Cz5.A0D = mediaViewerTheme4;
                                C136646ar c136646ar = c27638Cz5.A09;
                                if (c136646ar != null) {
                                    ((View) c136646ar.A0B).setBackground(new ColorDrawable(mediaViewerTheme4.A00));
                                    return;
                                }
                                return;
                            }
                        } else {
                            MediaViewerTheme mediaViewerTheme5 = this.A0W;
                            if (mediaViewerTheme5 != null) {
                                j7l.A06 = mediaViewerTheme5.A01;
                                j7l.A05 = mediaViewerTheme5.A00;
                                c27638Cz5 = this.A0M;
                                if (c27638Cz5 != null) {
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O("mediaViewerTheme");
            }
            throw C0RU.createAndThrow();
        }
        str = "mediaViewerEntryPoint";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A1U(ThreadSummary threadSummary) {
        String str;
        C40235J5y c40235J5y;
        this.A0Y = threadSummary;
        C41971Jsi c41971Jsi = this.A0T;
        if (c41971Jsi == null) {
            str = "mediaViewOverlayController";
        } else {
            InterfaceC44575Kyv interfaceC44575Kyv = c41971Jsi.A0i;
            if (interfaceC44575Kyv != null) {
                interfaceC44575Kyv.DJU(threadSummary);
            }
            if (C2TH.A0D(threadSummary) && (c40235J5y = c41971Jsi.A0m) != null) {
                c40235J5y.A01.setVisibility(8);
            }
            C40995JaQ c40995JaQ = this.A0I;
            if (c40995JaQ != null) {
                c40995JaQ.A09.A0C = this.A0Y;
                return;
            }
            str = "mediaViewPagerController";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "messenger_photo_view";
    }

    @Override // p000X.InterfaceC880348f
    public CustomKeyboardLayout AiH() {
        C43961wV c43961wVA00 = this.A0h;
        if (c43961wVA00 == null) {
            View viewA02 = AbstractC07540Bh.A02(AbstractC93744aC.A09(AbstractC93754aD.A0e(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b186c)), com.facebook.orca.R.id._name_removed__res_0x7f0b061c);
            C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
            c43961wVA00 = C43961wV.A00((ViewStub) viewA02);
            this.A0h = c43961wVA00;
        }
        return (CustomKeyboardLayout) AbstractC93744aC.A09(c43961wVA00);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        C37757Hwx c37757Hwx = this.A0N;
        if (c37757Hwx != null && c37757Hwx.isAdded()) {
            A0F(this);
            return true;
        }
        MontageComposerFragment montageComposerFragment = this.A0Z;
        if (montageComposerFragment != null && montageComposerFragment.isAdded()) {
            montageComposerFragment.Bqr();
            return true;
        }
        MediaViewPager mediaViewPager = this.A0H;
        if (mediaViewPager == null) {
            C24750yX.A0O("mediaViewPager");
            throw C0RU.createAndThrow();
        }
        A0B(mediaViewPager, this, 0, true);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof MontageComposerFragment) {
            A09();
            MontageComposerFragment montageComposerFragment = (MontageComposerFragment) fragment;
            this.A0Z = montageComposerFragment;
            if (montageComposerFragment != null) {
                montageComposerFragment.A07 = new GmI(this);
                montageComposerFragment.A06 = new C158797ca();
                montageComposerFragment.A02 = new Fw1(this);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        String str;
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C40995JaQ c40995JaQ = this.A0I;
        if (c40995JaQ == null) {
            str = "mediaViewPagerController";
        } else {
            MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
            if (mediaMessageItemA03 == null || mediaMessageItemA03.BZv()) {
                return;
            }
            C40901JXe c40901JXe = this.A1V;
            FbUserSession fbUserSession = this.A0A;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                ThreadKey threadKey = this.A0X;
                if (threadKey != null) {
                    if (c40901JXe.A01(fbUserSession, threadKey)) {
                        AbstractC93754aD.A0I(this.A18).postDelayed(new RunnableC43000KUa(configuration, mediaMessageItemA03), 50L);
                        return;
                    }
                    return;
                }
                str = "threadKey";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x040e  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int i2;
        G2G g2g;
        String string;
        Integer num;
        String str;
        C1738489v c1738489v;
        InterfaceC44554Kya interfaceC44554Kya;
        Context context;
        InterfaceC44554Kya interfaceC44554Kya2;
        int iA02 = C0DX.A02(842891533);
        this.A0A = C18P.A0L(this);
        super.onCreate(bundle);
        this.A06 = new C5Z2(getContext(), C01942._name_removed__res_0x7f1f0360);
        this.A0g = ((C51p) AbstractC272018e.A05(49243)).A01(this);
        this.A0m = AbstractC93734aB.A1F(16436);
        this.A0Q = (AA5) AbstractC272018e.A05(66732);
        this.A0C = (C02P) AbstractC93734aB.A11();
        this.A0y = (HTL) AbstractC272018e.A05(589);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(65538);
        Context context2 = this.A06;
        if (context2 != null) {
            this.A0B = c186188pa.A00(context2);
            this.A0a = (C1079354x) AbstractC272018e.A05(100813);
            this.A0D = (HTL) AbstractC272018e.A05(590);
            this.A0J = (Sq4) AbstractC272018e.A05(164088);
            this.A0F = (Q1H) AbstractC272018e.A05(147839);
            FbUserSession fbUserSession = this.A0A;
            if (fbUserSession != null) {
                this.A0b = (C1738489v) C1C7.A02(null, fbUserSession, 66938);
                FbUserSession fbUserSession2 = this.A0A;
                if (fbUserSession2 != null) {
                    this.A0R = (C1738389u) C1C7.A02(null, fbUserSession2, 66733);
                    FbUserSession fbUserSession3 = this.A0A;
                    if (fbUserSession3 != null) {
                        this.A0f = (C5QQ) C1C7.A02(null, fbUserSession3, 49653);
                        Parcelable parcelable = requireArguments().getParcelable("thread_key");
                        if (parcelable != null) {
                            this.A0X = (ThreadKey) parcelable;
                            Parcelable parcelable2 = requireArguments().getParcelable("media_message_item");
                            if (parcelable2 != null) {
                                this.A0d = (MediaMessageItem) parcelable2;
                                this.A0k = requireArguments().getString("fb_group_post_url");
                                ArrayList arrayListA02 = AbstractC069908w.A02(requireArguments(), MediaMessageItem.class, "multi_media_message_item");
                                Parcelable parcelable3 = requireArguments().getParcelable("MEDIA_VIEWER_THEME");
                                if (parcelable3 != null) {
                                    this.A0W = (MediaViewerTheme) parcelable3;
                                    boolean z = requireArguments().getBoolean("use_immersive_overlay_background_args", false);
                                    this.A0x = z;
                                    if (z) {
                                        g2g = new G2G();
                                        MediaViewerTheme mediaViewerTheme = this.A0W;
                                        if (mediaViewerTheme == null) {
                                            str = "mediaViewerTheme";
                                            C24750yX.A0O(str);
                                        } else {
                                            g2g.A02 = mediaViewerTheme.A02;
                                            i2 = -16777216;
                                        }
                                    } else {
                                        if (requireArguments().getBoolean("using_fallback_theme", false)) {
                                            Context context3 = this.A06;
                                            if (context3 != null) {
                                                boolean zA00 = AbstractC33231bW.A00(C18N.A0F(context3));
                                                int i3 = -16777216;
                                                i2 = -1;
                                                if (zA00) {
                                                    i3 = -1;
                                                    i2 = -16777216;
                                                }
                                                g2g = new G2G();
                                                g2g.A02 = i3;
                                            }
                                        } else {
                                            this.A0n = requireArguments().getBoolean("DISABLE_GIF_AUTO_PLAY", false);
                                            string = requireArguments().getString("media_viewer_entry_point");
                                            if (string == null) {
                                                if (string.equals("THREAD")) {
                                                    num = C0RG.A00;
                                                } else if (string.equals("THREAD_SETTINGS")) {
                                                    num = C0RG.A01;
                                                } else if (string.equals("MEDIA_VIEWER_TO_SHARED_CONTENT")) {
                                                    num = C0RG.A0C;
                                                } else if (string.equals("SHARED_ALBUMS")) {
                                                    num = C0RG.A0N;
                                                } else if (string.equals("MEDIA_STACK_GRID_VIEW")) {
                                                    num = C0RG.A0Y;
                                                } else if (string.equals("COMMUNITY_HIGHLIGHTS")) {
                                                    num = C0RG.A0j;
                                                } else if (string.equals("FRIENDS_TAB_FEED")) {
                                                    num = C0RG.A0u;
                                                } else {
                                                    if (!string.equals("UGC_VOICE")) {
                                                        throw AnonymousClass001.A0L(string);
                                                    }
                                                    num = C0RG.A15;
                                                }
                                                this.A0j = num;
                                                C1738389u c1738389u = this.A0R;
                                                if (c1738389u != null) {
                                                    ThreadKey threadKey = this.A0X;
                                                    String str2 = "threadKey";
                                                    if (threadKey != null) {
                                                        if (!threadKey.equals(c1738389u.A07)) {
                                                            c1738389u.A01();
                                                            c1738389u.A07 = threadKey;
                                                        }
                                                        Integer num2 = this.A0j;
                                                        str = "mediaViewerEntryPoint";
                                                        if (num2 != null) {
                                                            if (num2 == C0RG.A01 || num2 == C0RG.A15) {
                                                                c1738489v = this.A0b;
                                                                if (c1738489v != null) {
                                                                    str2 = "mediaMessageDataCache";
                                                                } else {
                                                                    ThreadKey threadKey2 = this.A0X;
                                                                    if (threadKey2 != null) {
                                                                        c1738489v.A02(threadKey2);
                                                                        Integer num3 = this.A0j;
                                                                        if (num3 != null) {
                                                                            if (num3 == C0RG.A0j) {
                                                                                this.A0p = true;
                                                                                this.A0W = new MediaViewerTheme(null, -1, -1, -16777216);
                                                                            }
                                                                            if (requireArguments().getBoolean("show_only_initial", false)) {
                                                                                if (arrayListA02 == null || !(!arrayListA02.isEmpty())) {
                                                                                    MediaMessageItem mediaMessageItem = this.A0d;
                                                                                    if (mediaMessageItem == null) {
                                                                                        str2 = "initialMediaItem";
                                                                                    } else {
                                                                                        C158787cZ c158787cZ = new C158787cZ();
                                                                                        c158787cZ.A00 = mediaMessageItem;
                                                                                        interfaceC44554Kya2 = c158787cZ;
                                                                                    }
                                                                                } else {
                                                                                    C158777cY c158777cY = new C158777cY();
                                                                                    c158777cY.A00 = C18N.A0d(arrayListA02);
                                                                                    interfaceC44554Kya2 = c158777cY;
                                                                                }
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                interfaceC44554Kya = interfaceC44554Kya2;
                                                                                this.A0S = interfaceC44554Kya;
                                                                                setHasOptionsMenu(true);
                                                                                this.A0r = requireArguments().getBoolean("should_hide_edit_button", false);
                                                                                requireArguments().getBoolean("should_hide_add_to_story_top_bar_button", true);
                                                                                this.A0s = requireArguments().getBoolean("should_hide_forward_button", false);
                                                                                this.A0t = requireArguments().getBoolean("should_make_media_viewer_read_only", false);
                                                                                if (requireArguments().getBoolean("should_block_screenshots", false)) {
                                                                                    this.A11 = new C7Xo();
                                                                                }
                                                                                this.A0o = requireArguments().getBoolean("disable_orientation_lock_args", false);
                                                                                this.A0P = new C27451CvK(this);
                                                                                this.A01 = requireArguments().getInt("video_starting_position_ms", 0);
                                                                                context = this.A06;
                                                                                if (context != null) {
                                                                                    ThreadKey threadKey3 = this.A0X;
                                                                                    if (threadKey3 != null) {
                                                                                        this.A0G = new D3S(context, threadKey3);
                                                                                        this.A0V = (SharedAlbumMediaViewerArgs) requireArguments().getParcelable("media_viewer_shared_album");
                                                                                        this.A0L = (CommunityHighlightsMediaViewerArgs) requireArguments().getParcelable("community_highlights_args");
                                                                                        Context context4 = this.A06;
                                                                                        if (context4 != null) {
                                                                                            this.A0z = (InterfaceC187048r6) AbstractC272018e.A07(context4, 65720);
                                                                                            this.A0l = requireArguments().getString("MEDIA_VIEWER_TITLE");
                                                                                            this.A0q = requireArguments().getBoolean("is_view_once_message", false);
                                                                                            if (this.A0Y == null) {
                                                                                                E9N e9n = (E9N) C273418w.A0D(this.A1P);
                                                                                                ThreadKey threadKey4 = this.A0X;
                                                                                                if (threadKey4 != null) {
                                                                                                    FbUserSession fbUserSession4 = this.A0A;
                                                                                                    if (fbUserSession4 == null) {
                                                                                                        str2 = "fbUserSession";
                                                                                                    } else {
                                                                                                        e9n.AU8(fbUserSession4, threadKey4).observe(this, new C188438uU(this, 4));
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Integer num4 = this.A0j;
                                                                                            if (num4 != null) {
                                                                                                if (num4 == C0RG.A0u) {
                                                                                                    FbUserSession fbUserSession5 = this.A0A;
                                                                                                    if (fbUserSession5 != null) {
                                                                                                        ((C135586Xg) C1C7.A05(fbUserSession5, 81975)).A00(this, "msgr_highlights_tab");
                                                                                                    }
                                                                                                    C24750yX.A0O("fbUserSession");
                                                                                                }
                                                                                                C0DX.A08(-1068041013, iA02);
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                HTL htl = this.A0y;
                                                                                if (htl == null) {
                                                                                    str2 = "sharedMediaModelProvider";
                                                                                } else {
                                                                                    FbUserSession fbUserSession6 = this.A0A;
                                                                                    if (fbUserSession6 != null) {
                                                                                        ThreadKey threadKey5 = this.A0X;
                                                                                        if (threadKey5 != null) {
                                                                                            AbstractC272018e.A0F(htl);
                                                                                            try {
                                                                                                ACI aci = new ACI();
                                                                                                aci.A00 = fbUserSession6;
                                                                                                aci.A01 = threadKey5;
                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                interfaceC44554Kya = aci;
                                                                                                this.A0S = interfaceC44554Kya;
                                                                                                setHasOptionsMenu(true);
                                                                                                this.A0r = requireArguments().getBoolean("should_hide_edit_button", false);
                                                                                                requireArguments().getBoolean("should_hide_add_to_story_top_bar_button", true);
                                                                                                this.A0s = requireArguments().getBoolean("should_hide_forward_button", false);
                                                                                                this.A0t = requireArguments().getBoolean("should_make_media_viewer_read_only", false);
                                                                                                if (requireArguments().getBoolean("should_block_screenshots", false)) {
                                                                                                }
                                                                                                this.A0o = requireArguments().getBoolean("disable_orientation_lock_args", false);
                                                                                                this.A0P = new C27451CvK(this);
                                                                                                this.A01 = requireArguments().getInt("video_starting_position_ms", 0);
                                                                                                context = this.A06;
                                                                                                if (context != null) {
                                                                                                }
                                                                                            } finally {
                                                                                                AbstractC272018e.A0D();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    C24750yX.A0O("fbUserSession");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                C1738389u c1738389u2 = this.A0R;
                                                                if (c1738389u2 != null) {
                                                                    if (this.A06 != null) {
                                                                        ThreadKey threadKey6 = c1738389u2.A07;
                                                                        if (threadKey6 != null && !c1738389u2.A0E) {
                                                                            if (((C41201r9) C273418w.A0D(c1738389u2.A03)).A07(threadKey6) || threadKey6.A16()) {
                                                                                c1738389u2.A0E = true;
                                                                                c1738389u2.A02(new ACH(c1738389u2, threadKey6), threadKey6);
                                                                            } else if (threadKey6.A15()) {
                                                                                c1738389u2.A0E = true;
                                                                                SettableFuture settableFutureA02 = C5Q4.A02((C5Q4) C273418w.A0D(c1738389u2.A04.A01), 0, threadKey6.A01, -1L);
                                                                                c1738389u2.A0B = settableFutureA02;
                                                                                C1738389u.A00(c1738389u2, settableFutureA02);
                                                                            }
                                                                        }
                                                                        c1738489v = this.A0b;
                                                                        if (c1738489v != null) {
                                                                        }
                                                                    }
                                                                }
                                                                C24750yX.A0O("sharedMediaLoader");
                                                            }
                                                        }
                                                        C24750yX.A0O(str);
                                                    }
                                                    C24750yX.A0O(str2);
                                                } else {
                                                    C24750yX.A0O("sharedMediaLoader");
                                                }
                                            } else {
                                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                i = 659667865;
                                            }
                                        }
                                        C24750yX.A0O("themeWrappedContext");
                                    }
                                    g2g.A00 = i2;
                                    g2g.A01 = i2;
                                    this.A0W = new MediaViewerTheme(g2g);
                                    this.A0n = requireArguments().getBoolean("DISABLE_GIF_AUTO_PLAY", false);
                                    string = requireArguments().getString("media_viewer_entry_point");
                                    if (string == null) {
                                    }
                                } else {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    i = -233866511;
                                }
                            } else {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = 288429034;
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = 478227310;
                        }
                        C0DX.A08(i, iA02);
                        throw illegalStateExceptionA0P;
                    }
                    C24750yX.A0O("fbUserSession");
                }
            }
        } else {
            C24750yX.A0O("themeWrappedContext");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1416045771);
        Context context = this.A06;
        if (context == null) {
            C24750yX.A0O("themeWrappedContext");
            throw C0RU.createAndThrow();
        }
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e03ea, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(2009680664, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        C136646ar c136646ar;
        int iA02 = C0DX.A02(-762814736);
        super.onDestroy();
        C1738389u c1738389u = this.A0R;
        if (c1738389u == null) {
            str = "sharedMediaLoader";
        } else {
            c1738389u.A05 = null;
            this.A1S.clear();
            C27638Cz5 c27638Cz5 = this.A0M;
            if (c27638Cz5 != null && (c136646ar = c27638Cz5.A09) != null) {
                c136646ar.onDestroy();
            }
            if (this.A0A != null) {
                if (C18N.A1X(C1CO.A03(), 72340525010064794L)) {
                    C40995JaQ c40995JaQ = this.A0I;
                    if (c40995JaQ == null) {
                        str = "mediaViewPagerController";
                    } else {
                        c40995JaQ.A05();
                        MediaViewPager mediaViewPager = this.A0H;
                        if (mediaViewPager == null) {
                            str = "mediaViewPager";
                        } else {
                            mediaViewPager.A04 = null;
                        }
                    }
                }
                C0DX.A08(1414466812, iA02);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1770838769);
        super.onDestroyView();
        C54054QnB.A00().A05(new C40423JDs());
        Activity activityA1J = A1J();
        if (activityA1J == null || !activityA1J.isChangingConfigurations()) {
            C40995JaQ c40995JaQ = this.A0I;
            if (c40995JaQ == null) {
                C24750yX.A0O("mediaViewPagerController");
                throw C0RU.createAndThrow();
            }
            c40995JaQ.A05();
        }
        C0DX.A08(1516108536, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C136646ar c136646ar;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        InterfaceC36397HQx interfaceC36397HQx = this.A0O;
        if (interfaceC36397HQx != null) {
            interfaceC36397HQx.C0b();
        }
        AbstractC93754aD.A0I(this.A18).removeCallbacks(this.A1Y);
        C27638Cz5 c27638Cz5 = this.A0M;
        if (c27638Cz5 == null || (c136646ar = c27638Cz5.A09) == null) {
            return;
        }
        c136646ar.A1b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Activity activityA1J;
        int iA02 = C0DX.A02(134346464);
        super.onPause();
        if (!AbstractC93744aC.A1S(this) && ((activityA1J = A1J()) == null || !activityA1J.isChangingConfigurations())) {
            A09();
            AbstractC93754aD.A0I(this.A18).removeCallbacks(this.A1Y);
        }
        C41971Jsi c41971Jsi = this.A0T;
        if (c41971Jsi == null) {
            C24750yX.A0O("mediaViewOverlayController");
            throw C0RU.createAndThrow();
        }
        InterfaceC44575Kyv interfaceC44575Kyv = c41971Jsi.A0i;
        if (interfaceC44575Kyv != null) {
            interfaceC44575Kyv.BjI();
        }
        InterfaceC44575Kyv interfaceC44575Kyv2 = c41971Jsi.A0h;
        if (interfaceC44575Kyv2 != null) {
            interfaceC44575Kyv2.BjI();
        }
        C0DX.A08(699412200, iA02);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayPauseButtonChanged(J26 j26) {
        C24750yX.A0G(j26, 0);
        this.A13 = j26.A00;
        A0G(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlaybackComplete(C40424JDt c40424JDt) {
        A0I(this);
        C40995JaQ c40995JaQ = this.A0I;
        if (c40995JaQ == null) {
            C24750yX.A0O("mediaViewPagerController");
            throw C0RU.createAndThrow();
        }
        c40995JaQ.A06();
        C27638Cz5 c27638Cz5 = this.A0M;
        if (c27638Cz5 != null) {
            c27638Cz5.A03();
        }
        J7l j7l = this.A0U;
        if (j7l != null) {
            j7l.A00(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ff  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        String str;
        int iA02 = C0DX.A02(1689469313);
        super.onResume();
        C7Xo c7Xo = this.A11;
        if (c7Xo != null) {
            Dialog dialog = this.mDialog;
            c7Xo.A00.A00(dialog != null ? dialog.getWindow() : null);
        }
        A0D(this);
        C41971Jsi c41971Jsi = this.A0T;
        if (c41971Jsi == null) {
            str = "mediaViewOverlayController";
        } else {
            if (c41971Jsi.A04.getVisibility() != 0) {
                A1S(-16777216, -16777216);
            }
            MediaMessageItem mediaMessageItem = this.A0d;
            if (mediaMessageItem == null) {
                str = "initialMediaItem";
            } else {
                str = "fbUserSession";
                if (mediaMessageItem.BY4()) {
                    C0M4 c0m4 = this.A1B.A00;
                    C145166q5 c145166q5 = (C145166q5) c0m4.get();
                    C131626Ho c131626Ho = (C131626Ho) C273418w.A0D(this.A19);
                    if (this.A0A != null) {
                        ThreadKey threadKey = this.A0X;
                        if (threadKey == null) {
                            str = "threadKey";
                        } else {
                            if (!c131626Ho.A03(threadKey) || C145166q5.A02 || !((FbNetworkManager) C273418w.A0D(c145166q5.A01)).A0S()) {
                                if (this.A0q) {
                                    E99 e99 = (E99) AbstractC272018e.A05(66089);
                                    C40995JaQ c40995JaQ = this.A0I;
                                    if (c40995JaQ == null) {
                                        str = "mediaViewPagerController";
                                    } else {
                                        MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
                                        boolean zBZv = mediaMessageItemA03 != null ? mediaMessageItemA03.BZv() : true;
                                        if (this.A0A != null) {
                                            C0X0 childFragmentManager = getChildFragmentManager();
                                            C24750yX.A0C(childFragmentManager);
                                            C160517fd c160517fd = C160517fd.A00;
                                            if (C28504Dbu.A00((C28504Dbu) e99, false)) {
                                                CHG chg = MigBottomSheetDialogFragment.A00;
                                                Boolean boolValueOf = Boolean.valueOf(zBZv);
                                                Bundle bundleA0G = C18N.A0G();
                                                bundleA0G.putSerializable("ON_NUX_SHOWN", c160517fd);
                                                bundleA0G.putBoolean("IS_SENDER", false);
                                                if (boolValueOf != null) {
                                                    bundleA0G.putBoolean(AbstractC22351AkC.A00(106), boolValueOf.booleanValue());
                                                }
                                                ViewOnceMessageNuxFragment viewOnceMessageNuxFragment = new ViewOnceMessageNuxFragment();
                                                viewOnceMessageNuxFragment.setArguments(bundleA0G);
                                                viewOnceMessageNuxFragment.A0x(childFragmentManager, "ViewOnceMessageNuxFragment");
                                            }
                                        }
                                    }
                                }
                                C0DX.A08(490082637, iA02);
                                return;
                            }
                            ((C145166q5) c0m4.get()).A00 = new C205749pS(this);
                            C145166q5 c145166q52 = (C145166q5) c0m4.get();
                            if (this.A0A != null) {
                                Context contextRequireContext = requireContext();
                                if (!C145166q5.A02 && ((FbNetworkManager) C273418w.A0D(c145166q52.A01)).A0S()) {
                                    C23061AwO c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(contextRequireContext);
                                    c23061AwOA04.A0P(contextRequireContext.getString(2132023455));
                                    c23061AwOA04.A0J(contextRequireContext.getString(2132023453));
                                    c23061AwOA04.A0E(new A6a(c145166q52, 2), contextRequireContext.getString(2132023451));
                                    c23061AwOA04.A0G(new A6a(c145166q52, 3), contextRequireContext.getString(2132023452));
                                    c23061AwOA04.A0K(false);
                                    c23061AwOA04.A0L().show();
                                }
                                if (this.A0q) {
                                }
                                C0DX.A08(490082637, iA02);
                                return;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        MediaPagerAdapter$MediaSaveState mediaPagerAdapter$MediaSaveState;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        C40995JaQ c40995JaQ = this.A0I;
        String str = "mediaViewPagerController";
        if (c40995JaQ != null) {
            Activity activityA1J = A1J();
            if (activityA1J == null || !activityA1J.isChangingConfigurations()) {
                mediaPagerAdapter$MediaSaveState = null;
            } else {
                C37629Hu2 c37629Hu2 = c40995JaQ.A09;
                J4J j4j = c37629Hu2.A05;
                mediaPagerAdapter$MediaSaveState = null;
                if (j4j != null) {
                    MediaMessageItem mediaMessageItemA0J = c37629Hu2.A0J(j4j.A00);
                    String strAzM = mediaMessageItemA0J != null ? mediaMessageItemA0J.AzM() : null;
                    C39238IkA c39238IkA = j4j.A02;
                    C194979Hm c194979Hm = c39238IkA != null ? c39238IkA.A0D : null;
                    KeyEvent.Callback callback = j4j.A01;
                    IFJ ifjBNa = callback instanceof InterfaceC44576Kyw ? ((InterfaceC44576Kyw) callback).BNa() : null;
                    if (strAzM != null && (ifjBNa != null || c194979Hm != null)) {
                        mediaPagerAdapter$MediaSaveState = new MediaPagerAdapter$MediaSaveState();
                        mediaPagerAdapter$MediaSaveState.A02 = strAzM;
                        mediaPagerAdapter$MediaSaveState.A00 = ifjBNa;
                        mediaPagerAdapter$MediaSaveState.A01 = c194979Hm;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
            }
            bundle.putParcelable("VIEW_PAGER_STATE", mediaPagerAdapter$MediaSaveState);
            C41971Jsi c41971Jsi = this.A0T;
            if (c41971Jsi == null) {
                str = "mediaViewOverlayController";
            } else {
                bundle.putBoolean("controls_visible", AnonymousClass001.A1O(c41971Jsi.A04.getVisibility()));
                C40995JaQ c40995JaQ2 = this.A0I;
                if (c40995JaQ2 != null) {
                    bundle.putInt("view_pager_position", c40995JaQ2.A03.A0I());
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScrollSeekBar(J27 j27) {
        C24750yX.A0G(j27, 0);
        this.A12 = j27.A00;
        A0G(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00df  */
    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStart() {
        C4EB c4ebA0N;
        ThreadKey threadKey;
        int i;
        String str;
        int iA02 = C0DX.A02(-479683402);
        super.onStart();
        QuickPerformanceLogger quickPerformanceLogger = this.A1X;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(872953662, "warm_start_initialization");
        }
        InterfaceC44554Kya interfaceC44554Kya = this.A0S;
        if (interfaceC44554Kya != null) {
            if (interfaceC44554Kya.isEmpty()) {
                A0C(this);
                i = 1432975439;
            } else {
                C27451CvK c27451CvK = this.A0P;
                if (c27451CvK != null) {
                    MediaViewerTheme mediaViewerTheme = this.A0W;
                    String str2 = "mediaViewerTheme";
                    if (mediaViewerTheme != null) {
                        c27451CvK.A00(mediaViewerTheme.A01, mediaViewerTheme.A00);
                        C7Sa c7Sa = this.A0E;
                        if (c7Sa != null) {
                            c4ebA0N = c7Sa.A02;
                            if (c4ebA0N == null) {
                                C273418w c273418wA00 = AbstractC29061Hl.A00(c7Sa.A00, c7Sa.A01, 66938);
                                C1Dq c1Dq = new C1Dq((C4DX) c7Sa.A03);
                                c1Dq.A05(new C21297AGd(c7Sa), "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI");
                                c4ebA0N = AbstractC93734aB.A0N(c1Dq, new C21299AGf(c273418wA00, c7Sa), "com.facebook.orca.ACTION_MESSAGE_EXPIRED_FOR_UI");
                                c7Sa.A02 = c4ebA0N;
                            }
                            c4ebA0N.Cm1();
                            C0K4 c0k4 = this.A1U;
                            CAh cAh = (CAh) c0k4.getValue();
                            threadKey = this.A0X;
                            str2 = "threadKey";
                            if (threadKey != null) {
                                ArrayList arrayListA0v = AnonymousClass001.A0v(A08(this));
                                cAh.A00 = threadKey;
                                cAh.A01 = arrayListA0v;
                                ((CAh) c0k4.getValue()).A03(new C22554AnZ(this, 35));
                                C40995JaQ c40995JaQ = this.A0I;
                                if (c40995JaQ == null) {
                                    str = "mediaViewPagerController";
                                } else {
                                    MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
                                    if (mediaMessageItemA03 == null || !mediaMessageItemA03.BZv()) {
                                        C40901JXe c40901JXe = this.A1V;
                                        FbUserSession fbUserSession = this.A0A;
                                        if (fbUserSession != null) {
                                            ThreadKey threadKey2 = this.A0X;
                                            if (threadKey2 != null) {
                                                if (c40901JXe.A01(fbUserSession, threadKey2)) {
                                                    C54054QnB.A00().A06(this);
                                                }
                                            }
                                        } else {
                                            str2 = "fbUserSession";
                                        }
                                    }
                                    i = 794749300;
                                }
                            }
                        } else if (this.A0F == null) {
                            str2 = "messageSyncControllerProvider";
                        } else {
                            Context contextRequireContext = requireContext();
                            FbUserSession fbUserSession2 = this.A0A;
                            if (fbUserSession2 != null) {
                                ThreadKey threadKey3 = this.A0X;
                                if (threadKey3 == null) {
                                    str2 = "threadKey";
                                } else {
                                    c7Sa = new C7Sa();
                                    c7Sa.A00 = contextRequireContext;
                                    c7Sa.A01 = fbUserSession2;
                                    c7Sa.A07 = threadKey3;
                                    c7Sa.A03 = (C49Y) AbstractC93734aB.A12(contextRequireContext);
                                    c7Sa.A06 = (AA5) AbstractC272018e.A07(contextRequireContext, 66732);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0E = c7Sa;
                                    c7Sa.A04 = new C205769pU(this);
                                    c7Sa.A05 = new C205779pV(this);
                                    c4ebA0N = c7Sa.A02;
                                    if (c4ebA0N == null) {
                                    }
                                    c4ebA0N.Cm1();
                                    C0K4 c0k42 = this.A1U;
                                    CAh cAh2 = (CAh) c0k42.getValue();
                                    threadKey = this.A0X;
                                    str2 = "threadKey";
                                    if (threadKey != null) {
                                    }
                                }
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                str = "systemBarChangeListener";
            }
            C0DX.A08(i, iA02);
            return;
        }
        str = "galleryMediaModel";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        String str;
        C4EB c4eb;
        C4EB c4eb2;
        Activity activityA1J;
        C93814aK c93814aK;
        int iA02 = C0DX.A02(-1126660403);
        super.onStop();
        if (!AbstractC93744aC.A1S(this) && ((activityA1J = A1J()) == null || !activityA1J.isChangingConfigurations())) {
            C0M4 c0m4 = this.A1G.A00;
            if (C18N.A1X(AbstractC93744aC.A0L(((C40900JXd) c0m4.get()).A00), 36320846205174668L)) {
                A09();
            } else if (!C18N.A1X(AbstractC93744aC.A0L(((C40900JXd) c0m4.get()).A00), 36320846205240205L)) {
                A0D(this);
            } else if (!this.A0o && (c93814aK = this.A0B) != null) {
                c93814aK.A03();
            }
        }
        AbstractC93754aD.A0I(this.A18).removeCallbacks(this.A1Y);
        C7Sa c7Sa = this.A0E;
        if (c7Sa != null && (c4eb = c7Sa.A02) != null && c4eb.BaV() && (c4eb2 = c7Sa.A02) != null) {
            c4eb2.DGl();
        }
        ((CAh) this.A1U.getValue()).A02();
        C40995JaQ c40995JaQ = this.A0I;
        if (c40995JaQ != null) {
            MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
            if (mediaMessageItemA03 == null || !mediaMessageItemA03.BZv()) {
                C40901JXe c40901JXe = this.A1V;
                FbUserSession fbUserSession = this.A0A;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    ThreadKey threadKey = this.A0X;
                    if (threadKey == null) {
                        str = "threadKey";
                    } else if (c40901JXe.A01(fbUserSession, threadKey)) {
                        C54054QnB.A00().A07(this);
                    }
                }
            }
            C0DX.A08(-527881442, iA02);
            return;
        }
        str = "mediaViewPagerController";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:314:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x00d5 A[PHI: r18
      0x00d5: PHI (r18v1 java.lang.String) = 
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v2 java.lang.String)
     binds: [B:305:0x009c, B:309:0x00b6, B:537:0x06d6, B:437:0x045f, B:319:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x039f A[PHI: r25
      0x039f: PHI (r25v1 java.lang.String) = 
      (r25v0 java.lang.String)
      (r25v0 java.lang.String)
      (r25v2 java.lang.String)
      (r25v0 java.lang.String)
      (r25v0 java.lang.String)
      (r25v4 java.lang.String)
      (r25v5 java.lang.String)
      (r25v6 java.lang.String)
      (r25v7 java.lang.String)
      (r25v8 java.lang.String)
      (r25v8 java.lang.String)
     binds: [B:307:0x00b2, B:316:0x00c6, B:407:0x0408, B:405:0x03fb, B:393:0x03bf, B:531:0x06c3, B:385:0x039c, B:543:0x06ec, B:542:0x06e8, B:361:0x02a8, B:372:0x02e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0418 A[PHI: r5
      0x0418: PHI (r5v3 com.facebook.xapp.messaging.capability.vector.Capabilities) = 
      (r5v2 com.facebook.xapp.messaging.capability.vector.Capabilities)
      (r5v6 com.facebook.xapp.messaging.capability.vector.Capabilities)
     binds: [B:409:0x040e, B:411:0x0416] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0442 A[PHI: r20
      0x0442: PHI (r20v1 java.lang.String) = 
      (r20v0 java.lang.String)
      (r20v0 java.lang.String)
      (r20v0 java.lang.String)
      (r20v0 java.lang.String)
      (r20v0 java.lang.String)
      (r20v2 java.lang.String)
      (r20v0 java.lang.String)
      (r20v0 java.lang.String)
     binds: [B:322:0x00de, B:324:0x0175, B:401:0x03ee, B:413:0x041a, B:425:0x0438, B:429:0x0440, B:435:0x0453, B:354:0x024b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x06f6  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String str;
        boolean z;
        C40995JaQ c40995JaQ;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        boolean zA1X;
        AA5 aa5;
        String str2;
        Integer num;
        Object next;
        ThreadKey threadKey;
        int iIntValue;
        Dialog dialog;
        final Window window;
        Window window2;
        MediaMessageItem mediaMessageItem;
        MediaResource mediaResourceAyd;
        Message messageAzZ;
        ThreadKey threadKey2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A07 = AbstractC07540Bh.A02(view, com.facebook.orca.R.id._name_removed__res_0x7f0b0db9);
        this.A00 = C18560mS.A00((C18560mS) C273418w.A0D(this.A14)).A05();
        Parcelable parcelable = bundle != null ? bundle.getParcelable("VIEW_PAGER_STATE") : null;
        View viewA09 = AbstractC93744aC.A09(AbstractC93754aD.A0e(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b186c));
        View viewA02 = AbstractC07540Bh.A02(viewA09, com.facebook.orca.R.id._name_removed__res_0x7f0b186b);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type com.facebook.messaging.media.viewer.adapter.MediaViewPager");
        MediaViewPager mediaViewPager = (MediaViewPager) viewA02;
        this.A0H = mediaViewPager;
        if (mediaViewPager != null) {
            mediaViewPager.A06 = true;
            Bundle bundleRequireArguments = requireArguments();
            if (bundleRequireArguments.containsKey("consistent_thread_fbid")) {
                bundleRequireArguments.getLong("consistent_thread_fbid");
            }
            if (this.A0J == null) {
                str = "mediaViewPagerControllerProvider";
            } else {
                Context contextRequireContext = requireContext();
                C0X0 childFragmentManager = getChildFragmentManager();
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                MediaViewPager mediaViewPager2 = this.A0H;
                if (mediaViewPager2 == null) {
                    C24750yX.A0O("mediaViewPager");
                } else {
                    InterfaceC44554Kya interfaceC44554Kya = this.A0S;
                    if (interfaceC44554Kya == null) {
                        str = "galleryMediaModel";
                    } else {
                        ThreadKey threadKey3 = this.A0X;
                        String str3 = "threadKey";
                        if (threadKey3 != null) {
                            C273418w.A0G(this.A1B);
                            C131626Ho c131626Ho = (C131626Ho) C273418w.A0D(this.A19);
                            String str4 = "fbUserSession";
                            String str5 = "fbUserSession";
                            if (this.A0A == null) {
                                C24750yX.A0O(str4);
                            } else {
                                ThreadKey threadKey4 = this.A0X;
                                if (threadKey4 == null) {
                                    C24750yX.A0O(str3);
                                } else if (c131626Ho.A03(threadKey4)) {
                                    boolean z2 = C145166q5.A03;
                                    FbUserSession fbUserSession = this.A0A;
                                    if (fbUserSession != null) {
                                        boolean z3 = this.A0p;
                                        boolean z4 = this.A0n;
                                        MediaViewerTheme mediaViewerTheme = this.A0W;
                                        if (mediaViewerTheme == null) {
                                            str3 = "mediaViewerTheme";
                                        } else {
                                            Integer num2 = this.A0j;
                                            String str6 = "mediaViewerEntryPoint";
                                            if (num2 != null) {
                                                C24750yX.A0G(childFragmentManager, 2);
                                                C40995JaQ c40995JaQ2 = new C40995JaQ();
                                                c40995JaQ2.A02 = contextRequireContext;
                                                c40995JaQ2.A08 = C273518x.A00(65723);
                                                c40995JaQ2.A06 = AbstractC93734aB.A0W();
                                                c40995JaQ2.A07 = C273318u.A01(contextRequireContext, 69122);
                                                Integer num3 = C0RG.A00;
                                                c40995JaQ2.A0F = num3;
                                                c40995JaQ2.A05 = C273318u.A01(contextRequireContext, 99300);
                                                c40995JaQ2.A04 = fbUserSession;
                                                c40995JaQ2.A03 = mediaViewPager2;
                                                c40995JaQ2.A0C = interfaceC44554Kya;
                                                c40995JaQ2.A0D = threadKey3;
                                                c40995JaQ2.A0H = z3;
                                                AbstractC272018e.A05(164087);
                                                C37629Hu2 c37629Hu2 = new C37629Hu2();
                                                c37629Hu2.A00 = childFragmentManager;
                                                c37629Hu2.A01 = viewLifecycleOwner;
                                                c37629Hu2.A0G = num2;
                                                c37629Hu2.A03 = C273318u.A00(83242);
                                                c37629Hu2.A0J = true;
                                                c37629Hu2.A0B = threadKey3;
                                                c37629Hu2.A04 = AbstractC29061Hl.A02(fbUserSession, 66092);
                                                c37629Hu2.A0D = ((C147916v2) C1C7.A05(fbUserSession, 65996)).A00(threadKey3);
                                                c37629Hu2.A02 = fbUserSession;
                                                c37629Hu2.A0K = z2;
                                                c37629Hu2.A0I = z3;
                                                c37629Hu2.A0H = z4;
                                                c37629Hu2.A0A = mediaViewerTheme;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c40995JaQ2.A09 = c37629Hu2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A0I = c40995JaQ2;
                                                str = "mediaViewPagerController";
                                                Integer num4 = this.A0j;
                                                if (num4 != null) {
                                                    c40995JaQ2.A0F = num4;
                                                    if (parcelable instanceof MediaPagerAdapter$MediaSaveState) {
                                                        c37629Hu2.A06 = (MediaPagerAdapter$MediaSaveState) parcelable;
                                                    }
                                                    ImmutableList immutableListA00 = C40995JaQ.A00(c40995JaQ2);
                                                    c37629Hu2.A0E = immutableListA00;
                                                    c37629Hu2.A07 = new JVP(c40995JaQ2);
                                                    ViewPager viewPager = c40995JaQ2.A03;
                                                    viewPager.A0T(c37629Hu2);
                                                    viewPager.A0O(viewPager.getResources().getDimensionPixelSize(2132344832));
                                                    viewPager.A0U(new K33(c40995JaQ2));
                                                    ((C1738489v) AbstractC29061Hl.A06(c40995JaQ2.A04, 66938)).mediaMessageListeners.add(new C42585KDf(c40995JaQ2));
                                                    MediaMessageItem mediaMessageItem2 = (MediaMessageItem) AbstractC12100Xa.A0V(immutableListA00);
                                                    if (mediaMessageItem2 != null && (messageAzZ = mediaMessageItem2.AzZ()) != null && (threadKey2 = messageAzZ.A0V) != null) {
                                                        ((C5Rw) c40995JaQ2.A05.get()).A02(threadKey2).A03(new C8s4(c40995JaQ2, 4));
                                                    }
                                                    if (c40995JaQ2.A0F != num3 || parcelable != null || (mediaMessageItem = (MediaMessageItem) AbstractC12100Xa.A0V(immutableListA00)) == null || (mediaResourceAyd = mediaMessageItem.Ayd()) == null) {
                                                        z = false;
                                                        c37629Hu2.A0L = z;
                                                        c40995JaQ = this.A0I;
                                                        if (c40995JaQ == null) {
                                                            c40995JaQ.A0A = new JMM(this);
                                                            c40995JaQ.A0B = new C40899JXc(this);
                                                            JMN jmn = new JMN(this);
                                                            C37629Hu2 c37629Hu22 = c40995JaQ.A09;
                                                            c37629Hu22.A08 = jmn;
                                                            c37629Hu22.A09 = new JMO(this);
                                                            MediaViewPager mediaViewPager3 = this.A0H;
                                                            if (mediaViewPager3 != null) {
                                                                mediaViewPager3.A04 = new JQ8(this);
                                                                this.A09 = ((ViewStub) AbstractC07540Bh.A02(viewA09, com.facebook.orca.R.id._name_removed__res_0x7f0b1738)).inflate();
                                                                ThreadKey threadKey5 = this.A0X;
                                                                if (threadKey5 == null) {
                                                                    str4 = "threadKey";
                                                                    C24750yX.A0O(str4);
                                                                } else if (threadKey5.A16()) {
                                                                    Integer num5 = this.A0j;
                                                                    if (num5 != null) {
                                                                        if (num5 == num3) {
                                                                            interfaceC90164IoA08 = AbstractC93744aC.A0L(((C40900JXd) C273418w.A0D(this.A1G)).A00);
                                                                            j = 36310452386333028L;
                                                                            zA1X = C18N.A1X(interfaceC90164IoA08, j);
                                                                            if (zA1X) {
                                                                                FbTextView fbTextView = (FbTextView) ((ViewStub) AbstractC07540Bh.A02(viewA09, com.facebook.orca.R.id._name_removed__res_0x7f0b186f)).inflate().findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b186e);
                                                                                FrameLayout frameLayout = (FrameLayout) AbstractC07540Bh.A02(viewA09, com.facebook.orca.R.id._name_removed__res_0x7f0b0de5);
                                                                                View viewA022 = AbstractC07540Bh.A02(viewA09, com.facebook.orca.R.id._name_removed__res_0x7f0b061c);
                                                                                C24750yX.A0K(viewA022, "null cannot be cast to non-null type android.view.ViewStub");
                                                                                C43961wV c43961wVA00 = C43961wV.A00((ViewStub) viewA022);
                                                                                this.A0h = c43961wVA00;
                                                                                AbstractC272018e.A05(147841);
                                                                                Integer num6 = this.A0j;
                                                                                str4 = "mediaViewerEntryPoint";
                                                                                if (num6 != null) {
                                                                                    String string = AbstractC93744aC.A05(this).getString(num6 == C0RG.A0N ? 2132025454 : 2132025452);
                                                                                    C24750yX.A0F(string);
                                                                                    Context context = this.A06;
                                                                                    if (context == null) {
                                                                                        str4 = "themeWrappedContext";
                                                                                    } else {
                                                                                        FbUserSession fbUserSession2 = this.A0A;
                                                                                        if (fbUserSession2 != null) {
                                                                                            C0X0 childFragmentManager2 = getChildFragmentManager();
                                                                                            View viewA023 = AbstractC07540Bh.A02(viewA09, com.facebook.orca.R.id._name_removed__res_0x7f0b12e3);
                                                                                            ThreadKey threadKey6 = this.A0X;
                                                                                            if (threadKey6 != null) {
                                                                                                String string2 = AbstractC93744aC.A05(this).getString(2132025453);
                                                                                                Integer num7 = this.A0j;
                                                                                                if (num7 != null) {
                                                                                                    SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs = this.A0V;
                                                                                                    long j2 = sharedAlbumMediaViewerArgs != null ? sharedAlbumMediaViewerArgs.A00 : 0L;
                                                                                                    C26923Clm c26923Clm = (C26923Clm) C273418w.A0D(this.A1O);
                                                                                                    C18O.A1M(childFragmentManager2, 3, frameLayout);
                                                                                                    AbstractC93744aC.A1L(string2, 9, string);
                                                                                                    C24750yX.A0G(c26923Clm, 13);
                                                                                                    C27638Cz5 c27638Cz5 = new C27638Cz5();
                                                                                                    c27638Cz5.A01 = context;
                                                                                                    c27638Cz5.A05 = fbUserSession2;
                                                                                                    c27638Cz5.A04 = childFragmentManager2;
                                                                                                    c27638Cz5.A03 = frameLayout;
                                                                                                    c27638Cz5.A0I = c43961wVA00;
                                                                                                    c27638Cz5.A0H = fbTextView;
                                                                                                    c27638Cz5.A02 = viewA023;
                                                                                                    c27638Cz5.A0E = threadKey6;
                                                                                                    c27638Cz5.A0L = string2;
                                                                                                    c27638Cz5.A0K = string;
                                                                                                    c27638Cz5.A0J = num7;
                                                                                                    c27638Cz5.A00 = j2;
                                                                                                    c27638Cz5.A0C = c26923Clm;
                                                                                                    c27638Cz5.A08 = C27791Ba.A00(context, 49494);
                                                                                                    c27638Cz5.A07 = C273318u.A01(context, 32913);
                                                                                                    c27638Cz5.A06 = C273518x.A00(68315);
                                                                                                    c27638Cz5.A0M = AnonymousClass016.A00(num3, new C29680DwZ(c27638Cz5, 14));
                                                                                                    c27638Cz5.A0A = new DLT(c27638Cz5);
                                                                                                    c27638Cz5.A0G = new C56572SIe(c27638Cz5);
                                                                                                    C33151bO c33151bO = (C33151bO) C1C7.A02(context, fbUserSession2, 68393);
                                                                                                    C866641o c866641o = (C866641o) C273418w.A0D(c27638Cz5.A07);
                                                                                                    boolean zA00 = c33151bO.A00();
                                                                                                    C84443wC c84443wC = (C84443wC) C273418w.A0D(c27638Cz5.A06);
                                                                                                    c866641o.CxP(zA00 ? c84443wC.A00() : c84443wC.A01());
                                                                                                    if (fbTextView != null) {
                                                                                                        fbTextView.setOnClickListener(new ViewOnClickListenerC27912DEl(c27638Cz5, 3));
                                                                                                    } else {
                                                                                                        C27638Cz5.A00(c27638Cz5);
                                                                                                    }
                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                    this.A0M = c27638Cz5;
                                                                                                    c27638Cz5.A0B = new C26922Cll(this);
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            str4 = str5;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                C24750yX.A0O(str4);
                                                                            }
                                                                        }
                                                                        aa5 = this.A0Q;
                                                                        if (aa5 != null) {
                                                                            str4 = "photoMessageRefreshLoader";
                                                                        } else {
                                                                            aa5.A00 = new JMQ(this);
                                                                            C205759pT c205759pT = new C205759pT(this);
                                                                            this.A10 = c205759pT;
                                                                            C1738389u c1738389u = this.A0R;
                                                                            if (c1738389u == null) {
                                                                                str5 = "sharedMediaLoader";
                                                                            } else {
                                                                                c1738389u.A05 = c205759pT;
                                                                                C37757Hwx c37757Hwx = (C37757Hwx) getChildFragmentManager().A0a("MediaViewInfo");
                                                                                this.A0N = c37757Hwx;
                                                                                if (c37757Hwx != null) {
                                                                                    c37757Hwx.A01 = new JML(this);
                                                                                }
                                                                                View viewA024 = AbstractC07540Bh.A02(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b0db0);
                                                                                HTL htl = this.A0D;
                                                                                if (htl == null) {
                                                                                    str4 = "mediaViewOverlayControllerProvider";
                                                                                } else {
                                                                                    Context context2 = this.A06;
                                                                                    if (context2 != null) {
                                                                                        FbUserSession fbUserSession3 = this.A0A;
                                                                                        if (fbUserSession3 != null) {
                                                                                            C0X0 childFragmentManager3 = getChildFragmentManager();
                                                                                            ThreadKey threadKey7 = this.A0X;
                                                                                            if (threadKey7 != null) {
                                                                                                ImmutableSet immutableSet = this.A0i;
                                                                                                boolean z5 = this.A0r;
                                                                                                MediaViewerTheme mediaViewerTheme2 = this.A0W;
                                                                                                if (mediaViewerTheme2 == null) {
                                                                                                    str2 = "mediaViewerTheme";
                                                                                                } else {
                                                                                                    ThreadSummary threadSummary = this.A0Y;
                                                                                                    Capabilities capabilities = null;
                                                                                                    if (threadSummary != null) {
                                                                                                        capabilities = threadSummary.A13;
                                                                                                        if (!C2P5.A0E(threadSummary)) {
                                                                                                            Integer num8 = this.A0j;
                                                                                                            if (num8 != null) {
                                                                                                                Integer num9 = C0RG.A01;
                                                                                                                if ((num8 != num9 || threadSummary == null || !C2P5.A0E(threadSummary)) && ((capabilities == null || capabilities.A00(103)) && !this.A0s)) {
                                                                                                                    Integer num10 = this.A0j;
                                                                                                                    if (num10 != null) {
                                                                                                                        if (num10 == num9) {
                                                                                                                            ThreadKey threadKey8 = this.A0X;
                                                                                                                            if (threadKey8 == null) {
                                                                                                                                str6 = "threadKey";
                                                                                                                            } else {
                                                                                                                                boolean z6 = threadKey8.A1T();
                                                                                                                                boolean z7 = this.A0t;
                                                                                                                                num = this.A0j;
                                                                                                                                if (num == null) {
                                                                                                                                    Integer num11 = C0RG.A15;
                                                                                                                                    boolean zA1X2 = AbstractC93744aC.A1X(num, num11);
                                                                                                                                    ThreadKey threadKey9 = this.A0X;
                                                                                                                                    if (threadKey9 != null) {
                                                                                                                                        C41971Jsi c41971JsiA0i = htl.A0i(context2, viewA024, childFragmentManager3, fbUserSession3, this.A0L, this.A0V, mediaViewerTheme2, threadKey7, immutableSet, num, this.A0l, z5, z6, false, false, z7, zA1X2, (threadKey9.A1D() || num == num11) ? false : true, this.A0q);
                                                                                                                                        this.A0T = c41971JsiA0i;
                                                                                                                                        str2 = "mediaViewOverlayController";
                                                                                                                                        c41971JsiA0i.A04();
                                                                                                                                        C41971Jsi c41971Jsi = this.A0T;
                                                                                                                                        if (c41971Jsi != null) {
                                                                                                                                            c41971Jsi.A0c = new DOA(this);
                                                                                                                                            c41971Jsi.A0j = new DOC(this);
                                                                                                                                            View viewA025 = AbstractC07540Bh.A02(this.mView, com.facebook.orca.R.id._name_removed__res_0x7f0b0db0);
                                                                                                                                            MediaViewerTheme mediaViewerTheme3 = this.A0W;
                                                                                                                                            if (mediaViewerTheme3 == null) {
                                                                                                                                                C24750yX.A0O("mediaViewerTheme");
                                                                                                                                            } else {
                                                                                                                                                A1S(mediaViewerTheme3.A01, mediaViewerTheme3.A00);
                                                                                                                                                viewA025.setVisibility(0);
                                                                                                                                                Dialog dialog2 = this.mDialog;
                                                                                                                                                if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                                                                                                                                                    window2.setSoftInputMode(16);
                                                                                                                                                }
                                                                                                                                                if (!A1N() && (dialog = this.mDialog) != null && (window = dialog.getWindow()) != null) {
                                                                                                                                                    C7V4.A00(window);
                                                                                                                                                    View decorView = window.getDecorView();
                                                                                                                                                    C24750yX.A0C(decorView);
                                                                                                                                                    final int systemUiVisibility = decorView.getSystemUiVisibility();
                                                                                                                                                    decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: X.3NC
                                                                                                                                                        @Override // android.view.View.OnSystemUiVisibilityChangeListener
                                                                                                                                                        public final void onSystemUiVisibilityChange(int i) {
                                                                                                                                                            int i2 = systemUiVisibility;
                                                                                                                                                            if (i != i2) {
                                                                                                                                                                AbstractC43371vR.A00(window, i2);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    });
                                                                                                                                                }
                                                                                                                                                ReqContext reqContextA04 = C03H.A04("MediaViewFragment", ReqContextTypeResolver.resolveName(AnonymousClass000.A00(82)));
                                                                                                                                                try {
                                                                                                                                                    MediaMessageItem mediaMessageItem3 = this.A0d;
                                                                                                                                                    if (mediaMessageItem3 == null) {
                                                                                                                                                        C24750yX.A0O("initialMediaItem");
                                                                                                                                                    } else {
                                                                                                                                                        ImmutableList immutableListA08 = A08(this);
                                                                                                                                                        C24750yX.A0G(immutableListA08, 0);
                                                                                                                                                        Iterator it = AbstractC16250gj.A1J(immutableListA08).iterator();
                                                                                                                                                        while (true) {
                                                                                                                                                            if (!it.hasNext()) {
                                                                                                                                                                next = null;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            next = it.next();
                                                                                                                                                            MediaMessageItem mediaMessageItem4 = (MediaMessageItem) immutableListA08.get(AnonymousClass001.A01(next));
                                                                                                                                                            if (mediaMessageItem4 != null) {
                                                                                                                                                                Object objAyR = mediaMessageItem4.AyR();
                                                                                                                                                                Object objAyR2 = mediaMessageItem3.AyR();
                                                                                                                                                                if (objAyR == null || objAyR2 == null) {
                                                                                                                                                                    objAyR = mediaMessageItem4.AsZ();
                                                                                                                                                                    objAyR2 = mediaMessageItem3.AsZ();
                                                                                                                                                                }
                                                                                                                                                                if (C24750yX.areEqual(objAyR, objAyR2) && C24750yX.areEqual(mediaMessageItem4.AzM(), mediaMessageItem3.AzM())) {
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        Integer num12 = (Integer) next;
                                                                                                                                                        if (num12 == null || (iIntValue = num12.intValue()) < 0) {
                                                                                                                                                            C18960nH.A0N("MediaViewFragment", "Download replace image failed MessageId: %s, ImageId: %s", mediaMessageItem3.AzM(), mediaMessageItem3.AsZ());
                                                                                                                                                        } else {
                                                                                                                                                            C40995JaQ c40995JaQ3 = this.A0I;
                                                                                                                                                            if (c40995JaQ3 == null) {
                                                                                                                                                                C24750yX.A0O("mediaViewPagerController");
                                                                                                                                                            } else {
                                                                                                                                                                c40995JaQ3.A07(iIntValue);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if (reqContextA04 != null) {
                                                                                                                                                            reqContextA04.close();
                                                                                                                                                        }
                                                                                                                                                        C273418w.A0G(this.A1F);
                                                                                                                                                        if (this.A0A != null) {
                                                                                                                                                            InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                                                                                                                                                            Integer num13 = this.A0j;
                                                                                                                                                            if (num13 == null) {
                                                                                                                                                                str5 = "mediaViewerEntryPoint";
                                                                                                                                                            } else {
                                                                                                                                                                String strA00 = C7U9.A00(num13);
                                                                                                                                                                MediaMessageItem mediaMessageItem5 = this.A0d;
                                                                                                                                                                if (mediaMessageItem5 != null) {
                                                                                                                                                                    String strName = mediaMessageItem5.Ayd().A0R.name();
                                                                                                                                                                    C18O.A1L(interfaceC12540aGA0K, 1, strName);
                                                                                                                                                                    C41853JqY c41853JqY = new C41853JqY();
                                                                                                                                                                    c41853JqY.A00 = interfaceC12540aGA0K;
                                                                                                                                                                    c41853JqY.A01 = strA00;
                                                                                                                                                                    c41853JqY.A02 = strName;
                                                                                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                                                                    this.A0K = c41853JqY;
                                                                                                                                                                    if (bundle == null) {
                                                                                                                                                                        View viewA026 = AbstractC07540Bh.A02(view, com.facebook.orca.R.id._name_removed__res_0x7f0b0dbb);
                                                                                                                                                                        this.A08 = viewA026;
                                                                                                                                                                        viewA026.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36489HVh(this, 1));
                                                                                                                                                                        requireContext();
                                                                                                                                                                        MigColorScheme migColorScheme = (MigColorScheme) C273418w.A0D(this.A1H);
                                                                                                                                                                        threadKey = this.A0X;
                                                                                                                                                                        if (threadKey != null) {
                                                                                                                                                                            str5 = "threadKey";
                                                                                                                                                                        } else {
                                                                                                                                                                            FbUserSession fbUserSession4 = this.A0A;
                                                                                                                                                                            if (fbUserSession4 != null) {
                                                                                                                                                                                AbstractC209819yc.A01(fbUserSession4, threadKey, migColorScheme, new C22554AnZ(this, 36));
                                                                                                                                                                                ThreadSummary threadSummary2 = this.A0Y;
                                                                                                                                                                                if (threadSummary2 != null) {
                                                                                                                                                                                    A1U(threadSummary2);
                                                                                                                                                                                }
                                                                                                                                                                                InterfaceC36397HQx interfaceC36397HQx = this.A0O;
                                                                                                                                                                                if (interfaceC36397HQx != null) {
                                                                                                                                                                                    interfaceC36397HQx.CEX();
                                                                                                                                                                                }
                                                                                                                                                                                InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                                                                                                                                                                                MediaMessageItem mediaMessageItem6 = this.A0d;
                                                                                                                                                                                if (mediaMessageItem6 != null) {
                                                                                                                                                                                    String strAyR = mediaMessageItem6.AyR();
                                                                                                                                                                                    C5VO c5vo = mediaMessageItem6.Ayd().A0R;
                                                                                                                                                                                    C24750yX.A0G(c5vo, 2);
                                                                                                                                                                                    OnMediaViewFragmentViewCreated onMediaViewFragmentViewCreated = new OnMediaViewFragmentViewCreated("media_view_fragment_view_created");
                                                                                                                                                                                    onMediaViewFragmentViewCreated.A01 = strAyR;
                                                                                                                                                                                    onMediaViewFragmentViewCreated.A00 = c5vo;
                                                                                                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                                                                                    interfaceC875945wA00.Cjl(onMediaViewFragmentViewCreated);
                                                                                                                                                                                    return;
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        if (C18N.A1X(AbstractC93744aC.A0L(((C40900JXd) C273418w.A0D(this.A1G)).A00), 36310452386791781L)) {
                                                                                                                                                                            int i = bundle.getInt("view_pager_position");
                                                                                                                                                                            C40995JaQ c40995JaQ4 = this.A0I;
                                                                                                                                                                            if (c40995JaQ4 == null) {
                                                                                                                                                                                str5 = "mediaViewPagerController";
                                                                                                                                                                            } else {
                                                                                                                                                                                c40995JaQ4.A03.post(new KUY(c40995JaQ4, i));
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        this.A0w = !bundle.getBoolean("controls_visible");
                                                                                                                                                                        View viewA0262 = AbstractC07540Bh.A02(view, com.facebook.orca.R.id._name_removed__res_0x7f0b0dbb);
                                                                                                                                                                        this.A08 = viewA0262;
                                                                                                                                                                        viewA0262.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36489HVh(this, 1));
                                                                                                                                                                        requireContext();
                                                                                                                                                                        MigColorScheme migColorScheme2 = (MigColorScheme) C273418w.A0D(this.A1H);
                                                                                                                                                                        threadKey = this.A0X;
                                                                                                                                                                        if (threadKey != null) {
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                C24750yX.A0O("initialMediaItem");
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    throw C0RU.createAndThrow();
                                                                                                                                                } finally {
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        boolean z72 = this.A0t;
                                                                                                                        num = this.A0j;
                                                                                                                        if (num == null) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                C24750yX.A0O(str2);
                                                                                            }
                                                                                        }
                                                                                        str4 = str5;
                                                                                    }
                                                                                    str4 = "themeWrappedContext";
                                                                                }
                                                                            }
                                                                            C24750yX.A0O(str5);
                                                                        }
                                                                        C24750yX.A0O(str4);
                                                                    }
                                                                    C24750yX.A0O(str6);
                                                                } else {
                                                                    if (AbstractC93744aC.A05(this).getConfiguration().orientation == 2) {
                                                                        if (this.A0A != null) {
                                                                            zA1X = !C18N.A1X(C1CO.A08(), 36325557784369780L);
                                                                            if (zA1X) {
                                                                                aa5 = this.A0Q;
                                                                                if (aa5 != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (!C2TH.A07(this.A0Y) || ((C113355Tl) AbstractC272018e.A05(100163)).A0A(this.A0Y)) {
                                                                        Integer num14 = this.A0j;
                                                                        if (num14 != null) {
                                                                            if (num14 == C0RG.A0N) {
                                                                                C273418w.A0G(this.A1M);
                                                                                if (this.A0A != null) {
                                                                                    interfaceC90164IoA08 = C1CO.A08();
                                                                                    j = 36320811846812535L;
                                                                                    zA1X = C18N.A1X(interfaceC90164IoA08, j);
                                                                                    if (zA1X) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        C24750yX.A0O(str6);
                                                                    }
                                                                    C24750yX.A0O(str4);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        boolean z8 = mediaResourceAyd.A16;
                                                        z = true;
                                                        if (z8) {
                                                        }
                                                        c37629Hu2.A0L = z;
                                                        c40995JaQ = this.A0I;
                                                        if (c40995JaQ == null) {
                                                        }
                                                    }
                                                } else {
                                                    C24750yX.A0O(str6);
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }
}

package com.facebook.messaging.montage.viewer;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.MontageAdsVideo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.forked.viewer.model.StoryBucketLaunchConfig;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageNoteBucketPreview;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.MontageViewerContent;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerFragment;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerView;
import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.presence.api.model.Note;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.widget.CustomViewPager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import p000X.AbstractC07690Bw;
import p000X.AbstractC09130Jc;
import p000X.AbstractC10200Or;
import p000X.AbstractC10760Rg;
import p000X.AbstractC1079454y;
import p000X.AbstractC147896v0;
import p000X.AbstractC165607oQ;
import p000X.AbstractC167517se;
import p000X.AbstractC18590mV;
import p000X.AbstractC203349kd;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC29061Hl;
import p000X.AbstractC29281Ij;
import p000X.AbstractC30282EGl;
import p000X.AbstractC30283EGm;
import p000X.AbstractC30338EIu;
import p000X.AbstractC30342EIz;
import p000X.AbstractC33176FlD;
import p000X.AbstractC33181FlI;
import p000X.AbstractC33568Frm;
import p000X.AbstractC33634Fst;
import p000X.AbstractC39246IkN;
import p000X.AbstractC40711qG;
import p000X.AbstractC45281yp;
import p000X.AbstractC48312Ay;
import p000X.AbstractC49292Ff;
import p000X.AbstractC56223RyW;
import p000X.AbstractC76803hP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C02M;
import p000X.C03H;
import p000X.C06T;
import p000X.C07260Aa;
import p000X.C0C4;
import p000X.C0DB;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0SN;
import p000X.C0X0;
import p000X.C1071651o;
import p000X.C1079354x;
import p000X.C1081055s;
import p000X.C112695Px;
import p000X.C115635cD;
import p000X.C124005sf;
import p000X.C125665vm;
import p000X.C1278160i;
import p000X.C137236bs;
import p000X.C140926iV;
import p000X.C145146q2;
import p000X.C147906v1;
import p000X.C186188pa;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1C4;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1CP;
import p000X.C1E6;
import p000X.C1I7;
import p000X.C1IT;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C1Vd;
import p000X.C21D;
import p000X.C22671ApX;
import p000X.C22833AsR;
import p000X.C23976BVw;
import p000X.C24750yX;
import p000X.C25691C4m;
import p000X.C25692C4n;
import p000X.C25693C4o;
import p000X.C26939Cm2;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27501CwE;
import p000X.C27801Bb;
import p000X.C28051Cd;
import p000X.C28231Dh;
import p000X.C29051Hk;
import p000X.C29931Lm;
import p000X.C2KL;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C2KS;
import p000X.C2L6;
import p000X.C2N6;
import p000X.C2Pl;
import p000X.C2WI;
import p000X.C2d6;
import p000X.C30213EDi;
import p000X.C30219EDq;
import p000X.C30229EEa;
import p000X.C30280EGi;
import p000X.C30281EGj;
import p000X.C30290EGu;
import p000X.C30291EGv;
import p000X.C30292EGw;
import p000X.C30294EGz;
import p000X.C30598ETz;
import p000X.C31205Ein;
import p000X.C32699FYg;
import p000X.C32732FaH;
import p000X.C32733FaI;
import p000X.C32974FgS;
import p000X.C33170Fl7;
import p000X.C33172Fl9;
import p000X.C33194FlV;
import p000X.C33715FuP;
import p000X.C33823FwK;
import p000X.C33828FwT;
import p000X.C34107G5o;
import p000X.C34194GBx;
import p000X.C34550GbN;
import p000X.C34581eE;
import p000X.C35025GjI;
import p000X.C35121Gkv;
import p000X.C35191Gmc;
import p000X.C35193Gme;
import p000X.C35195Gmg;
import p000X.C35201Gmm;
import p000X.C35868H5g;
import p000X.C36291hW;
import p000X.C3ME;
import p000X.C41771sF;
import p000X.C43961wV;
import p000X.C46M;
import p000X.C48332Ba;
import p000X.C48c;
import p000X.C4GG;
import p000X.C4GJ;
import p000X.C4Ib;
import p000X.C4JC;
import p000X.C51S;
import p000X.C53512a1;
import p000X.C56392fW;
import p000X.C57782iL;
import p000X.C57802iN;
import p000X.C5QF;
import p000X.C5QV;
import p000X.C5TV;
import p000X.C62112rg;
import p000X.C64352vo;
import p000X.C6HV;
import p000X.C6HY;
import p000X.C6HZ;
import p000X.C7VF;
import p000X.C81463qK;
import p000X.C84443wC;
import p000X.C84553wO;
import p000X.C84793wt;
import p000X.C84803wu;
import p000X.C866641o;
import p000X.C868442g;
import p000X.C868642i;
import p000X.C93814aK;
import p000X.C93834aM;
import p000X.C99824lL;
import p000X.DG6;
import p000X.DW7;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.ECJ;
import p000X.ED5;
import p000X.EDM;
import p000X.EFF;
import p000X.EGA;
import p000X.EGG;
import p000X.EGJ;
import p000X.EGN;
import p000X.EGO;
import p000X.EGk;
import p000X.EH0;
import p000X.EH2;
import p000X.EH4;
import p000X.EH5;
import p000X.EH7;
import p000X.EH8;
import p000X.EHA;
import p000X.EHS;
import p000X.EI2;
import p000X.EIF;
import p000X.EIO;
import p000X.EIW;
import p000X.EIY;
import p000X.EIZ;
import p000X.EJK;
import p000X.EJZ;
import p000X.EK2;
import p000X.EK3;
import p000X.EKI;
import p000X.ERF;
import p000X.ERG;
import p000X.EU3;
import p000X.EW7;
import p000X.EW8;
import p000X.EW9;
import p000X.EWA;
import p000X.EnumC131566Hd;
import p000X.EnumC131656Hr;
import p000X.EnumC143056mU;
import p000X.EnumC27841Bf;
import p000X.EnumC30319EIa;
import p000X.EnumC40731qI;
import p000X.EnumC54922cc;
import p000X.EnumC81693qi;
import p000X.EnumC81763qp;
import p000X.F1P;
import p000X.F1S;
import p000X.F1U;
import p000X.F1V;
import p000X.F1Y;
import p000X.F1Z;
import p000X.FGB;
import p000X.FV1;
import p000X.FZR;
import p000X.FwS;
import p000X.G0Y;
import p000X.G9I;
import p000X.GF5;
import p000X.GF7;
import p000X.GI1;
import p000X.GQH;
import p000X.GR0;
import p000X.GmQ;
import p000X.HAQ;
import p000X.HEY;
import p000X.HN5;
import p000X.HN7;
import p000X.HNP;
import p000X.HP2;
import p000X.HRO;
import p000X.HU6;
import p000X.HWH;
import p000X.InterfaceC30114E9a;
import p000X.InterfaceC44536KyI;
import p000X.InterfaceC76263er;
import p000X.InterfaceC78153k7;
import p000X.InterfaceC880348f;
import p000X.InterfaceC90164Io;
import p000X.J5C;
import p000X.J7G;
import p000X.K36;
import p000X.L77;
import p000X.PfT;
import p000X.U9Y;
import p000X.ViewOnClickListenerC34508Gag;
import p000X.ViewOnLayoutChangeListenerC36505HWd;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class MontageViewerFragment extends AbstractC48312Ay implements InterfaceC880348f {
    public long A02;
    public long A03;
    public Context A05;
    public FbUserSession A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C30213EDi A0C;
    public ThreadSummary A0D;
    public C30294EGz A0E;
    public AddYoursParticipationViewerFragment A0F;
    public MusicStickerViewerPopupBottomSheetFragment A0G;
    public F1Y A0H;
    public FGB A0I;
    public EIZ A0J;
    public AbstractC30342EIz A0L;
    public C30291EGv A0M;
    public EH2 A0N;
    public AbstractC39246IkN A0O;
    public NavigationTrigger A0P;
    public C93834aM A0Q;
    public EGO A0R;
    public C43961wV A0S;
    public C43961wV A0T;
    public C43961wV A0U;
    public C43961wV A0V;
    public C43961wV A0W;
    public C137236bs A0X;
    public EnumC40731qI A0Y;
    public String A0d;
    public String A0e;
    public boolean A0n;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public C84553wO A0v;
    public C93814aK A0w;
    public C0M4 A0x;
    public C0M4 A0y;
    public C0M4 A0z;
    public C0M4 A10;
    public C1278160i A11;
    public MigColorScheme A12;
    public InterfaceC44536KyI A13;
    public HU6 A14;
    public String A16;
    public String A17;
    public String A18;
    public boolean A19;
    public static final int[] A22 = {7, 14, 28, 60, 180};
    public static final long A21 = TimeUnit.SECONDS.toMillis(4);
    public final ImmutableList.Builder A1c = AbstractC93734aB.A0x();
    public final C0M4 A1F = AbstractC93744aC.A0G();
    public final C0M4 A1m = C271818c.A00(98435);
    public final C0M4 A1s = new C27801Bb(this, 65901);
    public final C0M4 A1B = AbstractC93744aC.A0H();
    public final C0M4 A1n = C271918d.A00(101022);
    public final C0M4 A1p = C271918d.A00(101023);
    public final C0M4 A1L = C271918d.A00(101119);
    public final C0M4 A1R = C271818c.A00(16426);
    public final C0M4 A1M = ECG.A0D();
    public final C0M4 A1Q = new C27801Bb(this, 49494);
    public final C0M4 A1u = C271918d.A00(65538);
    public final C0M4 A1I = C271918d.A00(83179);
    public final C0M4 A1o = C271818c.A00(98519);
    public final C0M4 A1J = ECF.A0V(this, 100595);
    public final C0M4 A1H = C271818c.A00(100027);
    public final C0M4 A1f = C271818c.A00(68315);
    public final C0M4 A1l = C271818c.A00(67043);
    public final C0M4 A1g = C271818c.A00(49291);
    public final C0M4 A1E = C271918d.A00(98361);
    public final C0M4 A1O = C271918d.A00(101155);
    public final C0M4 A1T = ECF.A0V(this, 101168);
    public final C0M4 A1j = ECF.A0V(this, 100781);
    public final C0M4 A1N = new C27801Bb(this, 69572);
    public final C0M4 A1P = C271918d.A00(32913);
    public final C0M4 A1G = AbstractC93744aC.A0F();
    public final C0M4 A1C = C271918d.A00(101117);
    public final C0M4 A1K = C271918d.A00(242);
    public final C2Pl A1w = (C2Pl) C272118f.A01(98439);
    public final C57802iN A1Y = (C57802iN) C272118f.A01(68015);
    public final C33172Fl9 A1x = (C33172Fl9) C272118f.A01(101113);
    public final C36291hW A1y = (C36291hW) C272118f.A01(68038);
    public final C33823FwK A1X = (C33823FwK) C272118f.A01(101115);
    public final C33170Fl7 A1v = (C33170Fl7) C272118f.A01(101114);
    public final C0M4 A1r = C271818c.A00(65777);
    public final C0M4 A1D = C271918d.A00(82696);
    public final C0M4 A1i = new C27801Bb(this, 131209);
    public final C0M4 A1k = C271918d.A00(101118);
    public final C0M4 A1q = C271818c.A00(82512);
    public final C0M4 A1A = C271918d.A00(82928);
    public final C0M4 A1S = C271918d.A00(101122);
    public final C0M4 A1h = C271918d.A00(16396);
    public final C0M4 A1t = C271818c.A00(32774);
    public long A04 = 0;
    public boolean A0k = false;
    public boolean A0j = false;
    public boolean A0o = false;
    public boolean A0m = false;
    public boolean A0l = false;
    public boolean A0i = false;
    public boolean A0p = false;
    public int A0u = -1;
    public final InterfaceC78153k7 A1U = new C1071651o();
    public final InterfaceC76263er A1z = new C35868H5g(this);
    public final InterfaceC30114E9a A1b = new C35201Gmm(this);
    public final Set A1e = new C0SN(0);
    public int A01 = 0;
    public int A00 = 0;
    public final Set A1d = new C0SN(0);
    public EnumC143056mU A0K = EnumC143056mU.A0X;
    public String A0f = "";
    public final AtomicBoolean A20 = new AtomicBoolean(false);
    public int A0t = 1;
    public Long A0c = null;
    public Long A0b = null;
    public Long A0a = null;
    public boolean A0h = false;
    public String A0g = "";
    public String A15 = null;
    public final C33828FwT A1Z = new C33828FwT(this);
    public final C27501CwE A1a = new C27501CwE(this);
    public final HP2 A1V = (HP2) AbstractC272018e.A05(98559);
    public Long A0Z = ECI.A0s();
    public final U9Y A1W = new C30219EDq(this, 2);

    public static int A06(MontageViewerFragment montageViewerFragment, int i) {
        MontageBucket montageBucket;
        ImmutableList immutableList;
        Preconditions.checkNotNull(montageViewerFragment.A0M);
        montageViewerFragment.A1o.get();
        int i2 = 4;
        C30294EGz c30294EGzA07 = montageViewerFragment.A0M.A07(i);
        if (c30294EGzA07 != null && (montageBucket = c30294EGzA07.A03) != null && montageBucket.A03() && (immutableList = montageBucket.A03) != null && !immutableList.isEmpty()) {
            long j = ECF.A0s(immutableList, immutableList.size() - 1).A05;
            Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            if (calendar.get(1) != calendar2.get(1) || calendar.get(2) != calendar2.get(2) || calendar.get(5) != calendar2.get(5)) {
                i2 = 0;
                if (C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72340842837776347L)) {
                    i2 = 3;
                }
            }
        }
        return Math.min(i + i2 + 1, montageViewerFragment.A0M.A04());
    }

    public static Uri A08(MontageBucket montageBucket) {
        ImageData imageData;
        AttachmentImageMap attachmentImageMap;
        MontageCard montageCardA0r = ECF.A0r(montageBucket);
        if (montageCardA0r == null || montageCardA0r.A01() == null || montageCardA0r.A01().isEmpty() || (imageData = ((Attachment) C18N.A0p(montageCardA0r.A01())).A07) == null || (attachmentImageMap = imageData.A03) == null) {
            return null;
        }
        C2d6 c2d6 = C2d6.A02;
        if (attachmentImageMap.A00(c2d6) == null) {
            return null;
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(attachmentImageMap.A00(c2d6).A02);
            return uriA04;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return uriA04;
        }
    }

    public static Fragment A09(MontageViewerFragment montageViewerFragment) {
        FGB fgb = montageViewerFragment.A0I;
        if (fgb == null) {
            return null;
        }
        return (Fragment) AbstractC07690Bw.A00(((EH8) fgb).A00, ECF.A05(montageViewerFragment));
    }

    public static MessengerStoryViewerLoggerData A0A(MontageMusicSticker montageMusicSticker, MontageViewerFragment montageViewerFragment) {
        MontageBucket montageBucket;
        C30294EGz c30294EGz = montageViewerFragment.A0E;
        if (c30294EGz == null || (montageBucket = c30294EGz.A03) == null || ECF.A0r(montageBucket) == null || montageViewerFragment.A06 == null) {
            return null;
        }
        long j = Long.parseLong(ECF.A0r(montageBucket).A0G);
        long jA01 = AbstractC76803hP.A01(montageViewerFragment.A06);
        long j2 = montageMusicSticker != null ? Long.parseLong(montageMusicSticker.A09) : -1L;
        EnumC143056mU enumC143056mU = montageViewerFragment.A0K;
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = j2 != -1 ? Long.valueOf(j2) : null;
        C24750yX.A0G(enumC143056mU, 2);
        return new MessengerStoryViewerLoggerData(enumC143056mU, lValueOf, null, lValueOf2, jA01, false);
    }

    public static EGJ A0B(MontageViewerFragment montageViewerFragment) {
        Fragment fragmentA09 = A09(montageViewerFragment);
        if (fragmentA09 instanceof EGJ) {
            return (EGJ) fragmentA09;
        }
        return null;
    }

    private String A0C(Bundle bundle) {
        String strValueOf;
        MontageBucketPreview montageBucketPreview;
        long j;
        if (bundle == null) {
            return null;
        }
        String str = this.A16;
        if (str != null) {
            return str;
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("thread_infos");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("montage_viewer_content_infos");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("bucket_ids");
        MontageCard montageCard = (MontageCard) bundle.getParcelable("archived_card");
        if (C0DB.A01(stringArrayList) && C0DB.A01(parcelableArrayList) && C0DB.A01(parcelableArrayList2)) {
            if (montageCard != null) {
                j = montageCard.A03;
                strValueOf = String.valueOf(j);
            }
            return this.A16;
        }
        if (C0DB.A00(parcelableArrayList2)) {
            int i = bundle.getInt("starting_index", 0);
            if (((MontageViewerContent) parcelableArrayList2.get(i)).A01 == null) {
                this.A16 = null;
                return this.A16;
            }
            montageBucketPreview = ((MontageViewerContent) parcelableArrayList2.get(i)).A01;
            j = montageBucketPreview.A03.A00;
        } else {
            if (!C0DB.A00(parcelableArrayList)) {
                if (C0DB.A00(stringArrayList)) {
                    strValueOf = stringArrayList.get(0);
                }
                return this.A16;
            }
            montageBucketPreview = (MontageBucketPreview) parcelableArrayList.get(bundle.getInt("starting_index", 0));
            j = montageBucketPreview.A03.A00;
        }
        strValueOf = String.valueOf(j);
        this.A16 = strValueOf;
        return this.A16;
    }

    private void A0D() {
        C43961wV c43961wV = this.A0V;
        if (c43961wV != null) {
            FbUserSession fbUserSession = this.A06;
            if (fbUserSession == null) {
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            }
            if (c43961wV.A05()) {
                LithoView lithoView = (LithoView) c43961wV.A01();
                lithoView.A0m();
                lithoView.A0y();
            }
        }
    }

    private void A0E() {
        if (this.A0V.A06()) {
            A0O(this);
        }
        this.A0X = null;
        A0D();
    }

    private void A0F() {
        MontageBucket montageBucket;
        C30294EGz c30294EGz = this.A0E;
        ECI.A0R(this).A0B((c30294EGz == null || (montageBucket = c30294EGz.A03) == null) ? null : ECH.A0x(montageBucket), "exit_viewer", "tap");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0G(int i, List list, List list2, List list3) throws NumberFormatException {
        MontageBucketPreview montageBucketPreview;
        long j;
        C30291EGv c30291EGv;
        boolean z;
        C30291EGv c30291EGv2;
        String string;
        EH0 eh0;
        int i2 = i;
        Preconditions.checkState(C18O.A1W(this.A0J, EIZ.A07));
        if (list == null && list2 == null && list3 == null) {
            C18N.A0I(this.A1F).DBR("MontageViewerFragment", AbstractC93744aC.A0u("No threads to load in Viewer opened from ", this.A0K));
        } else {
            this.A1n.get();
            Context contextRequireContext = requireContext();
            String str = this.A18;
            String str2 = this.A17;
            Integer numValueOf = Integer.valueOf(this.A0t);
            FbUserSession fbUserSessionA0K = ECF.A0K(this);
            Preconditions.checkNotNull(fbUserSessionA0K);
            C30291EGv c30291EGv3 = new C30291EGv(contextRequireContext, fbUserSessionA0K, numValueOf, str, str2, this.A15, list, list2, list3);
            this.A0M = c30291EGv3;
            if (c30291EGv3.A04() > 0) {
                if (list2 != null && list2.size() > 0 && !this.A19) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((MontageBucketPreview) it.next()).A0B) {
                            this.A19 = true;
                            break;
                        }
                    }
                }
                if (list == null || list.isEmpty()) {
                    if (list2 == null || list2.isEmpty()) {
                        if (list3 != null && !list3.isEmpty() && ((MontageViewerContent) list3.get(0)).A01 != null) {
                            montageBucketPreview = ((MontageViewerContent) list3.get(0)).A01;
                        }
                        if (list2 != null) {
                            long j2 = ((MontageBucketPreview) list2.get(i2)).A03.A00;
                            int iA05 = this.A0M.A05(j2);
                            if (iA05 != -1) {
                                i2 = iA05;
                            } else {
                                C18960nH.A0P("montage_viewer_fragment", "montageBucketId %s is not in dataManager", C18N.A1a(j2));
                            }
                        }
                        c30291EGv = this.A0M;
                        if (c30291EGv != null) {
                            c30291EGv.A09.add(new HN7() { // from class: X.EH1
                                /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
                                /* JADX WARN: Removed duplicated region for block: B:54:0x00a1  */
                                @Override // p000X.HN7
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void CFr(MontageBucket montageBucket, String str3, long j3) throws Resources.NotFoundException, NumberFormatException {
                                    boolean z2;
                                    FGB fgb;
                                    Fragment fragment;
                                    C30294EGz c30294EGz;
                                    MontageCard montageCardA0r;
                                    String str4;
                                    MontageBucket montageBucket2;
                                    MontageViewerFragment montageViewerFragment = this.A00;
                                    ImmutableList immutableList = montageBucket.A03;
                                    if (immutableList != null && montageBucket.A00() == 0) {
                                        MontageViewerFragment.A0b(montageViewerFragment, C0RG.A05, j3);
                                        return;
                                    }
                                    C30294EGz c30294EGz2 = montageViewerFragment.A0E;
                                    if (c30294EGz2 == null || (montageBucket2 = c30294EGz2.A03) == null) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                        if (!Objects.equal(Long.valueOf(j3), Long.valueOf(montageBucket2.A01.A00))) {
                                        }
                                    }
                                    C30291EGv c30291EGv4 = montageViewerFragment.A0M;
                                    if (c30291EGv4 != null) {
                                        C30294EGz c30294EGzA07 = c30291EGv4.A07(c30291EGv4.A05(j3));
                                        if (z2 && (c30294EGz = montageViewerFragment.A0E) != null) {
                                            MontageBucket montageBucket3 = c30294EGz.A03;
                                            if (montageBucket3 == null || (montageCardA0r = ECF.A0r(montageBucket3)) == null || (str4 = montageCardA0r.A0G) == null) {
                                                MontageBucket montageBucket4 = montageViewerFragment.A0E.A03;
                                                if (montageBucket4 != null && montageBucket4.A03 == null && immutableList != null) {
                                                    C30290EGu c30290EGu = (C30290EGu) montageViewerFragment.A1L.get();
                                                    String strValueOf = String.valueOf(C18P.A0D(montageViewerFragment.A1B) - montageViewerFragment.A02);
                                                    C24750yX.A0G(strValueOf, 1);
                                                    c30290EGu.A00.put("thread_load_duration", strValueOf);
                                                }
                                                montageViewerFragment.A0E = c30294EGzA07;
                                            } else {
                                                MontageCard montageCardA0r2 = ECF.A0r(montageBucket);
                                                if (!str4.equals(montageCardA0r2 == null ? null : montageCardA0r2.A0G)) {
                                                    if (str3 == null) {
                                                        str3 = AbstractC1079454y.A00(C0RG.A05);
                                                    }
                                                    MontageViewerFragment.A0c(montageViewerFragment, str3);
                                                }
                                                montageViewerFragment.A0E = c30294EGzA07;
                                            }
                                        }
                                        if (c30294EGzA07 == null || (fgb = montageViewerFragment.A0I) == null) {
                                            return;
                                        }
                                        if (!(fgb instanceof EH7)) {
                                            EGJ egj = (EGJ) ((Fragment) AbstractC07690Bw.A00(((EH8) fgb).A00, 0));
                                            if (egj != null) {
                                                EGJ.A04(egj);
                                                throw new NullPointerException("mBucketId");
                                            }
                                            return;
                                        }
                                        EH7 eh7 = (EH7) fgb;
                                        if (1 - c30294EGzA07.A00 == 0) {
                                            MontageBucket montageBucket5 = c30294EGzA07.A03;
                                            if (montageBucket5 == null) {
                                                Preconditions.checkNotNull(montageBucket5);
                                                throw C0RU.createAndThrow();
                                            }
                                            C30291EGv c30291EGv5 = eh7.A04;
                                            long j4 = montageBucket5.A01.A00;
                                            int iA052 = c30291EGv5.A05(j4);
                                            if (iA052 < 0 || (fragment = (Fragment) AbstractC07690Bw.A00(((EH8) eh7).A00, iA052)) == null) {
                                                C18960nH.A0N("MontageViewerThreadPagerAdapter", "Can't find Fragment for bucket %s to rebind", C18N.A1a(j4));
                                            } else if (fragment instanceof EGJ) {
                                                ((EGJ) fragment).A1e(montageBucket5);
                                            }
                                        }
                                    }
                                }
                            });
                        }
                        z = false;
                        if (list2 != null && !list2.isEmpty() && !EIF.A02(((MontageBucketPreview) list2.get(0)).A04.A0J)) {
                            z = true;
                        }
                        this.A1p.get();
                        this.A0N = new EH2(getContext(), ECF.A0K(this), this.A0K, this.A0M, z);
                        ECI.A0R(this).A0A(A0C(this.mArguments), "omni_load_start");
                        EH2 eh2 = this.A0N;
                        FbUserSession fbUserSessionA0K2 = ECF.A0K(this);
                        Preconditions.checkNotNull(fbUserSessionA0K2);
                        C24750yX.A0G(fbUserSessionA0K2, 0);
                        eh2.A0G.A09.add(new EH4(fbUserSessionA0K2, eh2));
                        this.A0N.A01 = new EH5(this);
                        c30291EGv2 = this.A0M;
                        string = "-1";
                        if (c30291EGv2 != null) {
                            C30292EGw c30292EGw = c30291EGv2.A07;
                            if (c30292EGw.A00.size() > i2 && (eh0 = (EH0) c30292EGw.A00.get(Integer.valueOf(i2))) != null) {
                                string = eh0.A04.A01.toString();
                            }
                        }
                        if (string != null) {
                            C2N6.A07(string, "bucketId");
                            throw C0RU.createAndThrow();
                        }
                        ((C30281EGj) this.A1O.get()).A02(StoryBucketLaunchConfig.class, new StoryBucketLaunchConfig(string));
                        FbUserSession fbUserSessionA0K3 = ECF.A0K(this);
                        EH7 eh7 = new EH7(requireContext(), this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager(), fbUserSessionA0K3, this.A0K, this.A0M, (L77) this.A1r.get(), i2, this.A0t);
                        this.A0I = eh7;
                        AbstractC39246IkN abstractC39246IkN = this.A0O;
                        abstractC39246IkN.A0C = new EI2(this);
                        abstractC39246IkN.A0T(eh7);
                        this.A0O.A0S(i2, false);
                        this.A0E = this.A0M.A07(i2);
                        return;
                    }
                    montageBucketPreview = (MontageBucketPreview) list2.get(0);
                    j = montageBucketPreview.A03.A00;
                } else {
                    j = Long.parseLong(C18N.A0w(list, 0));
                }
                this.A04 = j;
                if (list2 != null) {
                }
                c30291EGv = this.A0M;
                if (c30291EGv != null) {
                }
                z = false;
                if (list2 != null) {
                    z = true;
                }
                this.A1p.get();
                this.A0N = new EH2(getContext(), ECF.A0K(this), this.A0K, this.A0M, z);
                ECI.A0R(this).A0A(A0C(this.mArguments), "omni_load_start");
                EH2 eh22 = this.A0N;
                FbUserSession fbUserSessionA0K22 = ECF.A0K(this);
                Preconditions.checkNotNull(fbUserSessionA0K22);
                C24750yX.A0G(fbUserSessionA0K22, 0);
                eh22.A0G.A09.add(new EH4(fbUserSessionA0K22, eh22));
                this.A0N.A01 = new EH5(this);
                c30291EGv2 = this.A0M;
                string = "-1";
                if (c30291EGv2 != null) {
                }
                if (string != null) {
                }
            }
        }
        this.mShowsDialog = false;
        A0g(this, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x029e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0H(Context context, C5QV c5qv, Message message, MontageViewerFragment montageViewerFragment) throws JSONException, NumberFormatException {
        C5QF c5qfA0k;
        C5QV c5qv2;
        String str;
        String str2;
        MontageBucket montageBucket;
        String strA1A;
        if (montageViewerFragment.A0K.equals(EnumC143056mU.A05)) {
            ThreadKey threadKey = message.A0V;
            C0M4 c0m4 = montageViewerFragment.A07;
            if (c0m4 != null) {
                ((C145146q2) c0m4.get()).A03(EnumC131656Hr.A0D, C2KN.A0V, threadKey, montageViewerFragment.A0D, montageViewerFragment.A0P, null, 15);
            }
            C30294EGz c30294EGz = montageViewerFragment.A0E;
            if (c30294EGz != null && (montageBucket = c30294EGz.A03) != null && montageBucket.A02 != null && threadKey != null) {
                Preconditions.checkNotNull(ECF.A0K(montageViewerFragment));
                if (C18N.A1X(C1CO.A03(), 72341203613391487L)) {
                    NavigationTrigger navigationTrigger = montageViewerFragment.A0P;
                    int i = (navigationTrigger == null || (strA1A = AbstractC165607oQ.A1A(navigationTrigger.A04, "rp")) == null) ? -1 : Integer.parseInt(strA1A);
                    C3ME c3me = (C3ME) montageViewerFragment.A1k.get();
                    FbUserSession fbUserSessionA0K = ECF.A0K(montageViewerFragment);
                    MontageBucket montageBucket2 = montageViewerFragment.A0E.A03;
                    C30290EGu c30290EGuA0L = ECJ.A0L(montageViewerFragment);
                    UserKey userKey = montageViewerFragment.A0E.A03.A02;
                    C24750yX.A0G(userKey, 1);
                    EnumC81763qp enumC81763qp = ((C46M) C273418w.A0D(c30290EGuA0L.A05)).BcN(userKey) ? EnumC81763qp.ACTIVE_NOW : EnumC81763qp.OFFLINE;
                    C0M4 c0m42 = montageViewerFragment.A0z;
                    c3me.A02(EnumC81693qi.A1f, enumC81763qp, fbUserSessionA0K, montageBucket2, montageViewerFragment.A0P, c0m42 == null ? "" : ((EIW) c0m42.get()).A00(), threadKey.A0z(), i);
                }
            }
        }
        A0O(montageViewerFragment);
        montageViewerFragment.A1t.get();
        long jA00 = AbstractC09130Jc.A00();
        ThreadKey threadKey2 = message.A0V;
        if (ThreadKey.A0Y(threadKey2)) {
            Preconditions.checkNotNull(ECF.A0K(montageViewerFragment));
            if (ECJ.A1M()) {
                AbstractC272018e.A05(83241);
                PlatformLogger.platformEventStructuredLoggerFBNStartS2SFlowForMedia(jA00, 0, "montage_viewer", null);
            }
        }
        Preconditions.checkNotNull(montageViewerFragment.A0E);
        MontageBucket montageBucket3 = montageViewerFragment.A0E.A03;
        if (montageBucket3 == null || ECF.A0r(montageBucket3) == null) {
            C18960nH.A0F("MontageViewerFragment", "Trying to send a message without a current item");
            return;
        }
        MontageCard montageCardA0r = ECF.A0r(montageViewerFragment.A0E.A03);
        C32974FgS c32974FgS = (C32974FgS) AbstractC272018e.A07(context, 99188);
        String str3 = montageCardA0r.A0J;
        if (EIF.A01(str3)) {
            MontageMetadata montageMetadata = montageCardA0r.A0A;
            if (montageMetadata == null || (str = montageMetadata.A0N) == null || (str2 = montageCardA0r.A0G) == null) {
                return;
            }
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            List listEmptyList2 = Collections.emptyList();
            C24750yX.A0C(listEmptyList2);
            Share share = new Share(null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, str2, null, listEmptyList, listEmptyList2);
            FbUserSession fbUserSessionA0K2 = ECF.A0K(montageViewerFragment);
            Preconditions.checkNotNull(fbUserSessionA0K2);
            SentShareAttachment sentShareAttachmentA00 = GF5.A00(null, share, c32974FgS.A00(fbUserSessionA0K2, montageCardA0r, null, null, null, false));
            c5qfA0k = ECF.A0k(message);
            c5qfA0k.A1k = str2;
            c5qfA0k.A0J(GR0.A01(c5qv, montageCardA0r, "msg", montageViewerFragment.A0f, montageViewerFragment.A0K.equals(EnumC143056mU.A09)));
            ImmutableMap.Builder builderA15 = ECF.A15();
            builderA15.putAll(message.A1C);
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            c2l6A0v.A0r("message_id", str2);
            if (str3 != null) {
                c2l6A0v.A0r("story_type", str3);
            }
            c5qfA0k.A0K(ECF.A16(builderA15, "montage_reply_data", C24750yX.A03(c2l6A0v)));
            c5qfA0k.A0S = sentShareAttachmentA00;
        } else {
            if (EIF.A00(str3)) {
                FZR fzr = (FZR) montageViewerFragment.A1j.get();
                FbUserSession fbUserSessionA0K3 = ECF.A0K(montageViewerFragment);
                Preconditions.checkNotNull(fbUserSessionA0K3);
                String strA13 = AbstractC93734aB.A13(message);
                String str4 = montageCardA0r.A0G;
                C24750yX.A0G(fbUserSessionA0K3, 0);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                if (strA13 == null) {
                    strA13 = "";
                }
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, strA13, "reply_text");
                C06T.A00(c06tA0Q, str4, "story_id");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31205Ein.class, "MontageInstagramStoryReply", null, "input", "fbandroid", 532754455, 96, 1464443814L, 1464443814L, false, true));
                C1OB c1obA02 = C1O9.A02(fbUserSessionA0K3);
                AbstractC93734aB.A1N(c99824lLA02, 1567251216773138L);
                C273418w.A0J(fzr.A03, EDM.A00(fzr, 49), c1obA02.A05(c99824lLA02, C1081055s.A00));
                if (threadKey2 != null) {
                    UserKey userKeyA0a = C18N.A0a(Long.toString(threadKey2.A02));
                    FbUserSession fbUserSessionA0K4 = ECF.A0K(montageViewerFragment);
                    User userA00 = ((C48332Ba) C1C7.A02(ECG.A05(montageViewerFragment, fbUserSessionA0K4), fbUserSessionA0K4, 65744)).A00(userKeyA0a);
                    if (C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72341633110187361L)) {
                        A0Y(montageViewerFragment, userKeyA0a);
                        return;
                    } else {
                        ECG.A0X(montageViewerFragment).A0G(userA00, A21);
                        return;
                    }
                }
                return;
            }
            if (AbstractC203349kd.A00(context, ECF.A0K(montageViewerFragment), PfT.A04)) {
                return;
            }
            ImmutableMap immutableMapA01 = GR0.A01(c5qv, montageCardA0r, "msg", montageViewerFragment.A0f, montageViewerFragment.A0K.equals(EnumC143056mU.A09));
            c5qfA0k = ECF.A0k(message);
            FbUserSession fbUserSessionA0K5 = ECF.A0K(montageViewerFragment);
            Preconditions.checkNotNull(fbUserSessionA0K5);
            UserKey userKey2 = montageViewerFragment.A0E.A03.A02;
            if (userKey2 != null) {
                boolean z = ((C46M) C273418w.A0D(ECJ.A0L(montageViewerFragment).A05)).BcN(userKey2);
                switch (montageViewerFragment.A0K.ordinal()) {
                    case 2:
                    case 3:
                        c5qv2 = C5QV.A0m;
                        break;
                    case 6:
                        c5qv2 = C5QV.A0o;
                        break;
                    case 10:
                        if (!z) {
                            c5qv2 = C5QV.A0k;
                            break;
                        } else {
                            c5qv2 = C5QV.A0l;
                            break;
                        }
                    case 14:
                        c5qv2 = C5QV.A0n;
                        break;
                    case 19:
                        c5qv2 = C5QV.A0Z;
                        break;
                    case 26:
                        c5qv2 = C5QV.A0c;
                        break;
                    case 30:
                        c5qv2 = C5QV.A04;
                        break;
                    case 31:
                        c5qv2 = C5QV.A15;
                        break;
                    default:
                        c5qv2 = C5QV.A1R;
                        break;
                }
                String string = c5qv2.toString();
                C18O.A1N(fbUserSessionA0K5, 0, string);
                GF7.A00(context, fbUserSessionA0K5, c5qfA0k, message, montageCardA0r, string, null, null, null, immutableMapA01, false);
            }
        }
        c5qfA0k.A1q = String.valueOf(jA00);
        A0I(context, c5qv, AbstractC93734aB.A0g(c5qfA0k), montageViewerFragment, montageViewerFragment.A0E.A03.A02);
        A0e(montageViewerFragment, "");
    }

    public static void A0I(Context context, final C5QV c5qv, final Message message, final MontageViewerFragment montageViewerFragment, final UserKey userKey) {
        UserKey userKey2;
        C30294EGz c30294EGz = montageViewerFragment.A0E;
        final User userA00 = null;
        if (c30294EGz != null && c30294EGz.A03 != null && montageViewerFragment.getContext() != null) {
            UserKey userKey3 = montageViewerFragment.A0E.A03.A02;
            FbUserSession fbUserSession = montageViewerFragment.A06;
            C48332Ba c48332Ba = (C48332Ba) C1C7.A02(ECG.A05(montageViewerFragment, fbUserSession), fbUserSession, 65744);
            if (c48332Ba != null) {
                userA00 = c48332Ba.A00(userKey3);
            }
        }
        MontageViewerReplyStatusView montageViewerReplyStatusViewA0X = ECG.A0X(montageViewerFragment);
        if (!C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72341633110187361L)) {
            Preconditions.checkNotNull(montageViewerFragment.A06);
            montageViewerReplyStatusViewA0X.A08.A07(0.0d);
            montageViewerReplyStatusViewA0X.A05.setText(2132027387);
            if (userA00 == null) {
                montageViewerReplyStatusViewA0X.A0A.A07(0.0d);
            } else {
                montageViewerReplyStatusViewA0X.A0B.A03(C53512a1.A01(userA00, null));
                montageViewerReplyStatusViewA0X.A0A.A04();
            }
            montageViewerReplyStatusViewA0X.A09.A04();
            montageViewerReplyStatusViewA0X.removeCallbacks(montageViewerReplyStatusViewA0X.A0C);
            montageViewerReplyStatusViewA0X.A01 = false;
        }
        if (message.A0V == null) {
            ECG.A0X(montageViewerFragment).A0F();
            ECH.A1T(ECF.A10(montageViewerFragment.A1Q), 2132034523);
            return;
        }
        HN5 hn5 = new HN5() { // from class: X.Gmf
            /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
            @Override // p000X.HN5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void CQk(FV1 fv1) {
                boolean z;
                MontageViewerFragment montageViewerFragment2 = montageViewerFragment;
                Message message2 = message;
                UserKey userKey4 = userKey;
                C5QV c5qv2 = c5qv;
                User user = userA00;
                C5QQ c5qq = (C5QQ) ECG.A0t(montageViewerFragment2.A0B);
                EnumC143056mU enumC143056mU = montageViewerFragment2.A0K;
                if (userKey4 != null) {
                    z = ((C46M) C273418w.A0D(ECJ.A0L(montageViewerFragment2).A05)).BcN(userKey4);
                }
                FLZ flzA00 = AbstractC33182FlJ.A00(enumC143056mU, z);
                Preconditions.checkNotNull(montageViewerFragment2.A06);
                C1E6.A0C(montageViewerFragment2.A1R, new EGA(15, userKey4, user, montageViewerFragment2), c5qq.A0O(c5qv2, message2, NavigationTrigger.A03(flzA00.loggingName), "messenger_montage_viewer"));
            }
        };
        C30294EGz c30294EGz2 = montageViewerFragment.A0E;
        Preconditions.checkState(AnonymousClass001.A1S(c30294EGz2));
        MontageBucket montageBucket = c30294EGz2.A03;
        Preconditions.checkState(montageBucket != null);
        C35193Gme c35193Gme = new C35193Gme(message, hn5, montageViewerFragment, 1);
        String str = null;
        if (montageBucket == null) {
            userKey2 = null;
        } else {
            userKey2 = montageBucket.A02;
            str = montageBucket.A05;
        }
        A0K(context, c35193Gme, montageViewerFragment, userKey2, str);
    }

    public static void A0J(Context context, HN5 hn5, MontageViewerFragment montageViewerFragment) {
        UserKey userKey;
        String str;
        MontageBirthdayBucketPreview montageBirthdayBucketPreview;
        C30294EGz c30294EGz = montageViewerFragment.A0E;
        if (c30294EGz == null || (montageBirthdayBucketPreview = c30294EGz.A02) == null) {
            userKey = null;
            str = null;
        } else {
            userKey = montageBirthdayBucketPreview.A00.A0n;
            str = montageBirthdayBucketPreview.A02;
        }
        A0K(context, hn5, montageViewerFragment, userKey, str);
    }

    public static void A0K(Context context, final HN5 hn5, MontageViewerFragment montageViewerFragment, UserKey userKey, String str) {
        Executor executorA14 = C18N.A14(montageViewerFragment.A1R);
        if (userKey == null) {
            final FV1 fv1 = new FV1();
            fv1.A00 = null;
            fv1.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            executorA14.execute(new Runnable() { // from class: X.HCO
                public static final String __redex_internal_original_name = "MontageViewerFragment$$ExternalSyntheticLambda18";

                @Override // java.lang.Runnable
                public final void run() {
                    hn5.CQk(fv1);
                }
            });
            return;
        }
        C32974FgS c32974FgS = (C32974FgS) AbstractC272018e.A07(context, 99188);
        ThreadKey threadKeyA00 = C51S.A00((C51S) montageViewerFragment.A1s.get(), userKey);
        FV1 fv12 = new FV1();
        fv12.A00 = threadKeyA00;
        fv12.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC27841Bf enumC27841Bf = userKey.type;
        EnumC27841Bf enumC27841Bf2 = EnumC27841Bf.FACEBOOK;
        Preconditions.checkArgument(C18O.A1W(enumC27841Bf, enumC27841Bf2));
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A01(enumC27841Bf2, userKey.f3830id);
        Preconditions.checkNotNull(str);
        c1cpA0g.A0v = str;
        C1E6.A0E(new EGA(17, hn5, fv12, montageViewerFragment), c32974FgS.A01(ECF.A0K(montageViewerFragment), ECF.A11(c1cpA0g)), executorA14);
    }

    public static void A0L(C6HV c6hv, MontageViewerFragment montageViewerFragment, NavigationTrigger navigationTrigger) {
        if (montageViewerFragment.getContext() != null) {
            C6HZ c6hz = C6HZ.A04;
            AbstractC10200Or.A04(MontageComposerActivity.A1A(montageViewerFragment.getContext(), AbstractC147896v0.A02(montageViewerFragment.requireContext(), (C81463qK) montageViewerFragment.A1I.get(), c6hz, c6hv), navigationTrigger), montageViewerFragment, 3);
        }
    }

    private void A0M(MontageBucket montageBucket, Integer num, String str, int i, boolean z) {
        EIY eiy;
        MontageBucketKey montageBucketKey;
        int i2;
        C30291EGv c30291EGv = this.A0M;
        C30294EGz c30294EGzA07 = c30291EGv == null ? null : c30291EGv.A07(i);
        if ("next_bucket".equals(str) && (c30294EGzA07 == null || (i2 = c30294EGzA07.A00) == 4 || i2 == 10)) {
            return;
        }
        C30291EGv c30291EGv2 = this.A0M;
        int iA04 = c30291EGv2 == null ? 0 : c30291EGv2.A04();
        ((EIW) ECG.A0t(this.A0z)).A01++;
        Long lValueOf = montageBucket == null ? null : Long.valueOf(montageBucket.A01.A00);
        if ((str.equals("next_bucket") || str.equals("prev_bucket")) && c30294EGzA07 != null && c30294EGzA07.A00 == 1) {
            C30280EGi c30280EGiA0R = ECI.A0R(this);
            EIZ eiz = this.A0J;
            String string = this.A0K.toString();
            synchronized (c30280EGiA0R) {
                C24750yX.A0G(num, 2);
                C30280EGi.A01(c30280EGiA0R, num, montageBucket != null ? ECH.A0x(montageBucket) : null, str, string, 5507479, iA04, i);
                c30280EGiA0R.A04(montageBucket, eiz);
            }
            if (z) {
                ((EIY) ECG.A0t(this.A10)).A02(str);
            }
            eiy = (EIY) ECG.A0t(this.A10);
            synchronized (eiy) {
                if (eiy.A01 != 0) {
                    eiy.A00 = (montageBucket == null || (montageBucketKey = montageBucket.A01) == null) ? 0L : montageBucketKey.A00;
                    AbstractC93744aC.A0O(eiy.A02).flowMarkPoint(eiy.A01, AbstractC33176FlD.A00(C0RG.A0Y));
                }
            }
        } else {
            if (!str.equals("next_thread") && !str.equals("prev_thread")) {
                C18960nH.A0G("MontageViewerFragment", AbstractC10760Rg.A0Z("logMontageLoadTransition should never be called for ", str));
                return;
            }
            C30280EGi c30280EGiA0R2 = ECI.A0R(this);
            String strValueOf = lValueOf != null ? String.valueOf(lValueOf) : null;
            String string2 = this.A0K.toString();
            synchronized (c30280EGiA0R2) {
                C24750yX.A0G(num, 1);
                C30280EGi.A01(c30280EGiA0R2, num, strValueOf, str, string2, 5516434, iA04, i);
            }
            if (z) {
                ((EIY) ECG.A0t(this.A10)).A02(str);
            }
            eiy = (EIY) ECG.A0t(this.A10);
            synchronized (eiy) {
                if (EIY.A00(eiy, montageBucket)) {
                    AbstractC93744aC.A0O(eiy.A02).flowMarkPoint(eiy.A01, AbstractC33176FlD.A00(C0RG.A0N));
                }
            }
        }
    }

    private void A0N(MontageCard montageCard) {
        UserKey userKey;
        Preconditions.checkState(C18O.A1W(this.A0J, EIZ.A02));
        FbUserSession fbUserSessionA0K = ECF.A0K(this);
        C0X0 childFragmentManager = getChildFragmentManager();
        C24750yX.A0G(childFragmentManager, 1);
        F1P f1p = new F1P(childFragmentManager);
        f1p.A00 = fbUserSessionA0K;
        f1p.A01 = montageCard;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0I = f1p;
        AbstractC39246IkN abstractC39246IkN = this.A0O;
        abstractC39246IkN.A0C = new EI2(this);
        abstractC39246IkN.A0T(f1p);
        MontageUser montageUser = montageCard.A08;
        String str = null;
        if (montageUser != null) {
            userKey = montageUser.A01;
            str = montageUser.A02;
        } else {
            userKey = null;
        }
        this.A0E = new C30294EGz(new MontageBucket(new MontageBucketKey(montageCard.A03), userKey, null, str, -1, false), 1);
    }

    public static void A0O(MontageViewerFragment montageViewerFragment) {
        montageViewerFragment.A0V.A03();
        C137236bs c137236bs = montageViewerFragment.A0X;
        if (c137236bs != null) {
            AbstractC167517se.A02(c137236bs, DeactivateAllEvent.A03);
        }
        montageViewerFragment.A0S.A03();
        montageViewerFragment.A0T.A03();
        EGJ egjA0B = A0B(montageViewerFragment);
        if (egjA0B != null) {
            egjA0B.A1g(false);
        }
        Fragment fragmentA09 = A09(montageViewerFragment);
        if (fragmentA09 instanceof C25691C4m) {
            ((C25691C4m) fragmentA09).A1h();
        }
        A0W(montageViewerFragment);
        if (montageViewerFragment.mView == null || !C18N.A1X(AbstractC93734aB.A0o(ECF.A0K(montageViewerFragment), 0), 72340842836334536L)) {
            return;
        }
        ((InputMethodManager) montageViewerFragment.A1i.get()).hideSoftInputFromWindow(montageViewerFragment.mView.getWindowToken(), 0);
    }

    public static void A0P(final MontageViewerFragment montageViewerFragment) {
        if (montageViewerFragment.A06 != null && C18N.A1X(C1CO.A03(), 72343140643645032L)) {
            if (montageViewerFragment.A06 == null || !C18N.A1X(C1CO.A03(), 72343140643645032L) || montageViewerFragment.A0l || montageViewerFragment.A0j || montageViewerFragment.A0m || montageViewerFragment.A0i || !A0n(montageViewerFragment)) {
                return;
            }
            if (montageViewerFragment.A06 != null && C18N.A1X(C1CO.A03(), 72343140643776105L)) {
                try {
                    if (!((C2WI) AbstractC272018e.A05(65882)).A02(CallerContext.A0B("MontageViewerFragment"), "fx_cal_android_montage")) {
                    }
                } catch (Exception e) {
                    C18960nH.A0H("MontageViewerFragment", C18M.A00(729), e);
                }
            }
            montageViewerFragment.A0l = true;
            C18N.A14(montageViewerFragment.A1M).execute(new Runnable() { // from class: X.HAI
                public static final String __redex_internal_original_name = "MontageViewerFragment$$ExternalSyntheticLambda11";

                @Override // java.lang.Runnable
                public final void run() {
                    MontageViewerFragment montageViewerFragment2 = this.A00;
                    C34382GKx c34382GKx = (C34382GKx) AbstractC272018e.A05(99512);
                    c34382GKx.A01(montageViewerFragment2.A05, ECF.A0K(montageViewerFragment2), new C35205Gmq(montageViewerFragment2, c34382GKx), null);
                }
            });
            return;
        }
        if (montageViewerFragment.A0j || montageViewerFragment.A0m || montageViewerFragment.A0i) {
            return;
        }
        A0R(montageViewerFragment);
    }

    public static void A0Q(MontageViewerFragment montageViewerFragment) {
        C30291EGv c30291EGv = montageViewerFragment.A0M;
        if (c30291EGv == null || montageViewerFragment.A0I == null) {
            return;
        }
        int iA04 = (c30291EGv.A04() - ECF.A05(montageViewerFragment)) - 1;
        if (iA04 <= 0) {
            Preconditions.checkNotNull(montageViewerFragment.A06);
            if (!C18N.A1X(C1CO.A03(), 2378184212827150976L)) {
                return;
            }
        }
        C32732FaH c32732FaH = (C32732FaH) ECG.A0t(montageViewerFragment.A0x);
        FwS fwS = new FwS(montageViewerFragment);
        if (C18N.A1X(C1CO.A08(), 36311831069397029L)) {
            GQH gqh = (GQH) C273418w.A0D(c32732FaH.A02);
            FbUserSession fbUserSession = c32732FaH.A00;
            C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), C18M.A00(1797));
            if (c62112rgA0A.isSampled()) {
                C0M4 c0m4 = gqh.A04;
                c62112rgA0A.A5N("is_zero_rated", Boolean.valueOf(((C41771sF) c0m4.get()).A0F().contains("messenger_hide_ads")));
                c62112rgA0A.A5N("is_zero_rated_with_paid_data", Boolean.valueOf(((C41771sF) c0m4.get()).A0F().contains(C18M.A00(46))));
                AbstractC93734aB.A1L(c62112rgA0A, ((EIW) C1C7.A04(((C19p) gqh.A03.get()).A02(), 100779)).A00());
                c62112rgA0A.Beo();
            }
            C32699FYg c32699FYg = (C32699FYg) C273418w.A0D(c32732FaH.A03);
            G9I g9i = new G9I(c32732FaH, fwS);
            C24750yX.A0G(fbUserSession, 0);
            C64352vo c64352voA00 = C64352vo.A00(32);
            C32733FaI c32733FaI = (C32733FaI) AbstractC93754aD.A0m(c32699FYg.A01, fbUserSession, 101109);
            c64352voA00.A08("device_id", AbstractC22361AkM.A0s(c32699FYg.A03));
            c64352voA00.A09("number_of_story_buckets", iA04);
            C28051Cd c28051CdA04 = ((C29051Hk) C273418w.A0D(((C33715FuP) c32733FaI.A03.get()).A00)).A04(AbstractC28041Cc.A0B, "messenger_story_ads_impression_cache/");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            long jA0D = C18P.A0D(c32733FaI.A01);
            C0M4 c0m42 = c32733FaI.A02;
            TreeMap treeMapAmS = C18N.A0Q(c0m42).AmS(c28051CdA04);
            C4JC c4jcA06 = c28051CdA04.A06("__prefs_data_migrated__");
            if (treeMapAmS.containsKey(c4jcA06)) {
                treeMapAmS.remove(c4jcA06);
            }
            C48c c48cA0V = C18P.A0V(c0m42);
            Iterator itA0t = C18O.A0t(treeMapAmS);
            while (itA0t.hasNext()) {
                C28051Cd c28051Cd = (C28051Cd) itA0t.next();
                if (jA0D - AnonymousClass001.A07(treeMapAmS.get(c28051Cd)) > C18N.A0B(C1CO.A08(), 36593306046170550L)) {
                    c48cA0V.Co4(c28051Cd);
                    c48cA0V.commit();
                } else {
                    arrayListA0t.add(c28051Cd.A02(c28051CdA04));
                }
            }
            c64352voA00.A04(arrayListA0t, "recently_seen_ad_ids");
            ECH.A0d(c32699FYg.A02).A04(new ED5(g9i, 4), C1O9.A02(fbUserSession).A03(C84793wt.A00(c64352voA00)), "FETCH_MONTAGE_ADS");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0R(MontageViewerFragment montageViewerFragment) {
        int iA05 = ECF.A05(montageViewerFragment);
        if (montageViewerFragment.A0M != null && montageViewerFragment.A0r && A0n(montageViewerFragment)) {
            if (C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72340842837710810L)) {
                if (C18P.A0D(montageViewerFragment.A1B) - C18O.A06(C18N.A0Q(montageViewerFragment.A1G), GI1.A09) >= 86400000) {
                    montageViewerFragment.A0M.A0B(new C30294EGz(4), A06(montageViewerFragment, iA05));
                    montageViewerFragment.A0i = true;
                    FGB fgb = montageViewerFragment.A0I;
                    if (fgb != null) {
                        fgb.A06();
                    }
                }
            }
        }
        A0Q(montageViewerFragment);
        montageViewerFragment.A0j = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0S(final MontageViewerFragment montageViewerFragment) {
        C30291EGv c30291EGv;
        MontageBucket montageBucket;
        MontageBucket montageBucket2;
        MontageBucketKey montageBucketKey;
        if (!montageViewerFragment.A0k) {
            C18N.A14(montageViewerFragment.A1M).execute(new Runnable() { // from class: X.HAJ
                public static final String __redex_internal_original_name = "MontageViewerFragment$$ExternalSyntheticLambda17";

                @Override // java.lang.Runnable
                public final void run() {
                    final MontageViewerFragment montageViewerFragment2 = this.A00;
                    final long j = montageViewerFragment2.A04;
                    if (AbstractC30338EIu.A00(montageViewerFragment2.A0K) && j != 0) {
                        if (AbstractC30283EGm.A00(ECF.A0K(montageViewerFragment2), montageViewerFragment2.A1Y, montageViewerFragment2.A0K)) {
                            montageViewerFragment2.A0Z = Long.valueOf(j);
                            Context context = montageViewerFragment2.getContext();
                            if (montageViewerFragment2.A0M != null && context != null) {
                                HP2 hp2 = montageViewerFragment2.A1V;
                                hp2.toString();
                                EnumC476227t enumC476227t = EnumC476227t.A03;
                                hp2.DC7(ECF.A0K(montageViewerFragment2), montageViewerFragment2.A1W, enumC476227t);
                            }
                        } else {
                            C56392fW c56392fW = (C56392fW) ECG.A0t(montageViewerFragment2.A0A);
                            InterfaceC88814Cc interfaceC88814Cc = new InterfaceC88814Cc() { // from class: X.GmP
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p000X.InterfaceC88814Cc
                                public final void CBv(Object obj) {
                                    MontageViewerFragment montageViewerFragment3 = montageViewerFragment2;
                                    long j2 = j;
                                    ImmutableList immutableList = (ImmutableList) obj;
                                    if (immutableList == null || immutableList.isEmpty() || ((MontageBucketInfo) immutableList.get(0)).A02.isEmpty() || ECF.A0s(((MontageBucketInfo) immutableList.get(0)).A02, 0).A0Q) {
                                        return;
                                    }
                                    Context context2 = montageViewerFragment3.getContext();
                                    if (montageViewerFragment3.A0M == null || context2 == null) {
                                        return;
                                    }
                                    HP2 hp22 = (HP2) AbstractC272018e.A07(context2, 98558);
                                    EnumC476227t enumC476227t2 = EnumC476227t.A03;
                                    hp22.DC7(ECF.A0K(montageViewerFragment3), new GlT(montageViewerFragment3, j2), enumC476227t2);
                                }
                            };
                            Executor executorA14 = C18N.A14(montageViewerFragment2.A1M);
                            C24750yX.A0G(executorA14, 2);
                            c56392fW.A04(interfaceC88814Cc, AbstractC93734aB.A0y(Long.valueOf(j)), executorA14);
                        }
                    }
                    montageViewerFragment2.A0k = true;
                }
            });
        }
        C33823FwK c33823FwK = montageViewerFragment.A1X;
        Preconditions.checkNotNull(montageViewerFragment.A06);
        C0M4 c0m4 = c33823FwK.A00.A00;
        if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36324840524765118L) && !montageViewerFragment.A0m) {
            C0M4 c0m42 = montageViewerFragment.A1G;
            long jAxM = C18N.A0Q(c0m42).AxM(GI1.A0J, 0L);
            C0M4 c0m43 = montageViewerFragment.A1B;
            if (C18P.A0D(c0m43) - jAxM >= C18N.A08((InterfaceC90164Io) c0m4.get(), 36606315501658026L) * 3600000) {
                Preconditions.checkNotNull(montageViewerFragment.A06);
                if (!C18N.A1X((InterfaceC90164Io) c0m4.get(), 36324840525027263L)) {
                    int iAxM = (int) C18N.A0Q(c0m42).AxM(GI1.A0H, 0L);
                    int[] iArr = A22;
                    if (iAxM < 5) {
                        if (iAxM > 0) {
                            if (C18P.A0D(c0m43) - C18N.A0Q(c0m42).AxM(GI1.A0I, 0L) >= iArr[iAxM - 1] * 86400000) {
                                montageViewerFragment.A0m = true;
                                boolean zA1X = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36324840525420483L);
                                FbUserSession fbUserSessionA0K = ECF.A0K(montageViewerFragment);
                                Preconditions.checkNotNull(fbUserSessionA0K);
                                C21D c21d = (C21D) C1C7.A04(fbUserSessionA0K, zA1X ? 82501 : 82500);
                                int iA05 = ECF.A05(montageViewerFragment);
                                Context context = montageViewerFragment.A05;
                                int iA08 = C18N.A08((InterfaceC90164Io) c0m4.get(), 36606315501526953L);
                                C35121Gkv c35121Gkv = new C35121Gkv(montageViewerFragment, iA05);
                                C24750yX.A0G(context, 0);
                                C1I7 c1i7A0M = C18P.A0M();
                                HEY hey = new HEY(context, c35121Gkv, c21d, iA08);
                                C1IT c1it = (C1IT) C273418w.A0D(c21d.A0A);
                                c1i7A0M.A01 = hey;
                                c1i7A0M.A03(C18M.A00(298));
                                c1i7A0M.A02(ServerW3CShippingAddressConstants.DEFAULT);
                                c1it.A03(c1i7A0M.A01(), "None");
                            }
                        }
                    }
                }
            }
        }
        A0P(montageViewerFragment);
        EH2 eh2 = montageViewerFragment.A0N;
        if (eh2 != null && !montageViewerFragment.A0o) {
            int iA052 = ECF.A05(montageViewerFragment);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            int i = 0;
            do {
                c30291EGv = eh2.A0G;
                C30294EGz c30294EGzA07 = c30291EGv.A07(iA052 + i);
                if (c30294EGzA07 != null && (montageBucket2 = c30294EGzA07.A03) != null && (montageBucketKey = montageBucket2.A01) != null) {
                    long j = montageBucketKey.A00;
                    if (j > 0) {
                        builderA0x.add((Object) String.valueOf(j));
                    }
                }
                i++;
            } while (i < 2);
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            if (!immutableListA01.isEmpty()) {
                C4GG c4ggA0e = C18N.A0e(EIO.A00(immutableListA01));
                while (c4ggA0e.hasNext()) {
                    Number number = (Number) c4ggA0e.next();
                    C24750yX.A0F(number);
                    long jLongValue = number.longValue();
                    C30294EGz c30294EGzA072 = c30291EGv.A07(c30291EGv.A05(jLongValue));
                    if (c30294EGzA072 != null && (montageBucket = c30294EGzA072.A03) != null) {
                        c30291EGv.A09(montageBucket, EnumC30319EIa.A03, c30291EGv.A05(jLongValue), true);
                    }
                }
            }
        }
        montageViewerFragment.A0o = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0T(MontageViewerFragment montageViewerFragment) {
        boolean zA1W;
        int iA06;
        C30294EGz c30294EGzA07;
        C30291EGv c30291EGv;
        MontageBucket montageBucket;
        if (montageViewerFragment.A0J == EIZ.A07) {
            montageViewerFragment.A0E();
            int iA05 = ECF.A05(montageViewerFragment);
            C30291EGv c30291EGv2 = montageViewerFragment.A0M;
            if (c30291EGv2 != null) {
                C30294EGz c30294EGzA072 = c30291EGv2.A07(iA05);
                C30294EGz c30294EGz = montageViewerFragment.A0E;
                if (c30294EGz == null || c30294EGzA072 == null) {
                    zA1W = false;
                    iA06 = iA05;
                } else {
                    iA06 = montageViewerFragment.A0M.A06(c30294EGz);
                    zA1W = AbstractC22357AkI.A1W(iA05, iA06);
                }
                String strA0x = null;
                if (montageViewerFragment.A00 == 1 && montageViewerFragment.A01 == 2) {
                    MontageBucket montageBucket2 = c30294EGzA072 == null ? null : c30294EGzA072.A03;
                    C30294EGz c30294EGz2 = montageViewerFragment.A0E;
                    if (c30294EGz2 != null) {
                        boolean z = c30294EGz2.A00 == 8;
                        if (zA1W) {
                            if (z) {
                                montageViewerFragment.A0j(true);
                            }
                            Integer num = C0RG.A0j;
                            montageViewerFragment.A0M(montageBucket2, num, "prev_bucket", iA05, montageViewerFragment.A0l(iA06));
                            ECG.A1J(montageViewerFragment, num);
                        } else {
                            if (z) {
                                montageViewerFragment.A0j(false);
                            }
                            Integer num2 = C0RG.A0Y;
                            montageViewerFragment.A0M(montageBucket2, num2, "next_bucket", iA05, montageViewerFragment.A0l(iA06));
                            ECG.A1J(montageViewerFragment, num2);
                        }
                    }
                }
                montageViewerFragment.A0E = c30294EGzA072;
                C0M4 c0m4 = montageViewerFragment.A09;
                C0M4 c0m42 = c0m4;
                if (c0m4 != null) {
                    C30280EGi c30280EGi = (C30280EGi) c0m4.get();
                    if (c30294EGzA072 != null && (montageBucket = c30294EGzA072.A03) != null) {
                        strA0x = ECH.A0x(montageBucket);
                    }
                    c30280EGi.A09(strA0x, "onCurrentMontageChanged");
                    EnumC30319EIa enumC30319EIa = !montageViewerFragment.A0o ? EnumC30319EIa.A05 : EnumC30319EIa.A03;
                    EH2 eh2 = montageViewerFragment.A0N;
                    if (eh2 != null) {
                        FbUserSession fbUserSession = montageViewerFragment.A06;
                        c0m42 = fbUserSession;
                        if (fbUserSession != 0) {
                            eh2.A05(fbUserSession, enumC30319EIa, iA05);
                        }
                    }
                    if (iA05 != 2 || (c30294EGzA07 = montageViewerFragment.A0M.A07(1)) == null || c30294EGzA07.A00 != 5 || (c30291EGv = montageViewerFragment.A0M) == null || montageViewerFragment.A0I == null || c30291EGv.A07(1) == null || montageViewerFragment.A0M.A07(1).A00 != 5) {
                        return;
                    }
                    montageViewerFragment.A0M.A08.remove(1);
                    montageViewerFragment.A0M.A08();
                    FGB fgb = montageViewerFragment.A0I;
                    if (fgb instanceof EH7) {
                        EH7 eh7 = (EH7) fgb;
                        eh7.A00 = true;
                        new Handler().postDelayed(new HAQ(eh7), 500L);
                    }
                    montageViewerFragment.A0I.A06();
                    montageViewerFragment.A0O.A0S(1, false);
                    return;
                }
                Preconditions.checkNotNull(c0m42);
                throw C0RU.createAndThrow();
            }
        }
    }

    public static void A0U(MontageViewerFragment montageViewerFragment) {
        Fragment fragmentA09 = A09(montageViewerFragment);
        if (fragmentA09 != null) {
            if (fragmentA09 instanceof EGJ) {
                EGJ egj = (EGJ) fragmentA09;
                EGJ.A0n(egj);
                EGJ.A0m(egj);
                return;
            }
            if (fragmentA09 instanceof EWA) {
                EWA ewa = (EWA) fragmentA09;
                C34107G5o c34107G5o = ewa.A0H;
                if (c34107G5o != null) {
                    MontageViewerFragment montageViewerFragment2 = ewa.A0K;
                    C24750yX.A0F(montageViewerFragment2);
                    c34107G5o.A0A = montageViewerFragment2.A1T();
                    C34107G5o.A00(c34107G5o);
                    return;
                }
                return;
            }
            if (fragmentA09 instanceof EW9) {
                EW9 ew9 = (EW9) fragmentA09;
                if (ew9.A08 == null) {
                    ew9.A1X();
                }
                MontageViewerFragment montageViewerFragment3 = ew9.A08;
                if (montageViewerFragment3 != null) {
                    if (montageViewerFragment3.A1T()) {
                        ew9.A1X();
                        return;
                    } else {
                        ew9.A1Y(EW9.A02(ew9));
                        return;
                    }
                }
                return;
            }
            if ((fragmentA09 instanceof F1Y) || (fragmentA09 instanceof C25693C4o) || (fragmentA09 instanceof C25692C4n) || (fragmentA09 instanceof C25691C4m)) {
                EW8 ew8 = (EW8) fragmentA09;
                MontageViewerFragment montageViewerFragment4 = ew8.A02;
                if (montageViewerFragment4 == null || !montageViewerFragment4.A1T()) {
                    AbstractC22359AkK.A1O(ew8);
                    return;
                } else {
                    ew8.A1e();
                    return;
                }
            }
            if (fragmentA09 instanceof EW7) {
                EW7 ew7 = (EW7) fragmentA09;
                if (ew7.A01 == null) {
                    ew7.A1Y();
                }
                MontageViewerFragment montageViewerFragment5 = ew7.A01;
                if (montageViewerFragment5 != null) {
                    if (montageViewerFragment5.A1T()) {
                        ew7.A1Y();
                    } else {
                        ew7.A1Z(EW7.A01(ew7));
                    }
                }
            }
        }
    }

    public static void A0V(MontageViewerFragment montageViewerFragment) {
        if (montageViewerFragment.A0M == null || montageViewerFragment.A0I == null) {
            return;
        }
        if (ECF.A05(montageViewerFragment) == montageViewerFragment.A0M.A04() - 1) {
            A0g(montageViewerFragment, false);
        }
        montageViewerFragment.A0M.A08.remove(ECF.A05(montageViewerFragment));
        montageViewerFragment.A0M.A08();
        FGB fgb = montageViewerFragment.A0I;
        if (fgb instanceof EH7) {
            EH7 eh7 = (EH7) fgb;
            eh7.A00 = true;
            new Handler().postDelayed(new HAQ(eh7), 500L);
        }
        montageViewerFragment.A0I.A06();
        A0T(montageViewerFragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0W(MontageViewerFragment montageViewerFragment) {
        boolean z;
        AbstractC39246IkN abstractC39246IkN = montageViewerFragment.A0O;
        if (!montageViewerFragment.A0V.A06()) {
            z = montageViewerFragment.A1e.isEmpty();
        }
        ((CustomViewPager) abstractC39246IkN).A02 = z;
    }

    public static void A0X(MontageViewerFragment montageViewerFragment, UserKey userKey) {
        Object objA01 = C28231Dh.A01(montageViewerFragment.requireContext(), 68269);
        SettableFuture settableFutureA04 = ((C112695Px) AbstractC272018e.A07(montageViewerFragment.requireContext(), 82912)).A04(ECF.A0K(montageViewerFragment), AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), userKey.f3830id), false);
        C1E6.A0C(montageViewerFragment.A1M, new EGA(16, objA01, userKey, montageViewerFragment), settableFutureA04);
    }

    public static void A0Y(final MontageViewerFragment montageViewerFragment, UserKey userKey) {
        final ViewOnClickListenerC34508Gag viewOnClickListenerC34508Gag = userKey != null ? new ViewOnClickListenerC34508Gag(montageViewerFragment, userKey, 33) : null;
        AbstractC93734aB.A0I(montageViewerFragment.A1h).postDelayed(new Runnable() { // from class: X.HCP
            public static final String __redex_internal_original_name = "MontageViewerFragment$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewById;
                MontageViewerFragment montageViewerFragment2 = montageViewerFragment;
                View.OnClickListener onClickListener = viewOnClickListenerC34508Gag;
                View view = montageViewerFragment2.mView;
                if (view == null || (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b169c)) == null) {
                    return;
                }
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(montageViewerFragment2.requireContext(), 66204);
                if (montageViewerFragment2.A0Q != null) {
                    boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(ECF.A0K(montageViewerFragment2), 0), 2378184642323946850L);
                    C93834aM c93834aM = montageViewerFragment2.A0Q;
                    String string = montageViewerFragment2.getString(2132033219);
                    if (zA1X) {
                        c93834aM.A00(onClickListener, view, viewFindViewById, migColorScheme, null, string, montageViewerFragment2.getString(2132033215), -1, 0, true);
                    } else {
                        c93834aM.A00(null, view, viewFindViewById, migColorScheme, null, string, null, -1, 0, true);
                    }
                }
            }
        }, 300L);
    }

    public static void A0Z(MontageViewerFragment montageViewerFragment, UserKey userKey) {
        if (montageViewerFragment.A0L != null) {
            if (!AbstractC30282EGl.A00(montageViewerFragment.requireArguments())) {
                A0g(montageViewerFragment, true);
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("mt", montageViewerFragment.A0k() ? "unseen" : "seen");
            ECJ.A0L(montageViewerFragment).A01(montageViewerFragment.A0E, mapA0w);
            montageViewerFragment.A0L.A03(ECF.A0K(montageViewerFragment), userKey, montageViewerFragment.A0e, mapA0w);
        }
    }

    public static void A0a(MontageViewerFragment montageViewerFragment, Integer num) throws Throwable {
        EGJ egjA0B;
        MontageBucket montageBucket;
        int i;
        int i2;
        MontageBucket montageBucket2;
        C30291EGv c30291EGv;
        C30294EGz c30294EGzA07;
        MontageBucket montageBucket3;
        C30294EGz c30294EGz;
        MontageBucket montageBucket4;
        MontageBucket montageBucket5;
        if (montageViewerFragment.A0I != null) {
            montageViewerFragment.A0E();
            EIZ eiz = montageViewerFragment.A0J;
            EIZ eiz2 = EIZ.A07;
            if (eiz == eiz2 && (c30294EGz = montageViewerFragment.A0E) != null && montageViewerFragment.A0M != null && (montageBucket4 = c30294EGz.A03) != null && montageBucket4.A00() > 0 && !montageViewerFragment.A0E.A03.A04()) {
                montageViewerFragment.A0M(montageViewerFragment.A0E.A03, num, "next_thread", ECF.A05(montageViewerFragment), montageViewerFragment.A0l(ECF.A05(montageViewerFragment)));
                C30291EGv c30291EGv2 = montageViewerFragment.A0M;
                long j = montageViewerFragment.A0E.A03.A01.A00;
                String strA00 = AbstractC1079454y.A00(num);
                C02M.A05("MontageViewerDataManager.incrementCurrentCardIndex", 1823739227);
                try {
                    C30294EGz c30294EGzA01 = C30291EGv.A01(c30291EGv2, j);
                    if (c30294EGzA01 == null || (montageBucket5 = c30294EGzA01.A03) == null || montageBucket5.A00() == 0 || montageBucket5.A04()) {
                        i2 = 1328611096;
                    } else {
                        C30291EGv.A03(montageBucket5.A01(montageBucket5.A00 + 1), EnumC30319EIa.A03, c30291EGv2, strA00, false, true);
                        i2 = 841014688;
                    }
                    C02M.A00(i2);
                    return;
                } catch (Throwable th) {
                    th = th;
                    i = -589253426;
                    C02M.A00(i);
                    throw th;
                }
            }
            if (montageViewerFragment.A0J != EIZ.A02) {
                if (AbstractC30282EGl.A01(montageViewerFragment)) {
                    Preconditions.checkNotNull(num);
                    if (montageViewerFragment.A0I != null) {
                        montageViewerFragment.A0E();
                        if (montageViewerFragment.A0J == eiz2) {
                            C30294EGz c30294EGz2 = montageViewerFragment.A0E;
                            if (c30294EGz2 == null || montageViewerFragment.A0M == null || (montageBucket = c30294EGz2.A03) == null || (montageBucket.A03 != null && montageBucket.A00 == 0)) {
                                if (ECF.A05(montageViewerFragment) != 0 || (egjA0B = A0B(montageViewerFragment)) == null || egjA0B.A0T == null) {
                                    return;
                                }
                                EGJ.A0l(egjA0B);
                                EGJ.A0n(egjA0B);
                                return;
                            }
                            montageViewerFragment.A0M(montageBucket, num, "first_thread", ECF.A05(montageViewerFragment), montageViewerFragment.A0l(ECF.A05(montageViewerFragment)));
                            C30291EGv c30291EGv3 = montageViewerFragment.A0M;
                            long j2 = montageViewerFragment.A0E.A03.A01.A00;
                            String strA002 = AbstractC1079454y.A00(num);
                            C02M.A05("MontageViewerDataManager.setCurrentCardIndex", 77775072);
                            try {
                                C30294EGz c30294EGzA012 = C30291EGv.A01(c30291EGv3, j2);
                                if (c30294EGzA012 == null || (montageBucket2 = c30294EGzA012.A03) == null || montageBucket2.A00() == 0 || 0 >= montageBucket2.A00()) {
                                    i2 = -1185271415;
                                } else {
                                    C30291EGv.A03(montageBucket2.A01(0), EnumC30319EIa.A04, c30291EGv3, strA002, false, true);
                                    i2 = -399048144;
                                }
                                C02M.A00(i2);
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                i = 718065547;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                        return;
                    }
                    return;
                }
                C30294EGz c30294EGz3 = montageViewerFragment.A0E;
                if (c30294EGz3 != null && (montageBucket3 = c30294EGz3.A03) != null && montageBucket3.A02 != null && montageViewerFragment.A06 != null && C18N.A1X(C1CO.A03(), 72343673219590268L)) {
                    UserKey userKey = montageViewerFragment.A0E.A03.A02;
                    if (C18N.A1X(AbstractC93734aB.A0o(montageViewerFragment.A06, 0), 72343673219655805L)) {
                        montageViewerFragment.mShowsDialog = false;
                        A0g(montageViewerFragment, false);
                        A0Z(montageViewerFragment, userKey);
                        return;
                    } else if (C18N.A1X(AbstractC93734aB.A0o(montageViewerFragment.A06, 0), 72343673219721342L)) {
                        A0X(montageViewerFragment, userKey);
                        return;
                    }
                }
                if (montageViewerFragment.A0V.A06()) {
                    A0O(montageViewerFragment);
                }
                int iA05 = ECF.A05(montageViewerFragment);
                if (montageViewerFragment.A0J == eiz2 && (c30291EGv = montageViewerFragment.A0M) != null && c30291EGv.A07(iA05 + 1) != null) {
                    int iA052 = ECF.A05(montageViewerFragment) + 1;
                    C30291EGv c30291EGv4 = montageViewerFragment.A0M;
                    MontageBucket montageBucket6 = null;
                    if (c30291EGv4 != null && (c30294EGzA07 = c30291EGv4.A07(iA052)) != null) {
                        montageBucket6 = c30294EGzA07.A03;
                    }
                    montageViewerFragment.A0M(montageBucket6, num, "next_bucket", iA052, montageViewerFragment.A0l(ECF.A05(montageViewerFragment)));
                    ECG.A1J(montageViewerFragment, num);
                    montageViewerFragment.A0O.A0S(iA052, true);
                    return;
                }
                ECG.A1J(montageViewerFragment, num);
            }
            montageViewerFragment.mShowsDialog = false;
            A0g(montageViewerFragment, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0b(MontageViewerFragment montageViewerFragment, Integer num, long j) {
        boolean z;
        MontageBucket montageBucket;
        Preconditions.checkNotNull(montageViewerFragment.A0M);
        C30294EGz c30294EGz = montageViewerFragment.A0E;
        if (c30294EGz == null || (montageBucket = c30294EGz.A03) == null) {
            z = false;
            if (montageViewerFragment.A01 == 0) {
                montageViewerFragment.A1e.remove(Long.valueOf(j));
                C30291EGv c30291EGv = montageViewerFragment.A0M;
                C273418w.A07(c30291EGv.A03).A01();
                int iA05 = c30291EGv.A05(j);
                if (iA05 != -1) {
                    List list = c30291EGv.A08;
                    list.remove(iA05);
                    C30292EGw c30292EGw = c30291EGv.A07;
                    int size = list.size();
                    while (iA05 < size) {
                        HashMap map = c30292EGw.A00;
                        Object obj = map.get(Integer.valueOf(iA05 + 1));
                        if (obj != null) {
                            map.put(Integer.valueOf(iA05), obj);
                        }
                        iA05++;
                    }
                    c30292EGw.A00.remove(Integer.valueOf(list.size()));
                }
                if (c30291EGv.A06.A02) {
                    c30291EGv.A08();
                }
                FGB fgb = montageViewerFragment.A0I;
                if (fgb != null) {
                    fgb.A06();
                }
                A0W(montageViewerFragment);
                return;
            }
        } else {
            z = true;
            if (!Objects.equal(Long.valueOf(j), Long.valueOf(montageBucket.A01.A00))) {
            }
        }
        montageViewerFragment.A1e.add(Long.valueOf(j));
        A0W(montageViewerFragment);
        if (z) {
            ECI.A0R(montageViewerFragment).A08(String.valueOf(j), AbstractC1079454y.A00(num));
            ECG.A1J(montageViewerFragment, num);
            montageViewerFragment.mShowsDialog = false;
            A0g(montageViewerFragment, false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0165 A[PHI: r3 r9 r11
      0x0165: PHI (r3v67 java.lang.String) = (r3v63 java.lang.String), (r3v68 java.lang.String) binds: [B:342:0x01e0, B:324:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x0165: PHI (r9v9 java.util.Map) = (r9v6 java.util.Map), (r9v10 java.util.Map) binds: [B:342:0x01e0, B:324:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x0165: PHI (r11v11 java.lang.String) = (r11v8 java.lang.String), (r11v12 java.lang.String) binds: [B:342:0x01e0, B:324:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0180 A[PHI: r1 r11
      0x0180: PHI (r1v53 java.util.HashMap) = (r1v55 java.util.HashMap), (r1v59 java.util.HashMap) binds: [B:328:0x017e, B:374:0x02bf] A[DONT_GENERATE, DONT_INLINE]
      0x0180: PHI (r11v4 java.lang.String) = (r11v5 java.lang.String), (r11v7 java.lang.String) binds: [B:328:0x017e, B:374:0x02bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x01e3 A[PHI: r3 r9 r11
      0x01e3: PHI (r3v65 java.lang.String) = (r3v63 java.lang.String), (r3v68 java.lang.String) binds: [B:342:0x01e0, B:324:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x01e3: PHI (r9v7 java.util.Map) = (r9v6 java.util.Map), (r9v10 java.util.Map) binds: [B:342:0x01e0, B:324:0x0163] A[DONT_GENERATE, DONT_INLINE]
      0x01e3: PHI (r11v9 java.lang.String) = (r11v8 java.lang.String), (r11v12 java.lang.String) binds: [B:342:0x01e0, B:324:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x02cc A[PHI: r1 r11
      0x02cc: PHI (r1v51 java.util.HashMap) = (r1v55 java.util.HashMap), (r1v59 java.util.HashMap) binds: [B:328:0x017e, B:374:0x02bf] A[DONT_GENERATE, DONT_INLINE]
      0x02cc: PHI (r11v2 java.lang.String) = (r11v5 java.lang.String), (r11v7 java.lang.String) binds: [B:328:0x017e, B:374:0x02bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0472  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0c(MontageViewerFragment montageViewerFragment, String str) {
        boolean z;
        C0M4 c0m4;
        String str2;
        Map map;
        int iA05;
        int iA04;
        boolean z2;
        HashMap mapA0w;
        String string;
        int iA042;
        User user;
        Note note;
        String string2;
        String str3;
        long jA0D = montageViewerFragment.A03 == 0 ? 0L : C18P.A0D(montageViewerFragment.A1B) - montageViewerFragment.A03;
        C0M4 c0m42 = montageViewerFragment.A1B;
        String strValueOf = String.valueOf(C18P.A0D(c0m42) - montageViewerFragment.A02);
        Bundle bundle = montageViewerFragment.mArguments;
        String string3 = (bundle == null || !bundle.containsKey("reshare_resharer_id")) ? null : bundle.getString("reshare_resharer_id");
        C30290EGu c30290EGu = (C30290EGu) montageViewerFragment.A1L.get();
        FbUserSession fbUserSession = montageViewerFragment.A06;
        if (fbUserSession != null) {
            C30294EGz c30294EGz = montageViewerFragment.A0E;
            EnumC143056mU enumC143056mU = montageViewerFragment.A0K;
            EIZ eiz = montageViewerFragment.A0J;
            C30291EGv c30291EGv = montageViewerFragment.A0M;
            EGJ egjA0B = A0B(montageViewerFragment);
            if (egjA0B == null || !A0m(egjA0B, montageViewerFragment)) {
                z = false;
                boolean z3 = montageViewerFragment.A0s;
                boolean zA0k = montageViewerFragment.A0k();
                C93814aK c93814aK = montageViewerFragment.A0w;
                c0m4 = montageViewerFragment.A0z;
                if (c0m4 != null) {
                    EIW eiw = (EIW) c0m4.get();
                    String str4 = montageViewerFragment.A0e;
                    c0m4 = montageViewerFragment.A0y;
                    if (c0m4 != null) {
                        int size = ((EKI) c0m4.get()).A02.size();
                        boolean zA01 = AbstractC30282EGl.A01(montageViewerFragment);
                        boolean zA1a = AbstractC22357AkI.A1a(enumC143056mU);
                        C24750yX.A0G(eiw, 14);
                        if (c30294EGz != null && eiz != null && eiz != EIZ.A02) {
                            String strA00 = eiw.A00();
                            MontageBucket montageBucket = c30294EGz.A03;
                            if (montageBucket == null) {
                                SingleMontageAd singleMontageAd = c30294EGz.A01;
                                if (singleMontageAd != null) {
                                    int i = (int) jA0D;
                                    C1C7.A02(null, fbUserSession, 163997);
                                    MontageAdsVideo montageAdsVideo = ((MontageAdsMediaInfo) C18N.A0p(singleMontageAd.A04)).A05;
                                    int iA00 = montageAdsVideo != null ? montageAdsVideo.A00 : C1Vd.A00(AbstractC33568Frm.A00, C1CO.A08(), 6000);
                                    GQH gqh = (GQH) C273418w.A0D(c30290EGu.A03);
                                    String str5 = singleMontageAd.A08;
                                    String string4 = enumC143056mU.toString();
                                    int i2 = singleMontageAd.A00;
                                    C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), C18M.A00(1802));
                                    if (c62112rgA0A.isSampled()) {
                                        ECF.A1N(c62112rgA0A, str5);
                                        c62112rgA0A.A69("full_duration_in_milliseconds", Integer.valueOf(iA00));
                                        c62112rgA0A.A69("play_duration_in_milliseconds", Integer.valueOf(i));
                                        AbstractC93734aB.A1M(c62112rgA0A, string4);
                                        c62112rgA0A.A7f("exit_action", str);
                                        c62112rgA0A.A7f("view_session_id", strA00);
                                        c62112rgA0A.A69("ad_position", Integer.valueOf(i2));
                                        c62112rgA0A.Beo();
                                    }
                                }
                                int i3 = c30294EGz.A00;
                                if (i3 == 4) {
                                    str2 = "entry_point";
                                    if (!c30290EGu.A00.containsKey("entry_point")) {
                                        C273418w.A06(c30290EGu.A01).DBI("MontageViewerLoggingController", "The entry point is expected to be specified before message-exit logging occurs");
                                    }
                                    map = c30290EGu.A00;
                                    string2 = EIZ.A04.toString();
                                    map.put("montage_thread_fbid", string2);
                                    if (c30291EGv != null) {
                                        int iA043 = c30291EGv.A04();
                                        map.put("queue_position", String.valueOf(iA043 - 1));
                                        ECG.A1T("queue_size", map, iA043);
                                    }
                                    map.put("exit_action", str);
                                    map.put("client_viewer_session_id", strA00);
                                    EK3.A01(c93814aK, strValueOf, map, jA0D);
                                    str3 = z3 ? "initial" : "repeat";
                                } else if (i3 == 10) {
                                    str2 = "entry_point";
                                    if (!c30290EGu.A00.containsKey("entry_point")) {
                                        C273418w.A06(c30290EGu.A01).DBI("MontageViewerLoggingController", "The entry point is expected to be specified before message-exit logging occurs");
                                    }
                                    map = c30290EGu.A00;
                                    string2 = EIZ.A05.toString();
                                    map.put("montage_thread_fbid", string2);
                                    if (c30291EGv != null) {
                                        int iA044 = c30291EGv.A04();
                                        map.put("queue_position", String.valueOf(iA044 - 1));
                                        ECG.A1T("queue_size", map, iA044);
                                    }
                                    map.put("exit_action", str);
                                    map.put("client_viewer_session_id", strA00);
                                    EK3.A01(c93814aK, strValueOf, map, jA0D);
                                    if (z3) {
                                    }
                                } else if (i3 == 7) {
                                    str2 = "entry_point";
                                    if (!c30290EGu.A00.containsKey("entry_point")) {
                                        C273418w.A06(c30290EGu.A01).DBI("MontageViewerLoggingController", "The entry point is expected to be specified before message-exit logging occurs");
                                    }
                                    MontageNoteBucketPreview montageNoteBucketPreview = c30294EGz.A04;
                                    Map map2 = c30290EGu.A00;
                                    String string5 = EIZ.A06.toString();
                                    map2.put(TraceFieldType.ContentType, string5);
                                    map2.put("montage_thread_fbid", "");
                                    String str6 = null;
                                    map2.put("note_id", String.valueOf((montageNoteBucketPreview == null || (note = montageNoteBucketPreview.A00) == null) ? null : Long.valueOf(note.A05)));
                                    if (montageNoteBucketPreview != null && (user = montageNoteBucketPreview.A01) != null) {
                                        str6 = user.A17;
                                    }
                                    map2.put("owner_id", String.valueOf(str6));
                                    if (c30291EGv != null) {
                                        iA042 = c30291EGv.A04();
                                        map2.put("queue_position", String.valueOf(iA042 - 1));
                                        ECG.A1T("queue_size", map2, iA042);
                                    } else {
                                        iA042 = -1;
                                    }
                                    if (ECH.A1a(C0RG.A0u, str) || ECH.A1a(C0RG.A04, str) || (c30291EGv != null && C30290EGu.A07.A02(c30291EGv, str, c30291EGv.A06(c30294EGz), iA042, 0, 1))) {
                                        map2.put("client_viewer_session_length", String.valueOf(eiw.A01));
                                        map2.put("client_viewer_session_depth", String.valueOf(eiw.A00));
                                    }
                                    map2.put("exit_action", str);
                                    map2.put("client_viewer_session_id", strA00);
                                    EK3.A01(c93814aK, strValueOf, map2, jA0D);
                                    map2.put("read_type", z3 ? "initial" : "repeat");
                                    map2.put("story_type", string5);
                                    C1079354x.A00(c30290EGu.A06, "montage_msg_exit", map2);
                                    mapA0w = AnonymousClass001.A0w();
                                    c30290EGu.A00 = mapA0w;
                                    string = zA01 ? "highlights_tab_immersive_card" : enumC143056mU.toString();
                                }
                                map.put("read_type", str3);
                                map.put("story_type", string2);
                                C1079354x.A00(c30290EGu.A06, "montage_msg_exit", map);
                                mapA0w = AnonymousClass001.A0w();
                                c30290EGu.A00 = mapA0w;
                                if (!zA01) {
                                }
                            } else {
                                str2 = "entry_point";
                                if (!c30290EGu.A00.containsKey("entry_point")) {
                                    C273418w.A06(c30290EGu.A01).DBI("MontageViewerLoggingController", "The entry point is expected to be specified before message-exit logging occurs");
                                }
                                map = c30290EGu.A00;
                                if (c30291EGv != null) {
                                    iA05 = c30291EGv.A05(montageBucket.A01.A00);
                                    iA04 = c30291EGv.A04();
                                } else {
                                    iA05 = -1;
                                    iA04 = -1;
                                }
                                MontageBucketKey montageBucketKey = montageBucket.A01;
                                map.put("montage_thread_fbid", montageBucketKey.toString());
                                ECG.A1T("queue_position", map, iA05);
                                ECG.A1T("queue_size", map, iA04);
                                map.put("exit_action", str);
                                map.put("client_viewer_session_id", strA00);
                                EK3 ek3 = C30290EGu.A07;
                                map.put("is_landscape_mode", EK3.A00(c93814aK));
                                map.put("view_duration", String.valueOf(jA0D));
                                map.put("expose_duration", strValueOf);
                                ECG.A1T("pending_mark_read_count", map, size);
                                if (!map.containsKey("load_duration")) {
                                    if (montageBucket.A06 == zA1a) {
                                        strValueOf = "thread_load_fail";
                                    } else if (z) {
                                        strValueOf = "message_load_fail";
                                    }
                                    map.put("load_duration", strValueOf);
                                }
                                if (str4 != null) {
                                    map.put(TraceFieldType.RequestID, str4);
                                }
                                boolean zA1N = AnonymousClass001.A1N(((C868442g) C273418w.A0D(c30290EGu.A04)).A01(fbUserSession, montageBucketKey.A00) ? 1 : 0);
                                map.put("is_mine", String.valueOf(zA1N));
                                int i4 = montageBucket.A00;
                                MontageCard montageCardA02 = montageBucket.A02(i4);
                                if (montageCardA02 != null) {
                                    MontageUser montageUser = montageCardA02.A08;
                                    if (montageUser != null) {
                                        map.put("owner_id", montageUser.A01.f3830id);
                                    }
                                    String str7 = montageCardA02.A0G;
                                    map.put(TraceFieldType.MsgId, str7);
                                    EnumC54922cc enumC54922cc = montageCardA02.A07;
                                    map.put(TraceFieldType.ContentType, enumC54922cc.name());
                                    map.put("message_duration", String.valueOf(montageCardA02.A04));
                                    int iA002 = montageBucket.A00();
                                    ECG.A1T("montage_position", map, i4);
                                    ECG.A1T("montage_size", map, iA002);
                                    if (ECH.A1a(C0RG.A0u, str) || ECH.A1a(C0RG.A04, str) || (c30291EGv != null && ek3.A02(c30291EGv, str, c30291EGv.A06(c30294EGz), iA04, i4, iA002))) {
                                        map.put("client_viewer_session_length", String.valueOf(eiw.A01));
                                        map.put("client_viewer_session_depth", String.valueOf(eiw.A00));
                                    }
                                    if (!eiw.A03) {
                                        map.put("is_first_in_session", "true");
                                        eiw.A03 = zA1a;
                                    }
                                    if (c30291EGv != null && ek3.A02(c30291EGv, str, c30291EGv.A06(c30294EGz), iA04, i4, iA002)) {
                                        map.put("is_last_in_session", "true");
                                    }
                                    map.put("read_type", z3 ? "initial" : "repeat");
                                    ImmutableList immutableList = montageBucket.A03;
                                    if (immutableList == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    C4GG c4ggA0e = C18N.A0e(immutableList);
                                    int i5 = 0;
                                    while (c4ggA0e.hasNext()) {
                                        MontageCard montageCard = (MontageCard) c4ggA0e.next();
                                        if (!z3 || montageCard == null) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                            if (!Objects.equal(montageCard.A0G, str7)) {
                                            }
                                        }
                                        if (montageCard.A0R || z2) {
                                            i5++;
                                        }
                                    }
                                    int iA003 = montageBucket.A00() - i5;
                                    ECG.A1T("num_unseen_msgs", map, i5);
                                    ECG.A1T("num_seen_msgs", map, iA003);
                                    if (zA1N) {
                                        map.put("seen_state_total", String.valueOf(montageCardA02.A0D.size()));
                                    }
                                    if (string3 != null) {
                                        map.put("reshare_sharer_id", string3);
                                        map.put("sender_id", string3);
                                    }
                                    map.put("mt", zA0k ? "unseen" : "seen");
                                    c30290EGu.A01(c30294EGz, map);
                                    String str8 = montageCardA02.A0J;
                                    if (str8 != null) {
                                        map.put("story_type", str8);
                                        if (EIF.A00(str8)) {
                                            C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c30290EGu.A02), "ls_montage_msg_exit");
                                            C30598ETz c30598ETz = new C30598ETz();
                                            Double dValueOf = Double.valueOf(-1.0d);
                                            c30598ETz.A04("final_score", dValueOf);
                                            c30598ETz.A04("raw_score", dValueOf);
                                            c30598ETz.A07("raw_score_index", "");
                                            String strA0c = AnonymousClass001.A0c(TraceFieldType.RequestID, map);
                                            if (strA0c == null) {
                                                strA0c = "";
                                            }
                                            c30598ETz.A07(TraceFieldType.RequestID, strA0c);
                                            ERG erg = new ERG();
                                            String strA0c2 = AnonymousClass001.A0c("client_viewer_session_id", map);
                                            if (strA0c2 == null) {
                                                strA0c2 = "";
                                            }
                                            erg.A07("client_viewer_session_id", strA0c2);
                                            int iOrdinal = enumC54922cc.ordinal();
                                            int i6 = 1;
                                            if (iOrdinal != 2) {
                                                i6 = 3;
                                                if (iOrdinal != 3) {
                                                    i6 = 0;
                                                }
                                            }
                                            AbstractC165607oQ.A1I(erg, TraceFieldType.ContentType, i6);
                                            erg.A06("current_position", Long.valueOf(ECI.A06(AnonymousClass001.A0c("montage_position", map))));
                                            erg.A03("is_first_in_session", Boolean.valueOf(C24750yX.areEqual(map.get("is_first_in_session"), "true")));
                                            erg.A03("is_last_in_session", Boolean.valueOf(C24750yX.areEqual(map.get("is_last_in_session"), "true")));
                                            erg.A03("is_mine", Boolean.valueOf(C24750yX.areEqual(map.get("is_mine"), "true")));
                                            String strA0c3 = AnonymousClass001.A0c("load_duration", map);
                                            erg.A04("load_duration", Double.valueOf(strA0c3 != null ? Double.parseDouble(strA0c3) : -1.0d));
                                            String strA0c4 = AnonymousClass001.A0c("message_duration", map);
                                            erg.A04("message_duration", Double.valueOf(strA0c4 != null ? Double.parseDouble(strA0c4) : -1.0d));
                                            AbstractC165607oQ.A1I(erg, "message_source", 4);
                                            String strA0c5 = AnonymousClass001.A0c("montage_thread_fbid", map);
                                            if (strA0c5 == null) {
                                                strA0c5 = "";
                                            }
                                            erg.A07("montage_thread_fbid", strA0c5);
                                            ECG.A1E(erg, "num_seen_msgs", ECI.A06(AnonymousClass001.A0c("num_seen_msgs", map)));
                                            ECG.A1E(erg, "num_unseen_msgs", ECI.A06(AnonymousClass001.A0c("num_unseen_msgs", map)));
                                            String strA0c6 = AnonymousClass001.A0c("montage_thread_fbid", map);
                                            if (strA0c6 == null) {
                                                strA0c6 = "";
                                            }
                                            erg.A07("bucket_id", strA0c6);
                                            erg.A04("pause_duration", Double.valueOf(0.0d));
                                            erg.A05("queue_type", 0);
                                            erg.A06("seen_state_total", 0L);
                                            erg.A06("timestamp", Long.valueOf(montageCardA02.A05));
                                            erg.A06("total_queue", Long.valueOf(ECI.A06(AnonymousClass001.A0c("queue_size", map))));
                                            erg.A05("montage_type", 0);
                                            AbstractC165607oQ.A1I(erg, "story_type", 5);
                                            String strA0c7 = AnonymousClass001.A0c("view_duration", map);
                                            erg.A04("view_duration", Double.valueOf(strA0c7 != null ? Double.parseDouble(strA0c7) : -1.0d));
                                            erg.A02(c30598ETz, "rank_info");
                                            String strA0c8 = AnonymousClass001.A0c("exit_action", map);
                                            int i7 = 3;
                                            if (strA0c8 != null) {
                                                switch (strA0c8.hashCode()) {
                                                    case -1931410584:
                                                        if (strA0c8.equals("SWIPE_BACKWARD")) {
                                                            i7 = 13;
                                                            break;
                                                        }
                                                        break;
                                                    case -1374417449:
                                                        if (strA0c8.equals("SCREEN_EDGE_SWIPE_BACKWARD")) {
                                                            i7 = 10;
                                                            break;
                                                        }
                                                        break;
                                                    case -1234748886:
                                                        if (strA0c8.equals("EDGE_SWIPE_BACKWARD")) {
                                                            i7 = 5;
                                                            break;
                                                        }
                                                        break;
                                                    case -161774901:
                                                        if (strA0c8.equals("BACK_PRESS")) {
                                                            i7 = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case 82819:
                                                        if (strA0c8.equals("TAP")) {
                                                            i7 = 17;
                                                            break;
                                                        }
                                                        break;
                                                    case 2378265:
                                                        if (strA0c8.equals("MUTE")) {
                                                            i7 = 9;
                                                            break;
                                                        }
                                                        break;
                                                    case 182045102:
                                                        if (strA0c8.equals("AUTO_EXIT")) {
                                                            i7 = 0;
                                                            break;
                                                        }
                                                        break;
                                                    case 182361028:
                                                        if (strA0c8.equals("AUTO_PLAY")) {
                                                            i7 = 1;
                                                            break;
                                                        }
                                                        break;
                                                    case 888524384:
                                                        if (strA0c8.equals("MISSING_CONTENT")) {
                                                            i7 = 8;
                                                            break;
                                                        }
                                                        break;
                                                    case 961736359:
                                                        if (strA0c8.equals("SWIPE_DOWN")) {
                                                            i7 = 14;
                                                            break;
                                                        }
                                                        break;
                                                    case 969422408:
                                                        if (strA0c8.equals("SKIP_ON_ERROR")) {
                                                            i7 = 12;
                                                            break;
                                                        }
                                                        break;
                                                    case 1078785419:
                                                        if (strA0c8.equals("USER_TILE_CLICK")) {
                                                            i7 = 21;
                                                            break;
                                                        }
                                                        break;
                                                    case 1131762304:
                                                        if (strA0c8.equals("SWIPE_FORWARD")) {
                                                            i7 = 15;
                                                            break;
                                                        }
                                                        break;
                                                    case 1703919153:
                                                        if (strA0c8.equals("SCREEN_EDGE_SWIPE_FORWARD")) {
                                                            i7 = 11;
                                                            break;
                                                        }
                                                        break;
                                                    case 1758876489:
                                                        if (strA0c8.equals("TAP_PROFILE_IMAGE")) {
                                                            i7 = 18;
                                                            break;
                                                        }
                                                        break;
                                                    case 2012838315:
                                                        if (strA0c8.equals("DELETE")) {
                                                            i7 = 4;
                                                            break;
                                                        }
                                                        break;
                                                    case 2050104058:
                                                        if (strA0c8.equals("HIDE_MONTAGE")) {
                                                            i7 = 7;
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                            AbstractC165607oQ.A1I(erg, "exit_action", i7);
                                            AbstractC165607oQ.A1I(erg, "read_entry_point", 12);
                                            String strA0c9 = AnonymousClass001.A0c(TraceFieldType.RequestID, map);
                                            erg.A07(TraceFieldType.RequestID, strA0c9 != null ? strA0c9 : "");
                                            erg.A06(AbstractC56223RyW.A00(203), -1L);
                                            erg.A06("reply_count", -1L);
                                            AbstractC165607oQ.A1I(erg, "story_source", zA1a ? 1 : 0);
                                            erg.A07("sender_fbtype", "28790");
                                            EU3 eu3 = new EU3();
                                            eu3.A06("id", Long.valueOf(ECI.A06(AnonymousClass001.A0c("owner_id", map))));
                                            ERF erf = new ERF();
                                            erf.A07("id", str7);
                                            String strA0c10 = AnonymousClass001.A0c("sender_id", map);
                                            ECG.A1E(erf, "sender_id", strA0c10 != null ? Long.parseLong(strA0c10) : -1L);
                                            if (c62112rgA0A2.isSampled()) {
                                                c62112rgA0A2.A7h(erg, "story");
                                                c62112rgA0A2.A7h(erf, "msg");
                                                c62112rgA0A2.A7h(eu3, "owner");
                                                c62112rgA0A2.Beo();
                                            }
                                        }
                                    }
                                }
                                C1079354x.A00(c30290EGu.A06, "montage_msg_exit", map);
                                mapA0w = AnonymousClass001.A0w();
                                c30290EGu.A00 = mapA0w;
                                if (!zA01) {
                                }
                            }
                            mapA0w.put(str2, string);
                        }
                        montageViewerFragment.A02 = C18P.A0D(c0m42);
                        montageViewerFragment.A03 = 0L;
                        montageViewerFragment.A0s = false;
                        return;
                    }
                }
                Preconditions.checkNotNull(c0m4);
            } else {
                z = true;
                if (!egjA0B.A0t) {
                }
                boolean z32 = montageViewerFragment.A0s;
                boolean zA0k2 = montageViewerFragment.A0k();
                C93814aK c93814aK2 = montageViewerFragment.A0w;
                c0m4 = montageViewerFragment.A0z;
                if (c0m4 != null) {
                }
                Preconditions.checkNotNull(c0m4);
            }
        } else {
            Preconditions.checkNotNull(fbUserSession);
        }
        throw C0RU.createAndThrow();
    }

    public static void A0d(MontageViewerFragment montageViewerFragment, String str) throws NumberFormatException {
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                ((C140926iV) montageViewerFragment.A1H.get()).A0M(montageViewerFragment.getContext(), uriA04, ECF.A0K(montageViewerFragment), "MontageViewerFragment.navigateToLink");
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }

    public static void A0e(MontageViewerFragment montageViewerFragment, String str) {
        C43961wV c43961wV;
        Fragment fragmentA09 = A09(montageViewerFragment);
        if (fragmentA09 instanceof C25691C4m) {
            C24750yX.A0G(str, 0);
            c43961wV = ((C25691C4m) fragmentA09).A0B;
            if (c43961wV == null) {
                C24750yX.A0O("reactionsComposerViewStubHolder");
                throw C0RU.createAndThrow();
            }
        } else {
            EGJ egjA0B = A0B(montageViewerFragment);
            if (egjA0B == null) {
                return;
            } else {
                c43961wV = egjA0B.A0p;
            }
        }
        ((MontageViewerReactionsComposerView) c43961wV.A01()).A0V(str);
    }

    public static void A0f(final MontageViewerFragment montageViewerFragment, final String str, final String str2) {
        C30294EGz c30294EGz;
        MontageBucket montageBucket;
        UserKey userKey;
        Preconditions.checkState(C18O.A1W(montageViewerFragment.A0J, EIZ.A07));
        final EGJ egjA0B = A0B(montageViewerFragment);
        if (egjA0B == null || (c30294EGz = montageViewerFragment.A0E) == null || (montageBucket = c30294EGz.A03) == null || montageBucket.A02 == null) {
            return;
        }
        MontageCard montageCardA0r = ECF.A0r(montageBucket);
        final Capabilities capabilities = (montageCardA0r == null || !EIF.A00(montageCardA0r.A0J)) ? AbstractC33634Fst.A04 : AbstractC33634Fst.A03;
        final Context contextRequireContext = montageViewerFragment.requireContext();
        MontageBucket montageBucket2 = montageViewerFragment.A0E.A03;
        HN5 hn5 = new HN5() { // from class: X.Gmh
            @Override // p000X.HN5
            public final void CQk(FV1 fv1) {
                MontageBucket montageBucket3;
                MontageViewerFragment montageViewerFragment2 = montageViewerFragment;
                Capabilities capabilities2 = capabilities;
                String str3 = str;
                String str4 = str2;
                Context context = contextRequireContext;
                EGJ egj = egjA0B;
                ThreadKey threadKey = fv1.A00;
                if (threadKey != null) {
                    if (threadKey.A15() && capabilities2 != AbstractC33634Fst.A03) {
                        capabilities2 = AbstractC33634Fst.A02;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    C30294EGz c30294EGz2 = montageViewerFragment2.A0E;
                    if (c30294EGz2 != null && (montageBucket3 = c30294EGz2.A03) != null) {
                        LithoView lithoView = (LithoView) montageViewerFragment2.A0V.A01();
                        C41681s6 c41681s6 = lithoView.A0A;
                        if (montageViewerFragment2.A0X == null) {
                            montageViewerFragment2.A0X = new C137236bs(c41681s6.A0C);
                            C27458CvS c27458CvS = (C27458CvS) montageViewerFragment2.A1D.get();
                            C137236bs c137236bs = montageViewerFragment2.A0X;
                            FbUserSession fbUserSessionA0K = ECF.A0K(montageViewerFragment2);
                            FrameLayout frameLayout = (FrameLayout) montageViewerFragment2.A0W.A01();
                            C866641o c866641o = (C866641o) montageViewerFragment2.A1P.get();
                            EnumC143056mU enumC143056mU = montageViewerFragment2.A0K;
                            C147906v1 c147906v1 = new C147906v1();
                            c147906v1.A0O = true;
                            c147906v1.A0L = true;
                            c147906v1.A00 = threadKey;
                            MediaPickerEnvironment mediaPickerEnvironment = new MediaPickerEnvironment(c147906v1);
                            Uri uriA08 = MontageViewerFragment.A08(montageBucket3);
                            MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                            C6HV c6hvA0K = ECJ.A0K(threadKey, builder, montageViewerFragment2);
                            MontageCard montageCardA0r2 = ECF.A0r(montageBucket3);
                            builder.A0P = montageCardA0r2 == null ? null : montageCardA0r2.A0G;
                            builder.A0W = EnumC40731qI.A03 == montageViewerFragment2.A0Y;
                            builder.A02 = mediaPickerEnvironment;
                            builder.A0E = c6hvA0K;
                            if (uriA08 == null) {
                                uriA08 = Uri.EMPTY;
                            }
                            builder.A00 = uriA08;
                            c27458CvS.A00(frameLayout, montageViewerFragment2, fbUserSessionA0K, c41681s6, lithoView, montageViewerFragment2.A1U, c866641o, threadKey, builder.A00(), new C35199Gmk(context, montageViewerFragment2), montageViewerFragment2.A1b, enumC143056mU, capabilities2, c137236bs, str3);
                        }
                        montageViewerFragment2.A0g = str4;
                        montageViewerFragment2.A0V.A04();
                        montageViewerFragment2.A0S.A04();
                        AbstractC167517se.A02(montageViewerFragment2.A0X, C7VS.A00(str3));
                    }
                    egj.A1g(true);
                    MontageViewerFragment.A0W(montageViewerFragment2);
                }
            }
        };
        String str3 = null;
        if (montageBucket2 == null) {
            userKey = null;
        } else {
            userKey = montageBucket2.A02;
            str3 = montageBucket2.A05;
        }
        A0K(contextRequireContext, hn5, montageViewerFragment, userKey, str3);
    }

    public static void A0g(MontageViewerFragment montageViewerFragment, boolean z) {
        montageViewerFragment.A0F();
        ((EIY) ECG.A0t(montageViewerFragment.A10)).A01();
        C124005sf c124005sf = (C124005sf) montageViewerFragment.A1l.get();
        FbUserSession fbUserSessionA0K = ECF.A0K(montageViewerFragment);
        C24750yX.A0G(fbUserSessionA0K, 0);
        c124005sf.A05 = false;
        C124005sf.A04(fbUserSessionA0K, c124005sf);
        C115635cD c115635cD = ((FbVpsController) montageViewerFragment.A1g.get()).A0Y;
        if (c115635cD != null) {
            c115635cD.A0G();
        }
        if (montageViewerFragment.mFragmentManager != null) {
            super.A10();
        }
        montageViewerFragment.A0i(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0h(MontageViewerFragment montageViewerFragment, boolean z) {
        boolean z2;
        boolean z3;
        C30294EGz c30294EGzA07;
        MontageBucket montageBucket;
        int i;
        MontageBucket montageBucket2;
        if (montageViewerFragment.A01 == 0) {
            C0M4 c0m4 = montageViewerFragment.A07;
            if (c0m4 != null) {
                C145146q2 c145146q2 = (C145146q2) c0m4.get();
                c145146q2.A02 = false;
                c145146q2.A00 = null;
                c145146q2.A01 = null;
            }
            if (montageViewerFragment.A0V.A06()) {
                A0O(montageViewerFragment);
                return;
            }
            C30294EGz c30294EGz = montageViewerFragment.A0E;
            if (c30294EGz != null) {
                z2 = c30294EGz.A00 == 8;
            }
            if (z) {
                Integer num = C0RG.A0C;
                Preconditions.checkNotNull(num);
                if (montageViewerFragment.A0I != null) {
                    montageViewerFragment.A0E();
                    EIZ eiz = montageViewerFragment.A0J;
                    if (eiz == EIZ.A07) {
                        C30294EGz c30294EGz2 = montageViewerFragment.A0E;
                        if (c30294EGz2 != null && montageViewerFragment.A0M != null && (montageBucket = c30294EGz2.A03) != null && (montageBucket.A03 == null || montageBucket.A00 != 0)) {
                            montageViewerFragment.A0M(montageBucket, num, "prev_thread", ECF.A05(montageViewerFragment), montageViewerFragment.A0l(ECF.A05(montageViewerFragment)));
                            C30291EGv c30291EGv = montageViewerFragment.A0M;
                            long j = montageViewerFragment.A0E.A03.A01.A00;
                            String strA00 = AbstractC1079454y.A00(num);
                            C02M.A05("MontageViewerDataManager.decrementCurrentCardIndex", -1896740043);
                            try {
                                C30294EGz c30294EGzA01 = C30291EGv.A01(c30291EGv, j);
                                if (c30294EGzA01 == null || (montageBucket2 = c30294EGzA01.A03) == null || montageBucket2.A00() == 0 || (montageBucket2.A03 != null && montageBucket2.A00 == 0)) {
                                    i = -1529238175;
                                } else {
                                    C30291EGv.A03(montageBucket2.A01(montageBucket2.A00 - 1), EnumC30319EIa.A04, c30291EGv, strA00, false, true);
                                    i = 91524960;
                                }
                                C02M.A00(i);
                            } catch (Throwable th) {
                                C02M.A00(139913323);
                                throw th;
                            }
                        } else if (ECF.A05(montageViewerFragment) == 0) {
                            EGJ egjA0B = A0B(montageViewerFragment);
                            if (egjA0B != null && egjA0B.A0T != null) {
                                EGJ.A0l(egjA0B);
                                EGJ.A0n(egjA0B);
                            }
                        } else {
                            if (montageViewerFragment.A0V.A06()) {
                                A0O(montageViewerFragment);
                            }
                            int iA05 = ECF.A05(montageViewerFragment);
                            if (iA05 > 0) {
                                C30291EGv c30291EGv2 = montageViewerFragment.A0M;
                                MontageBucket montageBucket3 = null;
                                if (c30291EGv2 != null && (c30294EGzA07 = c30291EGv2.A07(iA05 - 1)) != null) {
                                    montageBucket3 = c30294EGzA07.A03;
                                }
                                montageViewerFragment.A0M(montageBucket3, num, "prev_bucket", ECF.A05(montageViewerFragment) - 1, montageViewerFragment.A0l(ECF.A05(montageViewerFragment)));
                                ECG.A1J(montageViewerFragment, num);
                                AbstractC39246IkN abstractC39246IkN = montageViewerFragment.A0O;
                                abstractC39246IkN.A0S(abstractC39246IkN.A0I() - 1, true);
                            }
                        }
                    } else if (eiz == EIZ.A02) {
                    }
                }
                if (!z2) {
                    return;
                } else {
                    z3 = true;
                }
            } else {
                A0a(montageViewerFragment, C0RG.A01);
                if (!z2) {
                    return;
                } else {
                    z3 = false;
                }
            }
            montageViewerFragment.A0j(z3);
        }
    }

    private void A0i(boolean z) {
        MontageBucket montageBucket;
        if (this.A0L == null || this.A20.compareAndSet(false, true)) {
            return;
        }
        AbstractC30342EIz abstractC30342EIz = this.A0L;
        C30294EGz c30294EGz = this.A0E;
        if (c30294EGz != null && (montageBucket = c30294EGz.A03) != null) {
            montageBucket.A02(montageBucket.A00);
        }
        if (abstractC30342EIz instanceof F1S) {
            F1S f1s = (F1S) abstractC30342EIz;
            if (z) {
                return;
            }
            J5C j5c = (J5C) C273418w.A0D(f1s.A05);
            C24750yX.A0G(f1s.A03, 0);
            C868642i c868642i = (C868642i) C273418w.A0D(j5c.A03);
            long jA00 = C273418w.A00(j5c.A01);
            C48c c48cEdit = C868642i.A00(c868642i).edit();
            c48cEdit.CkB(C57782iL.A0O, jA00);
            c48cEdit.commit();
            return;
        }
        if (!(abstractC30342EIz instanceof F1U)) {
            if (abstractC30342EIz instanceof F1V) {
                F1V f1v = (F1V) abstractC30342EIz;
                if (1 - f1v.f1730$t == 0) {
                    ((HNP) f1v.A01).DJO((C23976BVw) f1v.A00);
                    return;
                }
                return;
            }
            return;
        }
        F1U f1u = (F1U) abstractC30342EIz;
        switch (f1u.f1729$t) {
            case 3:
                AbstractC22352AkD.A1R(f1u.A00);
                break;
            case 4:
                C30229EEa c30229EEa = (C30229EEa) f1u.A00;
                C30229EEa.A0I(c30229EEa);
                C5TV c5tv = c30229EEa.A0A;
                if (c5tv != null && c5tv.A0Q()) {
                    c5tv.A06 = false;
                    ((EFF) c5tv.A0F.get()).A01();
                    c5tv.A02();
                    break;
                }
                break;
        }
    }

    private void A0j(boolean z) {
        C21D c21d = (C21D) C1C7.A04(ECF.A0K(this), 82500);
        C22833AsR c22833AsR = (C22833AsR) this.A1q.get();
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A0V;
        EnumC131656Hr enumC131656HrA00 = this.A0K.A00();
        C2KS c2ks = C2KS.A0t;
        String str = c21d.A02;
        C2KO c2ko = C2KO.A0x;
        EnumC81693qi enumC81693qi = z ? EnumC81693qi.A0K : EnumC81693qi.A1K;
        int iA05 = ECF.A05(this);
        int i = iA05 - 1;
        if (z) {
            i = iA05 + 1;
        }
        c22833AsR.A06(enumC81693qi, enumC131656HrA00, c2kn, c2ko, c2ks, c2kl, C18N.A0l(i), null, null, AbstractC22351AkC.A00(115), str);
    }

    private boolean A0k() {
        MontageBucket montageBucket;
        MontageCard montageCardA0r;
        if (!this.A0s) {
            C30294EGz c30294EGz = this.A0E;
            if (c30294EGz == null || (montageBucket = c30294EGz.A03) == null || (montageCardA0r = ECF.A0r(montageBucket)) == null) {
                return false;
            }
            if (!this.A1d.contains(montageCardA0r.A0G)) {
                return montageCardA0r.A0R;
            }
        }
        return true;
    }

    private boolean A0l(int i) {
        FGB fgb = this.A0I;
        if (fgb == null) {
            return false;
        }
        Fragment fragment = (Fragment) AbstractC07690Bw.A00(((EH8) fgb).A00, i);
        if (!(fragment instanceof EGJ)) {
            return false;
        }
        EGJ egj = (EGJ) fragment;
        return (egj.A0s || egj.A0t) ? false : true;
    }

    public static boolean A0m(Fragment fragment, MontageViewerFragment montageViewerFragment) {
        return fragment.isVisible() && fragment == A09(montageViewerFragment);
    }

    public static boolean A0n(MontageViewerFragment montageViewerFragment) {
        C0M4 c0m4 = montageViewerFragment.A1G;
        if (AbstractC272018e.A0G(c0m4) && C18N.A0Q(c0m4).BGI(GI1.A0C, "").equals(AbstractC33181FlI.A00())) {
            if (C18N.A0Q(c0m4).Atr(GI1.A08, 0) >= (montageViewerFragment.A06 != null ? C18N.A08(C1CO.A03(), 72624615620413091L) : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        int i;
        FbUserSession fbUserSession = this.A06;
        if (fbUserSession != null) {
            if (C2Pl.A01(fbUserSession)) {
                i = C01942._name_removed__res_0x7f1f04fb;
                if (Build.VERSION.SDK_INT <= 34 && C18N.A1X(C1CO.A05(ECF.A0K(this)), 72340842838562789L)) {
                    i = C01942._name_removed__res_0x7f1f04fc;
                }
            } else {
                i = C01942._name_removed__res_0x7f1f04fa;
                if (Build.VERSION.SDK_INT <= 34) {
                    fbUserSession = this.A06;
                    if (fbUserSession != null) {
                        if (C18N.A1X(C1CO.A03(), 72340842838562789L)) {
                            i = C01942._name_removed__res_0x7f1f04fd;
                        }
                    }
                }
            }
            A0q(2, i);
            Dialog dialogA0y = super.A0y(bundle);
            dialogA0y.setCanceledOnTouchOutside(false);
            dialogA0y.setOnKeyListener(new EK2(this, 1));
            return dialogA0y;
        }
        Preconditions.checkNotNull(fbUserSession);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z
    public void A0z() {
        A0g(this, false);
    }

    @Override // p000X.C09Z
    public void A10() {
        A0g(this, false);
    }

    public void A1R(long j) {
        EH2 eh2 = this.A0N;
        if (eh2 != null) {
            FbUserSession fbUserSessionA0K = ECF.A0K(this);
            C24750yX.A0G(fbUserSessionA0K, 0);
            if (j > 0) {
                if (((C868442g) C273418w.A0D(eh2.A0A)).A01(fbUserSessionA0K, j)) {
                    eh2.A06(fbUserSessionA0K, true);
                    return;
                }
                C35191Gmc c35191Gmc = (C35191Gmc) ((HRO) AbstractC29061Hl.A04(eh2.A05, fbUserSessionA0K, 98557));
                SettableFuture settableFutureA0f = C18N.A0f();
                C56392fW c56392fW = (C56392fW) c35191Gmc.A03.get();
                GmQ gmQ = new GmQ(c35191Gmc, settableFutureA0f, 0);
                Executor executorA0E = C273418w.A0E(c35191Gmc.A04);
                C24750yX.A0G(executorA0E, 2);
                c56392fW.A04(gmQ, AbstractC93734aB.A0y(Long.valueOf(j)), executorA0E);
                EH2.A04(fbUserSessionA0K, eh2, settableFutureA0f, String.valueOf(j));
            }
        }
    }

    public void A1S(String str) {
        MontageBucket montageBucket;
        C30294EGz c30294EGz = this.A0E;
        if (c30294EGz == null || (montageBucket = c30294EGz.A03) == null || ECF.A0r(montageBucket) == null) {
            return;
        }
        int i = montageBucket.A00;
        if (montageBucket.A02(i).A03() != null) {
            C4GG it = montageBucket.A02(i).A03().iterator();
            while (it.hasNext()) {
                MontageAddYoursSticker montageAddYoursSticker = ((MontageFeedbackOverlay) it.next()).A00;
                if (montageAddYoursSticker != null) {
                    G0Y g0y = new G0Y();
                    g0y.A01 = montageAddYoursSticker.A01;
                    EJK ejk = montageAddYoursSticker.A00;
                    g0y.A00 = ejk;
                    g0y.A01 = str;
                    MontageAddYoursSticker montageAddYoursSticker2 = new MontageAddYoursSticker();
                    montageAddYoursSticker2.A01 = str;
                    montageAddYoursSticker2.A00 = ejk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    MontageFeedbackOverlay montageFeedbackOverlay = new MontageFeedbackOverlay(montageAddYoursSticker2);
                    C81463qK c81463qK = (C81463qK) AbstractC272018e.A05(83179);
                    C6HZ c6hz = C6HZ.A04;
                    FbUserSession fbUserSessionA0K = ECF.A0K(this);
                    C6HV c6hv = C6HV.A03;
                    Context contextRequireContext = requireContext();
                    C24750yX.A0G(fbUserSessionA0K, 0);
                    boolean zA1a = AbstractC22357AkI.A1a(c81463qK);
                    J7G j7g = (J7G) C1C7.A05(fbUserSessionA0K, 101167);
                    MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                    builder.A0D = C6HY.A06;
                    builder.A0E = c6hv;
                    builder.A04(AbstractC147896v0.A06(fbUserSessionA0K, c81463qK, j7g, c6hv));
                    builder.A0A = c6hz;
                    builder.A0Z = zA1a;
                    builder.A0Y = zA1a;
                    builder.A03(AbstractC147896v0.A05(fbUserSessionA0K, c81463qK, j7g, c6hv));
                    builder.A07 = AbstractC147896v0.A00(c6hz);
                    C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
                    c147906v1.A0O = zA1a;
                    c147906v1.A0L = zA1a;
                    builder.A02 = new MediaPickerEnvironment(c147906v1);
                    EnumC131566Hd enumC131566HdA01 = AbstractC147896v0.A01(contextRequireContext, fbUserSessionA0K, c6hv);
                    C24750yX.A0G(enumC131566HdA01, 0);
                    builder.A09 = enumC131566HdA01;
                    builder.A0F = montageFeedbackOverlay;
                    MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
                    Intent intentA0E = C18N.A0E(getContext(), MontageComposerActivity.class);
                    intentA0E.putExtra("fragment_params", montageComposerFragmentParamsA00);
                    AbstractC10200Or.A09(this.A05, intentA0E);
                    return;
                }
            }
        }
    }

    public boolean A1T() {
        AddYoursParticipationViewerFragment addYoursParticipationViewerFragment;
        MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment;
        if (this.A01 != 1) {
            EGO ego = this.A0R;
            if (!ego.A09 && Math.abs((int) ego.A0E.getTranslationY()) == 0 && !this.A0V.A06() && (((addYoursParticipationViewerFragment = this.A0F) == null || !addYoursParticipationViewerFragment.isVisible()) && ((musicStickerViewerPopupBottomSheetFragment = this.A0G) == null || !musicStickerViewerPopupBottomSheetFragment.isVisible()))) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC880348f
    public CustomKeyboardLayout AiH() {
        return (CustomKeyboardLayout) this.A0S.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00d2  */
    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView;
        EW7 ew7;
        FbUserSession fbUserSession;
        boolean z = true;
        if (this.A0V.A06()) {
            A0O(this);
        } else {
            Fragment fragmentA09 = A09(this);
            if (fragmentA09 instanceof EW9) {
                montageViewerSwipeableMediaPickerView = ((EW9) fragmentA09).A0C;
            } else {
                if (fragmentA09 instanceof EW7) {
                    montageViewerSwipeableMediaPickerView = ((EW7) fragmentA09).A06;
                }
                if (!(A09(this) instanceof EWA)) {
                    EWA ewa = (EWA) A09(this);
                    C34107G5o c34107G5o = ewa.A0H;
                    C24750yX.A0F(c34107G5o);
                    if (c34107G5o.A01) {
                        C35025GjI c35025GjI = ewa.A0B;
                        if (c35025GjI != null) {
                            C125665vm c125665vm = c35025GjI.A09.A06;
                            if (c35025GjI.A07 != null && c125665vm != null) {
                                c125665vm.A04(false);
                                C34107G5o c34107G5o2 = c35025GjI.A06;
                                c34107G5o2.A01 = false;
                                C34107G5o.A00(c34107G5o2);
                                return true;
                            }
                        }
                    } else {
                        ECG.A1J(this, C0RG.A03);
                        A0F();
                        ((EIY) ECG.A0t(this.A10)).A01();
                        C124005sf c124005sf = (C124005sf) this.A1l.get();
                        FbUserSession fbUserSessionA0K = ECF.A0K(this);
                        z = false;
                        C24750yX.A0G(fbUserSessionA0K, 0);
                        c124005sf.A05 = false;
                        C124005sf.A04(fbUserSessionA0K, c124005sf);
                        A0i(false);
                        Fragment fragmentA092 = A09(this);
                        if (fragmentA092 != null && (fragmentA092 instanceof EW9)) {
                            EW9 ew9 = (EW9) fragmentA092;
                            ((C34194GBx) C273418w.A0D(ew9.A0U)).A01(ew9.A0H, EW9.A01(ew9), "hard_back_press");
                            return false;
                        }
                    }
                }
            }
            if (montageViewerSwipeableMediaPickerView != null && montageViewerSwipeableMediaPickerView.A04.getParent() == montageViewerSwipeableMediaPickerView.A03) {
                Fragment fragmentA093 = A09(this);
                if (fragmentA093 instanceof EW9) {
                    EW9 ew92 = (EW9) fragmentA093;
                    MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView2 = ew92.A0C;
                    if (montageViewerSwipeableMediaPickerView2 != null) {
                        fbUserSession = ew92.A06;
                        if (fbUserSession != null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        montageViewerSwipeableMediaPickerView2.A0W(true);
                        return true;
                    }
                } else if ((fragmentA093 instanceof EW7) && (montageViewerSwipeableMediaPickerView2 = (ew7 = (EW7) fragmentA093).A06) != null) {
                    fbUserSession = ew7.A00;
                    if (fbUserSession != null) {
                    }
                }
            } else if (!(A09(this) instanceof EWA)) {
            }
        }
        return z;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        C30294EGz c30294EGz;
        MontageBucket montageBucket;
        MontageCard montageCardA0r;
        UserKey userKey;
        super.onActivityResult(i, i2, intent);
        if (intent != null && i == 2 && i2 == -1) {
            Message message = (Message) intent.getParcelableExtra("message");
            if (this.A0L != null && message != null && (c30294EGz = this.A0E) != null && (montageBucket = c30294EGz.A03) != null && (montageCardA0r = ECF.A0r(montageBucket)) != null && montageCardA0r.A0G != null && this.A0E.A03.A02 != null && !message.A18.isEmpty()) {
                MontageCard montageCardA0r2 = ECF.A0r(this.A0E.A03);
                String str = montageCardA0r2 == null ? null : montageCardA0r2.A0G;
                Context contextRequireContext = requireContext();
                MontageBucket montageBucket2 = this.A0E.A03;
                C35195Gmg c35195Gmg = new C35195Gmg(contextRequireContext, message, this, str, 0);
                String str2 = null;
                if (montageBucket2 == null) {
                    userKey = null;
                } else {
                    userKey = montageBucket2.A02;
                    str2 = montageBucket2.A05;
                }
                A0K(contextRequireContext, c35195Gmg, this, userKey, str2);
            }
        }
        C137236bs c137236bs = this.A0X;
        if (c137236bs != null) {
            AbstractC167517se.A02(c137236bs, C7VF.A00(intent, i, i2));
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.A0Y = AbstractC40711qG.A00(context);
        this.A05 = context;
        this.A11 = new C1278160i(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        EW8 ew8;
        if (fragment instanceof EGJ) {
            EGJ egj = (EGJ) fragment;
            egj.A0V = this;
            egj.A0b = this.A0K;
            egj.A0r = this.A0f;
            egj.A0k = this.A0P;
            egj.A0U = this.A1a;
            egj.A0c = new EHS(this, 3);
            if (this.A0q) {
                this.A0q = false;
                egj.A13 = true;
            }
            if (AbstractC29281Ij.A0A(this.A0d)) {
                return;
            }
            egj.A0q = this.A0d;
            this.A0d = null;
            return;
        }
        if (fragment instanceof EWA) {
            EWA ewa = (EWA) fragment;
            ewa.A0K = this;
            ewa.A0L = new EHS(this, 0);
            return;
        }
        if (fragment instanceof EW9) {
            EW9 ew9 = (EW9) fragment;
            ew9.A08 = this;
            ew9.A0A = new EHS(this, 2);
            return;
        }
        if (fragment instanceof F1Y) {
            F1Y f1y = (F1Y) fragment;
            ((EW8) f1y).A02 = this;
            ((EW8) f1y).A03 = new EHS(this, 2);
            f1y.A04 = this;
            this.A0H = f1y;
            return;
        }
        if (fragment instanceof C25693C4o) {
            C25693C4o c25693C4o = (C25693C4o) fragment;
            ((EW8) c25693C4o).A02 = this;
            c25693C4o.A08 = this.A0P;
            ew8 = c25693C4o;
        } else {
            if (fragment instanceof C25692C4n) {
                C25692C4n c25692C4n = (C25692C4n) fragment;
                ((EW8) c25692C4n).A02 = this;
                ((EW8) c25692C4n).A03 = new EHS(this, 2);
                c25692C4n.A06 = new C26939Cm2(this);
                return;
            }
            if (fragment instanceof C25691C4m) {
                C25691C4m c25691C4m = (C25691C4m) fragment;
                ((EW8) c25691C4m).A02 = this;
                ((EW8) c25691C4m).A03 = new EHS(this, 2);
                c25691C4m.A06 = new EHS(this, 1);
                return;
            }
            if (fragment instanceof EW7) {
                EW7 ew7 = (EW7) fragment;
                ew7.A01 = this;
                ew7.A04 = new EHS(this, 2);
                return;
            } else {
                if (!(fragment instanceof F1Z)) {
                    return;
                }
                EW8 ew82 = (EW8) fragment;
                ew82.A02 = this;
                ew8 = ew82;
            }
        }
        ew8.A03 = new EHS(this, 2);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-305981639);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A06 = fbUserSessionA09;
        Integer num = C1C7.A00;
        this.A0B = new C29931Lm(this, fbUserSessionA09, 49653);
        new C29931Lm(this, this.A06, 98407);
        this.A09 = new C29931Lm(this, this.A06, 100818);
        this.A10 = new C29931Lm(this, this.A06, 100822);
        this.A07 = new C29931Lm(this, this.A06, 67411);
        this.A0y = new C29931Lm(this, this.A06, 100782);
        this.A0z = new C29931Lm(this, this.A06, 100779);
        this.A0x = new C29931Lm(this, this.A06, 101112);
        this.A08 = new C29931Lm(this, this.A06, 101111);
        this.A0A = new C29931Lm(this, this.A06, 65658);
        String strA0C = A0C(this.mArguments);
        EIY eiy = (EIY) ECG.A0t(this.A10);
        synchronized (eiy) {
            if (eiy.A01 != 0) {
                AbstractC93744aC.A0O(eiy.A02).flowEndFail(eiy.A01, "attempt_to_start_session_with_active_session", null);
            }
            eiy.A00 = strA0C != null ? Long.parseLong(strA0C) : 0L;
            C0M4 c0m4 = eiy.A02.A00;
            eiy.A01 = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(60500227);
            C18O.A1I(AbstractC22355AkG.A0b(c0m4), "story_viewer_launched", eiy.A01, true);
        }
        ECI.A0R(this).A0A(strA0C, "viewer_fragment_on_create_start");
        Serializable serializable = requireArguments().getSerializable("launch_source");
        Preconditions.checkNotNull(serializable);
        this.A0K = (EnumC143056mU) serializable;
        C0M4 c0m42 = this.A1O;
        ((C30281EGj) c0m42.get()).A02(C27501CwE.class, this.A1a);
        ((C30281EGj) c0m42.get()).A02(C33828FwT.class, this.A1Z);
        ((C30281EGj) c0m42.get()).A02(C33194FlV.class, AbstractC272018e.A05(101124));
        ((C30281EGj) c0m42.get()).A02(EGk.class, this.A1T.get());
        AbstractC30342EIz abstractC30342EIz = this.A0L;
        if (abstractC30342EIz != null) {
            abstractC30342EIz.A01();
        }
        ((C866641o) this.A1P.get()).CxP(((C84443wC) this.A1f.get()).A00());
        C124005sf c124005sf = (C124005sf) this.A1l.get();
        c124005sf.A05 = true;
        AbstractC93754aD.A0I(c124005sf.A09).removeCallbacksAndMessages(null);
        c124005sf.A0H.A00.removeCallbacksAndMessages(null);
        ECI.A0R(this).A0A(strA0C, "viewer_fragment_on_create_end");
        C0DX.A08(-521777436, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(1074661044);
        String strA0C = A0C(this.mArguments);
        C0M4 c0m4 = this.A09;
        if (c0m4 != null) {
            ((C30280EGi) c0m4.get()).A0A(strA0C, "viewer_fragment_on_create_view_start");
            Dialog dialog = this.mDialog;
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.addFlags(EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
                window.setSoftInputMode(16);
                window.setStatusBarColor(-16777216);
            }
            View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e04bf, viewGroup, false);
            if (AbstractC30282EGl.A01(this)) {
                viewInflate.setFitsSystemWindows(false);
            }
            c0m4 = this.A09;
            if (c0m4 != null) {
                ((C30280EGi) c0m4.get()).A0A(strA0C, "viewer_fragment_on_create_view_end");
                C0DX.A08(-1499783129, iA02);
                return viewInflate;
            }
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        C4GJ c4gj;
        int iA02 = C0DX.A02(-565296591);
        if (this.A0w != null) {
            this.A0w.A05(C18N.A1X(C1CO.A05(ECF.A0K(this)), 72341474196462534L) ? this.A0u : -1);
        }
        EH2 eh2 = this.A0N;
        if (eh2 != null && this.A0M != null && this.A0J == EIZ.A07) {
            Iterator it = eh2.A0I.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(false);
            }
            EJZ ejz = eh2.A02;
            if (ejz != null && (c4gj = eh2.A03) != null) {
                AbstractC45281yp.A01(ejz, c4gj);
            }
            eh2.A02 = null;
            C07260Aa.A00(this.A0M.A09).remove(null);
        }
        EIW eiw = (EIW) ECG.A0t(this.A0z);
        eiw.A02 = null;
        eiw.A03 = false;
        eiw.A01 = 1;
        eiw.A00 = 0;
        eiw.A06.clear();
        A0i(false);
        C0M4 c0m4 = this.A07;
        if (c0m4 != null) {
            C145146q2 c145146q2 = (C145146q2) c0m4.get();
            c145146q2.A02 = false;
            c145146q2.A00 = null;
            c145146q2.A01 = null;
        }
        this.A0n = true;
        super.onDestroy();
        C0DX.A08(893765591, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        InterfaceC44536KyI interfaceC44536KyI;
        int iA02 = C0DX.A02(-1025450236);
        A0D();
        HU6 hu6 = this.A14;
        if (hu6 != null && (interfaceC44536KyI = this.A13) != null) {
            hu6.A05(interfaceC44536KyI);
        }
        super.onDestroyView();
        C0DX.A08(76989044, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-349137405);
        super.onDetach();
        this.A0Y = null;
        C0DX.A08(-32240863, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        AbstractC30342EIz abstractC30342EIz = this.A0L;
        if (abstractC30342EIz != null) {
            abstractC30342EIz.A02();
        }
        if (dialogInterface != null) {
            super.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        C30294EGz c30294EGzA07;
        MontageBucket montageBucket;
        int iA02 = C0DX.A02(-464104075);
        super.onResume();
        if (this.A0N != null && this.A0J == EIZ.A07) {
            C30291EGv c30291EGv = this.A0M;
            String strA0x = null;
            if (c30291EGv != null && (c30294EGzA07 = c30291EGv.A07(ECF.A05(this))) != null && (montageBucket = c30294EGzA07.A03) != null) {
                strA0x = ECH.A0x(montageBucket);
            }
            ECI.A0R(this).A09(strA0x, "onResume");
            this.A0N.A05(ECF.A0K(this), !this.A0o ? EnumC30319EIa.A05 : EnumC30319EIa.A03, ECF.A05(this));
        }
        C0DX.A08(2010709164, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0267  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        int i;
        FbUserSession fbUserSession;
        MontageBucket montageBucket;
        Window window;
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(requireContext(), 66204);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        ECI.A0R(this).A0A(A0C(bundle2), "viewer_fragment_view_created_start");
        C93814aK c93814aKA00 = ((C186188pa) this.A1u.get()).A00(getContext());
        this.A0w = c93814aKA00;
        this.A0u = c93814aKA00.A01();
        this.A0w.A02();
        C272118f.A01(100778);
        if (getContext() == null || !AbstractC49292Ff.A00(getContext())) {
            i = R.id._name_removed__res_0x7f0b0d0f;
            AbstractC39246IkN abstractC39246IkN = (AbstractC39246IkN) AbstractC93754aD.A0e(this.mView, i).A01();
            this.A0O = abstractC39246IkN;
            abstractC39246IkN.A0W(new HWH());
            if (AbstractC30283EGm.A00(ECF.A0K(this), this.A1Y, this.A0K)) {
                this.A0O.A0U(new K36(this, 2));
            }
            C43961wV c43961wVA0e = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1550);
            this.A0V = c43961wVA0e;
            c43961wVA0e.A03 = this.A1z;
            this.A0W = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1551);
            this.A0S = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b061c);
            this.A0U = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b12e9);
            this.A0T = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b12e8);
            ECF.A1L(this.A0U.A01(), migColorScheme);
            ECG.A0X(this).setTextColor(migColorScheme.B7S());
            String strA0x = null;
            if (bundle2 != null) {
                ArrayList parcelableArrayList = bundle2.getParcelableArrayList("thread_infos");
                if (parcelableArrayList != null) {
                    ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = parcelableArrayList.iterator();
                    while (it.hasNext()) {
                        arrayListA0t.add(String.valueOf(((MontageBucketPreview) it.next()).A03.A00));
                    }
                    Bundle bundle3 = this.mArguments;
                    if (bundle3 != null) {
                        bundle3.putParcelableArrayList("thread_infos", null);
                        bundle3.putStringArrayList("bucket_ids", arrayListA0t);
                    }
                }
                ArrayList parcelableArrayList2 = bundle2.getParcelableArrayList("montage_viewer_content_infos");
                if (parcelableArrayList2 != null) {
                    ArrayList<String> arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it2 = parcelableArrayList2.iterator();
                    while (it2.hasNext()) {
                        MontageBucketPreview montageBucketPreview = ((MontageViewerContent) it2.next()).A01;
                        if (montageBucketPreview != null) {
                            arrayListA0t2.add(String.valueOf(montageBucketPreview.A03.A00));
                        } else {
                            arrayListA0t2.add(null);
                        }
                    }
                    Bundle bundle4 = this.mArguments;
                    if (bundle4 != null) {
                        bundle4.putParcelableArrayList("montage_viewer_content_infos", null);
                        bundle4.putStringArrayList("bucket_ids", arrayListA0t2);
                    }
                }
                ArrayList<String> stringArrayList = bundle2.getStringArrayList("bucket_ids");
                MontageCard montageCard = (MontageCard) bundle2.getParcelable("archived_card");
                this.A15 = bundle2.getString("add_yours_prompt_id");
                String string = bundle2.getString(TraceFieldType.RequestID);
                if (string != null) {
                    this.A0f = string;
                }
                C30290EGu c30290EGu = (C30290EGu) this.A1L.get();
                EnumC143056mU enumC143056mU = this.A0K;
                boolean zA01 = AbstractC30282EGl.A01(this);
                C24750yX.A0G(enumC143056mU, 0);
                String string2 = zA01 ? "highlights_tab_immersive_card" : enumC143056mU.toString();
                C24750yX.A0G(string2, 1);
                c30290EGu.A00.put("entry_point", string2);
                this.A18 = bundle2.getString("story_id");
                this.A17 = bundle2.getString("optimistic_story_id");
                this.A0P = (NavigationTrigger) bundle2.getParcelable("navigation_trigger");
                this.A0t = bundle2.getInt("extra_render_destination", 1);
                ReqContext reqContextA04 = C03H.A04("MontageViewerFragment", ReqContextTypeResolver.resolveName("ui_components"));
                try {
                    if (C0DB.A01(stringArrayList) && C0DB.A01(parcelableArrayList) && C0DB.A01(parcelableArrayList2)) {
                        if (montageCard != null) {
                            this.A0J = EIZ.A02;
                            A0N(montageCard);
                        }
                    } else if (C0DB.A00(parcelableArrayList2)) {
                        this.A0J = EIZ.A07;
                        int i2 = bundle2.getInt("starting_index", 0);
                        this.A19 = bundle2.getBoolean("had_unread_messages");
                        if (!AbstractC30338EIu.A00(this.A0K)) {
                            this.A0r = true;
                        }
                        A0G(i2, null, null, parcelableArrayList2);
                    } else if (C0DB.A00(parcelableArrayList)) {
                        this.A0J = EIZ.A07;
                        int i3 = bundle2.getInt("starting_index", 0);
                        this.A19 = ((MontageBucketPreview) parcelableArrayList.get(i3)).A0B;
                        if (!AbstractC30338EIu.A00(this.A0K)) {
                            this.A0r = true;
                        }
                        A0G(i3, null, parcelableArrayList, null);
                    } else {
                        if (!C0DB.A00(stringArrayList)) {
                            throw AnonymousClass001.A0P("MontageViewerFragment created without Montage threads to show");
                        }
                        this.A0J = EIZ.A07;
                        this.A19 = bundle2.getBoolean("had_unread_messages");
                        A0G(0, stringArrayList, null, null);
                    }
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                } catch (Throwable th) {
                    if (reqContextA04 != null) {
                        try {
                            reqContextA04.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
            View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0717);
            fbUserSession = this.A06;
            if (fbUserSession != null) {
                if (C18N.A1X(C1CO.A03(), 72340842839349233L)) {
                    viewA07.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36505HWd(viewA07, this, 2));
                }
                EGO ego = new EGO(this.A0O, viewA07, C0RG.A01);
                this.A0R = ego;
                float scaledMinimumFlingVelocity = ViewConfiguration.get(ego.A0E.getContext()).getScaledMinimumFlingVelocity();
                ego.A06 = Float.valueOf(scaledMinimumFlingVelocity + ((r1.getScaledMaximumFlingVelocity() - scaledMinimumFlingVelocity) * AbstractC18590mV.A00(0.6f, 0.0f, 1.0f)));
                EGO ego2 = this.A0R;
                ego2.A03 = Math.max(1.5f, 1.0f);
                ego2.A08 = true;
                ego2.A05 = new EHA(this);
                ego2.A04 = new C4Ib() { // from class: X.EHB
                    @Override // p000X.C4Ib
                    public final boolean ADi(MotionEvent motionEvent) {
                        MontageViewerFragment montageViewerFragment = this.A00;
                        if (montageViewerFragment.A0O.A00 || montageViewerFragment.A0V.A06()) {
                            return false;
                        }
                        LifecycleOwner lifecycleOwnerA09 = MontageViewerFragment.A09(montageViewerFragment);
                        if (lifecycleOwnerA09 instanceof C4Ib) {
                            return ((C4Ib) lifecycleOwnerA09).ADi(motionEvent);
                        }
                        return true;
                    }
                };
                ego2.A0F.A0A(new EGG(this, 3));
                EGO ego3 = this.A0R;
                ego3.A0D.setOnTouchListener(new EGN(ego3, 1));
                this.A02 = C18P.A0D(this.A1B);
                if (!((C34581eE) this.A1m.get()).A00()) {
                    C18N.A0I(this.A1F).DBI("MontageViewerFragment", StringFormatUtil.formatStrLocaleSafe("MontageViewerFragment", "Opened viewer even though montage is disabled! Display mode: %s, Launch source: %s", this.A0J, this.A0K));
                    this.mShowsDialog = false;
                    A0g(this, false);
                }
                this.A13 = new DW7(this, 3);
                Activity activityA1J = A1J();
                if (activityA1J != null && (window = activityA1J.getWindow()) != null) {
                    HU6 hu6 = new HU6(window.getDecorView());
                    this.A14 = hu6;
                    hu6.A04(this.A13);
                    C84553wO c84553wO = (C84553wO) C28231Dh.A01(activityA1J, 67679);
                    this.A0v = c84553wO;
                    c84553wO.A02(window.getDecorView(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, true);
                }
                C30280EGi c30280EGiA0R = ECI.A0R(this);
                C30294EGz c30294EGz = this.A0E;
                if (c30294EGz != null && (montageBucket = c30294EGz.A03) != null) {
                    strA0x = ECH.A0x(montageBucket);
                }
                c30280EGiA0R.A0A(strA0x, "viewer_fragment_view_created_end");
                (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A1M(new DG6(this, 12), this, "FragmentDismissedRequestKey");
                (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A1M(new C34550GbN(this, 2), this, "fragment_dismissed_request_key");
                this.A0Q = (C93834aM) AbstractC272018e.A07(requireContext(), 67082);
                this.A12 = ECH.A0V(requireContext());
                return;
            }
        } else {
            fbUserSession = this.A06;
            if (fbUserSession != null) {
                boolean zA00 = C22671ApX.A00(fbUserSession);
                i = R.id._name_removed__res_0x7f0b136c;
                if (zA00) {
                }
                AbstractC39246IkN abstractC39246IkN2 = (AbstractC39246IkN) AbstractC93754aD.A0e(this.mView, i).A01();
                this.A0O = abstractC39246IkN2;
                abstractC39246IkN2.A0W(new HWH());
                if (AbstractC30283EGm.A00(ECF.A0K(this), this.A1Y, this.A0K)) {
                }
                C43961wV c43961wVA0e2 = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1550);
                this.A0V = c43961wVA0e2;
                c43961wVA0e2.A03 = this.A1z;
                this.A0W = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1551);
                this.A0S = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b061c);
                this.A0U = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b12e9);
                this.A0T = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b12e8);
                ECF.A1L(this.A0U.A01(), migColorScheme);
                ECG.A0X(this).setTextColor(migColorScheme.B7S());
                String strA0x2 = null;
                if (bundle2 != null) {
                }
                View viewA072 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0717);
                fbUserSession = this.A06;
                if (fbUserSession != null) {
                }
            }
        }
        Preconditions.checkNotNull(fbUserSession);
        throw C0RU.createAndThrow();
    }
}

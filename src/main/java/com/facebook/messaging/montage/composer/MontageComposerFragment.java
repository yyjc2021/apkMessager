package com.facebook.messaging.montage.composer;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.common.volume.VolumeBar;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;
import com.facebook.messaging.montage.composer.guidelines.GuidelinesOverlayView;
import com.facebook.messaging.montage.composer.mention.MentionSuggestionView;
import com.facebook.messaging.montage.composer.model.CameraPreviewConfig;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.util.customimage.MontageFriendsTabMomentsBackgroundCoordinator;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.widget.CustomViewPager;
import com.facebook.widget.FbImageView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC07540Bh;
import p000X.AbstractC131636Hp;
import p000X.AbstractC186918qp;
import p000X.AbstractC21079A2c;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36549HYc;
import p000X.AbstractC37789HxV;
import p000X.AbstractC40450JEt;
import p000X.AbstractC40711qG;
import p000X.AbstractC41979JtA;
import p000X.AbstractC43371vR;
import p000X.AbstractC48312Ay;
import p000X.AbstractC62092re;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass402;
import p000X.AnonymousClass636;
import p000X.C02P;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C1070751e;
import p000X.C1079354x;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C131626Ho;
import p000X.C131666Hs;
import p000X.C155787Qj;
import p000X.C157197Yt;
import p000X.C157857ak;
import p000X.C158807cb;
import p000X.C159097d4;
import p000X.C186188pa;
import p000X.C188438uU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1F6;
import p000X.C1FJ;
import p000X.C23101Ax8;
import p000X.C23961BSy;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27801Bb;
import p000X.C28231Dh;
import p000X.C2D2;
import p000X.C2M9;
import p000X.C37229Hkt;
import p000X.C37443Hqk;
import p000X.C37788HxU;
import p000X.C37790HxW;
import p000X.C37791HxX;
import p000X.C38795IaA;
import p000X.C39031If3;
import p000X.C39192IiH;
import p000X.C40265J7g;
import p000X.C40292J8n;
import p000X.C40621JLp;
import p000X.C40647JMp;
import p000X.C40649JMr;
import p000X.C40650JMs;
import p000X.C40651JMt;
import p000X.C40653JMv;
import p000X.C40655JMx;
import p000X.C40656JMy;
import p000X.C40756JRb;
import p000X.C40761JRg;
import p000X.C40781JSa;
import p000X.C40849JVb;
import p000X.C40850JVc;
import p000X.C40903JXg;
import p000X.C40904JXh;
import p000X.C40911JXo;
import p000X.C40913JXq;
import p000X.C40994JaO;
import p000X.C41094Jc3;
import p000X.C41095Jc4;
import p000X.C41572Jjo;
import p000X.C41624Jkf;
import p000X.C41701Jm3;
import p000X.C41702Jm5;
import p000X.C41707JmA;
import p000X.C41718JmO;
import p000X.C41801Jno;
import p000X.C41879Jqz;
import p000X.C41886Jr7;
import p000X.C41910JrZ;
import p000X.C41919Jrk;
import p000X.C41951JsL;
import p000X.C41975Jt3;
import p000X.C41976Jt4;
import p000X.C41977Jt8;
import p000X.C42016Jtr;
import p000X.C42041JuR;
import p000X.C42347K4a;
import p000X.C42348K4b;
import p000X.C42349K4c;
import p000X.C42577KCx;
import p000X.C42578KCy;
import p000X.C42579KCz;
import p000X.C42582KDc;
import p000X.C43961wV;
import p000X.C470925g;
import p000X.C49W;
import p000X.C4GG;
import p000X.C4MP;
import p000X.C51p;
import p000X.C52829Pu8;
import p000X.C53382QEt;
import p000X.C53384QEv;
import p000X.C53779Qay;
import p000X.C53916QiY;
import p000X.C56267RzJ;
import p000X.C57792iM;
import p000X.C5VO;
import p000X.C5VV;
import p000X.C62082rd;
import p000X.C6F3;
import p000X.C6HU;
import p000X.C6HV;
import p000X.C6HW;
import p000X.C6HY;
import p000X.C6HZ;
import p000X.C7P9;
import p000X.C7PA;
import p000X.C7PB;
import p000X.C7Rx;
import p000X.C7Sr;
import p000X.C7XX;
import p000X.C7ZC;
import p000X.C81463qK;
import p000X.C84553wO;
import p000X.C8KF;
import p000X.C93814aK;
import p000X.CU1;
import p000X.DialogInterfaceOnKeyListenerC42107Jva;
import p000X.E9N;
import p000X.EGk;
import p000X.EnumC113715Vc;
import p000X.EnumC131556Ha;
import p000X.EnumC131566Hd;
import p000X.EnumC39741IuA;
import p000X.EnumC39851Ivw;
import p000X.Fw1;
import p000X.G9a;
import p000X.GQP;
import p000X.GSn;
import p000X.HTL;
import p000X.HTV;
import p000X.HU6;
import p000X.IZN;
import p000X.IZY;
import p000X.InterfaceC161467hA;
import p000X.InterfaceC162397if;
import p000X.InterfaceC165107nL;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC44267Kto;
import p000X.InterfaceC44276Ktx;
import p000X.InterfaceC44281Ku2;
import p000X.InterfaceC44588Kz8;
import p000X.InterfaceC44616Kza;
import p000X.InterfaceC44619Kzd;
import p000X.InterfaceC44639Kzy;
import p000X.InterfaceC872444a;
import p000X.InterfaceC876245z;
import p000X.InterfaceC880948m;
import p000X.InterfaceC90234Iy;
import p000X.InterfaceExecutorC879147r;
import p000X.J24;
import p000X.J28;
import p000X.J2C;
import p000X.J2D;
import p000X.J4O;
import p000X.J6P;
import p000X.J7F;
import p000X.J8Q;
import p000X.JAX;
import p000X.JE3;
import p000X.JNF;
import p000X.JNJ;
import p000X.JNK;
import p000X.JNL;
import p000X.JNM;
import p000X.JQ9;
import p000X.JQF;
import p000X.JT9;
import p000X.JTP;
import p000X.JTQ;
import p000X.JVS;
import p000X.JVT;
import p000X.JVU;
import p000X.JVV;
import p000X.JVW;
import p000X.JVX;
import p000X.JWB;
import p000X.JXB;
import p000X.JXK;
import p000X.JXU;
import p000X.JY3;
import p000X.JYV;
import p000X.JYW;
import p000X.JZM;
import p000X.K12;
import p000X.K34;
import p000X.KBR;
import p000X.KD0;
import p000X.KD1;
import p000X.KD2;
import p000X.KD3;
import p000X.KD4;
import p000X.KD5;
import p000X.KD6;
import p000X.KD9;
import p000X.KDA;
import p000X.KDB;
import p000X.KDC;
import p000X.KDS;
import p000X.KE2;
import p000X.KHV;
import p000X.KWZ;
import p000X.QF0;
import p000X.QF1;
import p000X.QMT;
import p000X.R2F;
import p000X.RunnableC42937KRp;
import p000X.RunnableC43098KXu;
import p000X.ViewOnAttachStateChangeListenerC36743HcX;
import p000X.ViewOnClickListenerC36454HTp;
import p000X.ViewOnTouchListenerC37125Hiw;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC42265K0w;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class MontageComposerFragment extends AbstractC48312Ay implements InterfaceC876245z {
    public LiveData A00;
    public FbUserSession A01;
    public Fw1 A02;
    public ThreadSummary A03;
    public C42349K4c A04;
    public InterfaceC44281Ku2 A05;
    public InterfaceC161467hA A06;
    public InterfaceC44588Kz8 A07;
    public MontageComposerFragmentParams A0B;
    public NavigationTrigger A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0G;
    public C93814aK A0H;
    public InterfaceC44267Kto A0I;
    public C41910JrZ A0J;
    public C23101Ax8 A0K;
    public MontageFriendsTabMomentsBackgroundCoordinator A0L;
    public Integer A0M;
    public String A0N;
    public boolean A0O;
    public final C0M4 A0T = C271918d.A00(99980);
    public final C0M4 A0Y = C271918d.A00(586);
    public final C0M4 A0b = new C27801Bb(this, 114881);
    public final C0M4 A0W = C271918d.A00(66327);
    public final C0M4 A0X = AbstractC93744aC.A0F();
    public final C0M4 A0Z = C271918d.A00(83179);
    public final C0M4 A0e = C271918d.A00(67920);
    public final C0M4 A0f = C271918d.A00(65538);
    public final C0M4 A0c = C271818c.A00(131141);
    public final C0M4 A0V = AbstractC93744aC.A0G();
    public final C0M4 A0d = C271918d.A00(98641);
    public final C0M4 A0U = C271918d.A00(114868);
    public final C0M4 A0S = C271818c.A00(83180);
    public final C0M4 A0a = C271918d.A00(114872);
    public final C0M4 A0Q = C271818c.A00(100185);
    public final C0M4 A0R = C271818c.A00(65894);
    public C6HU A09 = C6HU.A04;
    public C6HV A0A = C6HV.A1A;
    public boolean A0F = false;
    public C157197Yt A08 = new C157197Yt(null, null, null, false);
    public final Handler A0P = AnonymousClass001.A09();

    public static MontageComposerFragment A06(MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger) {
        Bundle bundleA0G = C18N.A0G();
        AnonymousClass066.A00(navigationTrigger);
        bundleA0G.putParcelable("navigation_trigger", navigationTrigger);
        AnonymousClass066.A00(montageComposerFragmentParams);
        bundleA0G.putParcelable("params", montageComposerFragmentParams);
        MontageComposerFragment montageComposerFragment = new MontageComposerFragment();
        montageComposerFragment.setArguments(bundleA0G);
        return montageComposerFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A08() {
        C42349K4c c42349K4c;
        final C42041JuR c42041JuR;
        Message message;
        boolean zA1N = AnonymousClass001.A1N(this.A0F ? 1 : 0);
        if (this.A0D == zA1N || (c42349K4c = this.A04) == null) {
            return;
        }
        C41977Jt8 c41977Jt8 = c42349K4c.A1G;
        C37443Hqk c37443Hqk = c41977Jt8.A06;
        if (c37443Hqk != null) {
            C4GG it = c37443Hqk.A00.A05().iterator();
            while (it.hasNext()) {
                ((InterfaceC44639Kzy) it.next()).Bww(zA1N);
            }
        }
        Iterator it2 = c41977Jt8.A0A.iterator();
        while (it2.hasNext()) {
            ((AbstractC41979JtA) it2.next()).A0M(zA1N);
        }
        if (zA1N) {
            MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
            if (montageComposerFragment.mDialog != null && (message = montageComposerFragment.A0B.A04) != null) {
                C57792iM c57792iM = c42349K4c.A1V;
                if (c57792iM.A04(message.A1f) || c57792iM.A04(message.A1q)) {
                    montageComposerFragment.A10();
                }
            }
            c42041JuR = c42349K4c.A11;
            EnumC39851Ivw enumC39851Ivw = c42041JuR.A0s;
            if (enumC39851Ivw == EnumC39851Ivw.A0Q || enumC39851Ivw == EnumC39851Ivw.A0G) {
                c42041JuR.A0a.postDelayed(new Runnable() { // from class: X.KRX
                    public static final String __redex_internal_original_name = "MediaEditingController$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextLayer textLayer;
                        C42041JuR c42041JuR2 = c42041JuR;
                        EnumC39851Ivw enumC39851Ivw2 = c42041JuR2.A0s;
                        EnumC39851Ivw enumC39851Ivw3 = EnumC39851Ivw.A0Q;
                        if (enumC39851Ivw2 == enumC39851Ivw3 || enumC39851Ivw2 == EnumC39851Ivw.A0G) {
                            C42041JuR.A0G(c42041JuR2, enumC39851Ivw3);
                            if (c42041JuR2.A0H.A04 || (textLayer = c42041JuR2.A0r) == null || c42041JuR2.A0o.A0I(textLayer) == null) {
                                return;
                            }
                            AbstractC1072652a.A02(c42041JuR2.A0o.A0I(c42041JuR2.A0r).A05);
                        }
                    }
                }, 500L);
            }
            c42349K4c.A0X();
        } else {
            c42041JuR = c42349K4c.A11;
            if (c42041JuR.A0s == EnumC39851Ivw.A0M) {
                C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
            }
            if (c42041JuR.A0s == EnumC39851Ivw.A02) {
                C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
            }
            if (c42041JuR.A0s == EnumC39851Ivw.A0L) {
                C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
            }
            if (c42041JuR.A0s == EnumC39851Ivw.A0K) {
                C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
            }
        }
        KDA kda = c42349K4c.A1L;
        if (kda.isVisible() && kda.BYn()) {
            if (zA1N) {
                kda.DCP(c42349K4c.A06);
                C41801Jno c41801Jno = c42041JuR.A0R;
                if (c41801Jno != null) {
                    C41919Jrk c41919Jrk = c41801Jno.A0A;
                    Preconditions.checkNotNull(c41919Jrk);
                    if (c41919Jrk.A0Q && c41919Jrk.A0E.getWidth() != 0) {
                        C41919Jrk.A01(c41919Jrk);
                        C40292J8n c40292J8n = c41919Jrk.A0H;
                        c40292J8n.A09 = true;
                        c40292J8n.A00.post(c40292J8n.A08);
                    }
                }
            } else {
                kda.A04();
                C41801Jno c41801Jno2 = c42041JuR.A0R;
                if (c41801Jno2 != null) {
                    C41919Jrk c41919Jrk2 = c41801Jno2.A0A;
                    Preconditions.checkNotNull(c41919Jrk2);
                    c41919Jrk2.A0H.A00();
                    int iA04 = c41919Jrk2.A04();
                    int iA03 = c41919Jrk2.A03();
                    if (iA04 == -1) {
                        boolean z = iA03 != -1;
                        c41919Jrk2.A0N = new C40756JRb(z, iA03, iA04);
                        if (c41801Jno2.A08.A03) {
                            c41801Jno2.A08 = c41801Jno2.A02();
                        }
                    }
                }
            }
        }
        this.A0D = zA1N;
    }

    private void A09() {
        if (this.A0H != null && this.A0c.get() != C02P.A0j) {
            this.A0H.A05(-1);
        }
        this.A0M = null;
    }

    public static void A0A(MontageComposerFragment montageComposerFragment) {
        C93814aK c93814aK = montageComposerFragment.A0H;
        if (c93814aK != null) {
            Integer numValueOf = montageComposerFragment.A0M;
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(c93814aK.A01());
                montageComposerFragment.A0M = numValueOf;
            }
            montageComposerFragment.A0H.A05(numValueOf.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dialog A0y(Bundle bundle) {
        int i;
        MontageComposerFragmentParams montageComposerFragmentParams = this.A0B;
        if (montageComposerFragmentParams != null) {
            boolean z = montageComposerFragmentParams.A0b;
            i = C01942._name_removed__res_0x7f1f04ff;
            if (!z) {
                i = C01942._name_removed__res_0x7f1f04fe;
            }
        }
        A0q(2, i);
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setCanceledOnTouchOutside(false);
        dialogA0y.setOnKeyListener(new DialogInterfaceOnKeyListenerC42107Jva(this, 2));
        return dialogA0y;
    }

    @Override // p000X.C09Z
    public void A0z() {
        InterfaceC44588Kz8 interfaceC44588Kz8 = this.A07;
        if (interfaceC44588Kz8 != null) {
            interfaceC44588Kz8.C1A();
        }
        if (this.mDialog != null) {
            super.A10();
        } else {
            A09();
        }
    }

    @Override // p000X.C09Z
    public void A10() {
        InterfaceC44588Kz8 interfaceC44588Kz8 = this.A07;
        if (interfaceC44588Kz8 != null) {
            interfaceC44588Kz8.C1A();
        }
        if (this.mDialog != null) {
            super.A10();
        } else {
            A09();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0051  */
    @Override // p000X.C4C1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1E(Bundle bundle) {
        boolean z;
        String strA0i;
        C41572Jjo.A00((C41572Jjo) this.A0a.get()).markerStart(481237970);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A01(bundle2, "arguments should not be null, we should always set arguments in newInstance(...);");
        Object obj = bundle2.get("params");
        AnonymousClass066.A00(obj);
        this.A0B = (MontageComposerFragmentParams) obj;
        Object obj2 = bundle2.get("navigation_trigger");
        AnonymousClass066.A00(obj2);
        this.A0C = (NavigationTrigger) obj2;
        this.A0A = this.A0B.A0E;
        C40850JVc c40850JVc = (C40850JVc) this.A0S.get();
        MontageComposerFragmentParams montageComposerFragmentParams = this.A0B;
        ThreadKey threadKey = montageComposerFragmentParams.A05;
        if (threadKey != null) {
            z = threadKey.A15();
        }
        c40850JVc.A00 = z;
        if (montageComposerFragmentParams.A09 == EnumC131566Hd.A02) {
            JWB jwb = (JWB) C272118f.A01(100815);
            strA0i = jwb.A01;
            if (strA0i.length() <= 0) {
                strA0i = C18P.A0i();
                jwb.A01 = strA0i;
            }
        } else if ((bundle == null || (strA0i = bundle.getString(AbstractC36434HSp.A00(77))) == null) && (strA0i = this.A0B.A0Q) == null) {
            strA0i = C18P.A0i();
        }
        this.A0N = strA0i;
        CameraPreviewConfig cameraPreviewConfig = this.A0B.A08;
        if (cameraPreviewConfig == null) {
            cameraPreviewConfig = new CameraPreviewConfig();
        }
        Context contextRequireContext = requireContext();
        MontageComposerFragmentParams montageComposerFragmentParams2 = this.A0B;
        C6HV c6hv = montageComposerFragmentParams2.A0E;
        MediaPickerEnvironment mediaPickerEnvironment = montageComposerFragmentParams2.A02;
        String str = this.A0N;
        ImmutableMap immutableMap = montageComposerFragmentParams2.A0K;
        C41910JrZ c41910JrZ = new C41910JrZ();
        c41910JrZ.A08 = AnonymousClass001.A0w();
        c41910JrZ.A07 = AnonymousClass001.A0w();
        c41910JrZ.A00 = contextRequireContext;
        c41910JrZ.A04 = c6hv;
        c41910JrZ.A01 = mediaPickerEnvironment;
        c41910JrZ.A06 = str;
        c41910JrZ.A03 = cameraPreviewConfig;
        c41910JrZ.A05 = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0J = c41910JrZ;
    }

    public EnumC39741IuA A1R() {
        if (this.mDialog == null && this.A06 == null) {
            return null;
        }
        return EnumC39741IuA.A02;
    }

    public ImmutableSet A1S() {
        C1F6 c1f6 = new C1F6();
        c1f6.A07(this.A0B.A0L);
        c1f6.A07(((AnonymousClass402) this.A0d.get()).A01(this.A0B.A06));
        return c1f6.build();
    }

    public void A1T() {
        C42349K4c c42349K4c = this.A04;
        boolean z = true;
        if (c42349K4c != null) {
            z = false;
            c42349K4c.A0b(false);
            KDA kda = this.A04.A1L;
            KD5 kd5 = kda.A0K;
            kd5.A00 = 0;
            KD5.A04(kd5.A03, kd5);
            KD5 kd52 = kda.A0K;
            kd52.A00 = 1;
            KD5.A02(kd52.A03, kd52);
            KD5 kd53 = kda.A0K;
            kd53.A00 = 1;
            KD5.A03(kd53.A03, kd53);
            this.A04.A0V();
        }
        this.A0O = z;
    }

    public void A1U(ArtItem artItem, boolean z) {
        this.A0G = false;
        this.A08 = new C157197Yt(null, null, null, false);
        if (artItem != null) {
            if (A1R() != EnumC39741IuA.A02 || this.A04 == null) {
                this.A08 = new C157197Yt(null, artItem, null, z);
                return;
            }
            CompositionInfo compositionInfo = new CompositionInfo(C0RG.A0Y, C0RG.A0N, artItem.A09, null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1);
            C7Rx c7Rx = this.A04.A1L.A05;
            if (c7Rx.A02.A00.A1f) {
                c7Rx.A03.D9g();
                c7Rx.A05.BNr().post(new RunnableC43098KXu(c7Rx, artItem, compositionInfo, z));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A1V(KeyEvent keyEvent) {
        int keyCode;
        C42349K4c c42349K4c = this.A04;
        if (c42349K4c != null) {
            MontageComposerFragment montageComposerFragment = c42349K4c.A16.A01;
            if (montageComposerFragment.A0F) {
                EnumC39741IuA enumC39741IuAA1R = montageComposerFragment.A1R();
                if (enumC39741IuAA1R == null) {
                    enumC39741IuAA1R = EnumC39741IuA.A03;
                }
                if (enumC39741IuAA1R == EnumC39741IuA.A02) {
                    if (c42349K4c.A1G.A04() == C6HZ.A02 && !c42349K4c.A1L.BYH()) {
                        IZN izn = c42349K4c.A18.A03;
                        if (izn != null) {
                            FbUserSession fbUserSession = izn.A01;
                            IZN.A00(((AbstractC41979JtA) izn).A04, fbUserSession, izn);
                            CaptureButton captureButton = izn.A0B;
                            if (captureButton != null) {
                                C24750yX.A0G(fbUserSession, 0);
                                C24750yX.A0G(keyEvent, 1);
                                C157857ak c157857ak = (C157857ak) C273418w.A0D(captureButton.A0P);
                                if (keyEvent.getAction() == 0 && (((keyCode = keyEvent.getKeyCode()) == 25 || keyCode == 24) && c157857ak.A01 != null)) {
                                    if (!c157857ak.A03) {
                                        boolean z = c157857ak.A04;
                                        C157857ak.A00(keyEvent, c157857ak);
                                        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(c157857ak.A05);
                                        if (z) {
                                            if (interfaceC17960lN.now() - c157857ak.A00 <= ViewConfiguration.getLongPressTimeout() || c157857ak.A02) {
                                                return true;
                                            }
                                            JNF jnf = c157857ak.A01;
                                            if (jnf == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            CaptureButton captureButton2 = jnf.A00;
                                            JQ9 jq9 = captureButton2.A06;
                                            if (jq9 != null) {
                                                C40761JRg c40761JRg = jq9.A01.A0B;
                                                if (!c40761JRg.A00 || !c40761JRg.A01) {
                                                    captureButton2.A07();
                                                }
                                            }
                                            c157857ak.A02 = true;
                                            return true;
                                        }
                                        c157857ak.A00 = interfaceC17960lN.now();
                                        JNF jnf2 = c157857ak.A01;
                                        if (jnf2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        CaptureButton captureButton3 = jnf2.A00;
                                        JQ9 jq92 = captureButton3.A06;
                                        if (jq92 != null) {
                                            C40761JRg c40761JRg2 = jq92.A01.A0B;
                                            if (!c40761JRg2.A00 || !c40761JRg2.A01) {
                                                CaptureButton.A03(captureButton3, true);
                                                if (!captureButton3.A06()) {
                                                    return true;
                                                }
                                            }
                                            c157857ak.A03 = false;
                                            c157857ak.A04 = false;
                                            c157857ak.A02 = false;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (c42349K4c.A10.A00(keyEvent.getKeyCode(), keyEvent)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        C42349K4c c42349K4c = this.A04;
        if (c42349K4c != null && c42349K4c.A1L.A0S.A02()) {
            return true;
        }
        A09();
        ((C40913JXq) this.A0U.get()).A00(this.A0A, this.A0N, AbstractC76793hO.A00(MapboxConstants.ANIMATION_DURATION_SHORT));
        InterfaceC44588Kz8 interfaceC44588Kz8 = this.A07;
        if (interfaceC44588Kz8 == null) {
            return false;
        }
        interfaceC44588Kz8.C1A();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        Reference reference;
        C41910JrZ c41910JrZ = this.A0J;
        if (c41910JrZ == null || this.A0B == null) {
            return;
        }
        this.A0V.get();
        if (fragment instanceof InterfaceC44639Kzy) {
            Preconditions.checkNotNull(fragment);
            C62082rd c62082rd = (C62082rd) fragment;
            C6HZ c6hzAdx = ((InterfaceC44639Kzy) c62082rd).Adx();
            Object obj = c41910JrZ.A07.get(c6hzAdx);
            if (obj != null || ((reference = (Reference) c41910JrZ.A08.get(c6hzAdx)) != null && (obj = reference.get()) != null)) {
                Preconditions.checkArgument(C18O.A1W(c62082rd, obj));
            } else {
                C41910JrZ.A02(c62082rd, c41910JrZ);
                C41910JrZ.A01(c62082rd, c41910JrZ);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C42349K4c c42349K4c = this.A04;
        if (c42349K4c != null) {
            C42041JuR c42041JuR = c42349K4c.A11;
            c42041JuR.A0a();
            EnumC39851Ivw enumC39851Ivw = c42041JuR.A0s;
            if (enumC39851Ivw == EnumC39851Ivw.A0Q || enumC39851Ivw == EnumC39851Ivw.A0G) {
                C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
            }
            C41977Jt8 c41977Jt8 = c42349K4c.A1G;
            C6HZ c6hzA04 = c41977Jt8.A04();
            JZM jzmAl3 = c42349K4c.A1L.Al3();
            Iterator it = c41977Jt8.A0A.iterator();
            while (it.hasNext()) {
                ((AbstractC41979JtA) it.next()).A0D(c41977Jt8.A01, c6hzA04, jzmAl3);
            }
            JXB jxb = c42041JuR.A0X;
            if (jxb != null) {
                CircularArtPickerView circularArtPickerView = jxb.A05;
                if (circularArtPickerView != null) {
                    jxb.A01.removeView(circularArtPickerView);
                    jxb.A05 = null;
                }
                View view = jxb.A00;
                if (view != null) {
                    jxb.A01.removeView(view);
                    jxb.A00 = null;
                }
            }
            JXB jxb2 = c42041JuR.A0W;
            if (jxb2 != null) {
                CircularArtPickerView circularArtPickerView2 = jxb2.A05;
                if (circularArtPickerView2 != null) {
                    jxb2.A01.removeView(circularArtPickerView2);
                    jxb2.A05 = null;
                }
                View view2 = jxb2.A00;
                if (view2 != null) {
                    jxb2.A01.removeView(view2);
                    jxb2.A00 = null;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b1  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i;
        C6HV c6hv;
        int iA02 = C0DX.A02(1913883261);
        this.A01 = C18O.A0C().A05(this);
        super.onCreate(bundle);
        C41572Jjo.A00((C41572Jjo) this.A0a.get()).markerPoint(481237970, "fragment_on_create");
        if (this.A0B.A0I.contains(C6HZ.A02)) {
            this.A0T.get();
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            if (!((C49W) C1C7.A05(fbUserSession, 65713)).BYq()) {
                FbUserSession fbUserSession2 = this.A01;
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A0X);
                this.A0W.get();
                AbstractC21079A2c.A01(getContext(), fbUserSession2, fbSharedPreferencesA0Q);
            }
        }
        if (this.A0B.A0I.contains(C6HZ.A03) && this.A0B.A01 != null) {
            MontageFriendsTabMomentsBackgroundCoordinator montageFriendsTabMomentsBackgroundCoordinator = (MontageFriendsTabMomentsBackgroundCoordinator) C1C7.A04(this.A01, 114796);
            this.A0L = montageFriendsTabMomentsBackgroundCoordinator;
            HighlightsMomentData highlightsMomentData = this.A0B.A01;
            C24750yX.A0G(highlightsMomentData, 0);
            montageFriendsTabMomentsBackgroundCoordinator.A02 = highlightsMomentData;
            montageFriendsTabMomentsBackgroundCoordinator.A03 = (List) MontageFriendsTabMomentsBackgroundCoordinator.A04.get(highlightsMomentData.A0F);
        }
        C6HV c6hv2 = this.A0A;
        C24750yX.A0G(c6hv2, 0);
        C6HV c6hv3 = C6HV.A1A;
        if (c6hv2 == c6hv3 || c6hv2 == (c6hv = C6HV.A18)) {
            MontageComposerFragmentParams montageComposerFragmentParams = this.A0B;
            this.A09 = montageComposerFragmentParams.A0B;
            FbUserSession fbUserSession3 = this.A01;
            ThreadKey threadKey = montageComposerFragmentParams.A05;
            if (threadKey != null) {
                LiveData liveDataAU8 = ((E9N) this.A0R.get()).AU8(fbUserSession3, threadKey);
                this.A00 = liveDataAU8;
                liveDataAU8.observe(this, new C188438uU(this, 5));
            }
            i = -1586263327;
        } else {
            C6HV c6hv4 = this.A0B.A0E;
            C24750yX.A0G(c6hv4, 0);
            if (c6hv4 == c6hv3 || c6hv4 == c6hv) {
                i = 994207081;
            }
        }
        C0DX.A08(i, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0040  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        Window window;
        int iA02 = C0DX.A02(-303268821);
        C41572Jjo c41572Jjo = (C41572Jjo) this.A0a.get();
        AnonymousClass066.A00(this.A01);
        C41572Jjo.A00(c41572Jjo).markerPoint(481237970, "fragment_on_create_view");
        if (A1N()) {
            Window window2 = A1J().getWindow();
            AnonymousClass066.A01(window2, "getHostingActivity().getWindow() should not be null");
            z = AbstractC40450JEt.A00(window2.getDecorView());
        }
        this.A0E = z;
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.addFlags(EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
            window.clearFlags(2);
            window.setSoftInputMode(16);
            if (!this.A0E) {
                window.addFlags(67109120);
            }
            AbstractC43371vR.A00(window, this.A0E ? 4352 : 5381);
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e047f, viewGroup, false);
        C0DX.A08(1020766883, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        C37229Hkt c37229Hkt;
        int iA02 = C0DX.A02(-290234986);
        C42349K4c c42349K4c = this.A04;
        if (c42349K4c != null) {
            C42041JuR c42041JuR = c42349K4c.A11;
            TextStylesLayout textStylesLayout = c42041JuR.A0p;
            if (textStylesLayout != null) {
                HU6 hu6 = textStylesLayout.A06;
                if (hu6 != null) {
                    hu6.A03();
                    textStylesLayout.A06 = null;
                }
                InterfaceC880948m interfaceC880948m = ((JTQ) textStylesLayout.A0D.get()).A01;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
            }
            C39192IiH c39192IiH = c42041JuR.A0m;
            if (c39192IiH != null && (c37229Hkt = c39192IiH.A01) != null) {
                ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = c37229Hkt.A00;
                if (viewOnTouchListenerC37125Hiw == null) {
                    C24750yX.A0O("doodleDrawable");
                    throw C0RU.createAndThrow();
                }
                C2D2.A04(viewOnTouchListenerC37125Hiw.A01);
                viewOnTouchListenerC37125Hiw.A01 = null;
            }
            C41707JmA c41707JmA = c42041JuR.A0U;
            if (c41707JmA != null) {
                C2D2.A04(c41707JmA.A0B);
                C2D2.A04(c41707JmA.A0A);
            }
            MentionSuggestionView mentionSuggestionView = c42041JuR.A0d;
            if (mentionSuggestionView != null) {
                HU6 hu62 = mentionSuggestionView.A08;
                if (hu62 != null) {
                    hu62.A03();
                }
                mentionSuggestionView.A08 = null;
            }
            c42041JuR.A0d();
            CanvasEditorView canvasEditorView = c42349K4c.A1J;
            InterfaceC44619Kzd interfaceC44619Kzd = canvasEditorView.A02;
            if (interfaceC44619Kzd != null) {
                interfaceC44619Kzd.destroy();
            }
            InterfaceC44619Kzd interfaceC44619Kzd2 = canvasEditorView.A03;
            if (interfaceC44619Kzd2 != null) {
                interfaceC44619Kzd2.destroy();
            }
            AbstractC93754aD.A13(AbstractC93734aB.A0B(canvasEditorView));
            InterfaceC44616Kza interfaceC44616Kza = canvasEditorView.A05;
            if (interfaceC44616Kza != null) {
                interfaceC44616Kza.DDD();
            }
            InterfaceC44616Kza interfaceC44616Kza2 = canvasEditorView.A05;
            if (interfaceC44616Kza2 != null) {
                interfaceC44616Kza2.DGX();
            }
            C41977Jt8 c41977Jt8 = c42349K4c.A1G;
            if (c41977Jt8 != null) {
                Iterator it = c41977Jt8.A0A.iterator();
                while (it.hasNext()) {
                    ((AbstractC41979JtA) it.next()).A0A();
                }
            }
            C53779Qay c53779Qay = c42349K4c.A1I;
            if (c53779Qay != null) {
                c53779Qay.A02();
                c42349K4c.A1I = null;
            }
            ((C470925g) c42349K4c.A17.A01.get()).A00();
            ((AbstractC186918qp) c42349K4c.A0W.get()).A00.markerEnd(5505192, (short) 4);
            if (c42349K4c.A0b.get() != null) {
                C42349K4c.A0A(c42349K4c);
            }
            C42347K4a c42347K4a = c42349K4c.A19;
            C53779Qay c53779Qay2 = c42347K4a.A0A;
            if (c53779Qay2 != null) {
                c53779Qay2.A02();
                c42347K4a.A0A = null;
            }
            ((KDB) C273418w.A0D(c42349K4c.A1L.A03)).A00 = null;
            C42349K4c.A08(c42349K4c);
        }
        A09();
        super.onDestroy();
        LiveData liveData = this.A00;
        if (liveData != null) {
            liveData.removeObservers(this);
        }
        C41910JrZ c41910JrZ = this.A0J;
        c41910JrZ.A07.clear();
        c41910JrZ.A08.clear();
        C0DX.A08(1346138358, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1160382558);
        super.onDestroyView();
        if (this.A0I != null) {
            C0M4 c0m4 = this.A0b;
            if (c0m4.get() != null) {
                C40265J7g c40265J7g = (C40265J7g) c0m4.get();
                InterfaceC44267Kto interfaceC44267Kto = this.A0I;
                C24750yX.A0G(interfaceC44267Kto, 0);
                c40265J7g.A07.remove(interfaceC44267Kto);
            }
        }
        C0DX.A08(-989624578, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        C52829Pu8 c52829Pu8;
        KD5 kd5;
        EffectItem effectItem;
        int iA02 = C0DX.A02(849971002);
        super.onPause();
        this.A0F = false;
        A08();
        C42349K4c c42349K4c = this.A04;
        KDA kda = c42349K4c.A1L;
        if (!kda.BYH() && (effectItem = (kd5 = kda.A0K).A0E) != null) {
            KD5.A05(kd5.A03, kd5, effectItem.A01());
        }
        C53779Qay c53779Qay = c42349K4c.A1I;
        if (c53779Qay != null && (c52829Pu8 = c53779Qay.A09) != null) {
            c52829Pu8.A00();
        }
        IZN izn = c42349K4c.A18.A03;
        if (izn != null && ((AbstractC41979JtA) izn).A05.A02.A0B.A0F) {
            IZN.A00(((AbstractC41979JtA) izn).A04, izn.A01, izn);
            CaptureButton captureButton = izn.A0B;
            if (captureButton != null) {
                captureButton.A05();
            }
        }
        boolean z = kda.A0W.A01;
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        if (montageComposerFragment.A03 != null) {
            c42349K4c.A0v.get();
            FbUserSession fbUserSession = c42349K4c.A06;
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323023754841842L)) {
                c42349K4c.A0x.get();
                long jA0x = montageComposerFragment.A03.A0i.A0x();
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 65700);
                Integer numValueOf = Integer.valueOf(z ? 1 : 0);
                C159097d4 c159097d4 = new MailboxCallback() { // from class: X.7d4
                    @Override // com.facebook.msys.mca.MailboxCallback
                    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                    }
                };
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                int iA00 = AbstractC62092re.A00(c159097d4, c1070751eA07, "runTamClientThreadUpdateEphemeralMediaStatus");
                C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C56267RzJ(iA00, 4, jA0x, mailboxFeature, numValueOf, c1070751eA07), false), iA00);
            }
        }
        c42349K4c.A11.A0b();
        if (this.A04.A0c() || ((C81463qK) this.A0Z.get()).A07()) {
            C40265J7g c40265J7g = (C40265J7g) this.A0b.get();
            if (c40265J7g.A08) {
                c40265J7g.A08 = false;
                c40265J7g.A05.disable();
                c40265J7g.A00.unregisterComponentCallbacks(c40265J7g.A06);
            }
        }
        C131666Hs c131666Hs = (C131666Hs) this.A0e.get();
        FbUserSession fbUserSession2 = this.A01;
        AnonymousClass066.A00(fbUserSession2);
        c131666Hs.A00(getContext() != null ? getContext() : FbInjector.A00(), fbUserSession2, this.A0B.A06, false);
        C0DX.A08(1057652507, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        C52829Pu8 c52829Pu8;
        C53916QiY c53916QiY;
        R2F r2f;
        int iA02 = C0DX.A02(679090055);
        super.onResume();
        this.A0F = true;
        boolean zA0c = this.A04.A0c();
        if ((!zA0c || !this.A04.A1L.BYH()) && this.A0B.A0I.contains(C6HZ.A02)) {
            this.A0M = 1;
            A0A(this);
        }
        C42349K4c c42349K4c = this.A04;
        c42349K4c.A1f = AbstractC21079A2c.A02(c42349K4c.A1D.A0A, c42349K4c.A1W, c42349K4c.A12.A00);
        A08();
        Dialog dialog = this.mDialog;
        if (dialog != null && dialog.getWindow() != null) {
            Window window = this.mDialog.getWindow();
            int i = this.A0E ? 4352 : 5381;
            C24750yX.A0G(window, 0);
            AbstractC43371vR.A00(window, i);
        }
        C42349K4c c42349K4c2 = this.A04;
        if (((AbstractC37789HxV) c42349K4c2.A14.A03()).A05) {
            KDA kda = c42349K4c2.A1L;
            if (kda.BYH()) {
                KDA kda2 = c42349K4c2.A1L;
                if (kda2.BYH() || kda2.A06.A05.equals(EnumC131556Ha.A07) || kda2.A0P.A0D || c42349K4c2.A1G.A04() == C6HZ.A03) {
                    c42349K4c2.A1P.A00 = 0;
                }
            } else {
                KD5 kd5 = kda.A0K;
                if (kd5.A0E != null) {
                    kd5.A01 = SystemClock.elapsedRealtime();
                }
                kda.A03();
            }
        }
        C42041JuR c42041JuR = c42349K4c2.A11;
        C4GG it = c42041JuR.A0n.A03(PhotoLayer.class).iterator();
        while (it.hasNext()) {
            PhotoLayer photoLayer = (PhotoLayer) ((Layer) it.next());
            photoLayer.A03(true);
            photoLayer.A0A = true;
            ((C38795IaA) c42041JuR.A0o.A0I(photoLayer)).A0K();
        }
        if (C42041JuR.A02(c42041JuR) != null) {
            c42041JuR.A0Q.A00.A00();
        }
        C53779Qay c53779Qay = c42349K4c2.A1I;
        if (c53779Qay != null && (c52829Pu8 = c53779Qay.A09) != null && (r2f = (c53916QiY = c52829Pu8.A03).A04) != null) {
            c53916QiY.A0R = true;
            r2f.resume();
        }
        JTP.A00(c42349K4c2.A17);
        if (zA0c || ((C81463qK) this.A0Z.get()).A07()) {
            ((C40265J7g) this.A0b.get()).A00();
        }
        C0DX.A08(-542834250, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        MediaResource mediaResource;
        bundle.putString(AbstractC36434HSp.A00(77), this.A0N);
        super.onSaveInstanceState(bundle);
        C42349K4c c42349K4c = this.A04;
        if (c42349K4c != null) {
            KDA kda = c42349K4c.A1L;
            if (kda.A0H.A02.BNr().getVisibility() != 0 || (mediaResource = kda.A0J.A0I) == null) {
                return;
            }
            bundle.putParcelable("last_opened_media_resource", mediaResource);
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1088550090);
        super.onStart();
        C131666Hs c131666Hs = (C131666Hs) this.A0e.get();
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        c131666Hs.A00(getContext() != null ? getContext() : FbInjector.A00(), fbUserSession, this.A0B.A06, true);
        C0DX.A08(-298058693, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(162079722);
        C42349K4c c42349K4c = this.A04;
        if (c42349K4c != null) {
            ((C470925g) c42349K4c.A17.A01.get()).A00();
        }
        super.onStop();
        C0DX.A08(-1479613056, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x1208 A[Catch: all -> 0x14a7, TryCatch #2 {all -> 0x14a7, blocks: (B:15:0x00bd, B:17:0x0364, B:20:0x0372, B:22:0x03e9, B:23:0x03ee, B:25:0x042c, B:26:0x043a, B:31:0x05fa, B:33:0x08c6, B:34:0x08c9, B:38:0x0b3e, B:39:0x0b42, B:43:0x0b5a, B:44:0x0b5e, B:46:0x0c1d, B:48:0x0c21, B:50:0x0d13, B:51:0x0d1c, B:52:0x0d3f, B:54:0x0d45, B:56:0x0d51, B:61:0x0d5b, B:63:0x0d67, B:68:0x0d71, B:70:0x0d8b, B:71:0x0d92, B:73:0x0e09, B:82:0x0ed5, B:84:0x0ee6, B:85:0x0eed, B:86:0x0eff, B:88:0x0f24, B:90:0x0f2a, B:91:0x0f3d, B:92:0x0f55, B:94:0x0f5b, B:98:0x0f88, B:100:0x0fcb, B:102:0x1112, B:104:0x111f, B:106:0x1194, B:108:0x11d9, B:110:0x11e7, B:112:0x11f1, B:114:0x11fc, B:116:0x1208, B:117:0x1221, B:207:0x14a6, B:95:0x0f67, B:97:0x0f78, B:206:0x14a3, B:27:0x0477, B:29:0x05bb, B:30:0x05e5, B:72:0x0dd7, B:74:0x0e4d, B:78:0x0e84, B:80:0x0e8a, B:81:0x0eab, B:99:0x0f8e, B:101:0x0fdb, B:105:0x1156, B:107:0x11b4, B:77:0x0e7e), top: B:215:0x00bd, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x12af  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x12c8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1300  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x1324  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x1343  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x13b8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x13d8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x13de  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x13ed  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x140c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x1493  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0f5b A[Catch: all -> 0x14a7, LOOP:0: B:92:0x0f55->B:94:0x0f5b, LOOP_END, TryCatch #2 {all -> 0x14a7, blocks: (B:15:0x00bd, B:17:0x0364, B:20:0x0372, B:22:0x03e9, B:23:0x03ee, B:25:0x042c, B:26:0x043a, B:31:0x05fa, B:33:0x08c6, B:34:0x08c9, B:38:0x0b3e, B:39:0x0b42, B:43:0x0b5a, B:44:0x0b5e, B:46:0x0c1d, B:48:0x0c21, B:50:0x0d13, B:51:0x0d1c, B:52:0x0d3f, B:54:0x0d45, B:56:0x0d51, B:61:0x0d5b, B:63:0x0d67, B:68:0x0d71, B:70:0x0d8b, B:71:0x0d92, B:73:0x0e09, B:82:0x0ed5, B:84:0x0ee6, B:85:0x0eed, B:86:0x0eff, B:88:0x0f24, B:90:0x0f2a, B:91:0x0f3d, B:92:0x0f55, B:94:0x0f5b, B:98:0x0f88, B:100:0x0fcb, B:102:0x1112, B:104:0x111f, B:106:0x1194, B:108:0x11d9, B:110:0x11e7, B:112:0x11f1, B:114:0x11fc, B:116:0x1208, B:117:0x1221, B:207:0x14a6, B:95:0x0f67, B:97:0x0f78, B:206:0x14a3, B:27:0x0477, B:29:0x05bb, B:30:0x05e5, B:72:0x0dd7, B:74:0x0e4d, B:78:0x0e84, B:80:0x0e8a, B:81:0x0eab, B:99:0x0f8e, B:101:0x0fdb, B:105:0x1156, B:107:0x11b4, B:77:0x0e7e), top: B:215:0x00bd, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r0v516, types: [X.JMq] */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        int i;
        boolean z2;
        HighlightsMomentData highlightsMomentData;
        C4GG it;
        MediaResource mediaResource;
        int i2;
        C6HV c6hv;
        C5VO c5vo;
        boolean z3;
        C42349K4c c42349K4c;
        C157197Yt c157197Yt;
        C42349K4c c42349K4c2;
        C42349K4c c42349K4c3;
        ViewStub viewStub;
        View viewFindViewById;
        InterfaceC872444a interfaceC872444aA04;
        MontageMusicSticker montageMusicSticker;
        MusicData musicData;
        super.onViewCreated(view, bundle);
        C0M4 c0m4 = this.A0a;
        C41572Jjo.A00((C41572Jjo) c0m4.get()).markerPoint(481237970, "fragment_on_view_created");
        ((C40913JXq) this.A0U.get()).A00(this.A0A, this.A0N, "enter_montage");
        C41910JrZ c41910JrZ = this.A0J;
        EnumC131566Hd enumC131566Hd = EnumC131566Hd.A03;
        AbstractC37789HxV abstractC37789HxV = (AbstractC37789HxV) c41910JrZ.A03();
        FbUserSession fbUserSessionA05 = C18O.A0C().A05(this);
        C23101Ax8 c23101Ax8 = (C23101Ax8) new ViewModelProvider(this, C23101Ax8.A02).get(C23101Ax8.class);
        this.A0K = c23101Ax8;
        MontageFeedbackOverlay montageFeedbackOverlay = this.A0B.A0F;
        if (montageFeedbackOverlay != null && (montageMusicSticker = montageFeedbackOverlay.A08) != null && (musicData = montageMusicSticker.A05) != null) {
            c23101Ax8.A01.A00(montageMusicSticker, musicData);
        }
        C4MP c4mp = (C4MP) this.A0Y.get();
        C41910JrZ c41910JrZ2 = this.A0J;
        Context context = getContext();
        JY3 jy3 = abstractC37789HxV.A0A;
        JNK jnk = abstractC37789HxV.A0C;
        JNL jnl = abstractC37789HxV.A0D;
        JNM jnm = abstractC37789HxV.A0E;
        String str = this.A0N;
        MontageComposerFragmentParams montageComposerFragmentParams = this.A0B;
        MediaResource mediaResource2 = montageComposerFragmentParams.A0G;
        if (mediaResource2 != null) {
            z = mediaResource2.A0Q == EnumC113715Vc.A04;
        }
        C23961BSy c23961BSy = new C23961BSy(z, 5);
        C23961BSy c23961BSy2 = new C23961BSy(montageComposerFragmentParams.A0X, 6);
        C23101Ax8 c23101Ax82 = this.A0K;
        MediaPickerEnvironment mediaPickerEnvironment = montageComposerFragmentParams.A02;
        Function0 function0 = montageComposerFragmentParams.A0S;
        AbstractC272018e.A0F(c4mp);
        try {
            final C42349K4c c42349K4c4 = new C42349K4c();
            c42349K4c4.A0A = C271818c.A00(16424);
            c42349K4c4.A0H = C271818c.A00(98397);
            c42349K4c4.A0O = C271818c.A00(66230);
            c42349K4c4.A0J = C271818c.A00(16397);
            c42349K4c4.A0t = C271818c.A00(16434);
            c42349K4c4.A0Y = C271918d.A00(114873);
            c42349K4c4.A0k = C271918d.A00(114874);
            c42349K4c4.A0W = C271918d.A00(100811);
            c42349K4c4.A0g = C271918d.A00(100816);
            c42349K4c4.A0b = C271818c.A00(100815);
            c42349K4c4.A0V = C271918d.A00(100817);
            c42349K4c4.A0P = C271918d.A00(100982);
            c42349K4c4.A0F = C271918d.A00(114808);
            c42349K4c4.A0e = C271818c.A00(100976);
            c42349K4c4.A0z = C271918d.A00(115652);
            C271918d c271918dA00 = C271918d.A00(83179);
            c42349K4c4.A0Z = c271918dA00;
            c42349K4c4.A0l = C271818c.A00(98435);
            c42349K4c4.A0d = C271918d.A00(100813);
            c42349K4c4.A0i = C271918d.A00(100805);
            c42349K4c4.A0G = C271918d.A00(68202);
            c42349K4c4.A0S = C271818c.A00(16759);
            c42349K4c4.A0j = C271818c.A00(100655);
            c42349K4c4.A0Q = C271918d.A00(99526);
            c42349K4c4.A0E = C271918d.A00(114868);
            c42349K4c4.A0p = C271818c.A00(131141);
            c42349K4c4.A0y = C271918d.A00(65780);
            c42349K4c4.A0X = C271818c.A00(114795);
            c42349K4c4.A0n = C271818c.A00(114892);
            c42349K4c4.A0I = C271818c.A00(65727);
            c42349K4c4.A0u = C271818c.A00(101089);
            c42349K4c4.A0q = C271818c.A00(3);
            c42349K4c4.A0B = C271918d.A00(82889);
            c42349K4c4.A0o = C271818c.A00(32821);
            c42349K4c4.A08 = C271918d.A00(69308);
            c42349K4c4.A0N = C271918d.A00(114870);
            c42349K4c4.A0h = C271918d.A00(100031);
            C271918d c271918dA002 = C271918d.A00(114872);
            c42349K4c4.A0a = c271918dA002;
            c42349K4c4.A0r = C271918d.A00(69417);
            c42349K4c4.A0w = C271918d.A00(66089);
            c42349K4c4.A0x = C271918d.A00(148035);
            c42349K4c4.A0U = C271918d.A00(101102);
            c42349K4c4.A09 = C271918d.A00(68401);
            c42349K4c4.A0D = AbstractC93744aC.A0H();
            C271818c c271818cA00 = C271818c.A00(69506);
            c42349K4c4.A0K = c271818cA00;
            c42349K4c4.A0v = C271818c.A00(69337);
            c42349K4c4.A0m = C271818c.A00(100185);
            c42349K4c4.A1h = false;
            c42349K4c4.A1X = EnumC113715Vc.A03;
            c42349K4c4.A1i = false;
            c42349K4c4.A0M = C271918d.A00(82888);
            c42349K4c4.A0L = C271918d.A00(82121);
            c42349K4c4.A0C = C271918d.A00(65947);
            c42349K4c4.A0R = C271918d.A00(100435);
            c42349K4c4.A06 = fbUserSessionA05;
            c42349K4c4.A1T = c23101Ax82;
            C51p c51p = (C51p) AbstractC272018e.A05(49243);
            Executor executor = (Executor) C272118f.A01(16398);
            HTL htl = (HTL) AbstractC272018e.A05(578);
            HTL htl2 = (HTL) AbstractC272018e.A05(579);
            HTL htl3 = (HTL) AbstractC272018e.A05(581);
            HTL htl4 = (HTL) AbstractC272018e.A05(582);
            HTL htl5 = (HTL) AbstractC272018e.A05(583);
            J28 j28 = (J28) C272118f.A01(114889);
            EGk eGk = (EGk) AbstractC272018e.A07(context, 101168);
            AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_injected");
            c42349K4c4.A0c = AbstractC93734aB.A0L(fbUserSessionA05, 114796);
            c42349K4c4.A1e = new HTV(context, c42349K4c4, 5);
            c42349K4c4.A0s = new C27801Bb(context, 49494);
            c42349K4c4.A0f = C271918d.A00(100971);
            C272118f.A01(114877);
            C6HV c6hv2 = this.A0A;
            if (c6hv2 != null) {
                i = C6HV.A00.A08(c6hv2) ? 114875 : 114876;
            }
            c42349K4c4.A0T = C273518x.A00(i);
            Preconditions.checkNotNull(c41910JrZ2);
            c42349K4c4.A14 = c41910JrZ2;
            c42349K4c4.A1D = this;
            View view2 = this.mView;
            Preconditions.checkNotNull(view2);
            ViewGroup viewGroup = (ViewGroup) view2;
            c42349K4c4.A03 = viewGroup;
            c42349K4c4.A01 = context;
            c42349K4c4.A1a = AbstractC40711qG.A00(context);
            c42349K4c4.A1d = executor;
            c42349K4c4.A1V = (C57792iM) C1C7.A04(fbUserSessionA05, 99543);
            c42349K4c4.A12 = j28;
            InterfaceC165107nL interfaceC165107nLA01 = c51p.A01(this);
            c42349K4c4.A1W = interfaceC165107nLA01;
            c42349K4c4.A07 = ((C186188pa) AbstractC93744aC.A0a(65538)).A00(context);
            c42349K4c4.A1Q = C7XX.A00(fbUserSessionA05);
            c42349K4c4.A1R = JYW.A00(fbUserSessionA05);
            c42349K4c4.A1O = jy3;
            jy3.A04.add(new IZY(c42349K4c4));
            c42349K4c4.A1P = jnk;
            c42349K4c4.A1b = str;
            c42349K4c4.A1A = new C40647JMp(c42349K4c4);
            if (this.mDialog == null) {
                viewGroup.setEnabled(true);
            }
            AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_media_editing_before_create");
            ViewGroup viewGroup2 = (ViewGroup) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0752);
            c42349K4c4.A04 = viewGroup2;
            CanvasEditorView canvasEditorView = (CanvasEditorView) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0751);
            c42349K4c4.A1J = canvasEditorView;
            canvasEditorView.A0D = this.A0A;
            canvasEditorView.A0G = str;
            if (((C81463qK) c42349K4c4.A0Z.get()).A0B(c42349K4c4.A06, c42349K4c4.A1D.A0A)) {
                c42349K4c4.A03.getViewTreeObserver().addOnPreDrawListener(new K12(context, c42349K4c4));
            }
            c42349K4c4.A1Z = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b123b));
            c42349K4c4.A1S = c23101Ax82;
            ViewGroup viewGroup3 = canvasEditorView.A0M;
            FbImageView fbImageView = canvasEditorView.A0V;
            GuidelinesOverlayView guidelinesOverlayView = canvasEditorView.A0U;
            C43961wV c43961wV = canvasEditorView.A0X;
            C43961wV c43961wV2 = canvasEditorView.A0c;
            C43961wV c43961wV3 = canvasEditorView.A0W;
            C43961wV c43961wV4 = canvasEditorView.A0a;
            C43961wV c43961wV5 = canvasEditorView.A0b;
            C6HV c6hv3 = this.A0A;
            getChildFragmentManager();
            HighlightsMomentData highlightsMomentData2 = this.A0B.A01;
            AbstractC272018e.A0F(htl);
            try {
                C42041JuR c42041JuR = new C42041JuR();
                c42041JuR.A0Z = (JE3) AbstractC272018e.A05(114786);
                c42041JuR.A0L = C271818c.A00(65727);
                c42041JuR.A0g = (C1079354x) AbstractC272018e.A05(100813);
                c42041JuR.A0M = C271818c.A00(100815);
                c42041JuR.A0Y = (C41094Jc3) AbstractC272018e.A05(114787);
                c42041JuR.A0b = (C81463qK) AbstractC272018e.A05(83179);
                c42041JuR.A0N = C271818c.A00(101089);
                c42041JuR.A0K = C271918d.A00(147831);
                c42041JuR.A0s = EnumC39851Ivw.A0I;
                c42041JuR.A0t = null;
                c42041JuR.A05 = -1;
                c42041JuR.A06 = -1;
                c42041JuR.A10 = false;
                c42041JuR.A09 = 0;
                c42041JuR.A08 = 0;
                c42041JuR.A04 = 0.0f;
                c42041JuR.A02 = 0.0f;
                c42041JuR.A03 = 0.0f;
                c42041JuR.A01 = 0.0f;
                c42041JuR.A00 = 0.0f;
                c42041JuR.A07 = 0;
                c42041JuR.A0A = context;
                c42041JuR.A0I = (HTL) AbstractC272018e.A05(538);
                c42041JuR.A0J = (HTL) AbstractC272018e.A05(531);
                GQP gqp = (GQP) AbstractC272018e.A05(100766);
                C41879Jqz c41879Jqz = (C41879Jqz) AbstractC272018e.A05(114838);
                C41718JmO c41718JmO = (C41718JmO) AbstractC272018e.A05(114788);
                c42041JuR.A0E = viewGroup2;
                c42041JuR.A0a = canvasEditorView;
                c42041JuR.A0F = viewGroup3;
                c42041JuR.A0D = fbImageView;
                c42041JuR.A0c = guidelinesOverlayView;
                c42041JuR.A0w = c43961wV;
                c42041JuR.A0y = c43961wV2;
                c42041JuR.A0v = c43961wV3;
                c42041JuR.A0x = c43961wV4;
                c42041JuR.A0z = c43961wV5;
                c42041JuR.A0j = gqp;
                c42041JuR.A0k = c41879Jqz;
                c42041JuR.A0i = c41718JmO;
                c42041JuR.A0e = c6hv3;
                c42041JuR.A0B = canvasEditorView.getResources();
                c42041JuR.A0G = fbUserSessionA05;
                c42041JuR.A0O = highlightsMomentData2;
                c42041JuR.A0f = c23101Ax82;
                c42041JuR.A0H = (C84553wO) C28231Dh.A01(canvasEditorView.getContext(), 67679);
                c41718JmO.A02 = new KDS(c42041JuR);
                c42041JuR.A0q = new C42582KDc(c42041JuR);
                C40994JaO c40994JaO = new C40994JaO();
                c42041JuR.A0n = c40994JaO;
                HTL htl6 = c42041JuR.A0J;
                FbUserSession fbUserSession = c42041JuR.A0G;
                C42348K4b c42348K4bA0r = htl6.A0r(c42041JuR.A0a, c42041JuR.A0F, fbUserSession, c40994JaO);
                c42041JuR.A0o = c42348K4bA0r;
                c42348K4bA0r.A0Q = new C40911JXo(c42041JuR);
                c42348K4bA0r.A04 = c42041JuR.A0B.getDimensionPixelSize(C01882._name_removed__res_0x7f190067);
                c42041JuR.A0o.A0N(fbUserSession);
                c42041JuR.A0a.A00 = new C40621JLp(c42041JuR);
                C42348K4b c42348K4b = c42041JuR.A0o;
                c42348K4b.A0A = fbImageView;
                c42348K4b.A0T = guidelinesOverlayView;
                c42348K4b.A0R = new C40781JSa(fbImageView, c42041JuR, guidelinesOverlayView);
                CanvasEditorView canvasEditorView2 = c42041JuR.A0a;
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(AbstractC93734aB.A0B(canvasEditorView2), 65552));
                if (canvasEditorView2.A01 == null) {
                    View viewA02 = AbstractC07540Bh.A02(canvasEditorView2, R.id._name_removed__res_0x7f0b0f32);
                    C24750yX.A0K(viewA02, "null cannot be cast to non-null type com.facebook.litho.LithoView");
                    LithoView lithoView = (LithoView) viewA02;
                    C24750yX.A0G(lithoView, 1);
                    JAX jax = new JAX();
                    jax.A00 = lithoView;
                    jax.A04 = PlayerOrigin.A0P;
                    jax.A01 = new InterfaceC44276Ktx() { // from class: X.7cW
                        @Override // p000X.InterfaceC44276Ktx
                        public final void Csy(long j, long j2) {
                        }
                    };
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    canvasEditorView2.A01 = jax;
                    canvasEditorView2.A0Z();
                }
                JAX jax2 = canvasEditorView2.A01;
                Preconditions.checkNotNull(jax2);
                C24750yX.A0G(jax2, 1);
                J24 j24 = new J24();
                j24.A00 = jax2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42041JuR.A0Q = j24;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c42349K4c4.A11 = c42041JuR;
                c42041JuR.A0T = new JYV(c42349K4c4);
                c42041JuR.A0S = new JVU(c42349K4c4);
                AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_environment_before_create");
                C40903JXg c40903JXg = new C40903JXg(c42349K4c4);
                c42349K4c4.A1C = c40903JXg;
                canvasEditorView.A08 = c40903JXg;
                C40653JMv c40653JMv = new C40653JMv(c42349K4c4);
                QMT qmt = new QMT(c42349K4c4);
                JVS jvs = new JVS(c42349K4c4);
                JVW jvw = new JVW(c42349K4c4);
                JVV jvv = new JVV(c42349K4c4);
                CallerContext callerContext = C42349K4c.A1j;
                C40904JXh c40904JXh = new C40904JXh(c42349K4c4);
                C40656JMy c40656JMy = new C40656JMy(c42349K4c4);
                JVX jvx = new JVX(c42349K4c4);
                JVT jvt = new JVT(c42349K4c4);
                C40651JMt c40651JMt = new C40651JMt(c42349K4c4);
                ThreadKey threadKey = this.A0B.A05;
                C6HV c6hv4 = this.A0A;
                AbstractC93744aC.A1L(viewGroup, 1, jnl);
                C24750yX.A0G(jnm, 11);
                C24750yX.A0G(callerContext, 13);
                C24750yX.A0G(executor, 14);
                C24750yX.A0G(context, 19);
                C24750yX.A0G(fbUserSessionA05, 21);
                C24750yX.A0G(c6hv4, 24);
                KDA kda = new KDA();
                kda.A02 = fbUserSessionA05;
                kda.A03 = C273318u.A00(114879);
                AbstractC272018e.A05(147850);
                AbstractC272018e.A05(147860);
                AbstractC272018e.A05(147857);
                AbstractC272018e.A05(164200);
                AbstractC272018e.A05(164090);
                AbstractC272018e.A05(147858);
                AbstractC272018e.A05(164089);
                AbstractC272018e.A05(147854);
                AbstractC272018e.A05(164197);
                AbstractC272018e.A05(164196);
                AbstractC272018e.A05(164198);
                AbstractC272018e.A05(164199);
                AbstractC272018e.A05(147861);
                AbstractC272018e.A05(147855);
                AbstractC272018e.A05(147859);
                AbstractC272018e.A05(114880);
                AbstractC272018e.A05(147862);
                AbstractC272018e.A05(147853);
                AbstractC272018e.A05(147852);
                AbstractC272018e.A05(164171);
                AbstractC272018e.A05(164172);
                AbstractC272018e.A05(164174);
                AbstractC272018e.A05(147851);
                AbstractC272018e.A05(147856);
                AbstractC272018e.A05(147863);
                AbstractC272018e.A05(164173);
                boolean zA00 = ((C131626Ho) C272118f.A01(69506)).A00(fbUserSessionA05);
                C41951JsL c41951JsL = (C41951JsL) AbstractC272018e.A05(114808);
                J2D j2d = new J2D();
                j2d.A00 = viewGroup;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0V = j2d;
                J2C j2c = new J2C();
                j2c.A00 = c40903JXg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0D = j2c;
                C7PA c7pa = new C7PA();
                c7pa.A00 = c40653JMv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0M = c7pa;
                C158807cb c158807cb = new C158807cb();
                c158807cb.A00 = c42041JuR;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0I = c158807cb;
                C42579KCz c42579KCz = new C42579KCz();
                c42579KCz.A00 = context;
                c42579KCz.A07 = kda;
                c42579KCz.A08 = kda;
                c42579KCz.A02 = fbUserSessionA05;
                c42579KCz.A05 = C273518x.A00(16421);
                c42579KCz.A04 = C273518x.A00(16406);
                c42579KCz.A06 = ((HTL) AbstractC272018e.A07(context, 502)).A0j(context, fbUserSessionA05);
                c42579KCz.A03 = C273318u.A01(context, 100770);
                c42579KCz.A01 = kda.A0V.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A07 = c42579KCz;
                KD5 kd5 = new KD5();
                kd5.A02 = context;
                kd5.A03 = fbUserSessionA05;
                kd5.A05 = C273318u.A01(context, 114873);
                kd5.A07 = C273318u.A01(context, 16396);
                kd5.A06 = C273518x.A00(16421);
                kd5.A04 = C273518x.A00(16406);
                kd5.A09 = qmt;
                C40903JXg c40903JXg2 = kda.A0D.A00;
                kd5.A08 = c40903JXg2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0K = kd5;
                C42578KCy c42578KCy = new C42578KCy();
                c42578KCy.A01 = jvs;
                c42578KCy.A00 = kda.A0I.A00;
                c42578KCy.A04 = kda;
                c42578KCy.A02 = c40903JXg2;
                c42578KCy.A03 = kda.A0M.A00;
                c42578KCy.A05 = c40903JXg2.A00.A1D.A0B.A07;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A06 = c42578KCy;
                KD9 kd9 = new KD9();
                kd9.A0K = jvw;
                kd9.A0L = canvasEditorView;
                kd9.A07 = this;
                kd9.A0M = kda;
                kd9.A05 = context;
                kd9.A08 = fbUserSessionA05;
                kd9.A0B = C273318u.A01(context, 82889);
                kd9.A0D = C273518x.A00(65727);
                kd9.A0E = C273318u.A01(context, 83179);
                kd9.A0G = C273518x.A00(67301);
                kd9.A0F = C273518x.A00(32821);
                kd9.A0H = C273518x.A00(16398);
                kd9.A0C = C273518x.A00(16397);
                ListenableFuture listenableFuture = C1FJ.A01;
                C24750yX.A0C(listenableFuture);
                kd9.A0R = listenableFuture;
                kd9.A0J = kda.A0D.A00;
                kd9.A0S = KD9.A0c;
                kd9.A0P = C5VV.A04;
                kd9.A0N = EnumC131556Ha.A08;
                kd9.A0W = AnonymousClass001.A0t();
                ViewTreeObserverOnGlobalLayoutListenerC42265K0w viewTreeObserverOnGlobalLayoutListenerC42265K0w = new ViewTreeObserverOnGlobalLayoutListenerC42265K0w(kd9, 1);
                CanvasEditorView canvasEditorView3 = kd9.A0L;
                canvasEditorView3.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC36743HcX(viewTreeObserverOnGlobalLayoutListenerC42265K0w, kd9, 0));
                canvasEditorView3.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC42265K0w);
                kd9.A0L.A0B = new C40849JVb(kd9);
                kd9.A0Z = ((C81463qK) C273418w.A0D(kd9.A0E)).A07();
                canvasEditorView.setOnClickListener(new ViewOnClickListenerC36454HTp(kd9, 1));
                JNJ jnj = new JNJ(kd9);
                canvasEditorView.A0A = jnj;
                InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorView.A0V();
                if (interfaceC44619KzdA0V != null) {
                    interfaceC44619KzdA0V.D29(jnj);
                }
                kd9.A0C();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0Q = kd9;
                KD1 kd1 = new KD1();
                kd1.A02 = fbUserSessionA05;
                kd1.A05 = kda;
                kd1.A04 = kda.A0M.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0F = kd1;
                KD0 kd0 = new KD0();
                kd0.A00 = jnl;
                kd0.A01 = jnm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0E = kd0;
                KD2 kd2 = new KD2();
                kd2.A00 = fbUserSessionA05;
                kd2.A03 = kda;
                kd2.A04 = kda;
                kd2.A02 = kda.A0I.A00;
                kd2.A05 = kda;
                kd2.A06 = kda;
                kd2.A01 = C273318u.A00(100813);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0G = kd2;
                C24750yX.A0G(c41951JsL, 5);
                KD3 kd3 = new KD3();
                kd3.A00 = fbUserSessionA05;
                kd3.A02 = kda;
                kd3.A03 = c6hv4;
                kd3.A04 = c41951JsL;
                C42041JuR c42041JuR2 = kda.A0I.A00;
                kd3.A01 = c42041JuR2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0H = kd3;
                J6P j6p = new J6P();
                j6p.A06 = kda;
                j6p.A07 = kda;
                j6p.A08 = kda;
                j6p.A05 = kda;
                j6p.A00 = fbUserSessionA05;
                j6p.A03 = c42041JuR2;
                j6p.A04 = kda.A0D.A00;
                j6p.A01 = C273318u.A01(context, 114873);
                j6p.A02 = C273318u.A00(83179);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0C = j6p;
                KD6 kd6 = new KD6();
                kd6.A00 = fbUserSessionA05;
                kd6.A0A = c6hv4;
                kd6.A08 = kda;
                kd6.A05 = kda.A0I.A00;
                kd6.A09 = kda;
                kd6.A0C = new LinkedHashSet();
                kd6.A07 = jvv;
                kd6.A06 = kda.A0M.A00;
                kd6.A04 = C273318u.A01(context, 101088);
                kd6.A03 = C273518x.A00(101089);
                kd6.A02 = C273518x.A00(114877);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0P = kd6;
                KD4 kd4 = new KD4();
                kd4.A01 = fbUserSessionA05;
                kd4.A00 = context;
                kd4.A02 = callerContext;
                kd4.A0J = executor;
                kd4.A0H = kda;
                kd4.A0F = kda;
                kd4.A0G = kda;
                kd4.A0E = kda;
                kd4.A0D = c40904JXh;
                kd4.A08 = C273318u.A01(context, 114863);
                kd4.A09 = C273518x.A00(114867);
                kd4.A05 = C273518x.A00(66543);
                kd4.A06 = C273318u.A01(context, 83179);
                kd4.A03 = AbstractC29061Hl.A02(fbUserSessionA05, 101167);
                kd4.A07 = C273518x.A00(100976);
                C42041JuR c42041JuR3 = kda.A0I.A00;
                kd4.A0A = c42041JuR3;
                C40903JXg c40903JXg3 = kda.A0D.A00;
                kd4.A0B = c40903JXg3;
                C40653JMv c40653JMv2 = kda.A0M.A00;
                kd4.A0C = c40653JMv2;
                kd4.A04 = C273318u.A00(68007);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0J = kd4;
                KDC kdc = new KDC();
                kdc.A00 = kda;
                kdc.A01 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0T = kdc;
                C7Rx c7Rx = new C7Rx();
                c7Rx.A00 = fbUserSessionA05;
                c7Rx.A03 = kda;
                c7Rx.A05 = kda;
                c7Rx.A04 = kda;
                c7Rx.A01 = c42041JuR3;
                c7Rx.A02 = c40903JXg3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A05 = c7Rx;
                JXK jxk = new JXK();
                jxk.A00 = fbUserSessionA05;
                jxk.A04 = c40656JMy;
                jxk.A03 = c40903JXg3;
                jxk.A02 = c42041JuR3;
                jxk.A08 = kda;
                jxk.A06 = kda;
                jxk.A07 = kda;
                jxk.A09 = kda;
                jxk.A05 = kda;
                jxk.A01 = C273318u.A00(83179);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0R = jxk;
                C41701Jm3 c41701Jm3 = new C41701Jm3();
                c41701Jm3.A00 = fbUserSessionA05;
                c41701Jm3.A06 = kda;
                c41701Jm3.A01 = c42041JuR3;
                c41701Jm3.A07 = kda;
                c41701Jm3.A08 = kda;
                c41701Jm3.A09 = kda;
                c41701Jm3.A05 = kda;
                c41701Jm3.A04 = jvx;
                c41701Jm3.A02 = c40903JXg3;
                c41701Jm3.A03 = c40653JMv2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0S = c41701Jm3;
                C7P9 c7p9 = new C7P9();
                c7p9.A00 = jvt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A08 = c7p9;
                C7ZC c7zc = new C7ZC();
                c7zc.A01 = fbUserSessionA05;
                c7zc.A00 = context;
                c7zc.A08 = kda;
                c7zc.A0B = kda;
                c7zc.A09 = kda;
                c7zc.A0A = kda;
                c7zc.A07 = kda;
                c7zc.A0C = kda;
                c7zc.A04 = C273318u.A01(context, 83179);
                c7zc.A03 = C273318u.A01(context, 100811);
                c7zc.A02 = ((C186188pa) C273418w.A0D(C273318u.A01(context, 65538))).A00(kda.A0V.A00.getContext());
                JVT jvt2 = kda.A08.A00;
                c7zc.A05 = jvt2;
                c7zc.A06 = kda.A0D.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A09 = c7zc;
                C7Sr c7Sr = new C7Sr();
                c7Sr.A01 = fbUserSessionA05;
                c7Sr.A00 = context;
                c7Sr.A0E = kda;
                c7Sr.A0C = kda;
                c7Sr.A0B = kda;
                c7Sr.A0A = kda;
                c7Sr.A0D = kda;
                c7Sr.A07 = jvt2;
                c7Sr.A06 = kda.A0I.A00;
                c7Sr.A02 = ((C186188pa) C273418w.A0D(C273318u.A01(context, 65538))).A00(kda.A0V.A00.getContext());
                c7Sr.A08 = kda.A0D.A00;
                c7Sr.A09 = kda.A0M.A00;
                c7Sr.A04 = C273318u.A01(context, 83179);
                c7Sr.A03 = C273318u.A01(context, 100811);
                c7Sr.A05 = C273518x.A00(131141);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0B = c7Sr;
                C155787Qj c155787Qj = new C155787Qj();
                c155787Qj.A02 = kda;
                c155787Qj.A00 = kda.A0I.A00;
                c155787Qj.A01 = kda.A0M.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0A = c155787Qj;
                boolean zA01 = zA00 ? AbstractC131636Hp.A01() : false;
                J4O j4o = new J4O();
                j4o.A01 = zA01;
                j4o.A02 = zA01;
                kda.A0L = j4o;
                kda.A0W = new JQF();
                C2M9 c2m9 = threadKey != null ? threadKey.A06 : null;
                CU1 cu1 = new CU1();
                cu1.A01 = c2m9;
                cu1.A02 = c6hv4;
                cu1.A03 = str;
                cu1.A00 = C273318u.A00(68202);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0O = cu1;
                C41702Jm5 c41702Jm5 = new C41702Jm5();
                c41702Jm5.A01 = fbUserSessionA05;
                c41702Jm5.A0A = kda;
                c41702Jm5.A09 = kda;
                c41702Jm5.A08 = kda;
                c41702Jm5.A00 = context;
                c41702Jm5.A03 = C273318u.A01(context, 114863);
                c41702Jm5.A04 = C273518x.A00(99625);
                c41702Jm5.A02 = C273518x.A00(99981);
                C273318u.A01(context, 68401);
                C273318u.A01(context, 66203);
                c41702Jm5.A05 = c40651JMt;
                c41702Jm5.A06 = kda.A0D.A00;
                c41702Jm5.A07 = kda.A0M.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0U = c41702Jm5;
                C7PB c7pb = new C7PB();
                c7pb.A00 = kda.A0V.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A0N = c7pb;
                C42577KCx c42577KCx = new C42577KCx();
                c42577KCx.A04 = kda;
                c42577KCx.A05 = kda;
                c42577KCx.A00 = fbUserSessionA05;
                c42577KCx.A03 = kda.A0I.A00;
                c42577KCx.A01 = AbstractC29061Hl.A00(context, fbUserSessionA05, 114893);
                c42577KCx.A02 = C273318u.A01(context, 83179);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kda.A04 = c42577KCx;
                kda.A0X = null;
                kda.A01 = 0L;
                kda.A00 = 0L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42349K4c4.A1L = kda;
                c42041JuR.A0x(false);
                AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_post_capture_before_create");
                c271918dA00.get();
                C6HV c6hv5 = this.A0A;
                C24750yX.A0G(c6hv5, 0);
                C6HV c6hv6 = C6HV.A0C;
                if (c6hv5 != c6hv6 && c6hv5 != C6HV.A0f) {
                    C40655JMx c40655JMx = new C40655JMx(c42349K4c4);
                    C53382QEt c53382QEt = new C53382QEt(c42349K4c4);
                    C53779Qay c53779Qay = new C53779Qay();
                    c53779Qay.A01 = fbUserSessionA05;
                    c53779Qay.A00 = context;
                    c53779Qay.A06 = c53382QEt;
                    c53779Qay.A07 = c40655JMx;
                    C43961wV c43961wV6 = canvasEditorView.A0d;
                    c53779Qay.A0F = c43961wV6;
                    c53779Qay.A0A = canvasEditorView;
                    ImmutableMap immutableMap = RegularImmutableMap.A03;
                    C24750yX.A0C(immutableMap);
                    c53779Qay.A0G = immutableMap;
                    c53779Qay.A02 = C273318u.A00(114895);
                    C273418w.A0G(C273318u.A00(164150));
                    C53384QEv c53384QEv = new C53384QEv(c53779Qay);
                    C52829Pu8 c52829Pu8 = new C52829Pu8();
                    c52829Pu8.A01 = fbUserSessionA05;
                    c52829Pu8.A00 = context;
                    C273418w.A0G(C273318u.A01(context, 164149));
                    C53916QiY c53916QiY = new C53916QiY();
                    c53916QiY.A02 = fbUserSessionA05;
                    c53916QiY.A00 = context;
                    c53916QiY.A0Q = "messenger_camera_post_capture";
                    c53916QiY.A0A = C273518x.A00(66471);
                    c53916QiY.A0E = C273318u.A01(context, 67667);
                    c53916QiY.A0F = C273318u.A01(context, 66330);
                    c53916QiY.A0C = C273518x.A00(65727);
                    c53916QiY.A0H = C273318u.A01(context, 66331);
                    c53916QiY.A0B = C273318u.A01(context, 68403);
                    c53916QiY.A09 = C273318u.A01(context, 82889);
                    c53916QiY.A0G = C273518x.A00(16458);
                    c53916QiY.A0I = C273518x.A00(16494);
                    c53916QiY.A08 = C273518x.A00(65755);
                    c53916QiY.A0D = C273318u.A01(context, 164148);
                    c53916QiY.A0J = C273318u.A01(context, 67631);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c52829Pu8.A03 = c53916QiY;
                    c52829Pu8.A02 = c53384QEv;
                    c53916QiY.A0L = new QF0(c53384QEv);
                    c52829Pu8.A04 = new QF1(c53384QEv);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c53779Qay.A09 = c52829Pu8;
                    c53779Qay.A05 = C273318u.A00(16396);
                    c53779Qay.A04 = C273518x.A00(16421);
                    c53779Qay.A03 = C273318u.A00(68318);
                    if (c43961wV6 != null) {
                        c43961wV6.A02 = new KHV(c53779Qay, 1);
                    }
                    C273418w.A0G(c53779Qay.A02);
                    c53779Qay.A08 = C41095Jc4.A00(context, canvasEditorView.A0Z, (ExecutorService) C273418w.A0D(c53779Qay.A04));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c42349K4c4.A1I = c53779Qay;
                    ((KDB) C273418w.A0D(kda.A03)).A00 = c53779Qay;
                }
                kda.A0L.A01 = c23961BSy.A00 || (((C131626Ho) c271818cA00.get()).A00(fbUserSessionA05) && AbstractC131636Hp.A01());
                boolean zA1N = AnonymousClass001.A1N(c23961BSy2.A00 ? 1 : 0);
                boolean zA0O = C42349K4c.A0O(c42349K4c4);
                if (!zA1N) {
                    z2 = zA0O;
                }
                kda.A09(z2, false);
                AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_post_capture_created");
                C43961wV c43961wV7 = canvasEditorView.A0Y;
                J7F j7f = new J7F();
                j7f.A02 = c43961wV7;
                if (c43961wV7 != null) {
                    c43961wV7.A02 = new KHV(j7f, 0);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42349K4c4.A15 = j7f;
                J8Q j8q = new J8Q();
                j8q.A00 = c42349K4c4;
                j8q.A01 = this;
                j8q.A02 = kda;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42349K4c4.A16 = j8q;
                VolumeBar volumeBar = (VolumeBar) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b1882);
                c42349K4c4.A10 = eGk;
                C24750yX.A0G(volumeBar, 0);
                eGk.A01.add(volumeBar);
                c42349K4c4.A05 = (ConstraintLayout) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0974);
                c42349K4c4.A02 = AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b02c6);
                C6HY c6hy = this.A0B.A0D;
                C6HV c6hv7 = this.A0A;
                AbstractC272018e.A0F(htl5);
                C41624Jkf c41624Jkf = new C41624Jkf();
                c41624Jkf.A00 = C271818c.A00(16618);
                c41624Jkf.A01 = C271818c.A00(16658);
                C40850JVc c40850JVc = (C40850JVc) C272118f.A01(83180);
                c41624Jkf.A03 = c40850JVc;
                Preconditions.checkNotNull(c6hy);
                c41624Jkf.A04 = c6hy;
                Preconditions.checkNotNull(c6hv7);
                c41624Jkf.A05 = c6hv7;
                c41624Jkf.A02 = j8q;
                c41624Jkf.A06 = c40850JVc.A00(fbUserSessionA05);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c42349K4c4.A1E = c41624Jkf;
                AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_canvas_before_create");
                C41976Jt4 c41976Jt4 = new C41976Jt4(c42349K4c4);
                c42349K4c4.A1B = c41976Jt4;
                C40650JMs c40650JMs = new C40650JMs(c42349K4c4);
                HTL htl7 = (HTL) AbstractC93744aC.A0a(584);
                C0X0 childFragmentManager = getChildFragmentManager();
                ImmutableList immutableList = c42349K4c4.A1D.A0B.A0I;
                C6HZ c6hzA0R = c42349K4c4.A0R();
                EnumC131566Hd enumC131566Hd2 = c42349K4c4.A1D.A0B.A09;
                AbstractC272018e.A0F(htl7);
                C41977Jt8 c41977Jt8 = new C41977Jt8();
                c41977Jt8.A02 = C271918d.A00(114873);
                c41977Jt8.A01 = fbUserSessionA05;
                C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
                View viewA022 = AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b054b);
                c41977Jt8.A05 = c41624Jkf;
                c41977Jt8.A04 = c41976Jt4;
                c41977Jt8.A03 = c40650JMs;
                Preconditions.checkNotNull(viewA022);
                CustomViewPager customViewPager = (CustomViewPager) viewA022;
                c41977Jt8.A09 = customViewPager;
                c41977Jt8.A07 = c6hzA0R;
                if (immutableList == null || immutableList.isEmpty()) {
                    customViewPager.setVisibility(8);
                } else {
                    c41977Jt8.A06 = new C37443Hqk(childFragmentManager, c41910JrZ2, c41977Jt8, enumC131566Hd2, immutableList);
                    customViewPager.A0N(2);
                    customViewPager.A0T(c41977Jt8.A06);
                    c41977Jt8.A09.A0C = new K34(c41977Jt8);
                }
                c41977Jt8.A0A = new LinkedList();
                c41977Jt8.A00 = (ViewGroup) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b104f);
                C113475Ty c113475Ty = new C113475Ty(c113465Tw);
                c113475Ty.A09(C41977Jt8.A0B);
                c113475Ty.A05 = true;
                c113475Ty.A0A(new C39031If3(c41977Jt8));
                c41977Jt8.A08 = c113475Ty;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c42349K4c4.A1G = c41977Jt8;
                EnumC131566Hd enumC131566Hd3 = this.A0B.A09;
                C6HZ c6hz = C6HZ.A04;
                try {
                    if (enumC131566Hd3 != enumC131566Hd) {
                        InterfaceC872444a interfaceC872444aA042 = c41910JrZ2.A04(enumC131566Hd3, c6hz);
                        EnumC131566Hd enumC131566HdAdw = ((InterfaceC44639Kzy) interfaceC872444aA042).Adw();
                        interfaceC872444aA04 = interfaceC872444aA042;
                        if (enumC131566HdAdw == EnumC131566Hd.A02) {
                            c42349K4c4.A13 = null;
                            ((InterfaceC162397if) interfaceC872444aA042).CyN(new Object() { // from class: X.JMq
                            });
                        }
                        AbstractC37789HxV abstractC37789HxV2 = (AbstractC37789HxV) c42349K4c4.A14.A03();
                        C41976Jt4 c41976Jt42 = c42349K4c4.A1B;
                        C24750yX.A0G(c41976Jt42, 0);
                        abstractC37789HxV2.A02 = c41976Jt42;
                        ((C37790HxW) c42349K4c4.A14.A04(enumC131566Hd, C6HZ.A06)).A01 = c42349K4c4.A1B;
                        highlightsMomentData = this.A0B.A01;
                        if (highlightsMomentData != null && highlightsMomentData.A0F != AnonymousClass636.A09) {
                            C37788HxU c37788HxU = (C37788HxU) c42349K4c4.A14.A04(enumC131566Hd, C6HZ.A03);
                            C41976Jt4 c41976Jt43 = c42349K4c4.A1B;
                            C24750yX.A0G(c41976Jt43, 0);
                            c37788HxU.A00 = c41976Jt43;
                        }
                        AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_canvas_created");
                        c41910JrZ2.A02 = j8q;
                        it = c41910JrZ2.A05().iterator();
                        while (it.hasNext()) {
                            C41910JrZ.A01((C62082rd) it.next(), c41910JrZ2);
                        }
                        C53779Qay c53779Qay2 = c42349K4c4.A1I;
                        AbstractC272018e.A0F(htl4);
                        C42347K4a c42347K4a = new C42347K4a();
                        c42347K4a.A03 = C271818c.A00(65727);
                        c42347K4a.A02 = C271818c.A00(16397);
                        c42347K4a.A0D = false;
                        c42347K4a.A04 = C271918d.A00(83179);
                        c42347K4a.A06 = C271818c.A00(148536);
                        c42347K4a.A01 = fbUserSessionA05;
                        c42347K4a.A00 = context;
                        c42347K4a.A05 = new C271918d(context, 114863);
                        c42347K4a.A0C = jy3;
                        c42347K4a.A09 = c41977Jt8;
                        c42347K4a.A07 = c42041JuR;
                        c42347K4a.A08 = this;
                        c42347K4a.A0A = c53779Qay2;
                        c42347K4a.A0B = kda;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c42349K4c4.A19 = c42347K4a;
                        ImmutableSet immutableSetA1S = c42349K4c4.A1D.A1S();
                        AbstractC272018e.A0F(htl2);
                        JXU jxu = new JXU();
                        jxu.A0L = C271918d.A00(566);
                        jxu.A0I = C271918d.A00(164269);
                        jxu.A0U = C271918d.A00(164267);
                        jxu.A0M = C271918d.A00(567);
                        jxu.A0O = C271918d.A00(569);
                        jxu.A0H = C271918d.A00(563);
                        jxu.A04 = C271918d.A00(114797);
                        jxu.A0G = C271918d.A00(562);
                        jxu.A0R = C271918d.A00(571);
                        jxu.A05 = C271918d.A00(555);
                        jxu.A06 = C271918d.A00(164272);
                        jxu.A0W = C271918d.A00(164266);
                        jxu.A0J = C271918d.A00(564);
                        jxu.A0S = C271918d.A00(572);
                        jxu.A0Q = C271918d.A00(570);
                        jxu.A02 = C271918d.A00(554);
                        jxu.A0D = C271918d.A00(147838);
                        jxu.A0C = C271918d.A00(559);
                        jxu.A0F = C271918d.A00(561);
                        jxu.A0B = C271918d.A00(558);
                        jxu.A07 = C271918d.A00(556);
                        jxu.A08 = C271918d.A00(164271);
                        jxu.A0P = C271918d.A00(164268);
                        jxu.A0A = C271918d.A00(557);
                        jxu.A09 = C271918d.A00(164270);
                        jxu.A0X = C271918d.A00(114822);
                        jxu.A0E = C271918d.A00(560);
                        jxu.A0N = C271918d.A00(568);
                        jxu.A0V = C271918d.A00(574);
                        jxu.A03 = C271918d.A00(147915);
                        jxu.A0Y = C271918d.A00(147878);
                        jxu.A0Z = C271818c.A00(67301);
                        jxu.A00 = context;
                        jxu.A0K = C271918d.A00(565);
                        jxu.A0T = C271918d.A00(573);
                        jxu.A0e = c41977Jt8;
                        jxu.A0a = c42041JuR;
                        jxu.A0c = j8q;
                        jxu.A0b = mediaPickerEnvironment;
                        jxu.A0d = c41624Jkf;
                        jxu.A0g = interfaceC165107nLA01;
                        jxu.A0f = kda;
                        jxu.A0h = immutableSetA1S;
                        jxu.A01 = fbUserSessionA05;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        boolean zA1X = AbstractC93744aC.A1X(this.A0A, c6hv6);
                        AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_before_show_canvas");
                        boolean zA02 = AbstractC21079A2c.A02(c42349K4c4.A1D.A0A, c42349K4c4.A1W, c42349K4c4.A12.A00);
                        c42349K4c4.A1f = zA02;
                        C6HV c6hv8 = j8q.A01.A0A;
                        C41975Jt3 c41975Jt3 = new C41975Jt3(c42349K4c4);
                        ImmutableSet immutableSetA1S2 = c42349K4c4.A1D.A1S();
                        AbstractC272018e.A0F(htl3);
                        C42016Jtr c42016Jtr = new C42016Jtr();
                        c42016Jtr.A01 = C271918d.A00(83179);
                        c42016Jtr.A0H = AnonymousClass001.A0w();
                        c42016Jtr.A0A = c42349K4c4;
                        c42016Jtr.A0B = c41624Jkf;
                        c42016Jtr.A02 = c41910JrZ2;
                        c42016Jtr.A0C = c41977Jt8;
                        c42016Jtr.A0E = c23101Ax82;
                        c42016Jtr.A07 = jxu;
                        c42016Jtr.A0J = zA1X;
                        c42016Jtr.A0K = zA02;
                        Preconditions.checkNotNull(c6hv8);
                        c42016Jtr.A0D = c6hv8;
                        c42016Jtr.A09 = c41975Jt3;
                        c42016Jtr.A0F = immutableSetA1S2;
                        c42016Jtr.A0G = str;
                        c42016Jtr.A0I = function0;
                        c42016Jtr.A00 = fbUserSessionA05;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c42349K4c4.A18 = c42016Jtr;
                        c42349K4c4.A0b(false);
                        canvasEditorView.A07 = new C40649JMr(c42349K4c4);
                        HTL htl8 = (HTL) AbstractC93744aC.A0a(580);
                        ImmutableList immutableList2 = this.A0B.A0I;
                        AbstractC272018e.A0F(htl8);
                        JTP jtp = new JTP();
                        C271918d c271918dA003 = C271918d.A00(68318);
                        jtp.A01 = c271918dA003;
                        jtp.A00 = fbUserSessionA05;
                        jtp.A04 = immutableList2;
                        jtp.A02 = c41910JrZ2;
                        jtp.A03 = c41977Jt8;
                        ((C470925g) c271918dA003.get()).A00 = new KE2(jtp);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c42349K4c4.A17 = jtp;
                        if (((FbSharedPreferences) C272118f.A01(65663)).Ac7(C8KF.A00, false) && (viewStub = (ViewStub) viewGroup.findViewById(R.id._name_removed__res_0x7f0b03b7)) != null) {
                            viewStub.inflate();
                            viewFindViewById = viewStub.findViewById(R.id._name_removed__res_0x7f0b0670);
                            if (viewFindViewById != null) {
                                TextView textView = (TextView) viewFindViewById;
                                C24750yX.A0G(textView, 0);
                                KD5 kd52 = kda.A0K;
                                ((AbstractC36549HYc) AbstractC29061Hl.A04(kd52.A02, kd52.A03, 114903)).A00.A03(textView);
                            }
                        }
                        AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_initialized");
                        c42349K4c4.A1U = (GSn) C1C7.A04(fbUserSessionA05, 100806);
                        AbstractC272018e.A05(147848);
                        JT9 jt9 = new JT9();
                        jt9.A00 = this;
                        jt9.A01 = c42041JuR;
                        jt9.locationSettingsOptInCore = new C41886Jr7(context, this);
                        C6F3 c6f3 = new C6F3();
                        c6f3.A00(context.getString(2132027293));
                        c6f3.A00 = 2;
                        c6f3.A05 = true;
                        jt9.A02 = new RequestPermissionsConfig(c6f3);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c42349K4c4.A1M = jt9;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        this.A04 = c42349K4c4;
                        C0M4 c0m42 = this.A0b;
                        c42349K4c4.A0Y(((C40265J7g) c0m42.get()).A04);
                        C40265J7g c40265J7g = (C40265J7g) c0m42.get();
                        KBR kbr = new KBR(this);
                        this.A0I = kbr;
                        c40265J7g.A07.add(kbr);
                        this.A0H = ((C186188pa) this.A0f.get()).A00(getContext());
                        if (this.A0O) {
                            A1T();
                        }
                        C41572Jjo.A00((C41572Jjo) c0m4.get()).markerPoint(481237970, "fragment_before_reveal_state");
                        if (this.mDialog == null) {
                            C42349K4c c42349K4c5 = this.A04;
                            EnumC39741IuA enumC39741IuA = EnumC39741IuA.A02;
                            c42349K4c5.A0a(enumC39741IuA);
                            C157197Yt c157197Yt2 = this.A08;
                            MediaResource mediaResource3 = c157197Yt2.A02;
                            if (mediaResource3 != null) {
                                this.A0G = false;
                                if (A1R() != enumC39741IuA || (c42349K4c3 = this.A04) == null) {
                                    c157197Yt = new C157197Yt(null, null, mediaResource3, false);
                                } else {
                                    c42349K4c3.A0Z(null, mediaResource3, 3);
                                    C157197Yt c157197Yt3 = this.A08;
                                    c157197Yt = new C157197Yt(c157197Yt3.A00, c157197Yt3.A01, null, c157197Yt3.A03);
                                }
                            } else {
                                C6HZ c6hz2 = c157197Yt2.A00;
                                if (c6hz2 != null) {
                                    this.A0G = false;
                                    if (A1R() != enumC39741IuA || (c42349K4c2 = this.A04) == null) {
                                        c157197Yt = new C157197Yt(c6hz2, null, null, false);
                                    } else {
                                        c42349K4c2.A1G.A08(c6hz2, false);
                                        C157197Yt c157197Yt4 = this.A08;
                                        c157197Yt = new C157197Yt(null, c157197Yt4.A01, c157197Yt4.A02, c157197Yt4.A03);
                                    }
                                } else {
                                    if (this.A0G) {
                                        this.A08 = new C157197Yt(null, null, null, false);
                                        if (A1R() != enumC39741IuA || (c42349K4c = this.A04) == null) {
                                            z3 = true;
                                        } else {
                                            C7Rx c7Rx2 = c42349K4c.A1L.A05;
                                            c7Rx2.A03.D9g();
                                            c7Rx2.A01.A0j();
                                            z3 = false;
                                        }
                                        this.A0G = z3;
                                    } else {
                                        A1U(c157197Yt2.A01, c157197Yt2.A03);
                                    }
                                    if (this.mDialog.getWindow() != null) {
                                        this.mDialog.getWindow().setSoftInputMode(32);
                                    }
                                }
                            }
                            this.A08 = c157197Yt;
                            if (this.mDialog.getWindow() != null) {
                            }
                        } else if (this.A06 != null) {
                            this.A04.A0a(EnumC39741IuA.A02);
                        }
                        MontageComposerFragmentParams montageComposerFragmentParams2 = this.A0B;
                        int iA03 = AbstractC93754aD.A03(montageComposerFragmentParams2.A0N);
                        int iA032 = AbstractC93754aD.A03(montageComposerFragmentParams2.A0P);
                        int iA033 = AbstractC93754aD.A03(montageComposerFragmentParams2.A0O);
                        Integer num = montageComposerFragmentParams2.A0M;
                        view.setPadding(iA03, iA032, iA033, num != null ? num.intValue() : 0);
                        C41572Jjo.A00((C41572Jjo) c0m4.get()).markerPoint(481237970, "fragment_before_open_media_editor");
                        if (this.A01 != null) {
                            C0M4 c0m43 = this.A0Q;
                            c0m43.get();
                            if (C18N.A1X(C1CO.A05(this.A01), 72341783434043075L)) {
                                ((G9a) c0m43.get()).A00(getContext(), this.A01, new Runnable() { // from class: X.KRo
                                    public static final String __redex_internal_original_name = "MontageComposerFragment$$ExternalSyntheticLambda2";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final MontageComposerFragment montageComposerFragment = this.A00;
                                        montageComposerFragment.A0P.post(new Runnable() { // from class: X.KRn
                                            public static final String __redex_internal_original_name = "MontageComposerFragment$$ExternalSyntheticLambda0";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                montageComposerFragment.A04.A0X();
                                            }
                                        });
                                    }
                                });
                            }
                        }
                        mediaResource = this.A0B.A0G;
                        if (mediaResource != null || C6HW.A04(this.A0A)) {
                            if (bundle != null && bundle.getParcelable("last_opened_media_resource") != null) {
                                mediaResource = (MediaResource) bundle.getParcelable("last_opened_media_resource");
                                i2 = 3;
                                if (mediaResource != null) {
                                }
                            }
                            if (C6HW.A07(this.A0A) && this.A0B.A0C != null) {
                                view.post(new RunnableC42937KRp(this));
                            }
                            C41572Jjo.A00((C41572Jjo) c0m4.get()).markerEnd(481237970, (short) 2);
                            return;
                        }
                        i2 = 5;
                        c6hv = this.A0A;
                        if (c6hv != C6HV.A0B || c6hv == C6HV.A0K || C6HV.A05.equals(c6hv) || C6HV.A0x.equals(c6hv) || C6HV.A0f.equals(c6hv) || C6HV.A0Q.equals(c6hv)) {
                            c5vo = mediaResource.A0R;
                            if (c5vo != C5VO.A0G) {
                                C42349K4c c42349K4c6 = this.A04;
                                KDA kda2 = c42349K4c6.A1L;
                                FbUserSession fbUserSession2 = c42349K4c6.A06;
                                C24750yX.A0G(fbUserSession2, 0);
                                kda2.A0J.A03(fbUserSession2, mediaResource, i2);
                            } else if (c5vo == C5VO.A0I || c5vo == C5VO.A07) {
                                C42349K4c c42349K4c7 = this.A04;
                                FbUserSession fbUserSession3 = this.A01;
                                AnonymousClass066.A00(fbUserSession3);
                                c42349K4c7.A1L.A07(fbUserSession3, mediaResource, i2, C6HV.A00.A08(c42349K4c7.A1D.A0A));
                            }
                        } else {
                            view.post(new KWZ(this, mediaResource, i2));
                        }
                        if (C6HW.A07(this.A0A)) {
                            view.post(new RunnableC42937KRp(this));
                        }
                        C41572Jjo.A00((C41572Jjo) c0m4.get()).markerEnd(481237970, (short) 2);
                        return;
                    }
                    interfaceC872444aA04 = c41910JrZ2.A04(enumC131566Hd, c6hz);
                    if (((FbSharedPreferences) C272118f.A01(65663)).Ac7(C8KF.A00, false)) {
                        viewStub.inflate();
                        viewFindViewById = viewStub.findViewById(R.id._name_removed__res_0x7f0b0670);
                        if (viewFindViewById != null) {
                        }
                    }
                    AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_initialized");
                    c42349K4c4.A1U = (GSn) C1C7.A04(fbUserSessionA05, 100806);
                    AbstractC272018e.A05(147848);
                    JT9 jt92 = new JT9();
                    jt92.A00 = this;
                    jt92.A01 = c42041JuR;
                    jt92.locationSettingsOptInCore = new C41886Jr7(context, this);
                    C6F3 c6f32 = new C6F3();
                    c6f32.A00(context.getString(2132027293));
                    c6f32.A00 = 2;
                    c6f32.A05 = true;
                    jt92.A02 = new RequestPermissionsConfig(c6f32);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c42349K4c4.A1M = jt92;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    this.A04 = c42349K4c4;
                    C0M4 c0m422 = this.A0b;
                    c42349K4c4.A0Y(((C40265J7g) c0m422.get()).A04);
                    C40265J7g c40265J7g2 = (C40265J7g) c0m422.get();
                    KBR kbr2 = new KBR(this);
                    this.A0I = kbr2;
                    c40265J7g2.A07.add(kbr2);
                    this.A0H = ((C186188pa) this.A0f.get()).A00(getContext());
                    if (this.A0O) {
                    }
                    C41572Jjo.A00((C41572Jjo) c0m4.get()).markerPoint(481237970, "fragment_before_reveal_state");
                    if (this.mDialog == null) {
                    }
                    MontageComposerFragmentParams montageComposerFragmentParams22 = this.A0B;
                    int iA034 = AbstractC93754aD.A03(montageComposerFragmentParams22.A0N);
                    int iA0322 = AbstractC93754aD.A03(montageComposerFragmentParams22.A0P);
                    int iA0332 = AbstractC93754aD.A03(montageComposerFragmentParams22.A0O);
                    Integer num2 = montageComposerFragmentParams22.A0M;
                    view.setPadding(iA034, iA0322, iA0332, num2 != null ? num2.intValue() : 0);
                    C41572Jjo.A00((C41572Jjo) c0m4.get()).markerPoint(481237970, "fragment_before_open_media_editor");
                    if (this.A01 != null) {
                    }
                    mediaResource = this.A0B.A0G;
                    if (mediaResource != null) {
                        if (bundle != null) {
                            mediaResource = (MediaResource) bundle.getParcelable("last_opened_media_resource");
                            i2 = 3;
                            if (mediaResource != null) {
                                c6hv = this.A0A;
                                if (c6hv != C6HV.A0B) {
                                    c5vo = mediaResource.A0R;
                                    if (c5vo != C5VO.A0G) {
                                    }
                                }
                            }
                        }
                    }
                    if (C6HW.A07(this.A0A)) {
                    }
                    C41572Jjo.A00((C41572Jjo) c0m4.get()).markerEnd(481237970, (short) 2);
                    return;
                } catch (Throwable th) {
                    throw th;
                }
                c42349K4c4.A13 = (C37791HxX) interfaceC872444aA04;
                ((C37791HxX) c42349K4c4.A14.A04(enumC131566Hd, c6hz)).A05 = c42349K4c4.A1B;
                AbstractC37789HxV abstractC37789HxV22 = (AbstractC37789HxV) c42349K4c4.A14.A03();
                C41976Jt4 c41976Jt422 = c42349K4c4.A1B;
                C24750yX.A0G(c41976Jt422, 0);
                abstractC37789HxV22.A02 = c41976Jt422;
                ((C37790HxW) c42349K4c4.A14.A04(enumC131566Hd, C6HZ.A06)).A01 = c42349K4c4.A1B;
                highlightsMomentData = this.A0B.A01;
                if (highlightsMomentData != null) {
                    C37788HxU c37788HxU2 = (C37788HxU) c42349K4c4.A14.A04(enumC131566Hd, C6HZ.A03);
                    C41976Jt4 c41976Jt432 = c42349K4c4.A1B;
                    C24750yX.A0G(c41976Jt432, 0);
                    c37788HxU2.A00 = c41976Jt432;
                }
                AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_canvas_created");
                c41910JrZ2.A02 = j8q;
                it = c41910JrZ2.A05().iterator();
                while (it.hasNext()) {
                }
                C53779Qay c53779Qay22 = c42349K4c4.A1I;
                AbstractC272018e.A0F(htl4);
                C42347K4a c42347K4a2 = new C42347K4a();
                c42347K4a2.A03 = C271818c.A00(65727);
                c42347K4a2.A02 = C271818c.A00(16397);
                c42347K4a2.A0D = false;
                c42347K4a2.A04 = C271918d.A00(83179);
                c42347K4a2.A06 = C271818c.A00(148536);
                c42347K4a2.A01 = fbUserSessionA05;
                c42347K4a2.A00 = context;
                c42347K4a2.A05 = new C271918d(context, 114863);
                c42347K4a2.A0C = jy3;
                c42347K4a2.A09 = c41977Jt8;
                c42347K4a2.A07 = c42041JuR;
                c42347K4a2.A08 = this;
                c42347K4a2.A0A = c53779Qay22;
                c42347K4a2.A0B = kda;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c42349K4c4.A19 = c42347K4a2;
                ImmutableSet immutableSetA1S3 = c42349K4c4.A1D.A1S();
                AbstractC272018e.A0F(htl2);
                JXU jxu2 = new JXU();
                jxu2.A0L = C271918d.A00(566);
                jxu2.A0I = C271918d.A00(164269);
                jxu2.A0U = C271918d.A00(164267);
                jxu2.A0M = C271918d.A00(567);
                jxu2.A0O = C271918d.A00(569);
                jxu2.A0H = C271918d.A00(563);
                jxu2.A04 = C271918d.A00(114797);
                jxu2.A0G = C271918d.A00(562);
                jxu2.A0R = C271918d.A00(571);
                jxu2.A05 = C271918d.A00(555);
                jxu2.A06 = C271918d.A00(164272);
                jxu2.A0W = C271918d.A00(164266);
                jxu2.A0J = C271918d.A00(564);
                jxu2.A0S = C271918d.A00(572);
                jxu2.A0Q = C271918d.A00(570);
                jxu2.A02 = C271918d.A00(554);
                jxu2.A0D = C271918d.A00(147838);
                jxu2.A0C = C271918d.A00(559);
                jxu2.A0F = C271918d.A00(561);
                jxu2.A0B = C271918d.A00(558);
                jxu2.A07 = C271918d.A00(556);
                jxu2.A08 = C271918d.A00(164271);
                jxu2.A0P = C271918d.A00(164268);
                jxu2.A0A = C271918d.A00(557);
                jxu2.A09 = C271918d.A00(164270);
                jxu2.A0X = C271918d.A00(114822);
                jxu2.A0E = C271918d.A00(560);
                jxu2.A0N = C271918d.A00(568);
                jxu2.A0V = C271918d.A00(574);
                jxu2.A03 = C271918d.A00(147915);
                jxu2.A0Y = C271918d.A00(147878);
                jxu2.A0Z = C271818c.A00(67301);
                jxu2.A00 = context;
                jxu2.A0K = C271918d.A00(565);
                jxu2.A0T = C271918d.A00(573);
                jxu2.A0e = c41977Jt8;
                jxu2.A0a = c42041JuR;
                jxu2.A0c = j8q;
                jxu2.A0b = mediaPickerEnvironment;
                jxu2.A0d = c41624Jkf;
                jxu2.A0g = interfaceC165107nLA01;
                jxu2.A0f = kda;
                jxu2.A0h = immutableSetA1S3;
                jxu2.A01 = fbUserSessionA05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                boolean zA1X2 = AbstractC93744aC.A1X(this.A0A, c6hv6);
                AbstractC93754aD.A0b(c271918dA002).markerPoint(481237970, "controller_before_show_canvas");
                boolean zA022 = AbstractC21079A2c.A02(c42349K4c4.A1D.A0A, c42349K4c4.A1W, c42349K4c4.A12.A00);
                c42349K4c4.A1f = zA022;
                C6HV c6hv82 = j8q.A01.A0A;
                C41975Jt3 c41975Jt32 = new C41975Jt3(c42349K4c4);
                ImmutableSet immutableSetA1S22 = c42349K4c4.A1D.A1S();
                AbstractC272018e.A0F(htl3);
                C42016Jtr c42016Jtr2 = new C42016Jtr();
                c42016Jtr2.A01 = C271918d.A00(83179);
                c42016Jtr2.A0H = AnonymousClass001.A0w();
                c42016Jtr2.A0A = c42349K4c4;
                c42016Jtr2.A0B = c41624Jkf;
                c42016Jtr2.A02 = c41910JrZ2;
                c42016Jtr2.A0C = c41977Jt8;
                c42016Jtr2.A0E = c23101Ax82;
                c42016Jtr2.A07 = jxu2;
                c42016Jtr2.A0J = zA1X2;
                c42016Jtr2.A0K = zA022;
                Preconditions.checkNotNull(c6hv82);
                c42016Jtr2.A0D = c6hv82;
                c42016Jtr2.A09 = c41975Jt32;
                c42016Jtr2.A0F = immutableSetA1S22;
                c42016Jtr2.A0G = str;
                c42016Jtr2.A0I = function0;
                c42016Jtr2.A00 = fbUserSessionA05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c42349K4c4.A18 = c42016Jtr2;
                c42349K4c4.A0b(false);
                canvasEditorView.A07 = new C40649JMr(c42349K4c4);
                HTL htl82 = (HTL) AbstractC93744aC.A0a(580);
                ImmutableList immutableList22 = this.A0B.A0I;
                AbstractC272018e.A0F(htl82);
                JTP jtp2 = new JTP();
                C271918d c271918dA0032 = C271918d.A00(68318);
                jtp2.A01 = c271918dA0032;
                jtp2.A00 = fbUserSessionA05;
                jtp2.A04 = immutableList22;
                jtp2.A02 = c41910JrZ2;
                jtp2.A03 = c41977Jt8;
                ((C470925g) c271918dA0032.get()).A00 = new KE2(jtp2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c42349K4c4.A17 = jtp2;
            } catch (Throwable th2) {
                AbstractC272018e.A0D();
                throw th2;
            }
        } catch (Throwable th3) {
            AbstractC272018e.A0D();
            throw th3;
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        int iA02 = C0DX.A02(572620799);
        super.onViewStateRestored(bundle);
        View view = this.mView;
        if (view != null) {
            view.setVisibility(0);
        }
        C0DX.A08(-1607936466, iA02);
    }
}

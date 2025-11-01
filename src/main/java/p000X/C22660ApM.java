package p000X;

import android.content.Context;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayActiveNowListBottomsheetFragment;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.messaging.msys.thread.aibot.imagine.event.ImagineAppliedEvent;
import com.facebook.messaging.msys.thread.languagedetector.event.ComposerLanguageDetectedEvent;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.DestroyActivityEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCreateEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.edit.event.CancelMessageEditEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SendRemoteMediaEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTapLoggingEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.composer.suggested.event.ActivateSuggested;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.base.Absent;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.ApM */
/* loaded from: classes6.dex */
public final class C22660ApM extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f993$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22660ApM(int i, Object obj, Object obj2) {
        super(1);
        this.f993$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C22660ApM A00(Object obj, Object obj2, int i) {
        return new C22660ApM(i, obj, obj2);
    }

    private final void A01() {
        Function1 function1 = ((C9OY) this.A01).A05;
        Sticker sticker = (Sticker) this.A00;
        COR cor = COR.A03;
        C24750yX.A0G(sticker, 0);
        StickerClickEvent stickerClickEvent = new StickerClickEvent();
        stickerClickEvent.A00 = sticker;
        stickerClickEvent.A01 = cor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(C24750yX.A07(stickerClickEvent));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(C46107LqW c46107LqW) {
        String str;
        C24750yX.A0G(c46107LqW, 0);
        Object obj = this.A01;
        if (c46107LqW.A02) {
            BRY bry = (BRY) c46107LqW.A00;
            float f = bry.A00;
            C272118f.A01(68070);
            str = f > ((float) ((MobileConfigUnsafeContext) C1CO.A0B(obj, 0)).AkJ(37167401444180700L)) ? bry.A01.code : null;
        }
        C137236bs c137236bs = (C137236bs) this.A00;
        ComposerLanguageDetectedEvent composerLanguageDetectedEvent = new ComposerLanguageDetectedEvent();
        composerLanguageDetectedEvent.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, composerLanguageDetectedEvent);
    }

    private final void A03(MediaResource mediaResource) {
        C24750yX.A0G(mediaResource, 0);
        C137236bs c137236bs = (C137236bs) this.A00;
        CKZ ckz = ((LaunchAiImagineCreateEvent) this.A01).A00;
        C24750yX.A0G(ckz, 1);
        ImagineAppliedEvent imagineAppliedEvent = new ImagineAppliedEvent();
        imagineAppliedEvent.A00 = ckz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, imagineAppliedEvent);
        AbstractC167517se.A02(c137236bs, new SendRemoteMediaEvent(mediaResource));
    }

    /* JADX WARN: Removed duplicated region for block: B:599:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0614 A[LOOP:7: B:602:0x0614->B:811:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:610:0x065d A[LOOP:9: B:610:0x065d->B:815:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:632:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0700 A[LOOP:12: B:635:0x0700->B:821:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:643:0x0745 A[LOOP:14: B:643:0x0745->B:825:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:714:0x0957  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadKey threadKey;
        Object obj2;
        Object obj3;
        boolean z;
        boolean z2;
        C41899JrK c41899JrK;
        Integer num;
        C41899JrK c41899JrK2;
        FbUserSession fbUserSession;
        Integer num2;
        boolean z3;
        C41899JrK c41899JrK3;
        Integer num3;
        Object value;
        C22379Akf c22379Akf;
        C22685Apl c22685AplA00;
        BTR btr;
        Object value2;
        C22381Akh c22381Akh;
        C22685Apl c22685AplA002;
        BTR btr2;
        boolean z4;
        Object value3;
        C22379Akf c22379Akf2;
        Object value4;
        Object value5;
        C22379Akf c22379Akf3;
        C23958BSv c23958BSv;
        Integer num4;
        Object value6;
        BTP btp;
        Object value7;
        C22379Akf c22379Akf4;
        boolean z5;
        Object value8;
        C22381Akh c22381Akh2;
        C23958BSv c23958BSv2;
        Integer num5;
        Object value9;
        Object value10;
        C22381Akh c22381Akh3;
        C23958BSv c23958BSv3;
        Integer num6;
        Object value11;
        BTP btp2;
        Object value12;
        C22381Akh c22381Akh4;
        Context contextA0B;
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel;
        CYK cyk;
        C4D0 viewModelScope;
        InterfaceC09350Kg interfaceC09350Kg;
        int i;
        MusicStickerPickerUiState musicStickerPickerUiState;
        Function1 function1;
        Object objA08;
        String str;
        String str2;
        ListenableFuture listenableFutureA09;
        C145426qg c145426qg;
        ThreadKey threadKey2;
        EnumC168457uG enumC168457uG;
        switch (this.f993$t) {
            case 0:
                C6FA c6fa = (C6FA) obj;
                C24750yX.A0G(c6fa, 0);
                C6Y c6y = (C6Y) this.A01;
                c6y.A02 = c6fa;
                c6fa.addResultCallback((Executor) AbstractC165617oR.A0o(this.A00), C22388Ako.A00(c6y, 92));
                return C0Es.A00;
            case 1:
            case 2:
            case 3:
            default:
                BTS bts = (BTS) obj;
                C24750yX.A0G(bts, 0);
                C27326Csj c27326Csj = (C27326Csj) this.A01;
                c27326Csj.A01.A00 = ((List) this.A00).indexOf(bts);
                JWW jww = c27326Csj.A02;
                if (jww != null) {
                    jww.A00(bts);
                }
                return C0Es.A00;
            case 4:
                C24945Bny c24945Bny = (C24945Bny) this.A01;
                AbstractC26204CYl abstractC26204CYl = c24945Bny.A02;
                Context contextA0A = AbstractC22353AkE.A0A(this.A00);
                BTP btp3 = c24945Bny.A01;
                if (abstractC26204CYl instanceof C4g) {
                    z2 = true;
                    C24750yX.A0G(btp3, 1);
                    c41899JrK = (C41899JrK) C273418w.A0D(((C4g) abstractC26204CYl).A01.A01);
                    num = C0RG.A01;
                } else {
                    z2 = true;
                    C24750yX.A0G(btp3, 1);
                    c41899JrK = (C41899JrK) C273418w.A0D(((C25687C4h) abstractC26204CYl).A02.A02);
                    num = C0RG.A00;
                }
                BRZ brz = (BRZ) btp3.A00;
                String str3 = brz.A01;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = brz.A02;
                if (str4 == null) {
                    str4 = "";
                }
                c41899JrK.A04(contextA0A, num, str3, str4, z2);
                return C0Es.A00;
            case 5:
                C24945Bny c24945Bny2 = (C24945Bny) this.A01;
                AbstractC26204CYl abstractC26204CYl2 = c24945Bny2.A02;
                Context contextA0B2 = AbstractC22353AkE.A0B(this.A00);
                BTP btp4 = c24945Bny2.A01;
                if (abstractC26204CYl2 instanceof C4g) {
                    C24750yX.A0G(btp4, 1);
                    C23104AxB c23104AxB = ((C4g) abstractC26204CYl2).A01;
                    c41899JrK2 = (C41899JrK) C273418w.A0D(c23104AxB.A01);
                    fbUserSession = c23104AxB.A00;
                    num2 = C0RG.A01;
                } else {
                    C24750yX.A0G(btp4, 1);
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = ((C25687C4h) abstractC26204CYl2).A02;
                    c41899JrK2 = (C41899JrK) C273418w.A0D(magicModBackdropFragmentViewModel2.A02);
                    fbUserSession = magicModBackdropFragmentViewModel2.A01;
                    num2 = C0RG.A00;
                }
                BRZ brz2 = (BRZ) btp4.A00;
                String str5 = brz2.A01;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = brz2.A02;
                if (str6 == null) {
                    str6 = "";
                }
                c41899JrK2.A02(contextA0B2, fbUserSession, num2, str5, str6);
                return C0Es.A00;
            case 6:
                C24945Bny c24945Bny3 = (C24945Bny) this.A01;
                AbstractC26204CYl abstractC26204CYl3 = c24945Bny3.A02;
                Context contextA0B3 = AbstractC22353AkE.A0B(this.A00);
                BTP btp5 = c24945Bny3.A01;
                if (abstractC26204CYl3 instanceof C4g) {
                    z3 = true;
                    C24750yX.A0G(btp5, 1);
                    c41899JrK3 = (C41899JrK) C273418w.A0D(((C4g) abstractC26204CYl3).A01.A01);
                    num3 = C0RG.A01;
                } else {
                    z3 = true;
                    C24750yX.A0G(btp5, 1);
                    c41899JrK3 = (C41899JrK) C273418w.A0D(((C25687C4h) abstractC26204CYl3).A02.A02);
                    num3 = C0RG.A00;
                }
                BRZ brz3 = (BRZ) btp5.A00;
                String str7 = brz3.A01;
                if (str7 == null) {
                    str7 = "";
                }
                String str8 = brz3.A02;
                if (str8 == null) {
                    str8 = "";
                }
                c41899JrK3.A03(contextA0B3, num3, str7, str8, z3);
                return C0Es.A00;
            case 7:
                AbstractC26204CYl abstractC26204CYl4 = ((C24246Bch) this.A01).A01;
                BTP btp6 = (BTP) this.A00;
                if (abstractC26204CYl4 instanceof C4g) {
                    C24750yX.A0G(btp6, 0);
                    C23104AxB c23104AxB2 = ((C4g) abstractC26204CYl4).A01;
                    C0WC c0wc = c23104AxB2.A0A;
                    do {
                        value2 = c0wc.getValue();
                        c22381Akh = (C22381Akh) value2;
                        C22685Apl c22685Apl = (C22685Apl) c22381Akh.A04;
                        c22685AplA002 = null;
                        str = null;
                        String str9 = null;
                        if (c22685Apl != null) {
                            String str10 = ((BTR) btp6.A01).A01;
                            BTP btp7 = (BTP) C27790D4i.A00(c23104AxB2.A07);
                            if (btp7 != null && (btr2 = (BTR) btp7.A01) != null) {
                                str9 = btr2.A01;
                            }
                            c22685AplA002 = C22685Apl.A00(c22685Apl, btp6, null, AbstractC22354AkF.A0t(C24750yX.areEqual(str10, str9) ? 1 : 0), 46);
                        }
                    } while (!c0wc.AH4(value2, C22381Akh.A01(c22685AplA002, null, null, c22381Akh, null, null, null, 447, false)));
                } else {
                    C24750yX.A0G(btp6, 0);
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel3 = ((C25687C4h) abstractC26204CYl4).A02;
                    C0WC c0wc2 = magicModBackdropFragmentViewModel3.A0L;
                    do {
                        value = c0wc2.getValue();
                        c22379Akf = (C22379Akf) value;
                        C22685Apl c22685Apl2 = c22379Akf.A01;
                        c22685AplA00 = null;
                        str = null;
                        String str11 = null;
                        if (c22685Apl2 != null) {
                            String str12 = ((BTR) btp6.A01).A01;
                            BTP btp8 = (BTP) C27790D4i.A00(magicModBackdropFragmentViewModel3.A0C);
                            if (btp8 != null && (btr = (BTR) btp8.A01) != null) {
                                str11 = btr.A01;
                            }
                            c22685AplA00 = C22685Apl.A00(c22685Apl2, btp6, null, AbstractC22354AkF.A0t(C24750yX.areEqual(str12, str11) ? 1 : 0), 46);
                        }
                    } while (!c0wc2.AH4(value, C22379Akf.A01(null, c22685AplA00, null, null, c22379Akf, null, null, null, null, 1919, false, false)));
                }
                return C0Es.A00;
            case 8:
                C27484Cvt c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                AbstractC26204CYl abstractC26204CYl5 = ((C25120Bqn) this.A01).A00;
                String strA00 = c27484CvtA0P.A00();
                if (abstractC26204CYl5 instanceof C4g) {
                    C23104AxB c23104AxB3 = ((C4g) abstractC26204CYl5).A01;
                    if (strA00.length() != 0) {
                        C0WC c0wc3 = c23104AxB3.A0A;
                        if (strA00.equals(((C23958BSv) ((C22381Akh) c0wc3.getValue()).A00).A05)) {
                            z5 = true;
                            C0WC c0wc4 = c23104AxB3.A0A;
                            if (z5) {
                                do {
                                    value8 = c0wc4.getValue();
                                    c22381Akh2 = (C22381Akh) value8;
                                    c23958BSv2 = (C23958BSv) c22381Akh2.A00;
                                    num5 = C0RG.A01;
                                } while (!c0wc4.AH4(value8, C22381Akh.A01(null, null, C23958BSv.A00(null, c23958BSv2, num5, null, 79, true), c22381Akh2, null, null, null, 495, false)));
                                C22685Apl c22685Apl3 = (C22685Apl) ((C22381Akh) c0wc4.getValue()).A04;
                                if (c22685Apl3 != null) {
                                    do {
                                        value9 = c0wc4.getValue();
                                    } while (!c0wc4.AH4(value9, C22381Akh.A01(C22685Apl.A00(c22685Apl3, null, num5, null, 55), null, null, (C22381Akh) value9, null, null, null, 447, false)));
                                }
                            } else {
                                do {
                                    value10 = c0wc4.getValue();
                                    c22381Akh3 = (C22381Akh) value10;
                                    c23958BSv3 = (C23958BSv) c22381Akh3.A00;
                                    num6 = C0RG.A0C;
                                } while (!c0wc4.AH4(value10, C22381Akh.A01(null, null, C23958BSv.A00(null, c23958BSv3, num6, null, 79, true), c22381Akh3, null, null, null, 495, false)));
                                C22685Apl c22685Apl4 = (C22685Apl) ((C22381Akh) c0wc4.getValue()).A04;
                                if (c22685Apl4 != null) {
                                    do {
                                        value11 = c0wc4.getValue();
                                    } while (!c0wc4.AH4(value11, C22381Akh.A01(C22685Apl.A00(c22685Apl4, null, num6, null, 55), null, null, (C22381Akh) value11, null, null, null, 447, false)));
                                }
                            }
                        } else {
                            C22685Apl c22685Apl5 = (C22685Apl) ((C22381Akh) c0wc3.getValue()).A04;
                            boolean zEquals = strA00.equals((c22685Apl5 == null || (btp2 = (BTP) c22685Apl5.A02) == null) ? null : btp2.A02);
                            z5 = false;
                            if (zEquals) {
                            }
                            C0WC c0wc42 = c23104AxB3.A0A;
                            if (z5) {
                            }
                        }
                        return C0Es.A00;
                    }
                    C0WC c0wc5 = c23104AxB3.A0A;
                    do {
                        value12 = c0wc5.getValue();
                        c22381Akh4 = (C22381Akh) value12;
                    } while (!c0wc5.AH4(value12, C22381Akh.A01(null, null, C23958BSv.A00(null, (C23958BSv) c22381Akh4.A00, C0RG.A00, null, 79, false), c22381Akh4, null, null, null, 495, false)));
                } else {
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel4 = ((C25687C4h) abstractC26204CYl5).A02;
                    if (strA00.length() != 0) {
                        C0WC c0wc6 = magicModBackdropFragmentViewModel4.A0L;
                        if (strA00.equals(((C22379Akf) c0wc6.getValue()).A04.A05)) {
                            z4 = true;
                            C0WC c0wc7 = magicModBackdropFragmentViewModel4.A0L;
                            if (z4) {
                                do {
                                    value3 = c0wc7.getValue();
                                    c22379Akf2 = (C22379Akf) value3;
                                } while (!c0wc7.AH4(value3, C22379Akf.A01(null, null, null, C23958BSv.A00(null, c22379Akf2.A04, C0RG.A01, null, 79, true), c22379Akf2, null, null, null, null, 2015, false, false)));
                                C22685Apl c22685Apl6 = ((C22379Akf) c0wc7.getValue()).A01;
                                if (c22685Apl6 != null) {
                                    do {
                                        value4 = c0wc7.getValue();
                                    } while (!c0wc7.AH4(value4, C22379Akf.A01(null, C22685Apl.A00(c22685Apl6, null, C0RG.A0C, null, 55), null, null, (C22379Akf) value4, null, null, null, null, 1919, false, false)));
                                }
                            } else {
                                do {
                                    value5 = c0wc7.getValue();
                                    c22379Akf3 = (C22379Akf) value5;
                                    c23958BSv = c22379Akf3.A04;
                                    num4 = C0RG.A0C;
                                } while (!c0wc7.AH4(value5, C22379Akf.A01(null, null, null, C23958BSv.A00(null, c23958BSv, num4, null, 79, true), c22379Akf3, null, null, null, null, 2015, false, false)));
                                C22685Apl c22685Apl7 = ((C22379Akf) c0wc7.getValue()).A01;
                                if (c22685Apl7 != null) {
                                    do {
                                        value6 = c0wc7.getValue();
                                    } while (!c0wc7.AH4(value6, C22379Akf.A01(null, C22685Apl.A00(c22685Apl7, null, num4, null, 55), null, null, (C22379Akf) value6, null, null, null, null, 1919, false, false)));
                                }
                            }
                        } else {
                            C22685Apl c22685Apl8 = ((C22379Akf) c0wc6.getValue()).A01;
                            boolean zEquals2 = strA00.equals((c22685Apl8 == null || (btp = (BTP) c22685Apl8.A02) == null) ? null : btp.A02);
                            z4 = false;
                            if (zEquals2) {
                            }
                            C0WC c0wc72 = magicModBackdropFragmentViewModel4.A0L;
                            if (z4) {
                            }
                        }
                        return C0Es.A00;
                    }
                    C0WC c0wc8 = magicModBackdropFragmentViewModel4.A0L;
                    do {
                        value7 = c0wc8.getValue();
                        c22379Akf4 = (C22379Akf) value7;
                    } while (!c0wc8.AH4(value7, C22379Akf.A01(null, null, null, C23958BSv.A00(null, c22379Akf4.A04, C0RG.A00, null, 79, false), c22379Akf4, null, null, null, null, 2015, false, false)));
                }
                ((C2JG) this.A00).A03(c27484CvtA0P.A00());
                return C0Es.A00;
            case 9:
                C25687C4h c25687C4h = ((C24683Bjk) this.A01).A02;
                contextA0B = AbstractC22353AkE.A0B(this.A00);
                magicModBackdropFragmentViewModel = c25687C4h.A02;
                cyk = magicModBackdropFragmentViewModel.A0H;
                if (cyk != null && cyk.A01()) {
                    if (cyk.A01()) {
                        cyk.A00--;
                    }
                    viewModelScope = ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel);
                    interfaceC09350Kg = null;
                    i = 28;
                    AbstractC42681u7.A02(null, null, new C22378Ake(contextA0B, cyk, magicModBackdropFragmentViewModel, interfaceC09350Kg, i), viewModelScope, 3);
                }
                return C0Es.A00;
            case 10:
                C25687C4h c25687C4h2 = ((C24683Bjk) this.A01).A02;
                contextA0B = AbstractC22353AkE.A0B(this.A00);
                magicModBackdropFragmentViewModel = c25687C4h2.A02;
                cyk = magicModBackdropFragmentViewModel.A0H;
                if (cyk != null && cyk.A00()) {
                    if (cyk.A00()) {
                        cyk.A00++;
                    }
                    viewModelScope = ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel);
                    interfaceC09350Kg = null;
                    i = 27;
                    AbstractC42681u7.A02(null, null, new C22378Ake(contextA0B, cyk, magicModBackdropFragmentViewModel, interfaceC09350Kg, i), viewModelScope, 3);
                }
                return C0Es.A00;
            case 11:
                Function1 function12 = ((C24249Bck) this.A01).A02;
                C2JG c2jg = (C2JG) this.A00;
                z = true;
                AbstractC165617oR.A1Z(function12, !AbstractC165627oS.A1Y(c2jg));
                AbstractC22355AkG.A1P(c2jg, !AbstractC165627oS.A1Y(c2jg));
                return Boolean.valueOf(z);
            case 12:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                C24750yX.A0G(immutableCollection, 0);
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                ImmutableCollection immutableCollection2 = (ImmutableCollection) this.A00;
                C24750yX.A0F(immutableCollection2);
                linkedHashSetA1B.addAll(immutableCollection2);
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                while (c4ggA0e.hasNext()) {
                    MontageCard montageCard = (MontageCard) c4ggA0e.next();
                    long jA09 = AbstractC93734aB.A09(montageCard.A0G);
                    ConcurrentMap concurrentMap = ((C51442Pk) this.A01).A07;
                    C24750yX.A0C(concurrentMap);
                    Long lValueOf = Long.valueOf(jA09);
                    concurrentMap.put(lValueOf, new Present(montageCard));
                    linkedHashSetA1B.remove(lValueOf);
                }
                Iterator it = linkedHashSetA1B.iterator();
                while (it.hasNext()) {
                    long jA07 = AnonymousClass001.A07(it.next());
                    ConcurrentMap concurrentMap2 = ((C51442Pk) this.A01).A07;
                    C24750yX.A0C(concurrentMap2);
                    concurrentMap2.put(Long.valueOf(jA07), Absent.INSTANCE);
                }
                return C0Es.A00;
            case 13:
                InboxTrayActiveNowListBottomsheetFragment inboxTrayActiveNowListBottomsheetFragment = (InboxTrayActiveNowListBottomsheetFragment) this.A01;
                C48U c48u = (C48U) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                if (c48u != null) {
                    InboxTrayActiveNowListBottomsheetFragment.A06(c48u, inboxTrayActiveNowListBottomsheetFragment);
                }
                inboxTrayActiveNowListBottomsheetFragment.A10();
                return C0Es.A00;
            case 14:
                CL0 cl0 = (CL0) obj;
                C24750yX.A0G(cl0, 0);
                MusicStickerPickerUiState musicStickerPickerUiState2 = (MusicStickerPickerUiState) ((C0WF) this.A00).getValue();
                if (musicStickerPickerUiState2 != null) {
                    MusicData musicData = musicStickerPickerUiState2.A04;
                    long j = musicStickerPickerUiState2.A01;
                    long j2 = musicStickerPickerUiState2.A00;
                    MontageStickerOverlayBounds montageStickerOverlayBounds = musicStickerPickerUiState2.A02;
                    boolean z6 = musicStickerPickerUiState2.A05;
                    C24750yX.A0G(musicData, 1);
                    musicStickerPickerUiState = new MusicStickerPickerUiState(montageStickerOverlayBounds, cl0, musicData, j, j2, z6);
                    AbstractC22356AkH.A1U(((C4d) this.A01).A04.A00, musicStickerPickerUiState);
                }
                return C0Es.A00;
            case 15:
                long jA072 = AnonymousClass001.A07(obj);
                MusicStickerPickerUiState musicStickerPickerUiState3 = (MusicStickerPickerUiState) ((C0WF) this.A00).getValue();
                if (musicStickerPickerUiState3 != null) {
                    CL0 cl02 = musicStickerPickerUiState3.A03;
                    MusicData musicData2 = musicStickerPickerUiState3.A04;
                    long j3 = musicStickerPickerUiState3.A00;
                    MontageStickerOverlayBounds montageStickerOverlayBounds2 = musicStickerPickerUiState3.A02;
                    boolean z7 = musicStickerPickerUiState3.A05;
                    C24750yX.A0I(cl02, musicData2);
                    musicStickerPickerUiState = new MusicStickerPickerUiState(montageStickerOverlayBounds2, cl02, musicData2, jA072, j3, z7);
                    AbstractC22356AkH.A1U(((C4d) this.A01).A04.A00, musicStickerPickerUiState);
                }
                return C0Es.A00;
            case 16:
                ((C31963EwT) this.A01).A00.A00((MontageMusicSticker) this.A00, false);
                return C0Es.A00;
            case 17:
                function1 = ((C25150BrH) this.A01).A01;
                objA08 = this.A00;
                function1.invoke(objA08);
                return C0Es.A00;
            case 18:
                C24750yX.A0G(obj, 0);
                C24850BmR c24850BmR = (C24850BmR) this.A01;
                if (((AtomicBoolean) AbstractC22352AkD.A0n(this.A00)).getAndSet(false)) {
                    C137236bs c137236bs = c24850BmR.A05;
                    AbstractC167517se.A02(c137236bs, c24850BmR.A0C.A05 ? ActivateText.A04 : ActivateText.A03);
                    AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                }
                return C0Es.A00;
            case 19:
                C24750yX.A0G(obj, 0);
                ((AtomicBoolean) AbstractC22352AkD.A0n(this.A00)).getAndSet(true);
                return C0Es.A00;
            case 20:
                InterfaceC22198AhW interfaceC22198AhW = (InterfaceC22198AhW) this.A01;
                if (interfaceC22198AhW != null) {
                    interfaceC22198AhW.BSu((List) this.A00);
                }
                return C0Es.A00;
            case 21:
                String str13 = (String) obj;
                C24750yX.A0G(str13, 0);
                C25693C4o c25693C4o = (C25693C4o) this.A01;
                BRQ brq = (BRQ) this.A00;
                FbUserSession fbUserSession2 = c25693C4o.A04;
                if (fbUserSession2 != null) {
                    ThreadKey threadKey3 = brq.A03;
                    if (threadKey3 != null) {
                        AbstractC272018e.A05(68991);
                        Context context = c25693C4o.A00;
                        str = "context";
                        if (context != null) {
                            NavigationTrigger navigationTrigger = brq.A04;
                            Note note = c25693C4o.A0A;
                            if (note == null) {
                                str = "note";
                            } else {
                                DWu dWuA00 = DWu.A00(context, threadKey3, navigationTrigger, new DWr(context, note, null, brq, null, null, "combined_viewer", false), ImmutableList.m411of((Object) new C149926yW(fbUserSession2, context)));
                                String strA0j = AbstractC93744aC.A0j();
                                C113905Vz c113905Vz = new C113905Vz();
                                c113905Vz.A03("");
                                c113905Vz.A02 = str13;
                                c113905Vz.A0A = strA0j;
                                DWu.A02(fbUserSession2, dWuA00, new C5W2(c113905Vz), AbstractC147366u7.A00(C0RG.A00));
                                FhG fhG = ((EW8) c25693C4o).A03;
                                if (fhG != null) {
                                    User user = c25693C4o.A0G;
                                    if (user == null) {
                                        str = "paramUser";
                                    } else {
                                        fhG.A0A(user);
                                    }
                                }
                            }
                        }
                    }
                    c25693C4o.A0I = false;
                    C25693C4o.A02(c25693C4o);
                    AbstractC22359AkK.A1O(c25693C4o);
                    C25693C4o.A01(c25693C4o);
                    AbstractC22363AkO.A14(c25693C4o);
                    C25693C4o.A03(c25693C4o);
                    return C0Es.A00;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 22:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                Number number = (Number) mailboxNullable.value;
                if (number == null) {
                    throw AnonymousClass001.A0P("AdvancedCrypto : Mailbox callback is null for fetchThreadIdWithMsysThreadPK");
                }
                C29705Dwy c29705Dwy = new C29705Dwy(number.longValue(), this.A01, 8);
                C29959E3a c29959E3a = new C29959E3a(this.A00, 35);
                C479529d c479529d = new C479529d();
                c29705Dwy.invoke(c479529d.A00(c29959E3a, true, false));
                return c479529d.A00;
            case 23:
                CSR csr = (CSR) obj;
                B61 b61 = (B61) this.A01;
                EAK eak = b61.A07;
                if (eak != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    ThreadSummary threadSummary = csr.A00;
                    ImmutableMap immutableMap = csr.A01;
                    C27148Cpf c27148Cpf = b61.A04;
                    if (c27148Cpf == null) {
                        str2 = "groupUsersListItemCreator";
                    } else {
                        FbUserSession fbUserSession3 = b61.A00;
                        if (fbUserSession3 == null) {
                            str2 = "fbUserSession";
                        } else {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            if (threadSummary != null && immutableMap != null) {
                                C4GG c4ggA0e2 = C18N.A0e(threadSummary.A1B);
                                while (c4ggA0e2.hasNext()) {
                                    ThreadParticipant threadParticipant = (ThreadParticipant) c4ggA0e2.next();
                                    C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(c27148Cpf.A01);
                                    C24750yX.A0F(threadParticipant);
                                    C28565Dct c28565DctA01 = ((C3LJ) C273418w.A0D(c27148Cpf.A00)).A01(fbUserSession3, c113355Tl.A02(threadSummary, C2NN.A00(threadParticipant)), threadParticipant, threadSummary, immutableMap);
                                    if (c28565DctA01 != null) {
                                        arrayListA0t.add(c28565DctA01);
                                    }
                                }
                                C0VB.A01(arrayListA0t);
                            }
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            Iterator it2 = arrayListA0t.iterator();
                            while (it2.hasNext()) {
                                C28565Dct c28565Dct = (C28565Dct) it2.next();
                                ThreadKey threadKey4 = (ThreadKey) this.A00;
                                String str14 = c28565Dct.A03.A0n.f3830id;
                                C24750yX.A0C(str14);
                                FbUserSession fbUserSession4 = b61.A00;
                                str = "fbUserSession";
                                if (fbUserSession4 != null) {
                                    C2AH c2ahAjp = eak.Ajp(fbUserSession4, threadKey4, str14);
                                    C1XH c1xh = b61.A03;
                                    str2 = "ebMinosGatingUtil";
                                    if (c1xh != null) {
                                        if (C18N.A1X(c1xh.A00, 36315726624729201L)) {
                                            FbUserSession fbUserSession5 = b61.A00;
                                            if (fbUserSession5 != null) {
                                                C1XH c1xh2 = b61.A03;
                                                if (c1xh2 != null) {
                                                    listenableFutureA09 = eak.B0c(fbUserSession5, str14, C18N.A1X(c1xh2.A00, 36316727349423604L));
                                                }
                                            }
                                        } else {
                                            listenableFutureA09 = C1E6.A09(ImmutableList.m410of());
                                        }
                                        C24750yX.A0F(listenableFutureA09);
                                        C2AH c2ahA02 = C2AA.A02(new C28510Dc0((Function1) E0I.A00, 11), C1E6.A03(c2ahAjp, listenableFutureA09), C273418w.A0E(b61.A0A));
                                        C24750yX.A0F(c2ahA02);
                                        arrayListA0t2.add(c2ahA02);
                                    }
                                }
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                                break;
                            }
                            C273418w.A0J(b61.A0A, new C28527DcH(2, arrayListA0t, this.A00, csr, mapA0w, b61), C1E6.A01(arrayListA0t2));
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 24:
                CSR csr2 = (CSR) obj;
                B62 b62 = (B62) this.A01;
                EAK eak2 = b62.A07;
                if (eak2 != null) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    ThreadSummary threadSummary2 = csr2.A00;
                    ImmutableMap immutableMap2 = csr2.A01;
                    C27149Cpg c27149Cpg = b62.A03;
                    if (c27149Cpg == null) {
                        str = "userKeysListItemCreator";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    FbUserSession fbUserSession6 = b62.A00;
                    if (fbUserSession6 != null) {
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        if (threadSummary2 != null && immutableMap2 != null) {
                            C4GG c4ggA0e3 = C18N.A0e(threadSummary2.A1B);
                            while (c4ggA0e3.hasNext()) {
                                ThreadParticipant threadParticipant2 = (ThreadParticipant) c4ggA0e3.next();
                                C113355Tl c113355Tl2 = (C113355Tl) C273418w.A0D(c27149Cpg.A01);
                                C24750yX.A0F(threadParticipant2);
                                C28565Dct c28565DctA012 = ((C3LJ) C273418w.A0D(c27149Cpg.A00)).A01(fbUserSession6, c113355Tl2.A02(threadSummary2, C2NN.A00(threadParticipant2)), threadParticipant2, threadSummary2, immutableMap2);
                                if (c28565DctA012 != null) {
                                    arrayListA0t3.add(c28565DctA012);
                                }
                            }
                            C0VB.A01(arrayListA0t3);
                        }
                        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t3);
                        Iterator it3 = arrayListA0t3.iterator();
                        while (it3.hasNext()) {
                            arrayListA1R.add(((C28565Dct) it3.next()).A03.A0n.f3830id);
                        }
                        D4A d4a = D4A.A01;
                        ThreadKey threadKey5 = (ThreadKey) this.A00;
                        FbUserSession fbUserSession7 = b62.A00;
                        if (fbUserSession7 != null) {
                            C273418w.A0J(b62.A0A, new C28520DcA(8, arrayListA0t3, b62, mapA0w2), C1E6.A01(d4a.A00(fbUserSession7, threadKey5, eak2, arrayListA1R)));
                        }
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 25:
                return new C23147Axz((FbUserSession) this.A00, (ThreadKey) this.A01);
            case 26:
                Context context2 = (Context) obj;
                C24750yX.A0G(context2, 0);
                if (C18N.A1X(C1CO.A0B(this.A00, 0), 36323766785626752L)) {
                    z = true;
                    if (!AbstractC31971Xk.A00(context2)) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 27:
                A03((MediaResource) obj);
                return C0Es.A00;
            case 28:
                C9HX c9hx = (C9HX) obj;
                C24750yX.A0G(c9hx, 0);
                C23065AwW c23065AwW = (C23065AwW) this.A01;
                float f = NestedScrollView.A0T;
                c23065AwW.A08.A0t();
                c23065AwW.A0S = false;
                InterfaceC880948m interfaceC880948m = c23065AwW.A0P;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c23065AwW.A0P = null;
                C23065AwW.A02(c23065AwW, 1000L);
                C25694C4p c25694C4p = ((C26945Cm9) this.A00).A00;
                C143526nJ c143526nJ = c25694C4p.A0D;
                C113905Vz c113905Vz2 = new C113905Vz();
                String str15 = c9hx.A06;
                if (str15 == null) {
                    str15 = c9hx.A0B;
                }
                c113905Vz2.A02 = str15;
                AbstractC22356AkH.A1Q(C28484Dba.A00, c113905Vz2, C0RG.A01, String.valueOf(c9hx.A01));
                c143526nJ.ARc(AbstractC1519979g.A00(c113905Vz2, AbstractC147366u7.A00(C0RG.A00), null));
                c143526nJ.ARc(new QuickReplyTapLoggingEvent(c9hx, false, true, false));
                AwE awE = ((AbstractC142366lK) c25694C4p).A05;
                if (awE != null) {
                    AwE.A03(awE, false, true, false);
                }
                return C0Es.A00;
            case 29:
                C150756zr c150756zr = (C150756zr) obj;
                C6i1 c6i1 = (C6i1) this.A01;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                Fragment fragment = c6i1.A03;
                obj3 = fragment;
                if (fragment != null) {
                    c150756zr.A01 = fragment;
                    C149666y5 c149666y5 = (C149666y5) c6i1.A12.getValue();
                    obj2 = c149666y5;
                    if (c149666y5 != null) {
                        c150756zr.A04 = c149666y5;
                        c150756zr.A03 = c6i1.A0K();
                        threadKey = c6i1.A0a;
                        if (threadKey != null) {
                            c150756zr.A02 = threadKey;
                            c150756zr.A00(((C113775Vj) this.A00).A00(threadKey, false));
                            return new C150766zs(c150756zr);
                        }
                        Preconditions.checkNotNull(threadKey);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(obj2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case 30:
                C149636y2 c149636y2 = (C149636y2) obj;
                C4r c4r = (C4r) this.A01;
                InterfaceC12750aj interfaceC12750aj = c4r.A0R;
                obj3 = interfaceC12750aj;
                if (interfaceC12750aj != null) {
                    c149636y2.A0B = interfaceC12750aj;
                    c149636y2.A03((C149666y5) c4r.A12.getValue());
                    c149636y2.A02(c4r.A0H);
                    c149636y2.A01(c4r.A05);
                    c149636y2.A04 = c4r.A0k;
                    c149636y2.A02 = c4r.A0K();
                    c149636y2.A09 = c4r.A0r;
                    Context context3 = c4r.A00;
                    C0X0 c0x0 = c4r.A04;
                    ThreadKey threadKey6 = c4r.A0a;
                    c149636y2.A03 = new C149676y6(context3, c0x0, threadKey6);
                    c149636y2.A08 = c4r.A0X();
                    c149636y2.A00(((C113775Vj) this.A00).A00(threadKey6, false));
                    return new C149696y8(c149636y2);
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case 31:
                C149866yP c149866yP = (C149866yP) obj;
                C4r c4r2 = (C4r) this.A01;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                AJc aJc = c4r2.A0I;
                obj3 = aJc;
                if (aJc != null) {
                    c149866yP.A04 = aJc;
                    FbUserSession fbUserSession8 = c4r2.A05;
                    obj2 = fbUserSession8;
                    if (fbUserSession8 != null) {
                        c149866yP.A01 = fbUserSession8;
                        threadKey = c4r2.A0a;
                        if (threadKey != null) {
                            c149866yP.A02 = threadKey;
                            c149866yP.A03 = c4r2.A0K();
                            int iA00 = ((C113775Vj) this.A00).A00(threadKey, false);
                            Integer numValueOf = Integer.valueOf(iA00);
                            if (numValueOf != null) {
                                c149866yP.A00 = iA00;
                                c4r2.A0S.getValue();
                                c149866yP.A05 = Long.valueOf(C18N.A0B(C1CO.A08(), 36604683413953808L));
                                return new C6yQ(c149866yP);
                            }
                            Preconditions.checkNotNull(numValueOf);
                        } else {
                            Preconditions.checkNotNull(threadKey);
                        }
                    } else {
                        Preconditions.checkNotNull(obj2);
                    }
                } else {
                    Preconditions.checkNotNull(obj3);
                }
                throw C0RU.createAndThrow();
            case 32:
                C148916wo c148916wo = (C148916wo) obj;
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A01;
                C148926wp c148926wp = (C148926wp) AbstractC272018e.A05(83007);
                Preconditions.checkNotNull(c148926wp);
                c148916wo.A00 = c148926wp;
                C0K4 c0k4 = (C0K4) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                InterfaceC165107nL interfaceC165107nL = (InterfaceC165107nL) c0k4.getValue();
                obj3 = interfaceC165107nL;
                if (interfaceC165107nL != null) {
                    c148916wo.A01 = interfaceC165107nL;
                    boolean zA10 = abstractC22421AlL.A10();
                    Object objValueOf = Boolean.valueOf(zA10);
                    obj2 = objValueOf;
                    if (objValueOf != null) {
                        c148916wo.A02 = zA10;
                        return new C148936wq(c148916wo);
                    }
                    Preconditions.checkNotNull(obj2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                final C148966wt c148966wt = (C148966wt) obj;
                List list = (List) this.A00;
                obj3 = list;
                if (list != null) {
                    c148966wt.A02 = list;
                    AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) this.A01;
                    C146356sR c146356sR = abstractC22421AlL2.A0o;
                    obj2 = c146356sR;
                    if (c146356sR != null) {
                        c148966wt.A00 = c146356sR;
                        c148966wt.A01 = abstractC22421AlL2.A0a.A06.toString();
                        c148966wt.A03 = C148996ww.A00;
                        return new InterfaceC164527mK(c148966wt) { // from class: X.6wx
                            public HashSet A00;
                            public boolean A01;
                            public final C146906tL A02 = new C146906tL();
                            public final EBO A03;
                            public final String A04;
                            public final List A05;
                            public final Function1 A06;

                            {
                                this.A05 = c148966wt.A02;
                                this.A04 = c148966wt.A01;
                                this.A06 = c148966wt.A03;
                                EBO ebo = c148966wt.A00;
                                if (ebo == null) {
                                    Preconditions.checkNotNull(ebo);
                                    throw C0RU.createAndThrow();
                                }
                                this.A03 = ebo;
                                this.A00 = null;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "TypingLatencyLoggerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs2, ComposerEvent composerEvent) {
                                C1511471m c1511471m;
                                if (composerEvent instanceof DataSourceComposerEvent) {
                                    Object obj4 = ((DataSourceComposerEvent) composerEvent).A00;
                                    if (obj4 instanceof C60X) {
                                        Function1 function13 = this.A06;
                                        C146906tL c146906tL = this.A02;
                                        C24750yX.A0G(obj4, 0);
                                        C24750yX.A0G(function13, 1);
                                        C24750yX.A0G(c146906tL, 2);
                                        Map map = (Map) function13.invoke(obj4);
                                        if (map == null || (c1511471m = (C1511471m) c146906tL.A00) == null) {
                                            return;
                                        }
                                        c1511471m.A00 = map;
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs2, boolean z8) {
                                if (this.A01) {
                                    return;
                                }
                                List list2 = this.A05;
                                AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                                EBO ebo = this.A03;
                                String str16 = this.A04;
                                C146906tL c146906tL = this.A02;
                                C24750yX.A0G(list2, 0);
                                C24750yX.A0G(anonymousClass705, 1);
                                C24750yX.A0G(ebo, 2);
                                C24750yX.A0G(c146906tL, 4);
                                if (list2.isEmpty()) {
                                    throw AnonymousClass001.A0L("Must provide at least one markerId");
                                }
                                C273418w c273418wA00 = C273518x.A00(16494);
                                C1510771f c1510771f = anonymousClass705.A00;
                                if (c1510771f != null) {
                                    C1511471m c1511471m = new C1511471m((QuickPerformanceLogger) c273418wA00.A00.get(), ebo, str16, list2);
                                    c146906tL.A00 = c1511471m;
                                    if (c1510771f.A00 != null) {
                                        throw AnonymousClass001.A0P("Can only have one logger for typing latency");
                                    }
                                    c1510771f.A00 = c1511471m;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(obj2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case 34:
                final C1724083h c1724083h = (C1724083h) obj;
                ThreadKey threadKey7 = ((AbstractC22421AlL) this.A01).A0a;
                obj3 = threadKey7;
                if (threadKey7 != null) {
                    c1724083h.A01 = threadKey7;
                    c1724083h.A00 = 60491570;
                    UserFlowLogger userFlowLogger = (UserFlowLogger) AbstractC165617oR.A0o(this.A00);
                    obj2 = userFlowLogger;
                    if (userFlowLogger != null) {
                        c1724083h.A02 = userFlowLogger;
                        return new InterfaceC164527mK(c1724083h) { // from class: X.83i
                            public HashSet A00;
                            public boolean A01;
                            public final int A02;
                            public final ThreadKey A03;
                            public final UserFlowLogger A04;
                            public final C146906tL A05;

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v4, types: [com.facebook.quicklog.reliability.UserFlowLogger] */
                            /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Integer, java.lang.Number] */
                            {
                                HashMap map = new HashMap();
                                C146906tL c146906tL = new C146906tL();
                                c146906tL.A00 = map;
                                this.A05 = c146906tL;
                                ThreadKey threadKey8 = c1724083h.A01;
                                ThreadKey threadKey9 = threadKey8;
                                if (threadKey8 != null) {
                                    this.A03 = threadKey8;
                                    ?? r0 = c1724083h.A02;
                                    threadKey9 = r0;
                                    if (r0 != 0) {
                                        this.A04 = r0;
                                        ?? ValueOf = Integer.valueOf(c1724083h.A00);
                                        threadKey9 = ValueOf;
                                        if (ValueOf != 0) {
                                            this.A02 = ValueOf.intValue();
                                            this.A00 = null;
                                            return;
                                        }
                                    }
                                }
                                Preconditions.checkNotNull(threadKey9);
                                throw C0RU.createAndThrow();
                            }

                            private void A00() {
                                if (this.A01) {
                                    return;
                                }
                                C146906tL c146906tL = this.A05;
                                C24750yX.A0G(c146906tL, 0);
                                c146906tL.A00 = new HashMap();
                                this.A01 = true;
                            }

                            public static final void A01(UserFlowLogger userFlowLogger2, C80L c80l, Integer num7, Map map, boolean z8) {
                                C86E c86e = (C86E) map.get(c80l);
                                if (c86e != null) {
                                    String str16 = z8 ? "success" : "fail";
                                    String strA0Z = AbstractC10760Rg.A0Z(num7.intValue() != 0 ? "SEARCH" : "NONE", "_end");
                                    userFlowLogger2.markPointWithEditor(c86e.A00, strA0Z).addPointData("status", str16).markerEditingCompleted();
                                    userFlowLogger2.markPointWithEditor(c86e.A01, strA0Z).addPointData("status", str16).markerEditingCompleted();
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DestroyActivityEvent.class, ComposeMessageUserFlowEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "ComposeMessageUserFlowLoggerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs2, ComposerEvent composerEvent) {
                                if (!(composerEvent instanceof ComposeMessageUserFlowEvent)) {
                                    if (composerEvent instanceof DestroyActivityEvent) {
                                        A00();
                                        UserFlowLogger userFlowLogger2 = this.A04;
                                        C146906tL c146906tL = this.A05;
                                        C24750yX.A0G(userFlowLogger2, 0);
                                        C24750yX.A0G(c146906tL, 1);
                                        for (C80L c80l : C80L.values()) {
                                            Object objA02 = c146906tL.A00;
                                            if (objA02 == null) {
                                                objA02 = c146906tL.A02();
                                            }
                                            C86E c86e = (C86E) ((Map) objA02).remove(c80l);
                                            if (c86e != null) {
                                                userFlowLogger2.flowEndCancel(c86e.A00, CancelReason.USER_CANCELLED);
                                                userFlowLogger2.flowEndCancel(c86e.A01, CancelReason.USER_CANCELLED);
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                }
                                A00();
                                UserFlowLogger userFlowLogger3 = this.A04;
                                ThreadKey threadKey8 = this.A03;
                                int i2 = this.A02;
                                ComposeMessageUserFlowEvent composeMessageUserFlowEvent = (ComposeMessageUserFlowEvent) composerEvent;
                                C146906tL c146906tL2 = this.A05;
                                C24750yX.A0G(userFlowLogger3, 0);
                                C24750yX.A0G(threadKey8, 1);
                                C24750yX.A0G(composeMessageUserFlowEvent, 3);
                                C24750yX.A0G(c146906tL2, 4);
                                switch (composeMessageUserFlowEvent.A01.intValue()) {
                                    case 0:
                                        Object objA022 = c146906tL2.A00;
                                        if (objA022 == null) {
                                            objA022 = c146906tL2.A02();
                                        }
                                        Map map = (Map) objA022;
                                        C80L c80l2 = composeMessageUserFlowEvent.A00;
                                        if (!map.containsKey(c80l2)) {
                                            long jGenerateNewFlowId = userFlowLogger3.generateNewFlowId(60497832);
                                            long jGenerateNewFlowId2 = userFlowLogger3.generateNewFlowId(i2);
                                            map.put(c80l2, new C86E(jGenerateNewFlowId, jGenerateNewFlowId2));
                                            String strA0U = ThreadKey.A0U(threadKey8);
                                            if (strA0U == null) {
                                                C24750yX.A0F(strA0U);
                                            }
                                            String string = c80l2.toString();
                                            Locale locale = Locale.ROOT;
                                            String lowerCase = string.toLowerCase(locale);
                                            C24750yX.A0C(lowerCase);
                                            userFlowLogger3.flowStart(jGenerateNewFlowId, new UserFlowConfig("stax_composer_plugin", false));
                                            userFlowLogger3.flowAnnotateWithCrucialData(jGenerateNewFlowId, "thread_type", strA0U);
                                            userFlowLogger3.flowAnnotateWithCrucialData(jGenerateNewFlowId, "message_type", lowerCase);
                                            String lowerCase2 = string.toLowerCase(locale);
                                            C24750yX.A0C(lowerCase2);
                                            userFlowLogger3.flowStart(jGenerateNewFlowId2, new UserFlowConfig("stax_composer_plugin", false));
                                            userFlowLogger3.flowAnnotateWithCrucialData(jGenerateNewFlowId2, "thread_type", strA0U);
                                            userFlowLogger3.flowAnnotateWithCrucialData(jGenerateNewFlowId2, "message_type", lowerCase2);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        C86E c86e2 = (C86E) ((Map) c146906tL2.A02()).remove(composeMessageUserFlowEvent.A00);
                                        if (c86e2 != null) {
                                            userFlowLogger3.flowEndCancel(c86e2.A00, CancelReason.USER_CANCELLED);
                                            userFlowLogger3.flowEndCancel(c86e2.A01, CancelReason.USER_CANCELLED);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        C80L c80l3 = composeMessageUserFlowEvent.A00;
                                        Object objA023 = c146906tL2.A00;
                                        if (objA023 == null) {
                                            objA023 = c146906tL2.A02();
                                        }
                                        C86E c86e3 = (C86E) ((Map) objA023).remove(c80l3);
                                        if (c86e3 != null) {
                                            userFlowLogger3.flowEndSuccess(c86e3.A00);
                                            userFlowLogger3.flowEndSuccess(c86e3.A01);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        C80L c80l4 = composeMessageUserFlowEvent.A00;
                                        Integer num7 = composeMessageUserFlowEvent.A02;
                                        C86E c86e4 = (C86E) ((Map) c146906tL2.A02()).get(c80l4);
                                        if (c86e4 != null) {
                                            String strA0Z = AbstractC10760Rg.A0Z(num7.intValue() != 0 ? "SEARCH" : "NONE", "_start");
                                            userFlowLogger3.flowMarkPoint(c86e4.A00, strA0Z);
                                            userFlowLogger3.flowMarkPoint(c86e4.A01, strA0Z);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        A01(userFlowLogger3, composeMessageUserFlowEvent.A00, composeMessageUserFlowEvent.A02, (Map) c146906tL2.A02(), true);
                                        break;
                                    case 6:
                                        A01(userFlowLogger3, composeMessageUserFlowEvent.A00, composeMessageUserFlowEvent.A02, (Map) c146906tL2.A02(), false);
                                        break;
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs2, boolean z8) {
                                if (z8) {
                                    return;
                                }
                                A00();
                            }
                        };
                    }
                    Preconditions.checkNotNull(obj2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                final C149146xF c149146xF = (C149146xF) obj;
                C273418w c273418w = (C273418w) this.A00;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                InterfaceC112105Nb interfaceC112105NbA00 = ((C112095Na) C273418w.A0D(c273418w)).A00(((AbstractC22421AlL) this.A01).A0t);
                obj3 = interfaceC112105NbA00;
                if (interfaceC112105NbA00 != null) {
                    c149146xF.A00 = interfaceC112105NbA00;
                    return new InterfaceC164527mK(c149146xF) { // from class: X.6xG
                        public HashSet A00;
                        public boolean A01;
                        public final InterfaceC22134AgK A02;

                        {
                            InterfaceC22134AgK interfaceC22134AgK = c149146xF.A00;
                            if (interfaceC22134AgK == null) {
                                Preconditions.checkNotNull(interfaceC22134AgK);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = interfaceC22134AgK;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(MessageSentEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "ResetAnchorOnSendPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs2, ComposerEvent composerEvent) {
                            if (composerEvent instanceof MessageSentEvent) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                InterfaceC22134AgK interfaceC22134AgK = this.A02;
                                C24750yX.A0G(interfaceC22134AgK, 0);
                                interfaceC22134AgK.AFN(false);
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs2, boolean z8) {
                            if (z8 || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case 36:
                final C149376xc c149376xc = (C149376xc) obj;
                AbstractC22421AlL abstractC22421AlL3 = (AbstractC22421AlL) this.A01;
                ImmutableSet immutableSet5 = AbstractC22421AlL.A1Z;
                c149376xc.A00 = abstractC22421AlL3.A03;
                EnumC147206tq enumC147206tq = (EnumC147206tq) this.A00;
                obj3 = enumC147206tq;
                if (enumC147206tq != null) {
                    c149376xc.A01 = enumC147206tq;
                    return new InterfaceC164527mK(c149376xc) { // from class: X.6xd
                        public HashSet A00;
                        public boolean A01;
                        public final Fragment A02;
                        public final EnumC147206tq A03;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            Fragment fragment2 = c149376xc.A00;
                            Fragment fragment3 = fragment2;
                            if (fragment2 != null) {
                                this.A02 = fragment2;
                                EnumC147206tq enumC147206tq2 = c149376xc.A01;
                                fragment3 = enumC147206tq2;
                                if (enumC147206tq2 != 0) {
                                    this.A03 = enumC147206tq2;
                                    this.A00 = null;
                                    return;
                                }
                            }
                            Preconditions.checkNotNull(fragment3);
                            throw C0RU.createAndThrow();
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(ActivateStickers.class, ActivateSuggested.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "GeneratedStickerNuxPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs2, ComposerEvent composerEvent) {
                            if (!(composerEvent instanceof ActivateSuggested)) {
                                if (composerEvent instanceof ActivateStickers) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    Fragment fragment2 = this.A02;
                                    EnumC147206tq enumC147206tq2 = this.A03;
                                    C24750yX.A0G(c137236bs2, 0);
                                    C18Q.A0W(fragment2, enumC147206tq2, capabilities);
                                    Context context4 = c137236bs2.A00;
                                    if (fragment2.isAdded() && fragment2.mView != null && capabilities.A00(149)) {
                                        AbstractC272018e.A05(82114);
                                        D0G.A00(context4, new C112925Rc(fragment2), enumC147206tq2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (!this.A01) {
                                this.A01 = true;
                            }
                            Fragment fragment3 = this.A02;
                            EnumC147206tq enumC147206tq3 = this.A03;
                            C1509770r c1509770r = (C1509770r) InterfaceC1518978u.A00(interfaceC1518978u, C1509770r.class);
                            C24750yX.A0G(c137236bs2, 0);
                            C18Q.A0J(1, fragment3, enumC147206tq3, c1509770r, capabilities);
                            Context context5 = c137236bs2.A00;
                            if (fragment3.isAdded() && fragment3.mView != null && capabilities.A00(149)) {
                                AbstractC272018e.A05(82114);
                                if (D0G.A00(context5, new C112925Rc(fragment3), enumC147206tq3)) {
                                    C157847aj c157847aj = new C157847aj(c1509770r);
                                    c157847aj.A03 = true;
                                    interfaceC1518978u.Cvj(new C1509770r(c157847aj));
                                }
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs2, boolean z8) {
                            if (z8 || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C147346u5 c147346u5 = (C147346u5) obj;
                AbstractC22421AlL abstractC22421AlL4 = (AbstractC22421AlL) this.A01;
                c147346u5.A01 = abstractC22421AlL4.A0C().A0A(EnumC34131dQ.A4h, C18P.A0A(abstractC22421AlL4.A0w));
                c147346u5.A02 = abstractC22421AlL4.A04;
                c147346u5.A04 = (Emoji) abstractC22421AlL4.A0z.getValue();
                c147346u5.A03 = abstractC22421AlL4.A0K();
                int iA002 = ((C113775Vj) this.A00).A00(abstractC22421AlL4.A0a, true);
                Object objValueOf2 = Integer.valueOf(iA002);
                obj3 = objValueOf2;
                if (objValueOf2 != null) {
                    c147346u5.A00 = iA002;
                    return new C147416uC(c147346u5);
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C148006vB c148006vB = (C148006vB) obj;
                C0K4 c0k42 = (C0K4) this.A00;
                ImmutableSet immutableSet6 = AbstractC22421AlL.A1Z;
                InterfaceC165107nL interfaceC165107nL2 = (InterfaceC165107nL) c0k42.getValue();
                obj3 = interfaceC165107nL2;
                if (interfaceC165107nL2 != null) {
                    c148006vB.A00 = interfaceC165107nL2;
                    c148006vB.A01 = (L77) AbstractC165617oR.A0o(this.A01);
                    return new C148096vK(c148006vB);
                }
                Preconditions.checkNotNull(obj3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C89744Gn c89744Gn = ((C9O7) this.A01).A02;
                if (c89744Gn != null) {
                    C170877yM c170877yM = new C170877yM();
                    c170877yM.A02(CancelMessageEditEvent.A03);
                    c89744Gn.A00(c170877yM);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                Object obj4 = this.A00;
                c49412FrA0g.A02(C22595AoE.A00(obj4, 5), new Object[]{obj4});
                BtA btA = (BtA) this.A01;
                c49412FrA0g.A02(C22595AoE.A00(btA, 6), AbstractC93744aC.A1a(btA.A04));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c145426qg = (C145426qg) this.A00;
                threadKey2 = (ThreadKey) this.A01;
                enumC168457uG = EnumC168457uG.A02;
                c145426qg.A00(enumC168457uG, threadKey2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c145426qg = (C145426qg) this.A00;
                threadKey2 = (ThreadKey) this.A01;
                enumC168457uG = EnumC168457uG.A04;
                c145426qg.A00(enumC168457uG, threadKey2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A02((C46107LqW) obj);
                return C0Es.A00;
            case 44:
                C1075453g c1075453g = (C1075453g) this.A00;
                if (!AbstractC22360AkL.A1X(c1075453g)) {
                    C27621Cym c27621Cym = (C27621Cym) AbstractC272018e.A05(83228);
                    C24836BmD c24836BmD = (C24836BmD) this.A01;
                    c27621Cym.A00(c24836BmD.A01, c24836BmD.A04, null);
                    c1075453g.A00();
                }
                return C0Es.A00;
            case 45:
                C9OY c9oy = (C9OY) this.A01;
                function1 = c9oy.A05;
                objA08 = C9OY.A08(c9oy, (C9HX) this.A00, c9oy.A08);
                function1.invoke(objA08);
                return C0Es.A00;
            case 46:
                A01();
                return C0Es.A00;
            case 47:
                ImmutableList immutableList = (ImmutableList) obj;
                C24750yX.A0G(immutableList, 0);
                C86Y.A00((Context) this.A00, immutableList);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                CXs cXs = ((C24621Bik) this.A01).A02;
                Context contextA09 = AbstractC165617oR.A09(this.A00);
                C50 c50 = (C50) cXs;
                C23149Ay1 c23149Ay1 = c50.A03;
                AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(c23149Ay1.A02);
                C70z c70z = c23149Ay1.A09;
                ThreadKey threadKey8 = c23149Ay1.A08;
                C24750yX.A0G(c70z, 0);
                AnonymousClass804.A01(anonymousClass804).A0a(AnonymousClass804.A00(c70z), threadKey8, "cancel", 0);
                C273418w.A0G(c23149Ay1.A04);
                if (C18N.A1X(C1CO.A0B(c23149Ay1.A00, 0), 36322976510266962L)) {
                    ((C21L) C273418w.A0D(c23149Ay1.A03)).A04(contextA09, "817423347223401");
                }
                c50.A04.invoke();
                return C0Es.A00;
            case 49:
                CXs cXs2 = ((C24253Bco) this.A01).A00;
                Context contextA0B4 = AbstractC22353AkE.A0B(this.A00);
                C23149Ay1 c23149Ay12 = ((C50) cXs2).A03;
                Object objA0D = C273418w.A0D(c23149Ay12.A02);
                C70z c70z2 = c23149Ay12.A09;
                ThreadKey threadKey9 = c23149Ay12.A08;
                String string = c23149Ay12.A0C.A00.toString();
                FbUserSession fbUserSession9 = c23149Ay12.A00;
                C18O.A1L(c70z2, 0, fbUserSession9);
                AnonymousClass804.A03(contextA0B4, fbUserSession9, threadKey9, new HK9(c70z2, objA0D, threadKey9, string, 7));
                c23149Ay12.A07.A0J();
                return C0Es.A00;
        }
    }
}

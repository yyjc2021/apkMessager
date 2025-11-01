package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.rtc.incall.impl.widgets.CallStatusView;
import com.facebook.messaging.rtc.incall.shared.widgets.OutlinedFbButton;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxSDKAttachmentPreview;
import com.facebook.msys.mca.MailboxSDKVideoAttachment;
import com.facebook.msys.mca.MailboxSDKVideoAttachmentMessageOptionalParams;
import com.facebook.msys.mca.MailboxSDKVideoSource;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.ended.gen.VoicemailInfo;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.BitSet;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C193629Bu extends C62082rd implements InterfaceC21975AdY {
    public static final String __redex_internal_original_name = "RedialFragment";
    public TextView A00;
    public LithoView A01;
    public C197329Rf A02;
    public C201229gi A03;
    public C21077A1o A04;
    public C208889wJ A05;
    public InterfaceC22311AjY A06;
    public OutlinedFbButton A07;
    public OutlinedFbButton A08;
    public OutlinedFbButton A09;
    public ThreadKey A0A;
    public boolean A0B;
    public final C45761zk A0C = AbstractC93754aD.A0O();

    @NeverInline
    public C193629Bu() {
    }

    private final int A01(C9I5 c9i5) {
        return this.A0C.A04(c9i5.A00 == C0RG.A0N ? EnumC34131dQ.A50 : c9i5.A03 ? C18N.A1X(AbstractC93744aC.A0L(((C205969pr) AbstractC272018e.A05(66862)).A00), 36326416777829472L) ? EnumC34131dQ.A1c : EnumC34131dQ.A1U : EnumC34131dQ.A55);
    }

    private final Drawable A02(C9I5 c9i5) throws Resources.NotFoundException {
        Context contextRequireContext = requireContext();
        boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(((C205969pr) AbstractC272018e.A05(66862)).A00), 36326416777763935L);
        Drawable drawableA03 = A03(zA1X);
        Resources resourcesA0F = C18N.A0F(contextRequireContext);
        if (drawableA03 != null) {
            return AbstractC36561HYo.A01(resourcesA0F, drawableA03, A01(c9i5), zA1X);
        }
        throw AnonymousClass001.A0O();
    }

    private final Drawable A03(boolean z) throws Resources.NotFoundException {
        int i;
        Context contextRequireContext = requireContext();
        C8J0 c8j0 = (C8J0) AbstractC29061Hl.A06(AbstractC175878It.A02(this, __redex_internal_original_name), 66850);
        if (z) {
            i = C01903.voicemail_button_white_background;
        } else {
            if (c8j0.A05()) {
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(contextRequireContext, 66204);
                int dimensionPixelSize = contextRequireContext.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
                int iBIn = migColorScheme.BIn();
                int iAlpha = Color.alpha(iBIn);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(iBIn);
                gradientDrawable.setSize(dimensionPixelSize, dimensionPixelSize);
                gradientDrawable.setAlpha(iAlpha);
                return gradientDrawable;
            }
            i = C01903.voicemail_button_background;
        }
        return contextRequireContext.getDrawable(i);
    }

    private final void A04() {
        int i = 8;
        int i2 = 0;
        if (this.A0B) {
            i2 = 8;
            i = 0;
        }
        TextView textView = this.A00;
        if (textView != null) {
            textView.setVisibility(i);
        }
        OutlinedFbButton outlinedFbButton = this.A07;
        if (outlinedFbButton != null) {
            outlinedFbButton.setVisibility(i2);
        }
        OutlinedFbButton outlinedFbButton2 = this.A09;
        if (outlinedFbButton2 != null) {
            outlinedFbButton2.setVisibility(i2);
        }
        OutlinedFbButton outlinedFbButton3 = this.A08;
        if (outlinedFbButton3 != null) {
            outlinedFbButton3.setVisibility(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[Catch: Exception -> 0x0113, TryCatch #0 {Exception -> 0x0113, blocks: (B:5:0x0009, B:9:0x0025, B:11:0x002d, B:13:0x0033, B:15:0x003b, B:16:0x003f, B:32:0x00b9, B:18:0x0044, B:20:0x007b, B:22:0x0085, B:23:0x0094, B:25:0x00a2, B:27:0x00a6, B:29:0x00aa, B:31:0x00b2, B:42:0x00db, B:43:0x00f2, B:33:0x00bc, B:34:0x00bf, B:35:0x00c2, B:36:0x00c5, B:37:0x00c9, B:38:0x00cd, B:39:0x00d1, B:17:0x0042, B:40:0x00d5), top: B:53:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A05(Drawable drawable, C9I5 c9i5, OutlinedFbButton outlinedFbButton) {
        EnumC52184Pep enumC52184Pep;
        EnumC198229Yc enumC198229Yc;
        VoicemailInfo voicemailInfo;
        String path;
        C201229gi c201229gi = this.A03;
        if (c201229gi != null) {
            String strA02 = C8J1.A02(this);
            try {
                A5t.A00("VOICE_PROMPT_START");
                String str = c201229gi.A07;
                A5t.A01("LOCALE_FOR_PROMPT", str);
                C24750yX.A0G(str, 0);
                Map map = QBa.A00;
                EnumC52184Pep[] enumC52184PepArrValues = EnumC52184Pep.values();
                int length = enumC52184PepArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        enumC52184Pep = enumC52184PepArrValues[i];
                        String strName = enumC52184Pep.name();
                        if (strName != null && strName.equalsIgnoreCase(str)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        enumC52184Pep = null;
                        break;
                    }
                }
                EnumC52183Peo enumC52183Peo = (EnumC52183Peo) map.get(enumC52184Pep);
                if (enumC52183Peo != null) {
                    switch (enumC52183Peo.ordinal()) {
                        case 0:
                            enumC198229Yc = EnumC198229Yc.A04;
                            break;
                        case 1:
                            enumC198229Yc = EnumC198229Yc.A05;
                            break;
                        case 2:
                            enumC198229Yc = EnumC198229Yc.A06;
                            break;
                        case 3:
                            enumC198229Yc = EnumC198229Yc.A02;
                            break;
                        case 4:
                            enumC198229Yc = EnumC198229Yc.A07;
                            break;
                        case 5:
                            enumC198229Yc = EnumC198229Yc.A08;
                            break;
                        case 6:
                            enumC198229Yc = EnumC198229Yc.A09;
                            break;
                        case 7:
                            enumC198229Yc = EnumC198229Yc.A0A;
                            break;
                        default:
                            enumC198229Yc = EnumC198229Yc.A03;
                            break;
                    }
                    C209019wb c209019wb = (C209019wb) C273418w.A0D(c201229gi.A04);
                    FbUserSession fbUserSession = c201229gi.A02;
                    A5t.A01("IS_VOICE_PROMPT_PREFETCHED", String.valueOf(c209019wb.A00(enumC198229Yc.fileDescriptor)));
                    C209019wb c209019wb2 = (C209019wb) C273418w.A0D(c201229gi.A04);
                    C24750yX.A0G(fbUserSession, 0);
                    C185568o1 c185568o1 = null;
                    File file = (File) c209019wb2.A00.A00(enumC198229Yc.fileDescriptor, C4G4.A01, null).A00();
                    if (file != null && (path = Uri.fromFile(file).getPath()) != null) {
                        c185568o1 = new C185568o1(AbstractC93734aB.A0F(path), enumC198229Yc.earpieceVolume, enumC198229Yc.speakerVolume, enumC198229Yc.headsetVolume, false);
                    }
                    EndedModel endedModel = (EndedModel) AbstractC165627oS.A0q(strA02).A00(EndedModel.class);
                    if (endedModel != null && (voicemailInfo = endedModel.voicemailInfo) != null && voicemailInfo.shouldPlayPromptWithSpeakerOn) {
                        C174328Bz c174328Bz = c201229gi.A06;
                        if (!c174328Bz.A03()) {
                            c174328Bz.A02(true);
                            c201229gi.A0A = true;
                        }
                    }
                    if (c185568o1 != null) {
                        c201229gi.A08 = new C187138rF(c201229gi, 22);
                        ((C176398Lm) C273418w.A0D(c201229gi.A03)).A08(c185568o1, c201229gi.A08);
                    } else {
                        c201229gi.A08 = new C187138rF(c201229gi, 23);
                        ((C176398Lm) C273418w.A0D(c201229gi.A03)).A08(((C8o0) C273418w.A0D(c201229gi.A05)).A0D, c201229gi.A08);
                    }
                }
            } catch (Exception e) {
                A5t.A03((short) 3);
                A5t.A02("VoicemailPromptHandler", e, "playVoicemailPrompt(): Failed during attempt to play voice prompt");
            }
        }
        C201229gi c201229gi2 = this.A03;
        if (c201229gi2 != null) {
            c201229gi2.A09 = new C90W(26, c9i5, this);
        }
        if (outlinedFbButton != null) {
            outlinedFbButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
            outlinedFbButton.setContentDescription(AbstractC93744aC.A05(this).getString(2132035368));
            outlinedFbButton.setText(AbstractC93744aC.A05(this).getString(2132035368));
            outlinedFbButton.setOnClickListener(new A7l(this, c9i5, 13));
        }
    }

    public static final void A06(View view) {
        view.setTranslationY(TypedValue.applyDimension(1, 15.0f, C18O.A08(view.getContext())));
        view.setVisibility(0);
        view.animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator()).alpha(1.0f).setDuration(180L);
    }

    public static final void A07(C193629Bu c193629Bu) {
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_video_voice_mail");
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0B = C6HU.A03;
        EnumC131556Ha enumC131556Ha = EnumC131556Ha.A09;
        builder.A07 = enumC131556Ha;
        C6HZ c6hz = C6HZ.A02;
        builder.A0A = c6hz;
        builder.A0Q = C24750yX.A07(enumC131556Ha);
        builder.A0R = C24750yX.A07(c6hz);
        builder.A0E = C6HV.A0j;
        builder.A05 = c193629Bu.A0A;
        builder.A0a = true;
        AbstractC10200Or.A04(MontageComposerActivity.A1A(c193629Bu.requireContext(), builder.A00(), navigationTriggerA03), c193629Bu, 7377);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(C193629Bu c193629Bu, boolean z) {
        C209579xs c209579xs;
        C209579xs c209579xs2;
        C197329Rf c197329Rf;
        if (z) {
            C208889wJ c208889wJ = c193629Bu.A05;
            if (c208889wJ != null) {
                c208889wJ.A00();
            }
            C197329Rf c197329Rf2 = c193629Bu.A02;
            if (c197329Rf2 != null) {
                ((C201479hG) C273318u.A05(c197329Rf2.A01, 69531)).A01(c197329Rf2.A02, ((AbstractC191338zW) c197329Rf2).A00, C9UW.A00);
                return;
            }
            return;
        }
        C9Q6 c9q6 = null;
        c193629Bu.A01 = new LithoView(c193629Bu.requireContext(), (AttributeSet) null);
        View viewA0U = C62082rd.A0U(c193629Bu, R.id._name_removed__res_0x7f0b07b6);
        ViewGroup viewGroup = (ViewGroup) C62082rd.A0U(c193629Bu, R.id._name_removed__res_0x7f0b0077);
        C21077A1o c21077A1oA0d = (c193629Bu.A01 == null || (c197329Rf = c193629Bu.A02) == null) ? null : c197329Rf.A0d(new C34921ew(c193629Bu, __redex_internal_original_name));
        c193629Bu.A04 = c21077A1oA0d;
        if (c21077A1oA0d != null) {
            c21077A1oA0d.A0D = new C187138rF(c193629Bu, 14);
            c21077A1oA0d.A0C = new C22472AmC(18, viewA0U, c193629Bu, viewGroup);
        }
        LithoView lithoView = c193629Bu.A01;
        if (lithoView != null) {
            if (c21077A1oA0d != null) {
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                if (c21077A1oA0d.A04 == null) {
                    AbstractC90674Kz abstractC90674Kz = c21077A1oA0d.A03;
                    Context context = c21077A1oA0d.A01;
                    A62 a62 = (A62) AbstractC93744aC.A0e(abstractC90674Kz, 69550);
                    c21077A1oA0d.A04 = a62;
                    String str = "audioRecordingAPI";
                    if (a62 != null) {
                        a62.A09(context, new C21174ABe(AbstractC29061Hl.A02(c21077A1oA0d.A02, 65701), C273518x.A00(68564), c21077A1oA0d), C0RG.A00);
                        A62 a622 = c21077A1oA0d.A04;
                        if (a622 != null) {
                            a622.A02 = c21077A1oA0d.A05;
                            c209579xs = c21077A1oA0d.A0A;
                            EnumC139026fD enumC139026fD = EnumC139026fD.A05;
                            if (c209579xs != null) {
                                C209579xs c209579xs3 = new C209579xs();
                                c209579xs3.A01 = enumC139026fD;
                                c21077A1oA0d.A0A = c209579xs3;
                            } else {
                                c209579xs.A02(enumC139026fD);
                            }
                            C9JH c9jhA05 = C9Q6.A05(c41681s6);
                            FbUserSession fbUserSession = c21077A1oA0d.A02;
                            C9Q6 c9q62 = c9jhA05.A01;
                            c9q62.A00 = fbUserSession;
                            BitSet bitSet = c9jhA05.A02;
                            bitSet.set(4);
                            c9q62.A07 = c21077A1oA0d.A06;
                            bitSet.set(2);
                            c9q62.A0A = new C21363AIt(c21077A1oA0d);
                            bitSet.set(1);
                            c209579xs2 = c21077A1oA0d.A0A;
                            if (c209579xs2 != null) {
                                str = "stateController";
                            } else {
                                c9q62.A0B = c209579xs2;
                                bitSet.set(8);
                                A2I a2i = (A2I) c21077A1oA0d.A0B.getValue();
                                C9Q6 c9q63 = c9jhA05.A01;
                                c9q63.A0C = a2i;
                                BitSet bitSet2 = c9jhA05.A02;
                                bitSet2.set(11);
                                MediaResource mediaResource = c21077A1oA0d.A07;
                                c9q63.A08 = mediaResource;
                                bitSet2.set(6);
                                boolean z2 = false;
                                if (mediaResource != null && mediaResource.A08 >= c21077A1oA0d.A00 - 500) {
                                    z2 = true;
                                }
                                c9q63.A0F = z2;
                                bitSet2.set(5);
                                MigColorScheme migColorScheme = c21077A1oA0d.A06;
                                C23929BRg c23929BRg = new C23929BRg(822083583, migColorScheme.BOc(), migColorScheme.CsG(C29V.A09), 822083583, migColorScheme.BOc(), 1);
                                C9Q6 c9q64 = c9jhA05.A01;
                                c9q64.A01 = c23929BRg;
                                c9jhA05.A02.set(7);
                                c9q64.A02 = new C194979Hm(false, true, 10);
                                BT5 bt5A00 = C21077A1o.A00(c21077A1oA0d);
                                C9Q6 c9q65 = c9jhA05.A01;
                                c9q65.A03 = bt5A00;
                                c9q65.A09 = c21077A1oA0d.A09;
                                BitSet bitSet3 = c9jhA05.A02;
                                bitSet3.set(0);
                                c9q65.A0D = null;
                                bitSet3.set(3);
                                c9q65.A04 = null;
                                bitSet3.set(9);
                                c9q65.A05 = null;
                                bitSet3.set(10);
                                c9q65.A0G = true;
                                AbstractC88894Cm.A05(bitSet3, c9jhA05.A03, 12);
                                c9jhA05.A0D();
                                c9q6 = c9jhA05.A01;
                                C24750yX.A0C(c9q6);
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c209579xs = c21077A1oA0d.A0A;
                EnumC139026fD enumC139026fD2 = EnumC139026fD.A05;
                if (c209579xs != null) {
                }
                C9JH c9jhA052 = C9Q6.A05(c41681s6);
                FbUserSession fbUserSession2 = c21077A1oA0d.A02;
                C9Q6 c9q622 = c9jhA052.A01;
                c9q622.A00 = fbUserSession2;
                BitSet bitSet4 = c9jhA052.A02;
                bitSet4.set(4);
                c9q622.A07 = c21077A1oA0d.A06;
                bitSet4.set(2);
                c9q622.A0A = new C21363AIt(c21077A1oA0d);
                bitSet4.set(1);
                c209579xs2 = c21077A1oA0d.A0A;
                if (c209579xs2 != null) {
                }
            }
            lithoView.A11(c9q6);
        }
        LithoView lithoView2 = c193629Bu.A01;
        if (lithoView2 != null) {
            lithoView2.setVisibility(0);
        }
        viewGroup.addView(c193629Bu.A01);
        AbstractC165627oS.A0I(viewA0U).setDuration(180L).withEndAction(new AQ3(viewA0U));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C201229gi c201229gi;
        FbUserSession fbUserSessionA02 = AbstractC175878It.A02(this, __redex_internal_original_name);
        String strA02 = C8J1.A02(this);
        Context contextRequireContext = requireContext();
        C24750yX.A0G(fbUserSessionA02, 1);
        C197329Rf c197329Rf = new C197329Rf(strA02);
        c197329Rf.A02 = fbUserSessionA02;
        c197329Rf.A01 = contextRequireContext;
        c197329Rf.A09 = AbstractC165607oQ.A0R(contextRequireContext, fbUserSessionA02);
        c197329Rf.A08 = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 65971);
        c197329Rf.A05 = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 66124);
        c197329Rf.A07 = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 68135);
        c197329Rf.A04 = C273318u.A01(contextRequireContext, 66764);
        c197329Rf.A03 = C273318u.A01(contextRequireContext, 69252);
        c197329Rf.A06 = C273318u.A01(contextRequireContext, 66204);
        c197329Rf.A00 = C18N.A08(C1CO.A08(), 36594530112244006L) * 1000;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c197329Rf;
        if (((C8GN) C273418w.A0D(c197329Rf.A07)).A03() && C18N.A1X(C1CO.A08(), 36317036569702393L)) {
            FbUserSession fbUserSessionA022 = AbstractC175878It.A02(this, __redex_internal_original_name);
            Context contextRequireContext2 = requireContext();
            C24750yX.A0G(fbUserSessionA022, 1);
            c201229gi = new C201229gi();
            c201229gi.A02 = fbUserSessionA022;
            c201229gi.A00 = contextRequireContext2;
            c201229gi.A03 = C273518x.A00(66371);
            c201229gi.A05 = C273318u.A01(contextRequireContext2, 66518);
            c201229gi.A04 = C273518x.A00(69371);
            Object systemService = contextRequireContext2.getSystemService("audio");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            c201229gi.A01 = audioManager;
            c201229gi.A06 = new C174328Bz(audioManager, null);
            c201229gi.A09 = AYH.A00;
            c201229gi.A08 = AYG.A00;
            String strA19 = AbstractC165607oQ.A19(C1DO.A07, C1CO.A08(), 36887296556926688L);
            C24750yX.A0C(strA19);
            c201229gi.A07 = strA19;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c201229gi = null;
        }
        this.A03 = c201229gi;
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        C9I5 c9i5 = (C9I5) interfaceC21880Abz;
        C24750yX.A0G(c9i5, 0);
        InterfaceC22311AjY interfaceC22311AjY = this.A06;
        if (interfaceC22311AjY == null) {
            C24750yX.A0O("callStatusView");
            throw C0RU.createAndThrow();
        }
        String str = c9i5.A02;
        C176138Kc c176138Kc = (C176138Kc) C18N.A0q(((CallStatusView) interfaceC22311AjY).A0O);
        if (!C24750yX.areEqual(c176138Kc.A01, str)) {
            c176138Kc.A01 = str;
            C176138Kc.A05(c176138Kc);
        }
        TextView textView = this.A00;
        if (textView != null) {
            textView.setText(str);
        }
        View viewA0U = C62082rd.A0U(this, R.id._name_removed__res_0x7f0b07b6);
        Integer num = c9i5.A00;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            AbstractC93754aD.A17(this.A09);
        } else if (iIntValue == 1) {
            OutlinedFbButton outlinedFbButton = this.A09;
            if (outlinedFbButton != null) {
                Resources resourcesA05 = AbstractC93744aC.A05(this);
                C24750yX.A0C(resourcesA05);
                outlinedFbButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, AbstractC36561HYo.A00(resourcesA05, C01903.m4_redial_button_default, this.A0C.A04(c9i5.A03 ? EnumC34131dQ.A1U : EnumC34131dQ.A5X)), (Drawable) null, (Drawable) null);
            }
            OutlinedFbButton outlinedFbButton2 = this.A09;
            if (outlinedFbButton2 != null) {
                outlinedFbButton2.setContentDescription(c9i5.A01);
            }
            OutlinedFbButton outlinedFbButton3 = this.A09;
            if (outlinedFbButton3 != null) {
                outlinedFbButton3.setText(c9i5.A01);
            }
            OutlinedFbButton outlinedFbButton4 = this.A09;
            if (outlinedFbButton4 != null) {
                A8B.A01(outlinedFbButton4, this, 40);
            }
        } else if (iIntValue == 2) {
            A05(A02(c9i5), c9i5, this.A09);
            OutlinedFbButton outlinedFbButton5 = this.A07;
            if (outlinedFbButton5 != null) {
                outlinedFbButton5.setText(AbstractC93744aC.A05(this).getString(2132035367));
            }
            OutlinedFbButton outlinedFbButton6 = this.A07;
            if (outlinedFbButton6 != null) {
                outlinedFbButton6.setContentDescription(AbstractC93744aC.A05(this).getString(2132035367));
            }
            OutlinedFbButton outlinedFbButton7 = this.A07;
            if (outlinedFbButton7 != null) {
                A8B.A01(outlinedFbButton7, this, 41);
            }
            C8J0 c8j0 = (C8J0) AbstractC29061Hl.A06(AbstractC175878It.A02(this, __redex_internal_original_name), 66850);
            if (c8j0.A05()) {
                float fA02 = c8j0.A02();
                int iA04 = c8j0.A04();
                float fA01 = c8j0.A01();
                int iA03 = c8j0.A03();
                OutlinedFbButton outlinedFbButton8 = this.A07;
                if (outlinedFbButton8 == null) {
                    throw AnonymousClass001.A0O();
                }
                outlinedFbButton8.D2N(fA02);
                outlinedFbButton8.D2M(iA04);
                AbstractC165627oS.A1C(outlinedFbButton8, fA01, AbstractC165617oR.A01(iA03));
                OutlinedFbButton outlinedFbButton9 = this.A09;
                if (outlinedFbButton9 == null) {
                    throw AnonymousClass001.A0O();
                }
                outlinedFbButton9.D2N(fA02);
                outlinedFbButton9.D2M(iA04);
                AbstractC165627oS.A1C(outlinedFbButton9, fA01, AbstractC165617oR.A01(iA03));
            }
        } else {
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            C8J0 c8j02 = (C8J0) AbstractC29061Hl.A06(AbstractC175878It.A02(this, __redex_internal_original_name), 66850);
            float fA022 = c8j02.A02();
            int iA042 = c8j02.A04();
            float fA012 = c8j02.A01();
            int iA032 = c8j02.A03();
            OutlinedFbButton outlinedFbButton10 = this.A07;
            if (outlinedFbButton10 != null) {
                outlinedFbButton10.setText(AbstractC93744aC.A05(this).getString(2132035367));
            }
            OutlinedFbButton outlinedFbButton11 = this.A07;
            if (outlinedFbButton11 != null) {
                outlinedFbButton11.setContentDescription(AbstractC93744aC.A05(this).getString(2132035367));
            }
            OutlinedFbButton outlinedFbButton12 = this.A07;
            if (outlinedFbButton12 != null) {
                A8B.A01(outlinedFbButton12, this, 42);
            }
            OutlinedFbButton outlinedFbButton13 = this.A07;
            if (outlinedFbButton13 == null) {
                throw AnonymousClass001.A0O();
            }
            outlinedFbButton13.D2N(fA022);
            outlinedFbButton13.D2M(iA042);
            AbstractC165627oS.A1C(outlinedFbButton13, fA012, AbstractC165617oR.A01(iA032));
            OutlinedFbButton outlinedFbButton14 = this.A09;
            if (outlinedFbButton14 != null) {
                outlinedFbButton14.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, A02(c9i5), (Drawable) null, (Drawable) null);
            }
            OutlinedFbButton outlinedFbButton15 = this.A09;
            if (outlinedFbButton15 != null) {
                outlinedFbButton15.setContentDescription(AbstractC93744aC.A05(this).getString(2132025707));
            }
            OutlinedFbButton outlinedFbButton16 = this.A09;
            if (outlinedFbButton16 != null) {
                outlinedFbButton16.setText(AbstractC93744aC.A05(this).getString(2132025707));
            }
            OutlinedFbButton outlinedFbButton17 = this.A09;
            if (outlinedFbButton17 != null) {
                A8B.A01(outlinedFbButton17, this, 43);
            }
            OutlinedFbButton outlinedFbButton18 = this.A09;
            if (outlinedFbButton18 == null) {
                throw AnonymousClass001.A0O();
            }
            outlinedFbButton18.D2N(fA022);
            outlinedFbButton18.D2M(iA042);
            AbstractC165627oS.A1C(outlinedFbButton18, fA012, AbstractC165617oR.A01(iA032));
            if (C18N.A1X(C187038r2.A00(), 36326610051554478L)) {
                Context contextRequireContext = requireContext();
                String str2 = c9i5.A02;
                String str3 = c9i5.A01;
                Integer num2 = C0RG.A0C;
                boolean z = c9i5.A03;
                C24750yX.A0G(str2, 1);
                C18O.A1M(str3, 2, num2);
                C9I5 c9i52 = new C9I5();
                c9i52.A02 = str2;
                c9i52.A01 = str3;
                c9i52.A03 = z;
                c9i52.A00 = num2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Drawable drawableA03 = A03(true);
                Resources resourcesA0F = C18N.A0F(contextRequireContext);
                if (drawableA03 == null) {
                    throw AnonymousClass001.A0O();
                }
                A05(AbstractC36561HYo.A01(resourcesA0F, drawableA03, A01(c9i52), true), c9i5, this.A08);
                OutlinedFbButton outlinedFbButton19 = this.A08;
                if (outlinedFbButton19 == null) {
                    throw AnonymousClass001.A0O();
                }
                outlinedFbButton19.D2N(fA022);
                outlinedFbButton19.D2M(iA042);
                AbstractC165627oS.A1C(outlinedFbButton19, fA012, AbstractC165617oR.A01(iA032));
            }
        }
        OutlinedFbButton outlinedFbButton20 = this.A07;
        if (outlinedFbButton20 != null) {
            Context contextRequireContext2 = requireContext();
            Integer num3 = c9i5.A00;
            Drawable drawableA032 = (num3 == C0RG.A0C || num3 == C0RG.A0N) ? A03(false) : contextRequireContext2.getDrawable(C01903.m4_cancel_button_red);
            int iA00 = this.A0C.A00();
            Resources resourcesA0F2 = C18N.A0F(contextRequireContext2);
            if (drawableA032 == null) {
                throw AnonymousClass001.A0O();
            }
            outlinedFbButton20.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, AbstractC36561HYo.A01(resourcesA0F2, drawableA032, iA00, false), (Drawable) null, (Drawable) null);
        }
        if (num != C0RG.A00) {
            A06(viewA0U);
        }
        A04();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        C197329Rf c197329Rf;
        C21077A1o c21077A1oA0d;
        int i3;
        int i4;
        String path;
        C21077A1o c21077A1oA0d2;
        super.onActivityResult(i, i2, intent);
        if (intent == null || i2 != -1 || i != 7377) {
            C208889wJ c208889wJ = this.A05;
            if (c208889wJ != null) {
                C8G2.A05(c208889wJ.A01, c208889wJ.A00);
                return;
            }
            return;
        }
        C197329Rf c197329Rf2 = this.A02;
        if (c197329Rf2 != null && (c21077A1oA0d2 = c197329Rf2.A0d(new C34921ew(this, __redex_internal_original_name))) != null) {
            c21077A1oA0d2.A0D = new C187138rF(this, 15);
        }
        if (intent.hasExtra("message")) {
            Message message = (Message) intent.getParcelableExtra("message");
            boolean booleanExtra = intent.getBooleanExtra("is_view_once_selected", false);
            ImmutableList immutableList = message != null ? message.A18 : null;
            C78353kW c78353kW = C78343kV.A03;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("onActivityResult: sentAttachments=");
            AbstractC165607oQ.A1T(c78353kW, __redex_internal_original_name, AnonymousClass001.A0b(immutableList != null ? Integer.valueOf(immutableList.size()) : null, sbA0k));
            if (immutableList == null || immutableList.isEmpty() || (c197329Rf = this.A02) == null) {
                return;
            }
            C34921ew c34921ew = new C34921ew(this, __redex_internal_original_name);
            MediaResource mediaResource = (MediaResource) AbstractC93744aC.A0g(immutableList, 0);
            C24750yX.A0G(mediaResource, 1);
            ThreadKey threadKey = c197329Rf.A0A;
            if (threadKey == null || (c21077A1oA0d = c197329Rf.A0d(c34921ew)) == null) {
                return;
            }
            FbUserSession fbUserSession = c21077A1oA0d.A02;
            C877146l c877146l = (C877146l) AbstractC29061Hl.A06(fbUserSession, 65701);
            C112785Qg c112785Qg = (C112785Qg) C272118f.A01(68564);
            Integer num = booleanExtra ? 0 : null;
            Context context = c21077A1oA0d.A01;
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(context, 1);
            String strA02 = GRE.A02(context, mediaResource);
            if (!AnonymousClass001.A1V(strA02)) {
                strA02 = "";
            }
            String str = mediaResource.A0y;
            String str2 = str;
            if (str == null) {
                str2 = "";
            }
            int iA00 = C0RE.A00(mediaResource.A0H);
            if (iA00 == 90 || iA00 == 270) {
                i3 = mediaResource.A04;
                i4 = mediaResource.A00;
            } else {
                i3 = mediaResource.A00;
                i4 = mediaResource.A04;
            }
            Uri uri = mediaResource.A0F;
            String strValueOf = uri != null ? String.valueOf(uri) : GRE.A02(context, mediaResource);
            if (strValueOf == null) {
                strValueOf = "";
            }
            String strA03 = GRE.A03(uri);
            String path2 = mediaResource.A0G.getPath();
            Integer num2 = null;
            String path3 = uri != null ? uri.getPath() : null;
            Uri uri2 = mediaResource.A0E;
            if (uri2 != null) {
                path = uri2.getPath();
                if (path != null) {
                    num2 = mediaResource.A0h;
                }
            } else {
                path = null;
            }
            VideoEdits videoEditsA00 = GRE.A00(mediaResource);
            MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptionsA01 = GRE.A01(threadKey, num, false, mediaResource.A0Q == EnumC113715Vc.A04);
            Integer numValueOf = Integer.valueOf(i3);
            Integer numValueOf2 = Integer.valueOf(i4);
            Long lValueOf = Long.valueOf(mediaResource.A08);
            String str3 = mediaResource.A0s;
            C24750yX.A0C(Collections.singletonList(str3 != null ? str3 : ""));
            C24750yX.A0C(Collections.singletonList(0));
            AbstractC16250gj.A1F(path2);
            AbstractC16250gj.A1F(path3);
            AbstractC16250gj.A1F(path);
            AbstractC16250gj.A1F(num2);
            AbstractC16250gj.A1F(Boolean.valueOf(mediaResource.A18));
            AbstractC16250gj.A1F(Integer.valueOf(mediaResource.A02));
            AbstractC16250gj.A1F(Integer.valueOf(mediaResource.A01));
            String strA01 = c112785Qg.A01(threadKey);
            MailboxSDKVideoAttachment mailboxSDKVideoAttachment = MailboxSDKVideoAttachment.$redex_init_class;
            MailboxSDKVideoSource mailboxSDKVideoSource = new MailboxSDKVideoSource(strA02, null);
            MailboxSDKAttachmentPreview mailboxSDKAttachmentPreview = new MailboxSDKAttachmentPreview();
            mailboxSDKAttachmentPreview.mNativeHolder = MailboxSDKAttachmentPreview.initNativeHolder(strValueOf, strA03, numValueOf, numValueOf2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MailboxSDKVideoAttachment mailboxSDKVideoAttachment2 = new MailboxSDKVideoAttachment(str2, numValueOf, numValueOf2, lValueOf, null, mailboxSDKVideoSource, mailboxSDKAttachmentPreview);
            MailboxSDKVideoAttachmentMessageOptionalParams mailboxSDKVideoAttachmentMessageOptionalParams = MailboxSDKVideoAttachmentMessageOptionalParams.$redex_init_class;
            c877146l.A0M(null, mailboxSDKVideoAttachment2, new MailboxSDKVideoAttachmentMessageOptionalParams(null, videoEditsA00, C18O.A0c(((FbUserSessionImpl) fbUserSession).A02)), null, mailboxSDK$MediaSendOptionsA01, null, strA01, null).A00(new C187208rO(c21077A1oA0d, 29));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1555445222);
        C24750yX.A0G(layoutInflater, 0);
        boolean zA1X = C18N.A1X(C187038r2.A00(), 36326610051554478L);
        int i = C01932._name_removed__res_0x7f1e03b4;
        if (zA1X) {
            i = C01932._name_removed__res_0x7f1e03b3;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, false);
        C0DX.A08(-1112620043, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(815701817);
        this.A07 = null;
        this.A09 = null;
        this.A08 = null;
        this.A00 = null;
        this.A01 = null;
        this.A04 = null;
        this.A03 = null;
        C197329Rf c197329Rf = this.A02;
        if (c197329Rf != null) {
            c197329Rf.A0X();
        }
        super.onDestroyView();
        C0DX.A08(-764086780, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPictureInPictureModeChanged(boolean z) {
        this.A0B = z;
        A04();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Function0 function0;
        int iA02 = C0DX.A02(1303216733);
        super.onStop();
        C201229gi c201229gi = this.A03;
        if (c201229gi != null) {
            c201229gi.A00();
        }
        C21077A1o c21077A1o = this.A04;
        if (c21077A1o != null) {
            c21077A1o.A01();
        }
        C21077A1o c21077A1o2 = this.A04;
        if (c21077A1o2 != null && (function0 = c21077A1o2.A0C) != null) {
            function0.invoke();
        }
        C0DX.A08(-1292928319, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        this.A0B = bundle2 != null ? bundle2.getBoolean("is_picture_in_picture_mode") : this.A0B;
        Bundle bundle3 = this.mArguments;
        this.A0A = bundle3 != null ? (ThreadKey) bundle3.getParcelable("thread_key") : null;
        this.A06 = (InterfaceC22311AjY) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b0398);
        this.A00 = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b039f);
        this.A07 = (OutlinedFbButton) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b03de);
        this.A09 = (OutlinedFbButton) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b13e7);
        if (C18N.A1X(C187038r2.A00(), 36326610051554478L)) {
            this.A08 = (OutlinedFbButton) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b0e5f);
        }
        OutlinedFbButton outlinedFbButton = this.A07;
        if (outlinedFbButton != null) {
            A8B.A01(outlinedFbButton, this, 39);
        }
        C197329Rf c197329Rf = this.A02;
        if (c197329Rf != null) {
            c197329Rf.A0Z(this);
        }
    }
}

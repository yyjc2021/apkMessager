package p000X;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRsysDelegate;
import com.facebook.presence.note.p096ui.creation.inspiration.C0226xfd00a338;
import com.facebook.privacy.consent.bloks.messenger.MsgConsentFlowDialogFragment;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.callinfo.gen.CallInfoStore;
import com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy;
import com.facebook.rsys.connectfunnel.gen.ConnectFunnelProxy;
import com.facebook.rsys.countdowntimer.gen.CountdownTimerProxy;
import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.extensions.gen.CallClientContext;
import com.facebook.rsys.extensions.gen.CallClientContextConverter;
import com.facebook.rsys.grid.gen.GridOrderingParameters;
import com.facebook.rsys.grid.gen.GridProxy;
import com.facebook.rsys.livevideo.gen.LiveVideoProxy;
import com.facebook.rsys.livevideo.gen.LiveVideoStore;
import com.facebook.rsys.lowbandwidthoptimizer.gen.FbAnalyticsProxy;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridParams;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridProxy;
import com.facebook.rsys.networkinfo.gen.NetworkInfoProxy;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;
import com.facebook.rsys.raisehands.gen.RaiseHandsProxy;
import com.facebook.rsys.reactions.gen.ReactionsProxy;
import com.facebook.rsys.screenshare.gen.ScreenShareProxy;
import com.facebook.rsys.starrating.gen.StarRatingProxy;
import com.facebook.rsys.syncedclock.gen.SyncedClockProxy;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy;
import com.facebook.rsys.videoscore.gen.VideoScoreProxy;
import com.facebook.rsys.view.gen.ViewProxy;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.shared.litho.p129ui.feedback.FeedbackFragmentArgs;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.Apn */
/* loaded from: classes6.dex */
public final class C22687Apn extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1000$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22687Apn(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.f1000$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A00 = obj3;
        this.A02 = obj4;
    }

    public static Object A00(C22687Apn c22687Apn) {
        C36894Hf4 c36894Hf4 = (C36894Hf4) c22687Apn.A00;
        EditText editText = (EditText) c22687Apn.A03;
        c36894Hf4.A05 = editText.getText();
        c36894Hf4.A02 = null;
        ViewOnFocusChangeListenerC22900AtY viewOnFocusChangeListenerC22900AtY = (ViewOnFocusChangeListenerC22900AtY) c22687Apn.A02;
        Object obj = c22687Apn.A01;
        C24750yX.A0G(obj, 0);
        viewOnFocusChangeListenerC22900AtY.A00.remove(obj);
        editText.setOnFocusChangeListener(null);
        editText.removeTextChangedListener(c36894Hf4.A01);
        C22899AtX c22899AtX = c36894Hf4.A03;
        if (c22899AtX == null) {
            throw AnonymousClass001.A0O();
        }
        Editable text = editText.getText();
        Editable editable = c22899AtX.A0F;
        if (!C24750yX.areEqual(text, editable)) {
            editText.setText(editable);
        }
        float textSize = editText.getTextSize();
        float f = c22899AtX.A03;
        if (textSize != f) {
            editText.setTextSize(f);
        }
        ColorStateList textColors = editText.getTextColors();
        ColorStateList colorStateList = c22899AtX.A0A;
        if (textColors != colorStateList) {
            editText.setTextColor(colorStateList);
        }
        CharSequence hint = editText.getHint();
        CharSequence charSequence = c22899AtX.A0J;
        if (!C24750yX.areEqual(hint, charSequence)) {
            editText.setHint(charSequence);
        }
        ColorStateList hintTextColors = editText.getHintTextColors();
        ColorStateList colorStateList2 = c22899AtX.A09;
        if (hintTextColors != colorStateList2) {
            editText.setHintTextColor(colorStateList2);
        }
        AbstractC22902Ata.A01(editText, c22899AtX.A05);
        int gravity = editText.getGravity();
        int i = c22899AtX.A04;
        if (gravity != i) {
            editText.setGravity(i);
        }
        Rect rect = c22899AtX.A0B;
        editText.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        C22901AtZ c22901AtZ = c22899AtX.A0I;
        editText.setShadowLayer(c22901AtZ.A02, c22901AtZ.A00, c22901AtZ.A01, c22901AtZ.A03);
        editText.setLineSpacing(c22899AtX.A01, c22899AtX.A02);
        if (C22895AtT.A01()) {
            AbstractC22904Atc.A00(c22899AtX.A0E, editText);
        }
        Drawable background = editText.getBackground();
        Drawable drawable = c22899AtX.A0D;
        if (background != drawable) {
            editText.setBackground(drawable);
        }
        int imeOptions = editText.getImeOptions();
        int i2 = c22899AtX.A06;
        if (imeOptions != i2) {
            editText.setImeOptions(i2);
        }
        int inputType = editText.getInputType();
        int i3 = c22899AtX.A07;
        if (inputType != i3) {
            editText.setInputType(i3);
        }
        editText.setSingleLine(c22899AtX.A0K);
        int maxLines = editText.getMaxLines();
        int i4 = c22899AtX.A08;
        if (maxLines != i4) {
            editText.setMaxLines(i4);
        }
        KeyListener keyListener = editText.getKeyListener();
        KeyListener keyListener2 = c22899AtX.A0H;
        if (keyListener != keyListener2) {
            editText.setKeyListener(keyListener2);
        }
        editText.setEnabled(true);
        Typeface typeface = editText.getTypeface();
        Typeface typeface2 = c22899AtX.A0C;
        if (!C24750yX.areEqual(typeface, typeface2)) {
            editText.setTypeface(typeface2);
        }
        editText.setOnEditorActionListener(null);
        TextUtils.TruncateAt ellipsize = editText.getEllipsize();
        TextUtils.TruncateAt truncateAt = c22899AtX.A0G;
        if (ellipsize != truncateAt) {
            editText.setEllipsize(truncateAt);
        }
        AbstractC22896AtU.A01(editText, c22899AtX.A00);
        AbstractC22896AtU.A02(editText, c22899AtX.A0L);
        C22926Aty.A01(editText);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(C22687Apn c22687Apn) {
        InterfaceC76573fZ interfaceC76573fZ;
        C45441zC c45441zC = (C45441zC) c22687Apn.A01;
        Animator animator = (Animator) c45441zC.A00;
        if (!((C24151BbA) c22687Apn.A03).A01) {
            if (animator != null) {
                animator.pause();
            }
            InterfaceC76573fZ interfaceC76573fZ2 = (InterfaceC76573fZ) ((C45441zC) c22687Apn.A02).A00;
            if (interfaceC76573fZ2 != null) {
                interfaceC76573fZ2.pause();
            }
        } else if (animator == null) {
            C45441zC c45441zC2 = (C45441zC) c22687Apn.A00;
            float fA00 = C18N.A00(c45441zC2.A00) % 360.0f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fA00, fA00 + 360.0f);
            valueAnimatorOfFloat.setDuration(1600L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setRepeatMode(1);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new C22808As2(c45441zC2, 17));
            c45441zC.A00(valueAnimatorOfFloat);
            C0ID.A00(valueAnimatorOfFloat);
            interfaceC76573fZ = (InterfaceC76573fZ) ((C45441zC) c22687Apn.A02).A00;
            if (interfaceC76573fZ != null) {
                interfaceC76573fZ.ChI();
            }
        } else if (animator.isRunning()) {
            animator.resume();
            interfaceC76573fZ = (InterfaceC76573fZ) ((C45441zC) c22687Apn.A02).A00;
            if (interfaceC76573fZ != null) {
            }
        } else {
            animator.cancel();
            C45441zC c45441zC22 = (C45441zC) c22687Apn.A00;
            float fA002 = C18N.A00(c45441zC22.A00) % 360.0f;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fA002, fA002 + 360.0f);
            valueAnimatorOfFloat2.setDuration(1600L);
            valueAnimatorOfFloat2.setRepeatCount(-1);
            valueAnimatorOfFloat2.setRepeatMode(1);
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new C22808As2(c45441zC22, 17));
            c45441zC.A00(valueAnimatorOfFloat2);
            C0ID.A00(valueAnimatorOfFloat2);
            interfaceC76573fZ = (InterfaceC76573fZ) ((C45441zC) c22687Apn.A02).A00;
            if (interfaceC76573fZ != null) {
            }
        }
        return AbstractC22352AkD.A0K(C29685Dwe.A01(c45441zC, 22));
    }

    public static Object A02(C22687Apn c22687Apn) {
        Context context = ((C479229a) c22687Apn.A02).A06.A0C;
        TextureView textureView = new TextureView(context);
        AbstractC22359AkK.A19(textureView);
        ((C1075453g) c22687Apn.A01).A01(textureView);
        QMV qmv = new QMV(AbstractC93724aA.A00(43));
        qmv.A00(QDK.A03, textureView);
        QWL qwl = new QWL(qmv);
        QYB qyb = QYB.A00;
        C24750yX.A0C(context);
        C52886Pv8 c52886Pv8A00 = qyb.A00(context, qwl, null);
        ((C1075453g) c22687Apn.A00).A01(c52886Pv8A00);
        R7E r7e = new R7E(null, 1);
        return AbstractC22352AkD.A0K(new C43752Kka(25, r7e, C53660QVo.A00(new C53660QVo(), c52886Pv8A00, AbstractC53361QDt.A00, r7e)));
    }

    public static Object A03(C22687Apn c22687Apn) {
        C1075453g c1075453g = (C1075453g) c22687Apn.A01;
        Object objA0m = AbstractC22352AkD.A0m(c1075453g);
        String str = ((C24432Bfh) c22687Apn.A03).A02;
        if (!C24750yX.areEqual(objA0m, str)) {
            C1075453g c1075453g2 = (C1075453g) c22687Apn.A00;
            AbstractC22361AkM.A1K(c1075453g2);
            C2JG c2jg = (C2JG) c22687Apn.A02;
            AbstractC22354AkF.A1M((C45441zC) c2jg.A00(), 50.0f);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(50.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(1000L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            C22808As2.A01(valueAnimatorOfFloat, c2jg, 14);
            c1075453g2.A01(valueAnimatorOfFloat);
            Animator animator = (Animator) AbstractC22352AkD.A0m(c1075453g2);
            if (animator != null) {
                C0ID.A00(animator);
            }
            c1075453g.A01(str);
        }
        return AbstractC22352AkD.A0K(new C22443Alj(c22687Apn.A00, 36));
    }

    public static Object A04(C22687Apn c22687Apn) {
        if (!C18N.A1X(((C27190CqL) c22687Apn.A02).A01, 72343166414038664L)) {
            return null;
        }
        FbUserSession fbUserSession = ((C24899BnE) c22687Apn.A03).A00;
        C27189CqK c27189CqK = new C27189CqK((C2JG) c22687Apn.A00, (C2JG) c22687Apn.A01);
        C24750yX.A0G(fbUserSession, 0);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(B78.class, null, "QuicksilverNavbarAvatarQuery", null, "fbandroid", null, 138881112, 0, 704456591L, 704456591L, false, true));
        Executor executorA10 = AbstractC22358AkJ.A10();
        FbInjector.A00();
        C1E6.A0E(C28534DcO.A00(c27189CqK, 73), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F), executorA10);
        return null;
    }

    public static Object A05(C22687Apn c22687Apn) {
        Integer num;
        int i;
        C479229a c479229a = (C479229a) c22687Apn.A01;
        C38434ILf c38434ILf = (C38434ILf) c22687Apn.A03;
        InterfaceC44222Kt4 interfaceC44222Kt4 = (InterfaceC44222Kt4) c22687Apn.A00;
        int iIntValue = c38434ILf.A00.intValue();
        if (iIntValue == 0) {
            num = C0RG.A00;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            boolean zBWM = interfaceC44222Kt4.BWM();
            int iIntValue2 = c38434ILf.A01.intValue();
            if (zBWM) {
                if (iIntValue2 == 0) {
                    num = C0RG.A0C;
                } else {
                    if (iIntValue2 != 1) {
                        throw C18N.A16();
                    }
                    num = C0RG.A0Y;
                }
            } else if (iIntValue2 == 0) {
                num = C0RG.A01;
            } else {
                if (iIntValue2 != 1) {
                    throw C18N.A16();
                }
                num = C0RG.A0N;
            }
        }
        C24750yX.A0G(num, 0);
        int iIntValue3 = num.intValue();
        if (iIntValue3 == 0) {
            i = C01903.company_brand_meta_lockup_monochromatic_12;
        } else if (iIntValue3 == 1) {
            i = C01892.company_brand_meta_lockup_primary_12_light;
        } else if (iIntValue3 != 2) {
            i = C01892.company_brand_meta_lockup_primary_16_light;
            if (iIntValue3 != 3) {
                i = C01892.company_brand_meta_lockup_primary_16_dark;
            }
        } else {
            i = C01892.company_brand_meta_lockup_primary_12_dark;
        }
        Drawable drawableMutate = AbstractC480029j.A07(c479229a, i).mutate();
        Number number = (Number) c22687Apn.A02;
        if (number != null) {
            AbstractC165617oR.A10(PorterDuff.Mode.SRC_ATOP, drawableMutate, number.intValue());
        }
        C24750yX.A0C(drawableMutate);
        return drawableMutate;
    }

    public static Object A06(C22687Apn c22687Apn) {
        Number number = (Number) c22687Apn.A00;
        if (number == null) {
            return null;
        }
        C479229a c479229a = (C479229a) c22687Apn.A02;
        AbstractC40095J0j abstractC40095J0j = (AbstractC40095J0j) c22687Apn.A01;
        int iIntValue = number.intValue();
        boolean zA0Q = C24750yX.A0Q(0, c479229a, abstractC40095J0j);
        if (abstractC40095J0j instanceof C39402IoS) {
            GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(zA0Q ? 1 : 0);
            gradientDrawableA09.setColor(iIntValue);
            gradientDrawableA09.setStroke(zA0Q ? 1 : 0, 0);
            return gradientDrawableA09;
        }
        if (!(abstractC40095J0j instanceof C39401IoR)) {
            if (abstractC40095J0j instanceof C39403IoT) {
                return AbstractC22352AkD.A06(iIntValue);
            }
            throw C18N.A16();
        }
        int iA05 = AbstractC165637oT.A05(c479229a, ((C39401IoR) abstractC40095J0j).A00);
        GradientDrawable gradientDrawableA092 = AbstractC22355AkG.A09(0);
        gradientDrawableA092.setColor(iIntValue);
        gradientDrawableA092.setCornerRadius(iA05);
        return gradientDrawableA092;
    }

    public static Object A07(C22687Apn c22687Apn) {
        List<OYk> list = (List) c22687Apn.A01;
        AbstractC22714AqG abstractC22714AqG = (AbstractC22714AqG) c22687Apn.A03;
        for (OYk oYk : list) {
            C24750yX.A0G(oYk, 0);
            abstractC22714AqG.A00.A07.A00(oYk);
        }
        OUE oue = (OUE) c22687Apn.A02;
        InterfaceC50513OWf interfaceC50513OWf = (InterfaceC50513OWf) c22687Apn.A00;
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
        for (Object obj : list) {
            linkedHashMapA0s.put(((OYk) obj).B3d(), obj);
        }
        C18P.A1I(interfaceC50513OWf, linkedHashMapA0s);
        oue.CQ2(interfaceC50513OWf, null, linkedHashMapA0s);
        return C0Es.A00;
    }

    public static Object A08(C22687Apn c22687Apn) {
        C479229a c479229a = (C479229a) c22687Apn.A02;
        IO8 io8 = (IO8) c22687Apn.A03;
        int iA00 = AbstractC22359AkK.A00(c479229a, new C43757Kkf(io8, 7), new Object[]{io8.A0H, io8.A09});
        if (iA00 != -1 && AbstractC165627oS.A1Y((C2JG) c22687Apn.A00)) {
            ((C120855mo) c22687Apn.A01).A01(iA00, io8.A02);
        }
        return AbstractC165627oS.A0S(43);
    }

    public static Object A09(C22687Apn c22687Apn) {
        ThreadKey threadKey;
        C118285hP c118285hPA11;
        C9SB c9sb = (C9SB) c22687Apn.A03;
        C181488gO c181488gO = (C181488gO) c22687Apn.A01;
        C118265hN c118265hN = (C118265hN) c22687Apn.A02;
        EnumC190568yD enumC190568yDA01 = C9SB.A01(c118265hN);
        C118275hO c118275hOA0y = c118265hN.A0y();
        String strA0t = (c118275hOA0y == null || (c118285hPA11 = c118275hOA0y.A11()) == null) ? null : c118285hPA11.A0t(-815576439);
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary != null && (threadKey = threadSummary.A0i) != null && (enumC190568yDA01 == EnumC190568yD.A03 || enumC190568yDA01 == EnumC190568yD.A04)) {
            C22470AmA.A08(threadKey, AbstractC22357AkI.A0Y(c9sb.A01), "impression", AbstractC165597oP.A00(215), AbstractC22360AkL.A0A(strA0t));
        }
        return C0Es.A00;
    }

    public static Object A0A(C22687Apn c22687Apn) {
        HYD hyd = (HYD) c22687Apn.A00;
        HTZ htz = (HTZ) c22687Apn.A02;
        Bundle bundle = (Bundle) c22687Apn.A01;
        C118825ig c118825ig = (C118825ig) c22687Apn.A03;
        boolean zA0V = C24750yX.A0V(hyd, htz);
        String str = (String) NMy.A03.A0S();
        if (str != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) NEW.A00.A00(str);
            if (fragmentActivity == null) {
                throw AnonymousClass001.A0P("No active consent flow is opened!");
            }
            String strA0i = C18P.A0i();
            A0C(c118825ig, hyd, htz, strA0i, str);
            C37761Hx1 c37761Hx1 = new C37761Hx1();
            Bundle bundleA0G = C18N.A0G();
            if (bundle != null) {
                bundleA0G.putAll(bundle);
            }
            bundleA0G.putString("prompt_id", strA0i);
            c37761Hx1.setArguments(bundleA0G);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(fragmentActivity);
            c0a7A0F.A0S(c37761Hx1, "consent_bottom_sheet", R.id.content);
            c0a7A0F.A0G = zA0V;
            c0a7A0F.A0X(null);
            c0a7A0F.A06();
        }
        return C0Es.A00;
    }

    public static Object A0B(C22687Apn c22687Apn) {
        HYD hyd = (HYD) c22687Apn.A00;
        HTZ htz = (HTZ) c22687Apn.A02;
        Bundle bundle = (Bundle) c22687Apn.A01;
        C118825ig c118825ig = (C118825ig) c22687Apn.A03;
        boolean zA0V = C24750yX.A0V(hyd, htz);
        String str = (String) NMy.A03.A0S();
        if (str != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) NEW.A00.A00(str);
            if (fragmentActivity == null) {
                throw AnonymousClass001.A0P("No active consent flow is opened!");
            }
            String strA0i = C18P.A0i();
            A0C(c118825ig, hyd, htz, strA0i, str);
            C37771HxB c37771HxB = new C37771HxB();
            Bundle bundleA0G = C18N.A0G();
            if (bundle != null) {
                bundleA0G.putAll(bundle);
            }
            bundleA0G.putString("prompt_id", strA0i);
            c37771HxB.setArguments(bundleA0G);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(fragmentActivity);
            c0a7A0F.A0S(c37771HxB, "consent_screen", R.id.content);
            c0a7A0F.A0G = zA0V;
            c0a7A0F.A0X(null);
            c0a7A0F.A06();
        }
        return C0Es.A00;
    }

    @NeverInline
    public static void A0C(C118825ig c118825ig, HYD hyd, HTZ htz, String str, String str2) {
        D2U.A00(str, str2);
        HashMap map = D2U.A01;
        C40186J4a c40186J4a = new C40186J4a();
        c40186J4a.A01 = hyd;
        c40186J4a.A02 = htz;
        c40186J4a.A00 = c118825ig;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c40186J4a);
    }

    private final void A0D() {
        Object obj = this.A00;
        Context context = (Context) this.A01;
        List list = ((IK9) this.A03).A00.A03;
        C24750yX.A0H(context, 0, list);
        C41870Jqq.A01("settings_button_clicked");
        Activity activityA00 = C41968Jsf.A00(context);
        LFq lFq = LG4.A0b;
        LG4 lg4A01 = L7U.A01(LG4.A0Y, LG4.A0a, lFq, EnumC44982LFw.A05, C0RG.A0C);
        lg4A01.A01 = EnumC36980HgU.A04;
        C273418w c273418w = AbstractC48598NBo.A00;
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A07 = lg4A01;
        C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
        CVC cvc = new CVC();
        cvc.A05 = AnonymousClass001.A0w();
        HashMap mapA0w = AnonymousClass001.A0w();
        cvc.A04 = mapA0w;
        cvc.A03 = AnonymousClass001.A0w();
        cvc.A02 = AbstractC93734aB.A1D(0);
        cvc.A01 = activityA00;
        cvc.A00 = 719983200;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w.put("did_select_remove", new C36871Heg(new C28926Dj1(new HU8(36, list, activityA00, obj), cvc, 12)));
        HashMap mapA01 = C3K5.A01(cvc.A05);
        Map map = cvc.A04;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        int i = cvc.A00;
        mapA0w2.putAll(cvc.A03);
        L7Y.A00(cvc.A01, c49946O5f, null, null, null, "com.bloks.www.bloks.caa.login.feta_aymh_removal_bottom_sheet", null, arrayListA0t, mapA0w2, map, mapA01, i, 32, false);
    }

    private final void A0E() {
        C23011AvP c23011AvP = (C23011AvP) this.A03;
        UUID uuid = ((BluetoothGattCharacteristic) this.A00).getUuid();
        C24750yX.A0C(uuid);
        byte[] bArr = (byte[]) this.A02;
        C24750yX.A0G(bArr, 2);
        C25827CFr c25827CFr = new C25827CFr();
        c25827CFr.A00 = uuid;
        c25827CFr.A01 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C23011AvP.A00(c25827CFr, c23011AvP);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f1000$t) {
            case 0:
                C24739Bke c24739Bke = (C24739Bke) this.A03;
                MsgrQuicksnapArchive msgrQuicksnapArchive = c24739Bke.A02;
                String str = msgrQuicksnapArchive.A02.A03;
                C479229a c479229a = (C479229a) this.A02;
                int iA02 = AbstractC165617oR.A02(c479229a, c24739Bke.A00);
                boolean zA1W = C18O.A1W(msgrQuicksnapArchive.A01, FKT.A02);
                C41681s6 c41681s6 = c479229a.A06;
                MigColorScheme migColorScheme = c24739Bke.A03;
                C2JG c2jg = (C2JG) this.A01;
                C2JG c2jg2 = (C2JG) this.A00;
                return AbstractC27707D0s.A00(c41681s6, migColorScheme, str, new C22490AmU(c2jg, c2jg2, 43), new C22490AmU(c2jg2, c2jg, 44), iA02, zA1W);
            case 1:
                C24851BmS c24851BmS = (C24851BmS) this.A03;
                String str2 = ((MsgrQuicksnapMedia) c24851BmS.A06.A01).A03;
                C479229a c479229a2 = (C479229a) this.A02;
                return AbstractC27707D0s.A00(c479229a2.A06, c24851BmS.A0A, str2, C29672DwR.A00(this.A01, 27), C29672DwR.A00(this.A00, 28), AbstractC165617oR.A02(c479229a2, c24851BmS.A02), false);
            case 2:
                C1075453g c1075453g = (C1075453g) this.A01;
                C24411BfM c24411BfM = (C24411BfM) this.A03;
                c1075453g.A01(AbstractC42681u7.A02(null, null, new C22378Ake(this.A00, this.A02, c24411BfM, (InterfaceC09350Kg) null, 48), AbstractC22356AkH.A13(c24411BfM.A00), 3));
                return AbstractC22352AkD.A0K(C29672DwR.A00(c1075453g, 32));
            case 3:
                C140926iV c140926iV = (C140926iV) this.A01;
                FbUserSession fbUserSession = ((B4X) this.A03).A00;
                if (fbUserSession != null) {
                    c140926iV.A0M((Context) this.A00, AbstractC93734aB.A0F(((UnreadReelModel) this.A02).BPW()), fbUserSession, "UnreadReelsViewerFragment.onClickReel");
                    break;
                } else {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
            case 4:
                ((C2JG) this.A01).A02();
                C25191Brw c25191Brw = (C25191Brw) this.A03;
                c25191Brw.A03.A0d(false);
                C25191Brw.A05((C479229a) this.A02, AbstractC22358AkJ.A0c(), (C22709Aq9) this.A00, c25191Brw);
                break;
            case 5:
                C273418w.A0G((C273418w) this.A00);
                OrcaRsysSdk orcaRsysSdk = (OrcaRsysSdk) this.A03;
                AudioModule audioModuleA00 = C8SY.A00((EnvironmentVariablesProxy) this.A01, (OverlayConfigManagerHolder) this.A02);
                orcaRsysSdk.A0E = audioModuleA00;
                return audioModuleA00;
            case 6:
                C30229EEa c30229EEa = (C30229EEa) this.A03;
                C31755Es2 c31755Es2 = (C31755Es2) this.A00;
                C30246EEu c30246EEu = c31755Es2.A0B;
                C30229EEa.A0C(c31755Es2.A07, (ThreadSummary) this.A01, c30229EEa, c30246EEu, (EnumC28021Bz) this.A02, c31755Es2.A01, c31755Es2.A04);
                break;
            case 7:
                ((LiveData) this.A02).setValue(((Function2) this.A00).invoke(((LiveData) this.A01).getValue(), ((LiveData) this.A03).getValue()));
                break;
            case 8:
                return A03(this);
            case 9:
                Object obj = this.A02;
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                Community community = (Community) this.A01;
                ((C52742Wq) AbstractC29061Hl.A06(fbUserSession2, 65699)).A0D(new C22388Ako((Function1) new C22667ApT(33, obj, fbUserSession2, this.A00), 137), AbstractC22357AkI.A0B(community), AbstractC76803hP.A01(fbUserSession2));
                break;
            case 10:
                return A09(this);
            case 11:
                return new RunnableC28865Di2((Handler) this.A00, (AbstractC52805Pth) this.A03, (C0CN) this.A01, (EnumC52192Pex[]) this.A02);
            case 12:
                return A07(this);
            case 13:
                return A01(this);
            case 14:
                C24745Bkk c24745Bkk = (C24745Bkk) this.A03;
                Object obj2 = this.A02;
                Object obj3 = this.A01;
                C1075453g c1075453g2 = (C1075453g) this.A00;
                C273418w c273418wA02 = AbstractC29061Hl.A02(c24745Bkk.A01, 82796);
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) AbstractC22352AkD.A0m(c1075453g2);
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                LifecycleCoroutineScope lifecycleCoroutineScope = c24745Bkk.A00;
                c1075453g2.A01(lifecycleCoroutineScope != null ? AbstractC42681u7.A02(null, null, new C29049DmB(c273418wA02, c24745Bkk, obj3, obj2, null, 28), lifecycleCoroutineScope, 3) : null);
                return AbstractC22352AkD.A0K(C29685Dwe.A01(c1075453g2, 41));
            case 15:
                C24650BjD c24650BjD = (C24650BjD) this.A03;
                Object obj4 = this.A02;
                C2JG c2jg3 = (C2JG) this.A00;
                C1075453g c1075453g3 = (C1075453g) this.A01;
                C273418w c273418wA022 = AbstractC29061Hl.A02(c24650BjD.A03, 82992);
                InterfaceC880948m interfaceC880948m2 = (InterfaceC880948m) AbstractC22352AkD.A0m(c1075453g3);
                if (interfaceC880948m2 != null) {
                    interfaceC880948m2.ADv(null);
                }
                c1075453g3.A01(AbstractC22353AkE.A16(new C0226xfd00a338(CoroutineExceptionHandler.Key, c2jg3), new C22471AmB(c273418wA022, c2jg3, obj4, null, 24), c24650BjD.A00));
                return AbstractC22352AkD.A0K(new C22464Am4(c1075453g3, 12));
            case 16:
                return A00(this);
            case 17:
                return A0A(this);
            case 18:
                HYD hyd = (HYD) this.A00;
                HTZ htz = (HTZ) this.A02;
                Bundle bundle = (Bundle) this.A01;
                C118825ig c118825ig = (C118825ig) this.A03;
                String str3 = (String) NMy.A03.A0S();
                if (str3 != null) {
                    FragmentActivity fragmentActivity = (FragmentActivity) NEW.A00.A00(str3);
                    if (fragmentActivity == null) {
                        throw AnonymousClass001.A0P("No active consent flow is opened!");
                    }
                    String strA0i = C18P.A0i();
                    A0C(c118825ig, hyd, htz, strA0i, str3);
                    MsgConsentFlowDialogFragment msgConsentFlowDialogFragment = new MsgConsentFlowDialogFragment();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("prompt_id", strA0i);
                    if (bundle != null) {
                        bundleA0G.putAll(bundle);
                    }
                    msgConsentFlowDialogFragment.setArguments(bundleA0G);
                    fragmentActivity.runOnUiThread(new RunnableC28770DgV(msgConsentFlowDialogFragment, fragmentActivity));
                    break;
                }
                break;
            case 19:
                return A0B(this);
            case 20:
                return A04(this);
            case 21:
                final FbUserSession fbUserSession3 = ((MessengerMetaAiRsysDelegate) this.A03).A01;
                final AudioModule audioModuleAa3 = ((C8RR) this.A02).A0J.Aa3();
                if (audioModuleAa3 == null) {
                    throw AnonymousClass001.A0O();
                }
                P10 p10 = (P10) this.A01;
                final AudioStateManagerProxy audioStateManagerProxy = p10.A00;
                final MetaAiVoiceStateProxy metaAiVoiceStateProxy = p10.A01;
                final CallInfoStore callInfoStore = (CallInfoStore) this.A00;
                return CallClientContextConverter.CProxy.convertToMcfReference(new CallClientContext(fbUserSession3, audioStateManagerProxy, audioModuleAa3, callInfoStore, metaAiVoiceStateProxy) { // from class: X.9UC
                    public final FbUserSession A00;
                    public final AudioStateManagerProxy A01;
                    public final AudioModule A02;
                    public final CallInfoStore A03;
                    public final MetaAiVoiceStateProxy A04;

                    {
                        C18P.A1K(metaAiVoiceStateProxy, callInfoStore);
                        this.A00 = fbUserSession3;
                        this.A02 = audioModuleAa3;
                        this.A01 = audioStateManagerProxy;
                        this.A04 = metaAiVoiceStateProxy;
                        this.A03 = callInfoStore;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public ArrayList createFeatureHolders() {
                        FbUserSession fbUserSession4 = this.A00;
                        AudioModule audioModule = this.A02;
                        return AbstractC203669lB.A00(fbUserSession4, this.A01, audioModule, this.A03, this.A04);
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public AudioModule getAudioModule() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public ClientTransportMonitorProxy getClientTransportMonitorProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public ConnectFunnelProxy getConnectFunnelProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public CountdownTimerProxy getCountdownTimerProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public FbAnalyticsProxy getFbAnalyticsProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public GridOrderingParameters getGridOrderingParameters() {
                        throw new UnsupportedOperationException();
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public GridProxy getGridProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public LiveVideoProxy getLiveVideoProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public LiveVideoStore getLiveVideoStore() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public MosaicGridParams getMosaicGridParams() {
                        throw new UnsupportedOperationException();
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public MosaicGridProxy getMosaicGridProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public NetworkInfoProxy getNetworkInfoProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public RaiseHandsProxy getRaiseHandsProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public ReactionsProxy getReactionsProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public ScreenShareProxy getScreenShareProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public StarRatingProxy getStarRatingProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public SyncedClockProxy getSyncedClockProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public VideoEffectCommunicationProxy getVideoEffectCommunicationProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public VideoScoreProxy getVideoScoreProxy() {
                        return null;
                    }

                    @Override // com.facebook.rsys.extensions.gen.CallClientContext
                    public ViewProxy getViewProxy() {
                        throw new UnsupportedOperationException();
                    }
                });
            case 22:
                FbUserSession fbUserSession4 = ((MessengerMetaAiRsysDelegate) this.A03).A01;
                AudioModule audioModuleAa32 = ((C8RR) this.A02).A0J.Aa3();
                if (audioModuleAa32 == null) {
                    throw AnonymousClass001.A0O();
                }
                P10 p102 = (P10) this.A01;
                return AbstractC203669lB.A00(fbUserSession4, p102.A00, audioModuleAa32, (CallInfoStore) this.A00, p102.A01);
            case 23:
            case 24:
            case 25:
            default:
                ((InterfaceC22334Ajv) ((InterfaceC21885Ac4) this.A03)).BUj((C80023nd) this.A00, this.A02, this.A01);
                break;
            case 26:
                return AbstractC22353AkE.A0q(C24750yX.areEqual(this.A02, ((C37381jQ) C273418w.A0D(((C36651i7) this.A03).A02)).A07((C32471a2) this.A01, ((N1n) this.A00).A00)));
            case 27:
                A0E();
                break;
            case 28:
                if (!((C25116Bqj) this.A03).A0A) {
                    return null;
                }
                C1075453g c1075453g4 = (C1075453g) this.A00;
                if (!AbstractC22360AkL.A1X(c1075453g4)) {
                    return null;
                }
                AbstractC165627oS.A0N().A04(new RunnableC28776Dgb((C479229a) this.A02, (C57162hE) this.A01));
                c1075453g4.A01(C18N.A0g());
                return null;
            case 29:
                MigColorScheme migColorScheme2 = (MigColorScheme) this.A00;
                InterfaceC21913AcX interfaceC21913AcX = (InterfaceC21913AcX) this.A02;
                InterfaceC22078AfE interfaceC22078AfE = (InterfaceC22078AfE) AbstractC22353AkE.A0t(this.A01);
                C140626hx c140626hx = (C140626hx) this.A03;
                return new ANB(migColorScheme2, c140626hx.Amx(), interfaceC22078AfE, interfaceC21913AcX, c140626hx.AyX(), c140626hx.BDt());
            case 30:
                return null;
            case 31:
                RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl = (RichResponseInlineEntityManagerImpl) this.A00;
                CharSequence charSequenceA01 = richResponseInlineEntityManagerImpl.A01((CharSequence) this.A01);
                AbstractC165607oQ.A1O(((C479229a) this.A03).A06);
                return richResponseInlineEntityManagerImpl.A02(charSequenceA01, (List) this.A02);
            case 32:
                JYC jyc = (JYC) this.A02;
                L0C l0c = (L0C) this.A03;
                C24750yX.A0G(l0c, 0);
                jyc.A02 = l0c;
                L0C l0c2 = (L0C) this.A01;
                C24750yX.A0G(l0c2, 0);
                jyc.A01 = l0c2;
                U7F u7f = (U7F) this.A00;
                C24750yX.A0G(u7f, 0);
                jyc.A00 = u7f;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Context contextA0C = AbstractC22353AkE.A0C(this.A03);
                InterfaceC50855OfR interfaceC50855OfR = (InterfaceC50855OfR) this.A00;
                C03R[] c03rArr = (C03R[]) this.A02;
                return AbstractC26611Cgb.A00(contextA0C, interfaceC50855OfR, new C50368OOe(this.A01, 44), (C03R[]) Arrays.copyOf(c03rArr, c03rArr.length));
            case 34:
                return A05(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return A06(this);
            case 36:
                C2JG c2jg4 = (C2JG) this.A01;
                IRL irl = (IRL) this.A03;
                AbstractC22355AkG.A1P(c2jg4, IRL.A07(irl));
                AbstractC22355AkG.A1P((C2JG) this.A00, IRL.A06(irl));
                Function0 function0 = irl.A0B;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A0D();
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((C2JG) this.A01).A01();
                Context context = (Context) this.A00;
                JSS jss = (JSS) this.A02;
                if (context instanceof FragmentActivity) {
                    Activity activity = (Activity) context;
                    if (!activity.isDestroyed()) {
                        ViewGroup viewGroupA0E = AbstractC22357AkI.A0E(activity);
                        if (viewGroupA0E instanceof FrameLayout) {
                            FrameLayout frameLayout = (FrameLayout) viewGroupA0E;
                            C24750yX.A0G(frameLayout, 0);
                            jss.A01.post(new RunnableC43042KVq(frameLayout, jss, true));
                            break;
                        }
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                IPS.A05((InterfaceC881248q) this.A02, (IPS) this.A03, (C41968Jsf) this.A00, null, (Function0) this.A01);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((C41870Jqq) this.A01).A02("forgot_password_button_clicked", "", C05A.A0E());
                C38521IOo c38521IOo = (C38521IOo) this.A03;
                C38521IOo.A05((C2H4) this.A02, c38521IOo, (C41968Jsf) this.A00, c38521IOo.A00.A01().toString(), c38521IOo.A01);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((C38481INa) this.A03).A03.invoke();
                ((C2JG) this.A02).A05(E3B.A00);
                AbstractC41129Jce.A01((C2H4) this.A01, (C41870Jqq) this.A00);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A08(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                Object obj5 = this.A00;
                Function1 function1 = (Function1) this.A03;
                Function1 function12 = (Function1) this.A02;
                Function1 function13 = (Function1) this.A01;
                C24750yX.A0G(obj5, 0);
                C18Q.A0W(function1, function12, function13);
                C39647Isb c39647Isb = new C39647Isb();
                AbstractC22362AkN.A19(c39647Isb, "fragment_props", obj5);
                c39647Isb.A05 = function1;
                c39647Isb.A04 = function12;
                c39647Isb.A03 = function13;
                return c39647Isb;
            case 44:
                return A02(this);
            case 45:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                ImagineVideoParams imagineVideoParams = (ImagineVideoParams) this.A03;
                InterfaceC44183KsR interfaceC44183KsR = (InterfaceC44183KsR) this.A01;
                Function1 function14 = (Function1) this.A02;
                C24750yX.A0I(anonymousClass473, imagineVideoParams);
                C24750yX.A0G(function14, 3);
                C39567IrH c39567IrH = new C39567IrH();
                c39567IrH.setArguments(AbstractC41938Js5.A00(imagineVideoParams, null, anonymousClass473));
                c39567IrH.A00 = function14;
                ((AbstractC39634IsO) c39567IrH).A00 = interfaceC44183KsR;
                return c39567IrH;
            case 46:
                InterfaceC44804L6j interfaceC44804L6j = (InterfaceC44804L6j) this.A03;
                interfaceC44804L6j.CGl(new FeedbackFragmentArgs((AnonymousClass473) this.A02, ((C40940JYu) interfaceC44804L6j.Aoc().A06.getValue()).A00, C0RG.A00, null, (List) this.A01));
                break;
            case 47:
                return AbstractC41938Js5.A02((Context) this.A02, (InterfaceC44164Ks8) this.A01, (AnonymousClass473) this.A03, (Function0) this.A00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C29Y c29y = C29X.A02;
                C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0), 100.0f, 0);
                IR8 ir8 = (IR8) this.A03;
                return IR8.A05((Drawable) this.A00, ir8.A00, (C479229a) this.A02, (C2JG) this.A01, c29xA0S, ir8, ir8.A04);
            case 49:
                List list = (List) this.A03;
                Function1 function15 = (Function1) this.A02;
                return new C38533IPa(C29X.A02, (JPD) this.A00, (C41766JnB) this.A01, list, function15);
        }
        return C0Es.A00;
    }
}

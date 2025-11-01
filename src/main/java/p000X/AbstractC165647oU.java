package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.audiofx.DynamicsProcessing;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.reactions.FastMessageReactionsPanelView;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.messaging.rtc.incall.impl.countdown.RtcGroupCountdownOverlay;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p104rp.omnigrid.arlogrid.ArloGridNative;
import com.facebook.p104rp.omnigrid.builder.GridLayoutOutputBuilder;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;
import com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux;
import com.facebook.xapp.messaging.composer.send.event.RetryMessageSendEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.Logging;
import redex.C$StoreFenceHelper;

/* renamed from: X.7oU */
/* loaded from: classes5.dex */
public abstract class AbstractC165647oU {
    public static byte A00(ECQ ecq, int i) {
        return ecq.A01.get(i + ecq.A00);
    }

    public static float A01(C0Js c0Js, float f) {
        double d = ((1.0f - f) * 200.0f) + (70.0f * f);
        return (float) (f * 10.0f * (((c0Js.now() % d) / d) - 0.5d));
    }

    public static float A02(AbstractC88894Cm abstractC88894Cm, float f) {
        abstractC88894Cm.A0p(f);
        abstractC88894Cm.A0a(f);
        abstractC88894Cm.A0s(40.0f);
        abstractC88894Cm.A0r(20.0f);
        abstractC88894Cm.A0G();
        return 40.0f;
    }

    public static float A03(ECQ ecq, int i) {
        if (i != 0) {
            return ecq.A01.getFloat(i + ecq.A00);
        }
        return 0.0f;
    }

    public static int A04(View view) {
        return (int) (((view.getTop() + view.getBottom()) / 2) + view.getTranslationY());
    }

    public static int A05(MigColorScheme migColorScheme, int i) {
        return Color.argb(i, Color.red(migColorScheme.Abf()), Color.green(migColorScheme.Abf()), Color.blue(migColorScheme.Abf()));
    }

    public static int A06(ECQ ecq, int i) {
        if (i != 0) {
            return ecq.A01.getInt(i + ecq.A00);
        }
        return 0;
    }

    public static int A07(ECQ ecq, int i) {
        int i2 = i + ecq.A00;
        return i2 + ecq.A01.getInt(i2);
    }

    public static int A08(Enum r0) {
        if (r0 == null) {
            return -1;
        }
        return r0.ordinal();
    }

    public static int A09(Number number) {
        if (number == null) {
            return -1;
        }
        return number.intValue();
    }

    public static long A0A(ECQ ecq, int i) {
        int iA08 = ecq.A08(i);
        if (iA08 != 0) {
            return ecq.A01.getLong(iA08 + ecq.A00);
        }
        return 0L;
    }

    public static long A0B(C03G c03g) {
        Object obj = c03g.element;
        C24750yX.A0F(obj);
        return ((Number) obj).longValue();
    }

    public static Context A0C(Object obj) {
        Context context = (Context) obj;
        C24750yX.A0G(context, 1);
        return context;
    }

    public static Matrix A0D(float[] fArr) {
        float[] fArr2 = {fArr[0], fArr[4], fArr[12], fArr[1], fArr[5], fArr[13], fArr[3], fArr[7], fArr[15]};
        Matrix matrix = new Matrix();
        matrix.setValues(fArr2);
        return matrix;
    }

    public static AudioFormat A0E(int i, int i2) {
        return new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(i2).build();
    }

    public static DynamicsProcessing.Mbc A0F(DynamicsProcessing.Config config) {
        return config.getChannelByChannelIndex(0).getMbc();
    }

    public static SpannableStringBuilder A0G(String str, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new StyleSpan(i), 0, str.length(), 33);
        return spannableStringBuilder;
    }

    public static AttributeSet A0H(AttributeSet attributeSet, int i) {
        if ((i & 2) != 0) {
            return null;
        }
        return attributeSet;
    }

    public static ViewGroup.MarginLayoutParams A0I(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.bottomMargin = view.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
        return marginLayoutParams;
    }

    public static C6Jh A0J(int i, boolean z) {
        C6Jh c6Jh = new C6Jh();
        c6Jh.A03("player_sound_on", Boolean.valueOf(z));
        if (i != Integer.MIN_VALUE) {
            c6Jh.A05("mute_context", Integer.valueOf(i));
        }
        return c6Jh;
    }

    @NeverInline
    public static HT4 A0K(HT4 ht4, Class cls, int i, int i2) {
        return (HT4) ht4.A0M(i, cls, i2);
    }

    public static C273418w A0L(C1Ae c1Ae, int i) {
        return C273318u.A03(c1Ae.A00.A00, i);
    }

    public static C273418w A0M(ActiveCallControls activeCallControls, int i) {
        return AbstractC29061Hl.A02((AnonymousClass473) activeCallControls.A11.getValue(), i);
    }

    @NeverInline
    public static C26u A0N(C41681s6 c41681s6) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0R();
        c26uA01.A1v(AnonymousClass277.ALL, 0.0f);
        c26uA01.A2V();
        c26uA01.A2U();
        return c26uA01;
    }

    public static AnonymousClass271 A0O(C1GB c1gb, C41681s6 c41681s6, C29X c29x, InterfaceC75743dY interfaceC75743dY) {
        C29X c29x2 = new C29X(c29x, interfaceC75743dY);
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(c1gb);
        return C2H5.A0Y(c41681s6, c2h4, c29x2);
    }

    public static C29X A0P(C29X c29x, Integer num, int i, long j) {
        return new C29X(new C29X(c29x, new C61682qx(num, i, j)), new C61682qx(C0RG.A0C, i, j));
    }

    @NeverInline
    public static C29X A0Q(C29X c29x, Integer num, Integer num2, float f, int i) {
        return new C29X(new C29X(c29x, new C61672qw(num, f, i)), new C61672qw(num2, f, i));
    }

    public static C51932Rw A0R() {
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("send_state_text");
        c51932RwA02.A03(C2IU.A08);
        c51932RwA02.A04(new C125505vU(C0RG.A0N, -100.0f));
        c51932RwA02.A03(C2IU.A00);
        c51932RwA02.A01(0.0f);
        c51932RwA02.A03(C2IU.A03);
        c51932RwA02.A01(0.8f);
        return c51932RwA02;
    }

    public static C114775aW A0S(FastMessageReactionsPanelView fastMessageReactionsPanelView) {
        fastMessageReactionsPanelView.A0b = "";
        fastMessageReactionsPanelView.A0i = true;
        fastMessageReactionsPanelView.A0U = new ReactionsSet();
        return (C114775aW) C272118f.A01(68226);
    }

    public static C1289965x A0T(int i, int i2) {
        C1289965x c1289965x = new C1289965x();
        c1289965x.A03(i);
        c1289965x.A04(i2);
        c1289965x.A01(i);
        c1289965x.A02(i2);
        return c1289965x;
    }

    public static C8H8 A0U(Object obj) {
        GridLayoutInput gridLayoutInput = (GridLayoutInput) obj;
        C24750yX.A0G(gridLayoutInput, 0);
        C203649l9 c203649l9 = ArloGridNative.Companion;
        GridLayoutOutputBuilder gridLayoutOutputBuilder = new GridLayoutOutputBuilder(gridLayoutInput);
        ArloGridNative.jni_computeArloGridLayout(gridLayoutInput, gridLayoutOutputBuilder);
        return gridLayoutOutputBuilder.build();
    }

    public static AnonymousClass473 A0V(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 1);
        return anonymousClass473;
    }

    public static Boolean A0W(ThreadKey threadKey) {
        if (threadKey != null) {
            return Boolean.valueOf(threadKey.A15());
        }
        return null;
    }

    public static String A0X(C62112rg c62112rg, C167327sI c167327sI, String str) {
        c62112rg.A7f("streaming_format", str);
        c62112rg.A5N("playback_is_live_streaming", Boolean.valueOf(c167327sI.A1T()));
        return c167327sI.BNI();
    }

    public static String A0Y(ECQ ecq) {
        int iA05 = ecq.A05();
        if (iA05 != 0) {
            return ecq.A0B(iA05 + ecq.A00);
        }
        return null;
    }

    public static String A0Z(ECQ ecq, int i) {
        int iA08 = ecq.A08(i);
        if (iA08 != 0) {
            return ecq.A0B(iA08 + ecq.A00);
        }
        return null;
    }

    public static String A0a(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("Click on CTA ");
        sb.append(obj);
        sb.append(" not handled");
        return sb.toString();
    }

    public static String A0b(String str, StringBuilder sb) {
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public static String A0c(StringBuilder sb, boolean z) {
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public static StringBuilder A0d(Object obj, StringBuilder sb, StringBuilder sb2) {
        sb.append(obj);
        sb2.append(sb.toString());
        return new StringBuilder();
    }

    public static UnsupportedOperationException A0e(Object obj) {
        return new UnsupportedOperationException(obj.getClass().getSimpleName());
    }

    public static ArrayList A0f() {
        ArrayList arrayList = new ArrayList();
        String strA00 = C188408uR.A00.A00();
        if (!C24750yX.areEqual(strA00, "Off")) {
            arrayList.add(new C7YO(512, strA00));
        }
        return arrayList;
    }

    public static HashSet A0g() {
        return AbstractC23750vr.A05("PHOTO", "VIDEO");
    }

    public static HashSet A0h() {
        return AbstractC23750vr.A05("CENTER", "LEFT", "RIGHT");
    }

    public static HashSet A0i(String str, String str2) {
        return AbstractC23750vr.A05(str, str2);
    }

    public static HashSet A0j(String str, String str2, String str3, String str4) {
        return AbstractC23750vr.A05(str, str2, str3, str4);
    }

    public static HashSet A0k(String str, String str2, String str3, String str4, String str5) {
        return AbstractC23750vr.A05(str, str2, str3, str4, str5);
    }

    public static List A0l() {
        return AbstractC16250gj.A1H(13, 14, 15, 16, 17);
    }

    public static void A0m(long j, long j2) {
        C1RM.A00(Long.valueOf(j));
        C1RM.A00(Long.valueOf(j2));
    }

    public static void A0n(Context context, TypedValue typedValue, AbstractC88894Cm abstractC88894Cm) throws Resources.NotFoundException {
        context.getResources().getValue(C01882._name_removed__res_0x7f19010e, typedValue, true);
        abstractC88894Cm.A0U(typedValue.getFloat());
    }

    public static void A0o(Context context, C84783ws c84783ws) {
        c84783ws.A05(Integer.valueOf((int) context.getResources().getDimension(C01882._name_removed__res_0x7f190043)), "circularThumbnailDiameter");
        c84783ws.A05(Integer.valueOf((int) context.getResources().getDimension(C01882._name_removed__res_0x7f190043)), "thumbnailSize");
    }

    public static void A0p(Context context, C26u c26u, C46131Lrl c46131Lrl, int i) {
        c46131Lrl.A12(1.0f);
        c46131Lrl.A2O(context.getResources().getDimensionPixelSize(i));
        AbstractC88894Cm.A03(c46131Lrl.A02, c46131Lrl.A03);
        c46131Lrl.A0D();
        c26u.A2P(c46131Lrl.A01);
    }

    public static void A0q(Context context, RtcGroupCountdownOverlay rtcGroupCountdownOverlay) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        rtcGroupCountdownOverlay.A02 = C273318u.A01(context, 66204);
        FbUserSession fbUserSession = C19p.A07;
        rtcGroupCountdownOverlay.A03 = AbstractC29061Hl.A02(C1BN.A06(interfaceC90234Iy), 65971);
    }

    public static void A0r(Typeface typeface, InterfaceC881248q interfaceC881248q, C2IM c2im, long j) {
        c2im.A2v(typeface);
        c2im.A2U();
        c2im.A2g(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
        c2im.A2c(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
        c2im.A2e(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
        c2im.A2b(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
    }

    public static void A0s(Typeface typeface, C2IM c2im, C49D c49d, long j) {
        c2im.A2v(typeface);
        c2im.A2U();
        c2im.A2g(C2H6.A00(c49d.BAl(), j));
        c2im.A2c(C2H6.A00(c49d.BAl(), j));
        c2im.A2e(C2H6.A00(c49d.BAl(), j));
        c2im.A2b(C2H6.A00(c49d.BAl(), j));
    }

    public static void A0t(Typeface typeface, C2IM c2im, C41731sB c41731sB, long j) {
        c2im.A2v(typeface);
        c2im.A2U();
        c2im.A2g(C2H6.A00(c41731sB, j));
        c2im.A2c(C2H6.A00(c41731sB, j));
        c2im.A2e(C2H6.A00(c41731sB, j));
        c2im.A2b(C2H6.A00(c41731sB, j));
    }

    public static void A0u(AudioManager audioManager, String str, StringBuilder sb, boolean z) {
        sb.append(z);
        sb.append(", mic muted: ");
        sb.append(audioManager.isMicrophoneMute());
        sb.append(", music active: ");
        sb.append(audioManager.isMusicActive());
        sb.append(", speakerphone: ");
        sb.append(audioManager.isSpeakerphoneOn());
        sb.append(", BT SCO: ");
        sb.append(audioManager.isBluetoothScoOn());
        Logging.m493d(str, sb.toString());
    }

    public static void A0v(Uri uri, C26u c26u) {
        C24750yX.A0G(uri, 1);
        C196109Mf c196109Mf = new C196109Mf();
        c196109Mf.A00 = uri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26u.A2P(c196109Mf);
        c26u.A0p(130.0f);
        c26u.A0a(130.0f);
        c26u.A0R();
        c26u.A12(-13.0f);
    }

    @NeverInline
    public static void A0w(View view) {
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
    }

    public static void A0x(TextView textView, Object obj, String str) {
        textView.setText(StringFormatUtil.formatStrLocaleSafe(str, obj));
    }

    public static void A0y(AnonymousClass088 anonymousClass088, AnonymousClass088 anonymousClass0882, C0JZ c0jz, String str, int i) {
        C56332fO c56332fO = new C56332fO(c0jz, i);
        if (c56332fO.A00.isSampled()) {
            c56332fO.A08(anonymousClass088, "inform_treatment_type");
            c56332fO.A0C("inform_treatment_name", str);
            c56332fO.A08(anonymousClass0882, "thread_type");
            c56332fO.Beo();
        }
    }

    public static void A0z(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, String str) {
        abstractC09640Lv.A07("tray_session_id", str);
        c62112rg.A7h(abstractC09640Lv, "session_ids");
        c62112rg.A5q(EnumC32506FNa.MESSENGER, "surface");
        c62112rg.A5q(FOQ.A05, "sheet_type");
        c62112rg.A5q(FOP.A03, Property.SYMBOL_Z_ORDER_SOURCE);
        c62112rg.Beo();
    }

    public static void A10(C62112rg c62112rg, C40531pn c40531pn) {
        c62112rg.A7f("local_call_id", c40531pn.A0j);
        ThreadKey threadKey = c40531pn.A05;
        if (threadKey != null) {
            c62112rg.A7f("thread_type", threadKey.A1L() ? "group" : ThreadKey.A0q(threadKey) ? "canonical" : "");
        }
    }

    @NeverInline
    public static void A11(C62112rg c62112rg, String str, String str2) {
        c62112rg.A7f("page_id", str);
        c62112rg.A7f("consumer_id", str2);
        c62112rg.A7f("referrer_ui_component", "biim_composer");
        c62112rg.A7f("referrer_ui_surface", "message");
    }

    public static void A12(C62112rg c62112rg, List list, int i) {
        c62112rg.A6X("profile_pic_count", Long.valueOf(i));
        c62112rg.A7u("message_ids", list);
    }

    public static void A13(C51046Oj8 c51046Oj8, C8DF c8df) {
        c51046Oj8.A04("uSurfaceTransformMatrix", c8df.A04);
        c51046Oj8.A04("uVideoTransformMatrix", c8df.A05);
        c51046Oj8.A04("uSceneTransformMatrix", c8df.A03);
    }

    public static void A14(TreeJNI treeJNI, C5VS c5vs) {
        c5vs.A00 = treeJNI.getIntValue(-1221029593);
        c5vs.A04 = treeJNI.getIntValue(113126854);
    }

    public static void A15(InterfaceC881248q interfaceC881248q, C6G4 c6g4, long j, boolean z) {
        c6g4.A2V(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
        c6g4.A2P();
        c6g4.A2R();
        c6g4.A2Q();
        c6g4.A2a(-1);
        c6g4.A2g(z);
        c6g4.A2h(z);
        c6g4.A2e(z);
        c6g4.A2f(z);
    }

    @NeverInline
    public static void A16(C2IM c2im, int i, boolean z) {
        c2im.A2k(z ? 1 : 0);
        c2im.A2X();
        c2im.A2V();
        c2im.A37(z);
        c2im.A2m(z ? 1 : 0);
        c2im.A2l(i);
        c2im.A33(null);
    }

    public static void A17(C2IM c2im, int i, boolean z, boolean z2) {
        c2im.A2Y(i);
        c2im.A2S();
        c2im.A39(z);
        c2im.A35(z2);
        c2im.A38(z2);
        c2im.A36(z);
        c2im.A1m(null);
    }

    public static void A18(C2IM c2im, boolean z) {
        c2im.A2k(z ? 1 : 0);
        c2im.A2X();
        c2im.A2V();
        c2im.A37(z);
        c2im.A2m(z ? 1 : 0);
        c2im.A2T();
        c2im.A33(null);
    }

    public static void A19(C29W c29w, C2HE c2he) {
        c2he.A2l(c29w);
        c2he.A1N(2132344832);
        c2he.A21(AnonymousClass277.BOTTOM, 2132344832);
        c2he.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f190018);
    }

    public static void A1A(C5QF c5qf, C6ZJ c6zj) {
        C6ZK c6zk = c6zj.A02;
        C24750yX.A0F(c6zk);
        Message message = new Message(c5qf);
        C6SR c6sr = c6zk.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A0a.A1r(message);
    }

    public static void A1B(C4H5 c4h5, EnumC134246Ry enumC134246Ry, String str) {
        List listSingletonList = Collections.singletonList(new C22571Anq(enumC134246Ry));
        C24750yX.A0C(listSingletonList);
        c4h5.ARf(new AddAiBotCommandsWithNux(str, listSingletonList));
    }

    public static void A1C(C4H5 c4h5, Object obj) {
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) obj).A00;
        C24750yX.A0G(interfaceC164647mX, 0);
        RetryMessageSendEvent retryMessageSendEvent = new RetryMessageSendEvent();
        retryMessageSendEvent.A00 = interfaceC164647mX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(retryMessageSendEvent);
    }

    public static void A1D(OYF oyf, C46131Lrl c46131Lrl, String str, boolean z) {
        c46131Lrl.A2Q(str);
        c46131Lrl.A2P(oyf);
        c46131Lrl.A01.A04 = z;
        c46131Lrl.A0R();
        c46131Lrl.A1v(AnonymousClass277.LEFT, 0.0f);
        c46131Lrl.A13(0.0f);
        c46131Lrl.A1v(AnonymousClass277.RIGHT, 0.0f);
    }

    public static void A1E(ImmutableList.Builder builder, Object obj, String str) {
        Object obj2 = HTY.A01;
        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("AttachmentProperty", C64Z.class, -862478847);
        treeBuilderJNI.setString("key", str);
        TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("TextWithEntities", C64Z.class, -522988944);
        treeBuilderJNI2.setString("text", obj.toString());
        treeBuilderJNI.setTree("value", treeBuilderJNI2.getResult(C9EL.class, -522988944));
        builder.add((Object) treeBuilderJNI.getResult(C194649Ge.class, -862478847));
    }

    public static void A1F(ImmutableList.Builder builder, Iterator it) {
        C194519Fr c194519Fr = (C194519Fr) ((C58462jc) it.next()).A0L(-1890252483, C194519Fr.class, -1095075201);
        C24750yX.A0K(c194519Fr, "null cannot be cast to non-null type com.facebook.messaging.montage.graphql.FetchMontageArtPickerQueryInterfaces.MessengerMontageArtPickerSticker");
        builder.add((Object) c194519Fr.A0m());
    }

    public static void A1G(ECQ ecq, ECQ ecq2, int i) {
        int i2 = i + ecq.A00;
        int i3 = i2 + ecq.A01.getInt(i2);
        ByteBuffer byteBuffer = ecq.A01;
        ecq2.A00 = i3;
        ecq2.A01 = byteBuffer;
    }

    public static void A1H(Object obj) {
        C24750yX.A0G(obj, 0);
        C78343kV.A03.A09("SafetyWarningControllerImpl", "Failed to fetch user", obj);
    }

    public static void A1I(String str, AudioManager audioManager, int i, StringBuilder sb) {
        sb.append(AbstractC10760Rg.A0k("  ", str, ": "));
        sb.append("volume=");
        sb.append(audioManager.getStreamVolume(i));
        sb.append(", max=");
        sb.append(audioManager.getStreamMaxVolume(i));
    }

    public static void A1J(StringBuilder sb) {
        sb.append("Android SDK: ");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", Release: ");
        sb.append(Build.VERSION.RELEASE);
        sb.append(", Brand: ");
        sb.append(Build.BRAND);
        sb.append(", Device: ");
        sb.append(Build.DEVICE);
        sb.append(", Id: ");
        sb.append(Build.ID);
        sb.append(", Hardware: ");
        sb.append(Build.HARDWARE);
        sb.append(", Manufacturer: ");
        sb.append(Build.MANUFACTURER);
        sb.append(", Model: ");
        sb.append(Build.MODEL);
        sb.append(", Product: ");
    }

    public static void A1K(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(false);
    }

    public static boolean A1L() {
        return C8RY.A00().A01();
    }

    public static boolean A1M(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.polling.plugins.core.PollingCoreKillSwitch");
        return (boolBZU == null && (boolBZU = AbstractC136356aK.A00((i = C1Y5.A00))) == null) ? AbstractC136356aK.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }

    public static boolean A1N(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.xma.template.plugins.core.XmaTemplateCoreKillSwitch");
        return (boolBZU != null || (AbstractC183128ja.A00 == (i = C1Y5.A00) && (boolBZU = AbstractC183128ja.A01) != null)) ? boolBZU.booleanValue() : AbstractC183128ja.A00(c1ye, atomicInteger, i);
    }

    public static boolean A1O(C4H2 c4h2, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
        return (boolBZU == null && (boolBZU = AbstractC135766Yc.A00((i = C1Y5.A00))) == null) ? AbstractC135766Yc.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }

    public static boolean A1P(ECQ ecq, int i) {
        int iA08 = ecq.A08(i);
        return (iA08 == 0 || ecq.A01.get(iA08 + ecq.A00) == 0) ? false : true;
    }

    public static C03R[] A1Q() {
        return new C03R[]{new C03R(C53582a8.class, new C53582a8(195771409088126L))};
    }

    public static C03R[] A1R() {
        return new C03R[]{new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
    }
}

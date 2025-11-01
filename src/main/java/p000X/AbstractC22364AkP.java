package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.composer.emoji.event.EmojiClickEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AkP */
/* loaded from: classes6.dex */
public abstract class AbstractC22364AkP {
    public static int A00(long j, int i) {
        return (i + ((int) (j ^ (j >>> 32)))) * 31;
    }

    public static int A01(Parcel parcel, Number number) {
        if (number == null) {
            return 0;
        }
        parcel.writeInt(1);
        return number.intValue();
    }

    public static int A02(InterfaceC10960Sg interfaceC10960Sg, int i) {
        return interfaceC10960Sg.AEe(i) ? 32 : 16;
    }

    public static int A03(InterfaceC10960Sg interfaceC10960Sg, Object obj) {
        return interfaceC10960Sg.AEg(obj) ? 4 : 2;
    }

    public static int A04(C41681s6 c41681s6) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return C0DE.A02(context, R.attr._name_removed__res_0x7f040d9d, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a));
    }

    public static int A05(C74E c74e) {
        return c74e.A02() ? 36 : 24;
    }

    public static Typeface A06() {
        Typeface typefaceCreate = Typeface.create(Typeface.DEFAULT, 600, false);
        C24750yX.A0F(typefaceCreate);
        return typefaceCreate;
    }

    public static Uri.Builder A07() {
        return new Uri.Builder().scheme("https").authority("m.me");
    }

    public static SpannableString A08(C0DK c0dk, MigColorScheme migColorScheme, C99o c99o, String str) {
        c99o.A00 = migColorScheme.AwF();
        c0dk.A06(c99o, "[[community_standards]]", str, 33);
        return c0dk.A00();
    }

    public static SpannableString A09(C0DK c0dk, Object obj, String str) {
        c0dk.A06(obj, str, str, 33);
        return c0dk.A00();
    }

    public static View A0A(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        return layoutInflater.inflate(C01932._name_removed__res_0x7f1e036b, viewGroup, false);
    }

    public static View A0B(ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        C24750yX.A0C(layoutInflaterFrom);
        layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e047a, viewGroup);
        return AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0d88);
    }

    public static View A0C(FbFragmentActivity fbFragmentActivity) {
        fbFragmentActivity.setContentView(C01932._name_removed__res_0x7f1e01ce);
        return fbFragmentActivity.A2e(R.id._name_removed__res_0x7f0b07ae);
    }

    public static FrameLayout A0D(Context context) {
        C24750yX.A0G(context, 0);
        return new FrameLayout(context);
    }

    public static C1D3 A0E() {
        return (C1D3) C272118f.A01(16469);
    }

    public static C53G A0F() {
        C53G c53gA00 = C53T.A00(C53F.A0P);
        ((HTF) c53gA00).A05 = C53V.A05;
        return c53gA00;
    }

    public static C58472je A0G(Object obj) {
        C0AX.A01(obj);
        return ((C84883x4) C272118f.A01(81950)).A00();
    }

    public static C58472je A0H(C03R c03r) {
        C58472je c58472je = new C58472je(136);
        c58472je.A0A("prompt", (String) c03r.first);
        c58472je.A0A("response", (String) c03r.second);
        return c58472je;
    }

    public static HT4 A0I(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0W(cls, -592467095, 42196336, i);
    }

    public static C2CD A0J(Uri uri) {
        C2F8 c2f8A01 = C2F8.A01(uri);
        C112745Qc c112745Qc = new C112745Qc();
        c112745Qc.A08 = true;
        c112745Qc.A0A = true;
        c2f8A01.A04 = new C82713sZ(c112745Qc);
        return c2f8A01.A04();
    }

    public static C271918d A0K(Fragment fragment) {
        return new C271918d(fragment.requireContext(), 66203);
    }

    public static C273418w A0L(C41681s6 c41681s6) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return C273318u.A01(context, 66203);
    }

    public static LithoView A0M(Context context, LifecycleOwner lifecycleOwner, C1GB c1gb) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return LithoView.A00(context, lifecycleOwner, c1gb, new C1071551n(lifecycleOwner));
    }

    public static LithoView A0N(Fragment fragment) {
        LithoView lithoView = new LithoView(fragment.requireContext(), (AttributeSet) null);
        lithoView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return lithoView;
    }

    public static AnonymousClass271 A0O(EnumC34131dQ enumC34131dQ, C41681s6 c41681s6, MigColorScheme migColorScheme, String str, Function1 function1) {
        AnonymousClass271 anonymousClass271A05 = C32053EyD.A05(enumC34131dQ, c41681s6, new C49332Fj(function1), migColorScheme, str);
        C24750yX.A0C(anonymousClass271A05);
        return anonymousClass271A05;
    }

    public static C45111yW A0P(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(361562789096680L));
        return c45111yWA00;
    }

    public static C51982Sb A0Q() {
        C2SW c2sw = new C2SW();
        c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
        return c2sw.ACS();
    }

    public static C2O6 A0R(Fragment fragment) {
        return new C2O6(fragment.requireContext().getColor(C01872._name_removed__res_0x7f1802b9), fragment.requireContext().getColor(C01872._name_removed__res_0x7f1802b8));
    }

    public static ThreadSummary A0S(long j) {
        C2MQ c2mq = new C2MQ();
        c2mq.A02(ThreadKey.A09(j));
        c2mq.A0c = EnumC28011By.A0F;
        return new ThreadSummary(c2mq);
    }

    public static BSf A0T(LiveData liveData) {
        BSf bSf = (BSf) liveData.getValue();
        return bSf == null ? new BSf(null, null, null, null, null, null, null, null, null, true, true, true, false) : bSf;
    }

    public static C1087258t A0U(MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2) {
        Preconditions.checkNotNull(migColorScheme);
        C1087258t c1087258t = new C1087258t();
        c1087258t.A00 = migColorScheme;
        c1087258t.A02 = charSequence;
        c1087258t.A01 = charSequence2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1087258t;
    }

    public static C57A A0V(UBW ubw, MigColorScheme migColorScheme) {
        C57A c57aA01 = C5Z0.A01(ubw, migColorScheme);
        C272118f.A01(82138);
        return c57aA01;
    }

    public static C5CD A0W(FbUserSession fbUserSession, C41681s6 c41681s6, C1083656w c1083656w, MigColorScheme migColorScheme, ImmutableList.Builder builder) {
        c1083656w.A05(migColorScheme);
        c1083656w.A06(builder.build());
        InterfaceC163557ke interfaceC163557keA00 = c1083656w.A00();
        C24750yX.A0K(interfaceC163557keA00, "null cannot be cast to non-null type com.facebook.mig.listitem.medium.MigMediumListItem");
        return C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA00);
    }

    public static C2HE A0X(InterfaceC881248q interfaceC881248q) {
        return C2H9.A05(interfaceC881248q.AgU(), 0);
    }

    public static MailboxFeature A0Y(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        return (MailboxFeature) C1C7.A05(anonymousClass473, 65699);
    }

    public static C1CP A0Z(HT4 ht4, String str, int i) {
        PicSquareUrlWithSize picSquareUrlWithSize = new PicSquareUrlWithSize(i, str);
        C1CP c1cp = new C1CP();
        c1cp.A04(ht4.A0m());
        c1cp.A0w = ht4.A0t(-160985414);
        c1cp.A0v = ht4.A0l();
        c1cp.A0h = new PicSquare(picSquareUrlWithSize, null, null);
        c1cp.A0P = C1CR.A03;
        return c1cp;
    }

    public static C43961wV A0a(View view, int i) {
        return C43961wV.A00((ViewStub) view.findViewById(i));
    }

    public static Boolean A0b(FbUserSession fbUserSession, D9C d9c, String str) {
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(D9C.A00(d9c).A01(fbUserSession, str));
    }

    public static String A0c(AbstractC09640Lv abstractC09640Lv, Number number) {
        abstractC09640Lv.A07("referrer_surface", "message_thread");
        return number.intValue() == 2 ? "star_tab_tray" : "avatar_sticker_tray";
    }

    public static String A0d(C1D3 c1d3, Object obj, String str) {
        return new SimpleDateFormat(str, c1d3.A04()).format(obj);
    }

    public static String A0e(Throwable th) {
        String message = th.getMessage();
        return message == null ? th.toString() : message;
    }

    public static List A0f(LiveData liveData, C479229a c479229a) {
        List list = (List) AbstractC41083Jbs.A00(liveData, c479229a);
        return list == null ? C17700kr.A00 : list;
    }

    public static List A0g(Object obj, Object obj2) {
        return AbstractC16250gj.A1H((Double) obj, (Double) obj2);
    }

    public static C03R A0h(CLU clu, Object obj) {
        return new C03R(Integer.valueOf(clu.value), obj);
    }

    public static void A0i(Context context, Window window, C271918d c271918d, MigColorScheme migColorScheme, C0K4 c0k4) {
        if (C43331vN.A00((FbUserSession) c0k4.getValue())) {
            ((C43341vO) C28231Dh.A01(context, 67513)).A03(window, (FbUserSession) c0k4.getValue(), migColorScheme);
        } else {
            ((C93774aF) c271918d.get()).A02(window, migColorScheme);
        }
    }

    public static void A0j(Context context, C158027b5 c158027b5, C1083656w c1083656w, MigColorScheme migColorScheme, int i) {
        c1083656w.A03 = c158027b5.A02(context, "", i, migColorScheme.B7P());
        c1083656w.A01();
    }

    public static void A0k(Intent intent) {
        intent.putExtra("extra_quit_thread_setting_on_back", true);
    }

    public static void A0l(Resources resources, AbstractC88894Cm abstractC88894Cm, int i) {
        abstractC88894Cm.A0p(resources.getDimension(i) / resources.getDisplayMetrics().density);
        abstractC88894Cm.A0a(resources.getDimension(i) / resources.getDisplayMetrics().density);
    }

    public static void A0m(ContentObserver contentObserver, Fragment fragment) {
        fragment.requireContext().getContentResolver().unregisterContentObserver(contentObserver);
    }

    public static void A0n(BaseBundle baseBundle, Enum r3) {
        baseBundle.putString("arg_entry_point", r3.name());
    }

    public static void A0o(Bundle bundle, Parcelable parcelable) {
        bundle.putParcelable("thread_key", new OpaqueParcelable(parcelable));
    }

    public static void A0p(View view, ViewGroup viewGroup) {
        if (view == null || viewGroup.indexOfChild(view) != -1) {
            return;
        }
        viewGroup.addView(view);
    }

    public static void A0q(View view, C0M4 c0m4) {
        view.setBackgroundColor(((MigColorScheme) c0m4.get()).BHB());
    }

    public static void A0r(ViewPropertyAnimator viewPropertyAnimator, EnumC125495vT enumC125495vT) {
        viewPropertyAnimator.setDuration(enumC125495vT.A00()).alpha(1.0f).start();
    }

    public static void A0s(Fragment fragment, FragmentActivity fragmentActivity) {
        C0A7 c0a7 = new C0A7(fragmentActivity.BH4());
        c0a7.A0O(fragment, R.id._name_removed__res_0x7f0b07af);
        c0a7.A06();
    }

    public static void A0t(AnonymousClass088 anonymousClass088, C62112rg c62112rg) {
        c62112rg.A5q(anonymousClass088, "current_module");
        c62112rg.A5q(CO0.A01, TraceFieldType.AdhocEventName);
        c62112rg.A7f("fc_session_id", "");
        c62112rg.A7f("interface", "mobile_app");
        c62112rg.A5q(MKM.MESSENGER, "target_account_type");
        c62112rg.Beo();
    }

    public static void A0u(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg) {
        if (c62112rg.isSampled()) {
            c62112rg.A7h(abstractC09640Lv, "event_data");
            c62112rg.Beo();
        }
    }

    public static void A0v(C62112rg c62112rg, long j, long j2) {
        c62112rg.A6X(TraceFieldType.RequestID, Long.valueOf(j));
        c62112rg.A6X("request_position", Long.valueOf(j2));
    }

    public static void A0w(HTF htf) {
        htf.A0A = new BPD(20, 4.0f, 1291845632);
    }

    public static void A0x(GraphQlCallInput graphQlCallInput, List list, C03R c03r) {
        graphQlCallInput.A08("background_picture_width", (Double) c03r.first);
        graphQlCallInput.A08("background_picture_height", (Double) c03r.second);
        graphQlCallInput.A0B("background_picture_center", list);
    }

    public static void A0y(GraphQlQueryParamSet graphQlQueryParamSet, C84783ws c84783ws) {
        c84783ws.A00 = graphQlQueryParamSet;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(-338181066);
        c1f6.A08(1735518709);
        c1f6.A08(109250890);
        c1f6.build();
    }

    public static void A0z(C273418w c273418w) {
        ((C37371jP) c273418w.A00.get()).A01();
    }

    public static void A10(C41681s6 c41681s6, Object obj) {
        c41681s6.A0R(new C52122Sr(new Object[]{obj}, Integer.MIN_VALUE));
    }

    public static void A11(AnonymousClass209 anonymousClass209, LithoView lithoView, C07550Bi c07550Bi) {
        c07550Bi.A0F = false;
        anonymousClass209.A08 = c07550Bi.A00();
        lithoView.A12(anonymousClass209.A00());
    }

    @NeverInline
    public static void A12(C89744Gn c89744Gn, Emoji emoji) {
        C170877yM c170877yM = new C170877yM();
        C24750yX.A0G(emoji, 0);
        EmojiClickEvent emojiClickEvent = new EmojiClickEvent();
        emojiClickEvent.A00 = emoji;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c170877yM.A02(emojiClickEvent);
        c89744Gn.A00(c170877yM);
    }

    public static void A13(C2H4 c2h4, MigColorScheme migColorScheme, InterfaceC36401HRb interfaceC36401HRb, CharSequence charSequence) {
        c2h4.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, interfaceC36401HRb, null, charSequence, null, 0, true, false, false, false));
    }

    public static void A14(C2IM c2im, boolean z) {
        c2im.A2k(0);
        c2im.A2X();
        c2im.A2V();
        c2im.A37(z);
        c2im.A2m(0);
        c2im.A2T();
        c2im.A33(null);
    }

    public static void A15(C25813CDz c25813CDz, float f, float f2) {
        c25813CDz.A02 = new C59125Tid(0.5f, 1.2f);
        c25813CDz.A01 = new C59126Tie(f);
        ((C59124Tic) c25813CDz).A02 = new C59126Tie(f2);
        c25813CDz.A04 = new C59125Tid(-45.0f, 45.0f);
    }

    public static void A16(C79063lu c79063lu, String str) {
        c79063lu.A01.A0B = new C4VK(str);
    }

    public static void A17(MigColorScheme migColorScheme, C2HE c2he, CharSequence charSequence) {
        c2he.A2p(migColorScheme);
        c2he.A2q(charSequence);
        c2he.A2Z();
        c2he.A2U();
    }

    public static void A18(MigColorScheme migColorScheme, C93934aX c93934aX, boolean z) {
        c93934aX.A2T(migColorScheme);
        c93934aX.A2a(z);
        c93934aX.A2U(EnumC34121dP.A06);
        c93934aX.A2R(migColorScheme.B7P());
    }

    public static void A19(String str, StringBuilder sb, int i) {
        char cCharAt = str.charAt(i);
        if (Character.isDigit(cCharAt)) {
            sb.append(cCharAt);
        }
    }

    public static void A1A(String str, InterfaceC09350Kg interfaceC09350Kg) {
        interfaceC09350Kg.resumeWith(C0AX.A00(new Throwable(str)));
    }

    public static void A1B(AbstractCollection abstractCollection, Iterator it) {
        Object next = it.next();
        HT4 ht4 = (HT4) next;
        String strA0l = ht4.A0l();
        if (strA0l == null || AbstractC18130li.A0Q(strA0l) || ht4.A0g(CMC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) == null) {
            return;
        }
        abstractCollection.add(next);
    }

    public static void A1C(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(((C28565Dct) it.next()).A03.A17);
    }

    public static boolean A1D(FbUserSession fbUserSession, C45761zk c45761zk, C2H4 c2h4, MigColorScheme migColorScheme) {
        C24265Bd0 c24265Bd0 = new C24265Bd0();
        c24265Bd0.A00 = fbUserSession;
        c24265Bd0.A02 = migColorScheme;
        c24265Bd0.A01 = c45761zk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(c24265Bd0);
        C24750yX.A0G(fbUserSession, 1);
        C24120Baf c24120Baf = new C24120Baf();
        c24120Baf.A00 = fbUserSession;
        c24120Baf.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(c24120Baf);
        return true;
    }

    public static boolean A1E(GraphQlQueryParamSet graphQlQueryParamSet, String str) {
        C24750yX.A0G(str, 0);
        graphQlQueryParamSet.A06("persona_id", str);
        return false;
    }

    public static boolean A1F(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        return ((MobileConfigUnsafeContext) C131156Fa.A00(GeneratedThemeCreationFragment.A06(generatedThemeCreationFragment))).Ac4(36323045229285168L);
    }

    public static boolean A1G(C37601jo c37601jo) {
        return ((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).Ac4(36324011596469355L);
    }

    public static C0K8[] A1H(Class cls) {
        return new C0K8[]{new C072509z(cls, "communityMessagingLogger", "getCommunityMessagingLogger()Lcom/facebook/messaging/communitymessaging/analytics/CommunityMessagingLogger;"), new C0R7(cls, "communityId", "getCommunityId()J", 0), new C0R7(cls, "groupId", "getGroupId()J", 0)};
    }
}

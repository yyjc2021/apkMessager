package p000X;

import android.content.Context;
import android.os.Bundle;
import android.preference.Preference;
import android.util.TypedValue;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.cutover.plugins.openthreadviewbannerctahandler.OpenThreadViewBannerCtaHandlerImplementation;
import com.facebook.messaging.cutover.plugins.secretconversations.e2eethreadviewbannerctahandler.PostCutoverThreadViewBannerCtaHandlerImplementation;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.deletemessage.p040ui.UnsendMessageDialogFragment;
import com.facebook.messaging.dogfooding.p042ui.bottomsheet.DogfoodingAssistantBottomSheetActivity;
import com.facebook.messaging.editmessage.plugins.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation;
import com.facebook.messaging.editmessage.plugins.editmessage.sendercontext.EditMessageDecorationImplementation;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellPinHardBlockSetupFragment;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.edit.event.CancelMessageEditEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akv */
/* loaded from: classes6.dex */
public final class C22395Akv extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f875$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22395Akv(Object obj, int i) {
        super(1);
        this.f875$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C22395Akv c22395Akv) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        MagicWordsViewData magicWordsViewData = (MagicWordsViewData) c22395Akv.A00;
        ThreadSummary threadSummary = threadSummaryDataModel.A00;
        if (!C24750yX.areEqual(threadSummaryDataModel.A02, "SUCCESS") || threadSummary == null) {
            magicWordsViewData.A0L.clear();
            return C05A.A0E();
        }
        Collection collectionValues = threadSummary.A1I.values();
        C24750yX.A0C(collectionValues);
        List listA00 = C22559Ane.A00(collectionValues, 4);
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(listA00));
        for (Object obj2 : listA00) {
            String str = ((MagicWord) obj2).A03;
            C24750yX.A0C(str);
            linkedHashMapA0s.put(C24750yX.A04(str), obj2);
        }
        HashSet hashSet = magicWordsViewData.A0L;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            MagicWord magicWord = (MagicWord) it.next();
            String str2 = magicWord.A03;
            C24750yX.A0C(str2);
            String strA04 = C24750yX.A04(str2);
            MagicWord magicWord2 = (MagicWord) linkedHashMapA0s.get(strA04);
            if (magicWord2 == null || AbstractC26436CdR.A00(magicWord2, magicWord) || magicWordsViewData.A0M.containsKey(strA04)) {
                Object obj3 = linkedHashMapA0s.get(strA04);
                if (obj3 != null) {
                    arrayListA0t.add(obj3);
                }
            }
        }
        hashSet.clear();
        hashSet.addAll(arrayListA0t);
        MagicWordsViewData.A00(magicWordsViewData, linkedHashMapA0s, false);
        return linkedHashMapA0s;
    }

    public static Object A01(Object obj, C22395Akv c22395Akv) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        MagicWordsViewData magicWordsViewData = (MagicWordsViewData) c22395Akv.A00;
        C273418w.A0G(magicWordsViewData.A0D);
        Context context = magicWordsViewData.A01;
        FbUserSession fbUserSession = magicWordsViewData.A07;
        C18P.A1I(context, fbUserSession);
        C26145CUa c26145CUa = new C26145CUa();
        c26145CUa.A01 = context;
        c26145CUa.A02 = fbUserSession;
        c26145CUa.A03 = AbstractC22354AkF.A0F();
        c26145CUa.A04 = C273518x.A00(16587);
        c26145CUa.A00 = C18N.A08(C1CO.A09(C271818c.A00(67916)), 36596574516612545L) * 3600;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ThreadSummary threadSummary = threadSummaryDataModel.A00;
        C24750yX.A0G(fbUserSession, 0);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        if (threadSummary == null) {
            AbstractC22357AkI.A0G(c26145CUa.A03).A00(mutableLiveDataA0A, false);
            return mutableLiveDataA0A;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A07("thread_ids", AbstractC93734aB.A0y(C18O.A0g(threadSummary.A0i)));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23628BFp.class, null, "MagicWordsQuery", null, "fbandroid", null, 69249155, 0, 294093741L, 294093741L, false, true));
        long j = c26145CUa.A00;
        c84793wtA0F.A0C(j);
        c84793wtA0F.A0B(j);
        C1O9.A02(fbUserSession).ASb(new C28008DIf(mutableLiveDataA0A, c26145CUa, 0), new C34867Ggi(0, mutableLiveDataA0A, fbUserSession, c26145CUa, threadSummary), c84793wtA0F);
        return mutableLiveDataA0A;
    }

    public static Object A02(Object obj, C22395Akv c22395Akv) {
        String strA15;
        ThreadSummary threadSummary = (ThreadSummary) obj;
        C24750yX.A0G(threadSummary, 0);
        PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation = (PostCutoverThreadViewBannerCtaHandlerImplementation) c22395Akv.A00;
        C139736gO c139736gO = postCutoverThreadViewBannerCtaHandlerImplementation.A04;
        ThreadKey threadKey = postCutoverThreadViewBannerCtaHandlerImplementation.A05;
        Long l = threadSummary.A1Z;
        if (l == null || (strA15 = l.toString()) == null) {
            strA15 = AbstractC93734aB.A15(threadKey);
        }
        boolean zA0Q = C24750yX.A0Q(0, threadKey, strA15);
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA04 = C56332fO.A04(C139736gO.A00(c139736gO));
            if (C0JZ.A00(c56332fOA04)) {
                c56332fOA04.A0C("event_type", "secret_conversation_post_cutover_thread_banner_v2_dismissed_event");
                AbstractC22363AkO.A1E(c56332fOA04, threadKey, strA15, strA00, zA0Q);
            }
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22395Akv c22395Akv) {
        User user = (User) obj;
        C24750yX.A0G(user, 0);
        PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation = (PostCutoverThreadViewBannerCtaHandlerImplementation) c22395Akv.A00;
        C139736gO c139736gO = postCutoverThreadViewBannerCtaHandlerImplementation.A04;
        ThreadKey threadKey = postCutoverThreadViewBannerCtaHandlerImplementation.A05;
        String str = user.A17;
        C24750yX.A0C(str);
        C24750yX.A0G(threadKey, 0);
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA04 = C56332fO.A04(C139736gO.A00(c139736gO));
            if (C0JZ.A00(c56332fOA04)) {
                c56332fOA04.A0C("event_type", "secret_conversation_post_cutover_thread_banner_v2_view_archived_chat_cta_click_event");
                AbstractC22363AkO.A1E(c56332fOA04, threadKey, str, strA00, true);
            }
        }
        AbstractC27820D5w.A02(postCutoverThreadViewBannerCtaHandlerImplementation.A00, user, "SECRET_CONVERSATION_E2EE_THREAD_BANNER");
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A04(Object obj, C22395Akv c22395Akv) {
        EbDefaultUpsellPinHardBlockSetupFragment ebDefaultUpsellPinHardBlockSetupFragment;
        EnumC26000CMu enumC26000CMu;
        CJT cjt = (CJT) obj;
        if (cjt != null) {
            int iOrdinal = cjt.ordinal();
            if (iOrdinal == 1) {
                ebDefaultUpsellPinHardBlockSetupFragment = (EbDefaultUpsellPinHardBlockSetupFragment) c22395Akv.A00;
                ebDefaultUpsellPinHardBlockSetupFragment.A20();
            } else if (iOrdinal == 2) {
                ebDefaultUpsellPinHardBlockSetupFragment = (EbDefaultUpsellPinHardBlockSetupFragment) c22395Akv.A00;
                if (!ebDefaultUpsellPinHardBlockSetupFragment.A24()) {
                    ebDefaultUpsellPinHardBlockSetupFragment.A1y();
                }
            } else if (iOrdinal == 3) {
                ebDefaultUpsellPinHardBlockSetupFragment = (EbDefaultUpsellPinHardBlockSetupFragment) c22395Akv.A00;
                enumC26000CMu = EnumC26000CMu.A02;
                String str = enumC26000CMu.key;
                if (ebDefaultUpsellPinHardBlockSetupFragment.A01 != null) {
                    C24750yX.A0O("intentBuilder");
                    throw C0RU.createAndThrow();
                }
                AbstractC22358AkJ.A13(Bundle.EMPTY, ebDefaultUpsellPinHardBlockSetupFragment.A1b(), ebDefaultUpsellPinHardBlockSetupFragment, str);
            }
            enumC26000CMu = EnumC26000CMu.A0D;
            String str2 = enumC26000CMu.key;
            if (ebDefaultUpsellPinHardBlockSetupFragment.A01 != null) {
            }
        }
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22395Akv c22395Akv) {
        Emoji emoji = (Emoji) obj;
        C24750yX.A0G(emoji, 0);
        C56456S8h c56456S8h = (C56456S8h) c22395Akv.A00;
        float f = RecyclerView.A1F;
        Bundle bundleA0G = C18N.A0G();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c56456S8h.getContext());
        bundleA0G.putParcelable("emoji", emoji);
        C1ER.A00(C1EO.A00(bundleA0G, fbUserSessionA0G, CallerContext.A06(C56456S8h.class), (BlueServiceOperationFactory) C273418w.A0D(c56456S8h.A00), C18M.A00(16), -703942506), true);
        Function1 function1 = c56456S8h.A03;
        if (function1 != null) {
            function1.invoke(emoji);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A06(C22395Akv c22395Akv) {
        ParticipantInfo participantInfo;
        int i;
        InterfaceC165037nE interfaceC165037nE;
        AccessibilityManager accessibilityManager;
        ParticipantInfo participantInfo2;
        EditMessageDecorationImplementation editMessageDecorationImplementation = (EditMessageDecorationImplementation) c22395Akv.A00;
        C181488gO c181488gO = editMessageDecorationImplementation.A06;
        Message message = c181488gO.A03;
        ImmutableList immutableList = message.A12;
        if (immutableList != null && !immutableList.isEmpty()) {
            boolean z = c181488gO.A0X;
            A0Q a0q = (A0Q) C273418w.A0D(editMessageDecorationImplementation.A02);
            FbUserSession fbUserSession = editMessageDecorationImplementation.A01;
            ThreadSummary threadSummary = c181488gO.A05;
            String str = message.A1f;
            if (z) {
                if (str != null && (participantInfo2 = message.A0L) != null && participantInfo2.A0G.f3830id != null && threadSummary != null) {
                    i = 556;
                    A0Q.A00(fbUserSession, a0q, message, threadSummary, AbstractC165597oP.A00(i), "message_actions");
                }
                interfaceC165037nE = editMessageDecorationImplementation.A05;
                if (interfaceC165037nE != null) {
                    interfaceC165037nE.DAM(str, message.A1q);
                }
                Context context = editMessageDecorationImplementation.A00;
                String string = context.getText(z ? 2132025963 : 2132025964).toString();
                Object systemService = context.getSystemService("accessibility");
                C24750yX.A0K(systemService, C18M.A00(50));
                accessibilityManager = (AccessibilityManager) systemService;
                if (AbstractC879047q.A02(accessibilityManager, true)) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                    accessibilityEventObtain.getText().add(string);
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                }
            } else {
                if (str != null && (participantInfo = message.A0L) != null && participantInfo.A0G.f3830id != null && threadSummary != null) {
                    i = 504;
                    A0Q.A00(fbUserSession, a0q, message, threadSummary, AbstractC165597oP.A00(i), "message_actions");
                }
                interfaceC165037nE = editMessageDecorationImplementation.A05;
                if (interfaceC165037nE != null) {
                }
                Context context2 = editMessageDecorationImplementation.A00;
                String string2 = context2.getText(z ? 2132025963 : 2132025964).toString();
                Object systemService2 = context2.getSystemService("accessibility");
                C24750yX.A0K(systemService2, C18M.A00(50));
                accessibilityManager = (AccessibilityManager) systemService2;
                if (AbstractC879047q.A02(accessibilityManager, true)) {
                }
            }
        }
        return C0Es.A00;
    }

    private final void A07() {
        GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A00;
        CXI cxi = generatedThemeCreationFragment.A0K;
        String strValueOf = String.valueOf(cxi != null ? Long.valueOf(cxi.A00()) : null);
        CXI cxi2 = generatedThemeCreationFragment.A0K;
        String strValueOf2 = String.valueOf(cxi2 != null ? Long.valueOf(cxi2.A00()) : null);
        C41899JrK c41899JrK = (C41899JrK) C273418w.A0D(generatedThemeCreationFragment.A0h);
        Context context = generatedThemeCreationFragment.getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        c41899JrK.A04(context, C0RG.A0C, strValueOf, strValueOf2, false);
        LithoView lithoView = generatedThemeCreationFragment.A06;
        if (lithoView != null) {
            C26820Ck5 c26820Ck5 = new C26820Ck5(generatedThemeCreationFragment);
            CRY cry = new CRY();
            cry.A00 = c26820Ck5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = generatedThemeCreationFragment.A03;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Context contextRequireContext = generatedThemeCreationFragment.requireContext();
            PopupWindow popupWindow = new PopupWindow();
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            popupWindow.setContentView(LithoView.A03(new C9OH(fbUserSession, null, AbstractC22354AkF.A0j(AbstractC22352AkD.A0J(contextRequireContext, 66203)), null, null, AbstractC16250gj.A1H(new BS0((C9ZB) null, (Integer) 2132023180, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A4F, c45761zkA0O), (String) null, (String) null, (Function0) new C22371AkX(28, popupWindow, cry), 43), new BS0((C9ZB) null, (Integer) 2132023179, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A4E, c45761zkA0O), (String) null, (String) null, (Function0) new C22371AkX(27, popupWindow, cry), 43)), 2), AbstractC22352AkD.A0L(contextRequireContext)));
            popupWindow.setHeight(-2);
            popupWindow.setWidth(-2);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(true);
            popupWindow.getContentView().setOutlineProvider(ViewOutlineProvider.BOUNDS);
            popupWindow.showAsDropDown(lithoView, lithoView.getWidth() - ((int) TypedValue.applyDimension(1, 204.0f, C18O.A08(contextRequireContext))), (-lithoView.getHeight()) + ((int) TypedValue.applyDimension(1, 52.0f, C18O.A08(contextRequireContext))));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A08(List list) {
        BVK bvk;
        if (list != null) {
            list.size();
        }
        C22751Ar2 c22751Ar2 = (C22751Ar2) this.A00;
        AtomicReference atomicReference = c22751Ar2.A06;
        if (list == null) {
            List list2 = (List) atomicReference.get();
            BVJ bvj = new BVJ();
            bvj.A00 = list2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bvk = bvj;
        } else {
            atomicReference.set(list);
            bvk = new BVK(EnumC37081iu.A05, list);
        }
        AbstractC22360AkL.A13(c22751Ar2, c22751Ar2.A02, bvk);
    }

    @NeverInline
    private final void A09(Map map) {
        MagicWordsViewData magicWordsViewData = (MagicWordsViewData) this.A00;
        C22G c22gA0G = AbstractC22357AkI.A0G(magicWordsViewData.A0A);
        MediatorLiveData mediatorLiveData = magicWordsViewData.A05;
        C24750yX.A0F(map);
        C24750yX.A0G(map, 2);
        CSS css = new CSS();
        css.A00 = 2;
        css.A01 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22gA0G.A00(mediatorLiveData, css);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadKey threadKey;
        C273418w c273418w;
        Preference preferenceA0A;
        C27382Cty c27382Cty;
        int i;
        Preference.OnPreferenceClickListener del;
        ThreadSummary threadSummary;
        PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation;
        int i2;
        String strA15;
        C30501Oc c30501OcA0f;
        InterfaceC90574Ko c144246oV;
        switch (this.f875$t) {
            case 0:
                c30501OcA0f = AbstractC22356AkH.A0f(obj);
                c144246oV = C30511Od.A00;
                c30501OcA0f.A00(c144246oV);
                c30501OcA0f.A00(c144246oV);
                c30501OcA0f.A00(c144246oV);
                C28409DZu c28409DZu = (C28409DZu) this.A00;
                c30501OcA0f.A00(new C143946o1(c28409DZu.A0F));
                c30501OcA0f.A00(new C143996o6(c28409DZu.A03, c28409DZu.A0B));
                c30501OcA0f.A00(c144246oV);
                c30501OcA0f.A00(c144246oV);
                c30501OcA0f.A00(c144246oV);
                return C0Es.A00;
            case 1:
                c30501OcA0f = AbstractC22356AkH.A0f(obj);
                c144246oV = new C144246oV(((C28409DZu) this.A00).A0B);
                c30501OcA0f.A00(c144246oV);
                return C0Es.A00;
            case 2:
                C1OX c1ox = (C1OX) obj;
                C24750yX.A0G(c1ox, 0);
                C28409DZu c28409DZu2 = (C28409DZu) this.A00;
                c1ox.A00(new C143926nz(c28409DZu2.A01, c28409DZu2.A02, c28409DZu2.A04, c28409DZu2.A0C, c28409DZu2.A0E), new C22395Akv(c28409DZu2, 0));
                c1ox.A00(new C144206oR(), new C22395Akv(c28409DZu2, 1));
                return C0Es.A00;
            case 3:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                ThreadCustomizationPickerFragment threadCustomizationPickerFragment = (ThreadCustomizationPickerFragment) this.A00;
                threadCustomizationPickerFragment.A08 = threadSummaryDataModel.A00;
                LithoView lithoView = threadCustomizationPickerFragment.A03;
                if (lithoView != null) {
                    C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                    CJO cjo = threadCustomizationPickerFragment.A05;
                    ImmutableList immutableList = threadCustomizationPickerFragment.A0B;
                    MigColorScheme migColorScheme = threadCustomizationPickerFragment.A0A;
                    if (migColorScheme == null) {
                        AbstractC22352AkD.A15();
                        throw C0RU.createAndThrow();
                    }
                    lithoView.A10(ThreadCustomizationPickerFragment.A06(c41681s6A0O, threadCustomizationPickerFragment, cjo, migColorScheme, immutableList));
                }
                return C0Es.A00;
            case 4:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                Object obj2 = abstractC1519679d != null ? abstractC1519679d.A03 : null;
                if (!(obj2 instanceof C23534BBz)) {
                    return C17700kr.A00;
                }
                Gson gson = new Gson();
                Type type = new PRO().type;
                HT4 ht4A0J = C18N.A0J((HT4) obj2, C23533BBy.class, -814828887, 403283676);
                try {
                    Object objA07 = gson.A07(ht4A0J != null ? ht4A0J.A0t(-810642616) : null, type);
                    C24750yX.A0F(objA07);
                    return objA07;
                } catch (C79503mi e) {
                    C18960nH.A0H("GeneratedThemeFetcher", "Failed to parse null state prompt json response", e);
                    return C17700kr.A00;
                }
            case 5:
                A07();
                return C0Es.A00;
            case 6:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((C09Z) this.A00).A0z();
                return C0Es.A00;
            case 7:
                return Integer.valueOf(Math.min(AnonymousClass001.A01(obj) + 1, AnonymousClass001.A05(((C24351BeO) this.A00).A03)));
            case 8:
                User user = (User) obj;
                C24750yX.A0G(user, 0);
                OpenThreadViewBannerCtaHandlerImplementation.A00((OpenThreadViewBannerCtaHandlerImplementation) this.A00, user);
                return C0Es.A00;
            case 9:
                return A02(obj, this);
            case 10:
                ThreadSummary threadSummary2 = (ThreadSummary) obj;
                C24750yX.A0G(threadSummary2, 0);
                PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation2 = (PostCutoverThreadViewBannerCtaHandlerImplementation) this.A00;
                C139736gO c139736gO = postCutoverThreadViewBannerCtaHandlerImplementation2.A04;
                ThreadKey threadKey2 = postCutoverThreadViewBannerCtaHandlerImplementation2.A05;
                Long l = threadSummary2.A1Z;
                if (l == null || (strA15 = l.toString()) == null) {
                    strA15 = AbstractC93734aB.A15(threadKey2);
                }
                c139736gO.A0E(threadKey2, strA15);
                return C0Es.A00;
            case 11:
                return A03(obj, this);
            case 12:
                threadSummary = (ThreadSummary) obj;
                C24750yX.A0G(threadSummary, 0);
                postCutoverThreadViewBannerCtaHandlerImplementation = (PostCutoverThreadViewBannerCtaHandlerImplementation) this.A00;
                i2 = 11;
                PostCutoverThreadViewBannerCtaHandlerImplementation.A00(postCutoverThreadViewBannerCtaHandlerImplementation, threadSummary, new C22395Akv(postCutoverThreadViewBannerCtaHandlerImplementation, i2));
                return C0Es.A00;
            case 13:
                User user2 = (User) obj;
                C24750yX.A0G(user2, 0);
                PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation3 = (PostCutoverThreadViewBannerCtaHandlerImplementation) this.A00;
                C139736gO c139736gO2 = postCutoverThreadViewBannerCtaHandlerImplementation3.A04;
                ThreadKey threadKey3 = postCutoverThreadViewBannerCtaHandlerImplementation3.A05;
                String str = user2.A17;
                C24750yX.A0C(str);
                c139736gO2.A0H(threadKey3, str, true);
                C33750Fuz c33750Fuz = (C33750Fuz) AbstractC93744aC.A0c(postCutoverThreadViewBannerCtaHandlerImplementation3.A00, 1, 82913);
                C29832DzD c29832DzD = C29832DzD.A00;
                C18O.A1L(threadKey3, 0, c29832DzD);
                C33750Fuz.A00(c33750Fuz, threadKey3, user2, c29832DzD, true);
                return C0Es.A00;
            case 14:
                threadSummary = (ThreadSummary) obj;
                C24750yX.A0G(threadSummary, 0);
                postCutoverThreadViewBannerCtaHandlerImplementation = (PostCutoverThreadViewBannerCtaHandlerImplementation) this.A00;
                i2 = 13;
                PostCutoverThreadViewBannerCtaHandlerImplementation.A00(postCutoverThreadViewBannerCtaHandlerImplementation, threadSummary, new C22395Akv(postCutoverThreadViewBannerCtaHandlerImplementation, i2));
                return C0Es.A00;
            case 15:
                ((C196309Mz) this.A00).A02.ARf(ClearMessageReplySummaryEvent.A03);
                return C0Es.A00;
            case 16:
                ((C30429EMs) this.A00).A06.set(false);
                return C0Es.A00;
            case 17:
                C30429EMs c30429EMs = (C30429EMs) this.A00;
                c30429EMs.A06.set(false);
                if (obj != null) {
                    ((C22G) c30429EMs.A02.A00.get()).A00(c30429EMs, obj);
                }
                return C0Es.A00;
            case 18:
                E6U e6u = (E6U) obj;
                if (e6u instanceof BVK) {
                    BVK bvk = (BVK) e6u;
                    if (bvk.f1122$t == 1) {
                        ((LiveData) this.A00).setValue(bvk.A00);
                    }
                }
                return C0Es.A00;
            case 19:
                A08((List) obj);
                return C0Es.A00;
            case 20:
                C2C1 c2c1 = (C2C1) obj;
                if (c2c1 != null) {
                    return new C1FJ(new C177968Xu(c2c1, (ThreadSummary) this.A00));
                }
                throw AnonymousClass001.A0O();
            case 21:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                if (immutableCollection == null) {
                    throw AnonymousClass001.A0O();
                }
                C4GG it = immutableCollection.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    ((ImmutableList.Builder) this.A00).add(it.next());
                }
                ImmutableList immutableListBuild = ((ImmutableList.Builder) this.A00).build();
                C24750yX.A0C(immutableListBuild);
                return immutableListBuild;
            case 22:
                ImmutableCollection immutableCollection2 = (ImmutableCollection) obj;
                if (immutableCollection2 == null) {
                    throw AnonymousClass001.A0O();
                }
                ((C48332Ba) AbstractC29061Hl.A06(((C2BK) this.A00).A00, 65744)).A03(immutableCollection2);
                return immutableCollection2;
            case 23:
                C27859DAp.A02((C27859DAp) this.A00, AbstractC22356AkH.A0V(obj).A0w());
                return C0Es.A00;
            case 24:
                C27859DAp.A03((C27859DAp) this.A00, AbstractC22356AkH.A0V(obj).A0w());
                return C0Es.A00;
            case 25:
                threadKey = (ThreadKey) obj;
                c273418w = ((C32775FbW) this.A00).A05;
                E9N e9n = (E9N) C273418w.A0D(c273418w);
                C24750yX.A0F(threadKey);
                return e9n.AU7(threadKey);
            case 26:
                BTS bts = (BTS) obj;
                C24750yX.A0G(bts, 0);
                ThreadSummary threadSummary3 = (ThreadSummary) bts.A00;
                ImmutableCollection immutableCollection3 = (ImmutableCollection) bts.A01;
                ImmutableMap.Builder builder = new ImmutableMap.Builder();
                C4GG c4ggA0e = C18N.A0e(immutableCollection3);
                while (c4ggA0e.hasNext()) {
                    User userA0Z = C18N.A0Z(c4ggA0e);
                    builder.put(userA0Z.A0n, userA0Z);
                }
                ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builder);
                C24750yX.A0G(threadSummary3, 1);
                CSR csr = new CSR();
                csr.A00 = threadSummary3;
                csr.A01 = immutableMapA0R;
                return csr;
            case 27:
                BTS bts2 = (BTS) obj;
                C24750yX.A0G(bts2, 0);
                ThreadSummary threadSummary4 = (ThreadSummary) bts2.A00;
                CZR czr = (CZR) this.A00;
                return ((C5TE) C273418w.A0D(czr.A0C)).A01(czr.A00, czr.A06, threadSummary4.A0i, threadSummary4, null, null);
            case 28:
                ThreadKey threadKeyA0V = AbstractC22356AkH.A0V(obj);
                CZR czr2 = (CZR) this.A00;
                return ((MXE) C273418w.A0D(czr2.A0D)).A00(czr2.A06, threadKeyA0V);
            case 29:
                return A00(obj, this);
            case 30:
                A09((Map) obj);
                return C0Es.A00;
            case 31:
                return A01(obj, this);
            case 32:
                threadKey = (ThreadKey) obj;
                c273418w = ((MagicWordsViewData) this.A00).A0H;
                E9N e9n2 = (E9N) C273418w.A0D(c273418w);
                C24750yX.A0F(threadKey);
                return e9n2.AU7(threadKey);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ThreadKey threadKey4 = (ThreadKey) obj;
                MV3 mv3 = (MV3) this.A00;
                E9N e9n3 = (E9N) C273418w.A0D(mv3.A05);
                C24750yX.A0F(threadKey4);
                return e9n3.AU8(mv3.A03, threadKey4);
            case 34:
                ThreadKey threadKeyA0V2 = AbstractC22356AkH.A0V(obj);
                FbUserSession fbUserSession = ((C26196CYc) this.A00).A05;
                return ((CWE) AbstractC29061Hl.A06(fbUserSession, 82934)).A00(fbUserSession, threadKeyA0V2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ((E9N) C273418w.A0D(((C26196CYc) this.A00).A06)).AU7(AbstractC22356AkH.A0V(obj));
            case 36:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j != null) {
                    ((UnsendMessageDialogFragment) this.A00).A04 = threadSummaryA0j;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((DogfoodingAssistantBottomSheetActivity) this.A00).finish();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((C136726b0) ((OrcaEditMessageComposerTopSheetContainerImplementation) this.A00).A03).A00.A1Z().ARf(CancelMessageEditEvent.A03);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A06(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A05(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((AnonymousClass794) this.A00).A09(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A04(obj, this);
            case 44:
                Number number = (Number) obj;
                if (number != null) {
                    Fragment fragment = (Fragment) this.A00;
                    AbstractC165607oQ.A1G(fragment.requireContext(), fragment.getString(number.intValue()), 1);
                }
                return C0Es.A00;
            case 45:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Toggle IRB Banner first seen timestamp");
                C10700Qz c10700Qz = new C10700Qz();
                C27382Cty c27382Cty2 = (C27382Cty) this.A00;
                long jA02 = ((C471725o) c27382Cty2.A0L.getValue()).A02();
                c10700Qz.element = jA02;
                C03G c03gA0x = AbstractC22352AkD.A0x();
                String strA0w = jA02 < 0 ? "Timestamp is not set.\nTap to set to > 8 days ago" : AbstractC10760Rg.A0w("Current last seen timestamp is ", " which is ", " days ago.\nTap to reset", jA02, (C273418w.A00(c27382Cty2.A05) - jA02) / 86400000);
                c03gA0x.element = strA0w;
                preferenceA0A.setSummary(strA0w);
                del = new DEN(preferenceA0A, c27382Cty2, c10700Qz, c03gA0x);
                preferenceA0A.setOnPreferenceClickListener(del);
                return C0Es.A00;
            case 46:
                C24750yX.A0G(obj, 0);
                C29046Dm8.A00(obj, this.A00, AbstractC93754aD.A10(), 41);
                return C0Es.A00;
            case 47:
                preferenceA0A = (Preference) obj;
                C24750yX.A0G(preferenceA0A, 0);
                preferenceA0A.setTitle("Reset Employee 40c Timestamp");
                preferenceA0A.setSummary("Reset Employee 40c Migration Block Impression Timestamp to show softblock");
                del = new DEL((C27382Cty) this.A00, 0);
                preferenceA0A.setOnPreferenceClickListener(del);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Set Employee 40c Timestamp 24 hours");
                preferenceA0A.setSummary("Set Employee 40c Migration Block Impression Timestamp to be 24 hours later");
                c27382Cty = (C27382Cty) this.A00;
                i = 1;
                del = new DEL(c27382Cty, i);
                preferenceA0A.setOnPreferenceClickListener(del);
                return C0Es.A00;
            default:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Reset Prod 40c Nux Impressions");
                preferenceA0A.setSummary("Reset Prod 40c Migration Block Impressions count to show day1 again");
                c27382Cty = (C27382Cty) this.A00;
                i = 2;
                del = new DEL(c27382Cty, i);
                preferenceA0A.setOnPreferenceClickListener(del);
                return C0Es.A00;
        }
    }
}

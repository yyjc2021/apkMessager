package p000X;

import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.biometric.BiometricFragment;
import androidx.biometric.FingerprintDialogFragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.channellist.categoryitemsupplier.CategoryItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistitemsupplier.ChannelListItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.createorsuggestchatentrypointitemsupplier.CreateOrSuggestChatEntryPointItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityhighlights.itemsupplier.CommunityHighlightsModuleItemSupplierImpl;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausegroupchannellistitem.PauseGroupChannelListItemImplementation;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.messaging.reactions.plugins.reactions.reactionsreactorsv2datahandler.ReactionsReactorsV2DataHandlerImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.reactions.reactors.model.MessageReactor;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rz7 */
/* loaded from: classes11.dex */
public final class C56255Rz7 implements Observer {

    /* renamed from: $t */
    public final int f3273$t;
    public final Object A00;

    public C56255Rz7(M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment, int i) {
        this.f3273$t = i;
        if (18 - i != 0) {
            this.A00 = m4MessageReactionsReactorsFragment;
        } else {
            this.A00 = m4MessageReactionsReactorsFragment;
        }
    }

    public static void A00(LifecycleOwner lifecycleOwner, LiveData liveData, int i) {
        liveData.observe(lifecycleOwner, new C56255Rz7(lifecycleOwner, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:707:0x0726, code lost:
    
        if (r3 == 1) goto L711;
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x072a, code lost:
    
        if (r3 == 3) goto L711;
     */
    /* JADX WARN: Code restructure failed: missing block: B:711:0x072c, code lost:
    
        r0 = com.facebook.orca.R.drawable.fingerprint_dialog_fp_icon;
     */
    /* JADX WARN: Removed duplicated region for block: B:416:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:728:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:757:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws Throwable {
        Handler handler;
        Runnable runnable;
        M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment;
        ThreadSummary threadSummary;
        Object obj2;
        MutableLiveData mutableLiveDataA0A;
        BiometricFragment biometricFragment;
        boolean z;
        MutableLiveData mutableLiveDataA0A2;
        C35611gH c35611gH;
        String str;
        C57186SiH c57186SiH;
        String str2;
        String str3;
        ChannelListItemSupplierImplementation channelListItemSupplierImplementation;
        C57331SlV c57331SlV;
        EnumC28011By enumC28011By;
        boolean z2;
        C57335SlZ c57335SlZ;
        ReactionsSet reactionsSetBOB;
        boolean z3;
        long j;
        Capabilities capabilities;
        switch (this.f3273$t) {
            case 0:
                C57118Sel c57118Sel = (C57118Sel) obj;
                if (c57118Sel != null) {
                    BiometricFragment biometricFragment2 = (BiometricFragment) this.A00;
                    BiometricFragment.A03(biometricFragment2, c57118Sel);
                    S8P s8p = biometricFragment2.A01;
                    obj2 = null;
                    mutableLiveDataA0A = s8p.A0A;
                    if (mutableLiveDataA0A == null) {
                        mutableLiveDataA0A = AbstractC22352AkD.A0A();
                        s8p.A0A = mutableLiveDataA0A;
                    }
                    S8P.A00(mutableLiveDataA0A, obj2);
                    return;
                }
                return;
            case 1:
                C57287SkL c57287SkL = (C57287SkL) obj;
                if (c57287SkL != null) {
                    biometricFragment = (BiometricFragment) this.A00;
                    biometricFragment.A0A(c57287SkL.A00, c57287SkL.A01);
                    S8P s8p2 = biometricFragment.A01;
                    obj2 = null;
                    mutableLiveDataA0A = s8p2.A08;
                    if (mutableLiveDataA0A == null) {
                        mutableLiveDataA0A = AbstractC22352AkD.A0A();
                        s8p2.A08 = mutableLiveDataA0A;
                    }
                    S8P.A00(mutableLiveDataA0A, obj2);
                    return;
                }
                return;
            case 2:
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    biometricFragment = (BiometricFragment) this.A00;
                    if (BiometricFragment.A06(biometricFragment)) {
                        biometricFragment.A01.A01(2);
                        biometricFragment.A01.A02(charSequence);
                    }
                    S8P s8p22 = biometricFragment.A01;
                    obj2 = null;
                    mutableLiveDataA0A = s8p22.A08;
                    if (mutableLiveDataA0A == null) {
                    }
                    S8P.A00(mutableLiveDataA0A, obj2);
                    return;
                }
                return;
            case 3:
                if (AnonymousClass001.A1U(obj)) {
                    BiometricFragment biometricFragment3 = (BiometricFragment) this.A00;
                    if (BiometricFragment.A06(biometricFragment3)) {
                        String string = biometricFragment3.getString(2132022785);
                        if (string == null) {
                            string = biometricFragment3.getString(2132021501);
                        }
                        biometricFragment3.A01.A01(2);
                        biometricFragment3.A01.A02(string);
                    }
                    S8P s8p3 = biometricFragment3.A01;
                    if (s8p3.A0I) {
                        Executor executorC59795Txn = s8p3.A0H;
                        if (executorC59795Txn == null) {
                            executorC59795Txn = new ExecutorC59795Txn();
                        }
                        executorC59795Txn.execute(new RunnableC59584Tsr(biometricFragment3));
                    } else {
                        Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                    }
                    S8P s8p4 = biometricFragment3.A01;
                    z = false;
                    mutableLiveDataA0A2 = s8p4.A0D;
                    if (mutableLiveDataA0A2 == null) {
                        mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
                        s8p4.A0D = mutableLiveDataA0A2;
                    }
                    S8P.A00(mutableLiveDataA0A2, Boolean.valueOf(z));
                    return;
                }
                return;
            case 4:
                if (AnonymousClass001.A1U(obj)) {
                    BiometricFragment biometricFragment4 = (BiometricFragment) this.A00;
                    if (biometricFragment4.A0C()) {
                        BiometricFragment.A02(biometricFragment4);
                    } else {
                        S8P s8p5 = biometricFragment4.A01;
                        CharSequence string2 = s8p5.A0G;
                        if (string2 == null) {
                            C46883MUi c46883MUi = s8p5.A06;
                            if (c46883MUi != null) {
                                string2 = c46883MUi.A02;
                                if (string2 == null) {
                                    string2 = "";
                                }
                            } else {
                                string2 = biometricFragment4.getString(2132021501);
                            }
                        }
                        BiometricFragment.A04(biometricFragment4, string2, 13);
                        biometricFragment4.A07();
                        biometricFragment4.A09(2);
                    }
                    biometricFragment4.A01.A03(false);
                    return;
                }
                return;
            case 5:
                if (AnonymousClass001.A1U(obj)) {
                    BiometricFragment biometricFragment5 = (BiometricFragment) this.A00;
                    biometricFragment5.A09(1);
                    biometricFragment5.A07();
                    S8P s8p6 = biometricFragment5.A01;
                    z = false;
                    mutableLiveDataA0A2 = s8p6.A0E;
                    if (mutableLiveDataA0A2 == null) {
                        mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
                        s8p6.A0E = mutableLiveDataA0A2;
                    }
                    S8P.A00(mutableLiveDataA0A2, Boolean.valueOf(z));
                    return;
                }
                return;
            case 6:
                FingerprintDialogFragment fingerprintDialogFragment = (FingerprintDialogFragment) this.A00;
                handler = fingerprintDialogFragment.A05;
                runnable = fingerprintDialogFragment.A06;
                handler.removeCallbacks(runnable);
                int iIntValue = ((Number) obj).intValue();
                if (fingerprintDialogFragment.A02 != null) {
                    int i = fingerprintDialogFragment.A04.A01;
                    Context context = fingerprintDialogFragment.getContext();
                    if (context != null) {
                        if (i != 0) {
                            if (i == 1) {
                                if (iIntValue != 2) {
                                    break;
                                } else {
                                    int i2 = R.drawable.fingerprint_dialog_error;
                                    Drawable drawable = context.getDrawable(i2);
                                    if (drawable != null) {
                                        fingerprintDialogFragment.A02.setImageDrawable(drawable);
                                        if (i != 0 && (i != 1 ? iIntValue == 1 : iIntValue == 2) && (drawable instanceof AnimatedVectorDrawable)) {
                                            ((AnimatedVectorDrawable) drawable).start();
                                        }
                                        fingerprintDialogFragment.A04.A01 = iIntValue;
                                    }
                                }
                            } else if (i == 2) {
                            }
                        }
                        handler.postDelayed(runnable, 2000L);
                        return;
                    }
                    Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                }
                TextView textView = fingerprintDialogFragment.A03;
                if (textView != null) {
                    textView.setTextColor(iIntValue == 2 ? fingerprintDialogFragment.A00 : fingerprintDialogFragment.A01);
                }
                handler.postDelayed(runnable, 2000L);
                return;
            case 7:
                CharSequence charSequence2 = (CharSequence) obj;
                FingerprintDialogFragment fingerprintDialogFragment2 = (FingerprintDialogFragment) this.A00;
                handler = fingerprintDialogFragment2.A05;
                runnable = fingerprintDialogFragment2.A06;
                handler.removeCallbacks(runnable);
                TextView textView2 = fingerprintDialogFragment2.A03;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
                handler.postDelayed(runnable, 2000L);
                return;
            case 8:
                U9T u9t = (U9T) obj;
                C24750yX.A0G(u9t, 0);
                CategoryItemSupplierImplementation categoryItemSupplierImplementation = (CategoryItemSupplierImplementation) this.A00;
                List listAiS = u9t.AiS();
                categoryItemSupplierImplementation.A0B = listAiS;
                categoryItemSupplierImplementation.A09 = u9t.Awe();
                Iterator it = listAiS.iterator();
                while (true) {
                    str3 = null;
                    if (it.hasNext()) {
                        E6T e6t = (E6T) it.next();
                        if (e6t instanceof BVI) {
                            BVI bvi = (BVI) e6t;
                            long j2 = bvi.A00;
                            Long l = categoryItemSupplierImplementation.A07.A04;
                            if (l == null || j2 != l.longValue() || (str3 = bvi.A01) == null) {
                            }
                        }
                    }
                }
                categoryItemSupplierImplementation.A0A = str3;
                c35611gH = categoryItemSupplierImplementation.A06;
                str = "COMMUNITY_CATEGORY_MANAGEMENT";
                str2 = "onSubscribe";
                c35611gH.A00(str, str2);
                return;
            case 9:
                U9T u9t2 = (U9T) obj;
                C24750yX.A0G(u9t2, 0);
                channelListItemSupplierImplementation = (ChannelListItemSupplierImplementation) this.A00;
                channelListItemSupplierImplementation.A03 = u9t2.AiS();
                channelListItemSupplierImplementation.A02 = u9t2.Awe();
                c35611gH = channelListItemSupplierImplementation.A0C;
                str = "COMMUNITY_CHANNEL_LIST";
                str2 = "onSubscribe";
                c35611gH.A00(str, str2);
                return;
            case 10:
                channelListItemSupplierImplementation = (ChannelListItemSupplierImplementation) this.A00;
                c35611gH = channelListItemSupplierImplementation.A0C;
                str = "COMMUNITY_CHANNEL_LIST";
                str2 = "onSubscribe";
                c35611gH.A00(str, str2);
                return;
            case 11:
                C24750yX.A0G(obj, 0);
                if (S1V.A00(1, obj)) {
                    CreateOrSuggestChatEntryPointItemSupplierImplementation createOrSuggestChatEntryPointItemSupplierImplementation = (CreateOrSuggestChatEntryPointItemSupplierImplementation) this.A00;
                    createOrSuggestChatEntryPointItemSupplierImplementation.A02 = true;
                    createOrSuggestChatEntryPointItemSupplierImplementation.A08.A00("CREATE_OR_SUGGEST_CHAT_ENTRYPOINT", "Show create/suggest chat entry point");
                    LiveData liveData = createOrSuggestChatEntryPointItemSupplierImplementation.A00;
                    if (liveData != null) {
                        liveData.removeObserver(createOrSuggestChatEntryPointItemSupplierImplementation.A03);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                Community community = (Community) obj;
                C24750yX.A0G(community, 0);
                if (community.A04 > 0) {
                    c35611gH = ((CreateOrSuggestChatEntryPointItemSupplierImplementation) this.A00).A08;
                    str = "CREATE_OR_SUGGEST_CHAT_ENTRYPOINT";
                    str2 = "community observer";
                    c35611gH.A00(str, str2);
                    return;
                }
                return;
            case 13:
                Community community2 = (Community) obj;
                C24750yX.A0G(community2, 0);
                String str4 = community2.A0U;
                C24750yX.A0C(str4);
                long j3 = Long.parseLong(str4);
                String str5 = community2.A0T;
                C24750yX.A0C(str5);
                String str6 = community2.A0W;
                C24750yX.A0C(str6);
                CommunityHighlightsModuleItemSupplierImpl communityHighlightsModuleItemSupplierImpl = (CommunityHighlightsModuleItemSupplierImpl) this.A00;
                Long lValueOf = Long.valueOf(j3);
                C57186SiH c57186SiH2 = communityHighlightsModuleItemSupplierImpl.A01;
                if (c57186SiH2 != null) {
                    if (C24750yX.areEqual(lValueOf, Long.valueOf(c57186SiH2.A00))) {
                        C57186SiH c57186SiH3 = communityHighlightsModuleItemSupplierImpl.A01;
                        if (str5.equals(c57186SiH3 != null ? c57186SiH3.A05 : null) && c57186SiH3 != null && c57186SiH3.A06) {
                            return;
                        }
                    }
                }
                if (lValueOf != null) {
                    C57186SiH c57186SiH4 = communityHighlightsModuleItemSupplierImpl.A01;
                    if (c57186SiH4 != null) {
                        if (lValueOf.equals(Long.valueOf(c57186SiH4.A00))) {
                            C57186SiH c57186SiH5 = communityHighlightsModuleItemSupplierImpl.A01;
                            if (str5.equals(c57186SiH5 != null ? c57186SiH5.A05 : null)) {
                                CommunityHighlightsModuleItemSupplierImpl.A00(communityHighlightsModuleItemSupplierImpl, true);
                                c57186SiH = communityHighlightsModuleItemSupplierImpl.A01;
                                if (c57186SiH != null) {
                                }
                            }
                            if (!c57186SiH.A06) {
                            }
                        } else {
                            CommunityHighlightsModuleItemSupplierImpl.A00(communityHighlightsModuleItemSupplierImpl, false);
                            CSH csh = (CSH) C273418w.A0D(communityHighlightsModuleItemSupplierImpl.A05);
                            Context context2 = communityHighlightsModuleItemSupplierImpl.A02;
                            FbUserSession fbUserSession = csh.A00;
                            C43998Kot c43998Kot = new C43998Kot(0, j3, csh, context2);
                            C24750yX.A0G(fbUserSession, 2);
                            C57197SiU c57197SiU = new C57197SiU();
                            c57197SiU.A01 = context2;
                            c57197SiU.A03 = fbUserSession;
                            c57197SiU.A00 = j3;
                            c57197SiU.A07 = c43998Kot;
                            c57197SiU.A05 = C273518x.A00(67682);
                            c57197SiU.A04 = AbstractC29061Hl.A02(fbUserSession, 82847);
                            BR0 br0 = BR0.A02;
                            MutableLiveData mutableLiveData = new MutableLiveData(br0);
                            c57197SiU.A02 = mutableLiveData;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            BR0 br02 = (BR0) mutableLiveData.getValue();
                            if (br02 == null) {
                                br02 = br0;
                            }
                            SIU siu = new SIU(null, SIU.A04);
                            siu.A00 = j3;
                            siu.A03 = str5;
                            siu.A02 = str6;
                            siu.A01 = br02;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Observer observer = communityHighlightsModuleItemSupplierImpl.A04;
                            C24750yX.A0G(observer, 6);
                            c57186SiH = new C57186SiH();
                            c57186SiH.A00 = j3;
                            c57186SiH.A05 = str5;
                            c57186SiH.A04 = str6;
                            c57186SiH.A03 = siu;
                            c57186SiH.A02 = c57197SiU;
                            c57186SiH.A01 = observer;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            communityHighlightsModuleItemSupplierImpl.A01 = c57186SiH;
                            if (!c57186SiH.A06) {
                                c57186SiH.A06 = true;
                                c57186SiH.A02.A02.observeForever(c57186SiH.A01);
                                C57197SiU c57197SiU2 = c57186SiH.A02;
                                synchronized (c57197SiU2) {
                                    if (c57197SiU2.A06 == null) {
                                        C27756D2r c27756D2r = (C27756D2r) C273418w.A0D(c57197SiU2.A04);
                                        long j4 = c57197SiU2.A00;
                                        synchronized (c27756D2r) {
                                            C27756D2r.A00(c27756D2r, j4, (short) 4);
                                            int iA00 = AbstractC17160jp.A00();
                                            c27756D2r.A01.put(Long.valueOf(j4), Integer.valueOf(iA00));
                                            C273418w.A0C(c27756D2r.A00).markerStart(499056641, iA00);
                                        }
                                        c57197SiU2.A06 = (Future) c57197SiU2.A07.invoke(new C59931U0m(c57197SiU2, 1), new C59930U0l(c57197SiU2, 2));
                                    }
                                }
                            }
                        }
                    }
                    c35611gH.A00(str, str2);
                    return;
                }
                CommunityHighlightsModuleItemSupplierImpl.A00(communityHighlightsModuleItemSupplierImpl, false);
                c35611gH = communityHighlightsModuleItemSupplierImpl.A07;
                str = "COMMUNITY_HIGHLIGHTS_MODULE";
                str2 = "community observer";
                c35611gH.A00(str, str2);
                return;
            case 14:
                BR0 br03 = (BR0) obj;
                C24750yX.A0G(br03, 0);
                CommunityHighlightsModuleItemSupplierImpl communityHighlightsModuleItemSupplierImpl2 = (CommunityHighlightsModuleItemSupplierImpl) this.A00;
                C57186SiH c57186SiH6 = communityHighlightsModuleItemSupplierImpl2.A01;
                if (c57186SiH6 != null) {
                    long j5 = c57186SiH6.A00;
                    Long lValueOf2 = Long.valueOf(j5);
                    String str7 = c57186SiH6.A05;
                    String str8 = c57186SiH6.A04;
                    if (lValueOf2 == null || str7 == null) {
                        return;
                    }
                    SIU siu2 = new SIU(null, SIU.A04);
                    siu2.A00 = j5;
                    siu2.A03 = str7;
                    siu2.A02 = str8;
                    siu2.A01 = br03;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C57186SiH c57186SiH7 = communityHighlightsModuleItemSupplierImpl2.A01;
                    if (c57186SiH7 != null) {
                        c57186SiH7.A03 = siu2;
                    }
                    c35611gH = communityHighlightsModuleItemSupplierImpl2.A07;
                    str = "COMMUNITY_HIGHLIGHTS_MODULE";
                    str2 = "community highlights gallery observer";
                    c35611gH.A00(str, str2);
                    return;
                }
                return;
            case 15:
                Community community3 = (Community) obj;
                C24750yX.A0G(community3, 0);
                if (community3.A05() == C0RG.A01) {
                    PauseGroupChannelListItemImplementation pauseGroupChannelListItemImplementation = (PauseGroupChannelListItemImplementation) this.A00;
                    C52712Wn c52712Wn = (C52712Wn) C273418w.A0D(pauseGroupChannelListItemImplementation.A03);
                    String str9 = community3.A0U;
                    C24750yX.A0C(str9);
                    if (c52712Wn.A00(85, Long.parseLong(str9))) {
                        Long.parseLong(str9);
                        String str10 = community3.A0T;
                        C24750yX.A0C(str10);
                        SIS sis = new SIS(null, SIS.A01);
                        sis.A00 = str10;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        pauseGroupChannelListItemImplementation.A07 = AbstractC16250gj.A1E(sis);
                        c35611gH = pauseGroupChannelListItemImplementation.A05;
                        str = "COMMUNITY_CHATS_PAUSED_BANNER";
                        str2 = "community observer";
                        c35611gH.A00(str, str2);
                        return;
                    }
                }
                ((PauseGroupChannelListItemImplementation) this.A00).A07.clear();
                return;
            case 16:
            case 17:
                C24750yX.A0G(obj, 0);
                ((LiveData) this.A00).setValue(obj);
                return;
            case 18:
                m4MessageReactionsReactorsFragment = (M4MessageReactionsReactorsFragment) this.A00;
                MessageReactionsCount messageReactionsCount = (MessageReactionsCount) obj;
                if (m4MessageReactionsReactorsFragment.A0J == null) {
                    m4MessageReactionsReactorsFragment.A0J = messageReactionsCount;
                }
                if (messageReactionsCount.A00 == 0 && (threadSummary = m4MessageReactionsReactorsFragment.A0B) != null && C2TH.A07(threadSummary)) {
                    C22369AkV.A02(CO7.A0S, Long.valueOf(m4MessageReactionsReactorsFragment.A0B.A0i.A04), 141, 80, 3);
                }
                M4MessageReactionsReactorsFragment.A09(m4MessageReactionsReactorsFragment);
                C57331SlV c57331SlV2 = m4MessageReactionsReactorsFragment.A0F;
                if (c57331SlV2 != null) {
                    C58397TCz c58397TCzA00 = c57331SlV2.A00();
                    ImmutableList immutableListA01 = m4MessageReactionsReactorsFragment.A0F.A01();
                    if (c58397TCzA00 == null || immutableListA01 == null || c58397TCzA00.A02.isEmpty() || immutableListA01.isEmpty()) {
                        return;
                    }
                    c57331SlV = m4MessageReactionsReactorsFragment.A0F;
                    if (c57331SlV != null || m4MessageReactionsReactorsFragment.A0E == null || m4MessageReactionsReactorsFragment.A08 == null) {
                        return;
                    }
                    C58397TCz c58397TCzA002 = c57331SlV.A00();
                    ImmutableList immutableListA012 = m4MessageReactionsReactorsFragment.A0F.A01();
                    if (c58397TCzA002 == null || immutableListA012 == null || m4MessageReactionsReactorsFragment.A0I == null) {
                        return;
                    }
                    if (C177538Vm.A00((C177538Vm) m4MessageReactionsReactorsFragment.A0U.get(), m4MessageReactionsReactorsFragment.A0B, m4MessageReactionsReactorsFragment.A0I) && m4MessageReactionsReactorsFragment.A0J == null) {
                        return;
                    }
                    FbUserSession fbUserSession2 = m4MessageReactionsReactorsFragment.A04;
                    AnonymousClass066.A00(fbUserSession2);
                    m4MessageReactionsReactorsFragment.A0D = GFV.A00(m4MessageReactionsReactorsFragment.requireContext(), fbUserSession2, c58397TCzA002, immutableListA012, ((User) m4MessageReactionsReactorsFragment.A0T.get()).A17, m4MessageReactionsReactorsFragment.A0O);
                    LithoView lithoView = (LithoView) m4MessageReactionsReactorsFragment.A08.requireViewById(R.id._name_removed__res_0x7f0b0c9c);
                    Capabilities capabilities2 = m4MessageReactionsReactorsFragment.A0I;
                    m4MessageReactionsReactorsFragment.A08 = lithoView;
                    ViewGroup.LayoutParams layoutParams = lithoView.getLayoutParams();
                    int i3 = m4MessageReactionsReactorsFragment.A00;
                    int dimensionPixelSize = m4MessageReactionsReactorsFragment.requireContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
                    int i4 = i3 * dimensionPixelSize;
                    if (i3 <= 4) {
                        i4 = dimensionPixelSize * 4;
                    }
                    int i5 = i4 + (dimensionPixelSize * 2);
                    double d = C18O.A08(m4MessageReactionsReactorsFragment.getContext()).heightPixels * 0.85d;
                    if (i5 > d) {
                        i5 = (int) d;
                    }
                    layoutParams.height = i5;
                    FbUserSession fbUserSession3 = m4MessageReactionsReactorsFragment.A04;
                    G5K g5k = m4MessageReactionsReactorsFragment.A0D;
                    AnonymousClass066.A00(g5k);
                    C58976Tg3 c58976Tg3 = new C58976Tg3(m4MessageReactionsReactorsFragment, capabilities2);
                    MigColorScheme migColorScheme = m4MessageReactionsReactorsFragment.A0H;
                    boolean z4 = m4MessageReactionsReactorsFragment.A0N;
                    AbstractC89334Eq abstractC89334Eq = m4MessageReactionsReactorsFragment.A03;
                    int i6 = m4MessageReactionsReactorsFragment.A01;
                    ThreadThemeInfo threadThemeInfo = m4MessageReactionsReactorsFragment.A0K;
                    ThreadKey threadKey = null;
                    ImmutableList immutableList = threadThemeInfo != null ? threadThemeInfo.A0e : null;
                    ThreadSummary threadSummary2 = m4MessageReactionsReactorsFragment.A0B;
                    if (threadSummary2 != null) {
                        threadKey = threadSummary2.A0i;
                        enumC28011By = threadSummary2.A0c;
                    } else {
                        enumC28011By = null;
                    }
                    C18P.A1I(fbUserSession3, g5k);
                    C24750yX.A0G(migColorScheme, 4);
                    C31975Ewf c31975Ewf = new C31975Ewf();
                    c31975Ewf.A02 = fbUserSession3;
                    c31975Ewf.A06 = g5k;
                    c31975Ewf.A05 = c58976Tg3;
                    c31975Ewf.A07 = migColorScheme;
                    c31975Ewf.A09 = z4;
                    c31975Ewf.A01 = abstractC89334Eq;
                    c31975Ewf.A00 = i6;
                    c31975Ewf.A08 = immutableList;
                    c31975Ewf.A04 = threadKey;
                    c31975Ewf.A03 = enumC28011By;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    m4MessageReactionsReactorsFragment.A0C = c31975Ewf;
                    m4MessageReactionsReactorsFragment.A08.A11(c31975Ewf);
                    return;
                }
                return;
            case 19:
            case 20:
            default:
                SHZ shz = (SHZ) obj;
                if (shz != null) {
                    M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment2 = (M4MessageReactionsReactorsFragment) this.A00;
                    ImmutableCollection immutableCollection = (ImmutableCollection) shz.A00;
                    if (immutableCollection != null && m4MessageReactionsReactorsFragment2.A0F != null) {
                        C4GG it2 = immutableCollection.iterator();
                        while (it2.hasNext()) {
                            MessageReactor messageReactor = (MessageReactor) it2.next();
                            String str11 = messageReactor.A04;
                            String string3 = Long.toString(messageReactor.A02);
                            C18P.A1I(str11, string3);
                            C57335SlZ c57335SlZ2 = new C57335SlZ();
                            c57335SlZ2.A02 = new String();
                            c57335SlZ2.A02 = str11;
                            c57335SlZ2.A03 = string3;
                            c57335SlZ2.A01 = UserKey.A01(string3);
                            m4MessageReactionsReactorsFragment2.A0F.A02(c57335SlZ2, messageReactor.A07);
                        }
                        C58397TCz c58397TCzA003 = m4MessageReactionsReactorsFragment2.A0F.A00();
                        if (c58397TCzA003 != null) {
                            C177528Vl c177528Vl = c58397TCzA003.A00;
                            AnonymousClass066.A00(m4MessageReactionsReactorsFragment2.A09);
                            Message message = m4MessageReactionsReactorsFragment2.A09;
                            ThreadKey threadKey2 = message.A0V;
                            if (threadKey2 == null || !threadKey2.A1J() || (capabilities = message.A0i) == null || !capabilities.A00(223)) {
                                z2 = false;
                                if (c177528Vl != null && (c57335SlZ = m4MessageReactionsReactorsFragment2.A0G) != null && !m4MessageReactionsReactorsFragment2.A0M && !z2) {
                                    UserKey userKeyA00 = c57335SlZ.A00();
                                    reactionsSetBOB = c177528Vl.BOB(null);
                                    if (!reactionsSetBOB.A00()) {
                                        Iterator it3 = reactionsSetBOB.A00.iterator();
                                        while (it3.hasNext()) {
                                            String strA0h = AnonymousClass001.A0h(it3);
                                            TLQ tlq = m4MessageReactionsReactorsFragment2.A0F.A00.A00;
                                            AtomicInteger atomicIntegerA15 = C18N.A15();
                                            C1YE c1ye = tlq.A06;
                                            c1ye.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "shouldAddReactor");
                                            try {
                                                if (TLQ.A01(tlq)) {
                                                    AbstractC56224RyX.A1B(c1ye, "shouldAddReactor", atomicIntegerA15);
                                                    try {
                                                        try {
                                                            ReactionsReactorsV2DataHandlerImplementation reactionsReactorsV2DataHandlerImplementation = tlq.A0A;
                                                            C24750yX.A0G(strA0h, 1);
                                                            Collection collectionAWR = reactionsReactorsV2DataHandlerImplementation.A02.A02.AWR(strA0h);
                                                            boolean z5 = false;
                                                            if (collectionAWR != null && collectionAWR.contains(userKeyA00)) {
                                                                z5 = true;
                                                            }
                                                            z3 = !z5;
                                                            j = c1ye.A00;
                                                            if (Systrace.A0F(j)) {
                                                                C0CT.A00(j, 820237276);
                                                            }
                                                            if (!z3) {
                                                                m4MessageReactionsReactorsFragment2.A0F.A02(m4MessageReactionsReactorsFragment2.A0G, strA0h);
                                                            }
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } catch (Throwable th) {
                                                        C18P.A18(c1ye);
                                                        throw th;
                                                    }
                                                } else if (TLQ.A00(tlq)) {
                                                    AbstractC56224RyX.A0z(c1ye, "shouldAddReactor", atomicIntegerA15);
                                                    z3 = false;
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, 820237276);
                                                    }
                                                    if (!z3) {
                                                    }
                                                }
                                            } finally {
                                                c1ye.A00();
                                            }
                                        }
                                    }
                                }
                            } else {
                                C53222Yx c53222Yx = (C53222Yx) m4MessageReactionsReactorsFragment2.A0S.get();
                                AnonymousClass066.A00(m4MessageReactionsReactorsFragment2.A04);
                                z2 = true;
                                if (!C18N.A1V(C1DO.A09, C53222Yx.A00(c53222Yx), 36318990785657663L)) {
                                }
                                if (c177528Vl != null) {
                                    UserKey userKeyA002 = c57335SlZ.A00();
                                    reactionsSetBOB = c177528Vl.BOB(null);
                                    if (!reactionsSetBOB.A00()) {
                                    }
                                }
                            }
                            c57331SlV = m4MessageReactionsReactorsFragment.A0F;
                            if (c57331SlV != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                }
                m4MessageReactionsReactorsFragment = (M4MessageReactionsReactorsFragment) this.A00;
                M4MessageReactionsReactorsFragment.A09(m4MessageReactionsReactorsFragment);
                c57331SlV = m4MessageReactionsReactorsFragment.A0F;
                if (c57331SlV != null) {
                }
                break;
            case 21:
                ThreadSummary threadSummary3 = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary3 != null) {
                    M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment3 = (M4MessageReactionsReactorsFragment) this.A00;
                    Message message2 = m4MessageReactionsReactorsFragment3.A09;
                    AnonymousClass066.A00(message2);
                    if (ThreadKey.A0i(message2.A0V)) {
                        m4MessageReactionsReactorsFragment3.A0A = threadSummary3.BIp();
                        Capabilities capabilities3 = threadSummary3.A13;
                        if (capabilities3 != null) {
                            m4MessageReactionsReactorsFragment3.A0I = capabilities3;
                        }
                    }
                }
                m4MessageReactionsReactorsFragment = (M4MessageReactionsReactorsFragment) this.A00;
                if (m4MessageReactionsReactorsFragment.A0F == null && m4MessageReactionsReactorsFragment.A0I != null) {
                    Context context3 = m4MessageReactionsReactorsFragment.getContext();
                    FbUserSession fbUserSession4 = m4MessageReactionsReactorsFragment.A04;
                    Message message3 = m4MessageReactionsReactorsFragment.A09;
                    AnonymousClass066.A00(message3);
                    TA7 ta7 = (TA7) C1Y5.A00("com_facebook_messaging_reactions_plugins_interfaces_datahandlers_ReactionsReactorsDataHandlerInterfaceSpec", "All", new Object[]{context3, fbUserSession4, message3.A0V, m4MessageReactionsReactorsFragment.A0B, m4MessageReactionsReactorsFragment.A0I, new C58397TCz(), m4MessageReactionsReactorsFragment.A0A, new ArrayListMultimap(), ((User) m4MessageReactionsReactorsFragment.A0T.get()).A17, Boolean.valueOf(m4MessageReactionsReactorsFragment.A0P), m4MessageReactionsReactorsFragment.A0V});
                    C57331SlV c57331SlV3 = new C57331SlV();
                    c57331SlV3.A00 = ta7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    m4MessageReactionsReactorsFragment.A0F = c57331SlV3;
                }
                M4MessageReactionsReactorsFragment.A09(m4MessageReactionsReactorsFragment);
                c57331SlV = m4MessageReactionsReactorsFragment.A0F;
                if (c57331SlV != null) {
                }
                break;
        }
    }

    public C56255Rz7(Object obj, int i) {
        this.f3273$t = i;
        this.A00 = obj;
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.util.Pair;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.capability.plugins.accountcapability.msysaccountcapabilitiesstore.MsysAccountCapabilitiesStoreImplementation;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.bumpmenuitem.BumpMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsbumprow.ThreadSettingsBumpRow;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsunbumprow.ThreadSettingsUnbumpRow;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.unbumpmenuitem.UnbumpMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.folderitem.MarketplaceFolderItem;
import com.facebook.messaging.marketplace.plugins.threadsettings.secondarydata.ThreadSettingsMarketplaceSecondaryDataLoader;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.archive.MontageArchiveFragment;
import com.facebook.messaging.msplit.plugins.conversationstarters.itemsupplier.MSplitConversationStartersItemSupplierImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.pageadminnotifications.MsysPageAdminNotificationHandlerPluginImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.morefoldersection.MoreDrawerFolderImplementation;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.plugins.defaults.weburl.AdminMessageWebUrlHandler;
import com.facebook.messaging.tray.plugins.loader.memories.TrayMemoriesLoaderImpl;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.BlockUserBottomSheetFragment;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.push.constants.PushProperty;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ECr implements MailboxCallback {

    /* renamed from: $t */
    public final int f1609$t;
    public final Object A00;

    public ECr(GTG gtg, int i) {
        this.f1609$t = i;
        switch (i) {
            case 58:
            case 59:
                this.A00 = gtg;
                break;
            default:
                this.A00 = gtg;
                break;
        }
    }

    public static ECr A00(Object obj, int i) {
        return new ECr(obj, i);
    }

    public static void A01(MailboxObservable mailboxObservable, Object obj, int i) {
        mailboxObservable.addResultCallback(new ECr(obj, i));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:2247:0x000f, code lost:
    
        if (r2 != null) goto L2248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2249:0x0015, code lost:
    
        if (r0 == null) goto L2289;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2383:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:2386:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:2429:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:2458:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:2466:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:2474:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:2477:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:2479:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:2482:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:2485:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:2488:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:2489:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:2611:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:2613:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:2664:0x0940 A[PHI: r3
      0x0940: PHI (r3v149 com.facebook.msys.mca.MailboxObservableImpl) = 
      (r3v97 com.facebook.msys.mca.MailboxObservableImpl)
      (r3v99 com.facebook.msys.mca.MailboxObservableImpl)
      (r3v101 com.facebook.msys.mca.MailboxObservableImpl)
      (r3v151 com.facebook.msys.mca.MailboxObservableImpl)
     binds: [B:2662:0x0938, B:2659:0x0926, B:2656:0x0914, B:2357:0x02bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2913:0x0fa1  */
    /* JADX WARN: Removed duplicated region for block: B:2913:0x0fa1 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:2914:0x0fa4  */
    /* JADX WARN: Removed duplicated region for block: B:2997:0x1203  */
    /* JADX WARN: Removed duplicated region for block: B:3043:0x1329  */
    /* JADX WARN: Removed duplicated region for block: B:3094:0x141c  */
    /* JADX WARN: Removed duplicated region for block: B:3097:0x1423  */
    /* JADX WARN: Removed duplicated region for block: B:3335:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v33, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.lang.Object] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Function1 function1;
        Object string;
        ECS ecs;
        ArrayList<C1B0> arrayListA1R;
        String strValueOf;
        Boolean nullableBoolean;
        ECS ecs2;
        Object objA0z;
        C03G c03g;
        Number number;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        MailboxCallback mailboxCallbackA00;
        C36471hp c36471hp;
        ECS ecs3;
        Integer num;
        boolean z2;
        Uri uriA04;
        Executor executorA0E;
        Runnable ha9;
        ECS ecs4;
        Object obj2;
        Integer numValueOf;
        int iIntValue;
        final String string2;
        int i;
        final String string3;
        final String str;
        ECS ecs5;
        String str2;
        int i2;
        String str3;
        C93804aI c93804aI;
        String str4;
        MailboxObservableImpl mailboxObservableImpl;
        Object f8p;
        int i3;
        Context context;
        int i4;
        String strA0t;
        int i5;
        int i6;
        int i7;
        int i8;
        FbUserSession fbUserSession;
        int i9;
        int i10;
        MailboxNullable mailboxNullable;
        ECS ecs6;
        Object objValueOf;
        ECS ecs7;
        AbstractC62992t9 abstractC62992t9;
        Boolean boolA0g;
        String str5;
        Long l;
        ArrayList arrayListA0t;
        List list;
        List list2;
        boolean z3;
        MailboxNullable mailboxNullable2;
        Object string4;
        InterfaceC09350Kg interfaceC09350Kg;
        Number number2;
        C30217EDn c30217EDn;
        MailboxNullable mailboxNullable3;
        G5O g5o;
        Object objA0t;
        Number number3;
        AbstractC62992t9 abstractC62992t92;
        Number number4;
        ImmutableList.Builder builder;
        String strA0s;
        String strA0p;
        Boolean nullableBoolean2;
        Long nullableLong;
        Object objBuild;
        Long nullableLong2;
        Boolean nullableBoolean3;
        long jA07;
        MailboxNullable mailboxNullable4;
        switch (this.f1609$t) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C35650Gwz) this.A00).A02;
                f8p = null;
                if (cQLResultSet != null) {
                    f8p = new F8P(cQLResultSet);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(f8p));
                return;
            case 1:
                CQLResultSet cQLResultSet2 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C35650Gwz) this.A00).A02;
                f8p = null;
                if (cQLResultSet2 != null) {
                    f8p = new F9S(cQLResultSet2);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(f8p));
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            default:
                mailboxNullable4 = (MailboxNullable) obj;
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                break;
            case 6:
                C34036G1e c34036G1e = (C34036G1e) obj;
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                if (c34036G1e != null) {
                    number4 = c34036G1e.A01;
                    break;
                }
                objBuild = null;
                abstractC62992t92.set(objBuild);
                return;
            case 7:
                CQLResultSet cQLResultSet3 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C35646Gwv) this.A00).A03;
                f8p = cQLResultSet3 != null ? new C32264F8p(cQLResultSet3) : null;
                mailboxObservableImpl.setResult(new MailboxNullable(f8p));
                return;
            case 8:
                CQLResultSet cQLResultSet4 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((EG6) this.A00).A02;
                if (cQLResultSet4 != null) {
                    f8p = new C120095lN(cQLResultSet4);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(f8p));
                return;
            case 9:
                CQLResultSet cQLResultSet5 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((EDN) this.A00).A01;
                if (cQLResultSet5 != null) {
                    f8p = new F8I(cQLResultSet5);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(f8p));
                return;
            case 10:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    abstractC62992t92 = (AbstractC62992t9) this.A00;
                    builder = ImmutableList.builder();
                    int iA04 = C18N.A04(ecsA0e);
                    for (int i11 = 0; i11 < iA04; i11++) {
                        String strA0o = AbstractC22357AkI.A0o(ecsA0e, i11);
                        if (strA0o != null && (strA0s = AbstractC22357AkI.A0s(ecsA0e, i11)) != null && (strA0p = AbstractC22357AkI.A0p(ecsA0e, i11)) != null && (nullableBoolean2 = ecsA0e.mResultSet.getNullableBoolean(i11, 12)) != null) {
                            boolean zBooleanValue = nullableBoolean2.booleanValue();
                            String strA0t2 = AbstractC22357AkI.A0t(ecsA0e, i11);
                            if (strA0t2 != null && (nullableLong = ecsA0e.mResultSet.getNullableLong(i11, 15)) != null) {
                                long jLongValue = nullableLong.longValue();
                                Integer nullableInteger = ecsA0e.mResultSet.getNullableInteger(i11, 18);
                                if (nullableInteger != null) {
                                    int iIntValue2 = nullableInteger.intValue();
                                    Boolean nullableBoolean4 = ecsA0e.mResultSet.getNullableBoolean(i11, 13);
                                    if (nullableBoolean4 != null) {
                                        boolean zBooleanValue2 = nullableBoolean4.booleanValue();
                                        long jA01 = ECS.A01(ecsA0e, i11);
                                        long jA09 = AbstractC93754aD.A09(ecsA0e.mResultSet.getNullableLong(i11, 8));
                                        long jA092 = AbstractC93754aD.A09(ecsA0e.mResultSet.getNullableLong(i11, 4));
                                        long jA093 = AbstractC93754aD.A09(ecsA0e.mResultSet.getNullableLong(i11, 1));
                                        Long nullableLong3 = ecsA0e.mResultSet.getNullableLong(i11, 9);
                                        long jLongValue2 = nullableLong3 != null ? nullableLong3.longValue() : -1L;
                                        C31737Erc c31737Erc = new C31737Erc();
                                        c31737Erc.A0C = zBooleanValue;
                                        c31737Erc.A0B = zBooleanValue2;
                                        c31737Erc.A05 = jA01;
                                        c31737Erc.A09 = strA0o;
                                        c31737Erc.A04 = jA09;
                                        c31737Erc.A06 = jA092;
                                        c31737Erc.A08 = strA0t2;
                                        c31737Erc.A0A = strA0s;
                                        c31737Erc.A03 = jA093;
                                        c31737Erc.A02 = jLongValue;
                                        c31737Erc.A07 = strA0p;
                                        c31737Erc.A01 = jLongValue2;
                                        c31737Erc.A00 = iIntValue2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        builder.add((Object) c31737Erc);
                                    }
                                }
                            }
                        }
                    }
                    objBuild = builder.build();
                    abstractC62992t92.set(objBuild);
                    return;
                }
                return;
            case 11:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null) {
                    abstractC62992t92 = (AbstractC62992t9) this.A00;
                    builder = ImmutableList.builder();
                    int iA042 = C18N.A04(ecsA0e2);
                    for (int i12 = 0; i12 < iA042; i12++) {
                        String strA0u = AbstractC22357AkI.A0u(ecsA0e2, i12);
                        if (strA0u != null && (nullableLong2 = ecsA0e2.mResultSet.getNullableLong(i12, 1)) != null) {
                            long jLongValue3 = nullableLong2.longValue();
                            String strA0o2 = AbstractC22357AkI.A0o(ecsA0e2, i12);
                            if (strA0o2 != null) {
                                long jA012 = ECS.A01(ecsA0e2, i12);
                                String strA0q = AbstractC22357AkI.A0q(ecsA0e2, i12);
                                if (strA0q != null && (nullableBoolean3 = ecsA0e2.mResultSet.getNullableBoolean(i12, 7)) != null) {
                                    boolean zBooleanValue3 = nullableBoolean3.booleanValue();
                                    long jA094 = AbstractC93754aD.A09(ecsA0e2.mResultSet.getNullableLong(i12, 3));
                                    C31734ErZ c31734ErZ = new C31734ErZ();
                                    c31734ErZ.A03 = strA0u;
                                    c31734ErZ.A00 = jLongValue3;
                                    c31734ErZ.A02 = jA094;
                                    c31734ErZ.A04 = strA0o2;
                                    c31734ErZ.A01 = jA012;
                                    c31734ErZ.A05 = strA0q;
                                    c31734ErZ.A06 = zBooleanValue3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) c31734ErZ);
                                }
                            }
                        }
                    }
                    objBuild = builder.build();
                    abstractC62992t92.set(objBuild);
                    return;
                }
                return;
            case 12:
                Object obj3 = ((MailboxNullable) obj).value;
                if (obj3 != null) {
                    function1 = (Function1) this.A00;
                    string = obj3.toString();
                    function1.invoke(string);
                    return;
                }
                return;
            case 13:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                if (mailboxNullable5 == null || (ecs = (ECS) mailboxNullable5.value) == null) {
                    return;
                }
                MsysAccountCapabilitiesStoreImplementation msysAccountCapabilitiesStoreImplementation = (MsysAccountCapabilitiesStoreImplementation) this.A00;
                if (C18N.A04(ecs) > 0) {
                    long j = ecs.mResultSet.getLong(0, 0);
                    C34401dt c34401dt = msysAccountCapabilitiesStoreImplementation.A02;
                    if (c34401dt != null) {
                        Capabilities capabilitiesA03 = Capabilities.A01.A03(new long[]{j});
                        C24750yX.A0G(capabilitiesA03, 0);
                        C34351do c34351doA00 = C34331dm.A00(c34401dt.A00);
                        if (c34351doA00 != null) {
                            c34351doA00.A02 = C34331dm.A01(capabilitiesA03);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) <= 0) {
                    abstractC62992t92 = (AbstractC62992t9) this.A00;
                    jA07 = 0;
                } else {
                    abstractC62992t92 = (AbstractC62992t9) this.A00;
                    jA07 = ecsA0n.mResultSet.getLong(0, 3);
                }
                objBuild = Long.valueOf(jA07);
                abstractC62992t92.set(objBuild);
                return;
            case 15:
                ECS ecsA0e3 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e3 == null || C18N.A04(ecsA0e3) <= 0) {
                    return;
                }
                int iA03 = C18P.A03(ecsA0e3.mResultSet.getNullableInteger(0, 10));
                long j2 = ecsA0e3.mResultSet.getLong(0, 13);
                ((Function1) this.A00).invoke(new BTF(iA03, 5, new C31747Erm(j2 > 0 ? ECI.A14(j2) : null, j2 != 0)));
                return;
            case 16:
                GKZ gkz = (GKZ) this.A00;
                executorA0E = C273418w.A0E(gkz.A06);
                ha9 = new RunnableC36025HBt(gkz, (MailboxNullable) obj);
                executorA0E.execute(ha9);
                return;
            case 17:
                GKZ gkz2 = (GKZ) this.A00;
                executorA0E = C273418w.A0E(gkz2.A06);
                ha9 = new RunnableC36026HBu(gkz2, (MailboxNullable) obj);
                executorA0E.execute(ha9);
                return;
            case 18:
                ((Function1) this.A00).invoke(new BTN(20, (Object) null, AnonymousClass001.A1U(obj)));
                return;
            case 19:
                MailboxNullable mailboxNullable6 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable6, 0);
                ECS ecs8 = (ECS) mailboxNullable6.value;
                if (ecs8 == null || C18N.A04(ecs8) <= 0) {
                    return;
                }
                C2X2 c2x2 = (C2X2) this.A00;
                ecs8.mResultSet.getCount();
                C066307b c066307bA14 = AbstractC22359AkK.A14(ecs8);
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                Iterator it = c066307bA14.iterator();
                while (it.hasNext()) {
                    long jA072 = AbstractC22353AkE.A07(ecs8, ((AbstractC09700Me) it).A00(), 0);
                    if (jA072 != 0 && (strValueOf = String.valueOf(jA072)) != null) {
                        linkedHashSetA1B.add(strValueOf);
                    }
                }
                Iterable iterable = (Iterable) c2x2.A0A.getAndSet(linkedHashSetA1B);
                if (linkedHashSetA1B.equals(iterable)) {
                    return;
                }
                C24750yX.A0F(iterable);
                Set setA02 = AbstractC061104s.A02(iterable, linkedHashSetA1B);
                if (setA02.isEmpty()) {
                    return;
                }
                setA02.size();
                C94674c1 c94674c1 = (C94674c1) C273418w.A0D(c2x2.A05);
                synchronized (c94674c1) {
                    arrayListA1R = AnonymousClass177.A1R(setA02);
                    Iterator it2 = setA02.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R.add(c94674c1.A00(AnonymousClass001.A0h(it2)));
                    }
                }
                for (C1B0 c1b0 : arrayListA1R) {
                    if (c1b0.Axm().getLastNormalUpdateTimestamp() <= 0) {
                        c1b0.Axm().updateConfigs(new C94744c8());
                    }
                }
                return;
            case 20:
                boolean zA1U = AnonymousClass001.A1U(obj);
                i3 = 0;
                BumpMenuItemImplementation bumpMenuItemImplementation = (BumpMenuItemImplementation) this.A00;
                context = bumpMenuItemImplementation.A00;
                FbUserSession fbUserSession2 = bumpMenuItemImplementation.A01;
                C24750yX.A0I(fbUserSession2, context);
                boolean zA1U2 = ECG.A1U(fbUserSession2);
                if (zA1U) {
                    if (zA1U2) {
                        i4 = 2132019525;
                        if (ECG.A1V(fbUserSession2)) {
                            i4 = 2132019527;
                        }
                    } else {
                        i4 = 2132019518;
                    }
                    strA0t = C18N.A0t(context, i4);
                } else {
                    if (zA1U2) {
                        i5 = 2132019524;
                        if (ECG.A1V(fbUserSession2)) {
                            i5 = 2132019526;
                        }
                    } else {
                        i5 = 2132019517;
                    }
                    strA0t = C18N.A0t(context, i5);
                }
                AbstractC165607oQ.A1G(context, strA0t, i3);
                return;
            case 21:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                i3 = 0;
                ThreadSettingsBumpRow threadSettingsBumpRow = (ThreadSettingsBumpRow) this.A00;
                context = threadSettingsBumpRow.A00;
                FbUserSession fbUserSession3 = threadSettingsBumpRow.A01;
                C24750yX.A0I(fbUserSession3, context);
                boolean zA1U4 = ECG.A1U(fbUserSession3);
                if (zA1U3) {
                    if (zA1U4) {
                        i6 = 2132019525;
                        if (ECG.A1V(fbUserSession3)) {
                            i6 = 2132019527;
                        }
                    } else {
                        i6 = 2132019518;
                    }
                    strA0t = C18N.A0t(context, i6);
                } else {
                    if (zA1U4) {
                        i7 = 2132019524;
                        if (ECG.A1V(fbUserSession3)) {
                            i7 = 2132019526;
                        }
                    } else {
                        i7 = 2132019517;
                    }
                    strA0t = C18N.A0t(context, i7);
                }
                AbstractC165607oQ.A1G(context, strA0t, i3);
                return;
            case 22:
                boolean zA1U5 = AnonymousClass001.A1U(obj);
                i3 = 0;
                ThreadSettingsUnbumpRow threadSettingsUnbumpRow = (ThreadSettingsUnbumpRow) this.A00;
                context = threadSettingsUnbumpRow.A00;
                if (!zA1U5) {
                    fbUserSession = threadSettingsUnbumpRow.A01;
                    C18O.A1K(fbUserSession, i3, context);
                    if (ECG.A1U(fbUserSession)) {
                        i9 = 2132019521;
                    } else {
                        GPP.A00().A05(fbUserSession);
                        i9 = 2132019519;
                    }
                    strA0t = C18N.A0t(context, i9);
                    AbstractC165607oQ.A1G(context, strA0t, i3);
                    return;
                }
                FbUserSession fbUserSession4 = threadSettingsUnbumpRow.A01;
                C24750yX.A0I(fbUserSession4, context);
                if (ECG.A1U(fbUserSession4)) {
                    i8 = 2132019520;
                    if (ECG.A1V(fbUserSession4)) {
                        i8 = 2132019523;
                    }
                } else {
                    i8 = 2132019522;
                }
                strA0t = C18N.A0t(context, i8);
                AbstractC165607oQ.A1G(context, strA0t, i3);
                return;
            case 23:
                boolean zA1U6 = AnonymousClass001.A1U(obj);
                i3 = 0;
                UnbumpMenuItemImplementation unbumpMenuItemImplementation = (UnbumpMenuItemImplementation) this.A00;
                context = unbumpMenuItemImplementation.A00;
                if (!zA1U6) {
                    fbUserSession = unbumpMenuItemImplementation.A01;
                    C18O.A1K(fbUserSession, i3, context);
                    if (ECG.A1U(fbUserSession)) {
                    }
                    strA0t = C18N.A0t(context, i9);
                    AbstractC165607oQ.A1G(context, strA0t, i3);
                    return;
                }
                FbUserSession fbUserSession5 = unbumpMenuItemImplementation.A01;
                C24750yX.A0I(fbUserSession5, context);
                if (ECG.A1U(fbUserSession5)) {
                    i10 = 2132019520;
                    if (ECG.A1V(fbUserSession5)) {
                        i10 = 2132019523;
                    }
                } else {
                    i10 = 2132019522;
                }
                strA0t = C18N.A0t(context, i10);
                AbstractC165607oQ.A1G(context, strA0t, i3);
                return;
            case 24:
                MailboxNullable mailboxNullable7 = (MailboxNullable) obj;
                ECS ecs9 = mailboxNullable7 != null ? (ECS) mailboxNullable7.value : null;
                SuggestedCommunityChatItemSupplierImplementation suggestedCommunityChatItemSupplierImplementation = (SuggestedCommunityChatItemSupplierImplementation) this.A00;
                boolean zBooleanValue4 = false;
                if (ecs9 != null && (nullableBoolean = ecs9.mResultSet.getNullableBoolean(0, 0)) != null) {
                    zBooleanValue4 = nullableBoolean.booleanValue();
                }
                suggestedCommunityChatItemSupplierImplementation.A03 = zBooleanValue4;
                if (zBooleanValue4) {
                    return;
                }
                C0M4 c0m4 = suggestedCommunityChatItemSupplierImplementation.A09.A00;
                AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) c0m4.get();
                String strA00 = C18M.A00(346);
                abstractC63092tJ.A08();
                ((AbstractC63092tJ) c0m4.get()).A0V(strA00, "Cannot display Chats You Should Join");
                return;
            case 25:
                Number number5 = (Number) AbstractC22359AkK.A0z(obj);
                if (number5 != null) {
                    ((C37781kC) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 65700)).A04(Gy9.A00, number5.longValue());
                    return;
                }
                return;
            case 26:
                MailboxNullable mailboxNullable8 = (MailboxNullable) obj;
                if (mailboxNullable8 == null || (ecs2 = (ECS) mailboxNullable8.value) == null) {
                    return;
                }
                C30458EOg c30458EOg = (C30458EOg) this.A00;
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C066307b c066307bA142 = AbstractC22359AkK.A14(ecs2);
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(c066307bA142);
                Iterator it3 = c066307bA142.iterator();
                while (it3.hasNext()) {
                    int iA00 = ((AbstractC09700Me) it3).A00();
                    Long lA0o = ECG.A0o(ecs2.mResultSet, iA00, 0);
                    Long lValueOf = Long.valueOf(AbstractC22358AkJ.A0A(ecs2, iA00));
                    long jA02 = ECS.A02(ecs2, iA00);
                    Integer num2 = C0RG.A00(3)[ecs2.mResultSet.getInteger(iA00, 3)];
                    String strA0q2 = AbstractC22357AkI.A0q(ecs2, iA00);
                    C24750yX.A0C(strA0q2);
                    String strA0r = AbstractC22357AkI.A0r(ecs2, iA00);
                    C24750yX.A0C(strA0r);
                    String strA0s2 = AbstractC22357AkI.A0s(ecs2, iA00);
                    String strA0t3 = AbstractC22357AkI.A0t(ecs2, iA00);
                    C24750yX.A0C(strA0t3);
                    String strA0u2 = AbstractC22357AkI.A0u(ecs2, iA00);
                    String strA0v = AbstractC22357AkI.A0v(ecs2, iA00);
                    C31739Ere c31739Ere = new C31739Ere();
                    c31739Ere.A02 = lA0o;
                    c31739Ere.A03 = lValueOf;
                    c31739Ere.A00 = jA02;
                    c31739Ere.A01 = num2;
                    c31739Ere.A09 = strA0q2;
                    c31739Ere.A08 = strA0r;
                    c31739Ere.A07 = strA0s2;
                    c31739Ere.A05 = strA0t3;
                    c31739Ere.A04 = strA0u2;
                    c31739Ere.A06 = strA0v;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder2.add((Object) c31739Ere);
                    c30458EOg.A08 = true;
                    arrayListA1R2.add(C0Es.A00);
                }
                AbstractC22357AkI.A0G(c30458EOg.A04).A00(c30458EOg, builder2.build());
                return;
            case 27:
                ECS ecsA0e4 = AbstractC22352AkD.A0e(obj);
                LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
                if (ecsA0e4 != null) {
                    int iA043 = C18N.A04(ecsA0e4);
                    for (int i13 = 0; i13 < iA043; i13++) {
                        linkedHashSetA1B2.add(String.valueOf(AbstractC22358AkJ.A0A(ecsA0e4, i13)));
                    }
                }
                ((GRi) this.A00).A0c = linkedHashSetA1B2;
                return;
            case 28:
                mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                c03g = (C03G) this.A00;
                objA0z = mailboxNullable.value;
                Number number6 = (Number) objA0z;
                c03g.element = number6 != null ? AbstractC93744aC.A0Y(number6) : null;
                return;
            case 29:
                mailboxNullable = (MailboxNullable) obj;
                c03g = (C03G) this.A00;
                objA0z = mailboxNullable.value;
                Number number62 = (Number) objA0z;
                c03g.element = number62 != null ? AbstractC93744aC.A0Y(number62) : null;
                return;
            case 30:
                objA0z = AbstractC22359AkK.A0z(obj);
                if (objA0z != null) {
                    c03g = (C03G) this.A00;
                    Number number622 = (Number) objA0z;
                    c03g.element = number622 != null ? AbstractC93744aC.A0Y(number622) : null;
                    return;
                }
                return;
            case 31:
                ((LiveData) this.A00).postValue(((C5RU) obj).A00 == 0 ? EnumC32447FKp.A05 : EnumC32447FKp.A03);
                return;
            case 32:
                EWI ewi = (EWI) this.A00;
                C140426hd c140426hd = (C140426hd) ((MailboxNullable) obj).value;
                ewi.A0F = c140426hd;
                if (c140426hd != null && ewi.getContext() != null) {
                    FbUserSession fbUserSession6 = ewi.A01;
                    Preconditions.checkNotNull(fbUserSession6);
                    C475527g c475527g = (C475527g) C1C7.A04(fbUserSession6, 16751);
                    for (int i14 = 0; i14 < C18N.A04(ewi.A0F); i14++) {
                        if (AbstractC22357AkI.A0p(ewi.A0F, i14) == null) {
                            c475527g.A09(Long.valueOf(AbstractC22358AkJ.A0A(ewi.A0F, i14)), AbstractC22357AkI.A0s(ewi.A0F, i14));
                        }
                    }
                }
                if (ewi.A0J) {
                    EWI.A06(ewi);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MailboxNullable mailboxNullable9 = (MailboxNullable) obj;
                if (mailboxNullable9 == null || (number = (Number) mailboxNullable9.value) == null || number.longValue() <= 0) {
                    ((C32827Fcu) this.A00).A07.A04("report_failed", null);
                    return;
                }
                return;
            case 34:
                Map map = ((C32641FTa) obj).A00;
                if (map != null) {
                    L7B l7b = C46265LvH.A00;
                    String str6 = (String) AbstractC22356AkH.A0n(l7b, map, 22);
                    String str7 = (String) AbstractC22356AkH.A0n(l7b, map, 26);
                    Object objA0n = AbstractC22356AkH.A0n(l7b, map, 24);
                    if (objA0n == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iA01 = AnonymousClass001.A01(objA0n);
                    HMs hMs = (HMs) this.A00;
                    if (str6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (str7 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    hMs.CTl(str6, str7, (HashMap) AbstractC22356AkH.A0n(l7b, map, 27), (HashMap) AbstractC22356AkH.A0n(l7b, map, 25), iA01);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
                Boolean bool = (Boolean) obj;
                if (bool == null || !bool.booleanValue()) {
                    ((HP6) this.A00).C4R();
                    return;
                } else {
                    ((HP6) this.A00).onSuccess();
                    return;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                MailboxNullable mailboxNullable10 = (MailboxNullable) obj;
                if (mailboxNullable10 == null || (ecs6 = (ECS) mailboxNullable10.value) == null || (objValueOf = Long.valueOf(ecs6.mResultSet.getLong(0, 0))) == null) {
                    ((AbstractC62992t9) this.A00).setException(new Error("Failed to load server thread key"));
                    return;
                }
                ECF.A1Z(this.A00, objValueOf);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                MailboxNullable mailboxNullable11 = (MailboxNullable) obj;
                if (mailboxNullable11 == null || (objValueOf = mailboxNullable11.value) == null) {
                    ((AbstractC62992t9) this.A00).setException(new Error("Failed to encrypt location"));
                    return;
                }
                ECF.A1Z(this.A00, objValueOf);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                MailboxNullable mailboxNullable12 = (MailboxNullable) obj;
                if (mailboxNullable12 == null || (ecs7 = (ECS) mailboxNullable12.value) == null || (objValueOf = Long.valueOf(ecs7.mResultSet.getLong(0, 0))) == null) {
                    ((AbstractC62992t9) this.A00).setException(new Error("Failed to load server thread key"));
                    return;
                }
                ECF.A1Z(this.A00, objValueOf);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ECS ecsA0e5 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e5 != null) {
                    boolean z4 = ecsA0e5.mResultSet.getBoolean(0, 0);
                    MarketplaceFolderItem marketplaceFolderItem = (MarketplaceFolderItem) this.A00;
                    if (marketplaceFolderItem.A02.getAndSet(z4) != z4) {
                        marketplaceFolderItem.A05.Blu();
                        return;
                    }
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                MailboxObservableImpl mailboxObservableImpl2 = (MailboxObservableImpl) obj;
                mailboxObservableImpl2.addResultCallback(EDK.A01(mailboxObservableImpl2, this.A00, 27));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (AnonymousClass001.A1U(obj)) {
                    ThreadSettingsMarketplaceSecondaryDataLoader threadSettingsMarketplaceSecondaryDataLoader = (ThreadSettingsMarketplaceSecondaryDataLoader) this.A00;
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(threadSettingsMarketplaceSecondaryDataLoader.A01);
                    long j3 = threadSettingsMarketplaceSecondaryDataLoader.A02.A04;
                    GyA gyA = GyA.A00;
                    z = false;
                    interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, gyA);
                    mailboxCallbackA00 = C35681Gye.A00(mailboxFeatureA0Z, mailboxFutureImplA06, 19, j3);
                    if (interfaceExecutorC879147rARm.CtE(mailboxCallbackA00)) {
                        mailboxFutureImplA06.cancel(z);
                        return;
                    }
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 69:
            case 119:
                ((Function1) this.A00).invoke(obj);
                return;
            case 44:
                ECS ecsA0e6 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e6 == null || C18N.A04(ecsA0e6) <= 0 || (c36471hp = ((C36431hl) this.A00).A01) == null) {
                    return;
                }
                boolean z5 = ecsA0e6.mResultSet.getBoolean(0, 0);
                MemoriesTrayPogModel.Consent consent = new MemoriesTrayPogModel.Consent();
                consent.A00 = z5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c36471hp.A00.A00(TrayMemoriesLoaderImpl.A00(consent, c36471hp.A01), "MEMORIES");
                return;
            case 45:
                F8F f8f = (F8F) obj;
                C36431hl c36431hl = (C36431hl) this.A00;
                c36431hl.A00 = f8f;
                A01(f8f, c36431hl, 44);
                return;
            case 46:
                MailboxNullable mailboxNullable13 = (MailboxNullable) obj;
                if (mailboxNullable13 == null || (ecs3 = (ECS) mailboxNullable13.value) == null || C18N.A04(ecs3) <= 0) {
                    return;
                }
                z = false;
                Boolean nullableBoolean5 = ecs3.mResultSet.getNullableBoolean(0, 5);
                C36461ho c36461ho = ((C36401hi) this.A00).A00;
                if (c36461ho == null) {
                    return;
                }
                if (AbstractC22359AkK.A1Y(nullableBoolean5)) {
                    num = C0RG.A00;
                } else if (C18O.A1Y(nullableBoolean5, false)) {
                    num = C0RG.A01;
                } else {
                    if (nullableBoolean5 != null) {
                        throw C18N.A16();
                    }
                    num = C0RG.A0C;
                }
                C24750yX.A0G(num, 0);
                if (num.intValue() == 0) {
                    TrayMemoriesLoaderImpl trayMemoriesLoaderImpl = c36461ho.A01;
                    F8F f8f2 = trayMemoriesLoaderImpl.A02.A00;
                    if (f8f2 != null) {
                        f8f2.DGk();
                    }
                    if (trayMemoriesLoaderImpl.A00) {
                        return;
                    }
                    c36461ho.A00.A00(TrayMemoriesLoaderImpl.A00(MemoriesTrayPogModel.Memory.A01, trayMemoriesLoaderImpl), "MEMORIES");
                    return;
                }
                C35881gm c35881gm = c36461ho.A00;
                TrayMemoriesLoaderImpl trayMemoriesLoaderImpl2 = c36461ho.A01;
                c35881gm.A00(TrayMemoriesLoaderImpl.A00(MemoriesTrayPogModel.Memory.A01, trayMemoriesLoaderImpl2), "MEMORIES");
                C36431hl c36431hl2 = trayMemoriesLoaderImpl2.A02;
                C119675ka c119675ka = (C119675ka) AbstractC29061Hl.A04(c36431hl2.A02, c36431hl2.A03, 82000);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c119675ka, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new EDN(new F8F(c119675ka, interfaceExecutorC879147rA0P), c119675ka, mailboxFutureImplA04, 15), false);
                A01(mailboxFutureImplA04, c36431hl2, 45);
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(trayMemoriesLoaderImpl2.A01, 82000);
                interfaceExecutorC879147rARm = C18N.A0P(mailboxFeature, 0);
                mailboxFutureImplA06 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                mailboxCallbackA00 = EDK.A01(mailboxFeature, mailboxFutureImplA06, 7);
                if (interfaceExecutorC879147rARm.CtE(mailboxCallbackA00)) {
                }
                break;
            case 47:
                ECS ecs10 = (ECS) ((MailboxNullable) obj).value;
                int count = ecs10 != null ? ecs10.mResultSet.getCount() : 0;
                ImmutableList.Builder builder3 = new ImmutableList.Builder();
                if (ecs10 != null) {
                    for (int i15 = 0; i15 < count; i15++) {
                        String string5 = ecs10.mResultSet.getString(i15, 0);
                        C24750yX.A0C(string5);
                        long jA0A = AbstractC22358AkJ.A0A(ecs10, i15);
                        String strA0o3 = AbstractC22357AkI.A0o(ecs10, i15);
                        C24750yX.A0C(strA0o3);
                        int integer = ecs10.mResultSet.getInteger(i15, 17);
                        String strA0p2 = AbstractC22357AkI.A0p(ecs10, i15);
                        C24750yX.A0C(strA0p2);
                        long j4 = ecs10.mResultSet.getLong(i15, 4);
                        C0C9 c0c9 = (C0C9) C273418w.A0D(((C36381hg) this.A00).A06);
                        String strA0u3 = AbstractC22357AkI.A0u(ecs10, i15);
                        String strA0v2 = AbstractC22357AkI.A0v(ecs10, i15);
                        Long nullableLong4 = ecs10.mResultSet.getNullableLong(i15, 10);
                        String strA03 = c0c9.A03(nullableLong4 != null ? nullableLong4 : null, strA0u3, strA0v2);
                        if (strA03 != null) {
                            uriA04 = null;
                            try {
                                uriA04 = C0C4.A04(strA03);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                        } else {
                            uriA04 = null;
                        }
                        builder3.add((Object) new MemoryListItemModel(uriA04, ecs10.mResultSet.getNullableBoolean(i15, 7), ecs10.mResultSet.getNullableInteger(i15, 12), ecs10.mResultSet.getNullableInteger(i15, 13), ecs10.mResultSet.getNullableLong(i15, 10), ECG.A0o(ecs10.mResultSet, i15, 5), ecs10.mResultSet.getNullableLong(i15, 6), string5, strA0o3, strA0p2, AbstractC22357AkI.A0w(ecs10, i15), ecs10.mResultSet.getString(i15, 14), AbstractC22357AkI.A0z(ecs10, i15), AbstractC22357AkI.A10(ecs10, i15), null, integer, jA0A, j4, 0L));
                    }
                }
                C36441hm c36441hm = ((C36381hg) this.A00).A01;
                if (c36441hm != null) {
                    ImmutableList immutableListBuild = builder3.build();
                    C24750yX.A0C(immutableListBuild);
                    TrayMemoriesLoaderImpl trayMemoriesLoaderImpl3 = c36441hm.A01;
                    if (!trayMemoriesLoaderImpl3.A00) {
                        z2 = immutableListBuild.isEmpty() ? false : true;
                    }
                    trayMemoriesLoaderImpl3.A00 = z2;
                    if (z2) {
                        c36441hm.A00.A00(TrayMemoriesLoaderImpl.A00(new MemoriesTrayPogModel.Memory(immutableListBuild), trayMemoriesLoaderImpl3), "MEMORIES");
                        return;
                    }
                    return;
                }
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function1 = (Function1) this.A00;
                string = AnonymousClass001.A0K();
                function1.invoke(string);
                return;
            case 49:
                ECS ecsA0n2 = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n2 == null || C18N.A04(ecsA0n2) <= 0) {
                    return;
                }
                MontageArchiveFragment montageArchiveFragment = (MontageArchiveFragment) this.A00;
                montageArchiveFragment.A0C = ecsA0n2.mResultSet.getBoolean(0, 2);
                executorA0E = C273418w.A0E(montageArchiveFragment.A0I);
                ha9 = new HA9(montageArchiveFragment);
                executorA0E.execute(ha9);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                ECS ecs11 = (ECS) ((MailboxNullable) obj).value;
                if (ecs11 != null && C18N.A04(ecs11) > 0) {
                    int iA044 = C18N.A04(ecs11);
                    for (int i16 = 0; i16 < iA044; i16++) {
                        arrayListA0t2.add(AbstractC93744aC.A0P(ECS.A01(ecs11, i16)));
                    }
                }
                GLL gll = (GLL) this.A00;
                executorA0E = gll.A0H;
                ha9 = new HC4(gll, arrayListA0t2);
                executorA0E.execute(ha9);
                return;
            case 51:
                MailboxNullable mailboxNullable14 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable14, 0);
                F4I f4i = (F4I) this.A00;
                Object obj4 = mailboxNullable14.value;
                if (obj4 == null) {
                    throw AnonymousClass001.A0O();
                }
                f4i.A00 = C18N.A04((ECS) obj4);
                executorA0E = C273418w.A0E(f4i.A0V);
                ha9 = new HAE(f4i);
                executorA0E.execute(ha9);
                return;
            case 52:
                MailboxNullable mailboxNullable15 = (MailboxNullable) obj;
                if (mailboxNullable15 == null || (ecs4 = (ECS) mailboxNullable15.value) == null || C18N.A04(ecs4) <= 0) {
                    return;
                }
                int integer2 = ecs4.mResultSet.getInteger(0, 1);
                F4I f4i2 = (F4I) this.A00;
                if (f4i2.A04 == null) {
                    f4i2.A04 = AbstractC28071Cf.A01(integer2 != 1 ? integer2 != 3 ? integer2 != 4 ? C0RG.A00 : C0RG.A0Y : C0RG.A0N : C0RG.A01);
                }
                ecs4.mResultSet.getBoolean(0, 2);
                f4i2.A09 = ecs4.mResultSet.getBoolean(0, 4);
                executorA0E = C273418w.A0E(f4i2.A0V);
                ha9 = new HAF(f4i2);
                executorA0E.execute(ha9);
                return;
            case 53:
                MailboxNullable mailboxNullable16 = (MailboxNullable) obj;
                if (mailboxNullable16 == null || (obj2 = mailboxNullable16.value) == null || ((ECS) obj2).mResultSet.getCount() <= 0) {
                    return;
                }
                executorA0E = (Executor) ((EGJ) this.A00).A1q.get();
                ha9 = new Runnable() { // from class: X.EJd
                    public static final String __redex_internal_original_name = "MontageViewerPageFragment$16$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        EHU ehu = ((EGJ) this.A00.A00).A0W;
                        EHW ehw = ehu.A02;
                        if (ehw == null) {
                            C24750yX.A0F(ehw);
                        }
                        if (ehw.A02().A04) {
                            EHW ehw2 = ehu.A02;
                            C24750yX.A0F(ehw2);
                            C24750yX.A0F(ehw2);
                            EHX ehxA01 = ehw2.A01();
                            ehxA01.A04 = false;
                            EHW.A00(ehxA01, ehw2);
                        }
                        C4GG c4ggA0e = C18N.A0e(ehu.A03);
                        while (c4ggA0e.hasNext()) {
                            AbstractC30302EHh abstractC30302EHh = (AbstractC30302EHh) c4ggA0e.next();
                            if (abstractC30302EHh instanceof C30307EHm) {
                                abstractC30302EHh.A03();
                                EHN ehn = ehu.A0E.A1y;
                                C24750yX.A0C(ehn);
                                View view = abstractC30302EHh.A00;
                                if (view != null) {
                                    ViewOnClickListenerC34510Gai.A01(view, ehn, 97);
                                }
                            }
                        }
                    }
                };
                executorA0E.execute(ha9);
                return;
            case 54:
                C32265F8q c32265F8q = (C32265F8q) ((MailboxNullable) obj).value;
                if (c32265F8q == null || (numValueOf = Integer.valueOf(C18N.A04(c32265F8q))) == null || (iIntValue = numValueOf.intValue()) == 0) {
                    return;
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                int i17 = 0;
                while (true) {
                    MSplitConversationStartersItemSupplierImplementation mSplitConversationStartersItemSupplierImplementation = (MSplitConversationStartersItemSupplierImplementation) this.A00;
                    if (i17 >= iIntValue) {
                        mSplitConversationStartersItemSupplierImplementation.A07 = builderA0x.build();
                        GHA.A00(((G8B) C273418w.A0D(mSplitConversationStartersItemSupplierImplementation.A02)).A00, Long.valueOf(r0.size()), "conversation_starter_impression");
                        mSplitConversationStartersItemSupplierImplementation.A05.A00(AbstractC76793hO.A00(51), "MSplitConversationStarters");
                        return;
                    }
                    User userA00 = ((FdG) C273418w.A0D(mSplitConversationStartersItemSupplierImplementation.A04)).A00(mSplitConversationStartersItemSupplierImplementation.A00, c32265F8q, i17);
                    C673533p c673533p = new C673533p(null, C673533p.A01);
                    c673533p.A00 = userA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) c673533p);
                    i17++;
                }
                break;
            case 55:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C18P.A12(C273418w.A06(((GBP) this.A00).A03), "MsysSDKAdvancedCryptoMutationService", "Forward message failed for Armadillo thread");
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                MailboxNullable mailboxNullable17 = (MailboxNullable) obj;
                Object obj5 = mailboxNullable17.value;
                if (obj5 == null || C18N.A04((ECS) obj5) == 0) {
                    ((RunnableC30423EMm) this.A00).A04.cancel(false);
                    return;
                }
                RunnableC30423EMm runnableC30423EMm = (RunnableC30423EMm) this.A00;
                abstractC62992t92 = runnableC30423EMm.A04;
                objBuild = C475527g.A01(runnableC30423EMm.A01, runnableC30423EMm.A02, mailboxNullable17);
                abstractC62992t92.set(objBuild);
                return;
            case 57:
                ECS ecsA0e7 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e7 != null) {
                    ecsA0e7.mResultSet.getCount();
                    C37761kA c37761kA = (C37761kA) this.A00;
                    if (C18N.A04(ecsA0e7) > 0) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        for (int i18 = 0; i18 < C18N.A04(ecsA0e7); i18++) {
                            if (ecsA0e7.mResultSet.getInteger(i18, 0) == 0) {
                                mapA0w.put(ecsA0e7.mResultSet.getNullableLong(i18, 4), new Pair(ecsA0e7.mResultSet.getNullableInteger(i18, 3), AbstractC22357AkI.A0o(ecsA0e7, i18)));
                            } else {
                                String string6 = ecsA0e7.mResultSet.getString(i18, 1);
                                CQLResultSet cQLResultSet6 = ecsA0e7.mResultSet;
                                if (string6 == null) {
                                    i = 2;
                                    string2 = cQLResultSet6.getString(i18, 2);
                                    string3 = null;
                                } else {
                                    string2 = cQLResultSet6.getString(i18, 1);
                                    i = 2;
                                    string3 = ecsA0e7.mResultSet.getString(i18, 2);
                                }
                                Integer numValueOf2 = Integer.valueOf(ECS.A00(ecsA0e7, i18, 0));
                                final Long nullableLong5 = ecsA0e7.mResultSet.getNullableLong(i18, 5);
                                ecsA0e7.mResultSet.getNullableLong(i18, 4);
                                synchronized (c37761kA) {
                                    for (final C37751k9 c37751k9 : c37761kA.A06) {
                                        int iIntValue3 = numValueOf2.intValue();
                                        if (iIntValue3 == 0 || iIntValue3 == 1) {
                                            str = "THREAD_VIEW";
                                        } else if (iIntValue3 != i) {
                                            switch (iIntValue3) {
                                                case 1376049:
                                                case 1545030:
                                                case 1545101:
                                                case 1545115:
                                                case 3482001:
                                                    str = "ALL_SURFACE";
                                                    break;
                                                case 1545041:
                                                    break;
                                                case 3485001:
                                                    str = "BLOCK_USER";
                                                    break;
                                                default:
                                                    switch (iIntValue3) {
                                                        case 1545093:
                                                            break;
                                                        case 1545094:
                                                            break;
                                                        default:
                                                            switch (iIntValue3) {
                                                                default:
                                                                    switch (iIntValue3) {
                                                                        default:
                                                                            switch (iIntValue3) {
                                                                                default:
                                                                                    switch (iIntValue3) {
                                                                                        case 3370029:
                                                                                        case 3370030:
                                                                                            break;
                                                                                        default:
                                                                                            str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                                                                            break;
                                                                                    }
                                                                                case 3370024:
                                                                                case 3370025:
                                                                                    break;
                                                                            }
                                                                        case 3370001:
                                                                        case 3370002:
                                                                        case 3370003:
                                                                        case 3370004:
                                                                        case 3370005:
                                                                        case 3370006:
                                                                        case 3370007:
                                                                        case 3370008:
                                                                        case 3370009:
                                                                        case 3370010:
                                                                        case 3370011:
                                                                        case 3370012:
                                                                        case 3370013:
                                                                        case 3370014:
                                                                        case 3370015:
                                                                        case 3370016:
                                                                        case 3370017:
                                                                        case 3370018:
                                                                        case 3370019:
                                                                        case 3370020:
                                                                        case 3370021:
                                                                        case 3370022:
                                                                            break;
                                                                    }
                                                                case 2520001:
                                                                case 2520002:
                                                                case 2520003:
                                                                case 2520004:
                                                                case 2520005:
                                                                case 2520006:
                                                                case 2520007:
                                                                case 2520008:
                                                                case 2520009:
                                                                case 2520010:
                                                                case 2520011:
                                                                case 2520012:
                                                                case 2520013:
                                                                case 2520014:
                                                                case 2520015:
                                                                case 2520016:
                                                                case 2520017:
                                                                    break;
                                                            }
                                                    }
                                            }
                                        }
                                        if (!OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID.equals(str)) {
                                            C24750yX.A0G(string2, 1);
                                            C273418w.A0E(c37751k9.A01).execute(new Runnable() { // from class: X.3a6
                                                public static final String __redex_internal_original_name = "MsysErrorRepositoryImpl$notify$1";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Object objPutIfAbsent;
                                                    ConcurrentMap concurrentMap = c37751k9.A02;
                                                    C61652qu c61652qu = new C61652qu(str, nullableLong5);
                                                    Object c37791kD = concurrentMap.get(c61652qu);
                                                    if (c37791kD == null && (objPutIfAbsent = concurrentMap.putIfAbsent(c61652qu, (c37791kD = new C37791kD()))) != null) {
                                                        c37791kD = objPutIfAbsent;
                                                    }
                                                    String str8 = string2;
                                                    String str9 = string3;
                                                    CSQ csq = new CSQ();
                                                    csq.A01 = str8;
                                                    csq.A00 = str9;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    CWS cws = new CWS();
                                                    cws.A00 = csq;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    ((C37791kD) c37791kD).setValue(cws);
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                        }
                        C37771kB c37771kB = c37761kA.A04;
                        ArrayList arrayListA02 = AbstractC29301Ir.A02(mapA0w.keySet());
                        EDK edkA01 = EDK.A01(c37761kA, mapA0w, 32);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
                        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm2);
                        int iA002 = AbstractC62092re.A00(edkA01, c1070751eA07, "loadOrcaMessagesForSendErrorNotification");
                        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm2, new DT3(iA002, 3, c37771kB, arrayListA02, c1070751eA07), false), iA002);
                        return;
                    }
                    return;
                }
                return;
            case 58:
                GTG gtg = (GTG) this.A00;
                List list3 = ((C32643FTd) obj).A00;
                GTG.A0J(gtg, "Something's wrong with sending gif message", list3 == null ? null : (String) C18N.A0p(list3));
                return;
            case 59:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C18960nH.A0E("MsysFacebookMutationService", AbstractC22351AkC.A00(310));
                return;
            case 60:
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                MailboxNullable mailboxNullable18 = (MailboxNullable) obj;
                Object obj6 = mailboxNullable18.value;
                if (obj6 == null || AnonymousClass001.A07(obj6) <= 0 || abstractC62992t92.isDone()) {
                    return;
                }
                number4 = (Number) mailboxNullable18.value;
                jA07 = number4.longValue();
                objBuild = Long.valueOf(jA07);
                abstractC62992t92.set(objBuild);
                return;
            case 61:
                FW5 fw5 = (FW5) obj;
                GTG.A0J((GTG) this.A00, fw5.A01, fw5.A00);
                return;
            case 62:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                GTG.A0J((GTG) this.A00, "Failed to resend message", null);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ECS ecsA0e8 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e8 != null) {
                    MsysPageAdminNotificationHandlerPluginImplementation msysPageAdminNotificationHandlerPluginImplementation = (MsysPageAdminNotificationHandlerPluginImplementation) this.A00;
                    int iA045 = C18N.A04(ecsA0e8);
                    for (int i19 = 0; i19 < iA045; i19++) {
                        long j5 = ecsA0e8.mResultSet.getLong(i19, 11);
                        Long nullableLong6 = ecsA0e8.mResultSet.getNullableLong(i19, 2);
                        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                        C28051Cd c28051CdA0S = C18N.A0S(C23A.A0K, String.valueOf(j5));
                        C24750yX.A0C(c28051CdA0S);
                        long jAxM = fbSharedPreferencesA0W.AxM(c28051CdA0S, -1L);
                        if (nullableLong6 == null || jAxM <= TimeUnit.SECONDS.toMillis(nullableLong6.longValue())) {
                            String string7 = ecsA0e8.mResultSet.getString(i19, 0);
                            C24750yX.A0C(string7);
                            String string8 = ecsA0e8.mResultSet.getString(i19, 10);
                            String strA0q3 = AbstractC22357AkI.A0q(ecsA0e8, i19);
                            String strA0r2 = AbstractC22357AkI.A0r(ecsA0e8, i19);
                            long jA073 = AbstractC22353AkE.A07(ecsA0e8, i19, 11);
                            String strA0x = AbstractC22357AkI.A0x(ecsA0e8, i19);
                            String string9 = ecsA0e8.mResultSet.getString(i19, 13);
                            long j6 = ecsA0e8.mResultSet.getLong(i19, 8);
                            String strA0v3 = AbstractC22357AkI.A0v(ecsA0e8, i19);
                            String strA0p3 = AbstractC22357AkI.A0p(ecsA0e8, i19);
                            C24750yX.A0C(strA0p3);
                            long jA0A2 = AbstractC93754aD.A0A(ecsA0e8.mResultSet.getNullableLong(i19, 2));
                            EnumC83273tb enumC83273tb = EnumC83273tb.A3Y;
                            if (strA0q3 == null) {
                                strA0q3 = "";
                            }
                            String string10 = Html.fromHtml(strA0q3).toString();
                            if (strA0r2 == null) {
                                strA0r2 = "";
                            }
                            String string11 = Html.fromHtml(strA0r2).toString();
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append('/');
                            sbA0k.append(jA073);
                            String strA0e = AnonymousClass001.A0e("/inbox", sbA0k);
                            String strValueOf2 = String.valueOf(jA073);
                            String strValueOf3 = String.valueOf(j6);
                            msysPageAdminNotificationHandlerPluginImplementation.A03.Bmb(AbstractC156137Tz.A00(enumC83273tb, new PushProperty(EnumC110885Ia.A0M, null, null, null, string7, strA0p3, null, strValueOf3, null, null, null, null, null, null, null, 0, jA0A2, jA0A2, 0L, false), null, strA0p3, string7, null, strValueOf2, strA0x != null ? strA0x : null, string9 != null ? string9 : null, strValueOf3, strA0v3 != null ? strA0v3 : null, string8 != null ? string8 : null, string11, string10, strA0e));
                        }
                    }
                    return;
                }
                return;
            case 64:
                Mailbox mailbox = (Mailbox) obj;
                C24750yX.A0G(mailbox, 0);
                AbstractC63362tn abstractC63362tn = ((C41331rM) this.A00).A00;
                if (abstractC63362tn == null) {
                    throw AnonymousClass001.A0O();
                }
                mailbox.addStoredProcedureChangedListener(abstractC63362tn);
                return;
            case 65:
            case 66:
                Mailbox mailbox2 = (Mailbox) obj;
                C24750yX.A0G(mailbox2, 0);
                mailbox2.removeStoredProcedureChangedListener((AbstractC63362tn) this.A00);
                return;
            case 67:
                Mailbox mailbox3 = (Mailbox) obj;
                C24750yX.A0G(mailbox3, 0);
                AbstractC63362tn abstractC63362tn2 = ((C41331rM) this.A00).A01;
                if (abstractC63362tn2 != null) {
                    mailbox3.removeStoredProcedureChangedListener(abstractC63362tn2);
                    return;
                }
                return;
            case 68:
                Mailbox mailbox4 = (Mailbox) obj;
                C24750yX.A0G(mailbox4, 0);
                C41331rM c41331rM = (C41331rM) this.A00;
                AbstractC63362tn abstractC63362tn3 = c41331rM.A00;
                if (abstractC63362tn3 != null) {
                    mailbox4.removeStoredProcedureChangedListener(abstractC63362tn3);
                    c41331rM.A00 = null;
                    return;
                }
                return;
            case 70:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                GQY gqy = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy.A01), "MsysSdkMutationService", "Ignoring thread failed");
                GQY.A02(gqy, "markThreadAsIgnored");
                return;
            case 71:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                GQY gqy2 = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy2.A01), "MsysSdkMutationService", "Failed to update thread image");
                GQY.A02(gqy2, "updateThreadImage");
                return;
            case 72:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                GQY gqy3 = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy3.A01), "MsysSdkMutationService", "update thread name failed for Armadillo thread");
                GQY.A02(gqy3, "updateThreadName");
                return;
            case 73:
                FWI fwi = (FWI) obj;
                F8N f8n = fwi.A02;
                if (f8n == null || C18N.A04(f8n) == 0) {
                    return;
                }
                FGG fgg = (FGG) this.A00;
                fgg.A09(fwi);
                F8B f8b = fgg.A02;
                if (f8b != null) {
                    f8b.DGk();
                }
                fgg.A02 = null;
                return;
            case 74:
                F8B f8b2 = (F8B) obj;
                FGG fgg2 = (FGG) this.A00;
                fgg2.A02 = f8b2;
                A01(f8b2, fgg2, 73);
                return;
            case 75:
                MailboxObservableImpl mailboxObservableImpl3 = (MailboxObservableImpl) obj;
                FGF fgf = (FGF) this.A00;
                fgf.A03.set(mailboxObservableImpl3);
                mailboxObservableImpl3.addResultCallback(new C187208rO(fgf, 16));
                return;
            case 76:
                MailboxNullable mailboxNullable19 = (MailboxNullable) obj;
                function1 = (Function1) this.A00;
                string = mailboxNullable19 != null ? mailboxNullable19.value : null;
                function1.invoke(string);
                return;
            case 77:
                if (AnonymousClass001.A1U(obj)) {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    boolA0g = AnonymousClass001.A0K();
                    str5 = "";
                } else {
                    C18960nH.A0E("GroupNotificationSettingHandler", "Msys update group notification setting failed");
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    boolA0g = C18N.A0g();
                    str5 = "Msys update failed";
                }
                abstractC62992t9.set(C18N.A17(boolA0g, str5));
                return;
            case 78:
                if (!AnonymousClass001.A1U(obj)) {
                    C18960nH.A0E("BackgroundAccountNotificationController", "[BANotif] Background Account Notification Setting update failed");
                    return;
                } else {
                    BackgroundAccountNotificationManager backgroundAccountNotificationManager = (BackgroundAccountNotificationManager) this.A00;
                    C18N.A1I(C273418w.A0A(backgroundAccountNotificationManager.A03), backgroundAccountNotificationManager.A08, true);
                    return;
                }
            case 79:
                G5X g5x = (G5X) obj;
                C24750yX.A0G(g5x, 0);
                Number number7 = g5x.A04;
                if (number7 instanceof Long) {
                    l = (Long) number7;
                    ThreadKey threadKeyA02 = l != null ? ThreadKey.A02(l.longValue()) : null;
                    String str8 = g5x.A06;
                    arrayListA0t = AnonymousClass001.A0t();
                    list = g5x.A07;
                    if (list != null) {
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            ECI.A1V(arrayListA0t, it4);
                        }
                    }
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    list2 = g5x.A08;
                    if (list2 != null) {
                        for (Object obj7 : list2) {
                            if (obj7 != null) {
                                arrayListA0t3.add(new C33985FzO((String) obj7));
                            }
                        }
                    }
                    EnumC32484FMc enumC32484FMc = arrayListA0t.size() <= 1 ? EnumC32484FMc.A02 : EnumC32484FMc.A03;
                    InterfaceC09350Kg interfaceC09350Kg2 = (InterfaceC09350Kg) this.A00;
                    if (arrayListA0t.isEmpty()) {
                        z3 = threadKeyA02 != null;
                    }
                    Number number8 = g5x.A01;
                    Integer num3 = !(number8 instanceof Integer) ? (Integer) number8 : null;
                    String str9 = g5x.A05;
                    Number number9 = g5x.A00;
                    Integer numA0r = number9 != null ? ECH.A0r(number9) : null;
                    C31736Erb c31736Erb = new C31736Erb();
                    c31736Erb.A09 = z3;
                    c31736Erb.A06 = str8;
                    c31736Erb.A00 = threadKeyA02;
                    c31736Erb.A07 = arrayListA0t;
                    c31736Erb.A08 = arrayListA0t3;
                    c31736Erb.A04 = l;
                    c31736Erb.A01 = enumC32484FMc;
                    c31736Erb.A03 = num3;
                    c31736Erb.A05 = str9;
                    c31736Erb.A02 = numA0r;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC09350Kg2.resumeWith(c31736Erb);
                    return;
                }
                l = null;
                String str82 = g5x.A06;
                arrayListA0t = AnonymousClass001.A0t();
                list = g5x.A07;
                if (list != null) {
                }
                ArrayList arrayListA0t32 = AnonymousClass001.A0t();
                list2 = g5x.A08;
                if (list2 != null) {
                }
                if (arrayListA0t.size() <= 1) {
                }
                InterfaceC09350Kg interfaceC09350Kg22 = (InterfaceC09350Kg) this.A00;
                if (arrayListA0t.isEmpty()) {
                }
                Number number82 = g5x.A01;
                if (!(number82 instanceof Integer)) {
                }
                String str92 = g5x.A05;
                Number number92 = g5x.A00;
                if (number92 != null) {
                }
                C31736Erb c31736Erb2 = new C31736Erb();
                c31736Erb2.A09 = z3;
                c31736Erb2.A06 = str82;
                c31736Erb2.A00 = threadKeyA02;
                c31736Erb2.A07 = arrayListA0t;
                c31736Erb2.A08 = arrayListA0t32;
                c31736Erb2.A04 = l;
                c31736Erb2.A01 = enumC32484FMc;
                c31736Erb2.A03 = num3;
                c31736Erb2.A05 = str92;
                c31736Erb2.A02 = numA0r;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC09350Kg22.resumeWith(c31736Erb2);
                return;
            case 80:
                ((List) this.A00).size();
                return;
            case 81:
                Object obj8 = ((MailboxNullable) obj).value;
                String string12 = obj8 != null ? obj8.toString() : StrictModeDI.empty;
                int i20 = ((H8U) this.A00).A00;
                AbstractC34434GRt.A02(i20, "thread_fbid", string12);
                C273418w.A0C(AbstractC34434GRt.A00).markerEnd(5507423, i20, (short) 2);
                return;
            case 82:
                return;
            case 83:
                MailboxNullable mailboxNullable20 = (MailboxNullable) obj;
                if (mailboxNullable20 == null || (ecs5 = (ECS) mailboxNullable20.value) == null) {
                    return;
                }
                int integer3 = ecs5.mResultSet.getInteger(0, 0);
                for (C33844Fwm c33844Fwm : ((C32706FZi) this.A00).A03) {
                    boolean z6 = false;
                    if (integer3 > 0) {
                        z6 = true;
                        if (!C18N.A1X(AbstractC165637oT.A0d(), 36318990788803427L)) {
                        }
                    }
                    MoreDrawerFolderImplementation moreDrawerFolderImplementation = c33844Fwm.A00;
                    if (z6 != moreDrawerFolderImplementation.A00) {
                        moreDrawerFolderImplementation.A00 = z6;
                        ((AbstractC140106h3) moreDrawerFolderImplementation.A0A.A00).A1a();
                    }
                }
                return;
            case 84:
                mailboxNullable4 = (MailboxNullable) obj;
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                number4 = (Number) mailboxNullable4.value;
                break;
            case 85:
                ECS ecsA0n3 = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n3 != null) {
                    int iA046 = C18N.A04(ecsA0n3);
                    for (int i21 = 0; i21 < iA046; i21++) {
                        long jA074 = AbstractC22353AkE.A07(ecsA0n3, i21, 0);
                        if (ecsA0n3.mResultSet.getInteger(i21, 5) == 3) {
                            EEk eEk = (EEk) this.A00;
                            C28061Ce c28061Ce = EEk.A02;
                            ((C1070651d) AbstractC29061Hl.A06(eEk.A01, 99116)).A07(jA074);
                        }
                    }
                    return;
                }
                return;
            case 86:
            case 87:
            case 88:
                mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                ((AbstractC62992t9) this.A00).set(mailboxNullable2.value);
                return;
            case 89:
                ECS ecsA0e9 = AbstractC22352AkD.A0e(obj);
                string4 = "";
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                if (ecsA0e9 == null) {
                    interfaceC09350Kg.resumeWith("");
                    return;
                }
                if (C18N.A04(ecsA0e9) > 0) {
                    string4 = ecsA0e9.mResultSet.getString(0, 0);
                }
                interfaceC09350Kg.resumeWith(string4);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                Number number10 = ((FYL) obj).A00;
                if (number10 == null) {
                    C18960nH.A0E("PendingThreadsManager", "Error creating optimistic thread");
                    abstractC62992t92.setException(AnonymousClass001.A0R("Optimistic thread creation failed"));
                    return;
                } else {
                    objBuild = ThreadKey.A0H(number10.longValue());
                    abstractC62992t92.set(objBuild);
                    return;
                }
            case 91:
            case 92:
                mailboxNullable2 = (MailboxNullable) obj;
                ((AbstractC62992t9) this.A00).set(mailboxNullable2.value);
                return;
            case 93:
                MailboxNullable mailboxNullable21 = (MailboxNullable) obj;
                objA0t = (mailboxNullable21 == null || (number2 = (Number) mailboxNullable21.value) == null) ? 0 : ECH.A0r(number2);
                ECF.A1Z(this.A00, objA0t);
                return;
            case 94:
                MailboxNullable mailboxNullable22 = (MailboxNullable) obj;
                if (mailboxNullable22 != null) {
                    objA0t = mailboxNullable22.value;
                }
                ECF.A1Z(this.A00, objA0t);
                return;
            case 95:
                Number number11 = (Number) ((MailboxNullable) obj).value;
                Integer numA0r2 = number11 != null ? ECH.A0r(number11) : null;
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                objBuild = Integer.valueOf(C18P.A03(numA0r2));
                abstractC62992t92.set(objBuild);
                return;
            case 96:
                ECF.A1Z(this.A00, ((MailboxNullable) obj).value);
                return;
            case 97:
                MailboxNullable mailboxNullable23 = (MailboxNullable) obj;
                if (mailboxNullable23 == null || !AbstractC22359AkK.A1Y(mailboxNullable23.value)) {
                    c30217EDn = (C30217EDn) this.A00;
                    C2AH c2ahA01 = C30217EDn.A01(c30217EDn);
                    C4LW c4lw = c30217EDn.A0C;
                    C0M4 c0m42 = c30217EDn.A0A.A00;
                    ECI.A1L(c0m42, c4lw, c2ahA01);
                    ECI.A1L(c0m42, c30217EDn.A0D, C30217EDn.A02(c30217EDn));
                } else {
                    c30217EDn = (C30217EDn) this.A00;
                    F7n f7n = (F7n) C273418w.A0D(c30217EDn.A06);
                    PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c30217EDn.A09).A00("245371884248188");
                    GyS gyS = GyS.A00;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = f7n.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm3, gyS);
                    C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rARm3, new EDN(mailboxFutureImplA062, privacyContextA00, f7n, 51), false);
                }
                ECH.A0k(c30217EDn.A07).A00(c30217EDn.A0B);
                return;
            case 98:
                ECS ecs12 = (ECS) obj;
                if (C18N.A04(ecs12) > 0) {
                    String string13 = ecs12.mResultSet.getString(0, 9);
                    AdminMessageWebUrlHandler adminMessageWebUrlHandler = (AdminMessageWebUrlHandler) this.A00;
                    C0K4 c0k4 = adminMessageWebUrlHandler.A06;
                    c0k4.getValue();
                    C24750yX.A0G(string13, 1);
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(string13);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    if (AbstractC18130li.A0V(string13, "invoice_id", false) || AbstractC33464Fq3.A00(uriA042)) {
                        ((C34115G6j) c0k4.getValue()).A00(adminMessageWebUrlHandler.A00, string13);
                        return;
                    }
                    try {
                        Uri uriA043 = C0C4.A04(string13);
                        if (uriA043 != null) {
                            if (!C18N.A1X(C1CO.A03(), 72343741939067053L) || (!AdminMessageWebUrlHandler.A01(uriA043) && (!C24750yX.areEqual(uriA043.getScheme(), "fb") || !((C45611zV) adminMessageWebUrlHandler.A04.getValue()).A0H()))) {
                                str2 = "";
                            } else if (AdminMessageWebUrlHandler.A01(uriA043)) {
                                Context context2 = adminMessageWebUrlHandler.A00;
                                if (AbstractC83583uP.A02(context2, null, uriA043.toString()) != null || AbstractC83583uP.A02(context2, null, AbstractC10760Rg.A0k(uriA043.getScheme(), "://", uriA043.getAuthority())) != null) {
                                    Intent intentA03 = AbstractC76803hP.A03();
                                    intentA03.setData(uriA043);
                                    intentA03.addFlags(268435456);
                                    intentA03.addCategory("android.intent.category.DEFAULT");
                                    String scheme = uriA043.getScheme();
                                    if (C24750yX.areEqual(scheme, "fb-messenger") || C24750yX.areEqual(scheme, "fb-messenger-sametask")) {
                                        intentA03.setAction("com.facebook.orca.notify.SECURE_VIEW");
                                    } else {
                                        if (!C24750yX.areEqual(scheme, "fb-messenger-secure")) {
                                            return;
                                        }
                                        intentA03.setAction("android.intent.action.VIEW");
                                        intentA03.addCategory("android.intent.category.BROWSABLE");
                                    }
                                    AdminMessageWebUrlHandler.A00("launchMessengerDeepLink", uriA043);
                                    AbstractC22362AkN.A15(context2, intentA03, (C273418w) adminMessageWebUrlHandler.A07.getValue());
                                    return;
                                }
                                str2 = " - not handled by launchMessengerDeepLink";
                            } else {
                                if (C24750yX.areEqual(uriA043.getScheme(), "fb") && ((C45611zV) adminMessageWebUrlHandler.A04.getValue()).A0H()) {
                                    Intent intentAddCategory = AbstractC93734aB.A0D(uriA043).addCategory("android.intent.category.DEFAULT").addCategory("android.intent.category.BROWSABLE");
                                    C24750yX.A0C(intentAddCategory);
                                    AdminMessageWebUrlHandler.A00("launchFacebookDeepLink", uriA043);
                                    ((C10E) ((C06I) ECJ.A0d(adminMessageWebUrlHandler.A07)).A06.get()).A0B(adminMessageWebUrlHandler.A00, intentAddCategory);
                                    return;
                                }
                                str2 = " - unknown issue";
                            }
                            ((C140926iV) adminMessageWebUrlHandler.A05.getValue()).A0M(adminMessageWebUrlHandler.A00, uriA043, adminMessageWebUrlHandler.A01, AbstractC10760Rg.A0k(AbstractC93724aA.A00(573), adminMessageWebUrlHandler.A02.A02, str2));
                            return;
                        }
                        return;
                    } catch (SecurityException | UnsupportedOperationException unused3) {
                        return;
                    }
                }
                return;
            case 99:
                Object objA0z2 = AbstractC22359AkK.A0z(obj);
                if (objA0z2 != null) {
                    AbstractC22352AkD.A1V(this.A00, objA0z2);
                    return;
                }
                return;
            case 100:
                AbstractC22352AkD.A1V(this.A00, AbstractC22359AkK.A0z(obj));
                return;
            case 101:
                Number number12 = (Number) ((MailboxNullable) obj).value;
                if (number12 != null) {
                    C34087G4c c34087G4c = (C34087G4c) this.A00;
                    int iIntValue4 = number12.intValue();
                    for (Integer num4 : AbstractC22354AkF.A1b()) {
                        switch (num4.intValue()) {
                            case 1:
                                i2 = 1;
                                break;
                            case 2:
                                i2 = 2;
                                break;
                            default:
                                i2 = 0;
                                break;
                        }
                        if (i2 == iIntValue4) {
                            final GTB gtb = c34087G4c.A04;
                            final Intent intent = c34087G4c.A01;
                            final FbUserSession fbUserSession7 = c34087G4c.A03;
                            final MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = c34087G4c.A05;
                            Uri uri = c34087G4c.A02;
                            final Context context3 = c34087G4c.A00;
                            intent.putExtra("BrowserLiteIntent.EXTRA_ADVANCED_SAFE_BROWSING_URL_SAFETY_STATUS", C0RG.A00.intValue() != 0 ? "UNSAFE" : "SAFE");
                            G9P g9p = (G9P) gtb.A0C.get();
                            int iIntValue5 = num4.intValue();
                            switch (iIntValue5) {
                                case 1:
                                    str3 = "SAFE";
                                    break;
                                case 2:
                                    str3 = "UNSAFE";
                                    break;
                                default:
                                    str3 = "LOOKUP_NEEDED";
                                    break;
                            }
                            g9p.A00("MessengerBrowserLauncher", AbstractC10760Rg.A0Z("evaluateUrlProcessingDecision. urlStatus: ", str3));
                            if (iIntValue5 != 2) {
                                if (iIntValue5 == 0) {
                                    GTB.A06(fbUserSession7, gtb, messengerInAppBrowserLaunchParam, uri.toString(), "Url_lookup_found");
                                    final C122525pk c122525pk = (C122525pk) AbstractC272018e.A05(82248);
                                    if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession7, 0), 72341985297768543L)) {
                                        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = new AdvancedSafeBrowsingUrlSyncHandler(fbUserSession7, context3);
                                        String string14 = uri.toString();
                                        HO8 ho8 = new HO8() { // from class: X.GvK
                                            @Override // p000X.HO8
                                            public final void CQT(boolean z7) {
                                                GTB gtb2 = gtb;
                                                FbUserSession fbUserSession8 = fbUserSession7;
                                                Context context4 = context3;
                                                Intent intent2 = intent;
                                                MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam2 = messengerInAppBrowserLaunchParam;
                                                if (C18N.A1X(C1CO.A03(), 72341985298554982L) && context4 == null) {
                                                    return;
                                                }
                                                if (z7) {
                                                    intent2.putExtra("BrowserLiteIntent.EXTRA_ADVANCED_SAFE_BROWSING_URL_SAFETY_STATUS", C0RG.A01.intValue() != 0 ? "UNSAFE" : "SAFE");
                                                }
                                                GTB.A05(null, context4, intent2, fbUserSession8, gtb2, messengerInAppBrowserLaunchParam2, null);
                                            }
                                        };
                                        C24750yX.A0G(string14, 0);
                                        AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler);
                                        if (C18N.A1X(C1CO.A03(), 72341985297768543L)) {
                                            AdvancedSafeBrowsingUrlSyncHandler.A06(advancedSafeBrowsingUrlSyncHandler);
                                            AdvancedSafeBrowsingUrlSyncHandler.A02(null, advancedSafeBrowsingUrlSyncHandler, ho8, string14);
                                        } else {
                                            AdvancedSafeBrowsingUrlSyncHandler.A05(advancedSafeBrowsingUrlSyncHandler);
                                            if (C18N.A1X(C1CO.A03(), 72341985298161761L)) {
                                                AdvancedSafeBrowsingUrlSyncHandler.A06(advancedSafeBrowsingUrlSyncHandler);
                                                AdvancedSafeBrowsingUrlSyncHandler.A02(null, advancedSafeBrowsingUrlSyncHandler, new GvJ(), string14);
                                            } else {
                                                ho8.CQT(false);
                                            }
                                        }
                                    } else {
                                        GTB.A05(null, context3, intent, fbUserSession7, gtb, messengerInAppBrowserLaunchParam, null);
                                    }
                                } else if (iIntValue5 == 1) {
                                    GTB.A06(fbUserSession7, gtb, messengerInAppBrowserLaunchParam, uri.toString(), "Url_allowlist_found");
                                    c93804aI = gtb.A01;
                                    str4 = "allow_list";
                                }
                                gtb.A01.A04(true);
                                return;
                            }
                            intent.putExtra("BrowserLiteIntent.EXTRA_ADVANCED_SAFE_BROWSING_URL_SAFETY_STATUS", C0RG.A01.intValue() != 0 ? "UNSAFE" : "SAFE");
                            GTB.A06(fbUserSession7, gtb, messengerInAppBrowserLaunchParam, uri.toString(), "Url_denylist_found");
                            c93804aI = gtb.A01;
                            str4 = "deny_list";
                            c93804aI.A03("url_found_on_device", str4);
                            GTB.A05(null, context3, intent, fbUserSession7, gtb, messengerInAppBrowserLaunchParam, null);
                            gtb.A01.A04(true);
                            return;
                        }
                    }
                    throw AbstractC10760Rg.A03(AbstractC165597oP.A00(131), iIntValue4);
                }
                return;
            case 102:
                G1R g1r = (G1R) obj;
                G1J g1j = (G1J) this.A00;
                Boolean bool2 = g1r.A00;
                Object obj9 = g1r.A01;
                AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler2 = g1j.A00;
                boolean zA1T = AnonymousClass001.A1T(obj9);
                C93804aI c93804aI2 = advancedSafeBrowsingUrlSyncHandler2.A08;
                c93804aI2.A03(AbstractC93724aA.A00(1704), zA1T ? "yes" : "no");
                c93804aI2.A04(zA1T);
                g1j.A01.CQT(bool2 != null ? bool2.booleanValue() : false);
                return;
            case 103:
                if (AbstractC22359AkK.A1Y(obj)) {
                    G1K g1k = (G1K) this.A00;
                    AdvancedSafeBrowsingUrlSyncHandler.A08(g1k.A01, AbstractC165607oQ.A0x(g1k.A00, C31668EqV.class, 1112901213, -1068448124));
                    return;
                }
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                Function1 function12 = (Function1) this.A00;
                C24750yX.A0F(obj);
                function12.invoke(obj);
                return;
            case 105:
                Boolean bool3 = (Boolean) obj;
                HO7 ho7 = (HO7) this.A00;
                C24750yX.A0F(bool3);
                ho7.CQT(bool3.booleanValue());
                return;
            case 106:
                MailboxNullable mailboxNullable24 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable24, 0);
                G5C g5c = (G5C) this.A00;
                HashSet hashSet = (HashSet) ((Set) mailboxNullable24.value);
                GTB gtb2 = g5c.A05;
                Intent intent2 = g5c.A02;
                FbUserSession fbUserSession8 = g5c.A04;
                MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam2 = g5c.A06;
                Uri uri2 = g5c.A03;
                Context context4 = g5c.A01;
                Integer num5 = g5c.A07;
                Activity activity = g5c.A00;
                intent2.putExtra("BrowserLiteIntent.EXTRA_BLACK_HOLE_LIST", hashSet);
                String string15 = uri2.toString();
                ZonePolicy zonePolicy = messengerInAppBrowserLaunchParam2.A02;
                if (zonePolicy == ZonePolicy.A0B || C18N.A1X(C1CO.A08(), 36319480406031701L)) {
                    ((N2Q) gtb2.A0D.get()).A00(fbUserSession8, "message_url_clicked");
                } else if (zonePolicy == ZonePolicy.A0D) {
                    ((N2Q) gtb2.A0D.get()).A01(string15, "message_url_clicked");
                }
                GTB.A05(activity, context4, intent2, fbUserSession8, gtb2, messengerInAppBrowserLaunchParam2, num5);
                return;
            case 107:
                boolean zAreEqual = C24750yX.areEqual(((MailboxNullable) obj).value, AbstractC22354AkF.A0r());
                C34408GPy c34408GPy = (C34408GPy) this.A00;
                if (zAreEqual) {
                    ((C475527g) C273418w.A0D(c34408GPy.A0B)).A07(new ECZ(c34408GPy, 3), ImmutableList.m411of((Object) C18O.A0c(C34408GPy.A00(c34408GPy))));
                    return;
                }
                BlockUserBottomSheetFragment blockUserBottomSheetFragment = c34408GPy.A0M;
                if (blockUserBottomSheetFragment != null) {
                    blockUserBottomSheetFragment.A01 = true;
                    blockUserBottomSheetFragment.A1e();
                    return;
                }
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                mailboxNullable3 = (MailboxNullable) obj;
                g5o = (G5O) this.A00;
                G5O.A00(g5o);
                C22G c22gA0G = AbstractC22357AkI.A0G(g5o.A04);
                MutableLiveData mutableLiveData = g5o.A01;
                ECS ecs13 = (ECS) mailboxNullable3.value;
                c22gA0G.A00(mutableLiveData, ecs13 == null ? ecs13.mResultSet.getString(0, 1) : null);
                return;
            case 109:
                mailboxNullable3 = (MailboxNullable) obj;
                g5o = (G5O) this.A00;
                C22G c22gA0G2 = AbstractC22357AkI.A0G(g5o.A04);
                MutableLiveData mutableLiveData2 = g5o.A01;
                ECS ecs132 = (ECS) mailboxNullable3.value;
                c22gA0G2.A00(mutableLiveData2, ecs132 == null ? ecs132.mResultSet.getString(0, 1) : null);
                return;
            case 110:
                CQLResultSet cQLResultSet7 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C62942t2) this.A00).A02;
                f8p = null;
                if (cQLResultSet7 != null) {
                    f8p = new C32265F8q(cQLResultSet7);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(f8p));
                return;
            case 111:
                C24750yX.A0G(obj, 0);
                ECF.A1Z(this.A00, obj);
                return;
            case 112:
                ECS ecsA0e10 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e10 == null || C18N.A04(ecsA0e10) == 0) {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T(C18M.A00(38)));
                    return;
                }
                ecsA0e10.mResultSet.getLong(0, 0);
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                jA07 = ecsA0e10.mResultSet.getLong(0, 0);
                objBuild = Long.valueOf(jA07);
                abstractC62992t92.set(objBuild);
                return;
            case 113:
                ECS ecsA0e11 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e11 == null || C18N.A04(ecsA0e11) == 0) {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T(C18M.A00(38)));
                    return;
                }
                ecsA0e11.mResultSet.getLong(0, 3);
                abstractC62992t92 = (AbstractC62992t9) this.A00;
                jA07 = AbstractC22353AkE.A07(ecsA0e11, 0, 3);
                objBuild = Long.valueOf(jA07);
                abstractC62992t92.set(objBuild);
                return;
            case 114:
                ECS ecsA0e12 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e12 == null || C18N.A04(ecsA0e12) == 0) {
                    ((AbstractC62992t9) this.A00).set(C17700kr.A00);
                    return;
                }
                C066307b c066307bA143 = AbstractC22359AkK.A14(ecsA0e12);
                objA0t = AnonymousClass001.A0t();
                Iterator it5 = c066307bA143.iterator();
                while (it5.hasNext()) {
                    int iA003 = ((AbstractC09700Me) it5).A00();
                    String strA16 = AbstractC93734aB.A16(ecsA0e12, iA003, 0);
                    C24750yX.A0F(strA16);
                    if (!AbstractC18130li.A0Q(strA16)) {
                        objA0t.add(new LyricsEntry(AbstractC22358AkJ.A0A(ecsA0e12, iA003), ECS.A02(ecsA0e12, iA003), strA16));
                    }
                }
                ECF.A1Z(this.A00, objA0t);
                return;
            case 115:
                CQLResultSet cQLResultSet8 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C35646Gwv) this.A00).A03;
                if (cQLResultSet8 != null) {
                    f8p = new C180768er(cQLResultSet8);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(f8p));
                return;
            case 116:
            case 117:
            case 118:
                ((GzF) this.A00).A03.A00();
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                CQLResultSet cQLResultSet9 = (CQLResultSet) obj;
                C30265EFs c30265EFs = (C30265EFs) this.A00;
                MailboxObservableImpl mailboxObservableImpl4 = (MailboxObservableImpl) c30265EFs.A03;
                MailboxCallback mailboxCallback = (MailboxCallback) c30265EFs.A01;
                MailboxNullable mailboxNullable25 = new MailboxNullable(cQLResultSet9 == null ? null : new F9M(cQLResultSet9));
                mailboxObservableImpl4.setResult(mailboxNullable25);
                if (mailboxCallback != null) {
                    mailboxCallback.onCompletion(mailboxNullable25);
                    return;
                }
                return;
            case 121:
                CQLResultSet cQLResultSet10 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((GxF) this.A00).A03;
                f8p = null;
                if (cQLResultSet10 != null) {
                    f8p = new F9Q(cQLResultSet10);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(f8p));
                return;
            case 122:
                ECS ecsA0e13 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e13 != null) {
                    function1 = (Function1) this.A00;
                    if (C18N.A04(ecsA0e13) >= 1) {
                        string = Double.valueOf(ecsA0e13.mResultSet.getDouble(0, 1));
                        function1.invoke(string);
                        return;
                    }
                    return;
                }
                return;
            case 123:
                MailboxNullable mailboxNullable26 = (MailboxNullable) obj;
                interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                string4 = (mailboxNullable26 == null || (number3 = (Number) mailboxNullable26.value) == null) ? null : AbstractC93744aC.A0Y(number3);
                interfaceC09350Kg.resumeWith(string4);
                return;
            case 124:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                ((InterfaceC09350Kg) this.A00).resumeWith(obj);
                return;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                ((InterfaceC09350Kg) this.A00).resumeWith(C0Es.A00);
                return;
            case 126:
                function1 = (Function1) this.A00;
                string = Boolean.valueOf(AbstractC22359AkK.A1Y(((MailboxNullable) obj).value));
                function1.invoke(string);
                return;
        }
    }

    public ECr(SettableFuture settableFuture, int i) {
        this.f1609$t = i;
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 10:
            case 11:
            case 14:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 77:
            case 84:
            case 86:
            case 87:
            case 88:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 111:
            case 112:
            case 113:
            case 114:
                this.A00 = settableFuture;
                break;
            default:
                this.A00 = settableFuture;
                break;
        }
    }

    @NeverInline
    public ECr(Object obj, int i) {
        this.f1609$t = i;
        this.A00 = obj;
    }

    public ECr(Function1 function1, int i) {
        this.f1609$t = i;
        switch (i) {
            case 12:
            case 15:
            case 18:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 76:
            case 99:
            case 100:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 122:
            case 126:
                this.A00 = function1;
                break;
            default:
                this.A00 = function1;
                break;
        }
    }
}

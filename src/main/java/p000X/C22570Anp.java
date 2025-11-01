package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.encryptedbackups.statemanager.model.AddDeviceException;
import com.encryptedbackups.statemanager.model.CreateVirtualDeviceException;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.accountsyncedfields.mca.MailboxAccountSyncedFieldsJNI;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.avatarartifacto.mca.MailboxAvatarArtifactoJNI;
import com.facebook.avatarpowerups.mca.MailboxAvatarPowerUpsJNI;
import com.facebook.characteractivities.mca.MailboxCharacterActivitiesJNI;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.encryptedbackupsminos.mca.MailboxEncryptedBackupsMinosJNI;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.forwardratelimit.mca.MailboxForwardRateLimitJNI;
import com.facebook.litho.LithoView;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.cutover.plugins.rollbackmessage.calltoactionhandler.RollbackMessageCallToActionHandler;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetDialogFragment;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetModel;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messagingprivacysettings.mca.MailboxMessagingPrivacySettingsJNI;
import com.facebook.messengerfoldermetadata.mca.MailboxMessengerFolderMetadataJNI;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orca.threadview.ThreadViewActivity;
import com.facebook.profilesheet.mca.MailboxProfileSheetJNI;
import com.facebook.sharedalbum.mca.MailboxSharedAlbumJNI;
import com.facebook.simplejni.NativeHolder;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.threadbans.mca.MailboxThreadBansJNI;
import com.facebook.threadsubscriptions.mca.MailboxThreadSubscriptionsJNI;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Anp */
/* loaded from: classes6.dex */
public final class C22570Anp implements MailboxCallback {

    /* renamed from: $t */
    public final int f972$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C22570Anp(C25741CBf c25741CBf, C119675ka c119675ka, MailboxFutureImpl mailboxFutureImpl, int i) {
        this.f972$t = i;
        this.A00 = c119675ka;
        if (23 - i != 0) {
            this.A02 = c25741CBf;
            this.A01 = mailboxFutureImpl;
        } else {
            this.A01 = c25741CBf;
            this.A02 = mailboxFutureImpl;
        }
    }

    public static NativeHolder A00(C22570Anp c22570Anp) {
        return ((AbstractC89134Dp) c22570Anp.A02).A00;
    }

    public static boolean A01(InterfaceExecutorC879147r interfaceExecutorC879147r, Object obj, Object obj2, Object obj3, int i) {
        return interfaceExecutorC879147r.CtE(new C22570Anp(i, obj, obj2, obj3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0869  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object obj2;
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        Object obj3;
        Object objDispatchOOO;
        NativeHolder nativeHolderA00;
        int i2;
        NativeHolder nativeHolderA002;
        int i3;
        C22388Ako c22388AkoA00;
        int i4;
        NativeHolder nativeHolder;
        MailboxObservableImpl mailboxObservableImpl;
        Object obj4;
        NativeHolder nativeHolderA003;
        int i5;
        NativeHolder nativeHolderA004;
        int i6;
        NativeHolder nativeHolderA005;
        int i7;
        String str;
        C22I c22i;
        Exception wrongRecoveryCodeException;
        Object obj5;
        boolean z;
        Number number;
        C24121Bag c24121Bag;
        C27849D9s c27849D9s;
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData;
        Integer num;
        CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint;
        Pj8 pj8;
        long j;
        Object objA00;
        C26189CXi c26189CXi;
        switch (this.f972$t) {
            case 0:
                C3K0 c3k0 = (C3K0) this.A01;
                c3k0.A02.markerPoint(1021646192, c3k0.A01, "eb_manager_add_device_end");
                if (C24750yX.areEqual(obj, AbstractC93734aB.A10())) {
                    ((C22B) this.A02).A02.CWP(C21n.A04);
                    c22i = (C22I) this.A00;
                    obj5 = EnumC25930CKc.A02;
                    objA00 = new C93844aN(obj5);
                    c22i.A05(objA00);
                    return;
                }
                if (C24750yX.areEqual(obj, AbstractC22354AkF.A0r())) {
                    c22i = (C22I) this.A00;
                    wrongRecoveryCodeException = new AddDeviceException();
                } else {
                    if (!C24750yX.areEqual(obj, -2)) {
                        return;
                    }
                    c22i = (C22I) this.A00;
                    wrongRecoveryCodeException = new WrongRecoveryCodeException();
                }
                objA00 = C23227AzL.A00(wrongRecoveryCodeException);
                c22i.A05(objA00);
                return;
            case 1:
                C3K0 c3k02 = (C3K0) this.A01;
                c3k02.A02.markerPoint(1021647318, c3k02.A01, "eb_manager_create_virtual_device_end");
                if (((Boolean) obj).booleanValue()) {
                    ((C22B) this.A02).A02.CWP(C21n.A04);
                    c22i = (C22I) this.A00;
                    obj5 = EnumC25931CKd.A02;
                    objA00 = new C93844aN(obj5);
                    c22i.A05(objA00);
                    return;
                }
                C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups createUniqueVirtualDevice fails.");
                c22i = (C22I) this.A00;
                wrongRecoveryCodeException = new CreateVirtualDeviceException();
                objA00 = C23227AzL.A00(wrongRecoveryCodeException);
                c22i.A05(objA00);
                return;
            case 2:
                C22E.A06((C22E) this.A02, "FETCH_BACKUP_STATUS_UPDATE_LOCAL_BACKUP_STATE_END", (int[]) this.A01);
                obj2 = this.A00;
                AbstractC22352AkD.A1R(obj2);
                return;
            case 3:
                MailboxAccountSyncedFieldsJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 4:
                accountSession = (AccountSession) obj;
                String str2 = (String) C99364kY.A00.A00(33);
                notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(str2, this, 6), str2);
                ((MailboxFutureImpl) this.A01).setNotification(str2, notificationScopeA00);
                i = 2;
                obj3 = this.A02;
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOO(i, accountSession, obj3, notificationScopeA00);
                return;
            case 5:
                accountSession = (AccountSession) obj;
                String str3 = (String) C99364kY.A00.A00(30);
                notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(str3, this, 7), str3);
                ((MailboxFutureImpl) this.A02).setNotification(str3, notificationScopeA00);
                i = 3;
                obj3 = this.A01;
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOO(i, accountSession, obj3, notificationScopeA00);
                return;
            case 6:
                MailboxAvatarArtifactoJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 7:
                objDispatchOOO = MailboxAvatarPowerUpsJNI.dispatchOOO(0, obj, C22388Ako.A00(this, 15));
                nativeHolder = (NativeHolder) objDispatchOOO;
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                obj4 = this.A02;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) obj4;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                return;
            case 8:
                MailboxAvatarPowerUpsJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 9:
                MailboxCharacterActivitiesJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 10:
                nativeHolderA00 = A00(this);
                i2 = 1;
                MailboxCommunityJNI.dispatchVOO(i2, obj, nativeHolderA00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 11:
                nativeHolderA00 = A00(this);
                i2 = 3;
                MailboxCommunityJNI.dispatchVOO(i2, obj, nativeHolderA00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 12:
                nativeHolderA00 = A00(this);
                i2 = 13;
                MailboxCommunityJNI.dispatchVOO(i2, obj, nativeHolderA00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 13:
                nativeHolderA00 = A00(this);
                i2 = 15;
                MailboxCommunityJNI.dispatchVOO(i2, obj, nativeHolderA00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 14:
                objDispatchOOO = MailboxCommunityJNI.dispatchOOO(20, obj, C22388Ako.A00(this, 21));
                nativeHolder = (NativeHolder) objDispatchOOO;
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                obj4 = this.A02;
                AbstractC89134Dp abstractC89134Dp2 = (AbstractC89134Dp) obj4;
                abstractC89134Dp2.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp2);
                return;
            case 15:
                nativeHolderA00 = A00(this);
                i2 = 21;
                MailboxCommunityJNI.dispatchVOO(i2, obj, nativeHolderA00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 16:
                nativeHolderA00 = A00(this);
                i2 = 25;
                MailboxCommunityJNI.dispatchVOO(i2, obj, nativeHolderA00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 17:
                MailboxEncryptedBackupsMinosJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 18:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, AbstractC165617oR.A0R(), 0, 0, "MCAMailboxEncryptedBackupsMinos", "MinosFetchEpochHeadForContacts", C22420AlK.A01(this, 41));
                return;
            case 19:
                MailboxForwardRateLimitJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 20:
                nativeHolderA002 = A00(this);
                i3 = 9;
                MailboxMemoriesJNI.dispatchVOO(i3, obj, nativeHolderA002);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 21:
                c22388AkoA00 = C22388Ako.A00(this, 26);
                i4 = 10;
                nativeHolder = (NativeHolder) MailboxMemoriesJNI.dispatchOOO(i4, obj, c22388AkoA00);
                mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                obj4 = this.A01;
                AbstractC89134Dp abstractC89134Dp22 = (AbstractC89134Dp) obj4;
                abstractC89134Dp22.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp22);
                return;
            case 22:
                nativeHolderA002 = A00(this);
                i3 = 11;
                MailboxMemoriesJNI.dispatchVOO(i3, obj, nativeHolderA002);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 23:
                c22388AkoA00 = C22388Ako.A00(this, 27);
                i4 = 0;
                nativeHolder = (NativeHolder) MailboxMemoriesJNI.dispatchOOO(i4, obj, c22388AkoA00);
                mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                obj4 = this.A01;
                AbstractC89134Dp abstractC89134Dp222 = (AbstractC89134Dp) obj4;
                abstractC89134Dp222.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp222);
                return;
            case 24:
                nativeHolderA002 = A00(this);
                i3 = 1;
                MailboxMemoriesJNI.dispatchVOO(i3, obj, nativeHolderA002);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 25:
                C177708Wo c177708Wo = (C177708Wo) this.A02;
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs != null && C18N.A04(ecs) > 0) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    long jA06 = AbstractC22353AkE.A06(ecs);
                    long jA0A = AbstractC22358AkJ.A0A(ecs, 0);
                    String strA0o = AbstractC22357AkI.A0o(ecs, 0);
                    C2N6.A07(strA0o, "name");
                    String strA0u = AbstractC22357AkI.A0u(ecs, 0);
                    if (strA0u == null) {
                        strA0u = "";
                    }
                    ecs.mResultSet.getString(0, 23);
                    boolean z2 = ecs.mResultSet.getBoolean(0, 4);
                    boolean zA1Y = AbstractC22361AkM.A1Y(ecs.mResultSet, 0, 5);
                    boolean zA1Y2 = AbstractC22361AkM.A1Y(ecs.mResultSet, 0, 11);
                    Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 12);
                    boolean zBooleanValue = nullableBoolean != null ? nullableBoolean.booleanValue() : true;
                    boolean zA1Y3 = AbstractC22361AkM.A1Y(ecs.mResultSet, 0, 13);
                    boolean zA1Y4 = AbstractC22361AkM.A1Y(ecs.mResultSet, 0, 16);
                    long j2 = ecs.mResultSet.getLong(0, 17);
                    String strA16 = AbstractC93734aB.A16(ecs, 0, 23);
                    String str4 = strA16 != null ? strA16 : "";
                    C5SY c5syA00 = C5SX.A00(ecs.mResultSet.getLong(0, 28));
                    Boolean nullableBoolean2 = ecs.mResultSet.getNullableBoolean(0, 32);
                    Member member = new Member(c5syA00, null, null, null, null, strA0u, strA0o, str4, "", null, "", "", hashSetA0x, 0, 0L, jA06, jA0A, j2, nullableBoolean2 != null ? nullableBoolean2.booleanValue() : false, zA1Y4, z2, zA1Y, false, zBooleanValue, false, zA1Y3, zA1Y2, false);
                    long j3 = member.A04;
                    MutableLiveData mutableLiveData = (MutableLiveData) this.A00;
                    C22G c22g = c177708Wo.A02;
                    Long lValueOf = Long.valueOf(j3);
                    String str5 = member.A0C;
                    boolean z3 = member.A0K;
                    boolean z4 = member.A0P;
                    MemberActionsState memberActionsState = new MemberActionsState();
                    memberActionsState.A00 = lValueOf;
                    memberActionsState.A01 = str5;
                    memberActionsState.A02 = z3;
                    memberActionsState.A03 = z4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22g.A00(mutableLiveData, memberActionsState);
                    c22g.A00(c177708Wo.A01, member);
                }
                AbstractC45281yp.A01((InterfaceC76223ei) this.A01, AbstractC22356AkH.A0Z(c177708Wo.A05));
                return;
            case 26:
                int i8 = ((C5RU) obj).A00;
                CommunityEditingProfileFragment communityEditingProfileFragment = (CommunityEditingProfileFragment) this.A02;
                if (i8 == 0) {
                    if (communityEditingProfileFragment.getContext() != null) {
                        AbstractC165627oS.A0N().A04(new RunnableC28702DfP(communityEditingProfileFragment, (BRF) this.A00));
                        return;
                    }
                    return;
                }
                LithoView lithoView = communityEditingProfileFragment.A00;
                if (lithoView == null) {
                    str = "lithoView";
                } else {
                    lithoView.A10(CommunityEditingProfileFragment.A06((FbUserSession) this.A01, communityEditingProfileFragment));
                    D4P d4p = communityEditingProfileFragment.A02;
                    if (d4p == null) {
                        str = "communityProfileLogger";
                    } else {
                        Community community = communityEditingProfileFragment.A03;
                        str = "community";
                        if (community != null) {
                            long jA0B = AbstractC22357AkI.A0B(community);
                            Community community2 = communityEditingProfileFragment.A03;
                            if (community2 != null) {
                                long jA09 = AbstractC22358AkJ.A09(community2);
                                long jA0B2 = AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment.A0A));
                                BRF brf = (BRF) this.A00;
                                String strValueOf = String.valueOf(brf.A00);
                                String strValueOf2 = String.valueOf(brf.A01);
                                String strValueOf3 = String.valueOf(brf.A06);
                                String str6 = brf.A02;
                                if (str6 != null) {
                                    z = str6.length() > 0;
                                }
                                AbstractC22360AkL.A1O(strValueOf, strValueOf2);
                                C24750yX.A0G(strValueOf3, 5);
                                D4P.A01(d4p, strValueOf, strValueOf2, strValueOf3, 5, jA0B, jA09, jA0B2, z);
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 27:
                int i9 = ((C5RU) obj).A00;
                DAS das = (DAS) this.A02;
                c27849D9s = (C27849D9s) C273418w.A0D(das.A08);
                communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A01;
                if (i9 == 0) {
                    c27849D9s.A03(das.A02, communityMessagingInviteLinkData, das.A0H, C0RG.A00, 0L);
                    Function0 function0 = (Function0) this.A00;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                num = C0RG.A01;
                communityMessagingJoinFlowEntrypoint = das.A0H;
                pj8 = das.A02;
                j = 0;
                c27849D9s.A03(pj8, communityMessagingInviteLinkData, communityMessagingJoinFlowEntrypoint, num, j);
                return;
            case 28:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) != 0) {
                    DAS.A00((DAS) this.A02).A03("load_join_flow_data_succeed");
                    AbstractC22352AkD.A1V(this.A00, ecsA0e);
                    return;
                } else {
                    DAS das2 = (DAS) this.A02;
                    DAS.A00(das2).A02(null, null, "pending_invitation_null");
                    AbstractC22358AkJ.A12(das2.A00, das2.A0J, 2132023306);
                    return;
                }
            case 29:
            case 30:
            default:
                if (((C5RU) obj).A00 == 0) {
                    AbstractC22352AkD.A1R(this.A00);
                    c26189CXi = (C26189CXi) this.A02;
                    AbstractC22358AkJ.A12(c26189CXi.A00, c26189CXi.A0B, 2132023324);
                    c27849D9s = (C27849D9s) C273418w.A0D(c26189CXi.A04);
                    communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A01;
                    num = C0RG.A00;
                } else {
                    c26189CXi = (C26189CXi) this.A02;
                    AbstractC22358AkJ.A12(c26189CXi.A00, c26189CXi.A0B, 2132023323);
                    c27849D9s = (C27849D9s) C273418w.A0D(c26189CXi.A04);
                    communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A01;
                    num = C0RG.A01;
                }
                communityMessagingJoinFlowEntrypoint = c26189CXi.A09;
                pj8 = c26189CXi.A02;
                j = 2;
                c27849D9s.A03(pj8, communityMessagingInviteLinkData, communityMessagingJoinFlowEntrypoint, num, j);
                return;
            case 31:
                if (((C5RU) obj).A00 == 0) {
                    obj2 = this.A01;
                    AbstractC22352AkD.A1R(obj2);
                    return;
                } else {
                    AbstractC22352AkD.A1R(this.A00);
                    C26189CXi c26189CXi2 = (C26189CXi) this.A02;
                    AbstractC22358AkJ.A12(c26189CXi2.A00, c26189CXi2.A0B, 2132023306);
                    return;
                }
            case 32:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 == null || C18N.A04(ecsA0e2) == 0) {
                    AbstractC22358AkJ.A12(((C26189CXi) this.A02).A00, (Function1) this.A01, 2132023306);
                    return;
                } else {
                    AbstractC22352AkD.A1V(this.A00, ecsA0e2);
                    return;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (number = (Number) mailboxNullable.value) == null) {
                    return;
                }
                Context context = (Context) this.A00;
                ThreadKey threadKeyA02 = ((C51S) AbstractC165617oR.A0o(this.A01)).A02(number.longValue());
                EnumC28021Bz enumC28021Bz = EnumC28021Bz.A08;
                Intent intentA1A = ThreadViewActivity.A1A(context, threadKeyA02);
                intentA1A.putExtra("extra_thread_view_source", enumC28021Bz);
                AbstractC10200Or.A09(context, intentA1A);
                ThreadKey threadKey = ((RollbackMessageCallToActionHandler) this.A02).A01;
                if (threadKey != null) {
                    C139736gO c139736gO = (C139736gO) AbstractC272018e.A05(67786);
                    String string = number.toString();
                    C24750yX.A0G(string, 1);
                    String strA00 = AbstractC139746gP.A00(threadKey);
                    if (strA00 != null) {
                        C56332fO c56332fOA04 = C56332fO.A04(C139736gO.A00(c139736gO));
                        if (C0JZ.A00(c56332fOA04)) {
                            c56332fOA04.A0C("event_type", "secret_conversation_post_cutover_admin_message_cta_click_event");
                            AbstractC22363AkO.A1E(c56332fOA04, threadKey, string, strA00, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 34:
                ECS ecsA0e3 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e3 == null || C18N.A04(ecsA0e3) == 0) {
                    return;
                }
                C27800D4x.A00((Context) this.A00, (C27800D4x) this.A01, null, String.valueOf(AbstractC22353AkE.A06(ecsA0e3)));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, null, new C22561Ang((InterfaceC36416HRw) this.A00, (LiveLocationSession) this.A01, (C28038DJj) this.A02, (Boolean) obj, (InterfaceC09350Kg) null, 43), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
                return;
            case 36:
                AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, null, new C22561Ang((InterfaceC36416HRw) this.A00, (LiveLocationSession) this.A01, (C28038DJj) this.A02, (Boolean) obj, (InterfaceC09350Kg) null, 44), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ECS ecsA0e4 = AbstractC22352AkD.A0e(obj);
                C26925Clo c26925Clo = (C26925Clo) this.A01;
                if (ecsA0e4 == null) {
                    c26925Clo.A00.A03.D60(U5H.A01);
                    return;
                }
                C123075qq c123075qq = (C123075qq) C272118f.A01(68528);
                C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecsA0e4));
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it);
                    String strA0v = AbstractC22357AkI.A0v(ecsA0e4, iA03);
                    Uri uriA01 = strA0v != null ? c123075qq.A01(C0RG.A0C, strA0v, null, AbstractC22353AkE.A07(ecsA0e4, iA03, 0)) : null;
                    String strA0i = C18P.A0i();
                    String strA0s = AbstractC22356AkH.A0s(ecsA0e4.mResultSet, iA03, 8);
                    String strA0s2 = AbstractC22356AkH.A0s(ecsA0e4.mResultSet, iA03, 2);
                    Long nullableLong = ecsA0e4.mResultSet.getNullableLong(iA03, 3);
                    arrayListA1R.add(new MemoryListItemModel(uriA01, false, null, null, 0L, null, null, strA0i, strA0s, strA0s2, null, AbstractC22357AkI.A0s(ecsA0e4, iA03), null, null, AbstractC22357AkI.A0n(ecsA0e4, iA03), 0, 0L, nullableLong != null ? AbstractC93734aB.A07(nullableLong.longValue()) : 0L, AbstractC22353AkE.A07(ecsA0e4, iA03, 0)));
                }
                InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA1R);
                C24750yX.A0G(interfaceC60216UDyA00, 0);
                AbstractC22356AkH.A1U(c26925Clo.A00.A03, interfaceC60216UDyA00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25741CBf c25741CBf = (C25741CBf) obj;
                C27354CtI c27354CtI = (C27354CtI) this.A02;
                c27354CtI.A00 = c25741CBf;
                c25741CBf.addResultCallback(C273418w.A0E(c27354CtI.A05), new C22570Anp(37, this.A00, c27354CtI, this.A01));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C25743CBh c25743CBh = (C25743CBh) obj;
                C26152CUh c26152CUh = (C26152CUh) this.A02;
                c26152CUh.A03 = c25743CBh;
                c25743CBh.addResultCallback(C273418w.A0E(c26152CUh.A02), new C56253Rz5(12, this.A00, this.A01, c26152CUh));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C124645tt c124645tt = (C124645tt) obj;
                C24750yX.A0G(c124645tt, 0);
                boolean z5 = c124645tt.A00;
                C124325tI c124325tI = (C124325tI) this.A02;
                String str7 = ((FbUserSessionImpl) ((FbUserSession) this.A01)).A00;
                boolean z6 = z5 || (AbstractC10760Rg.A0Z("should_present_security_alert/", str7) != null ? c124325tI.A00.getBoolean(AbstractC10760Rg.A0Z("should_present_security_alert/", str7), false) : false);
                C25704C6b c25704C6b = ((DON) ((InterfaceC30077E7o) this.A00)).A00;
                c25704C6b.A04 = z6;
                C1CI c1ci = c25704C6b.A01;
                if (c1ci != null) {
                    c1ci.A06(new RunnableC28616Ddr(c25704C6b));
                    return;
                } else {
                    str = "threadUtil";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Context context2 = (Context) this.A00;
                ImmutableList immutableListM410of = ImmutableList.m410of();
                ThreadKey threadKey2 = (ThreadKey) this.A02;
                String str8 = ((C27177Cq8) obj).A01;
                GC0.A00(context2, (FbUserSession) this.A01, null, threadKey2, immutableListM410of, 2L, null, "", str8 != null ? str8 : "", "open_pinned_message_deep_link").A02();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                int i10 = ((C5RU) obj).A00;
                if (i10 == 0) {
                    D9N.A03((FbUserSession) this.A01, C1CQ.CAN_REQUEST, (User) this.A02);
                    return;
                } else {
                    if (i10 == 1) {
                        D9N.A02((FbUserSession) this.A01, C1CQ.OUTGOING_REQUEST, (User) this.A02);
                        return;
                    }
                    return;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                int i11 = ((C5RU) obj).A00;
                if (i11 == 0) {
                    D9N.A03((FbUserSession) this.A01, C1CQ.OUTGOING_REQUEST, (User) this.A02);
                    return;
                } else {
                    if (i11 == 1) {
                        D9N.A02((FbUserSession) this.A01, C1CQ.CAN_REQUEST, (User) this.A02);
                        return;
                    }
                    return;
                }
            case 44:
                ECS ecsA0e5 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e5 != null) {
                    int iA04 = C18N.A04(ecsA0e5);
                    str = "model";
                    ChannelTakedownBottomSheetDialogFragment channelTakedownBottomSheetDialogFragment = (ChannelTakedownBottomSheetDialogFragment) this.A02;
                    C27412Cub c27412Cub = ChannelTakedownBottomSheetDialogFragment.A03;
                    if (iA04 <= 0) {
                        if (channelTakedownBottomSheetDialogFragment.A01) {
                            MailboxFeature mailboxFeature = (MailboxFeature) this.A00;
                            ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel = channelTakedownBottomSheetDialogFragment.A00;
                            if (channelTakedownBottomSheetModel != null) {
                                long j4 = channelTakedownBottomSheetModel.A00.A0i.A04;
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28276DSw(6, j4, mailboxFeature, mailboxFutureImplA04), false);
                                channelTakedownBottomSheetDialogFragment.A01 = false;
                                C24750yX.A0C(channelTakedownBottomSheetDialogFragment.A1d().A0A);
                                FbUserSession fbUserSessionA0L = C18P.A0L(channelTakedownBottomSheetDialogFragment);
                                MigColorScheme migColorSchemeA1U = channelTakedownBottomSheetDialogFragment.A1U();
                                C18P.A1I(fbUserSessionA0L, migColorSchemeA1U);
                                C24121Bag c24121Bag2 = new C24121Bag();
                                c24121Bag2.A00 = fbUserSessionA0L;
                                c24121Bag2.A01 = migColorSchemeA1U;
                                c24121Bag = c24121Bag2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                channelTakedownBottomSheetDialogFragment.A1d().A11(c24121Bag);
                                return;
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        return;
                    }
                    ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel2 = channelTakedownBottomSheetDialogFragment.A00;
                    if (channelTakedownBottomSheetModel2 != null) {
                        channelTakedownBottomSheetDialogFragment.A00 = new ChannelTakedownBottomSheetModel(channelTakedownBottomSheetModel2.A00, AbstractC22357AkI.A0p(ecsA0e5, 0), AbstractC22357AkI.A0o(ecsA0e5, 0), ecsA0e5.mResultSet.getBoolean(0, 4));
                        ((AbstractC89134Dp) this.A01).DGk();
                        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(channelTakedownBottomSheetDialogFragment.A1d());
                        FbUserSession fbUserSessionA0L2 = C18P.A0L(channelTakedownBottomSheetDialogFragment);
                        ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel3 = channelTakedownBottomSheetDialogFragment.A00;
                        if (channelTakedownBottomSheetModel3 != null) {
                            boolean z7 = channelTakedownBottomSheetModel3.A03;
                            MigColorScheme migColorSchemeA1U2 = channelTakedownBottomSheetDialogFragment.A1U();
                            if (z7) {
                                C26978Cmg c26978Cmg = new C26978Cmg(channelTakedownBottomSheetDialogFragment);
                                ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel4 = channelTakedownBottomSheetDialogFragment.A00;
                                if (channelTakedownBottomSheetModel4 != null) {
                                    String str9 = channelTakedownBottomSheetModel4.A02;
                                    String str10 = channelTakedownBottomSheetModel4.A01;
                                    C18P.A1I(fbUserSessionA0L2, migColorSchemeA1U2);
                                    C24529BhG c24529BhG = new C24529BhG();
                                    c24529BhG.A00 = fbUserSessionA0L2;
                                    c24529BhG.A02 = migColorSchemeA1U2;
                                    c24529BhG.A01 = c26978Cmg;
                                    c24529BhG.A04 = str9;
                                    c24529BhG.A03 = str10;
                                    c24121Bag = c24529BhG;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    channelTakedownBottomSheetDialogFragment.A1d().A11(c24121Bag);
                                    return;
                                }
                            } else {
                                C27239CrD c27239CrD = new C27239CrD(fbUserSessionA0L2, c41681s6A0O, channelTakedownBottomSheetDialogFragment);
                                ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel5 = channelTakedownBottomSheetDialogFragment.A00;
                                if (channelTakedownBottomSheetModel5 != null) {
                                    String str11 = channelTakedownBottomSheetModel5.A02;
                                    String str12 = channelTakedownBottomSheetModel5.A01;
                                    C18P.A1I(fbUserSessionA0L2, migColorSchemeA1U2);
                                    C24528BhF c24528BhF = new C24528BhF();
                                    c24528BhF.A00 = fbUserSessionA0L2;
                                    c24528BhF.A02 = migColorSchemeA1U2;
                                    c24528BhF.A01 = c27239CrD;
                                    c24528BhF.A04 = str11;
                                    c24528BhF.A03 = str12;
                                    c24121Bag = c24528BhF;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    channelTakedownBottomSheetDialogFragment.A1d().A11(c24121Bag);
                                    return;
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 45:
                C2X6 c2x6 = (C2X6) C273418w.A0D(((C27853DAg) this.A02).A02);
                Iterator it2 = AbstractC22355AkG.A0x(this.A00).iterator();
                long length = 0;
                while (it2.hasNext()) {
                    File fileA0G = AnonymousClass001.A0G(AnonymousClass001.A0h(it2));
                    if (fileA0G.exists()) {
                        length += fileA0G.length();
                        fileA0G.delete();
                    }
                }
                c2x6.A01 -= length;
                ((AbstractC62992t9) this.A01).set(obj);
                return;
            case 46:
                nativeHolderA003 = A00(this);
                i5 = 7;
                MailboxMessagingPrivacySettingsJNI.dispatchVOO(i5, obj, nativeHolderA003);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 47:
                nativeHolderA003 = A00(this);
                i5 = 9;
                MailboxMessagingPrivacySettingsJNI.dispatchVOO(i5, obj, nativeHolderA003);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                nativeHolderA003 = A00(this);
                i5 = 1;
                MailboxMessagingPrivacySettingsJNI.dispatchVOO(i5, obj, nativeHolderA003);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 49:
                objDispatchOOO = MailboxMessengerFolderMetadataJNI.dispatchOOO(0, obj, C22388Ako.A00(this, 147));
                nativeHolder = (NativeHolder) objDispatchOOO;
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                obj4 = this.A02;
                AbstractC89134Dp abstractC89134Dp2222 = (AbstractC89134Dp) obj4;
                abstractC89134Dp2222.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp2222);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                MailboxMessengerFolderMetadataJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 51:
                MailboxProfileSheetJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 52:
                nativeHolderA004 = A00(this);
                i6 = 9;
                MailboxSharedAlbumJNI.dispatchVOO(i6, obj, nativeHolderA004);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 53:
                nativeHolderA004 = A00(this);
                i6 = 3;
                MailboxSharedAlbumJNI.dispatchVOO(i6, obj, nativeHolderA004);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 54:
                MailboxThreadBansJNI.dispatchVOO(1, obj, A00(this));
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 55:
                nativeHolderA005 = A00(this);
                i7 = 1;
                MailboxThreadSubscriptionsJNI.dispatchVOO(i7, obj, nativeHolderA005);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                nativeHolderA005 = A00(this);
                i7 = 3;
                MailboxThreadSubscriptionsJNI.dispatchVOO(i7, obj, nativeHolderA005);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 57:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                ((EEN) C273418w.A0D(((C27199CqU) this.A02).A00)).A00((Context) this.A00, 2132034018);
                return;
        }
    }

    public C22570Anp(C25743CBh c25743CBh, C119675ka c119675ka, MailboxFutureImpl mailboxFutureImpl, int i) {
        this.f972$t = i;
        this.A00 = c119675ka;
        if (21 - i != 0) {
            this.A02 = c25743CBh;
            this.A01 = mailboxFutureImpl;
        } else {
            this.A01 = c25743CBh;
            this.A02 = mailboxFutureImpl;
        }
    }

    @NeverInline
    public C22570Anp(int i, Object obj, Object obj2, Object obj3) {
        this.f972$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
    }
}
